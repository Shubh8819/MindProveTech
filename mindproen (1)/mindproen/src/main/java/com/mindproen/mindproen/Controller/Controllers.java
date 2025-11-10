package com.mindproen.mindproen.Controller;

import com.mindproen.mindproen.Entity.Employees;
import com.mindproen.mindproen.Service.EmployeeDepartmentService;
import com.mindproen.mindproen.ServiceImpl.EmployessServiceImpl;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/getdatafromtable")
@RestController
public class Controllers {
    private final EmployessServiceImpl employeeDepartmentService;
    @Autowired

    public Controllers(EmployessServiceImpl employeeDepartmentService){
        this.employeeDepartmentService = employeeDepartmentService;
    }
    @RequestMapping("/test/{department}")
    public String test(@PathVariable(value = "department" ) String department ){
        System.out.println("department : "+department);

        return "test";
    }
    @RequestMapping("/employees/{department}/{salary}")
    public List<Employees> getFilterList(@PathVariable(name = "department" ) String department , @PathVariable(name ="salary" ) long salary){
        System.out.println("department : "+department +" salary : "+salary);
        return this.employeeDepartmentService.getemployeesByfilter(department,salary);
    }

    @PutMapping("/{isDeletedid}")
    public boolean isDeleted(@PathVariable(value = "isDeletedid") long isDeletedid){
        System.out.println("isDeletedid : "+isDeletedid);
//        long a=Long.parseLong(isDeletedid);
        this.employeeDepartmentService.isSafedeleted(isDeletedid);
        return true;
    }
}
