package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum OpType implements WireEnum {
    OP_TYPE_SET(1),
    OP_TYPE_DELETE(2);

    public static final ProtoAdapter<OpType> ADAPTER = new EnumAdapter<OpType>() { // from class: com.bytedance.im.core.proto.OpType.ProtoAdapter_OpType
        @Override // com.squareup.wire.EnumAdapter
        public OpType fromValue(int i) {
            return OpType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static OpType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return OP_TYPE_DELETE;
        }
        return OP_TYPE_SET;
    }

    OpType(int i) {
        this.value = i;
    }
}
