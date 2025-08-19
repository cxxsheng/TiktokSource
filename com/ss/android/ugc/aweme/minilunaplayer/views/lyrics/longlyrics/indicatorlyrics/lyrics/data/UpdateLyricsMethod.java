package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class UpdateLyricsMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateLyricsMethod[] $VALUES;
    public static final UpdateLyricsMethod INIT;
    public static final UpdateLyricsMethod PLAYER;
    public static final UpdateLyricsMethod PLAYING_LYRIC_VIEW_INDEX_CHANGED;
    public static final UpdateLyricsMethod SEEK_COMPLETE;
    public static final UpdateLyricsMethod SELECTED_LYRIC_CHANGED;

    public static EnumEntries<UpdateLyricsMethod> getEntries() {
        return $ENTRIES;
    }

    public static UpdateLyricsMethod[] values() {
        return (UpdateLyricsMethod[]) $VALUES.clone();
    }

    static {
        UpdateLyricsMethod updateLyricsMethod = new UpdateLyricsMethod("INIT", 0);
        INIT = updateLyricsMethod;
        UpdateLyricsMethod updateLyricsMethod2 = new UpdateLyricsMethod("PLAYER", 1);
        PLAYER = updateLyricsMethod2;
        UpdateLyricsMethod updateLyricsMethod3 = new UpdateLyricsMethod("SEEK_COMPLETE", 2);
        SEEK_COMPLETE = updateLyricsMethod3;
        UpdateLyricsMethod updateLyricsMethod4 = new UpdateLyricsMethod("SELECTED_LYRIC_CHANGED", 3);
        SELECTED_LYRIC_CHANGED = updateLyricsMethod4;
        UpdateLyricsMethod updateLyricsMethod5 = new UpdateLyricsMethod("PLAYING_LYRIC_VIEW_INDEX_CHANGED", 4);
        PLAYING_LYRIC_VIEW_INDEX_CHANGED = updateLyricsMethod5;
        UpdateLyricsMethod[] updateLyricsMethodArr = {updateLyricsMethod, updateLyricsMethod2, updateLyricsMethod3, updateLyricsMethod4, updateLyricsMethod5};
        $VALUES = updateLyricsMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateLyricsMethodArr);
    }

    public static UpdateLyricsMethod valueOf(String str) {
        return (UpdateLyricsMethod) Enum.valueOf(UpdateLyricsMethod.class, str);
    }

    public UpdateLyricsMethod(String str, int i) {
    }
}
