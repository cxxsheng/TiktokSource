package com.ss.android.ugc.aweme.feed.data.processor;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FTFeedCustomInsertDataPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTFeedCustomInsertDataPriority[] $VALUES;
    public static final FTFeedCustomInsertDataPriority CONTACT_PERMISSION_CARD;
    public static final FTFeedCustomInsertDataPriority IM_GREET_CARD;
    public static final FTFeedCustomInsertDataPriority MATE_OBD_CARD;
    public static final FTFeedCustomInsertDataPriority MATE_REC_CARD;
    public static final FTFeedCustomInsertDataPriority RECOMMEND_CARD;
    public final int value;

    public static EnumEntries<FTFeedCustomInsertDataPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FTFeedCustomInsertDataPriority[] values() {
        return (FTFeedCustomInsertDataPriority[]) $VALUES.clone();
    }

    static {
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority = new FTFeedCustomInsertDataPriority("MATE_OBD_CARD", 0, 1000);
        MATE_OBD_CARD = fTFeedCustomInsertDataPriority;
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority2 = new FTFeedCustomInsertDataPriority("MATE_REC_CARD", 1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        MATE_REC_CARD = fTFeedCustomInsertDataPriority2;
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority3 = new FTFeedCustomInsertDataPriority("CONTACT_PERMISSION_CARD", 2, 3000);
        CONTACT_PERMISSION_CARD = fTFeedCustomInsertDataPriority3;
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority4 = new FTFeedCustomInsertDataPriority("RECOMMEND_CARD", 3, ReportExperiment.REPORT_RANDOM_MAX);
        RECOMMEND_CARD = fTFeedCustomInsertDataPriority4;
        FTFeedCustomInsertDataPriority fTFeedCustomInsertDataPriority5 = new FTFeedCustomInsertDataPriority("IM_GREET_CARD", 4, 5000);
        IM_GREET_CARD = fTFeedCustomInsertDataPriority5;
        FTFeedCustomInsertDataPriority[] fTFeedCustomInsertDataPriorityArr = {fTFeedCustomInsertDataPriority, fTFeedCustomInsertDataPriority2, fTFeedCustomInsertDataPriority3, fTFeedCustomInsertDataPriority4, fTFeedCustomInsertDataPriority5};
        $VALUES = fTFeedCustomInsertDataPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTFeedCustomInsertDataPriorityArr);
    }

    public static FTFeedCustomInsertDataPriority valueOf(String str) {
        return (FTFeedCustomInsertDataPriority) Enum.valueOf(FTFeedCustomInsertDataPriority.class, str);
    }

    public FTFeedCustomInsertDataPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
