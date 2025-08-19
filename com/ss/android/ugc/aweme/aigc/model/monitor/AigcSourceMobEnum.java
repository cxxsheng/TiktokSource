package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcSourceMobEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcSourceMobEnum[] $VALUES;

    @SerializedName("dy_ugc")
    public static final AigcSourceMobEnum DyUgc;

    @SerializedName("dyeh")
    public static final AigcSourceMobEnum Dyeh;

    @SerializedName("inhouse")
    public static final AigcSourceMobEnum InHouse;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<AigcSourceMobEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcSourceMobEnum[] values() {
        return (AigcSourceMobEnum[]) $VALUES.clone();
    }

    static {
        AigcSourceMobEnum aigcSourceMobEnum = new AigcSourceMobEnum("InHouse", 0, "inhouse");
        InHouse = aigcSourceMobEnum;
        AigcSourceMobEnum aigcSourceMobEnum2 = new AigcSourceMobEnum("Dyeh", 1, "dyeh");
        Dyeh = aigcSourceMobEnum2;
        AigcSourceMobEnum aigcSourceMobEnum3 = new AigcSourceMobEnum("DyUgc", 2, "dy_ugc");
        DyUgc = aigcSourceMobEnum3;
        AigcSourceMobEnum[] aigcSourceMobEnumArr = {aigcSourceMobEnum, aigcSourceMobEnum2, aigcSourceMobEnum3};
        $VALUES = aigcSourceMobEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcSourceMobEnumArr);
    }

    public static AigcSourceMobEnum valueOf(String str) {
        return (AigcSourceMobEnum) Enum.valueOf(AigcSourceMobEnum.class, str);
    }

    public AigcSourceMobEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
