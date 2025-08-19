package com.ss.android.ugc.aweme.dsp.common.api.bean.dsp;

import X.C2195311ApC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class CopyrightStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CopyrightStatus[] $VALUES;
    public static final C2195311ApC Companion;
    public static final CopyrightStatus DSP_STATUS_INVISIBLE;
    public static final CopyrightStatus DSP_STATUS_NORMAL;
    public static final CopyrightStatus DSP_STATUS_PREVIEW;
    public static final CopyrightStatus DSP_STATUS_RIGHTS_UNDEFINED;
    public static final CopyrightStatus DSP_STATUS_UNPLAYABLE;
    public static final CopyrightStatus LUNA_STATUS_INVISIBLE_NOT_OPERATE;
    public static final CopyrightStatus LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL;
    public final long dspStatus;

    public static EnumEntries<CopyrightStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getDspStatus() {
        return this.dspStatus;
    }

    public static CopyrightStatus[] values() {
        return (CopyrightStatus[]) $VALUES.clone();
    }

    public final boolean canPlay() {
        if (this != DSP_STATUS_NORMAL && this != DSP_STATUS_PREVIEW && this != LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL) {
            return false;
        }
        return true;
    }

    static {
        CopyrightStatus copyrightStatus = new CopyrightStatus("DSP_STATUS_NORMAL", 0, 0L);
        DSP_STATUS_NORMAL = copyrightStatus;
        CopyrightStatus copyrightStatus2 = new CopyrightStatus("DSP_STATUS_PREVIEW", 1, 5L);
        DSP_STATUS_PREVIEW = copyrightStatus2;
        CopyrightStatus copyrightStatus3 = new CopyrightStatus("DSP_STATUS_UNPLAYABLE", 2, 10L);
        DSP_STATUS_UNPLAYABLE = copyrightStatus3;
        CopyrightStatus copyrightStatus4 = new CopyrightStatus("DSP_STATUS_INVISIBLE", 3, 20L);
        DSP_STATUS_INVISIBLE = copyrightStatus4;
        CopyrightStatus copyrightStatus5 = new CopyrightStatus("LUNA_STATUS_INVISIBLE_NOT_OPERATE", 4, 30L);
        LUNA_STATUS_INVISIBLE_NOT_OPERATE = copyrightStatus5;
        CopyrightStatus copyrightStatus6 = new CopyrightStatus("LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL", 5, 40L);
        LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL = copyrightStatus6;
        CopyrightStatus copyrightStatus7 = new CopyrightStatus("DSP_STATUS_RIGHTS_UNDEFINED", 6, Long.MAX_VALUE);
        DSP_STATUS_RIGHTS_UNDEFINED = copyrightStatus7;
        CopyrightStatus[] copyrightStatusArr = {copyrightStatus, copyrightStatus2, copyrightStatus3, copyrightStatus4, copyrightStatus5, copyrightStatus6, copyrightStatus7};
        $VALUES = copyrightStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(copyrightStatusArr);
        Companion = new C2195311ApC();
    }

    public static CopyrightStatus valueOf(String str) {
        return (CopyrightStatus) Enum.valueOf(CopyrightStatus.class, str);
    }

    public CopyrightStatus(String str, int i, long j) {
        this.dspStatus = j;
    }
}
