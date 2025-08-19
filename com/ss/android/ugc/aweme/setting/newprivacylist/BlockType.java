package com.ss.android.ugc.aweme.setting.newprivacylist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlockType[] $VALUES;
    public static final BlockType NOT_SEE;
    public static final BlockType NOT_SHOW;
    public final int type;

    public static EnumEntries<BlockType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BlockType[] values() {
        return (BlockType[]) $VALUES.clone();
    }

    static {
        BlockType blockType = new BlockType("NOT_SEE", 0, 1);
        NOT_SEE = blockType;
        BlockType blockType2 = new BlockType("NOT_SHOW", 1, 2);
        NOT_SHOW = blockType2;
        BlockType[] blockTypeArr = {blockType, blockType2};
        $VALUES = blockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
    }

    public static BlockType valueOf(String str) {
        return (BlockType) Enum.valueOf(BlockType.class, str);
    }

    public BlockType(String str, int i, int i2) {
        this.type = i2;
    }
}
