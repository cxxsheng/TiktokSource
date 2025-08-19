package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.C774830UKw;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EnjoyCardPayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnjoyCardPayStatus[] $VALUES;
    public static final EnjoyCardPayStatus CANCEL;
    public static final C774830UKw Companion;
    public static final EnjoyCardPayStatus FAIL;
    public static final EnjoyCardPayStatus SUCCESS;
    public static final EnjoyCardPayStatus UNKNOWN;
    public final String value;

    public static EnumEntries<EnjoyCardPayStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EnjoyCardPayStatus[] values() {
        return (EnjoyCardPayStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0UKw] */
    static {
        EnjoyCardPayStatus enjoyCardPayStatus = new EnjoyCardPayStatus("SUCCESS", 0, "success");
        SUCCESS = enjoyCardPayStatus;
        EnjoyCardPayStatus enjoyCardPayStatus2 = new EnjoyCardPayStatus("FAIL", 1, "fail");
        FAIL = enjoyCardPayStatus2;
        EnjoyCardPayStatus enjoyCardPayStatus3 = new EnjoyCardPayStatus("UNKNOWN", 2, "unknown");
        UNKNOWN = enjoyCardPayStatus3;
        EnjoyCardPayStatus enjoyCardPayStatus4 = new EnjoyCardPayStatus("CANCEL", 3, "cancel");
        CANCEL = enjoyCardPayStatus4;
        EnjoyCardPayStatus[] enjoyCardPayStatusArr = {enjoyCardPayStatus, enjoyCardPayStatus2, enjoyCardPayStatus3, enjoyCardPayStatus4};
        $VALUES = enjoyCardPayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enjoyCardPayStatusArr);
        Companion = new Object() { // from class: X.0UKw
        };
    }

    public static EnjoyCardPayStatus valueOf(String str) {
        return (EnjoyCardPayStatus) Enum.valueOf(EnjoyCardPayStatus.class, str);
    }

    public EnjoyCardPayStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
