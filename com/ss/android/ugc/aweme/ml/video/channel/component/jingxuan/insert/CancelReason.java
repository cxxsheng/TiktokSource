package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class CancelReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CancelReason[] $VALUES;
    public static final CancelReason AUTO_REFRESH;
    public static final CancelReason AVOIDANCE;
    public static final CancelReason BACKUP;
    public static final CancelReason EMPTY;
    public static final CancelReason REPETITION;
    public static final CancelReason REQUEST_ERROR;
    public static final CancelReason SLIDE;
    public static final CancelReason TOUCH;
    public final String value;

    public static EnumEntries<CancelReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CancelReason[] values() {
        return (CancelReason[]) $VALUES.clone();
    }

    static {
        CancelReason cancelReason = new CancelReason("TOUCH", 0, "touch");
        TOUCH = cancelReason;
        CancelReason cancelReason2 = new CancelReason("BACKUP", 1, "backup");
        BACKUP = cancelReason2;
        CancelReason cancelReason3 = new CancelReason("REPETITION", 2, "repetition");
        REPETITION = cancelReason3;
        CancelReason cancelReason4 = new CancelReason("SLIDE", 3, "slide");
        SLIDE = cancelReason4;
        CancelReason cancelReason5 = new CancelReason("EMPTY", 4, "empty");
        EMPTY = cancelReason5;
        CancelReason cancelReason6 = new CancelReason("REQUEST_ERROR", 5, "request_error");
        REQUEST_ERROR = cancelReason6;
        CancelReason cancelReason7 = new CancelReason("AVOIDANCE", 6, "avoidance");
        AVOIDANCE = cancelReason7;
        CancelReason cancelReason8 = new CancelReason("AUTO_REFRESH", 7, "auto_refresh");
        AUTO_REFRESH = cancelReason8;
        CancelReason[] cancelReasonArr = {cancelReason, cancelReason2, cancelReason3, cancelReason4, cancelReason5, cancelReason6, cancelReason7, cancelReason8};
        $VALUES = cancelReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cancelReasonArr);
    }

    public static CancelReason valueOf(String str) {
        return (CancelReason) Enum.valueOf(CancelReason.class, str);
    }

    public CancelReason(String str, int i, String str2) {
        this.value = str2;
    }
}
