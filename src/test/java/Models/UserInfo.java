package Models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class UserInfo {
    private String name;
    private String secondName;
    private String lastName;
    private String phone;
    private String position;
}
