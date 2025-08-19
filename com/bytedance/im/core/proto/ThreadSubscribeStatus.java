package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ThreadSubscribeStatus implements WireEnum {
    DEFAULT(0),
    SUBSCRIBED(1),
    UNSUBSCRIBED(2);

    public static final ProtoAdapter<ThreadSubscribeStatus> ADAPTER = new EnumAdapter<ThreadSubscribeStatus>() { // from class: com.bytedance.im.core.proto.ThreadSubscribeStatus.ProtoAdapter_ThreadSubscribeStatus
        @Override // com.squareup.wire.EnumAdapter
        public ThreadSubscribeStatus fromValue(int i) {
            return ThreadSubscribeStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ThreadSubscribeStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return UNSUBSCRIBED;
            }
            return SUBSCRIBED;
        }
        return DEFAULT;
    }

    ThreadSubscribeStatus(int i) {
        this.value = i;
    }
}
