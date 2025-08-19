package com.ss.android.ugc.aweme.pad_api.business.homepage.grid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadHomepageGridStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadHomepageGridStyle[] $VALUES;
    public static final PadHomepageGridStyle MESSAGE_TITLE;
    public static final PadHomepageGridStyle MESSAGE_TRANSFER_BUTTON;

    public static EnumEntries<PadHomepageGridStyle> getEntries() {
        return $ENTRIES;
    }

    public static PadHomepageGridStyle[] values() {
        return (PadHomepageGridStyle[]) $VALUES.clone();
    }

    static {
        PadHomepageGridStyle padHomepageGridStyle = new PadHomepageGridStyle("MESSAGE_TITLE", 0);
        MESSAGE_TITLE = padHomepageGridStyle;
        PadHomepageGridStyle padHomepageGridStyle2 = new PadHomepageGridStyle("MESSAGE_TRANSFER_BUTTON", 1);
        MESSAGE_TRANSFER_BUTTON = padHomepageGridStyle2;
        PadHomepageGridStyle[] padHomepageGridStyleArr = {padHomepageGridStyle, padHomepageGridStyle2};
        $VALUES = padHomepageGridStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padHomepageGridStyleArr);
    }

    public static PadHomepageGridStyle valueOf(String str) {
        return (PadHomepageGridStyle) Enum.valueOf(PadHomepageGridStyle.class, str);
    }

    public PadHomepageGridStyle(String str, int i) {
    }
}
