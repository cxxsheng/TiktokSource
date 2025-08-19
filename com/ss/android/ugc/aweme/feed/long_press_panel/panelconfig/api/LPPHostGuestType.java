package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LPPHostGuestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPHostGuestType[] $VALUES;
    public static final LPPHostGuestType GUEST;
    public static final LPPHostGuestType HOST;
    public final String value;

    public static EnumEntries<LPPHostGuestType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LPPHostGuestType[] values() {
        return (LPPHostGuestType[]) $VALUES.clone();
    }

    static {
        LPPHostGuestType lPPHostGuestType = new LPPHostGuestType("HOST", 0, "host");
        HOST = lPPHostGuestType;
        LPPHostGuestType lPPHostGuestType2 = new LPPHostGuestType("GUEST", 1, "guest");
        GUEST = lPPHostGuestType2;
        LPPHostGuestType[] lPPHostGuestTypeArr = {lPPHostGuestType, lPPHostGuestType2};
        $VALUES = lPPHostGuestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPHostGuestTypeArr);
    }

    public static LPPHostGuestType valueOf(String str) {
        return (LPPHostGuestType) Enum.valueOf(LPPHostGuestType.class, str);
    }

    public LPPHostGuestType(String str, int i, String str2) {
        this.value = str2;
    }
}
