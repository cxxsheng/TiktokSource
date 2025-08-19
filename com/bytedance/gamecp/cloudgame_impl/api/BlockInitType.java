package com.bytedance.gamecp.cloudgame_impl.api;

import X.C12A4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class BlockInitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlockInitType[] $VALUES;
    public static final C12A4 Companion;
    public static final BlockInitType ENJOY_PAY;
    public static final BlockInitType MAP_NOT_READY;
    public final int value;

    public static EnumEntries<BlockInitType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BlockInitType[] values() {
        return (BlockInitType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12A4] */
    static {
        BlockInitType blockInitType = new BlockInitType("MAP_NOT_READY", 0, 1);
        MAP_NOT_READY = blockInitType;
        BlockInitType blockInitType2 = new BlockInitType("ENJOY_PAY", 1, 2);
        ENJOY_PAY = blockInitType2;
        BlockInitType[] blockInitTypeArr = {blockInitType, blockInitType2};
        $VALUES = blockInitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blockInitTypeArr);
        Companion = new Object() { // from class: X.12A4
        };
    }

    public static BlockInitType valueOf(String str) {
        return (BlockInitType) Enum.valueOf(BlockInitType.class, str);
    }

    public BlockInitType(String str, int i, int i2) {
        this.value = i2;
    }
}
