package com.mindproen.mindproen.ServiceImpl;

import com.mindproen.mindproen.Entity.Employees;
import com.mindproen.mindproen.Repo.EmployeeDepaRepo;
import com.mindproen.mindproen.RepoImpl.EmployeesRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployessServiceImpl {
    private final EmployeesRepoImpl employeeDepaRepo;
    @Autowired

    public EmployessServiceImpl(EmployeesRepoImpl employeeDepaRepo){
        this.employeeDepaRepo = employeeDepaRepo;
    }

    public List<Employees> getemployeesByfilter(String department , long salary){

        List<Employees> getList= this.employeeDepaRepo.getemployeesByfilter(department , salary);
        if(getList !=null && !getList.isEmpty()){
            return getList;
        }
        return null;
    }

    public void isSafedeleted(long isdeleted) {
        this.employeeDepaRepo.isSafeDeleted(isdeleted);
    }
}
