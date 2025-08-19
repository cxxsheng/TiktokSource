package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes31.dex */
public enum BlockType implements WireEnum {
    MEMBER(1),
    CONVERSATION_NOT_MANAGERS(2),
    CONVERSATION_ALL(3);

    public static final ProtoAdapter<BlockType> ADAPTER = new EnumAdapter<BlockType>() { // from class: com.bytedance.im.core.proto.BlockType.ProtoAdapter_BlockType
        @Override // com.squareup.wire.EnumAdapter
        public BlockType fromValue(int i) {
            return BlockType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static BlockType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return CONVERSATION_ALL;
            }
            return CONVERSATION_NOT_MANAGERS;
        }
        return MEMBER;
    }

    BlockType(int i) {
        this.value = i;
    }
}
