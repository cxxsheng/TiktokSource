package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC1341470ku6;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPCollectModule extends LongPressPanelAbsModule implements InterfaceC1341470ku6 {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_COLLECT_VIDEO;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCollectModule";
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        Aweme aweme = getAweme();
        if (aweme != null) {
            AwemeService.LJIJI().LJIIJ(!aweme.isCollected() ? 1 : 0, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        ShareExtService shareExtServiceExtService;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.getAweme();
        if (aweme == null) {
            return 8;
        }
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (ShareProxyService.shareService().isRemoveLongPressPanelFavoriteBtn() && !FeedDislikeHelperKt.LIZJ(aweme, getEnterFrom()) && (iGoldLikeInteractionLIZ == null || !iGoldLikeInteractionLIZ.shouldHideCollectFeedButton(aweme))) {
            return 8;
        }
        VideoControl videoControl = aweme.getVideoControl();
        if ((videoControl != null && videoControl.timerStatus == 0) || (shareExtServiceExtService = ShareProxyService.extService()) == null || !shareExtServiceExtService.LJJIIJ(aweme)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        Aweme aweme = LJIL().getAweme();
        if (aweme != null) {
            if (aweme.isCollected()) {
                longPressPanelCommonItemViewLIZ.e2("已收藏");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082f0f, false);
                longPressPanelCommonItemViewLIZ.L1(R.color.__res_0x7f060001);
            } else {
                longPressPanelCommonItemViewLIZ.e2("收藏");
                longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082f16, false);
                longPressPanelCommonItemViewLIZ.L1(R.color.TextReverse);
            }
            longPressPanelCommonItemViewLIZ.f2();
            LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 415));
        }
        return longPressPanelCommonItemViewLIZ;
    }
}
