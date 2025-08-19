package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AiPortraitSlotRoleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AiPortraitSlotRoleType[] $VALUES;
    public static final AiPortraitSlotRoleType AiPortraitSlotRoleTypeAttendee;
    public static final AiPortraitSlotRoleType AiPortraitSlotRoleTypeInitiator;
    public final int value;

    public static EnumEntries<AiPortraitSlotRoleType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AiPortraitSlotRoleType[] values() {
        return (AiPortraitSlotRoleType[]) $VALUES.clone();
    }

    static {
        AiPortraitSlotRoleType aiPortraitSlotRoleType = new AiPortraitSlotRoleType("AiPortraitSlotRoleTypeInitiator", 0, 1);
        AiPortraitSlotRoleTypeInitiator = aiPortraitSlotRoleType;
        AiPortraitSlotRoleType aiPortraitSlotRoleType2 = new AiPortraitSlotRoleType("AiPortraitSlotRoleTypeAttendee", 1, 2);
        AiPortraitSlotRoleTypeAttendee = aiPortraitSlotRoleType2;
        AiPortraitSlotRoleType[] aiPortraitSlotRoleTypeArr = {aiPortraitSlotRoleType, aiPortraitSlotRoleType2};
        $VALUES = aiPortraitSlotRoleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aiPortraitSlotRoleTypeArr);
    }

    public static AiPortraitSlotRoleType valueOf(String str) {
        return (AiPortraitSlotRoleType) Enum.valueOf(AiPortraitSlotRoleType.class, str);
    }

    public AiPortraitSlotRoleType(String str, int i, int i2) {
        this.value = i2;
    }
}
