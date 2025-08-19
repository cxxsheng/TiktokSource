package com.bytedance.ies.ugc.aweme.cube.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class DelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DelegateStatus[] $VALUES;
    public static final DelegateStatus INIT = new DelegateStatus("INIT", 0);
    public static final DelegateStatus LOADING = new DelegateStatus("LOADING", 1);
    public static final DelegateStatus SUCCESS = new DelegateStatus("SUCCESS", 2);
    public static final DelegateStatus FAIL = new DelegateStatus("FAIL", 3);
    public static final DelegateStatus DESTROYED = new DelegateStatus("DESTROYED", 4);

    public static final /* synthetic */ DelegateStatus[] $values() {
        return new DelegateStatus[]{INIT, LOADING, SUCCESS, FAIL, DESTROYED};
    }

    public static EnumEntries<DelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static DelegateStatus[] values() {
        return (DelegateStatus[]) $VALUES.clone();
    }

    static {
        DelegateStatus[] delegateStatusArr$values = $values();
        $VALUES = delegateStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(delegateStatusArr$values);
    }

    public static DelegateStatus valueOf(String str) {
        return (DelegateStatus) Enum.valueOf(DelegateStatus.class, str);
    }

    public DelegateStatus(String str, int i) {
    }
}
