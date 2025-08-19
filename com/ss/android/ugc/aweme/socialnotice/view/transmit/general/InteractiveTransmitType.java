package com.ss.android.ugc.aweme.socialnotice.view.transmit.general;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class InteractiveTransmitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractiveTransmitType[] $VALUES;
    public static final InteractiveTransmitType AT;
    public static final InteractiveTransmitType CLONEX;
    public static final InteractiveTransmitType COMMENT;
    public static final InteractiveTransmitType COMMON_FRIENDS_DIGG;
    public static final InteractiveTransmitType GENERAL;
    public static final InteractiveTransmitType LIKE;
    public static final InteractiveTransmitType POI;
    public static final InteractiveTransmitType REWARD;
    public static final InteractiveTransmitType THANKSDIGG;
    public static final InteractiveTransmitType TODAYINTHEPAST;

    public static EnumEntries<InteractiveTransmitType> getEntries() {
        return $ENTRIES;
    }

    public static InteractiveTransmitType[] values() {
        return (InteractiveTransmitType[]) $VALUES.clone();
    }

    static {
        InteractiveTransmitType interactiveTransmitType = new InteractiveTransmitType("GENERAL", 0);
        GENERAL = interactiveTransmitType;
        InteractiveTransmitType interactiveTransmitType2 = new InteractiveTransmitType("TODAYINTHEPAST", 1);
        TODAYINTHEPAST = interactiveTransmitType2;
        InteractiveTransmitType interactiveTransmitType3 = new InteractiveTransmitType("REWARD", 2);
        REWARD = interactiveTransmitType3;
        InteractiveTransmitType interactiveTransmitType4 = new InteractiveTransmitType("CLONEX", 3);
        CLONEX = interactiveTransmitType4;
        InteractiveTransmitType interactiveTransmitType5 = new InteractiveTransmitType("POI", 4);
        POI = interactiveTransmitType5;
        InteractiveTransmitType interactiveTransmitType6 = new InteractiveTransmitType("THANKSDIGG", 5);
        THANKSDIGG = interactiveTransmitType6;
        InteractiveTransmitType interactiveTransmitType7 = new InteractiveTransmitType("COMMON_FRIENDS_DIGG", 6);
        COMMON_FRIENDS_DIGG = interactiveTransmitType7;
        InteractiveTransmitType interactiveTransmitType8 = new InteractiveTransmitType("LIKE", 7);
        LIKE = interactiveTransmitType8;
        InteractiveTransmitType interactiveTransmitType9 = new InteractiveTransmitType("COMMENT", 8);
        COMMENT = interactiveTransmitType9;
        InteractiveTransmitType interactiveTransmitType10 = new InteractiveTransmitType("AT", 9);
        AT = interactiveTransmitType10;
        InteractiveTransmitType[] interactiveTransmitTypeArr = {interactiveTransmitType, interactiveTransmitType2, interactiveTransmitType3, interactiveTransmitType4, interactiveTransmitType5, interactiveTransmitType6, interactiveTransmitType7, interactiveTransmitType8, interactiveTransmitType9, interactiveTransmitType10};
        $VALUES = interactiveTransmitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactiveTransmitTypeArr);
    }

    public static InteractiveTransmitType valueOf(String str) {
        return (InteractiveTransmitType) Enum.valueOf(InteractiveTransmitType.class, str);
    }

    public InteractiveTransmitType(String str, int i) {
    }
}
