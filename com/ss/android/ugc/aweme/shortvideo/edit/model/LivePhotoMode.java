package com.ss.android.ugc.aweme.shortvideo.edit.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class LivePhotoMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePhotoMode[] $VALUES;
    public static final LivePhotoMode LIVE;
    public static final LivePhotoMode LOOP;
    public static final LivePhotoMode STATIC;
    public static final LivePhotoMode UNKNOWN;
    public final String desc;
    public final int modeValue;

    public static EnumEntries<LivePhotoMode> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getModeValue() {
        return this.modeValue;
    }

    public static LivePhotoMode[] values() {
        return (LivePhotoMode[]) $VALUES.clone();
    }

    static {
        LivePhotoMode livePhotoMode = new LivePhotoMode("STATIC", 0, 3, "still");
        STATIC = livePhotoMode;
        LivePhotoMode livePhotoMode2 = new LivePhotoMode("LOOP", 1, 2, "loop");
        LOOP = livePhotoMode2;
        LivePhotoMode livePhotoMode3 = new LivePhotoMode("LIVE", 2, 1, "live");
        LIVE = livePhotoMode3;
        LivePhotoMode livePhotoMode4 = new LivePhotoMode("UNKNOWN", 3, 0, "unknown");
        UNKNOWN = livePhotoMode4;
        LivePhotoMode[] livePhotoModeArr = {livePhotoMode, livePhotoMode2, livePhotoMode3, livePhotoMode4};
        $VALUES = livePhotoModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePhotoModeArr);
    }

    public static LivePhotoMode valueOf(String str) {
        return (LivePhotoMode) Enum.valueOf(LivePhotoMode.class, str);
    }

    public LivePhotoMode(String str, int i, int i2, String str2) {
        this.modeValue = i2;
        this.desc = str2;
    }
}
