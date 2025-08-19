package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes6.dex */
public enum MessageStatus implements WireEnum {
    AVAILABLE(0),
    NOT_EXIST(1),
    INVISIBLE(2),
    RECALLED(3),
    DELETED(4);

    public static final ProtoAdapter<MessageStatus> ADAPTER = new EnumAdapter<MessageStatus>() { // from class: com.bytedance.im.core.proto.MessageStatus.ProtoAdapter_MessageStatus
        @Override // com.squareup.wire.EnumAdapter
        public MessageStatus fromValue(int i) {
            return MessageStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MessageStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return DELETED;
                    }
                    return RECALLED;
                }
                return INVISIBLE;
            }
            return NOT_EXIST;
        }
        return AVAILABLE;
    }

    MessageStatus(int i) {
        this.value = i;
    }
}
