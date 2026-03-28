package bangkok.exam.service;

import bangkok.exam.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private Long idCounter = 11L;

    public UserService() {
        users.put(1L, new User(1L, "Leanne Graham", "Bret", "Sincere@april.biz", "1-770-736-8031 x56442", "hildegard.org"));
        users.put(2L, new User(2L, "Ervin Howell", "Antonette", "Shanna@melissa.tv", "010-692-6593 x09125", "anastasia.net"));
        users.put(3L, new User(3L, "Clementine Bauch", "Samantha", "Nathan@yesenia.net", "1-463-123-4447", "ramiro.info"));
        users.put(4L, new User(4L, "Patricia Lebsack", "Karianne", "Julianne.OConner@kory.org", "493-170-9623 x156", "kale.biz"));
        users.put(5L, new User(5L, "Chelsey Dietrich", "Kamren", "Lucio_Hettinger@annie.ca", "(254)954-1289", "demarco.info"));
        users.put(6L, new User(6L, "Mrs. Dennis Schulist", "Leopoldo_Corkery", "Karley_Dach@jasper.info", "1-477-935-8478 x6430", "ola.org"));
        users.put(7L, new User(7L, "Kurtis Weissnat", "Elwyn.Skiles", "Telly.Hoeger@billy.biz", "210.067.6132", "elvis.io"));
        users.put(8L, new User(8L, "Nicholas Runolfsdottir V", "Maxime_Nienow", "Sherwood@rosamond.me", "586.493.6943 x140", "jacynthe.com"));
        users.put(9L, new User(9L, "Glenna Reichert", "Delphine", "Chaim_McDermott@dana.io", "(775)976-6794 x41206", "conrad.com"));
        users.put(10L, new User(10L, "Clementina DuBuque", "Moriah.Stanton", "Rey.Padberg@karina.biz", "024-648-3804", "ambrose.net"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    public User createUser(User user) {
        user.setId(idCounter);
        idCounter++;
        users.put(user.getId(), user);
        return user;
    }

    public Optional<User> updateUser(Long id, User userDetails) {
        if (!users.containsKey(id)) return Optional.empty();

        userDetails.setId(id);
        users.put(id, userDetails);
        return Optional.of(userDetails);
    }

    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }
}
