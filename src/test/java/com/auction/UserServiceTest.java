import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.auction.models.User;
import com.auction.repositories.UserRepository;
import com.auction.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

public class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setUsername("testUser");
        user.setPassword("password");
        user.setRole("USER");
    }

    @Test
    public void testRegisterUser() {
        when(userRepository.save(any(User.class))).thenReturn(user);
        User registeredUser = userService.registerUser(user);
        assertNotNull(registeredUser);
        assertEquals("testUser", registeredUser.getUsername());
    }

    @Test
    public void testLoginUser() {
        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(user));
        // Mocking password encoder is also needed for real auth, but assuming it matches for simplicity or mocks
        Optional<User> loggedInUser = userService.loginUser("testUser", "password");
        assertTrue(loggedInUser.isPresent());
        assertEquals("testUser", loggedInUser.get().getUsername());
    }

    @Test
    public void testLoginUserInvalidPassword() {
        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(user));
        Optional<User> loggedInUser = userService.loginUser("testUser", "wrongPassword");
        assertFalse(loggedInUser.isPresent());
    }

    @Test
    public void testLoginUserNotFound() {
        when(userRepository.findByUsername("nonExistentUser")).thenReturn(Optional.empty());
        Optional<User> loggedInUser = userService.loginUser("nonExistentUser", "password");
        assertFalse(loggedInUser.isPresent());
    }
}