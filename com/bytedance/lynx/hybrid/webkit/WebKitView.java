package com.bytedance.lynx.hybrid.webkit;

import X.C0WN4;
import X.C0XNL;
import X.C1521980pbF;
import X.C1562580qej;
import X.C1562700qev;
import X.C1562830qf8;
import X.C593440N9f;
import X.C595820NIj;
import X.InterfaceC1563300qft;
import X.InterfaceC1563660qgT;
import X.InterfaceC1563670qgU;
import X.InterfaceC1563680qgV;
import X.InterfaceC1563770qge;
import X.InterfaceC1563890qgq;
import X.InterfaceC595830NIk;
import X.InterfaceC831960Wdb;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.utils.ViewEventUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebKitView extends WebViewContainer implements IKitView {
    public String e;
    public WebKitInitParams f;
    public InterfaceC1563890qgq g;
    public Function0<? extends InterfaceC1563890qgq> h;
    public IHybridKitLifeCycle i;
    public C1521980pbF j;
    public InterfaceC831960Wdb k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8073m;
    public LoadSession n;
    public InterfaceC1563300qft o;
    public final int p;
    public long q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f8074t;
    public HybridContext u;

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZ(C593440N9f c593440N9f) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZIZ(String str) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZJ(String str, Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZLLL(List<String> list, Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJI(List<String> list, Map<String, ? extends Object> map) {
    }

    public final InterfaceC1563770qge getNavigationServiceProtocol$hybrid_web_release() {
        return null;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final View realView() {
        return this;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void resetData(Map<String, ? extends Object> map) {
    }

    public final void setNavigationServiceProtocol$hybrid_web_release(InterfaceC1563770qge interfaceC1563770qge) {
    }

    public final void setWebOverScrollByListener(InterfaceC1563660qgT interfaceC1563660qgT) {
    }

    public final void setWebScrollListener(InterfaceC1563670qgU interfaceC1563670qgU) {
    }

    public final void setWebViewEventDelegate(InterfaceC1563680qgV interfaceC1563680qgV) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateData(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateDataByJson(String str) {
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateDataWithExtra(String str, Map<String, ? extends Object> map) {
    }

    public final InterfaceC831960Wdb getBridgeService$hybrid_web_release() {
        return this.k;
    }

    public final boolean getCanTouch() {
        return this.s;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public HybridContext getHybridContext() {
        return this.u;
    }

    public final InterfaceC1563300qft getHybridRuntime$hybrid_web_release() {
        return this.o;
    }

    public final WebKitInitParams getInitParams$hybrid_web_release() {
        return this.f;
    }

    public final InterfaceC1563890qgq getResource$hybrid_web_release() {
        return this.g;
    }

    public final Function0<InterfaceC1563890qgq> getResourceDynamic$hybrid_web_release() {
        return this.h;
    }

    public final long getTimeInterval() {
        return this.f8074t;
    }

    public final IHybridKitLifeCycle getWebKitLifeCycle$hybrid_web_release() {
        return this.i;
    }

    public final String getWebUrl$hybrid_web_release() {
        return this.e;
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        WebViewMonitorHelper.getInstance().onAttachedToWindow(this);
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void onHide() {
        TransmitHandler transmitHandler = ViewEventUtils.LIZ;
        ViewEventUtils.LIZIZ(getHybridContext());
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void onShow() {
        TransmitHandler transmitHandler = ViewEventUtils.LIZ;
        ViewEventUtils.LIZJ(getHybridContext());
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void load() {
        if (this.n != null) {
            System.currentTimeMillis();
        }
        if (!TextUtils.isEmpty(this.e)) {
            String str = this.e;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            load(str);
            return;
        }
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        C595820NIj.LIZIZ("please set url at WebKitInitParam(url=\"\")", LogLevel.E, null, 4);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void reload() throws JSONException {
        C1562580qej c1562580qejLIZIZ;
        Map<String, Object> mapLJIILL;
        InterfaceC1563300qft interfaceC1563300qft = this.o;
        if (interfaceC1563300qft != null && (c1562580qejLIZIZ = interfaceC1563300qft.LIZIZ()) != null) {
            WebKitInitParams webKitInitParams = this.f;
            if (webKitInitParams != null) {
                mapLJIILL = webKitInitParams.LJIILL();
            } else {
                mapLJIILL = null;
            }
            c1562580qejLIZIZ.LIZ(this, mapLJIILL);
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.i;
        if (iHybridKitLifeCycle != null) {
            String str = this.e;
            if (str == null) {
                str = "";
            }
            iHybridKitLifeCycle.onLoadStart(this, str);
        }
        getHybridContext().LIZJ(System.currentTimeMillis());
        WebViewMonitorHelper.getInstance().reload(this);
        super.reload();
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void goBack() {
        WebViewMonitorHelper.getInstance().goBack(this);
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LLD(this);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(WebKitView.class.getCanonicalName());
        sb.append("@");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        LLD(this);
    }

    public final void setBridgeService$hybrid_web_release(InterfaceC831960Wdb interfaceC831960Wdb) {
        this.k = interfaceC831960Wdb;
    }

    public final void setCanTouch(boolean z) {
        this.s = z;
    }

    public void setHybridContext(HybridContext hybridContext) {
        this.u = hybridContext;
    }

    public final void setHybridRuntime$hybrid_web_release(InterfaceC1563300qft interfaceC1563300qft) {
        this.o = interfaceC1563300qft;
    }

    public final void setInitParams$hybrid_web_release(WebKitInitParams webKitInitParams) {
        this.f = webKitInitParams;
    }

    public final void setResource$hybrid_web_release(InterfaceC1563890qgq interfaceC1563890qgq) {
        this.g = interfaceC1563890qgq;
    }

    public final void setResourceDynamic$hybrid_web_release(Function0<? extends InterfaceC1563890qgq> function0) {
        this.h = function0;
    }

    public final void setTimeInterval(long j) {
        this.f8074t = j;
    }

    public final void setWebKitLifeCycle$hybrid_web_release(IHybridKitLifeCycle iHybridKitLifeCycle) {
        this.i = iHybridKitLifeCycle;
    }

    public final void setWebUrl$hybrid_web_release(String str) {
        this.e = str;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return super.canScrollVertically(i);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateGlobalPropsByIncrement(Map<String, ? extends Object> map) {
        C1562580qej c1562580qejLIZIZ;
        InterfaceC1563300qft interfaceC1563300qft = this.o;
        if (interfaceC1563300qft != null && (c1562580qejLIZIZ = interfaceC1563300qft.LIZIZ()) != null) {
            c1562580qejLIZIZ.LIZIZ(this, MapsKt__MapsKt.toMutableMap(map));
        }
    }

    public static void LLD(WebViewContainer webViewContainer) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(webViewContainer);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void destroy(final boolean z) throws JSONException {
        TransmitHandler transmitHandler = ViewEventUtils.LIZ;
        ViewEventUtils.LIZ(getHybridContext());
        TransmitHandler transmitHandler2 = new TransmitHandler();
        QmiHandler.setName2(transmitHandler2, "WebKitView_destroy");
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0qf3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC831960Wdb bridgeService$hybrid_web_release = this.a.getBridgeService$hybrid_web_release();
                if (bridgeService$hybrid_web_release != null) {
                    bridgeService$hybrid_web_release.onDestroy();
                }
                if (z) {
                    IHybridKitLifeCycle webKitLifeCycle$hybrid_web_release = this.a.getWebKitLifeCycle$hybrid_web_release();
                    if (webKitLifeCycle$hybrid_web_release != null) {
                        webKitLifeCycle$hybrid_web_release.onClearContext();
                    }
                } else {
                    IHybridKitLifeCycle webKitLifeCycle$hybrid_web_release2 = this.a.getWebKitLifeCycle$hybrid_web_release();
                    if (webKitLifeCycle$hybrid_web_release2 != null) {
                        webKitLifeCycle$hybrid_web_release2.onDestroy();
                    }
                }
                String containerId = this.a.getHybridContext().getContainerId();
                C1562700qev.LIZ.remove(containerId);
                C1562700qev.LIZIZ.remove(containerId);
            }
        }, 100L);
        WebViewMonitorHelper.getInstance().destroy(this);
        super.destroy();
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadUrl(String str) {
        C1562580qej c1562580qejLIZIZ;
        Map<String, Object> mapLJIILL;
        InterfaceC1563300qft interfaceC1563300qft = this.o;
        if (interfaceC1563300qft != null && (c1562580qejLIZIZ = interfaceC1563300qft.LIZIZ()) != null) {
            WebKitInitParams webKitInitParams = this.f;
            if (webKitInitParams != null) {
                mapLJIILL = webKitInitParams.LJIILL();
            } else {
                mapLJIILL = null;
            }
            c1562580qejLIZIZ.LIZ(this, mapLJIILL);
        }
        WebViewMonitorHelper.getInstance().onLoadUrl(this, str);
        LoadSession loadSession = this.n;
        if (loadSession != null && loadSession.getInit2StartRenderDuration() == null && loadSession.LIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = loadSession.LIZIZ;
            if (l == null) {
                Intrinsics.throwNpe();
            }
            loadSession.LIZJ = Long.valueOf(jCurrentTimeMillis - l.longValue());
        }
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LLF(this, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LLF(this, str);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.s) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clickDuration");
                    sb.append(jCurrentTimeMillis);
                    C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
                    if (jCurrentTimeMillis < this.p) {
                        this.r = System.currentTimeMillis();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lastCickTime:");
                        sb2.append(this.r);
                        sb2.append("TapTimeout():");
                        sb2.append(ViewConfiguration.getTapTimeout());
                        C595820NIj.LIZIZ(StringBuilderCache.release(sb2), null, null, 6);
                    }
                }
            } else {
                this.q = System.currentTimeMillis();
                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startClickTime");
                sb3.append(this.q);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb3), null, null, 6);
            }
            try {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.webkit.web24", "com_bytedance_lynx_hybrid_webkit_WebKitView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.webkit.web24", "com_bytedance_lynx_hybrid_webkit_WebKitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void load(String str) {
        Boolean bool;
        C1562580qej c1562580qejLIZIZ;
        Uri uri;
        Uri uri2;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null) {
            baseInfoConfig.applyGlobalLoadUrl(str);
        }
        WebKitInitParams webKitInitParams = this.f;
        Map<String, Object> mapLJIILL = null;
        if (webKitInitParams != null) {
            bool = webKitInitParams.LJII;
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BaseInfoConfig baseInfoConfig2 = C1562830qf8.LIZ().LIZLLL;
            if (baseInfoConfig2 != null) {
                baseInfoConfig2.applyAppendCommonParamsUrl(str);
            }
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendCommonParamsDuration = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
        }
        try {
            WebKitInitParams webKitInitParams2 = this.f;
            if (webKitInitParams2 != null) {
                uri = webKitInitParams2.LJIIIIZZ;
            } else {
                uri = null;
            }
            Npth.addTag("last_web_url", String.valueOf(uri));
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) C1562700qev.LIZIZ).entrySet().iterator();
            while (it.hasNext()) {
                Object obj = ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (obj != null) {
                    WebKitInitParams webKitInitParams3 = ((WebKitView) obj).f;
                    if (webKitInitParams3 != null) {
                        uri2 = webKitInitParams3.LJIIIIZZ;
                    } else {
                        uri2 = null;
                    }
                    arrayList.add(String.valueOf(uri2));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.webkit.WebKitView");
                }
            }
            Npth.addTag("recent_web_url_list", arrayList.toString());
            Npth.addTag("web_instance_num", String.valueOf(arrayList.size()));
            WebSettings settings = getSettings();
            Intrinsics.checkExpressionValueIsNotNull(settings, "this@WebKitView.settings");
            Npth.addTag("web_ua", settings.getUserAgentString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.webkit.web24", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
            C595820NIj.LIZIZ(String.valueOf(th.getMessage()), LogLevel.E, null, 4);
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.i;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadStart(this, str);
        }
        this.e = str;
        InterfaceC1563300qft interfaceC1563300qft = this.o;
        if (interfaceC1563300qft != null && (c1562580qejLIZIZ = interfaceC1563300qft.LIZIZ()) != null) {
            WebKitInitParams webKitInitParams4 = this.f;
            if (webKitInitParams4 != null) {
                mapLJIILL = webKitInitParams4.LJIILL();
            }
            c1562580qejLIZIZ.LIZ(this, mapLJIILL);
        }
        Object tag = getTag(R.id.kwu);
        if ((tag instanceof Boolean) && ((Boolean) tag).booleanValue()) {
            updateGlobalPropsByIncrement(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("usePreCreate", ProfileManager.VERSION)));
        }
        if (this.f != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this, str);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJFF(String str, List<? extends Object> list) {
        getHybridContext().getClass();
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void sendEventByJSON(String str, JSONObject jSONObject) {
        getHybridContext().getClass();
        InterfaceC831960Wdb interfaceC831960Wdb = this.k;
        if (interfaceC831960Wdb != null) {
            interfaceC831960Wdb.sendEvent(str, jSONObject);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void sendEventByMap(String str, Map<String, ? extends Object> map) {
        getHybridContext().getClass();
        InterfaceC831960Wdb interfaceC831960Wdb = this.k;
        if (interfaceC831960Wdb != null) {
            interfaceC831960Wdb.sendEvent(str, map);
        }
    }

    public WebKitView(Context context, HybridContext hybridContext) {
        super(context);
        this.u = hybridContext;
        this.h = (WebKitView$resourceDynamic$1) new Function0() { // from class: com.bytedance.lynx.hybrid.webkit.WebKitView$resourceDynamic$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return null;
            }
        };
        this.p = 100;
        this.s = true;
        this.f8074t = 500L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJ(String str, List<? extends Object> list) {
        Object objFirstOrNull;
        getHybridContext().getClass();
        JSONObject jSONObject = null;
        if (list != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(list)) != 0) {
            if (objFirstOrNull instanceof JSONObject) {
                jSONObject = objFirstOrNull;
            }
            jSONObject = jSONObject;
        }
        sendEventByJSON(str, jSONObject);
    }

    public static void LLF(WebViewContainer webViewContainer, String str) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            LLFFF(webViewContainer, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webViewContainer, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LLFFF(webViewContainer, str);
    }

    public static void LLFFF(WebViewContainer webViewContainer, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webViewContainer)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webViewContainer, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(230537680);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/WebViewContainer", "loadUrl", webViewContainer, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadUrl(String str, Map<String, String> map) {
        C1562580qej c1562580qejLIZIZ;
        Map<String, Object> mapLJIILL;
        InterfaceC1563300qft interfaceC1563300qft = this.o;
        if (interfaceC1563300qft != null && (c1562580qejLIZIZ = interfaceC1563300qft.LIZIZ()) != null) {
            WebKitInitParams webKitInitParams = this.f;
            if (webKitInitParams != null) {
                mapLJIILL = webKitInitParams.LJIILL();
            } else {
                mapLJIILL = null;
            }
            c1562580qejLIZIZ.LIZ(this, mapLJIILL);
        }
        WebViewMonitorHelper.getInstance().onLoadUrl(this, str);
        LoadSession loadSession = this.n;
        if (loadSession != null && loadSession.getInit2StartRenderDuration() == null && loadSession.LIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = loadSession.LIZIZ;
            if (l == null) {
                Intrinsics.throwNpe();
            }
            loadSession.LIZJ = Long.valueOf(jCurrentTimeMillis - l.longValue());
        }
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LLFF(this, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LLFF(this, str, map);
    }

    public static void LLFF(WebViewContainer webViewContainer, String str, Map map) {
        if (C0WN4.LIZIZ(webViewContainer, HostLancetType.SecLinkLancet)) {
            LLFII(webViewContainer, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webViewContainer, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LLFII(webViewContainer, str, map);
    }

    public static void LLFII(WebViewContainer webViewContainer, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, webViewContainer)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, webViewContainer, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(616550852);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/webx/core/webview/WebViewContainer", "loadUrl", webViewContainer, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, (Map<String, String>) map);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // com.bytedance.webx.core.webview.WebViewContainer, android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
