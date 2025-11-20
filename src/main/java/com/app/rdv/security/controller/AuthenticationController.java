package com.app.rdv.security.controller;

import com.app.rdv.security.entities.AppRole;
import com.app.rdv.security.entities.AppUser;
import com.app.rdv.security.service.IServiceAuthentication;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/register/")
public class AuthenticationController {

     IServiceAuthentication iServiceAuthentication;

    @PostMapping("appuser")
    public ResponseEntity<?> adduser(@RequestBody AppUser appUser){
        AppUser appUser1 = iServiceAuthentication.createAppUser(appUser);
        if(appUser1!=null)
            return new ResponseEntity<>(appUser1, HttpStatus.CREATED);
        else
            return new ResponseEntity<>("User exit with username "+ appUser.getUsername(),HttpStatus.NOT_ACCEPTABLE);
    }

    @PostMapping("approle")
    public ResponseEntity<?> addrole(@RequestBody AppRole appRole){

        AppRole appRole1= iServiceAuthentication.createAppRole(appRole);
        if(appRole1!=null)
            return new ResponseEntity<>(appRole1, HttpStatus.CREATED);
        else
            return new ResponseEntity<>("Role " + appRole.getRole() + " exists",HttpStatus.NOT_ACCEPTABLE);
    }

    @PostMapping ("roletouser")
    public ResponseEntity<String> addRoleToUser(@RequestParam String username, @RequestParam String role){
        if(iServiceAuthentication.addRoleToUser(username,role))
            return new ResponseEntity<>("Role " + role + " affected to " + username, HttpStatus.CREATED);
        else
            return new ResponseEntity<>("Role still affected " + role, HttpStatus.NOT_ACCEPTABLE);
    }
}
