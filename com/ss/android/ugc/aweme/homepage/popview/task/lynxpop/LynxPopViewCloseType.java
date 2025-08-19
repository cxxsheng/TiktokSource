package com.ss.android.ugc.aweme.homepage.popview.task.lynxpop;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LynxPopViewCloseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxPopViewCloseType[] $VALUES;
    public static final LynxPopViewCloseType CLOSE_BUTTON;
    public static final LynxPopViewCloseType INSIDE;
    public static final LynxPopViewCloseType OUTSIDE;
    public final String value;

    public static EnumEntries<LynxPopViewCloseType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LynxPopViewCloseType[] values() {
        return (LynxPopViewCloseType[]) $VALUES.clone();
    }

    static {
        LynxPopViewCloseType lynxPopViewCloseType = new LynxPopViewCloseType("CLOSE_BUTTON", 0, "close_button");
        CLOSE_BUTTON = lynxPopViewCloseType;
        LynxPopViewCloseType lynxPopViewCloseType2 = new LynxPopViewCloseType("OUTSIDE", 1, "outside");
        OUTSIDE = lynxPopViewCloseType2;
        LynxPopViewCloseType lynxPopViewCloseType3 = new LynxPopViewCloseType("INSIDE", 2, "inside");
        INSIDE = lynxPopViewCloseType3;
        LynxPopViewCloseType[] lynxPopViewCloseTypeArr = {lynxPopViewCloseType, lynxPopViewCloseType2, lynxPopViewCloseType3};
        $VALUES = lynxPopViewCloseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxPopViewCloseTypeArr);
    }

    public static LynxPopViewCloseType valueOf(String str) {
        return (LynxPopViewCloseType) Enum.valueOf(LynxPopViewCloseType.class, str);
    }

    public LynxPopViewCloseType(String str, int i, String str2) {
        this.value = str2;
    }
}
