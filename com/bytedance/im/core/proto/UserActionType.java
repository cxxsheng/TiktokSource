package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes29.dex */
public enum UserActionType implements WireEnum {
    ENTER_CONVERSATION(1),
    EXIT_CONVERSATION(2);

    public static final ProtoAdapter<UserActionType> ADAPTER = new EnumAdapter<UserActionType>() { // from class: com.bytedance.im.core.proto.UserActionType.ProtoAdapter_UserActionType
        @Override // com.squareup.wire.EnumAdapter
        public UserActionType fromValue(int i) {
            return UserActionType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static UserActionType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return EXIT_CONVERSATION;
        }
        return ENTER_CONVERSATION;
    }

    UserActionType(int i) {
        this.value = i;
    }
}
