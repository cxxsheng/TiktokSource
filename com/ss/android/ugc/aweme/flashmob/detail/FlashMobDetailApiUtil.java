package com.ss.android.ugc.aweme.flashmob.detail;

import X.C1335420kkL;
import X.C1335430kkM;
import com.ss.android.ugc.aweme.trends.ab.UgIdScene;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobDetailApiUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(336));

    public static Observable LIZJ(C1335420kkL collectData) {
        String trendsId;
        String musicId;
        Long ugId;
        Long majorUgId;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        TrendCollectInfoStruct trendCollectInfoStruct = collectData.LIZJ;
        if (trendCollectInfoStruct != null) {
            String flashMobId = trendCollectInfoStruct.getFlashMobId();
            TrendCollectInfoStruct trendCollectInfoStruct2 = collectData.LIZJ;
            Long minorUgId = null;
            if (trendCollectInfoStruct2 != null) {
                trendsId = trendCollectInfoStruct2.getTrendsId();
            } else {
                trendsId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct3 = collectData.LIZJ;
            if (trendCollectInfoStruct3 != null) {
                musicId = trendCollectInfoStruct3.getMusicId();
            } else {
                musicId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct4 = collectData.LIZJ;
            if (trendCollectInfoStruct4 != null) {
                ugId = trendCollectInfoStruct4.getUgId();
            } else {
                ugId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct5 = collectData.LIZJ;
            if (trendCollectInfoStruct5 != null) {
                majorUgId = trendCollectInfoStruct5.getMajorUgId();
            } else {
                majorUgId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct6 = collectData.LIZJ;
            if (trendCollectInfoStruct6 != null) {
                minorUgId = trendCollectInfoStruct6.getMinorUgId();
            }
            return LIZLLL(flashMobId, trendsId, musicId, ugId, majorUgId, minorUgId);
        }
        return LIZLLL(collectData.id(), null, null, null, null, null);
    }

    public static Observable LIZ(C1335420kkL collectData, String str, Integer num) {
        String str2;
        String flashMobTitle;
        String trendsId;
        String musicId;
        Long ugId;
        String originalItem;
        Long majorUgId;
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        TrendCollectInfoStruct trendCollectInfoStruct = collectData.LIZJ;
        if (trendCollectInfoStruct != null) {
            String str3 = collectData.LJ;
            String flashMobId = trendCollectInfoStruct.getFlashMobId();
            TrendCollectInfoStruct trendCollectInfoStruct2 = collectData.LIZJ;
            Long minorUgId = null;
            if (trendCollectInfoStruct2 != null) {
                flashMobTitle = trendCollectInfoStruct2.getFlashMobTitle();
            } else {
                flashMobTitle = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct3 = collectData.LIZJ;
            if (trendCollectInfoStruct3 != null) {
                trendsId = trendCollectInfoStruct3.getTrendsId();
            } else {
                trendsId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct4 = collectData.LIZJ;
            if (trendCollectInfoStruct4 != null) {
                musicId = trendCollectInfoStruct4.getMusicId();
            } else {
                musicId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct5 = collectData.LIZJ;
            if (trendCollectInfoStruct5 != null) {
                ugId = trendCollectInfoStruct5.getUgId();
            } else {
                ugId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct6 = collectData.LIZJ;
            if (trendCollectInfoStruct6 != null) {
                originalItem = trendCollectInfoStruct6.getOriginalItem();
            } else {
                originalItem = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct7 = collectData.LIZJ;
            if (trendCollectInfoStruct7 != null) {
                majorUgId = trendCollectInfoStruct7.getMajorUgId();
            } else {
                majorUgId = null;
            }
            TrendCollectInfoStruct trendCollectInfoStruct8 = collectData.LIZJ;
            if (trendCollectInfoStruct8 != null) {
                minorUgId = trendCollectInfoStruct8.getMinorUgId();
            }
            return LIZIZ(str3, flashMobId, flashMobTitle, trendsId, ugId, musicId, originalItem, majorUgId, minorUgId, str, num);
        }
        String strId = collectData.id();
        FlashMobInfoStruct flashMobInfoStruct = collectData.LIZ;
        if (flashMobInfoStruct == null || (str2 = flashMobInfoStruct.text) == null) {
            str2 = "";
        }
        return LIZIZ(null, strId, str2, null, null, null, null, null, null, str, num);
    }

    public static Observable LIZLLL(String str, String str2, String str3, Long l, Long l2, Long l3) {
        Triple<Long, Long, Long> tripleLIZ = C1335430kkM.LIZ(l, l2, l3, UgIdScene.TRENDS);
        return ((FlashMobDetailApi) LIZ.getValue()).deleteCollect(str, str2, str3, tripleLIZ.getFirst(), tripleLIZ.getSecond(), tripleLIZ.getThird());
    }

    public static Observable LIZIZ(String str, String str2, String str3, String str4, Long l, String str5, String str6, Long l2, Long l3, String str7, Integer num) {
        Triple<Long, Long, Long> tripleLIZ = C1335430kkM.LIZ(l, l2, l3, UgIdScene.TRENDS);
        return ((FlashMobDetailApi) LIZ.getValue()).addCollect(str2, str3, str4, str5, tripleLIZ.getFirst(), str6, str, tripleLIZ.getSecond(), tripleLIZ.getThird(), str7, num);
    }
}
