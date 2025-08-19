package com.ss.android.ugc.aweme.commerce.sdk.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MallAbstractBubbleResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallAbstractBubbleResult[] $VALUES;
    public static final MallAbstractBubbleResult SAME_UNIQUE_ID;
    public static final MallAbstractBubbleResult SUCCESS;
    public final String value;

    public static EnumEntries<MallAbstractBubbleResult> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MallAbstractBubbleResult[] values() {
        return (MallAbstractBubbleResult[]) $VALUES.clone();
    }

    static {
        MallAbstractBubbleResult mallAbstractBubbleResult = new MallAbstractBubbleResult("SAME_UNIQUE_ID", 0, "same_unique_id");
        SAME_UNIQUE_ID = mallAbstractBubbleResult;
        MallAbstractBubbleResult mallAbstractBubbleResult2 = new MallAbstractBubbleResult("SUCCESS", 1, "success");
        SUCCESS = mallAbstractBubbleResult2;
        MallAbstractBubbleResult[] mallAbstractBubbleResultArr = {mallAbstractBubbleResult, mallAbstractBubbleResult2};
        $VALUES = mallAbstractBubbleResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallAbstractBubbleResultArr);
    }

    public static MallAbstractBubbleResult valueOf(String str) {
        return (MallAbstractBubbleResult) Enum.valueOf(MallAbstractBubbleResult.class, str);
    }

    public MallAbstractBubbleResult(String str, int i, String str2) {
        this.value = str2;
    }
}
