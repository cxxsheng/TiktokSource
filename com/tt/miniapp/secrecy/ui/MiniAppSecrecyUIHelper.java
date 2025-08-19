package com.tt.miniapp.secrecy.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppSecrecyUIHelper extends SecrecyUIHelper {
    @Override // com.tt.miniapp.secrecy.ui.SecrecyUIHelper
    public BdpTitleBar getCurrentPageTitleBar() {
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || topNormalViewWindow.getCurrentPage() == null) {
            return null;
        }
        AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
        if (!(currentPage instanceof AppbrandSinglePage) || currentPage == null) {
            return null;
        }
        return currentPage.getTitleBar();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppSecrecyUIHelper(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
