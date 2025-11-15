package restapi;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.ExampleModel;

@RestController
@RequestMapping("example/api")
public class ExampleApi {

	@GetMapping("get")
	private void getData() {
		// TODO Auto-generated method stub

	}
	
	@PostMapping("save")
	private void saveData(@RequestBody ExampleModel example) {
		// TODO Auto-generated method stub

	}
	
	@PutMapping("update")
	private void updateData(@RequestBody ExampleModel examplew) {
		// TODO Auto-generated method stub

	}
	
	@DeleteMapping("/id")
	private void dataData(@PathVariable id) {
		// TODO Auto-generated method stub

	}
}
