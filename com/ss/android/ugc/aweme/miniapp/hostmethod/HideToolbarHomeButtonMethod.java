package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class HideToolbarHomeButtonMethod extends BdpHostMethod {
    public HideToolbarHomeButtonMethod() {
        super("aweme_hideToolbarHomeButton");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, BdpHostMethodCallback callback) {
        AppbrandSinglePage currentPage;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) ((BdpAppContext) params.getAppContext()).getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            currentPage.setHideToolbarHomeButton(true);
        }
        callback.onResponse(BdpHostMethodResult.Builder.createOk().build());
    }
}
