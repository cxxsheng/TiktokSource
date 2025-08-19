package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum BlockSource implements WireEnum {
    BlockType_None(1),
    BlockType_Normal(2),
    BlockType_Punish(3);

    public static final ProtoAdapter<BlockSource> ADAPTER = new EnumAdapter<BlockSource>() { // from class: com.bytedance.im.core.proto.BlockSource.ProtoAdapter_BlockSource
        @Override // com.squareup.wire.EnumAdapter
        public BlockSource fromValue(int i) {
            return BlockSource.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static BlockSource fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return BlockType_Punish;
            }
            return BlockType_Normal;
        }
        return BlockType_None;
    }

    BlockSource(int i) {
        this.value = i;
    }
}
