package com.ss.android.ugc.aweme.c2recommend;

import X.C0XXY;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2feed.exp.C2EnablePullToRefresh;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2page.api.IC2PageDeprecatedService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2PageDeprecatedServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceByPinchExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.landing.C2LandingStore;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.C2FeedForRecommendFragmentKt;
import com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedC2RecommendServiceImpl implements IFeedC2RecommendService {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static volatile FeedC2RecommendServiceImpl LIZLLL;

    public static FeedC2RecommendServiceImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (FeedC2RecommendServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FeedC2RecommendServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final Class<?> getC2HomePageControllerDoubleRadioBoxComponent() {
        return C0XXY.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean isPinchEntranceShowMobed() {
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean isPinchingQuitC2Feed() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean isPinchingToC2Feed() {
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final Fragment getFragmentCommonImpl() {
        return C2FeedForRecommendFragmentKt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean pinchToC2FeedEnable() {
        C2EntranceByPinchExp.LIZ.getClass();
        return C2EntranceByPinchExp.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean pullRefreshVibration() {
        return C2EnablePullToRefresh.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean c2RecommendLiveIsDetailPageExp() {
        if (C2RecommendExp.LIZ().LJI() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final float getDoubleColumnPreloadDelayTime() {
        return C2RecommendExp.LIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final int getInnerSlierDownGuide() {
        return C2RecommendExp.LIZ().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean showBottomEntrance() {
        C2RecommendPreRenderAb.LIZ.getClass();
        return C2RecommendPreRenderAb.LJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean showEntrance() {
        C2RecommendPreRenderAb.LIZ.getClass();
        return C2RecommendPreRenderAb.LJFF();
    }

    public static IFeedC2RecommendService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedC2RecommendService.class, false);
        if (serviceFromMap != null) {
            return (IFeedC2RecommendService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean c2PreloadContainer() {
        C2RecommendPreRenderAb.LIZ.getClass();
        return ((Boolean) C2RecommendPreRenderAb.LJII.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final boolean showEntranceExceptBottom() {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LJFF() && !C2RecommendPreRenderAb.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final void setIsPinchingQuitC2Feed(boolean z) {
        LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final void setIsPinchingToC2Feed(boolean z) {
        LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final void setPinchEntranceShowMobed(boolean z) {
        LIZJ = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final void switchToC2(boolean z) {
        ((Keva) C2LandingStore.LIZ.getValue()).storeBoolean("switch_to_c2", z);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public final void c2EnterVideoDetail(FragmentActivity activity, Aweme aweme, View view, Long l) {
        IC2PageDeprecatedService iC2PageDeprecatedServiceLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2PageDeprecatedService.class, false);
        if (serviceFromMap != null) {
            iC2PageDeprecatedServiceLIZIZ = (IC2PageDeprecatedService) serviceFromMap;
        } else {
            iC2PageDeprecatedServiceLIZIZ = C2PageDeprecatedServiceImpl.LIZIZ();
        }
        iC2PageDeprecatedServiceLIZIZ.c2EnterVideoDetail(activity, aweme, view, l);
    }
}
