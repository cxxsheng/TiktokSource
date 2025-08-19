package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum SendType implements WireEnum {
    BY_CONVERSATION(0),
    BY_USER(1);

    public static final ProtoAdapter<SendType> ADAPTER = new EnumAdapter<SendType>() { // from class: com.bytedance.im.core.proto.SendType.ProtoAdapter_SendType
        @Override // com.squareup.wire.EnumAdapter
        public SendType fromValue(int i) {
            return SendType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SendType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return BY_USER;
        }
        return BY_CONVERSATION;
    }

    SendType(int i) {
        this.value = i;
    }
}
