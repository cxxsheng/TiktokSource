package com.ss.android.ugc.campaign.api.coin.alienation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BusinessUICreatorConstants$CenterBackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessUICreatorConstants$CenterBackType[] $VALUES;
    public static final BusinessUICreatorConstants$CenterBackType BLACK_WITH_STROKE;
    public static final BusinessUICreatorConstants$CenterBackType NONE;
    public static final BusinessUICreatorConstants$CenterBackType WHITE_WITH_STROKE;

    public static EnumEntries<BusinessUICreatorConstants$CenterBackType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessUICreatorConstants$CenterBackType[] values() {
        return (BusinessUICreatorConstants$CenterBackType[]) $VALUES.clone();
    }

    static {
        BusinessUICreatorConstants$CenterBackType businessUICreatorConstants$CenterBackType = new BusinessUICreatorConstants$CenterBackType("NONE", 0);
        NONE = businessUICreatorConstants$CenterBackType;
        BusinessUICreatorConstants$CenterBackType businessUICreatorConstants$CenterBackType2 = new BusinessUICreatorConstants$CenterBackType("BLACK_WITH_STROKE", 1);
        BLACK_WITH_STROKE = businessUICreatorConstants$CenterBackType2;
        BusinessUICreatorConstants$CenterBackType businessUICreatorConstants$CenterBackType3 = new BusinessUICreatorConstants$CenterBackType("WHITE_WITH_STROKE", 2);
        WHITE_WITH_STROKE = businessUICreatorConstants$CenterBackType3;
        BusinessUICreatorConstants$CenterBackType[] businessUICreatorConstants$CenterBackTypeArr = {businessUICreatorConstants$CenterBackType, businessUICreatorConstants$CenterBackType2, businessUICreatorConstants$CenterBackType3};
        $VALUES = businessUICreatorConstants$CenterBackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessUICreatorConstants$CenterBackTypeArr);
    }

    public static BusinessUICreatorConstants$CenterBackType valueOf(String str) {
        return (BusinessUICreatorConstants$CenterBackType) Enum.valueOf(BusinessUICreatorConstants$CenterBackType.class, str);
    }

    public BusinessUICreatorConstants$CenterBackType(String str, int i) {
    }
}
