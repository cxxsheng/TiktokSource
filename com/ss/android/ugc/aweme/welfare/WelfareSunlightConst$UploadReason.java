package com.ss.android.ugc.aweme.welfare;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WelfareSunlightConst$UploadReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WelfareSunlightConst$UploadReason[] $VALUES;
    public static final WelfareSunlightConst$UploadReason PERIOD;
    public static final WelfareSunlightConst$UploadReason QUIT;

    public static EnumEntries<WelfareSunlightConst$UploadReason> getEntries() {
        return $ENTRIES;
    }

    public static WelfareSunlightConst$UploadReason[] values() {
        return (WelfareSunlightConst$UploadReason[]) $VALUES.clone();
    }

    static {
        WelfareSunlightConst$UploadReason welfareSunlightConst$UploadReason = new WelfareSunlightConst$UploadReason("PERIOD", 0);
        PERIOD = welfareSunlightConst$UploadReason;
        WelfareSunlightConst$UploadReason welfareSunlightConst$UploadReason2 = new WelfareSunlightConst$UploadReason("QUIT", 1);
        QUIT = welfareSunlightConst$UploadReason2;
        WelfareSunlightConst$UploadReason[] welfareSunlightConst$UploadReasonArr = {welfareSunlightConst$UploadReason, welfareSunlightConst$UploadReason2};
        $VALUES = welfareSunlightConst$UploadReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(welfareSunlightConst$UploadReasonArr);
    }

    public static WelfareSunlightConst$UploadReason valueOf(String str) {
        return (WelfareSunlightConst$UploadReason) Enum.valueOf(WelfareSunlightConst$UploadReason.class, str);
    }

    public WelfareSunlightConst$UploadReason(String str, int i) {
    }
}
