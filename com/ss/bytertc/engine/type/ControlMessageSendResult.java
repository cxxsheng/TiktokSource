package com.ss.bytertc.engine.type;

/* loaded from: classes45.dex */
public enum ControlMessageSendResult {
    CONTROL_MESSAGE_SEND_RESULT_SUCCESS(0),
    CONTROL_MESSAGE_SEND_RESULT_TIMEOUT(1),
    CONTROL_MESSAGE_SEND_RESULT_POST_PROCESS_PARSE_ERROR(2),
    CONTROL_MESSAGE_SEND_RESULT_NOT_JOIN(100),
    CONTROL_MESSAGE_SEND_RESULT_EXCEED_MAX_LENGTH(103),
    USER_MESSAGE_SEND_RESULT_UNKNOWN(1000);

    public int value;

    public int value() {
        return this.value;
    }

    public static ControlMessageSendResult fromId(int i) {
        for (ControlMessageSendResult controlMessageSendResult : values()) {
            if (controlMessageSendResult.value() == i) {
                return controlMessageSendResult;
            }
        }
        return null;
    }

    ControlMessageSendResult(int i) {
        this.value = i;
    }
}
