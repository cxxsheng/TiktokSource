package com.ss.android.ugc.aweme.search.model.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ShowSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowSource[] $VALUES;
    public static final ShowSource FROM_STAGGER_VIDEO_INNER;
    public final String from = "from_stagger_video_inner";

    public static EnumEntries<ShowSource> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static ShowSource[] values() {
        return (ShowSource[]) $VALUES.clone();
    }

    static {
        ShowSource showSource = new ShowSource();
        FROM_STAGGER_VIDEO_INNER = showSource;
        ShowSource[] showSourceArr = {showSource};
        $VALUES = showSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showSourceArr);
    }

    public static ShowSource valueOf(String str) {
        return (ShowSource) Enum.valueOf(ShowSource.class, str);
    }
}
