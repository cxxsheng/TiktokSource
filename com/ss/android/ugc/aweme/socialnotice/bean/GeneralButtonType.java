package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GeneralButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralButtonType[] $VALUES;
    public static final GeneralButtonType TYPE_FOLLOW;
    public static final GeneralButtonType TYPE_NORMAL;
    public final int type;

    public static EnumEntries<GeneralButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GeneralButtonType[] values() {
        return (GeneralButtonType[]) $VALUES.clone();
    }

    static {
        GeneralButtonType generalButtonType = new GeneralButtonType("TYPE_NORMAL", 0, 0);
        TYPE_NORMAL = generalButtonType;
        GeneralButtonType generalButtonType2 = new GeneralButtonType("TYPE_FOLLOW", 1, 1);
        TYPE_FOLLOW = generalButtonType2;
        GeneralButtonType[] generalButtonTypeArr = {generalButtonType, generalButtonType2};
        $VALUES = generalButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generalButtonTypeArr);
    }

    public static GeneralButtonType valueOf(String str) {
        return (GeneralButtonType) Enum.valueOf(GeneralButtonType.class, str);
    }

    public GeneralButtonType(String str, int i, int i2) {
        this.type = i2;
    }
}
