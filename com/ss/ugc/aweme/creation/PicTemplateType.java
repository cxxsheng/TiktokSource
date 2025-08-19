package com.ss.ugc.aweme.creation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PicTemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PicTemplateType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final PicTemplateType PicTemplateTypeLokiEffect;

    @SerializedName("2")
    public static final PicTemplateType PicTemplateTypeTypePicPixel;
    public final int value;

    public static EnumEntries<PicTemplateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PicTemplateType[] values() {
        return (PicTemplateType[]) $VALUES.clone();
    }

    static {
        PicTemplateType picTemplateType = new PicTemplateType("PicTemplateTypeLokiEffect", 0, 1);
        PicTemplateTypeLokiEffect = picTemplateType;
        PicTemplateType picTemplateType2 = new PicTemplateType("PicTemplateTypeTypePicPixel", 1, 2);
        PicTemplateTypeTypePicPixel = picTemplateType2;
        PicTemplateType[] picTemplateTypeArr = {picTemplateType, picTemplateType2};
        $VALUES = picTemplateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(picTemplateTypeArr);
    }

    public static PicTemplateType valueOf(String str) {
        return (PicTemplateType) Enum.valueOf(PicTemplateType.class, str);
    }

    public PicTemplateType(String str, int i, int i2) {
        this.value = i2;
    }
}
