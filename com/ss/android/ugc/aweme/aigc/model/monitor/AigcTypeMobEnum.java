package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcTypeMobEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTypeMobEnum[] $VALUES;

    @SerializedName("ai_effect_ugc")
    public static final AigcTypeMobEnum AIEffectUGC;

    @SerializedName("lora_ai_inhouse")
    public static final AigcTypeMobEnum AILoraInHouse;

    @SerializedName("lora_ai_multi")
    public static final AigcTypeMobEnum AILoraMulti;

    @SerializedName("lora_ai_ugc")
    public static final AigcTypeMobEnum AILoraUgc;

    @SerializedName("lora_ai_ugc_ref")
    public static final AigcTypeMobEnum AILoraUgcRef;

    @SerializedName("ai_music")
    public static final AigcTypeMobEnum AIMusic;

    @SerializedName("ai_video")
    public static final AigcTypeMobEnum AIVideo;

    @SerializedName("ai_mv")
    public static final AigcTypeMobEnum AiMv;

    @SerializedName("real_camera_ai")
    public static final AigcTypeMobEnum RealCameraAI;

    @SerializedName("real_camera_ai_gan")
    public static final AigcTypeMobEnum RealCameraAIGan;

    @SerializedName("sticker_aigc")
    public static final AigcTypeMobEnum StickerAigc;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<AigcTypeMobEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcTypeMobEnum[] values() {
        return (AigcTypeMobEnum[]) $VALUES.clone();
    }

    static {
        AigcTypeMobEnum aigcTypeMobEnum = new AigcTypeMobEnum("AILoraMulti", 0, "lora_ai_multi");
        AILoraMulti = aigcTypeMobEnum;
        AigcTypeMobEnum aigcTypeMobEnum2 = new AigcTypeMobEnum("AILoraInHouse", 1, "lora_ai_inhouse");
        AILoraInHouse = aigcTypeMobEnum2;
        AigcTypeMobEnum aigcTypeMobEnum3 = new AigcTypeMobEnum("AILoraUgcRef", 2, "lora_ai_ugc_ref");
        AILoraUgcRef = aigcTypeMobEnum3;
        AigcTypeMobEnum aigcTypeMobEnum4 = new AigcTypeMobEnum("AILoraUgc", 3, "lora_ai_ugc");
        AILoraUgc = aigcTypeMobEnum4;
        AigcTypeMobEnum aigcTypeMobEnum5 = new AigcTypeMobEnum("AIVideo", 4, "ai_video");
        AIVideo = aigcTypeMobEnum5;
        AigcTypeMobEnum aigcTypeMobEnum6 = new AigcTypeMobEnum("AIMusic", 5, "ai_music");
        AIMusic = aigcTypeMobEnum6;
        AigcTypeMobEnum aigcTypeMobEnum7 = new AigcTypeMobEnum("RealCameraAI", 6, "real_camera_ai");
        RealCameraAI = aigcTypeMobEnum7;
        AigcTypeMobEnum aigcTypeMobEnum8 = new AigcTypeMobEnum("RealCameraAIGan", 7, "real_camera_ai_gan");
        RealCameraAIGan = aigcTypeMobEnum8;
        AigcTypeMobEnum aigcTypeMobEnum9 = new AigcTypeMobEnum("StickerAigc", 8, "sticker_aigc");
        StickerAigc = aigcTypeMobEnum9;
        AigcTypeMobEnum aigcTypeMobEnum10 = new AigcTypeMobEnum("AIEffectUGC", 9, "ai_effect_ugc");
        AIEffectUGC = aigcTypeMobEnum10;
        AigcTypeMobEnum aigcTypeMobEnum11 = new AigcTypeMobEnum("AiMv", 10, "ai_mv");
        AiMv = aigcTypeMobEnum11;
        AigcTypeMobEnum[] aigcTypeMobEnumArr = {aigcTypeMobEnum, aigcTypeMobEnum2, aigcTypeMobEnum3, aigcTypeMobEnum4, aigcTypeMobEnum5, aigcTypeMobEnum6, aigcTypeMobEnum7, aigcTypeMobEnum8, aigcTypeMobEnum9, aigcTypeMobEnum10, aigcTypeMobEnum11};
        $VALUES = aigcTypeMobEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTypeMobEnumArr);
    }

    public static AigcTypeMobEnum valueOf(String str) {
        return (AigcTypeMobEnum) Enum.valueOf(AigcTypeMobEnum.class, str);
    }

    public AigcTypeMobEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
