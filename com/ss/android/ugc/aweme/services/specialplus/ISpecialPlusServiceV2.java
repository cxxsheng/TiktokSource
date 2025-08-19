package com.ss.android.ugc.aweme.services.specialplus;

import kotlin.Pair;

/* loaded from: classes5.dex */
public interface ISpecialPlusServiceV2 {
    void clearIncreaseNtClickCount();

    int enableSpecialPlusV2();

    boolean forbidActivityJudge();

    boolean forbidRandomSticker();

    long getColdStartShowTimeV2();

    String getRandomStickerSchemaUrl();

    String getShowRecommendStickerScheme();

    long getStaticImageDuration();

    String getStaticStickerId();

    String getStaticStickerSchemaUrl();

    boolean isNeedShowSpecialPlusDirectV2();

    Pair<String, String> recommendStickerImgPath();

    void setShowRecommendStickerId(String str);

    void setSpecialPlusShownV2(long j);

    boolean supportShowByNotClick();
}
