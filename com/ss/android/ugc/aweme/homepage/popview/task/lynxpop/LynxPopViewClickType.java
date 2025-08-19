package com.ss.android.ugc.aweme.homepage.popview.task.lynxpop;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LynxPopViewClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxPopViewClickType[] $VALUES;
    public static final LynxPopViewClickType CLICK_MASK;
    public static final LynxPopViewClickType CLOSE_BUTTON;
    public static final LynxPopViewClickType NEGATIVE_BUTTON;
    public static final LynxPopViewClickType OTHER;
    public static final LynxPopViewClickType POSITIVE_BUTTON;
    public final String value;

    public static EnumEntries<LynxPopViewClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LynxPopViewClickType[] values() {
        return (LynxPopViewClickType[]) $VALUES.clone();
    }

    static {
        LynxPopViewClickType lynxPopViewClickType = new LynxPopViewClickType("OTHER", 0, "other");
        OTHER = lynxPopViewClickType;
        LynxPopViewClickType lynxPopViewClickType2 = new LynxPopViewClickType("CLICK_MASK", 1, "mask");
        CLICK_MASK = lynxPopViewClickType2;
        LynxPopViewClickType lynxPopViewClickType3 = new LynxPopViewClickType("CLOSE_BUTTON", 2, "close_button");
        CLOSE_BUTTON = lynxPopViewClickType3;
        LynxPopViewClickType lynxPopViewClickType4 = new LynxPopViewClickType("POSITIVE_BUTTON", 3, "positive_button");
        POSITIVE_BUTTON = lynxPopViewClickType4;
        LynxPopViewClickType lynxPopViewClickType5 = new LynxPopViewClickType("NEGATIVE_BUTTON", 4, "negative_button");
        NEGATIVE_BUTTON = lynxPopViewClickType5;
        LynxPopViewClickType[] lynxPopViewClickTypeArr = {lynxPopViewClickType, lynxPopViewClickType2, lynxPopViewClickType3, lynxPopViewClickType4, lynxPopViewClickType5};
        $VALUES = lynxPopViewClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxPopViewClickTypeArr);
    }

    public static LynxPopViewClickType valueOf(String str) {
        return (LynxPopViewClickType) Enum.valueOf(LynxPopViewClickType.class, str);
    }

    public LynxPopViewClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
