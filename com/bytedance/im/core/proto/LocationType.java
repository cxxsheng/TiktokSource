package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes29.dex */
public enum LocationType implements WireEnum {
    Message(0),
    Banner(1),
    FloatBottom(2),
    Center(3),
    Inner(4);

    public static final ProtoAdapter<LocationType> ADAPTER = new EnumAdapter<LocationType>() { // from class: com.bytedance.im.core.proto.LocationType.ProtoAdapter_LocationType
        @Override // com.squareup.wire.EnumAdapter
        public LocationType fromValue(int i) {
            return LocationType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static LocationType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return Inner;
                    }
                    return Center;
                }
                return FloatBottom;
            }
            return Banner;
        }
        return Message;
    }

    LocationType(int i) {
        this.value = i;
    }
}
