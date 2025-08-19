package com.bytedance.locallife.host.poi.plugin.poi;

import X.C1906380zbF;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class PoiLightFullPageHostPlugin extends PoiDetailBizContainerPlugin {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(43));
    public boolean e = true;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Object objTryGetCurVideoItemParams;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FragmentActivity activity;
        ICommonFeedService iCommonFeedService;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
        if (iSearchService != null) {
            iSearchService.y("play");
        }
        if (!this.e) {
            DitoFragment ditoFragmentLJFF = LJFF();
            if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null && (iCommonFeedService = (ICommonFeedService) this.d.getValue()) != null) {
                objTryGetCurVideoItemParams = iCommonFeedService.tryGetCurVideoItemParams(activity);
            } else {
                objTryGetCurVideoItemParams = null;
            }
            if ((objTryGetCurVideoItemParams instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
                FeedPlayerContext feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
                if (feedPlayerContext.LJIJI(videoItemParams.getAweme())) {
                    feedPlayerContext.LJJIL(videoItemParams.getAweme());
                } else {
                    if (!feedPlayerContext.LJIL(videoItemParams.getAweme())) {
                        return;
                    }
                    feedPlayerContext.LJJIJL(videoItemParams.getAweme(), true, null);
                }
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        VideoItemParams videoItemParams;
        boolean zLJIJJLI;
        FeedPlayerContext feedPlayerContext;
        FragmentActivity activity;
        ICommonFeedService iCommonFeedService;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
        if (iSearchService != null) {
            iSearchService.y("pause");
        }
        DitoFragment ditoFragmentLJFF = LJFF();
        Object objTryGetCurVideoItemParams = null;
        if (ditoFragmentLJFF != null && (activity = ditoFragmentLJFF.getActivity()) != null && (iCommonFeedService = (ICommonFeedService) this.d.getValue()) != null) {
            objTryGetCurVideoItemParams = iCommonFeedService.tryGetCurVideoItemParams(activity);
        }
        if ((objTryGetCurVideoItemParams instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                zLJIJJLI = feedPlayerContext.LJIJJLI(videoItemParams.getAweme());
            } else {
                zLJIJJLI = false;
            }
            this.e = !zLJIJJLI;
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null && interfaceC1659530tB62.feedPlayerContext().LJIJJLI(videoItemParams.getAweme())) {
                interfaceC1659530tB62.feedPlayerContext().LJJIJIL(videoItemParams.getAweme(), true);
            }
        }
    }
}
