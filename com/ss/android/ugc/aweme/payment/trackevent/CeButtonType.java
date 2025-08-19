package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class CeButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeButtonType[] $VALUES;
    public static final CeButtonType BUTTON_TYPE_AD_CHARGE;
    public static final CeButtonType BUTTON_TYPE_AD_CHARGE_FREE_WATCH;
    public static final CeButtonType BUTTON_TYPE_BUY_VIDEO;
    public static final CeButtonType BUTTON_TYPE_BUY_VIP_CARD;
    public static final CeButtonType BUTTON_TYPE_GUIDE_WATCH_ALL;
    public static final CeButtonType BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM;
    public static final CeButtonType BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM;
    public static final CeButtonType BUTTON_TYPE_LONG_VIDEO_VIP;
    public static final CeButtonType BUTTON_TYPE_OPEN_PLAY_AHEAD;
    public static final CeButtonType BUTTON_TYPE_RECOMMEND_AUTO_PLAY;
    public final int value;

    public static EnumEntries<CeButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CeButtonType[] values() {
        return (CeButtonType[]) $VALUES.clone();
    }

    static {
        CeButtonType ceButtonType = new CeButtonType("BUTTON_TYPE_AD_CHARGE", 0, 1);
        BUTTON_TYPE_AD_CHARGE = ceButtonType;
        CeButtonType ceButtonType2 = new CeButtonType("BUTTON_TYPE_BUY_VIP_CARD", 1, 2);
        BUTTON_TYPE_BUY_VIP_CARD = ceButtonType2;
        CeButtonType ceButtonType3 = new CeButtonType("BUTTON_TYPE_BUY_VIDEO", 2, 3);
        BUTTON_TYPE_BUY_VIDEO = ceButtonType3;
        CeButtonType ceButtonType4 = new CeButtonType("BUTTON_TYPE_OPEN_PLAY_AHEAD", 3, 4);
        BUTTON_TYPE_OPEN_PLAY_AHEAD = ceButtonType4;
        CeButtonType ceButtonType5 = new CeButtonType("BUTTON_TYPE_AD_CHARGE_FREE_WATCH", 4, 5);
        BUTTON_TYPE_AD_CHARGE_FREE_WATCH = ceButtonType5;
        CeButtonType ceButtonType6 = new CeButtonType("BUTTON_TYPE_GUIDE_WATCH_ALL", 5, 6);
        BUTTON_TYPE_GUIDE_WATCH_ALL = ceButtonType6;
        CeButtonType ceButtonType7 = new CeButtonType("BUTTON_TYPE_RECOMMEND_AUTO_PLAY", 6, 7);
        BUTTON_TYPE_RECOMMEND_AUTO_PLAY = ceButtonType7;
        CeButtonType ceButtonType8 = new CeButtonType("BUTTON_TYPE_LONG_VIDEO_VIP", 7, 8);
        BUTTON_TYPE_LONG_VIDEO_VIP = ceButtonType8;
        CeButtonType ceButtonType9 = new CeButtonType("BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM", 8, 9);
        BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM = ceButtonType9;
        CeButtonType ceButtonType10 = new CeButtonType("BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM", 9, 10);
        BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM = ceButtonType10;
        CeButtonType[] ceButtonTypeArr = {ceButtonType, ceButtonType2, ceButtonType3, ceButtonType4, ceButtonType5, ceButtonType6, ceButtonType7, ceButtonType8, ceButtonType9, ceButtonType10};
        $VALUES = ceButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceButtonTypeArr);
    }

    public static CeButtonType valueOf(String str) {
        return (CeButtonType) Enum.valueOf(CeButtonType.class, str);
    }

    public CeButtonType(String str, int i, int i2) {
        this.value = i2;
    }
}
