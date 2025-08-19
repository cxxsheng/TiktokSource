package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedbackOpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedbackOpType[] $VALUES;
    public static final FeedbackOpType DEFAULT;
    public static final FeedbackOpType GIFT;
    public final int value;

    public static EnumEntries<FeedbackOpType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FeedbackOpType[] values() {
        return (FeedbackOpType[]) $VALUES.clone();
    }

    static {
        FeedbackOpType feedbackOpType = new FeedbackOpType("DEFAULT", 0, 1);
        DEFAULT = feedbackOpType;
        FeedbackOpType feedbackOpType2 = new FeedbackOpType("GIFT", 1, 2);
        GIFT = feedbackOpType2;
        FeedbackOpType[] feedbackOpTypeArr = {feedbackOpType, feedbackOpType2};
        $VALUES = feedbackOpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackOpTypeArr);
    }

    public static FeedbackOpType valueOf(String str) {
        return (FeedbackOpType) Enum.valueOf(FeedbackOpType.class, str);
    }

    public FeedbackOpType(String str, int i, int i2) {
        this.value = i2;
    }
}
