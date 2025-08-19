package com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LifecycleOwnerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifecycleOwnerType[] $VALUES;
    public static final LifecycleOwnerType ACTIVITY;
    public static final LifecycleOwnerType FRAGMENT;
    public final String desc;

    public static EnumEntries<LifecycleOwnerType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static LifecycleOwnerType[] values() {
        return (LifecycleOwnerType[]) $VALUES.clone();
    }

    static {
        LifecycleOwnerType lifecycleOwnerType = new LifecycleOwnerType("ACTIVITY", 0, "activity");
        ACTIVITY = lifecycleOwnerType;
        LifecycleOwnerType lifecycleOwnerType2 = new LifecycleOwnerType("FRAGMENT", 1, "fragment");
        FRAGMENT = lifecycleOwnerType2;
        LifecycleOwnerType[] lifecycleOwnerTypeArr = {lifecycleOwnerType, lifecycleOwnerType2};
        $VALUES = lifecycleOwnerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleOwnerTypeArr);
    }

    public static LifecycleOwnerType valueOf(String str) {
        return (LifecycleOwnerType) Enum.valueOf(LifecycleOwnerType.class, str);
    }

    public LifecycleOwnerType(String str, int i, String str2) {
        this.desc = str2;
    }
}
