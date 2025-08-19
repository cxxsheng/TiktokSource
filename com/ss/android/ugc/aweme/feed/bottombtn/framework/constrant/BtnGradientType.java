package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BtnGradientType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnGradientType[] $VALUES;
    public static final BtnGradientType CHANGE_COLOR;
    public static final BtnGradientType NO_COLOR_CHANGE;
    public final int value;

    public static EnumEntries<BtnGradientType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnGradientType[] values() {
        return (BtnGradientType[]) $VALUES.clone();
    }

    static {
        BtnGradientType btnGradientType = new BtnGradientType("NO_COLOR_CHANGE", 0, 0);
        NO_COLOR_CHANGE = btnGradientType;
        BtnGradientType btnGradientType2 = new BtnGradientType("CHANGE_COLOR", 1, 1);
        CHANGE_COLOR = btnGradientType2;
        BtnGradientType[] btnGradientTypeArr = {btnGradientType, btnGradientType2};
        $VALUES = btnGradientTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnGradientTypeArr);
    }

    public static BtnGradientType valueOf(String str) {
        return (BtnGradientType) Enum.valueOf(BtnGradientType.class, str);
    }

    public BtnGradientType(String str, int i, int i2) {
        this.value = i2;
    }
}
