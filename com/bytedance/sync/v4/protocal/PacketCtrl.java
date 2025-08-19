package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum PacketCtrl implements WireEnum {
    Noop(0),
    NeedFin(1);

    public static final ProtoAdapter<PacketCtrl> ADAPTER = new EnumAdapter<PacketCtrl>() { // from class: com.bytedance.sync.v4.protocal.PacketCtrl.ProtoAdapter_PacketCtrl
        @Override // com.squareup.wire.EnumAdapter
        public PacketCtrl fromValue(int i) {
            return PacketCtrl.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static PacketCtrl fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return NeedFin;
        }
        return Noop;
    }

    PacketCtrl(int i) {
        this.value = i;
    }
}
