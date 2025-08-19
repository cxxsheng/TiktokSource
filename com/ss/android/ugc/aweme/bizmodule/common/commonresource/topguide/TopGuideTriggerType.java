package com.ss.android.ugc.aweme.bizmodule.common.commonresource.topguide;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TopGuideTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopGuideTriggerType[] $VALUES;
    public static final TopGuideTriggerType Click;
    public static final TopGuideTriggerType Scroll;
    public static final TopGuideTriggerType Wait;
    public final int value;

    public static EnumEntries<TopGuideTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TopGuideTriggerType[] values() {
        return (TopGuideTriggerType[]) $VALUES.clone();
    }

    static {
        TopGuideTriggerType topGuideTriggerType = new TopGuideTriggerType("Scroll", 0, ReportExperiment.REPORT_RANDOM_MAX);
        Scroll = topGuideTriggerType;
        TopGuideTriggerType topGuideTriggerType2 = new TopGuideTriggerType("Click", 1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        Click = topGuideTriggerType2;
        TopGuideTriggerType topGuideTriggerType3 = new TopGuideTriggerType("Wait", 2, 1000);
        Wait = topGuideTriggerType3;
        TopGuideTriggerType[] topGuideTriggerTypeArr = {topGuideTriggerType, topGuideTriggerType2, topGuideTriggerType3};
        $VALUES = topGuideTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topGuideTriggerTypeArr);
    }

    public static TopGuideTriggerType valueOf(String str) {
        return (TopGuideTriggerType) Enum.valueOf(TopGuideTriggerType.class, str);
    }

    public TopGuideTriggerType(String str, int i, int i2) {
        this.value = i2;
    }
}
