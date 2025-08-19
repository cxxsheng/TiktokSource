package com.ss.android.ugc.aweme.profile.tab.smart;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SmartPredictError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SmartPredictError[] $VALUES;
    public static final SmartPredictError PredictFailed;
    public static final SmartPredictError ServiceNotEnable;

    public static EnumEntries<SmartPredictError> getEntries() {
        return $ENTRIES;
    }

    public static SmartPredictError[] values() {
        return (SmartPredictError[]) $VALUES.clone();
    }

    static {
        SmartPredictError smartPredictError = new SmartPredictError("ServiceNotEnable", 0);
        ServiceNotEnable = smartPredictError;
        SmartPredictError smartPredictError2 = new SmartPredictError("PredictFailed", 1);
        PredictFailed = smartPredictError2;
        SmartPredictError[] smartPredictErrorArr = {smartPredictError, smartPredictError2};
        $VALUES = smartPredictErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(smartPredictErrorArr);
    }

    public static SmartPredictError valueOf(String str) {
        return (SmartPredictError) Enum.valueOf(SmartPredictError.class, str);
    }

    public SmartPredictError(String str, int i) {
    }
}
