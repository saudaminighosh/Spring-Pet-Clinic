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

import de.tud.st.springpetclinic.medication.services.ContractHandler;
import de.tud.st.springpetclinic.medication.services.ContractRepository;
import de.tud.st.springpetclinic.owner.owner.OwnerRepository;
import de.tud.st.springpetclinic.system.storage.Storage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.Map;
import de.tud.st.springpetclinic.medication.services.Contract;
import de.tud.st.springpetclinic.owner.owner.Owner;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.ArrayList;

/**
 * @author Karl Kegel
 */
@Controller
public class ContractController {

	// autowired components, you can expect them to be available at runtime:
	private final ContractRepository contractRepository;

	private final ContractHandler contractHandler;

	private final Storage storage;

	private final OwnerRepository ownerRepository;

	// Constructor is used for injection
	public ContractController(ContractRepository contractRepository, ContractHandler contractHandler, Storage storage,
			OwnerRepository ownerRepository) {
		this.contractRepository = contractRepository;
		this.contractHandler = contractHandler;
		this.storage = storage;
		this.ownerRepository = ownerRepository;
	}

	@GetMapping("/contracts.html")
	public String showContracts(Model model) {
<<<<<<< HEAD

		// TODO Task 1.a, USE ContractHandler.calculateCurrentPriceSum(...)

=======
>>>>>>> main
		var owners = ownerRepository.findAllNotPaged();

		Map<Long, Double> priceSums = new HashMap<>();
		for (var owner : owners) {
			if (owner.bookedServices != null) { // add this safety check
				for (var contract : owner.bookedServices) {
					double price = contractHandler.calculateCurrentPriceSum(contract);
					priceSums.put(contract.getId(), price);
				}
			}
		}
		model.addAttribute("listContracts", owners);
		model.addAttribute("priceSums", priceSums);
		return "contracts/contractsList";
	}

	@GetMapping("/contracts/details.html")
	public String showContractDetails(@RequestParam int contractId, Model model) {
		var contract = contractRepository.findById(contractId);
		if (contract.isPresent()) {
			model.addAttribute("contract", contract.get());
		}
		return "contracts/contractDetails";
	}

		// TODO Task 1.b Show details of contract
	@GetMapping("/contracts/new")
	public String showNewContractForm(@RequestParam int ownerId, Model model) {
		Owner owner = ownerRepository.findById(ownerId);
		model.addAttribute("owner", owner);
		model.addAttribute("contract", new Contract("", 0.0, "", new ArrayList<>()));
		return "contracts/newContract";
	}

	@PostMapping("/contracts/new")
	public String addContract(@RequestParam int ownerId, @RequestParam String name, @RequestParam String description,
			@RequestParam double basePrice, Model model) {
		Owner owner = ownerRepository.findById(ownerId);
		Contract contract = new Contract(description, basePrice, name, new ArrayList<>());
		owner.bookedServices.add(contract);
		ownerRepository.save(owner);
		return "redirect:/contracts.html";
	}

}
