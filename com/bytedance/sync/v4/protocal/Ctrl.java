package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Ctrl implements WireEnum {
    Default(0),
    HttpPoll(1),
    HeartbeatPong(2),
    NeedStop(4),
    NeedAck(8),
    NeedData(16);

    public static final ProtoAdapter<Ctrl> ADAPTER = new EnumAdapter<Ctrl>() { // from class: com.bytedance.sync.v4.protocal.Ctrl.ProtoAdapter_Ctrl
        @Override // com.squareup.wire.EnumAdapter
        public Ctrl fromValue(int i) {
            return Ctrl.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Ctrl fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 8) {
                            if (i != 16) {
                                return null;
                            }
                            return NeedData;
                        }
                        return NeedAck;
                    }
                    return NeedStop;
                }
                return HeartbeatPong;
            }
            return HttpPoll;
        }
        return Default;
    }

    Ctrl(int i) {
        this.value = i;
    }
}
