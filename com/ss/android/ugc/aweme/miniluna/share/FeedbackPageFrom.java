package com.ss.android.ugc.aweme.miniluna.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class FeedbackPageFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedbackPageFrom[] $VALUES;
    public static final FeedbackPageFrom MINI_LUNA;
    public static final FeedbackPageFrom MUSIC_CARD;
    public final String logValue;

    public static EnumEntries<FeedbackPageFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getLogValue() {
        return this.logValue;
    }

    public static FeedbackPageFrom[] values() {
        return (FeedbackPageFrom[]) $VALUES.clone();
    }

    static {
        FeedbackPageFrom feedbackPageFrom = new FeedbackPageFrom("MINI_LUNA", 0, "mini_luna");
        MINI_LUNA = feedbackPageFrom;
        FeedbackPageFrom feedbackPageFrom2 = new FeedbackPageFrom("MUSIC_CARD", 1, "music_card");
        MUSIC_CARD = feedbackPageFrom2;
        FeedbackPageFrom[] feedbackPageFromArr = {feedbackPageFrom, feedbackPageFrom2};
        $VALUES = feedbackPageFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackPageFromArr);
    }

    public static FeedbackPageFrom valueOf(String str) {
        return (FeedbackPageFrom) Enum.valueOf(FeedbackPageFrom.class, str);
    }

    public FeedbackPageFrom(String str, int i, String str2) {
        this.logValue = str2;
    }
}
