package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SentenceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SentenceType[] $VALUES;
    public static final SentenceType LYRIC_CONTRIBUTOR;
    public static final SentenceType LYRIC_ORIGIN_CONTENT;
    public static final SentenceType LYRIC_SONG_MAKER;

    public static EnumEntries<SentenceType> getEntries() {
        return $ENTRIES;
    }

    public static SentenceType[] values() {
        return (SentenceType[]) $VALUES.clone();
    }

    static {
        SentenceType sentenceType = new SentenceType("LYRIC_SONG_MAKER", 0);
        LYRIC_SONG_MAKER = sentenceType;
        SentenceType sentenceType2 = new SentenceType("LYRIC_CONTRIBUTOR", 1);
        LYRIC_CONTRIBUTOR = sentenceType2;
        SentenceType sentenceType3 = new SentenceType("LYRIC_ORIGIN_CONTENT", 2);
        LYRIC_ORIGIN_CONTENT = sentenceType3;
        SentenceType[] sentenceTypeArr = {sentenceType, sentenceType2, sentenceType3};
        $VALUES = sentenceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sentenceTypeArr);
    }

    public static SentenceType valueOf(String str) {
        return (SentenceType) Enum.valueOf(SentenceType.class, str);
    }

    public SentenceType(String str, int i) {
    }
}
