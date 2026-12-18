package com.example.banksystem.Controller;


import com.example.banksystem.Api.ApiResponse;
import com.example.banksystem.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomersController {


        ArrayList<Customers> customersList = new ArrayList<>();

        @GetMapping("/get")
        public ArrayList<Customers> getCustomers(){

            return customersList;

        }

        @PostMapping("/add")
        public ApiResponse addCustomers(@RequestBody Customers customer){

            customersList.add(customer);

            return new ApiResponse("customer added successfully");

        }

        @PutMapping("/update/{index}")
        public ApiResponse updateCustomers(@PathVariable int index,@RequestBody Customers customer){

            customersList.set(index,customer);

            return new ApiResponse("customer updated successfully");
        }

        @DeleteMapping("/delete/{index}")
        public ApiResponse deleteCustomers(@PathVariable int index){

            customersList.remove(index);

            return new ApiResponse("customer deleted successfully");
        }

        // extra end point


        @PutMapping("/deposit/{index}/{balance}")
        public ApiResponse depositMoney(@PathVariable int index,@PathVariable double balance){

                customersList.get(index).setBalance(balance + customersList.get(index).getBalance());


                return new ApiResponse("deposit successfully");
            }

        @PutMapping("/withdraw/{index}/{balance}")
        public ApiResponse withdrawMoney(@PathVariable int index,@PathVariable double balance){


            if(balance <= customersList.get(index).getBalance()){
                customersList.get(index).setBalance(customersList.get(index).getBalance()- balance);

                return new ApiResponse("withdraw successfully");
            }else{
                return new ApiResponse("balance not enough");
            }

        }









}
