package com.ss.android.ugc.aweme.feed.utils;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Source {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Source[] $VALUES;
    public static final Source COMMENT;
    public static final Source DIGG;
    public static final Source FOLLOW;
    public final String value;

    public static EnumEntries<Source> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    static {
        Source source = new Source("DIGG", 0, "digg");
        DIGG = source;
        Source source2 = new Source("COMMENT", 1, UGCMonitor.EVENT_COMMENT);
        COMMENT = source2;
        Source source3 = new Source("FOLLOW", 2, "follow");
        FOLLOW = source3;
        Source[] sourceArr = {source, source2, source3};
        $VALUES = sourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
    }

    public static Source valueOf(String str) {
        return (Source) Enum.valueOf(Source.class, str);
    }

    public Source(String str, int i, String str2) {
        this.value = str2;
    }
}
