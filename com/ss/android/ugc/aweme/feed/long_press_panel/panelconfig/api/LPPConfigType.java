package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LPPConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LPPConfigType[] $VALUES;
    public static final LPPConfigType IMAGE_TYPE;
    public static final LPPConfigType VIDEO_TYPE;
    public final int value;

    public static EnumEntries<LPPConfigType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LPPConfigType[] values() {
        return (LPPConfigType[]) $VALUES.clone();
    }

    static {
        LPPConfigType lPPConfigType = new LPPConfigType("VIDEO_TYPE", 0, 0);
        VIDEO_TYPE = lPPConfigType;
        LPPConfigType lPPConfigType2 = new LPPConfigType("IMAGE_TYPE", 1, 1);
        IMAGE_TYPE = lPPConfigType2;
        LPPConfigType[] lPPConfigTypeArr = {lPPConfigType, lPPConfigType2};
        $VALUES = lPPConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lPPConfigTypeArr);
    }

    public static LPPConfigType valueOf(String str) {
        return (LPPConfigType) Enum.valueOf(LPPConfigType.class, str);
    }

    public LPPConfigType(String str, int i, int i2) {
        this.value = i2;
    }
}
