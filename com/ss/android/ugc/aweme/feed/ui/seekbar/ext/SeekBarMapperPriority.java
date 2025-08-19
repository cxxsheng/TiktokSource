package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeekBarMapperPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeekBarMapperPriority[] $VALUES;
    public static final SeekBarMapperPriority CHAPTER_AND_ABSTRACT;
    public static final SeekBarMapperPriority LONG_VIDEO_HIGHLIGHT;
    public static final SeekBarMapperPriority TRACKING_PLAY_PROGRESS;

    public static EnumEntries<SeekBarMapperPriority> getEntries() {
        return $ENTRIES;
    }

    public static SeekBarMapperPriority[] values() {
        return (SeekBarMapperPriority[]) $VALUES.clone();
    }

    static {
        SeekBarMapperPriority seekBarMapperPriority = new SeekBarMapperPriority("CHAPTER_AND_ABSTRACT", 0);
        CHAPTER_AND_ABSTRACT = seekBarMapperPriority;
        SeekBarMapperPriority seekBarMapperPriority2 = new SeekBarMapperPriority("LONG_VIDEO_HIGHLIGHT", 1);
        LONG_VIDEO_HIGHLIGHT = seekBarMapperPriority2;
        SeekBarMapperPriority seekBarMapperPriority3 = new SeekBarMapperPriority("TRACKING_PLAY_PROGRESS", 2);
        TRACKING_PLAY_PROGRESS = seekBarMapperPriority3;
        SeekBarMapperPriority[] seekBarMapperPriorityArr = {seekBarMapperPriority, seekBarMapperPriority2, seekBarMapperPriority3};
        $VALUES = seekBarMapperPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seekBarMapperPriorityArr);
    }

    public static SeekBarMapperPriority valueOf(String str) {
        return (SeekBarMapperPriority) Enum.valueOf(SeekBarMapperPriority.class, str);
    }

    public SeekBarMapperPriority(String str, int i) {
    }
}
