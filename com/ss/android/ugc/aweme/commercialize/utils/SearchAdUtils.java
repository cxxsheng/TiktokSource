package com.ss.android.ugc.aweme.commercialize.utils;

import X.C0G0D;
import X.C877410YNk;
import com.ss.android.ugc.aweme.commercialize.model.AlbumShowcaseStyle;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes15.dex */
public final class SearchAdUtils {
    public static final SearchAdUtils LIZ = new SearchAdUtils();

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 68 && aweme.images != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.isHardAd()) {
            Integer numValueOf = null;
            if (aweme != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            if (C877410YNk.LJIILJJIL(awemeRawAdLIZIZ2)) {
                if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getLocalAssetType());
                }
                if (C0G0D.LJI(numValueOf) <= 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean supportGridsStyle(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAlbumParams searchAlbumParams;
        List<ImageUrlStruct> list;
        LIZ.getClass();
        if (!LIZ(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams) == null || searchAlbumParams.getSearchAlbumStyle() != 3 || (list = aweme.images) == null || list.size() < 4) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean supportShowcaseStyle(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAlbumParams searchAlbumParams;
        List<ImageUrlStruct> list;
        AwemeRawAd awemeRawAdLIZIZ2;
        SearchData searchAdData;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        SearchAlbumParams searchAlbumParams2;
        List<ImageUrlStruct> list2;
        List<ImageUrlStruct> list3;
        ImageUrlStruct imageUrlStruct;
        int i;
        SearchData searchAdData2;
        AlbumShowcaseStyle albumShowcaseStyle;
        SearchData searchAdData3;
        AlbumShowcaseStyle albumShowcaseStyle2;
        LIZ.getClass();
        if (LIZ(aweme) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams) != null && searchAlbumParams.getSearchAlbumStyle() == 5 && (list = aweme.images) != null && list.size() >= 2 && aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && searchAdData.getAlbumShowcaseStyle() != null && aweme != null && (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (searchAdData3 = awemeRawAdLIZIZ3.getSearchAdData()) == null || (albumShowcaseStyle2 = searchAdData3.getAlbumShowcaseStyle()) == null || albumShowcaseStyle2.getWidth() != 0) && (((awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (searchAdData2 = awemeRawAdLIZIZ4.getSearchAdData()) == null || (albumShowcaseStyle = searchAdData2.getAlbumShowcaseStyle()) == null || albumShowcaseStyle.getHeight() != 0) && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAlbumParams2 = awemeRawAdLIZIZ5.searchAlbumParams) != null))) {
            if (searchAlbumParams2.getSearchAlbumShowcaseMode() == 3) {
                return true;
            }
            if (LIZ(aweme) && (list2 = aweme.images) != null && !list2.isEmpty() && (list3 = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null && (i = imageUrlStruct.height) != 0 && imageUrlStruct.width / i > 1.0f) {
                if (searchAlbumParams2.getSearchAlbumShowcaseMode() == 1) {
                    return true;
                }
            } else if (searchAlbumParams2.getSearchAlbumShowcaseMode() == 2) {
                return true;
            }
        }
        return false;
    }
}
