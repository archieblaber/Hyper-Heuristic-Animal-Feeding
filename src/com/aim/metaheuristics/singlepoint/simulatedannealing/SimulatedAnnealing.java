package com.aim.metaheuristics.singlepoint.simulatedannealing;


import java.util.Random;

import uk.ac.nott.cs.aim.domains.chesc2014_SAT.SAT;
import uk.ac.nott.cs.aim.searchmethods.SinglePointSearchMethod;


public class SimulatedAnnealing extends SinglePointSearchMethod {

	private final CoolingSchedule oCoolingSchedule;

	public SimulatedAnnealing(CoolingSchedule schedule, SAT problem, Random random) {

		super(problem, random);

		this.oCoolingSchedule = schedule;
	}

	/**
	 * ================================================================
	 * NOTE: In the same way as last week's exercise, you only need
	 * to implement the code WITHIN the loop for runMainLoop().
	 * Everything else is handled by the framework/Lab_03_Runner.
	 * ================================================================
	 * <p>
	 * PSEUDOCODE for Simulated Annealing:
	 * <p>
	 * INPUT : T_0 and any other parameters of the cooling schedule
	 * s_0 = generateInitialSolution();
	 * Temp <- T_0;
	 * s_{best} <- s_0;
	 * s' <- s_0;
	 * <p>
	 * REPEAT
	 * s' <- randomBitFlip(s);
	 * delta <- f(s') - f(s);
	 * r <- random \in [0,1];
	 * IF delta < 0 OR r < P(delta, Temp) THEN
	 * s <- s';
	 * ENDIF
	 * s_{best} <- updateBest(); // NOTE: this step is already handled by the framework!
	 * Temp <- advanceTemperature(); // DO NOT FORGET THIS STEP!!!
	 * <p>
	 * UNTIL termination conditions are satisfied;
	 * <p>
	 * RETURN s_{best};
	 * <p>
	 * <p>
	 * REMEMBER That the solutions in the CURRENT_SOLUTION_INDEX and BACKUP_SOLUTION_INDEX
	 * should be the same before returning from 'runMainLoop()'!
	 * <p>
	 * Here, P is the probability function e^(-delta/T)
	 */
	protected void runMainLoop() {

		// TODO implementation of Simulated Annealing
		// using 'oCoolingSchedule' as the cooling schedule
		int bitFlipped = randomBitFlip(problem);

		double delta = problem.getObjectiveFunctionValue(CURRENT_SOLUTION_INDEX) - problem.getObjectiveFunctionValue(BACKUP_SOLUTION_INDEX);

		double r = random.nextDouble();

		if (delta < 0 || r < Math.exp((-delta) / oCoolingSchedule.getCurrentTemperature())) {
			//problem.copySolution(CURRENT_SOLUTION_INDEX,BACKUP_SOLUTION_INDEX);
			problem.bitFlip(bitFlipped, BACKUP_SOLUTION_INDEX);
		} else {
			//problem.copySolution(BACKUP_SOLUTION_INDEX, CURRENT_SOLUTION_INDEX);
			problem.bitFlip(bitFlipped, CURRENT_SOLUTION_INDEX);
		}
		oCoolingSchedule.advanceTemperature();

	}

	public String toString() {
		return "Simulated Annealing with " + oCoolingSchedule.toString();
	}

	public int randomBitFlip(SAT problem) {

		// select a random bit in the solution
		int randomBit = random.nextInt(problem.getNumberOfVariables());

		// flip the bit
		problem.bitFlip(randomBit);

		//return which bit was flipped
		return randomBit;

	}
}