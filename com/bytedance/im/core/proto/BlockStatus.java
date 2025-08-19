package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum BlockStatus implements WireEnum {
    UNBLOCK(0),
    BLOCK(1),
    SERVER_BLOCK(2),
    SPEAKABLE(3);

    public static final ProtoAdapter<BlockStatus> ADAPTER = new EnumAdapter<BlockStatus>() { // from class: com.bytedance.im.core.proto.BlockStatus.ProtoAdapter_BlockStatus
        @Override // com.squareup.wire.EnumAdapter
        public BlockStatus fromValue(int i) {
            return BlockStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static BlockStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return SPEAKABLE;
                }
                return SERVER_BLOCK;
            }
            return BLOCK;
        }
        return UNBLOCK;
    }

    BlockStatus(int i) {
        this.value = i;
    }
}
