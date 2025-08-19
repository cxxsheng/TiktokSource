package com.ss.android.ugc.aweme.feed.recommend.popview;

import X.AnonymousClass1463;
import X.C0LNW;
import X.C112J;
import X.C1D3K;
import X.C2253531D2e;
import X.C2401111IsM;
import X.C856600XcF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FansRecommendVisibilitySnackBarTask extends SimpleCustomPopViewTask {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        FamiliarRecommendSuccessTrigger familiarRecommendSuccessTrigger = FamiliarRecommendSuccessTrigger.LIZ;
        familiarRecommendSuccessTrigger.getClass();
        C2253531D2e c2253531D2e = (C2253531D2e) PopViewManager.LIZLLL(C0LNW.LIZ(familiarRecommendSuccessTrigger));
        FansRecommendVisibilityGuideManager fansRecommendVisibilityGuideManager = FansRecommendVisibilityGuideManager.LIZ;
        if (c2253531D2e != null) {
            fansRecommendVisibilityGuideManager.getClass();
            str = c2253531D2e.LIZIZ;
        } else {
            str = null;
        }
        fansRecommendVisibilityGuideManager.getClass();
        if (!FansRecommendVisibilityGuideManager.LIZ()) {
            FansRecommendVisibilityGuideManager.LIZJ("isShowSnackBar false: common condition");
        } else if (c2253531D2e != null && c2253531D2e.LJIIJ) {
            FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilitySnackBarTask fail: 点击路径 1 标签");
        } else {
            if (DetailPagePanelProxy.LJ(ActivityStack.getTopActivity())) {
                FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon false: 视频标题详情页");
            } else if (FeedPinchService.INSTANCE.getPinchService().isAnyViewInStableView()) {
                FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon false: Pinch 场景");
            } else {
                if (ActivityStack.getTopActivity() instanceof AnonymousClass1463) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 详情页全屏");
                } else if (Intrinsics.areEqual(str, "homepage_hot")) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 推荐页全屏");
                } else if (Intrinsics.areEqual(str, "homepage_familiar")) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 朋友页全屏");
                } else if (Intrinsics.areEqual(str, "homepage_follow")) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 关注页全屏");
                } else if (Intrinsics.areEqual(str, "homepage_trending")) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 热点页全屏");
                } else if (Intrinsics.areEqual(str, "homepage_fresh") && C2401111IsM.LIZIZ.LJJIL()) {
                    FansRecommendVisibilityGuideManager.LIZJ("showRecommendIcon true: 同城页全屏");
                }
                if (C1D3K.LJII.LIZIZ()) {
                    return true;
                }
                FansRecommendVisibilityGuideManager.LIZJ("isShowSnackBar false: 不满足频控");
            }
            FansRecommendVisibilityGuideManager.LIZJ("isShowSnackBar false: not show Recommend Icon");
        }
        FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilitySnackBarTask fail: isShowSnackBar");
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            wrapper.LIZJ();
            return;
        }
        FansRecommendVisibilityGuideManager fansRecommendVisibilityGuideManager = FansRecommendVisibilityGuideManager.LIZ;
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(wrapper, 253);
        fansRecommendVisibilityGuideManager.getClass();
        FansRecommendVisibilityGuideManager.LJI(fragmentActivityLIZJ, aLambdaS869S0100000_38);
    }
}
