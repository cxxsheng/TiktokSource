package com.ss.android.ugc.aweme.hotspot.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class HotSpotRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotSpotRequestType[] $VALUES;
    public static final HotSpotRequestType HIDDEN_VIDEO;
    public static final HotSpotRequestType NORMAL_VIDEO_LIST;
    public final int value;

    public static EnumEntries<HotSpotRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static HotSpotRequestType[] values() {
        return (HotSpotRequestType[]) $VALUES.clone();
    }

    static {
        HotSpotRequestType hotSpotRequestType = new HotSpotRequestType("NORMAL_VIDEO_LIST", 0, 0);
        NORMAL_VIDEO_LIST = hotSpotRequestType;
        HotSpotRequestType hotSpotRequestType2 = new HotSpotRequestType("HIDDEN_VIDEO", 1, 3);
        HIDDEN_VIDEO = hotSpotRequestType2;
        HotSpotRequestType[] hotSpotRequestTypeArr = {hotSpotRequestType, hotSpotRequestType2};
        $VALUES = hotSpotRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotSpotRequestTypeArr);
    }

    public static HotSpotRequestType valueOf(String str) {
        return (HotSpotRequestType) Enum.valueOf(HotSpotRequestType.class, str);
    }

    public HotSpotRequestType(String str, int i, int i2) {
        this.value = i2;
    }
}
