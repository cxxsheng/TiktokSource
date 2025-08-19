package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes49.dex */
public enum StyleType implements WireEnum {
    Normal(0),
    Little(1),
    Text(2);

    public static final ProtoAdapter<StyleType> ADAPTER = new EnumAdapter<StyleType>() { // from class: com.bytedance.im.core.proto.StyleType.ProtoAdapter_StyleType
        @Override // com.squareup.wire.EnumAdapter
        public StyleType fromValue(int i) {
            return StyleType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static StyleType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Text;
            }
            return Little;
        }
        return Normal;
    }

    StyleType(int i) {
        this.value = i;
    }
}
