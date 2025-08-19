package com.ss.android.ugc.aweme.pad_impl.screen_cast.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadScreenShareMobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadScreenShareMobType[] $VALUES;
    public static final PadScreenShareMobType CLICK_POP;
    public static final PadScreenShareMobType RECEIVE_SHARE;
    public static final PadScreenShareMobType SHOW_POPUP;
    public final String value;

    public static EnumEntries<PadScreenShareMobType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PadScreenShareMobType[] values() {
        return (PadScreenShareMobType[]) $VALUES.clone();
    }

    static {
        PadScreenShareMobType padScreenShareMobType = new PadScreenShareMobType("RECEIVE_SHARE", 0, "pad_screen_share_receive");
        RECEIVE_SHARE = padScreenShareMobType;
        PadScreenShareMobType padScreenShareMobType2 = new PadScreenShareMobType("SHOW_POPUP", 1, "pad_screen_share_popup_show");
        SHOW_POPUP = padScreenShareMobType2;
        PadScreenShareMobType padScreenShareMobType3 = new PadScreenShareMobType("CLICK_POP", 2, "pad_screen_share_popup_click");
        CLICK_POP = padScreenShareMobType3;
        PadScreenShareMobType[] padScreenShareMobTypeArr = {padScreenShareMobType, padScreenShareMobType2, padScreenShareMobType3};
        $VALUES = padScreenShareMobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padScreenShareMobTypeArr);
    }

    public static PadScreenShareMobType valueOf(String str) {
        return (PadScreenShareMobType) Enum.valueOf(PadScreenShareMobType.class, str);
    }

    public PadScreenShareMobType(String str, int i, String str2) {
        this.value = str2;
    }
}
