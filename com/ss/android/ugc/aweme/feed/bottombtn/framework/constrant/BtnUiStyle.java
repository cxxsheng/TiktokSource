package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BtnUiStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnUiStyle[] $VALUES;
    public static final BtnUiStyle DOUBLE;
    public static final BtnUiStyle SINGLE;
    public final int value;

    public static EnumEntries<BtnUiStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnUiStyle[] values() {
        return (BtnUiStyle[]) $VALUES.clone();
    }

    static {
        BtnUiStyle btnUiStyle = new BtnUiStyle("SINGLE", 0, 1);
        SINGLE = btnUiStyle;
        BtnUiStyle btnUiStyle2 = new BtnUiStyle("DOUBLE", 1, 2);
        DOUBLE = btnUiStyle2;
        BtnUiStyle[] btnUiStyleArr = {btnUiStyle, btnUiStyle2};
        $VALUES = btnUiStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnUiStyleArr);
    }

    public static BtnUiStyle valueOf(String str) {
        return (BtnUiStyle) Enum.valueOf(BtnUiStyle.class, str);
    }

    public BtnUiStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
