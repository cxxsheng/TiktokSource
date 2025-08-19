package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcMediaEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcMediaEnum[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final AigcMediaEnum AigcMediaImage;

    @SerializedName("4")
    public static final AigcMediaEnum AigcMediaMusic;

    @SerializedName("3")
    public static final AigcMediaEnum AigcMediaText;

    @SerializedName("2")
    public static final AigcMediaEnum AigcMediaVideo;

    @SerializedName("value")
    public final int value;

    public static EnumEntries<AigcMediaEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcMediaEnum[] values() {
        return (AigcMediaEnum[]) $VALUES.clone();
    }

    static {
        AigcMediaEnum aigcMediaEnum = new AigcMediaEnum("AigcMediaImage", 0, 1);
        AigcMediaImage = aigcMediaEnum;
        AigcMediaEnum aigcMediaEnum2 = new AigcMediaEnum("AigcMediaVideo", 1, 2);
        AigcMediaVideo = aigcMediaEnum2;
        AigcMediaEnum aigcMediaEnum3 = new AigcMediaEnum("AigcMediaText", 2, 3);
        AigcMediaText = aigcMediaEnum3;
        AigcMediaEnum aigcMediaEnum4 = new AigcMediaEnum("AigcMediaMusic", 3, 4);
        AigcMediaMusic = aigcMediaEnum4;
        AigcMediaEnum[] aigcMediaEnumArr = {aigcMediaEnum, aigcMediaEnum2, aigcMediaEnum3, aigcMediaEnum4};
        $VALUES = aigcMediaEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcMediaEnumArr);
    }

    public static AigcMediaEnum valueOf(String str) {
        return (AigcMediaEnum) Enum.valueOf(AigcMediaEnum.class, str);
    }

    public AigcMediaEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
