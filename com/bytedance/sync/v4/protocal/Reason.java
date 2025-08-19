package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Reason implements WireEnum {
    Def(0),
    Init(1),
    Ping(2),
    Switch(3),
    ReConnect(4),
    DataAck(5),
    DataLost(6),
    HttpPollCtrl(7),
    HttpPollBiz(8),
    BackgroundPing(9);

    public static final ProtoAdapter<Reason> ADAPTER = new EnumAdapter<Reason>() { // from class: com.bytedance.sync.v4.protocal.Reason.ProtoAdapter_Reason
        @Override // com.squareup.wire.EnumAdapter
        public Reason fromValue(int i) {
            return Reason.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Reason fromValue(int i) {
        switch (i) {
            case 0:
                return Def;
            case 1:
                return Init;
            case 2:
                return Ping;
            case 3:
                return Switch;
            case 4:
                return ReConnect;
            case 5:
                return DataAck;
            case 6:
                return DataLost;
            case 7:
                return HttpPollCtrl;
            case 8:
                return HttpPollBiz;
            case 9:
                return BackgroundPing;
            default:
                return null;
        }
    }

    Reason(int i) {
        this.value = i;
    }
}
