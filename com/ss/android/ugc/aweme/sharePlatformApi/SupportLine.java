package com.ss.android.ugc.aweme.sharePlatformApi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class SupportLine {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportLine[] $VALUES;
    public static final SupportLine action;
    public static final SupportLine channel;
    public static final SupportLine user;

    public static EnumEntries<SupportLine> getEntries() {
        return $ENTRIES;
    }

    public static SupportLine[] values() {
        return (SupportLine[]) $VALUES.clone();
    }

    static {
        SupportLine supportLine = new SupportLine("user", 0);
        user = supportLine;
        SupportLine supportLine2 = new SupportLine("channel", 1);
        channel = supportLine2;
        SupportLine supportLine3 = new SupportLine("action", 2);
        action = supportLine3;
        SupportLine[] supportLineArr = {supportLine, supportLine2, supportLine3};
        $VALUES = supportLineArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportLineArr);
    }

    public static SupportLine valueOf(String str) {
        return (SupportLine) Enum.valueOf(SupportLine.class, str);
    }

    public SupportLine(String str, int i) {
    }
}
