package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GeneralCoverType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralCoverType[] $VALUES;
    public static final GeneralCoverType TYPE_BUTTON;
    public static final GeneralCoverType TYPE_IMAGE;
    public final int type;

    public static EnumEntries<GeneralCoverType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GeneralCoverType[] values() {
        return (GeneralCoverType[]) $VALUES.clone();
    }

    static {
        GeneralCoverType generalCoverType = new GeneralCoverType("TYPE_IMAGE", 0, 0);
        TYPE_IMAGE = generalCoverType;
        GeneralCoverType generalCoverType2 = new GeneralCoverType("TYPE_BUTTON", 1, 1);
        TYPE_BUTTON = generalCoverType2;
        GeneralCoverType[] generalCoverTypeArr = {generalCoverType, generalCoverType2};
        $VALUES = generalCoverTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalCoverTypeArr);
    }

    public static GeneralCoverType valueOf(String str) {
        return (GeneralCoverType) Enum.valueOf(GeneralCoverType.class, str);
    }

    public GeneralCoverType(String str, int i, int i2) {
        this.type = i2;
    }
}
