package com.ss.android.ugc.aweme.wechattask;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class WechatTaskBottomModule extends FeedBottomActionClientModule {
    public final WeChatTaskPresenter c = new WeChatTaskPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 30;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d14e9;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WechatTaskBottomModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 7690;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        final View viewOnCreateView = super.onCreateView(context, viewGroup);
        TimonTransmit.android_view_View_post(viewOnCreateView, new Runnable() { // from class: X.0psh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float viewZoom;
                FontMode fontMode;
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
            }
        });
        return viewOnCreateView;
    }
}
