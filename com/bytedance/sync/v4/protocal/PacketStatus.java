package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum PacketStatus implements WireEnum {
    Full(0),
    OnlySave(1);

    public static final ProtoAdapter<PacketStatus> ADAPTER = new EnumAdapter<PacketStatus>() { // from class: com.bytedance.sync.v4.protocal.PacketStatus.ProtoAdapter_PacketStatus
        @Override // com.squareup.wire.EnumAdapter
        public PacketStatus fromValue(int i) {
            return PacketStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static PacketStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return OnlySave;
        }
        return Full;
    }

    PacketStatus(int i) {
        this.value = i;
    }
}
