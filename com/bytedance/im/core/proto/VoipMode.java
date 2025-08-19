package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum VoipMode implements WireEnum {
    VOIP_MODE_DOUBLE(0),
    VOIP_MODE_MULTIPLAYER(1);

    public static final ProtoAdapter<VoipMode> ADAPTER = new EnumAdapter<VoipMode>() { // from class: com.bytedance.im.core.proto.VoipMode.ProtoAdapter_VoipMode
        @Override // com.squareup.wire.EnumAdapter
        public VoipMode fromValue(int i) {
            return VoipMode.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static VoipMode fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return VOIP_MODE_MULTIPLAYER;
        }
        return VOIP_MODE_DOUBLE;
    }

    VoipMode(int i) {
        this.value = i;
    }
}
