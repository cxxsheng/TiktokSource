package com.ss.android.ugc.aweme.payment.trackevent;

import com.coremedia.iso.boxes.FreeBox;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CeWatchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeWatchStatus[] $VALUES;
    public static final CeWatchStatus AUTO_SLIDE_INNER;
    public static final CeWatchStatus FREE;
    public static final CeWatchStatus NO_TRY;
    public static final CeWatchStatus SUCCESS;
    public static final CeWatchStatus TRY;
    public static final CeWatchStatus TRY_END;
    public static final CeWatchStatus UNLOCK;
    public final String value;

    public static EnumEntries<CeWatchStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CeWatchStatus[] values() {
        return (CeWatchStatus[]) $VALUES.clone();
    }

    static {
        CeWatchStatus ceWatchStatus = new CeWatchStatus("NO_TRY", 0, "no_try");
        NO_TRY = ceWatchStatus;
        CeWatchStatus ceWatchStatus2 = new CeWatchStatus("TRY", 1, "try");
        TRY = ceWatchStatus2;
        CeWatchStatus ceWatchStatus3 = new CeWatchStatus("TRY_END", 2, "tryend");
        TRY_END = ceWatchStatus3;
        CeWatchStatus ceWatchStatus4 = new CeWatchStatus("SUCCESS", 3, "success");
        SUCCESS = ceWatchStatus4;
        CeWatchStatus ceWatchStatus5 = new CeWatchStatus("FREE", 4, FreeBox.TYPE);
        FREE = ceWatchStatus5;
        CeWatchStatus ceWatchStatus6 = new CeWatchStatus("UNLOCK", 5, "unlock");
        UNLOCK = ceWatchStatus6;
        CeWatchStatus ceWatchStatus7 = new CeWatchStatus("AUTO_SLIDE_INNER", 6, "auto_slide_inner");
        AUTO_SLIDE_INNER = ceWatchStatus7;
        CeWatchStatus[] ceWatchStatusArr = {ceWatchStatus, ceWatchStatus2, ceWatchStatus3, ceWatchStatus4, ceWatchStatus5, ceWatchStatus6, ceWatchStatus7};
        $VALUES = ceWatchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceWatchStatusArr);
    }

    public static CeWatchStatus valueOf(String str) {
        return (CeWatchStatus) Enum.valueOf(CeWatchStatus.class, str);
    }

    public CeWatchStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
