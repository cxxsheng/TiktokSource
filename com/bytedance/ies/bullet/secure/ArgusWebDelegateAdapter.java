package com.bytedance.ies.bullet.secure;

import X.C1523870peI;
import X.C1524000peV;
import X.C1524010peW;
import X.C1524020peX;
import X.C1524030peY;
import X.C1524060peb;
import X.InterfaceC1521490paS;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.argus.api.params.ArgusRequestNetworkType;
import com.bytedance.ies.argus.api.params.ArgusWebResourceRequestParams;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusReportPlatform;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import java.io.ByteArrayInputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ArgusWebDelegateAdapter extends IWebSecureDelegate {
    public static final /* synthetic */ int LJII = 0;
    public final ArgusWebDelegate LIZ;
    public final IWebSecureDelegate LIZIZ;
    public final InterfaceC1521490paS LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Lazy LJI;

    public final AbsBulletMonitorCallback LJFF() {
        BulletContext context = this.LIZJ.getContext();
        if (context != null) {
            return context.getMonitorCallback();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
    public final boolean LIZIZ(WebView webView) {
        C1524030peY c1524030peY;
        ISecLinkStrategy first;
        Intrinsics.checkNotNullParameter(webView, "webView");
        ArgusWebDelegate argusWebDelegate = this.LIZ;
        if (argusWebDelegate != null) {
            Pair<? extends ISecLinkStrategy, String> pair = argusWebDelegate.LIZIZ.LJIIJ;
            if (pair != null && (first = pair.getFirst()) != null) {
                if (first.canGoBack()) {
                    c1524030peY = new C1524030peY(null, 3);
                    C1524030peY.LJFF(c1524030peY, ArgusCommonVerifyReason.PASS_BY_SEC_LINK_HANDLE, null, 6);
                } else {
                    c1524030peY = new C1524030peY(null, 3);
                    C1524030peY.LIZLLL(c1524030peY, ArgusCommonVerifyReason.BLOCK_BY_SEC_LINK_HANDLE, null, null, 6);
                }
            } else {
                c1524030peY = new C1524030peY(null, 3);
                C1524030peY.LJFF(c1524030peY, ArgusCommonVerifyReason.SEC_LINK_STRATEGY_IS_NULL, null, 6);
            }
            return c1524030peY.LIZJ();
        }
        IWebSecureDelegate iWebSecureDelegate = this.LIZIZ;
        if (iWebSecureDelegate != null) {
            return iWebSecureDelegate.LIZIZ(webView);
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
    public final boolean LIZJ(WebView webView) {
        C1524030peY c1524030peY;
        ISecLinkStrategy first;
        Intrinsics.checkNotNullParameter(webView, "webView");
        ArgusWebDelegate argusWebDelegate = this.LIZ;
        if (argusWebDelegate != null) {
            Pair<? extends ISecLinkStrategy, String> pair = argusWebDelegate.LIZIZ.LJIIJ;
            if (pair != null && (first = pair.getFirst()) != null) {
                if (first.handleGoBack()) {
                    c1524030peY = new C1524030peY(null, 3);
                    C1524030peY.LIZLLL(c1524030peY, ArgusCommonVerifyReason.BLOCK_BY_SEC_LINK_HANDLE, null, null, 6);
                } else {
                    c1524030peY = new C1524030peY(null, 3);
                    C1524030peY.LJFF(c1524030peY, ArgusCommonVerifyReason.PASS_BY_SEC_LINK_HANDLE, null, 6);
                }
            } else {
                c1524030peY = new C1524030peY(null, 3);
                C1524030peY.LJFF(c1524030peY, ArgusCommonVerifyReason.SEC_LINK_STRATEGY_IS_NULL, null, 6);
            }
            return c1524030peY.LIZIZ();
        }
        IWebSecureDelegate iWebSecureDelegate = this.LIZIZ;
        if (iWebSecureDelegate != null) {
            return iWebSecureDelegate.LIZJ(webView);
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
    public final boolean LIZLLL(WebView webView, IWebResourceRequest iWebResourceRequest) {
        Uri url;
        Intrinsics.checkNotNullParameter(webView, "webView");
        boolean z = false;
        if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
            AbsBulletMonitorCallback absBulletMonitorCallbackLJFF = LJFF();
            if (absBulletMonitorCallbackLJFF != null) {
                absBulletMonitorCallbackLJFF.LJJIIJ("web_redirect_start");
            }
            ArgusWebDelegate argusWebDelegate = this.LIZ;
            if (argusWebDelegate != null) {
                String string = url.toString();
                Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
                String str = (String) this.LIZLLL.getValue();
                iWebResourceRequest.isForMainFrame();
                iWebResourceRequest.isRedirect();
                iWebResourceRequest.getHasGesture();
                iWebResourceRequest.getMethod();
                if (argusWebDelegate.LJIIJ(webView, new C1523870peI(string, str, iWebResourceRequest.getRequestHeaders(), 4)).LIZ == ArgusVerifyAction.BLOCK) {
                    z = true;
                }
            } else {
                IWebSecureDelegate iWebSecureDelegate = this.LIZIZ;
                if (iWebSecureDelegate != null) {
                    iWebSecureDelegate.LIZLLL(webView, iWebResourceRequest);
                }
            }
            this.LJ = true;
            AbsBulletMonitorCallback absBulletMonitorCallbackLJFF2 = LJFF();
            if (absBulletMonitorCallbackLJFF2 != null) {
                absBulletMonitorCallbackLJFF2.LJJIIJ("web_redirect_end");
            }
        }
        return z;
    }

    @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
    public final boolean LJ(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        boolean z = false;
        if (str != null && !this.LJ) {
            AbsBulletMonitorCallback absBulletMonitorCallbackLJFF = LJFF();
            if (absBulletMonitorCallbackLJFF != null) {
                absBulletMonitorCallbackLJFF.LJJIIJ("web_redirect_start");
            }
            ArgusWebDelegate argusWebDelegate = this.LIZ;
            if (argusWebDelegate != null) {
                if (argusWebDelegate.LJIIJ(webView, new C1523870peI(str, (String) this.LIZLLL.getValue(), null, 252)).LIZ == ArgusVerifyAction.BLOCK) {
                    z = true;
                }
            } else {
                IWebSecureDelegate iWebSecureDelegate = this.LIZIZ;
                if (iWebSecureDelegate != null) {
                    iWebSecureDelegate.LJ(webView, str);
                }
            }
            AbsBulletMonitorCallback absBulletMonitorCallbackLJFF2 = LJFF();
            if (absBulletMonitorCallbackLJFF2 != null) {
                absBulletMonitorCallbackLJFF2.LJJIIJ("web_redirect_end");
            }
        }
        return z;
    }

    public ArgusWebDelegateAdapter(ArgusWebDelegate argusWebDelegate, IWebSecureDelegate iWebSecureDelegate, InterfaceC1521490paS interfaceC1521490paS) {
        WebView webViewLJIIIZ;
        Object baseContext;
        ContextWrapper contextWrapper;
        Activity activity;
        this.LIZ = argusWebDelegate;
        this.LIZIZ = iWebSecureDelegate;
        this.LIZJ = interfaceC1521490paS;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 189));
        this.LIZLLL = lazy;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 188));
        if (argusWebDelegate != null) {
            C1524010peW containerCreatedParams = C1524020peX.LIZ(interfaceC1521490paS.getContext(), ArgusContainerCreateType.View);
            String str = (String) lazy.getValue();
            Intrinsics.checkNotNullParameter(containerCreatedParams, "containerCreatedParams");
            ArgusContainerDelegate argusContainerDelegate = argusWebDelegate.LIZ;
            C1524000peV c1524000peV = (argusContainerDelegate == null ? new ArgusContainerDelegate() : argusContainerDelegate).LIZ;
            c1524000peV.LJIILL = str;
            if (c1524000peV.LJIILLIIL == null) {
                c1524000peV.LJIILLIIL = str;
                if (str != null && c1524000peV.LIZJ == null) {
                    c1524000peV.LJII(str, "container sec_link_scene");
                }
            }
            if (!argusWebDelegate.LIZJ().LIZIZ(ArgusContainerAspect.CONTAINER_CREATED) && (webViewLJIIIZ = argusWebDelegate.LIZIZ.LJIIIZ()) != null) {
                Context context = webViewLJIIIZ.getContext();
                Activity activity2 = null;
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    activity2 = activity;
                } else {
                    Context context2 = webViewLJIIIZ.getContext();
                    if ((context2 instanceof MutableContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                        baseContext = contextWrapper.getBaseContext();
                    } else {
                        baseContext = null;
                    }
                    if (baseContext instanceof Activity) {
                        activity2 = (Activity) baseContext;
                    }
                }
                ArgusContainerDelegate argusContainerDelegate2 = argusWebDelegate.LIZ;
                (argusContainerDelegate2 == null ? new ArgusContainerDelegate() : argusContainerDelegate2).LIZ(activity2, containerCreatedParams);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> LJI(android.webkit.WebView r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter.LJI(android.webkit.WebView, java.lang.String, java.util.Map):kotlin.Pair");
    }

    public final C1524060peb LJII(String str, WebResourceRequest webResourceRequest, boolean z, boolean z2) {
        ArgusRequestNetworkType argusRequestNetworkType;
        C1524030peY c1524030peY;
        String str2;
        String str3;
        C1524060peb c1524060peb;
        if (z2 && this.LJFF) {
            return null;
        }
        if (!z2) {
            this.LJFF = true;
        }
        ArgusWebDelegate argusWebDelegate = this.LIZ;
        if (argusWebDelegate != null) {
            if (z) {
                argusRequestNetworkType = ArgusRequestNetworkType.FOREST;
            } else {
                argusRequestNetworkType = ArgusRequestNetworkType.WEBVIEW;
            }
            ArgusWebResourceRequestParams argusWebResourceRequestParams = new ArgusWebResourceRequestParams(str, webResourceRequest, argusRequestNetworkType);
            if (!argusWebDelegate.LJIIIIZZ() || ArgusWebResourceRequestParams.LJIIL.containsKey(argusWebResourceRequestParams.LJIIJ.getValue()) || ((str2 = argusWebResourceRequestParams.LJIIIIZZ) != null && ArgusWebResourceRequestParams.LJIILIIL.containsKey(str2))) {
                c1524030peY = new C1524030peY(null, 3);
            } else {
                C1523870peI c1523870peI = argusWebDelegate.LIZIZ.LJII;
                if (c1523870peI != null) {
                    str3 = c1523870peI.LIZJ;
                } else {
                    str3 = null;
                }
                argusWebResourceRequestParams.LIZJ = str3;
                BaseEventCenter.VerifyHandler verifyHandlerLJ = argusWebDelegate.LJ(ArgusWebViewAspect.SHOULD_INTERCEPT_REQUEST, argusWebResourceRequestParams);
                verifyHandlerLJ.LIZJ(ArgusReportPlatform.ALL);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
                aspectContext.LJ = false;
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
                aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
                C1524030peY c1524030peYLIZIZ = verifyHandlerLJ.LIZIZ();
                argusWebDelegate.LIZIZ(aspectContext2);
                if (c1524030peYLIZIZ.LIZIZ() && (c1524060peb = c1524030peYLIZIZ.LIZIZ) != null) {
                    c1524060peb.LIZIZ = new WebResourceResponse("text/plain", "UTF-8", 403, "Request forbidden for seucrity reason", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-argus", "The request was intercepted because it posed a security risk")), new ByteArrayInputStream(new byte[0]));
                }
                verifyHandlerLJ.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
                verifyHandlerLJ.LIZ(null);
                c1524030peY = verifyHandlerLJ.LIZIZ();
                if (c1524030peY != null) {
                }
            }
            if (c1524030peY.LIZ == ArgusVerifyAction.REWRITE || c1524030peY.LIZIZ()) {
                return c1524030peY.LIZIZ;
            }
        }
        return null;
    }
}
