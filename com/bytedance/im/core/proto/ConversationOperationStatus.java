package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ConversationOperationStatus implements WireEnum {
    OP_SUCCEED(0),
    REJECTED(1),
    PARTLY_REJECTED(2),
    APPLY_REJECTED(3),
    APPLY_SUCCEED(4),
    TOUCH_LIMITS(5),
    MORE_THAN_USER_CONVERSATION_COUNT_LIMITS(6),
    MEMBER_IS_BLOCK(7),
    MASS_CONV_TOUCH_LIMIT(8),
    NOT_FOUND(9);

    public static final ProtoAdapter<ConversationOperationStatus> ADAPTER = new EnumAdapter<ConversationOperationStatus>() { // from class: com.bytedance.im.core.proto.ConversationOperationStatus.ProtoAdapter_ConversationOperationStatus
        @Override // com.squareup.wire.EnumAdapter
        public ConversationOperationStatus fromValue(int i) {
            return ConversationOperationStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConversationOperationStatus fromValue(int i) {
        switch (i) {
            case 0:
                return OP_SUCCEED;
            case 1:
                return REJECTED;
            case 2:
                return PARTLY_REJECTED;
            case 3:
                return APPLY_REJECTED;
            case 4:
                return APPLY_SUCCEED;
            case 5:
                return TOUCH_LIMITS;
            case 6:
                return MORE_THAN_USER_CONVERSATION_COUNT_LIMITS;
            case 7:
                return MEMBER_IS_BLOCK;
            case 8:
                return MASS_CONV_TOUCH_LIMIT;
            case 9:
                return NOT_FOUND;
            default:
                return null;
        }
    }

    ConversationOperationStatus(int i) {
        this.value = i;
    }
}
