package com.bytedance.android.xr.xrsdk_api.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class IAvCallViewController$AvCallPreviewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAvCallViewController$AvCallPreviewStyle[] $VALUES;
    public static final IAvCallViewController$AvCallPreviewStyle AVERAGE;
    public static final IAvCallViewController$AvCallPreviewStyle INIT;
    public static final IAvCallViewController$AvCallPreviewStyle TRADITIONAL;
    public static final IAvCallViewController$AvCallPreviewStyle TRANSITION;

    public static EnumEntries<IAvCallViewController$AvCallPreviewStyle> getEntries() {
        return $ENTRIES;
    }

    public static IAvCallViewController$AvCallPreviewStyle[] values() {
        return (IAvCallViewController$AvCallPreviewStyle[]) $VALUES.clone();
    }

    static {
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle = new IAvCallViewController$AvCallPreviewStyle("TRADITIONAL", 0);
        TRADITIONAL = iAvCallViewController$AvCallPreviewStyle;
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle2 = new IAvCallViewController$AvCallPreviewStyle("AVERAGE", 1);
        AVERAGE = iAvCallViewController$AvCallPreviewStyle2;
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle3 = new IAvCallViewController$AvCallPreviewStyle("TRANSITION", 2);
        TRANSITION = iAvCallViewController$AvCallPreviewStyle3;
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle4 = new IAvCallViewController$AvCallPreviewStyle("INIT", 3);
        INIT = iAvCallViewController$AvCallPreviewStyle4;
        IAvCallViewController$AvCallPreviewStyle[] iAvCallViewController$AvCallPreviewStyleArr = {iAvCallViewController$AvCallPreviewStyle, iAvCallViewController$AvCallPreviewStyle2, iAvCallViewController$AvCallPreviewStyle3, iAvCallViewController$AvCallPreviewStyle4};
        $VALUES = iAvCallViewController$AvCallPreviewStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAvCallViewController$AvCallPreviewStyleArr);
    }

    public static IAvCallViewController$AvCallPreviewStyle valueOf(String str) {
        return (IAvCallViewController$AvCallPreviewStyle) Enum.valueOf(IAvCallViewController$AvCallPreviewStyle.class, str);
    }

    public IAvCallViewController$AvCallPreviewStyle(String str, int i) {
    }
}
