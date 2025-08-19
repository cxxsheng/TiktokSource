package com.ss.android.ugc.aweme.poi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class InAppDialogStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InAppDialogStyle[] $VALUES;
    public static final InAppDialogStyle BOTTOM;
    public static final InAppDialogStyle BOTTOM_BAR;
    public static final InAppDialogStyle MIDDLE;
    public final String reportName;

    public static EnumEntries<InAppDialogStyle> getEntries() {
        return $ENTRIES;
    }

    public static InAppDialogStyle[] values() {
        return (InAppDialogStyle[]) $VALUES.clone();
    }

    static {
        InAppDialogStyle inAppDialogStyle = new InAppDialogStyle("MIDDLE", 0, "middle");
        MIDDLE = inAppDialogStyle;
        InAppDialogStyle inAppDialogStyle2 = new InAppDialogStyle("BOTTOM", 1, "below");
        BOTTOM = inAppDialogStyle2;
        InAppDialogStyle inAppDialogStyle3 = new InAppDialogStyle("BOTTOM_BAR", 2, "bottom_bar");
        BOTTOM_BAR = inAppDialogStyle3;
        InAppDialogStyle[] inAppDialogStyleArr = {inAppDialogStyle, inAppDialogStyle2, inAppDialogStyle3};
        $VALUES = inAppDialogStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inAppDialogStyleArr);
    }

    public static InAppDialogStyle valueOf(String str) {
        return (InAppDialogStyle) Enum.valueOf(InAppDialogStyle.class, str);
    }

    public InAppDialogStyle(String str, int i, String str2) {
        this.reportName = str2;
    }
}
