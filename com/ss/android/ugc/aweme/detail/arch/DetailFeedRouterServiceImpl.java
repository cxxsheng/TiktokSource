package com.ss.android.ugc.aweme.detail.arch;

import X.C1690670tzK;
import X.C1690690tzM;
import X.C202511145q;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IDetailFeedRouterService;
import com.ss.android.ugc.aweme.feed.service.VideoViewLocationForCommonFeed;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DetailFeedRouterServiceImpl implements IDetailFeedRouterService {
    public static volatile DetailFeedRouterServiceImpl LIZ;

    public static DetailFeedRouterServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DetailFeedRouterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedRouterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IDetailFeedRouterService
    public final void openDetailFeedRouter(Context context, ISimPlayer iSimPlayer, List<? extends Aweme> list, VideoViewLocationForCommonFeed videoViewLocationForCommonFeed, Bundle param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        if (iSimPlayer != null) {
            C1690670tzK c1690670tzKLIZIZ = C1690690tzM.LIZIZ(iSimPlayer);
            detailFeedRouterBuildRoute.continuePlay(c1690670tzKLIZIZ, -1L);
            if (videoViewLocationForCommonFeed != null) {
                VideoViewLocation videoViewLocation = new VideoViewLocation();
                videoViewLocation.x = videoViewLocationForCommonFeed.getX();
                videoViewLocation.y = videoViewLocationForCommonFeed.getY();
                videoViewLocation.width = videoViewLocationForCommonFeed.getWidth();
                videoViewLocation.height = videoViewLocationForCommonFeed.getHeight();
                videoViewLocation.aid = videoViewLocationForCommonFeed.getAid();
                videoViewLocation.oneOff = videoViewLocationForCommonFeed.getOneOff();
                videoViewLocation.transitionDuration = videoViewLocationForCommonFeed.getTransitionDuration();
                videoViewLocation.token = videoViewLocationForCommonFeed.getToken();
                VideoViewLocationForCommonFeed.Companion.getClass();
                VideoViewLocation.aweme = VideoViewLocationForCommonFeed.aweme;
                detailFeedRouterBuildRoute.animConfig(new C202511145q(videoViewLocation, c1690670tzKLIZIZ));
            }
        }
        detailFeedRouterBuildRoute.dataExtension(DetailFeedDataExtImpl.class, list);
        detailFeedRouterBuildRoute.withParam(param);
        detailFeedRouterBuildRoute.open();
    }
}
