package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum InitType implements WireEnum {
    TYPE_BY_CONVERSATION(1),
    TYPE_BY_USER(2),
    TYPE_BY_RANK(3);

    public static final ProtoAdapter<InitType> ADAPTER = new EnumAdapter<InitType>() { // from class: com.bytedance.im.core.proto.InitType.ProtoAdapter_InitType
        @Override // com.squareup.wire.EnumAdapter
        public InitType fromValue(int i) {
            return InitType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static InitType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return TYPE_BY_RANK;
            }
            return TYPE_BY_USER;
        }
        return TYPE_BY_CONVERSATION;
    }

    InitType(int i) {
        this.value = i;
    }
}
