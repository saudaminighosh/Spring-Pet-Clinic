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

package de.tud.st.springpetclinic.controller;

import de.tud.st.springpetclinic.medication.services.Contract;
import de.tud.st.springpetclinic.medication.services.ContractHandler;
import de.tud.st.springpetclinic.medication.services.ContractRepository;
import de.tud.st.springpetclinic.system.storage.Item;
import de.tud.st.springpetclinic.system.storage.Storage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Karl Kegel
 */
@Controller
public class ItemController {

<<<<<<< HEAD
=======
	// autowired components, you can expect them to be available at runtime:
>>>>>>> main
	private final ContractRepository contractRepository;

	private final ContractHandler contractHandler;

	private final Storage storage;

<<<<<<< HEAD
=======
	// Constructor is used for injection
>>>>>>> main
	public ItemController(ContractRepository contractRepository, ContractHandler contractHandler, Storage storage) {
		this.contractRepository = contractRepository;
		this.contractHandler = contractHandler;
		this.storage = storage;
	}

	@GetMapping("/contracts/{contractId}/items/new")
	public String initAddItemForm(@PathVariable long contractId, @RequestParam int ownerId, Model model) {
		Contract contract = contractRepository.findById(contractId).orElseThrow();
		model.addAttribute("contract", contract);
		model.addAttribute("items", storage.findAll());
		model.addAttribute("ownerId", ownerId);
		return "contracts/addItemForm";
	}

	@PostMapping("/contracts/{contractId}/items/new")
	public String processAddItem(@PathVariable long contractId, @RequestParam int itemId, @RequestParam int ownerId) {
		Contract contract = contractRepository.findById(contractId).orElseThrow();
		Item item = storage.findById(itemId);
		contractHandler.useItem(item, contract);
		return "redirect:/owners/" + ownerId;
	}

}
