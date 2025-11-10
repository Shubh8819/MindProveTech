package com.mindproen.mindproen.Repo;

import com.mindproen.mindproen.Entity.Employees;

import java.util.List;

public interface EmployeeDepaRepo {

    public List<Employees> getemployeesByfilter(String department , long salary);
}
