package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MessagePriority implements WireEnum {
    LOW(0),
    NORMAL(1),
    HIGH(2);

    public static final ProtoAdapter<MessagePriority> ADAPTER = new EnumAdapter<MessagePriority>() { // from class: com.bytedance.im.core.proto.MessagePriority.ProtoAdapter_MessagePriority
        @Override // com.squareup.wire.EnumAdapter
        public MessagePriority fromValue(int i) {
            return MessagePriority.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MessagePriority fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return HIGH;
            }
            return NORMAL;
        }
        return LOW;
    }

    MessagePriority(int i) {
        this.value = i;
    }
}
