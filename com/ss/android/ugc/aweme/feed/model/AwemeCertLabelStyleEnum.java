package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AwemeCertLabelStyleEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeCertLabelStyleEnum[] $VALUES;
    public static final AwemeCertLabelStyleEnum LabelBlackBlueV;
    public static final AwemeCertLabelStyleEnum LabelBlackGoldV;
    public static final AwemeCertLabelStyleEnum LabelBlue;
    public static final AwemeCertLabelStyleEnum LabelLinearBlueV;
    public static final AwemeCertLabelStyleEnum LabelLinearYellowV;
    public static final AwemeCertLabelStyleEnum LabelYellow;
    public static final AwemeCertLabelStyleEnum NoLabel;
    public final int value;

    public static EnumEntries<AwemeCertLabelStyleEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AwemeCertLabelStyleEnum[] values() {
        return (AwemeCertLabelStyleEnum[]) $VALUES.clone();
    }

    static {
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum = new AwemeCertLabelStyleEnum("NoLabel", 0, 0);
        NoLabel = awemeCertLabelStyleEnum;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum2 = new AwemeCertLabelStyleEnum("LabelYellow", 1, 1);
        LabelYellow = awemeCertLabelStyleEnum2;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum3 = new AwemeCertLabelStyleEnum("LabelBlue", 2, 2);
        LabelBlue = awemeCertLabelStyleEnum3;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum4 = new AwemeCertLabelStyleEnum("LabelLinearYellowV", 3, 3);
        LabelLinearYellowV = awemeCertLabelStyleEnum4;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum5 = new AwemeCertLabelStyleEnum("LabelBlackGoldV", 4, 4);
        LabelBlackGoldV = awemeCertLabelStyleEnum5;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum6 = new AwemeCertLabelStyleEnum("LabelLinearBlueV", 5, 5);
        LabelLinearBlueV = awemeCertLabelStyleEnum6;
        AwemeCertLabelStyleEnum awemeCertLabelStyleEnum7 = new AwemeCertLabelStyleEnum("LabelBlackBlueV", 6, 6);
        LabelBlackBlueV = awemeCertLabelStyleEnum7;
        AwemeCertLabelStyleEnum[] awemeCertLabelStyleEnumArr = {awemeCertLabelStyleEnum, awemeCertLabelStyleEnum2, awemeCertLabelStyleEnum3, awemeCertLabelStyleEnum4, awemeCertLabelStyleEnum5, awemeCertLabelStyleEnum6, awemeCertLabelStyleEnum7};
        $VALUES = awemeCertLabelStyleEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeCertLabelStyleEnumArr);
    }

    public static AwemeCertLabelStyleEnum valueOf(String str) {
        return (AwemeCertLabelStyleEnum) Enum.valueOf(AwemeCertLabelStyleEnum.class, str);
    }

    public AwemeCertLabelStyleEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
