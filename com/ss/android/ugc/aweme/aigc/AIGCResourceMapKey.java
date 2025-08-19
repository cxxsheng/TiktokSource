package com.ss.android.ugc.aweme.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AIGCResourceMapKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIGCResourceMapKey[] $VALUES;
    public static final AIGCResourceMapKey COVER_IMAGES;
    public static final AIGCResourceMapKey COVER_IMAGES_360P;
    public static final AIGCResourceMapKey IMAGES;
    public static final AIGCResourceMapKey IMAGES_360P;
    public static final AIGCResourceMapKey LIVE_PHOTOS;
    public static final AIGCResourceMapKey MODEL_COVER;
    public static final AIGCResourceMapKey MUSICS;
    public static final AIGCResourceMapKey TEXTS;
    public static final AIGCResourceMapKey USER_IMAGE;
    public static final AIGCResourceMapKey VIDEOS;
    public static final AIGCResourceMapKey WATERMARK_IMAGES;
    public static final AIGCResourceMapKey WATERMARK_LIVEPHOTOS;
    public static final AIGCResourceMapKey WATERMARK_VIDEOS;
    public final String value;

    public static EnumEntries<AIGCResourceMapKey> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AIGCResourceMapKey[] values() {
        return (AIGCResourceMapKey[]) $VALUES.clone();
    }

    static {
        AIGCResourceMapKey aIGCResourceMapKey = new AIGCResourceMapKey("IMAGES", 0, "images");
        IMAGES = aIGCResourceMapKey;
        AIGCResourceMapKey aIGCResourceMapKey2 = new AIGCResourceMapKey("VIDEOS", 1, "videos");
        VIDEOS = aIGCResourceMapKey2;
        AIGCResourceMapKey aIGCResourceMapKey3 = new AIGCResourceMapKey("LIVE_PHOTOS", 2, "livephotos");
        LIVE_PHOTOS = aIGCResourceMapKey3;
        AIGCResourceMapKey aIGCResourceMapKey4 = new AIGCResourceMapKey("WATERMARK_IMAGES", 3, "watermark_images");
        WATERMARK_IMAGES = aIGCResourceMapKey4;
        AIGCResourceMapKey aIGCResourceMapKey5 = new AIGCResourceMapKey("COVER_IMAGES", 4, "cover_images");
        COVER_IMAGES = aIGCResourceMapKey5;
        AIGCResourceMapKey aIGCResourceMapKey6 = new AIGCResourceMapKey("TEXTS", 5, "texts");
        TEXTS = aIGCResourceMapKey6;
        AIGCResourceMapKey aIGCResourceMapKey7 = new AIGCResourceMapKey("MUSICS", 6, "musics");
        MUSICS = aIGCResourceMapKey7;
        AIGCResourceMapKey aIGCResourceMapKey8 = new AIGCResourceMapKey("USER_IMAGE", 7, "user_image");
        USER_IMAGE = aIGCResourceMapKey8;
        AIGCResourceMapKey aIGCResourceMapKey9 = new AIGCResourceMapKey("MODEL_COVER", 8, "model_cover");
        MODEL_COVER = aIGCResourceMapKey9;
        AIGCResourceMapKey aIGCResourceMapKey10 = new AIGCResourceMapKey("COVER_IMAGES_360P", 9, "cover_images_360p");
        COVER_IMAGES_360P = aIGCResourceMapKey10;
        AIGCResourceMapKey aIGCResourceMapKey11 = new AIGCResourceMapKey("IMAGES_360P", 10, "images_360p");
        IMAGES_360P = aIGCResourceMapKey11;
        AIGCResourceMapKey aIGCResourceMapKey12 = new AIGCResourceMapKey("WATERMARK_VIDEOS", 11, "watermark_videos");
        WATERMARK_VIDEOS = aIGCResourceMapKey12;
        AIGCResourceMapKey aIGCResourceMapKey13 = new AIGCResourceMapKey("WATERMARK_LIVEPHOTOS", 12, "watermark_livephotos");
        WATERMARK_LIVEPHOTOS = aIGCResourceMapKey13;
        AIGCResourceMapKey[] aIGCResourceMapKeyArr = {aIGCResourceMapKey, aIGCResourceMapKey2, aIGCResourceMapKey3, aIGCResourceMapKey4, aIGCResourceMapKey5, aIGCResourceMapKey6, aIGCResourceMapKey7, aIGCResourceMapKey8, aIGCResourceMapKey9, aIGCResourceMapKey10, aIGCResourceMapKey11, aIGCResourceMapKey12, aIGCResourceMapKey13};
        $VALUES = aIGCResourceMapKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIGCResourceMapKeyArr);
    }

    public static AIGCResourceMapKey valueOf(String str) {
        return (AIGCResourceMapKey) Enum.valueOf(AIGCResourceMapKey.class, str);
    }

    public AIGCResourceMapKey(String str, int i, String str2) {
        this.value = str2;
    }
}
