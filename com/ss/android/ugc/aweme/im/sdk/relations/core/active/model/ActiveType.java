package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ActiveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActiveType[] $VALUES;
    public static final ActiveType FRIEND_ACTIVE;
    public static final ActiveType GROUP_MEMBER_ACTIVE;
    public final int value;

    public static EnumEntries<ActiveType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActiveType[] values() {
        return (ActiveType[]) $VALUES.clone();
    }

    static {
        ActiveType activeType = new ActiveType("FRIEND_ACTIVE", 0, 1);
        FRIEND_ACTIVE = activeType;
        ActiveType activeType2 = new ActiveType("GROUP_MEMBER_ACTIVE", 1, 2);
        GROUP_MEMBER_ACTIVE = activeType2;
        ActiveType[] activeTypeArr = {activeType, activeType2};
        $VALUES = activeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activeTypeArr);
    }

    public static ActiveType valueOf(String str) {
        return (ActiveType) Enum.valueOf(ActiveType.class, str);
    }

    public ActiveType(String str, int i, int i2) {
        this.value = i2;
    }
}
