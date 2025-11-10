package com.mindproen.mindproen.Service;

import com.mindproen.mindproen.Entity.Employees;

import java.util.List;

public interface EmployeeDepartmentService {

     public List<Employees> getemployeesByfilter(String department , long salary);

}
