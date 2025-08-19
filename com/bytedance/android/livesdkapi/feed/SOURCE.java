package com.bytedance.android.livesdkapi.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SOURCE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SOURCE[] $VALUES;
    public static final SOURCE LAST_SLIDE_UP;
    public static final SOURCE WATCH_DELAY;
    public final String desc;
    public final String source;

    public static EnumEntries<SOURCE> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSource() {
        return this.source;
    }

    public static SOURCE[] values() {
        return (SOURCE[]) $VALUES.clone();
    }

    static {
        SOURCE source = new SOURCE("WATCH_DELAY", 0, "watch_delay", "停留一段时间");
        WATCH_DELAY = source;
        SOURCE source2 = new SOURCE("LAST_SLIDE_UP", 1, "slide_up", "最后一个直播间上滑");
        LAST_SLIDE_UP = source2;
        SOURCE[] sourceArr = {source, source2};
        $VALUES = sourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
    }

    public static SOURCE valueOf(String str) {
        return (SOURCE) Enum.valueOf(SOURCE.class, str);
    }

    public SOURCE(String str, int i, String str2, String str3) {
        this.source = str2;
        this.desc = str3;
    }
}
