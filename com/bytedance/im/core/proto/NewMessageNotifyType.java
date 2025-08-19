package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum NewMessageNotifyType implements WireEnum {
    PER_USER(1),
    PER_CONVERSATION(2),
    PER_THREAD(3);

    public static final ProtoAdapter<NewMessageNotifyType> ADAPTER = new EnumAdapter<NewMessageNotifyType>() { // from class: com.bytedance.im.core.proto.NewMessageNotifyType.ProtoAdapter_NewMessageNotifyType
        @Override // com.squareup.wire.EnumAdapter
        public NewMessageNotifyType fromValue(int i) {
            return NewMessageNotifyType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static NewMessageNotifyType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return PER_THREAD;
            }
            return PER_CONVERSATION;
        }
        return PER_USER;
    }

    NewMessageNotifyType(int i) {
        this.value = i;
    }
}
