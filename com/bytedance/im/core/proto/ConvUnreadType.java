package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ConvUnreadType implements WireEnum {
    VITAL(0),
    TRIVIAL(1);

    public static final ProtoAdapter<ConvUnreadType> ADAPTER = new EnumAdapter<ConvUnreadType>() { // from class: com.bytedance.im.core.proto.ConvUnreadType.ProtoAdapter_ConvUnreadType
        @Override // com.squareup.wire.EnumAdapter
        public ConvUnreadType fromValue(int i) {
            return ConvUnreadType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConvUnreadType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return TRIVIAL;
        }
        return VITAL;
    }

    ConvUnreadType(int i) {
        this.value = i;
    }
}
