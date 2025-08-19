package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Version implements WireEnum {
    Unknown(0),
    V1(1),
    V2(2),
    V21(3),
    V4(4);

    public static final ProtoAdapter<Version> ADAPTER = new EnumAdapter<Version>() { // from class: com.bytedance.sync.v4.protocal.Version.ProtoAdapter_Version
        @Override // com.squareup.wire.EnumAdapter
        public Version fromValue(int i) {
            return Version.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Version fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return V4;
                    }
                    return V21;
                }
                return V2;
            }
            return V1;
        }
        return Unknown;
    }

    Version(int i) {
        this.value = i;
    }
}
