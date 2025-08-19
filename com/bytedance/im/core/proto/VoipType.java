package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum VoipType implements WireEnum {
    VOIP_TYPE_NOT_USED(0),
    VOIP_TYPE_ALL(1),
    VOIP_TYPE_VIDEOONLY(2),
    VOIP_TYPE_AUDIOONLY(3);

    public static final ProtoAdapter<VoipType> ADAPTER = new EnumAdapter<VoipType>() { // from class: com.bytedance.im.core.proto.VoipType.ProtoAdapter_VoipType
        @Override // com.squareup.wire.EnumAdapter
        public VoipType fromValue(int i) {
            return VoipType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static VoipType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return VOIP_TYPE_AUDIOONLY;
                }
                return VOIP_TYPE_VIDEOONLY;
            }
            return VOIP_TYPE_ALL;
        }
        return VOIP_TYPE_NOT_USED;
    }

    VoipType(int i) {
        this.value = i;
    }
}
