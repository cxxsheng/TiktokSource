package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcSceneMobEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcSceneMobEnum[] $VALUES;

    @SerializedName("ai_creation")
    public static final AigcSceneMobEnum AICreation;

    @SerializedName("ai_effect_ugc")
    public static final AigcSceneMobEnum AIEffectUGC;

    @SerializedName("ai_music")
    public static final AigcSceneMobEnum AIMusic;

    @SerializedName("ai_portrait")
    public static final AigcSceneMobEnum AIPortrait;

    @SerializedName("ai_video")
    public static final AigcSceneMobEnum AIVideo;

    @SerializedName("ai_mv")
    public static final AigcSceneMobEnum AiMv;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<AigcSceneMobEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcSceneMobEnum[] values() {
        return (AigcSceneMobEnum[]) $VALUES.clone();
    }

    static {
        AigcSceneMobEnum aigcSceneMobEnum = new AigcSceneMobEnum("AIPortrait", 0, "ai_portrait");
        AIPortrait = aigcSceneMobEnum;
        AigcSceneMobEnum aigcSceneMobEnum2 = new AigcSceneMobEnum("AIVideo", 1, "ai_video");
        AIVideo = aigcSceneMobEnum2;
        AigcSceneMobEnum aigcSceneMobEnum3 = new AigcSceneMobEnum("AIMusic", 2, "ai_music");
        AIMusic = aigcSceneMobEnum3;
        AigcSceneMobEnum aigcSceneMobEnum4 = new AigcSceneMobEnum("AICreation", 3, "ai_creation");
        AICreation = aigcSceneMobEnum4;
        AigcSceneMobEnum aigcSceneMobEnum5 = new AigcSceneMobEnum("AIEffectUGC", 4, "ai_effect_ugc");
        AIEffectUGC = aigcSceneMobEnum5;
        AigcSceneMobEnum aigcSceneMobEnum6 = new AigcSceneMobEnum("AiMv", 5, "ai_mv");
        AiMv = aigcSceneMobEnum6;
        AigcSceneMobEnum[] aigcSceneMobEnumArr = {aigcSceneMobEnum, aigcSceneMobEnum2, aigcSceneMobEnum3, aigcSceneMobEnum4, aigcSceneMobEnum5, aigcSceneMobEnum6};
        $VALUES = aigcSceneMobEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcSceneMobEnumArr);
    }

    public static AigcSceneMobEnum valueOf(String str) {
        return (AigcSceneMobEnum) Enum.valueOf(AigcSceneMobEnum.class, str);
    }

    public AigcSceneMobEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
