package com.tt.miniapp.component.nativeview.api;

import X.AbstractC473630Ib0;
import X.C473640Ib1;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetRenderEnvSyncApiHandler extends AbstractC473630Ib0 {
    public static final Companion Companion = new Companion();
    public final Lazy useTextureViewCanvas$delegate;

    public static final class Companion {
    }

    private final boolean getUseTextureViewCanvas() {
        return ((Boolean) this.useTextureViewCanvas$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        WebViewManager.IRender render;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("webViewId", Integer.TYPE);
        boolean z = false;
        boolean z2 = true;
        if (param instanceof Integer) {
            render = ((WebViewManager) getContext().getService(WebViewManager.class)).getRender(((Number) param).intValue());
        } else {
            int currentWebViewId = ((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getCurrentWebViewId();
            if (currentWebViewId >= 0) {
                render = ((WebViewManager) getContext().getService(WebViewManager.class)).getRender(currentWebViewId);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentWebViewId < 0: ");
                sb.append(currentWebViewId);
                BdpLogger.e("GetRenderEnvSyncApiHandler", StringBuilderCache.release(sb));
                render = null;
            }
        }
        if (render != null && (render instanceof NativeNestWebView)) {
            C473640Ib1 c473640Ib1 = new C473640Ib1();
            NativeNestWebView nativeNestWebView = (NativeNestWebView) render;
            c473640Ib1.LIZ.put("useWebVideo", Boolean.valueOf(nativeNestWebView.getWebView().isUseWebVideo()));
            c473640Ib1.LIZ.put("useWebLivePlayer", Boolean.valueOf(nativeNestWebView.getWebView().isUseWebLivePlayer()));
            c473640Ib1.LIZ.put("useTTWebviewRender", Boolean.valueOf(nativeNestWebView.getWebView().isRenderInBrowserEnabled()));
            if (getUseTextureViewCanvas() && nativeNestWebView.getWebView().isRenderInBrowserEnabled()) {
                z = true;
            }
            c473640Ib1.LIZ.put("enableCanvasRenderInBrowser", Boolean.valueOf(z));
            c473640Ib1.LIZ.put("mpName", getContext().getAppInfo().getAppName());
            c473640Ib1.LIZ.put("showDebugWaterMark", Boolean.valueOf(((ConsoleService) getContext().getService(ConsoleService.class)).getEnable()));
            return buildOkResult(c473640Ib1.LIZ);
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = new StringBuilder("render is null or render is not NativeNestWebView, isnull: ");
        if (render != null) {
            z2 = false;
        }
        sb2.append(z2);
        objArr[0] = sb2.toString();
        BdpLogger.e("GetRenderEnvSyncApiHandler", objArr);
        C473640Ib1 c473640Ib12 = new C473640Ib1();
        Boolean bool = Boolean.FALSE;
        c473640Ib12.LIZ.put("useWebVideo", bool);
        c473640Ib12.LIZ.put("useWebLivePlayer", bool);
        c473640Ib12.LIZ.put("useTTWebviewRender", bool);
        c473640Ib12.LIZ.put("useSurfaceInput", bool);
        c473640Ib12.LIZ.put("enableCanvasRenderInBrowser", bool);
        c473640Ib12.LIZ.put("mpName", getContext().getAppInfo().getAppName());
        c473640Ib12.LIZ.put("showDebugWaterMark", Boolean.valueOf(((ConsoleService) getContext().getService(ConsoleService.class)).getEnable()));
        return buildOkResult(c473640Ib12.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRenderEnvSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.useTextureViewCanvas$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(apiRuntime, 523));
    }
}
