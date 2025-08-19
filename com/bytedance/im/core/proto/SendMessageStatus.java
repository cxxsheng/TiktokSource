package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum SendMessageStatus implements WireEnum {
    SEND_SUCCEED(0),
    USER_NOT_IN_CONVERSATION(1),
    CHECK_CONV_NOT_PASS(2),
    CHECK_MSG_NOT_PASS(3),
    CHECK_MSG_NOT_PASS_BUT_SELF_VISIBLE(4),
    USER_HAS_BEEN_BLOCKED(5),
    CHECK_SUB_CONV_STATUS_ERROR(6),
    CHECK_CONVERSATION_NOT_FOUND(7);

    public static final ProtoAdapter<SendMessageStatus> ADAPTER = new EnumAdapter<SendMessageStatus>() { // from class: com.bytedance.im.core.proto.SendMessageStatus.ProtoAdapter_SendMessageStatus
        @Override // com.squareup.wire.EnumAdapter
        public SendMessageStatus fromValue(int i) {
            return SendMessageStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SendMessageStatus fromValue(int i) {
        switch (i) {
            case 0:
                return SEND_SUCCEED;
            case 1:
                return USER_NOT_IN_CONVERSATION;
            case 2:
                return CHECK_CONV_NOT_PASS;
            case 3:
                return CHECK_MSG_NOT_PASS;
            case 4:
                return CHECK_MSG_NOT_PASS_BUT_SELF_VISIBLE;
            case 5:
                return USER_HAS_BEEN_BLOCKED;
            case 6:
                return CHECK_SUB_CONV_STATUS_ERROR;
            case 7:
                return CHECK_CONVERSATION_NOT_FOUND;
            default:
                return null;
        }
    }

    SendMessageStatus(int i) {
        this.value = i;
    }
}
