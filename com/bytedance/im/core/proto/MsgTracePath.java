package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MsgTracePath implements WireEnum {
    FROM_UNKNOWN(0),
    FROM_FRONTIER(1),
    FROM_HTTP(2),
    FROM_SERVER(3);

    public static final ProtoAdapter<MsgTracePath> ADAPTER = new EnumAdapter<MsgTracePath>() { // from class: com.bytedance.im.core.proto.MsgTracePath.ProtoAdapter_MsgTracePath
        @Override // com.squareup.wire.EnumAdapter
        public MsgTracePath fromValue(int i) {
            return MsgTracePath.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MsgTracePath fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return FROM_SERVER;
                }
                return FROM_HTTP;
            }
            return FROM_FRONTIER;
        }
        return FROM_UNKNOWN;
    }

    MsgTracePath(int i) {
        this.value = i;
    }
}
