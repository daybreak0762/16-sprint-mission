package com.sprint.mission.discodeit.dto.request;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UserCreateRequest(
        @NotNull
        String username,
        @NotNull
        @Email
        String email,
        @NotNull
        @Length(min = 7)
        String password
) {}
