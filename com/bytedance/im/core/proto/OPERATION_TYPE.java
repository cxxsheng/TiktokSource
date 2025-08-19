package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum OPERATION_TYPE implements WireEnum {
    ADD_PROPERTY_ITEM(0),
    REMOVE_PROPERTY_ITEM(1),
    SET_PROPERTY(2),
    DEL_PROPERTY(3);

    public static final ProtoAdapter<OPERATION_TYPE> ADAPTER = new EnumAdapter<OPERATION_TYPE>() { // from class: com.bytedance.im.core.proto.OPERATION_TYPE.ProtoAdapter_OPERATION_TYPE
        @Override // com.squareup.wire.EnumAdapter
        public OPERATION_TYPE fromValue(int i) {
            return OPERATION_TYPE.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static OPERATION_TYPE fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return DEL_PROPERTY;
                }
                return SET_PROPERTY;
            }
            return REMOVE_PROPERTY_ITEM;
        }
        return ADD_PROPERTY_ITEM;
    }

    OPERATION_TYPE(int i) {
        this.value = i;
    }
}
