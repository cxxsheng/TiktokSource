package com.ss.android.ugc.aweme.pad_impl.channel.common.section.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SectionInteractType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SectionInteractType[] $VALUES;
    public static final SectionInteractType PAD_CHANNEL_HEAD_BANNER;
    public static final SectionInteractType PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL;
    public static final SectionInteractType PAD_CHANNEL_HEAD_STABLE_NUM;
    public static final SectionInteractType PAD_CHANNEL_HEAD_STABLE_NUM_TWO_ROW;
    public final int value;

    public static EnumEntries<SectionInteractType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SectionInteractType[] values() {
        return (SectionInteractType[]) $VALUES.clone();
    }

    static {
        SectionInteractType sectionInteractType = new SectionInteractType("PAD_CHANNEL_HEAD_STABLE_NUM", 0, 0);
        PAD_CHANNEL_HEAD_STABLE_NUM = sectionInteractType;
        SectionInteractType sectionInteractType2 = new SectionInteractType("PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL", 1, 1);
        PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL = sectionInteractType2;
        SectionInteractType sectionInteractType3 = new SectionInteractType("PAD_CHANNEL_HEAD_STABLE_NUM_TWO_ROW", 2, 2);
        PAD_CHANNEL_HEAD_STABLE_NUM_TWO_ROW = sectionInteractType3;
        SectionInteractType sectionInteractType4 = new SectionInteractType("PAD_CHANNEL_HEAD_BANNER", 3, 3);
        PAD_CHANNEL_HEAD_BANNER = sectionInteractType4;
        SectionInteractType[] sectionInteractTypeArr = {sectionInteractType, sectionInteractType2, sectionInteractType3, sectionInteractType4};
        $VALUES = sectionInteractTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sectionInteractTypeArr);
    }

    public static SectionInteractType valueOf(String str) {
        return (SectionInteractType) Enum.valueOf(SectionInteractType.class, str);
    }

    public SectionInteractType(String str, int i, int i2) {
        this.value = i2;
    }
}
