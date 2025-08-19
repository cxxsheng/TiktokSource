package com.bytedance.gamecp.cloudgame_impl.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedbackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedbackType[] $VALUES;
    public static final FeedbackType ABNORMAL;
    public static final FeedbackType BLACKSCREEN;
    public static final FeedbackType IMAGEBLURRY;
    public static final FeedbackType NONE;
    public static final FeedbackType OPERATIONLAG;
    public final int type;

    public static EnumEntries<FeedbackType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FeedbackType[] values() {
        return (FeedbackType[]) $VALUES.clone();
    }

    static {
        FeedbackType feedbackType = new FeedbackType("NONE", 0, 0);
        NONE = feedbackType;
        FeedbackType feedbackType2 = new FeedbackType("ABNORMAL", 1, 1);
        ABNORMAL = feedbackType2;
        FeedbackType feedbackType3 = new FeedbackType("BLACKSCREEN", 2, 2);
        BLACKSCREEN = feedbackType3;
        FeedbackType feedbackType4 = new FeedbackType("OPERATIONLAG", 3, 3);
        OPERATIONLAG = feedbackType4;
        FeedbackType feedbackType5 = new FeedbackType("IMAGEBLURRY", 4, 4);
        IMAGEBLURRY = feedbackType5;
        FeedbackType[] feedbackTypeArr = {feedbackType, feedbackType2, feedbackType3, feedbackType4, feedbackType5};
        $VALUES = feedbackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackTypeArr);
    }

    public static FeedbackType valueOf(String str) {
        return (FeedbackType) Enum.valueOf(FeedbackType.class, str);
    }

    public FeedbackType(String str, int i, int i2) {
        this.type = i2;
    }
}
