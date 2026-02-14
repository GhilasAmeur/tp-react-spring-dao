package com.react.react_native;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User user){
       return  this.userRepository.save(user);
    }

    public User getUser(String email, String password){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email incorrect."));
        if(!user.getPassword().equals(password)){
            throw new RuntimeException("Mot de passe incorrect.");
        }
        return user;


    }
    public User updatePassword(User user){

        User userToUpdate = this.userRepository.findByEmail(user.getEmail()).orElseThrow(()
                -> new RuntimeException("Utilisateur n'existe pas."));
        userToUpdate.setPassword(user.getPassword());
        return this.userRepository.save(userToUpdate);
    }

    public User updateUser(Long id, User user){
        User userToUpdate = this.userRepository.findById(id).orElseThrow(()
                -> new RuntimeException("Utilisateur n'existe pas."));

        userToUpdate.setNom(user.getNom());
        userToUpdate.setEmail(user.getEmail());
        return this.userRepository.save(userToUpdate);
    }

    public void deleteUser(Long id){

        this.userRepository.deleteById(id);
    }


}
