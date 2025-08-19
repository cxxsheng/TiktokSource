package com.ss.android.ugc.aweme.feed.ui.seekbar.ext;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class SeekBarDrawerPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeekBarDrawerPriority[] $VALUES;
    public static final SeekBarDrawerPriority BUFFER_BLOCK;
    public static final SeekBarDrawerPriority CHAPTER;
    public static final SeekBarDrawerPriority LONG_VIDEO_HIGHLIGHT;
    public static final SeekBarDrawerPriority MUSIC;
    public static final SeekBarDrawerPriority PAYMENT_PREVIEW;
    public static final SeekBarDrawerPriority SHARE_VIDEO_MARK_TIME;
    public static final SeekBarDrawerPriority TRACKING_PLAY_PROGRESS;
    public static final SeekBarDrawerPriority VIDEO_ABSTRACT;

    public static EnumEntries<SeekBarDrawerPriority> getEntries() {
        return $ENTRIES;
    }

    public static SeekBarDrawerPriority[] values() {
        return (SeekBarDrawerPriority[]) $VALUES.clone();
    }

    static {
        SeekBarDrawerPriority seekBarDrawerPriority = new SeekBarDrawerPriority("MUSIC", 0);
        MUSIC = seekBarDrawerPriority;
        SeekBarDrawerPriority seekBarDrawerPriority2 = new SeekBarDrawerPriority("PAYMENT_PREVIEW", 1);
        PAYMENT_PREVIEW = seekBarDrawerPriority2;
        SeekBarDrawerPriority seekBarDrawerPriority3 = new SeekBarDrawerPriority("LONG_VIDEO_HIGHLIGHT", 2);
        LONG_VIDEO_HIGHLIGHT = seekBarDrawerPriority3;
        SeekBarDrawerPriority seekBarDrawerPriority4 = new SeekBarDrawerPriority("CHAPTER", 3);
        CHAPTER = seekBarDrawerPriority4;
        SeekBarDrawerPriority seekBarDrawerPriority5 = new SeekBarDrawerPriority("VIDEO_ABSTRACT", 4);
        VIDEO_ABSTRACT = seekBarDrawerPriority5;
        SeekBarDrawerPriority seekBarDrawerPriority6 = new SeekBarDrawerPriority("SHARE_VIDEO_MARK_TIME", 5);
        SHARE_VIDEO_MARK_TIME = seekBarDrawerPriority6;
        SeekBarDrawerPriority seekBarDrawerPriority7 = new SeekBarDrawerPriority("TRACKING_PLAY_PROGRESS", 6);
        TRACKING_PLAY_PROGRESS = seekBarDrawerPriority7;
        SeekBarDrawerPriority seekBarDrawerPriority8 = new SeekBarDrawerPriority("BUFFER_BLOCK", 7);
        BUFFER_BLOCK = seekBarDrawerPriority8;
        SeekBarDrawerPriority[] seekBarDrawerPriorityArr = {seekBarDrawerPriority, seekBarDrawerPriority2, seekBarDrawerPriority3, seekBarDrawerPriority4, seekBarDrawerPriority5, seekBarDrawerPriority6, seekBarDrawerPriority7, seekBarDrawerPriority8};
        $VALUES = seekBarDrawerPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seekBarDrawerPriorityArr);
    }

    public static SeekBarDrawerPriority valueOf(String str) {
        return (SeekBarDrawerPriority) Enum.valueOf(SeekBarDrawerPriority.class, str);
    }

    public SeekBarDrawerPriority(String str, int i) {
    }
}
