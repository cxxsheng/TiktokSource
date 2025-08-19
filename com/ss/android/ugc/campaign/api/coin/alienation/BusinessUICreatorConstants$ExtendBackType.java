package com.ss.android.ugc.campaign.api.coin.alienation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BusinessUICreatorConstants$ExtendBackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessUICreatorConstants$ExtendBackType[] $VALUES;
    public static final BusinessUICreatorConstants$ExtendBackType BLACK_WITH_STROKE;
    public static final BusinessUICreatorConstants$ExtendBackType NONE;
    public static final BusinessUICreatorConstants$ExtendBackType WHITE_WITH_STROKE;

    public static EnumEntries<BusinessUICreatorConstants$ExtendBackType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessUICreatorConstants$ExtendBackType[] values() {
        return (BusinessUICreatorConstants$ExtendBackType[]) $VALUES.clone();
    }

    static {
        BusinessUICreatorConstants$ExtendBackType businessUICreatorConstants$ExtendBackType = new BusinessUICreatorConstants$ExtendBackType("NONE", 0);
        NONE = businessUICreatorConstants$ExtendBackType;
        BusinessUICreatorConstants$ExtendBackType businessUICreatorConstants$ExtendBackType2 = new BusinessUICreatorConstants$ExtendBackType("BLACK_WITH_STROKE", 1);
        BLACK_WITH_STROKE = businessUICreatorConstants$ExtendBackType2;
        BusinessUICreatorConstants$ExtendBackType businessUICreatorConstants$ExtendBackType3 = new BusinessUICreatorConstants$ExtendBackType("WHITE_WITH_STROKE", 2);
        WHITE_WITH_STROKE = businessUICreatorConstants$ExtendBackType3;
        BusinessUICreatorConstants$ExtendBackType[] businessUICreatorConstants$ExtendBackTypeArr = {businessUICreatorConstants$ExtendBackType, businessUICreatorConstants$ExtendBackType2, businessUICreatorConstants$ExtendBackType3};
        $VALUES = businessUICreatorConstants$ExtendBackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessUICreatorConstants$ExtendBackTypeArr);
    }

    public static BusinessUICreatorConstants$ExtendBackType valueOf(String str) {
        return (BusinessUICreatorConstants$ExtendBackType) Enum.valueOf(BusinessUICreatorConstants$ExtendBackType.class, str);
    }

    public BusinessUICreatorConstants$ExtendBackType(String str, int i) {
    }
}
