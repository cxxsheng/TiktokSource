package com.ss.android.ugc.aweme.feed.danmaku.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class SourceFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceFrom[] $VALUES;
    public static final SourceFrom Default;
    public static final SourceFrom Local;
    public static final SourceFrom Setting;
    public final String report;

    public static EnumEntries<SourceFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getReport() {
        return this.report;
    }

    public static SourceFrom[] values() {
        return (SourceFrom[]) $VALUES.clone();
    }

    static {
        SourceFrom sourceFrom = new SourceFrom("Local", 0, "local");
        Local = sourceFrom;
        SourceFrom sourceFrom2 = new SourceFrom("Setting", 1, "setting");
        Setting = sourceFrom2;
        SourceFrom sourceFrom3 = new SourceFrom("Default", 2, "default");
        Default = sourceFrom3;
        SourceFrom[] sourceFromArr = {sourceFrom, sourceFrom2, sourceFrom3};
        $VALUES = sourceFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceFromArr);
    }

    public static SourceFrom valueOf(String str) {
        return (SourceFrom) Enum.valueOf(SourceFrom.class, str);
    }

    public SourceFrom(String str, int i, String str2) {
        this.report = str2;
    }
}
