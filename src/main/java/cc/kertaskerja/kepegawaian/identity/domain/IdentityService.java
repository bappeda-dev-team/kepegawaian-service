package cc.kertaskerja.kepegawaian.identity.domain;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Set;

public interface IdentityService {
    CreateUserResult createUser(@Valid CreateIdentityRequest request);

    void updateUser(String userId,@Valid  UpdateIdentityRequest request);

    void disableUser(String userId);

    void enableUser(String userId);

    void resetPassword(String userId, String password, boolean temporary);

    void assignRoles(String userId, Set<String> roles);

    List<User> getUsers();
}
