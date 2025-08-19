package com.ss.android.ugc.aweme.trends.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MaterialCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MaterialCardStatus[] $VALUES;
    public static final MaterialCardStatus BIND;
    public static final MaterialCardStatus LOADING;
    public static final MaterialCardStatus NONE;

    public static EnumEntries<MaterialCardStatus> getEntries() {
        return $ENTRIES;
    }

    public static MaterialCardStatus[] values() {
        return (MaterialCardStatus[]) $VALUES.clone();
    }

    static {
        MaterialCardStatus materialCardStatus = new MaterialCardStatus("NONE", 0);
        NONE = materialCardStatus;
        MaterialCardStatus materialCardStatus2 = new MaterialCardStatus("LOADING", 1);
        LOADING = materialCardStatus2;
        MaterialCardStatus materialCardStatus3 = new MaterialCardStatus("BIND", 2);
        BIND = materialCardStatus3;
        MaterialCardStatus[] materialCardStatusArr = {materialCardStatus, materialCardStatus2, materialCardStatus3};
        $VALUES = materialCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(materialCardStatusArr);
    }

    public static MaterialCardStatus valueOf(String str) {
        return (MaterialCardStatus) Enum.valueOf(MaterialCardStatus.class, str);
    }

    public MaterialCardStatus(String str, int i) {
    }
}
