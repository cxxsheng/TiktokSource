package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes31.dex */
public enum SortType implements WireEnum {
    JOIN_TIME(1),
    CREATED_TIME(2),
    GROUP_NAME(3),
    ACTIVE_TIME(4);

    public static final ProtoAdapter<SortType> ADAPTER = new EnumAdapter<SortType>() { // from class: com.bytedance.im.core.proto.SortType.ProtoAdapter_SortType
        @Override // com.squareup.wire.EnumAdapter
        public SortType fromValue(int i) {
            return SortType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SortType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return ACTIVE_TIME;
                }
                return GROUP_NAME;
            }
            return CREATED_TIME;
        }
        return JOIN_TIME;
    }

    SortType(int i) {
        this.value = i;
    }
}
