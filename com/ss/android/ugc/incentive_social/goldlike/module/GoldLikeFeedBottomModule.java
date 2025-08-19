package com.ss.android.ugc.incentive_social.goldlike.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GoldLikeFeedBottomModule extends FeedBottomActionClientModule {
    public final GoldLikePresenter c = new GoldLikePresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 22;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d1491;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "GoldLikeFeedBottomModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9375;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        float viewZoom;
        FontMode fontMode;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewOnCreateView = super.onCreateView(context, viewGroup);
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(ILargeFontModeService.class);
        if (iLargeFontModeService != null && iLargeFontModeService.isViewZoomEnable()) {
            ViewGroup.LayoutParams layoutParams = viewOnCreateView.getLayoutParams();
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                viewZoom = fontMode.getViewZoom();
            } else {
                viewZoom = 1.0f;
            }
            if (layoutParams != null) {
                layoutParams.width = (int) (layoutParams.width / viewZoom);
            }
        }
        return viewOnCreateView;
    }
}
