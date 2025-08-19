package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum BlockAction implements WireEnum {
    SILENT_MEMBER(0),
    BLOCK_MEMBER(1);

    public static final ProtoAdapter<BlockAction> ADAPTER = new EnumAdapter<BlockAction>() { // from class: com.bytedance.im.core.proto.BlockAction.ProtoAdapter_BlockAction
        @Override // com.squareup.wire.EnumAdapter
        public BlockAction fromValue(int i) {
            return BlockAction.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static BlockAction fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return BLOCK_MEMBER;
        }
        return SILENT_MEMBER;
    }

    BlockAction(int i) {
        this.value = i;
    }
}
