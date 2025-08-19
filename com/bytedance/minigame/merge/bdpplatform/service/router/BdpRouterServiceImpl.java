package com.bytedance.minigame.merge.bdpplatform.service.router;

import android.app.Activity;
import android.content.Context;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class BdpRouterServiceImpl implements BdpRouterService {
    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void jumpToWebView(Context context, String str, String str2, boolean z) {
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public boolean openCustomerService(Context context, String str) {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public boolean openProfile(Activity activity, String str, String str2, String str3) {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public boolean openVideoView(Activity activity, String str) {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public boolean openWebBrowser(Context context, String str, boolean z) {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public boolean supportCustomerService() {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openScanCode(Activity activity, BdpScanCodeCallback bdpScanCodeCallback) {
        if (bdpScanCodeCallback != null) {
            bdpScanCodeCallback.isSupport(false);
        }
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openChooseAddress(Activity activity, BdpGetAddressCallback bdpGetAddressCallback) {
        if (bdpGetAddressCallback != null) {
            bdpGetAddressCallback.isSupport(false);
        }
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openChooseAddress(Activity activity, String str, BdpGetAddressCallback bdpGetAddressCallback) {
        if (bdpGetAddressCallback != null) {
            bdpGetAddressCallback.isSupport(false);
        }
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openMarket(Context context, String str, BdpOpenMarketCallback bdpOpenMarketCallback) {
        bdpOpenMarketCallback.onFail("feature not support");
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openSchema(Context context, String str, Function2<Boolean, String, Unit> function2) {
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "empty impl");
        }
    }

    @Override // com.byted.mgl.merge.service.api.router.BdpRouterService
    public void openSchema(Activity activity, String str, String str2, String str3, String str4, Function2<Boolean, String, Unit> function2) {
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, "empty impl");
        }
    }
}
