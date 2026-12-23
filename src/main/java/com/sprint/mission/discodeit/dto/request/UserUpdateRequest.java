package com.sprint.mission.discodeit.dto.request;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;

public record UserUpdateRequest(
        String newUsername,
        @Email
        String newEmail,
        @Length(min = 7)
        String newPassword
) {

}
