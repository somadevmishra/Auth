package com.slp.auth.records;

import jakarta.validation.constraints.NotBlank;

public record LoginRecord(@NotBlank (message = "User name cannot be blank")
                          String userName,
                          @NotBlank (message = "Password cannot be blank")
                          String password) {
}
