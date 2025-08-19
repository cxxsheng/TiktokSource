package com.bytedance.android.livesdk.revenue.broadcast.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RevLittleWindowStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevLittleWindowStyle[] $VALUES;
    public static final RevLittleWindowStyle Large;
    public static final RevLittleWindowStyle Small;

    public static EnumEntries<RevLittleWindowStyle> getEntries() {
        return $ENTRIES;
    }

    public static RevLittleWindowStyle[] values() {
        return (RevLittleWindowStyle[]) $VALUES.clone();
    }

    static {
        RevLittleWindowStyle revLittleWindowStyle = new RevLittleWindowStyle("Large", 0);
        Large = revLittleWindowStyle;
        RevLittleWindowStyle revLittleWindowStyle2 = new RevLittleWindowStyle("Small", 1);
        Small = revLittleWindowStyle2;
        RevLittleWindowStyle[] revLittleWindowStyleArr = {revLittleWindowStyle, revLittleWindowStyle2};
        $VALUES = revLittleWindowStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revLittleWindowStyleArr);
    }

    public static RevLittleWindowStyle valueOf(String str) {
        return (RevLittleWindowStyle) Enum.valueOf(RevLittleWindowStyle.class, str);
    }

    public RevLittleWindowStyle(String str, int i) {
    }
}
