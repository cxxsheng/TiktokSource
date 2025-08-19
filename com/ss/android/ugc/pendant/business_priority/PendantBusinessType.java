package com.ss.android.ugc.pendant.business_priority;

import X.C1132490fT2;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class PendantBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantBusinessType[] $VALUES;
    public static final PendantBusinessType BUBBLE;
    public static final C1132490fT2 Companion;
    public static final PendantBusinessType NEW_USER;
    public static final PendantBusinessType RED_PACKET_DEFAULT;
    public static final PendantBusinessType SCHEDULE;
    public static final PendantBusinessType SHOPPING;
    public static final PendantBusinessType UNACTIVATED;
    public static final PendantBusinessType VIDEO_TASK;
    public final int priority;

    public static EnumEntries<PendantBusinessType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static PendantBusinessType[] values() {
        return (PendantBusinessType[]) $VALUES.clone();
    }

    static {
        PendantBusinessType pendantBusinessType = new PendantBusinessType("RED_PACKET_DEFAULT", 0, 100);
        RED_PACKET_DEFAULT = pendantBusinessType;
        PendantBusinessType pendantBusinessType2 = new PendantBusinessType("VIDEO_TASK", 1, 300);
        VIDEO_TASK = pendantBusinessType2;
        PendantBusinessType pendantBusinessType3 = new PendantBusinessType("SCHEDULE", 2, 600);
        SCHEDULE = pendantBusinessType3;
        PendantBusinessType pendantBusinessType4 = new PendantBusinessType("NEW_USER", 3, 700);
        NEW_USER = pendantBusinessType4;
        PendantBusinessType pendantBusinessType5 = new PendantBusinessType("SHOPPING", 4, 1200);
        SHOPPING = pendantBusinessType5;
        PendantBusinessType pendantBusinessType6 = new PendantBusinessType("BUBBLE", 5, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        BUBBLE = pendantBusinessType6;
        PendantBusinessType pendantBusinessType7 = new PendantBusinessType("UNACTIVATED", 6, 10000);
        UNACTIVATED = pendantBusinessType7;
        PendantBusinessType[] pendantBusinessTypeArr = {pendantBusinessType, pendantBusinessType2, pendantBusinessType3, pendantBusinessType4, pendantBusinessType5, pendantBusinessType6, pendantBusinessType7};
        $VALUES = pendantBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantBusinessTypeArr);
        Companion = new C1132490fT2();
    }

    public static PendantBusinessType valueOf(String str) {
        return (PendantBusinessType) Enum.valueOf(PendantBusinessType.class, str);
    }

    public PendantBusinessType(String str, int i, int i2) {
        this.priority = i2;
    }
}
