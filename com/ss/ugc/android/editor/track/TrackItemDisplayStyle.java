package com.ss.ugc.android.editor.track;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class TrackItemDisplayStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackItemDisplayStyle[] $VALUES;
    public static final TrackItemDisplayStyle DURATION_DEPENDENT_WIDTH;
    public static final TrackItemDisplayStyle FIXED_WIDTH;

    public static EnumEntries<TrackItemDisplayStyle> getEntries() {
        return $ENTRIES;
    }

    public static TrackItemDisplayStyle[] values() {
        return (TrackItemDisplayStyle[]) $VALUES.clone();
    }

    static {
        TrackItemDisplayStyle trackItemDisplayStyle = new TrackItemDisplayStyle("FIXED_WIDTH", 0);
        FIXED_WIDTH = trackItemDisplayStyle;
        TrackItemDisplayStyle trackItemDisplayStyle2 = new TrackItemDisplayStyle("DURATION_DEPENDENT_WIDTH", 1);
        DURATION_DEPENDENT_WIDTH = trackItemDisplayStyle2;
        TrackItemDisplayStyle[] trackItemDisplayStyleArr = {trackItemDisplayStyle, trackItemDisplayStyle2};
        $VALUES = trackItemDisplayStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackItemDisplayStyleArr);
    }

    public static TrackItemDisplayStyle valueOf(String str) {
        return (TrackItemDisplayStyle) Enum.valueOf(TrackItemDisplayStyle.class, str);
    }

    public TrackItemDisplayStyle(String str, int i) {
    }
}
