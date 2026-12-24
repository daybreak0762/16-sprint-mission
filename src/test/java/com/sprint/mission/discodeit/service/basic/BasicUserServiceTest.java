package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.dto.data.UserDto;
import com.sprint.mission.discodeit.dto.request.UserCreateRequest;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.mapper.UserMapper;
import com.sprint.mission.discodeit.repository.BinaryContentRepository;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.repository.UserStatusRepository;
import com.sprint.mission.discodeit.storage.BinaryContentStorage;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class BasicUserServiceTest {

    @Mock
    UserRepository userRepository;
    @Mock
    UserStatusRepository userStatusRepository;
    @Mock
    UserMapper userMapper;
    @Mock
    BinaryContentRepository binaryContentRepository;
    @Mock
    BinaryContentStorage binaryContentStorage;

    @InjectMocks
    BasicUserService userService;


    @Test
    @DisplayName("사용자 생성 성공 테스트")
    void createUserSuccess() {
        // given
        UserCreateRequest request =
                new UserCreateRequest("tester", "test@test.com", "password123");
        UserDto expected =
                new UserDto(UUID.randomUUID(), "tester", "test@test.com", null, true);

        given(userRepository.existsByEmail("test@test.com")).willReturn(false);
        given(userRepository.existsByUsername("tester")).willReturn(false);
        given(userMapper.toDto(any(User.class))).willReturn(expected);

        // when
        UserDto result = userService.create(request, Optional.empty());

        // then
        assertThat(result).isEqualTo(expected);
        then(userRepository).should().save(any(User.class));
        then(binaryContentStorage).shouldHaveNoInteractions();
    }

}