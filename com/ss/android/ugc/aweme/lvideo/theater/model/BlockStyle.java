package com.ss.android.ugc.aweme.lvideo.theater.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BlockStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlockStyle[] $VALUES;
    public static final BlockStyle Banner;
    public static final BlockStyle GuideEntrance;
    public static final BlockStyle History;
    public static final BlockStyle KingKongRibbon;
    public static final BlockStyle Template;
    public final int value;

    public static EnumEntries<BlockStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BlockStyle[] values() {
        return (BlockStyle[]) $VALUES.clone();
    }

    static {
        BlockStyle blockStyle = new BlockStyle("Banner", 0, 2);
        Banner = blockStyle;
        BlockStyle blockStyle2 = new BlockStyle("KingKongRibbon", 1, 57);
        KingKongRibbon = blockStyle2;
        BlockStyle blockStyle3 = new BlockStyle("Template", 2, 1);
        Template = blockStyle3;
        BlockStyle blockStyle4 = new BlockStyle("History", 3, -100);
        History = blockStyle4;
        BlockStyle blockStyle5 = new BlockStyle("GuideEntrance", 4, -200);
        GuideEntrance = blockStyle5;
        BlockStyle[] blockStyleArr = {blockStyle, blockStyle2, blockStyle3, blockStyle4, blockStyle5};
        $VALUES = blockStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blockStyleArr);
    }

    public static BlockStyle valueOf(String str) {
        return (BlockStyle) Enum.valueOf(BlockStyle.class, str);
    }

    public BlockStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
