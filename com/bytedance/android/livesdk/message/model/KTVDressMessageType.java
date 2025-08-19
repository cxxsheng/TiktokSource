package com.bytedance.android.livesdk.message.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KTVDressMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KTVDressMessageType[] $VALUES;
    public static final KTVDressMessageType TYPE_ADD;
    public static final KTVDressMessageType TYPE_CHANGE;
    public static final KTVDressMessageType TYPE_UNKNOWN;
    public final int value;

    public static EnumEntries<KTVDressMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static KTVDressMessageType[] values() {
        return (KTVDressMessageType[]) $VALUES.clone();
    }

    static {
        KTVDressMessageType kTVDressMessageType = new KTVDressMessageType("TYPE_UNKNOWN", 0, 0);
        TYPE_UNKNOWN = kTVDressMessageType;
        KTVDressMessageType kTVDressMessageType2 = new KTVDressMessageType("TYPE_ADD", 1, 1);
        TYPE_ADD = kTVDressMessageType2;
        KTVDressMessageType kTVDressMessageType3 = new KTVDressMessageType("TYPE_CHANGE", 2, 2);
        TYPE_CHANGE = kTVDressMessageType3;
        KTVDressMessageType[] kTVDressMessageTypeArr = {kTVDressMessageType, kTVDressMessageType2, kTVDressMessageType3};
        $VALUES = kTVDressMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kTVDressMessageTypeArr);
    }

    public static KTVDressMessageType valueOf(String str) {
        return (KTVDressMessageType) Enum.valueOf(KTVDressMessageType.class, str);
    }

    public KTVDressMessageType(String str, int i, int i2) {
        this.value = i2;
    }
}
