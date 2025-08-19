package com.ss.android.ugc.aweme.helper.ambient.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AmbientAppearStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AmbientAppearStatus[] $VALUES;
    public static final AmbientAppearStatus APPEAR;
    public static final AmbientAppearStatus DISAPPEAR;
    public static final AmbientAppearStatus IDLE;

    public static EnumEntries<AmbientAppearStatus> getEntries() {
        return $ENTRIES;
    }

    public static AmbientAppearStatus[] values() {
        return (AmbientAppearStatus[]) $VALUES.clone();
    }

    static {
        AmbientAppearStatus ambientAppearStatus = new AmbientAppearStatus("IDLE", 0);
        IDLE = ambientAppearStatus;
        AmbientAppearStatus ambientAppearStatus2 = new AmbientAppearStatus("APPEAR", 1);
        APPEAR = ambientAppearStatus2;
        AmbientAppearStatus ambientAppearStatus3 = new AmbientAppearStatus("DISAPPEAR", 2);
        DISAPPEAR = ambientAppearStatus3;
        AmbientAppearStatus[] ambientAppearStatusArr = {ambientAppearStatus, ambientAppearStatus2, ambientAppearStatus3};
        $VALUES = ambientAppearStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ambientAppearStatusArr);
    }

    public static AmbientAppearStatus valueOf(String str) {
        return (AmbientAppearStatus) Enum.valueOf(AmbientAppearStatus.class, str);
    }

    public AmbientAppearStatus(String str, int i) {
    }
}
