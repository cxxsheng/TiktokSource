package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Flag implements WireEnum {
    None(0),
    ACK(1),
    Data(2),
    Sync(3),
    Poll(4),
    FIN(5);

    public static final ProtoAdapter<Flag> ADAPTER = new EnumAdapter<Flag>() { // from class: com.bytedance.sync.v4.protocal.Flag.ProtoAdapter_Flag
        @Override // com.squareup.wire.EnumAdapter
        public Flag fromValue(int i) {
            return Flag.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Flag fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return null;
                            }
                            return FIN;
                        }
                        return Poll;
                    }
                    return Sync;
                }
                return Data;
            }
            return ACK;
        }
        return None;
    }

    Flag(int i) {
        this.value = i;
    }
}
