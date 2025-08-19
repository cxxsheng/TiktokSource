package com.bytedance.bdp.app.miniapp.se.business.ui;

import com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ui.ResultCallback;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionBarServiceImpl extends InteractionBarService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionBarServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService
    public void hideInteractionBar(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
            return;
        }
        AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
        if (currentPage == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
            return;
        }
        if (currentPage.getBottomBar() == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
        } else if (currentPage.isBottomBarHidden()) {
            callback.onFailed(21101, "interaction bar has already been hidden");
        } else {
            currentPage.hideBottomBar();
            callback.onSucceed();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.ui.InteractionBarService
    public void showInteractionBar(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
            return;
        }
        AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
        if (currentPage == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
            return;
        }
        if (currentPage.getBottomBar() == null) {
            callback.onFailed(21100, "interaction bar is not available in this scene");
        } else if (currentPage.isBottomBarShown()) {
            callback.onFailed(21101, "interaction bar has already been shown");
        } else {
            currentPage.showBottomBar();
            callback.onSucceed();
        }
    }
}
