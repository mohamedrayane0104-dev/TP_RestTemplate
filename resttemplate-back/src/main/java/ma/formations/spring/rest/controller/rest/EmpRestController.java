package ma.formations.spring.rest.controller.rest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.formations.spring.rest.domaine.EmpVo;
import ma.formations.spring.rest.service.IService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@AllArgsConstructor
public class EmpRestController {
    private final IService service;

    @GetMapping(value = "/rest/emp", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getAll() {
        return service.getEmployees();
    }

    @GetMapping(value = "/rest/emp/id/{id}")
    public ResponseEntity<Object> getEmpById(@PathVariable(value = "id") Long empVoId) {
        EmpVo empVoFound = service.getEmpById(empVoId);
        if (empVoFound == null) {
            return new ResponseEntity<>("employee doesn't exist", HttpStatus.OK);
        }
        return new ResponseEntity<>(empVoFound, HttpStatus.OK);
    }

    @GetMapping(value = "/rest/emp/name/{name}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getAll(@PathVariable(value = "name") String name) {
        return service.findEmployeesByName(name);
    }

    @GetMapping(value = "/rest/emp/salary/{salary}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getBySalary(@PathVariable Double salary) {
        return service.findBySalary(salary);
    }

    @GetMapping(value = "/rest/emp/fonction/{fonction}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getByFonction(@PathVariable String fonction) {
        return service.findByFonction(fonction);
    }

    @GetMapping(value = "/rest/emp/salary/{salary}/fonction/{fonction}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getBySalaryAndFonction(@PathVariable Double salary, @PathVariable String fonction) {
        return service.findBySalaryAndFonction(salary, fonction);
    }

    @GetMapping(value = "/rest/emp/max/salary", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<Object> getMaxSalaryEmp() {
        EmpVo empVo = service.getEmpHavaingMaxSalary();
        if (empVo == null) {
            return new ResponseEntity<>("no employee found", HttpStatus.OK);
        }
        return new ResponseEntity<>(empVo, HttpStatus.OK);
    }

    @GetMapping(value = "/rest/emp/page/{pageId}/{size}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> getByPage(@PathVariable int pageId, @PathVariable int size) {
        return service.findAll(pageId, size);
    }

    @PostMapping(value = "/rest/emp")
    public ResponseEntity<Object> createEmp(@Valid @RequestBody EmpVo empVo) {
        service.save(empVo);
        return new ResponseEntity<>("employee is created successfully", HttpStatus.CREATED);
    }

    @PutMapping(value = "/rest/emp/{id}")
    public ResponseEntity<Object> updateEmp(@PathVariable(name = "id") Long empVoId, @RequestBody EmpVo empVo) {
        EmpVo empVoFound = service.getEmpById(empVoId);
        if (empVoFound == null) {
            return new ResponseEntity<>("employee doesn't exist", HttpStatus.OK);
        }
        empVo.setId(empVoId);
        service.save(empVo);
        return new ResponseEntity<>("Employee is updated successsfully", HttpStatus.OK);
    }

    @DeleteMapping(value = "/rest/emp/{id}")
    public ResponseEntity<Object> deleteEmp(@PathVariable(name = "id") Long empVoId) {
        EmpVo empVoFound = service.getEmpById(empVoId);
        if (empVoFound == null) {
            return new ResponseEntity<>("employee doesn't exist", HttpStatus.OK);
        }
        service.delete(empVoId);
        return new ResponseEntity<>("Employee is deleted successsfully", HttpStatus.OK);
    }

    @DeleteMapping(value = "/rest/emp")
    public ResponseEntity<Object> deleteAll() {
        service.deleteAll();
        return new ResponseEntity<>("All employees are deleted successsfully", HttpStatus.OK);
    }

    @GetMapping(value = "/rest/sort/{fieldName}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> sortBy(@PathVariable String fieldName) {
        return service.sortBy(fieldName);
    }

    @GetMapping(value = "/rest/sort/{fieldName1}/{fieldName2}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public List<EmpVo> sortByBis(@PathVariable String fieldName1, @PathVariable String fieldName2) {
        return service.sortBy(fieldName1, fieldName2);
    }
}
