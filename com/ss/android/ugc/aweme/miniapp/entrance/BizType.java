package com.ss.android.ugc.aweme.miniapp.entrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType COMMON;
    public static final BizType MAP;
    public static final BizType MINI_APP;
    public static final BizType MINI_GAME;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType("MINI_APP", 0);
        MINI_APP = bizType;
        BizType bizType2 = new BizType("MINI_GAME", 1);
        MINI_GAME = bizType2;
        BizType bizType3 = new BizType("MAP", 2);
        MAP = bizType3;
        BizType bizType4 = new BizType("COMMON", 3);
        COMMON = bizType4;
        BizType[] bizTypeArr = {bizType, bizType2, bizType3, bizType4};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }

    public BizType(String str, int i) {
    }
}
