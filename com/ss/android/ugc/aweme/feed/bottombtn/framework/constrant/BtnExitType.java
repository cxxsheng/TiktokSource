package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BtnExitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnExitType[] $VALUES;
    public static final BtnExitType DEFAULT_EXIT_ANIMATION;
    public static final BtnExitType NONE;
    public final int value;

    public static EnumEntries<BtnExitType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnExitType[] values() {
        return (BtnExitType[]) $VALUES.clone();
    }

    static {
        BtnExitType btnExitType = new BtnExitType("NONE", 0, 0);
        NONE = btnExitType;
        BtnExitType btnExitType2 = new BtnExitType("DEFAULT_EXIT_ANIMATION", 1, 1);
        DEFAULT_EXIT_ANIMATION = btnExitType2;
        BtnExitType[] btnExitTypeArr = {btnExitType, btnExitType2};
        $VALUES = btnExitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnExitTypeArr);
    }

    public static BtnExitType valueOf(String str) {
        return (BtnExitType) Enum.valueOf(BtnExitType.class, str);
    }

    public BtnExitType(String str, int i, int i2) {
        this.value = i2;
    }
}
