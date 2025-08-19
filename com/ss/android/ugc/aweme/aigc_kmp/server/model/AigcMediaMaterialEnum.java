package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcMediaMaterialEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcMediaMaterialEnum[] $VALUES;

    @SerializedName("2")
    public static final AigcMediaMaterialEnum AigcMediaMaterialByte;

    @SerializedName("3")
    public static final AigcMediaMaterialEnum AigcMediaMaterialText;

    @SerializedName(ProfileManager.VERSION)
    public static final AigcMediaMaterialEnum AigcMediaMaterialUrl;

    @SerializedName("value")
    public final int value;

    public static EnumEntries<AigcMediaMaterialEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcMediaMaterialEnum[] values() {
        return (AigcMediaMaterialEnum[]) $VALUES.clone();
    }

    static {
        AigcMediaMaterialEnum aigcMediaMaterialEnum = new AigcMediaMaterialEnum("AigcMediaMaterialUrl", 0, 1);
        AigcMediaMaterialUrl = aigcMediaMaterialEnum;
        AigcMediaMaterialEnum aigcMediaMaterialEnum2 = new AigcMediaMaterialEnum("AigcMediaMaterialByte", 1, 2);
        AigcMediaMaterialByte = aigcMediaMaterialEnum2;
        AigcMediaMaterialEnum aigcMediaMaterialEnum3 = new AigcMediaMaterialEnum("AigcMediaMaterialText", 2, 3);
        AigcMediaMaterialText = aigcMediaMaterialEnum3;
        AigcMediaMaterialEnum[] aigcMediaMaterialEnumArr = {aigcMediaMaterialEnum, aigcMediaMaterialEnum2, aigcMediaMaterialEnum3};
        $VALUES = aigcMediaMaterialEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcMediaMaterialEnumArr);
    }

    public static AigcMediaMaterialEnum valueOf(String str) {
        return (AigcMediaMaterialEnum) Enum.valueOf(AigcMediaMaterialEnum.class, str);
    }

    public AigcMediaMaterialEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
