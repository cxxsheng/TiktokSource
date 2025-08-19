package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum NetworkType implements WireEnum {
    UNKNOWN(0),
    WIFI(1),
    MOBILE_2G(2),
    MOBILE_3G(3),
    MOBILE_4G(4),
    MOBILE_5G(5);

    public static final ProtoAdapter<NetworkType> ADAPTER = new EnumAdapter<NetworkType>() { // from class: com.bytedance.im.core.proto.NetworkType.ProtoAdapter_NetworkType
        @Override // com.squareup.wire.EnumAdapter
        public NetworkType fromValue(int i) {
            return NetworkType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static NetworkType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return null;
                            }
                            return MOBILE_5G;
                        }
                        return MOBILE_4G;
                    }
                    return MOBILE_3G;
                }
                return MOBILE_2G;
            }
            return WIFI;
        }
        return UNKNOWN;
    }

    NetworkType(int i) {
        this.value = i;
    }
}
