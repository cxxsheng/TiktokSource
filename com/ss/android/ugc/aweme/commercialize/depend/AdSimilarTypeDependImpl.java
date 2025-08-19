package com.ss.android.ugc.aweme.commercialize.depend;

import X.C14HE;
import X.C21629519e6;
import X.C410050Fvk;
import X.C562600LvD;
import X.C920003bv;
import android.content.Context;
import android.view.View;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AdSimilarTypeDependImpl implements IAdSimilarTypeDepend {
    public static volatile AdSimilarTypeDependImpl LIZ;

    public static AdSimilarTypeDependImpl LJI() {
        if (LIZ == null) {
            synchronized (AdSimilarTypeDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdSimilarTypeDependImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdSimilarTypeDepend LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdSimilarTypeDepend.class, false);
        if (serviceFromMap != null) {
            return (IAdSimilarTypeDepend) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend
    public final void LIZJ(C410050Fvk listModel) {
        Intrinsics.checkNotNullParameter(listModel, "listModel");
        C562600LvD.LIZ = listModel;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend
    public final Integer LIZIZ(Exception error) {
        CronetIOException cronetIOException;
        Intrinsics.checkNotNullParameter(error, "error");
        if (!(error instanceof CronetIOException) || (cronetIOException = (CronetIOException) error) == null) {
            return null;
        }
        return Integer.valueOf(cronetIOException.getStatusCode());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend
    public final int LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIIIZZ) {
            return 0;
        }
        return C14HE.LJFF(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend
    public final int LJ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdHintData adHintData;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adHintData = awemeRawAdLIZIZ.getAdHintData()) == null || adHintData.getHintText() == null) && !C21629519e6.LJJLL(aweme)) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0702f4);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.depend.IAdSimilarTypeDepend
    public final void LIZLLL(Context context, Aweme aweme, View view, int i, String title) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        if (view != null && NetworkUtils.isNetworkAvailable(context)) {
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            detailFeedRouterBuildRoute.withParam("id", aid);
            detailFeedRouterBuildRoute.withParam("video_from", "from_no_request");
            detailFeedRouterBuildRoute.withParam("refer", "similar_ads");
            detailFeedRouterBuildRoute.withParam("similar_ad_type", i);
            detailFeedRouterBuildRoute.withParam("multi_title", title);
            detailFeedRouterBuildRoute.open();
            VideoPreLoadHelper.LIZ(aweme);
        }
    }
}
