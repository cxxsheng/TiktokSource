package com.ss.android.ugc.aweme.socialnotice.bean.general;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GeneralNoticeButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralNoticeButtonType[] $VALUES;
    public static final GeneralNoticeButtonType Follow;
    public static final GeneralNoticeButtonType GENERAL;
    public static final GeneralNoticeButtonType None;
    public final int value;

    public static EnumEntries<GeneralNoticeButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GeneralNoticeButtonType[] values() {
        return (GeneralNoticeButtonType[]) $VALUES.clone();
    }

    static {
        GeneralNoticeButtonType generalNoticeButtonType = new GeneralNoticeButtonType("None", 0, 0);
        None = generalNoticeButtonType;
        GeneralNoticeButtonType generalNoticeButtonType2 = new GeneralNoticeButtonType("Follow", 1, 1);
        Follow = generalNoticeButtonType2;
        GeneralNoticeButtonType generalNoticeButtonType3 = new GeneralNoticeButtonType("GENERAL", 2, 255);
        GENERAL = generalNoticeButtonType3;
        GeneralNoticeButtonType[] generalNoticeButtonTypeArr = {generalNoticeButtonType, generalNoticeButtonType2, generalNoticeButtonType3};
        $VALUES = generalNoticeButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalNoticeButtonTypeArr);
    }

    public static GeneralNoticeButtonType valueOf(String str) {
        return (GeneralNoticeButtonType) Enum.valueOf(GeneralNoticeButtonType.class, str);
    }

    public GeneralNoticeButtonType(String str, int i, int i2) {
        this.value = i2;
    }
}
