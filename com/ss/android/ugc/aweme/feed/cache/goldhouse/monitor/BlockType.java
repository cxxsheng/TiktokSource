package com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor;

import X.C20134113jU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class BlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlockType[] $VALUES;
    public static final BlockType AwemeFew;
    public static final BlockType AwemeWatch;
    public static final BlockType BlockTimeOutOfRange;
    public static final BlockType BufferingTimeOut;
    public static final C20134113jU Companion;
    public static final BlockType ContinuousWeakNetwork;
    public static final BlockType LoadMore;
    public static final BlockType NetworkInvalid;
    public static final BlockType NextNotReady;
    public static final BlockType POWER;
    public static final BlockType PoorNet;
    public static final BlockType PrepareButNotRendered;
    public static final BlockType Unblock;
    public final int value;

    public static EnumEntries<BlockType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BlockType[] values() {
        return (BlockType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.13jU] */
    static {
        BlockType blockType = new BlockType("LoadMore", 0, 0);
        LoadMore = blockType;
        BlockType blockType2 = new BlockType("PrepareButNotRendered", 1, 1);
        PrepareButNotRendered = blockType2;
        BlockType blockType3 = new BlockType("BlockTimeOutOfRange", 2, 2);
        BlockTimeOutOfRange = blockType3;
        BlockType blockType4 = new BlockType("BufferingTimeOut", 3, 3);
        BufferingTimeOut = blockType4;
        BlockType blockType5 = new BlockType("NetworkInvalid", 4, 4);
        NetworkInvalid = blockType5;
        BlockType blockType6 = new BlockType("PoorNet", 5, 5);
        PoorNet = blockType6;
        BlockType blockType7 = new BlockType("Unblock", 6, 6);
        Unblock = blockType7;
        BlockType blockType8 = new BlockType("AwemeWatch", 7, 7);
        AwemeWatch = blockType8;
        BlockType blockType9 = new BlockType("AwemeFew", 8, 8);
        AwemeFew = blockType9;
        BlockType blockType10 = new BlockType("ContinuousWeakNetwork", 9, 9);
        ContinuousWeakNetwork = blockType10;
        BlockType blockType11 = new BlockType("NextNotReady", 10, 10);
        NextNotReady = blockType11;
        BlockType blockType12 = new BlockType("POWER", 11, 11);
        POWER = blockType12;
        BlockType[] blockTypeArr = {blockType, blockType2, blockType3, blockType4, blockType5, blockType6, blockType7, blockType8, blockType9, blockType10, blockType11, blockType12};
        $VALUES = blockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr);
        Companion = new Object() { // from class: X.13jU
        };
    }

    public static BlockType valueOf(String str) {
        return (BlockType) Enum.valueOf(BlockType.class, str);
    }

    public BlockType(String str, int i, int i2) {
        this.value = i2;
    }
}
