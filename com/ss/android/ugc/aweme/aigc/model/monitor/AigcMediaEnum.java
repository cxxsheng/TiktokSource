package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcMediaEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcMediaEnum[] $VALUES;

    @SerializedName("image")
    public static final AigcMediaEnum Image;

    @SerializedName("livephoto")
    public static final AigcMediaEnum LivePhoto;

    @SerializedName("slides")
    public static final AigcMediaEnum Slides;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public static final AigcMediaEnum Video;

    @SerializedName("value")
    public final String value;

    public static EnumEntries<AigcMediaEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcMediaEnum[] values() {
        return (AigcMediaEnum[]) $VALUES.clone();
    }

    static {
        AigcMediaEnum aigcMediaEnum = new AigcMediaEnum("Video", 0, UGCMonitor.TYPE_VIDEO);
        Video = aigcMediaEnum;
        AigcMediaEnum aigcMediaEnum2 = new AigcMediaEnum("Image", 1, "image");
        Image = aigcMediaEnum2;
        AigcMediaEnum aigcMediaEnum3 = new AigcMediaEnum("LivePhoto", 2, "livephoto");
        LivePhoto = aigcMediaEnum3;
        AigcMediaEnum aigcMediaEnum4 = new AigcMediaEnum("Slides", 3, "slides");
        Slides = aigcMediaEnum4;
        AigcMediaEnum[] aigcMediaEnumArr = {aigcMediaEnum, aigcMediaEnum2, aigcMediaEnum3, aigcMediaEnum4};
        $VALUES = aigcMediaEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcMediaEnumArr);
    }

    public static AigcMediaEnum valueOf(String str) {
        return (AigcMediaEnum) Enum.valueOf(AigcMediaEnum.class, str);
    }

    public AigcMediaEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
