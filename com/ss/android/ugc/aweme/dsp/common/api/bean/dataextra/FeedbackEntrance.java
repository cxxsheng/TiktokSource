package com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra;

import X.C2198071Ate;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class FeedbackEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedbackEntrance[] $VALUES;
    public static final C2198071Ate Companion;
    public static final FeedbackEntrance TRACK;
    public static final FeedbackEntrance UGC_VIDEO;
    public final String value;

    public static EnumEntries<FeedbackEntrance> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FeedbackEntrance[] values() {
        return (FeedbackEntrance[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Ate] */
    static {
        FeedbackEntrance feedbackEntrance = new FeedbackEntrance("TRACK", 0, "track");
        TRACK = feedbackEntrance;
        FeedbackEntrance feedbackEntrance2 = new FeedbackEntrance("UGC_VIDEO", 1, "ugc_video");
        UGC_VIDEO = feedbackEntrance2;
        FeedbackEntrance[] feedbackEntranceArr = {feedbackEntrance, feedbackEntrance2};
        $VALUES = feedbackEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackEntranceArr);
        Companion = new Object() { // from class: X.1Ate
        };
    }

    public static FeedbackEntrance valueOf(String str) {
        return (FeedbackEntrance) Enum.valueOf(FeedbackEntrance.class, str);
    }

    public FeedbackEntrance(String str, int i, String str2) {
        this.value = str2;
    }
}
