package com.bytedance.android.livesdk.revenue.vs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class RevPlayViewControl$Style {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPlayViewControl$Style[] $VALUES;
    public static final RevPlayViewControl$Style ATTACH;
    public static final RevPlayViewControl$Style HIDE;

    public static EnumEntries<RevPlayViewControl$Style> getEntries() {
        return $ENTRIES;
    }

    public static RevPlayViewControl$Style[] values() {
        return (RevPlayViewControl$Style[]) $VALUES.clone();
    }

    static {
        RevPlayViewControl$Style revPlayViewControl$Style = new RevPlayViewControl$Style("HIDE", 0);
        HIDE = revPlayViewControl$Style;
        RevPlayViewControl$Style revPlayViewControl$Style2 = new RevPlayViewControl$Style("ATTACH", 1);
        ATTACH = revPlayViewControl$Style2;
        RevPlayViewControl$Style[] revPlayViewControl$StyleArr = {revPlayViewControl$Style, revPlayViewControl$Style2};
        $VALUES = revPlayViewControl$StyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPlayViewControl$StyleArr);
    }

    public static RevPlayViewControl$Style valueOf(String str) {
        return (RevPlayViewControl$Style) Enum.valueOf(RevPlayViewControl$Style.class, str);
    }

    public RevPlayViewControl$Style(String str, int i) {
    }
}
