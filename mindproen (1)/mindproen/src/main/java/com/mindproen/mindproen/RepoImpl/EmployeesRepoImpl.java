package com.mindproen.mindproen.RepoImpl;

import com.mindproen.mindproen.Entity.Employees;
import com.mindproen.mindproen.Repo.EmployeeDepaRepo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
@Repository
public class EmployeesRepoImpl {
    private final EntityManager entityManager;
    @Autowired

    public EmployeesRepoImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    public List<Employees> getemployeesByfilter(String department , long salary){
        String jpal="select * from employees  where employees.department = ? and employees.salary >= ?";
        List<Employees> getList= entityManager.createNativeQuery(jpal).setParameter("department", department).setParameter("salary", salary).getResultList();
       if(getList !=null && !getList.isEmpty()){
           return getList;
       }
       return null;
    }

    public boolean isSafeDeleted(long isdeleted) {
        String jpal="update employees IsDeleted  = 1 where employeeid  = ?";
        Query result =entityManager.createNativeQuery(jpal);
        result.setParameter("isdeleted",isdeleted);
        return true;
    }
}
