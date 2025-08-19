package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import X.C2198081Atf;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LyricsStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LyricsStatus[] $VALUES;
    public static final C2198081Atf Companion;
    public static final LyricsStatus ERROR;
    public static final LyricsStatus HAS_LYRICS;
    public static final LyricsStatus HIDE_LYRIC;
    public static final LyricsStatus INSTRUMENTAL;
    public static final LyricsStatus LOADING;
    public static final LyricsStatus NO_LYRICS;
    public final String value;

    public static EnumEntries<LyricsStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LyricsStatus[] values() {
        return (LyricsStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Atf] */
    static {
        LyricsStatus lyricsStatus = new LyricsStatus("LOADING", 0, "loading");
        LOADING = lyricsStatus;
        LyricsStatus lyricsStatus2 = new LyricsStatus("INSTRUMENTAL", 1, "instrumental");
        INSTRUMENTAL = lyricsStatus2;
        LyricsStatus lyricsStatus3 = new LyricsStatus("NO_LYRICS", 2, "no_lyrics");
        NO_LYRICS = lyricsStatus3;
        LyricsStatus lyricsStatus4 = new LyricsStatus("HAS_LYRICS", 3, "has_lyrics");
        HAS_LYRICS = lyricsStatus4;
        LyricsStatus lyricsStatus5 = new LyricsStatus("ERROR", 4, "error");
        ERROR = lyricsStatus5;
        LyricsStatus lyricsStatus6 = new LyricsStatus("HIDE_LYRIC", 5, "hide_lyric");
        HIDE_LYRIC = lyricsStatus6;
        LyricsStatus[] lyricsStatusArr = {lyricsStatus, lyricsStatus2, lyricsStatus3, lyricsStatus4, lyricsStatus5, lyricsStatus6};
        $VALUES = lyricsStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lyricsStatusArr);
        Companion = new Object() { // from class: X.1Atf
        };
    }

    public static LyricsStatus valueOf(String str) {
        return (LyricsStatus) Enum.valueOf(LyricsStatus.class, str);
    }

    public LyricsStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
