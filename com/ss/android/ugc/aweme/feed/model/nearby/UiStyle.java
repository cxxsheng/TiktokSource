package com.ss.android.ugc.aweme.feed.model.nearby;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UiStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UiStyle[] $VALUES;
    public static final UiStyle LIGHT;
    public static final UiStyle NORMAL;
    public static final UiStyle NORMAL_NO_ANIMATE;
    public final int value;

    public static EnumEntries<UiStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UiStyle[] values() {
        return (UiStyle[]) $VALUES.clone();
    }

    static {
        UiStyle uiStyle = new UiStyle("NORMAL", 0, 0);
        NORMAL = uiStyle;
        UiStyle uiStyle2 = new UiStyle("LIGHT", 1, 1);
        LIGHT = uiStyle2;
        UiStyle uiStyle3 = new UiStyle("NORMAL_NO_ANIMATE", 2, 2);
        NORMAL_NO_ANIMATE = uiStyle3;
        UiStyle[] uiStyleArr = {uiStyle, uiStyle2, uiStyle3};
        $VALUES = uiStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uiStyleArr);
    }

    public static UiStyle valueOf(String str) {
        return (UiStyle) Enum.valueOf(UiStyle.class, str);
    }

    public UiStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
