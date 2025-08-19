package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MessageDirection implements WireEnum {
    OLDER(1),
    NEWER(2),
    FROM_LATEST(3);

    public static final ProtoAdapter<MessageDirection> ADAPTER = new EnumAdapter<MessageDirection>() { // from class: com.bytedance.im.core.proto.MessageDirection.ProtoAdapter_MessageDirection
        @Override // com.squareup.wire.EnumAdapter
        public MessageDirection fromValue(int i) {
            return MessageDirection.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MessageDirection fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return FROM_LATEST;
            }
            return NEWER;
        }
        return OLDER;
    }

    MessageDirection(int i) {
        this.value = i;
    }
}
