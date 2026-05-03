/*
 * Copyright 2012-2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package de.tud.st.springpetclinic.medication.services;

import de.tud.st.springpetclinic.owner.owner.Owner;
import de.tud.st.springpetclinic.system.storage.Item;
import de.tud.st.springpetclinic.system.storage.Storage;
import de.tud.st.springpetclinic.system.storage.UsedItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

/**
 * @author Karl Kegel
 */
@Service
public class ContractHandler {

	private final ContractRepository contractRepository;

	private final Storage storage;

	public ContractHandler(ContractRepository contractRepository, Storage storage) {
		this.contractRepository = contractRepository;
		this.storage = storage;
	}

	public Contract startContract(Owner owner, Contract contract) {
		if (contract.getUsedItems() == null) {
			contract.setUsedItems(new ArrayList<>());
		}
		if (owner.bookedServices == null) {
			owner.bookedServices = new ArrayList<>();
		}
		owner.bookedServices.add(contract);
		return contract;
	}

	public Contract useItem(Item item, Contract contract) {
		if (item.getInStock() <= 0) {
			System.out.println("Item not available: " + item.getDescription());
			return contract;
		}
		UsedItem usedItem = new UsedItem(item.getDescription(), item.getPrice());
		contract.getUsedItems().add(usedItem);
		item.setInStock(item.getInStock() - 1);
		storage.save(item);
		contractRepository.save(contract);
		return contract;
	}

	public double calculateCurrentPriceSum(Contract contract) {
		// TODO Task 1.a
		return 0.00;
	public Contract startContract(Owner owner, Contract contract) {
		// TODO
		return null;
	}

	public Contract useItem(Item item, Contract contract) {
		// prints failure if item not available
		// TODO
		return null;
	}

	public double calculateCurrentPriceSum(Contract contract) {
		double sum = 0.0;
		for (var usedItem : contract.getUsedItems()) {
			sum += usedItem.getPrice();
		}
		return sum;
	}

}
