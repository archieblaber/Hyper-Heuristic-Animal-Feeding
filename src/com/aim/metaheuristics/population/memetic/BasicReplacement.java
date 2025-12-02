package com.aim.metaheuristics.population.memetic;

import uk.ac.nott.cs.aim.domains.chesc2014_SAT.SAT;
import uk.ac.nott.cs.aim.satheuristics.genetics.PopulationReplacement;

import java.util.stream.IntStream;

public class BasicReplacement extends PopulationReplacement {

	/**
	 * Replaces the current population with the offspring population.
	 *
	 * @return The indices of the solutions to use in the next generation.
	 *
	 * PSEUDOCODE
	 *
	 * INPUT current_pop, offspring_pop
	 * OUTPUT: offspring_pop; // return the indices of the next population
	 */
	@Override
	protected int[] getNextGeneration(SAT oProblem, int iPopulationSize) {
		int[] popArray = new int[iPopulationSize];
		// TODO - Note that offspring indices are from 'populationSize' inclusive to 'populationSize * 2' exclusive.
		for(int i = 0;i<iPopulationSize;i++) {
			popArray[i] = iPopulationSize + i;
		}
		return popArray;
	}

}