package com.ss.android.ugc.aweme.miniluna.util.image;

import X.C2370021HjJ;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class ImageCodecType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageCodecType[] $VALUES;
    public static final C2370021HjJ Companion;
    public static final ImageCodecType HEIC;
    public static final ImageCodecType WEBP;
    public final String description = "";
    public final String dynamicSuffix;
    public final String staticSuffix;

    public static EnumEntries<ImageCodecType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDynamicSuffix() {
        return this.dynamicSuffix;
    }

    public final String getStaticSuffix() {
        return this.staticSuffix;
    }

    public static ImageCodecType[] values() {
        return (ImageCodecType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HjJ] */
    static {
        ImageCodecType imageCodecType = new ImageCodecType("WEBP", 0, LiveAudienceAvatarConfig.V2, "awebp");
        WEBP = imageCodecType;
        ImageCodecType imageCodecType2 = new ImageCodecType("HEIC", 1, LiveAudienceAvatarConfig.V1, LiveAudienceAvatarConfig.V1);
        HEIC = imageCodecType2;
        ImageCodecType[] imageCodecTypeArr = {imageCodecType, imageCodecType2};
        $VALUES = imageCodecTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageCodecTypeArr);
        Companion = new Object() { // from class: X.1HjJ
        };
    }

    public static ImageCodecType valueOf(String str) {
        return (ImageCodecType) Enum.valueOf(ImageCodecType.class, str);
    }

    public ImageCodecType(String str, int i, String str2, String str3) {
        this.staticSuffix = str2;
        this.dynamicSuffix = str3;
    }
}
