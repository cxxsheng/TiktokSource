package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ConsumeType implements WireEnum {
    OneByOne(0),
    Increment(1);

    public static final ProtoAdapter<ConsumeType> ADAPTER = new EnumAdapter<ConsumeType>() { // from class: com.bytedance.sync.v4.protocal.ConsumeType.ProtoAdapter_ConsumeType
        @Override // com.squareup.wire.EnumAdapter
        public ConsumeType fromValue(int i) {
            return ConsumeType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConsumeType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return Increment;
        }
        return OneByOne;
    }

    ConsumeType(int i) {
        this.value = i;
    }
}
