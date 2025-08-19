package com.bytedance.ies.ugc.aweme.classroom.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PunishmentStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PunishmentStatus[] $VALUES;
    public static final PunishmentStatus Banned;
    public static final PunishmentStatus Normal;
    public final int value;

    public static EnumEntries<PunishmentStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PunishmentStatus[] values() {
        return (PunishmentStatus[]) $VALUES.clone();
    }

    static {
        PunishmentStatus punishmentStatus = new PunishmentStatus("Normal", 0, 0);
        Normal = punishmentStatus;
        PunishmentStatus punishmentStatus2 = new PunishmentStatus("Banned", 1, 1);
        Banned = punishmentStatus2;
        PunishmentStatus[] punishmentStatusArr = {punishmentStatus, punishmentStatus2};
        $VALUES = punishmentStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(punishmentStatusArr);
    }

    public static PunishmentStatus valueOf(String str) {
        return (PunishmentStatus) Enum.valueOf(PunishmentStatus.class, str);
    }

    public PunishmentStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
