package com.ss.android.ugc.pendant.pendant_optimize.block;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class BlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlockType[] $VALUES;
    public static final BlockType CAPSULE;
    public static final BlockType EXTEND;
    public static final BlockType LOADING_ICON;
    public static final BlockType MAIN_BODY;
    public static final BlockType NONE;

    public static EnumEntries<BlockType> getEntries() {
        return $ENTRIES;
    }

    public static BlockType[] values() {
        return (BlockType[]) $VALUES.clone();
    }

    static {
        BlockType blockType = new BlockType("MAIN_BODY", 0);
        MAIN_BODY = blockType;
        BlockType blockType2 = new BlockType("LOADING_ICON", 1);
        LOADING_ICON = blockType2;
        BlockType blockType3 = new BlockType("EXTEND", 2);
        EXTEND = blockType3;
        BlockType blockType4 = new BlockType("CAPSULE", 3);
        CAPSULE = blockType4;
        BlockType blockType5 = new BlockType("NONE", 4);
        NONE = blockType5;
        BlockType[] blockTypeArr = {blockType, blockType2, blockType3, blockType4, blockType5};
        $VALUES = blockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
    }

    public static BlockType valueOf(String str) {
        return (BlockType) Enum.valueOf(BlockType.class, str);
    }

    public BlockType(String str, int i) {
    }
}
