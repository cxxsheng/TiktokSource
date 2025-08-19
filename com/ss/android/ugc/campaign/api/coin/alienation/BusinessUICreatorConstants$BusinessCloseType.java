package com.ss.android.ugc.campaign.api.coin.alienation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BusinessUICreatorConstants$BusinessCloseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessUICreatorConstants$BusinessCloseType[] $VALUES;
    public static final BusinessUICreatorConstants$BusinessCloseType BLACK_WITH_STROKE;
    public static final BusinessUICreatorConstants$BusinessCloseType WHITE_WITH_STROKE;

    public static EnumEntries<BusinessUICreatorConstants$BusinessCloseType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessUICreatorConstants$BusinessCloseType[] values() {
        return (BusinessUICreatorConstants$BusinessCloseType[]) $VALUES.clone();
    }

    static {
        BusinessUICreatorConstants$BusinessCloseType businessUICreatorConstants$BusinessCloseType = new BusinessUICreatorConstants$BusinessCloseType("BLACK_WITH_STROKE", 0);
        BLACK_WITH_STROKE = businessUICreatorConstants$BusinessCloseType;
        BusinessUICreatorConstants$BusinessCloseType businessUICreatorConstants$BusinessCloseType2 = new BusinessUICreatorConstants$BusinessCloseType("WHITE_WITH_STROKE", 1);
        WHITE_WITH_STROKE = businessUICreatorConstants$BusinessCloseType2;
        BusinessUICreatorConstants$BusinessCloseType[] businessUICreatorConstants$BusinessCloseTypeArr = {businessUICreatorConstants$BusinessCloseType, businessUICreatorConstants$BusinessCloseType2};
        $VALUES = businessUICreatorConstants$BusinessCloseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessUICreatorConstants$BusinessCloseTypeArr);
    }

    public static BusinessUICreatorConstants$BusinessCloseType valueOf(String str) {
        return (BusinessUICreatorConstants$BusinessCloseType) Enum.valueOf(BusinessUICreatorConstants$BusinessCloseType.class, str);
    }

    public BusinessUICreatorConstants$BusinessCloseType(String str, int i) {
    }
}
