package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import X.C09FY;
import X.C2383509Fm;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class RecommendFeedAwemeModelKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(733));

    public static final String LIZ(C2383509Fm c2383509Fm) {
        Aweme aweme;
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null) {
            return aweme.getSeriesId();
        }
        return null;
    }

    public static final boolean LIZIZ(C2383509Fm c2383509Fm) {
        if (c2383509Fm == null) {
            return false;
        }
        int i = C09FY.LIZ[c2383509Fm.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return LIZLLL(c2383509Fm);
        }
        return LIZJ(c2383509Fm);
    }

    public static final boolean LIZJ(C2383509Fm c2383509Fm) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || albumInfoStruct.isCollect != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(C2383509Fm c2383509Fm) {
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (seriesStructV2 = aweme.seriesInfo) == null || (seriesStatusStruct = seriesStructV2.status) == null || seriesStatusStruct.isCollected != 1) {
            return false;
        }
        return true;
    }
}
