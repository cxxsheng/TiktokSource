package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes49.dex */
public enum MediaType implements WireEnum {
    IMG(1),
    VIDEO(2),
    AUDIO(3),
    FILE(4),
    OTHER(10);

    public static final ProtoAdapter<MediaType> ADAPTER = new EnumAdapter<MediaType>() { // from class: com.bytedance.im.core.proto.MediaType.ProtoAdapter_MediaType
        @Override // com.squareup.wire.EnumAdapter
        public MediaType fromValue(int i) {
            return MediaType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MediaType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 10) {
                            return null;
                        }
                        return OTHER;
                    }
                    return FILE;
                }
                return AUDIO;
            }
            return VIDEO;
        }
        return IMG;
    }

    MediaType(int i) {
        this.value = i;
    }
}
