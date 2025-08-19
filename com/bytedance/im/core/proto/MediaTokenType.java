package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MediaTokenType implements WireEnum {
    VSDK(1),
    IMAGEX(2),
    VSDK_V5(3),
    IMAGEX_V5(4);

    public static final ProtoAdapter<MediaTokenType> ADAPTER = new EnumAdapter<MediaTokenType>() { // from class: com.bytedance.im.core.proto.MediaTokenType.ProtoAdapter_MediaTokenType
        @Override // com.squareup.wire.EnumAdapter
        public MediaTokenType fromValue(int i) {
            return MediaTokenType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MediaTokenType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return IMAGEX_V5;
                }
                return VSDK_V5;
            }
            return IMAGEX;
        }
        return VSDK;
    }

    MediaTokenType(int i) {
        this.value = i;
    }
}
