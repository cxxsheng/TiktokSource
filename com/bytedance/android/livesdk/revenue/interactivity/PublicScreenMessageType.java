package com.bytedance.android.livesdk.revenue.interactivity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PublicScreenMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenMessageType[] $VALUES;
    public static final PublicScreenMessageType DISABLE_GIFT_NOTICE;

    public static EnumEntries<PublicScreenMessageType> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenMessageType[] values() {
        return (PublicScreenMessageType[]) $VALUES.clone();
    }

    static {
        PublicScreenMessageType publicScreenMessageType = new PublicScreenMessageType();
        DISABLE_GIFT_NOTICE = publicScreenMessageType;
        PublicScreenMessageType[] publicScreenMessageTypeArr = {publicScreenMessageType};
        $VALUES = publicScreenMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenMessageTypeArr);
    }

    public static PublicScreenMessageType valueOf(String str) {
        return (PublicScreenMessageType) Enum.valueOf(PublicScreenMessageType.class, str);
    }
}
