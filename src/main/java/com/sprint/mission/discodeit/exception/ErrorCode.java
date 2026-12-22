package com.sprint.mission.discodeit.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // 사용자
    USER_NOT_FOUND(404, "해당 사용자를 찾을 수 없습니다."),
    DUPLICATE_USER_EMAIL(409, "해당 이메일이 이미 사용중입니다."),
    DUPLICATE_USER_NAME(409, "해당 이름을 사용중입니다."),

    // 채널
    CHANNEL_NOT_FOUND(404, "해당 채널을 찾을 수 없습니다."),
    PRIVATE_CHANNEL_UPDATE(400, "비공개 채널은 수정할 수 없습니다."),

    // 메세지
    MESSAGE_NOT_FOUND(404, "해당 메세지를 찾을 수 없습니다."),

    // 첨부파일
    CONTENT_NOT_FOUND(404, "해당 파일을 찾을 수 없습니다."),

    // 읽음 상태
    READSTATUS_NOT_FOUND(404, "해당 읽음 상태를 찾을 수 없습니다."),
    DUPLICATE_READSTATUS(409, "해당 읽음 상태가 이미 존재합니다."),

    // 사용자 상태
    USERSTATUS_NOT_FOUND(404, "해당 유저 상태를 찾을 수 없습니다."),
    DUPLICATE_USERSTATUS(409, "해당 유저 상태가 이미 존재합니다."),

    // 인증
    PASSWORD_UNCORRECT(400, "로그인에 실패하였습니다.");

    int statusCode;
    String message;

    ErrorCode(int code, String message) {
        this.statusCode = code;
        this.message = message;
    }
}
