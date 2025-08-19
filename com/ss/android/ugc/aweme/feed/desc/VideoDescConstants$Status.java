package com.ss.android.ugc.aweme.feed.desc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class VideoDescConstants$Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoDescConstants$Status[] $VALUES;
    public static final VideoDescConstants$Status COLLAPSED;
    public static final VideoDescConstants$Status COLLAPSE_START;
    public static final VideoDescConstants$Status EXPANDED;
    public static final VideoDescConstants$Status EXPAND_START;
    public static final VideoDescConstants$Status RENDER_FINISH;

    public static EnumEntries<VideoDescConstants$Status> getEntries() {
        return $ENTRIES;
    }

    public static VideoDescConstants$Status[] values() {
        return (VideoDescConstants$Status[]) $VALUES.clone();
    }

    static {
        VideoDescConstants$Status videoDescConstants$Status = new VideoDescConstants$Status("RENDER_FINISH", 0);
        RENDER_FINISH = videoDescConstants$Status;
        VideoDescConstants$Status videoDescConstants$Status2 = new VideoDescConstants$Status("COLLAPSE_START", 1);
        COLLAPSE_START = videoDescConstants$Status2;
        VideoDescConstants$Status videoDescConstants$Status3 = new VideoDescConstants$Status("COLLAPSED", 2);
        COLLAPSED = videoDescConstants$Status3;
        VideoDescConstants$Status videoDescConstants$Status4 = new VideoDescConstants$Status("EXPAND_START", 3);
        EXPAND_START = videoDescConstants$Status4;
        VideoDescConstants$Status videoDescConstants$Status5 = new VideoDescConstants$Status("EXPANDED", 4);
        EXPANDED = videoDescConstants$Status5;
        VideoDescConstants$Status[] videoDescConstants$StatusArr = {videoDescConstants$Status, videoDescConstants$Status2, videoDescConstants$Status3, videoDescConstants$Status4, videoDescConstants$Status5};
        $VALUES = videoDescConstants$StatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoDescConstants$StatusArr);
    }

    public static VideoDescConstants$Status valueOf(String str) {
        return (VideoDescConstants$Status) Enum.valueOf(VideoDescConstants$Status.class, str);
    }

    public VideoDescConstants$Status(String str, int i) {
    }
}
