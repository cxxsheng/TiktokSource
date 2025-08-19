package com.ss.android.ugc.aweme.search.vision.model.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BackIconStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BackIconStyle[] $VALUES;
    public static final BackIconStyle BACK;
    public static final BackIconStyle CLOSE;

    public static EnumEntries<BackIconStyle> getEntries() {
        return $ENTRIES;
    }

    public static BackIconStyle[] values() {
        return (BackIconStyle[]) $VALUES.clone();
    }

    static {
        BackIconStyle backIconStyle = new BackIconStyle("BACK", 0);
        BACK = backIconStyle;
        BackIconStyle backIconStyle2 = new BackIconStyle("CLOSE", 1);
        CLOSE = backIconStyle2;
        BackIconStyle[] backIconStyleArr = {backIconStyle, backIconStyle2};
        $VALUES = backIconStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(backIconStyleArr);
    }

    public static BackIconStyle valueOf(String str) {
        return (BackIconStyle) Enum.valueOf(BackIconStyle.class, str);
    }

    public BackIconStyle(String str, int i) {
    }
}
