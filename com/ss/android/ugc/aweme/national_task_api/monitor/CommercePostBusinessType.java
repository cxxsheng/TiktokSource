package com.ss.android.ugc.aweme.national_task_api.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class CommercePostBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommercePostBusinessType[] $VALUES;
    public static final CommercePostBusinessType NATIONAL_TASK;
    public static final CommercePostBusinessType NATIONAL_TASK_CHALLENGE;
    public static final CommercePostBusinessType NONE;
    public static final CommercePostBusinessType STAR_ATLAS;
    public final String value;

    public static EnumEntries<CommercePostBusinessType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CommercePostBusinessType[] values() {
        return (CommercePostBusinessType[]) $VALUES.clone();
    }

    static {
        CommercePostBusinessType commercePostBusinessType = new CommercePostBusinessType("NONE", 0, "none");
        NONE = commercePostBusinessType;
        CommercePostBusinessType commercePostBusinessType2 = new CommercePostBusinessType("NATIONAL_TASK_CHALLENGE", 1, "national_task_challenge");
        NATIONAL_TASK_CHALLENGE = commercePostBusinessType2;
        CommercePostBusinessType commercePostBusinessType3 = new CommercePostBusinessType("NATIONAL_TASK", 2, "national_task");
        NATIONAL_TASK = commercePostBusinessType3;
        CommercePostBusinessType commercePostBusinessType4 = new CommercePostBusinessType("STAR_ATLAS", 3, "star_atlas");
        STAR_ATLAS = commercePostBusinessType4;
        CommercePostBusinessType[] commercePostBusinessTypeArr = {commercePostBusinessType, commercePostBusinessType2, commercePostBusinessType3, commercePostBusinessType4};
        $VALUES = commercePostBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commercePostBusinessTypeArr);
    }

    public static CommercePostBusinessType valueOf(String str) {
        return (CommercePostBusinessType) Enum.valueOf(CommercePostBusinessType.class, str);
    }

    public CommercePostBusinessType(String str, int i, String str2) {
        this.value = str2;
    }
}
