package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class SheetAnimate {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SheetAnimate[] $VALUES;
    public static final SheetAnimate BottomInOut;
    public static final SheetAnimate Full;
    public static final SheetAnimate RightInOut;
    public final int type;

    public static EnumEntries<SheetAnimate> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SheetAnimate[] values() {
        return (SheetAnimate[]) $VALUES.clone();
    }

    static {
        SheetAnimate sheetAnimate = new SheetAnimate("BottomInOut", 0, 1);
        BottomInOut = sheetAnimate;
        SheetAnimate sheetAnimate2 = new SheetAnimate("RightInOut", 1, 2);
        RightInOut = sheetAnimate2;
        SheetAnimate sheetAnimate3 = new SheetAnimate("Full", 2, 3);
        Full = sheetAnimate3;
        SheetAnimate[] sheetAnimateArr = {sheetAnimate, sheetAnimate2, sheetAnimate3};
        $VALUES = sheetAnimateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sheetAnimateArr);
    }

    public static SheetAnimate valueOf(String str) {
        return (SheetAnimate) Enum.valueOf(SheetAnimate.class, str);
    }

    public SheetAnimate(String str, int i, int i2) {
        this.type = i2;
    }
}
