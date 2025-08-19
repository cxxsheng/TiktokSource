package com.ss.android.ugc.aweme.mix.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Source {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Source[] $VALUES;
    public static final Source DIALOG;
    public static final Source LISTEN;
    public static final Source PLAY;

    public static EnumEntries<Source> getEntries() {
        return $ENTRIES;
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    static {
        Source source = new Source("PLAY", 0);
        PLAY = source;
        Source source2 = new Source("DIALOG", 1);
        DIALOG = source2;
        Source source3 = new Source("LISTEN", 2);
        LISTEN = source3;
        Source[] sourceArr = {source, source2, source3};
        $VALUES = sourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
    }

    public static Source valueOf(String str) {
        return (Source) Enum.valueOf(Source.class, str);
    }

    public Source(String str, int i) {
    }
}
