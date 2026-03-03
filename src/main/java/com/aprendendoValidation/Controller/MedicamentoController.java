package com.aprendendoValidation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aprendendoValidation.Entity.Medicamento;
import com.aprendendoValidation.Service.MedicamentoService;



@RestController
@RequestMapping("/medicamento")
public class MedicamentoController {

	@Autowired
	private MedicamentoService medicamentoService;

	public MedicamentoController(MedicamentoService medicamentoService) {
		this.medicamentoService = medicamentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> buscarMedicamentoId(@PathVariable Long id) {
		Medicamento medicamento = medicamentoService.buscarMedicamentoPorId(id);
		if (medicamento != null) {
			return ResponseEntity.ok(medicamento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Medicamento>> buscarTodosMedicamentos() {
		List<Medicamento> medicamento = medicamentoService.buscarTodosMedicamentos();
		return ResponseEntity.ok(medicamento);
	}

	@PostMapping("/")
	public ResponseEntity<Medicamento> salvaMedicamento(@RequestBody Medicamento medicamento) {
		Medicamento saveMedicamento = medicamentoService.salvarMedicamento(medicamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveMedicamento);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Medicamento> alteraMedicamento(@PathVariable Long id, @RequestBody Medicamento medicamento) {
		Medicamento atualizaMedicamento = medicamentoService.atualizarMedicamento(id, medicamento);
		if (atualizaMedicamento != null) {
			return ResponseEntity.ok(atualizaMedicamento); // Retorna o produto atualizado
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Medicamento> apagaMedicamento(@PathVariable Long id) {
		boolean apagaMedicamento = medicamentoService.apagarMedicamento(id);
		if (apagaMedicamento) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}
}
