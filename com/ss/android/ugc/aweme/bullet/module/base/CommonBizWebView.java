package com.ss.android.ugc.aweme.bullet.module.base;

import X.C0XNL;
import X.C1033090csi;
import X.C1541590q6s;
import X.C1549280qJH;
import X.C1549290qJI;
import X.C1549300qJJ;
import X.C1549550qJi;
import X.C1549760qK3;
import X.C1GXE;
import X.C1GXN;
import X.C1GXR;
import X.InterfaceC1547770qGq;
import X.InterfaceC1549190qJ8;
import X.InterfaceC1549490qJc;
import X.InterfaceC1556820qVR;
import Y.ACallableS61S0300000_31;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CommonBizWebView extends BulletContainerView implements InterfaceC1556820qVR {
    public C1549290qJI a;
    public String b;
    public InterfaceC1549490qJc c;
    public SSWebView.WebOverScrollByListener d;
    public C1549300qJJ e;
    public IBulletContainer f;
    public Activity g;
    public SSWebView h;
    public LifecycleOwner i;
    public Map<String, String> j;
    public View k;
    public boolean l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonBizWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1556820qVR
    public BulletContainerView getView() {
        return this;
    }

    public final Activity getActivity() {
        return this.g;
    }

    public final IBulletContainer getBulletContainer() {
        return this.f;
    }

    public final C1549300qJJ getRootContainer() {
        return this.e;
    }

    @Override // X.InterfaceC1556820qVR
    public IBaseBulletRootContainer getRootContainerView() {
        return this.e;
    }

    @Override // X.InterfaceC1556820qVR
    public SSWebView getSSWebView() {
        return this.h;
    }

    public final InterfaceC1549490qJc getScrollListener() {
        return this.c;
    }

    public final SSWebView.WebOverScrollByListener getWebOverScrollByListener() {
        return this.d;
    }

    public final SSWebView getWebView() {
        return this.h;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public int getWebViewHashCode() {
        SSWebView sSWebView = this.h;
        if (sSWebView != null) {
            return sSWebView.hashCode();
        }
        return 0;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        C1549280qJH c1549280qJH;
        super.release();
        LifecycleOwner lifecycleOwner = this.i;
        if (lifecycleOwner != null) {
            C1549300qJJ c1549300qJJ = this.e;
            if (c1549300qJJ != null) {
                c1549280qJH = new C1549280qJH(c1549300qJJ);
            } else {
                c1549280qJH = null;
            }
            if ((c1549280qJH instanceof C1549760qK3) && c1549280qJH != null) {
                lifecycleOwner.getLifecycle().removeObserver(c1549280qJH);
                c1549280qJH.a = null;
            }
        }
    }

    public final void LJJI() {
        SSWebView sSWebView;
        IMonitorReportService iMonitorReportService;
        String virtualAID;
        if (this.l && (sSWebView = this.h) != null && (iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(getBid(), IMonitorReportService.class)) != null) {
            C1GXE c1gxe = C1GXE.LJII;
            c1gxe.getClass();
            C1GXN c1gxn = new C1GXN();
            TTLiveWebViewMonitorDefault tTLiveWebViewMonitorDefault = new TTLiveWebViewMonitorDefault();
            c1gxn.LJII = tTLiveWebViewMonitorDefault;
            c1gxn.LJI = new C1GXR(tTLiveWebViewMonitorDefault);
            MonitorConfig monitorConfig = iMonitorReportService.getMonitorConfig();
            String bizTag = null;
            if (monitorConfig != null) {
                virtualAID = monitorConfig.getVirtualAID();
            } else {
                virtualAID = null;
            }
            c1gxn.LIZ = virtualAID;
            MonitorConfig monitorConfig2 = iMonitorReportService.getMonitorConfig();
            if (monitorConfig2 != null) {
                bizTag = monitorConfig2.getBizTag();
            }
            c1gxn.LJIJJLI = bizTag;
            c1gxn.LJIILL = true;
            c1gxn.LJIILJJIL = true;
            c1gxn.LIZ(sSWebView);
            c1gxn.LJIIIZ = false;
            c1gxn.LJIILLIIL = "loc_after_detach";
            c1gxe.LJFF(c1gxn);
        }
    }

    public final void setActivity(Activity activity) {
        this.g = activity;
    }

    public final void setBulletContainer(IBulletContainer iBulletContainer) {
        this.f = iBulletContainer;
    }

    public void setIsAutoReleasableWhenDetached(boolean z) {
        setAutoReleasableWhenDetached(z);
    }

    public void setOverScrollByListener(SSWebView.WebOverScrollByListener webOverScrollByListener) {
        this.d = webOverScrollByListener;
    }

    public final void setRootContainer(C1549300qJJ c1549300qJJ) {
        this.e = c1549300qJJ;
    }

    public final void setScrollListener(InterfaceC1549490qJc interfaceC1549490qJc) {
        this.c = interfaceC1549490qJc;
    }

    public final void setWebOverScrollByListener(SSWebView.WebOverScrollByListener webOverScrollByListener) {
        this.d = webOverScrollByListener;
    }

    public final void setWebView(SSWebView sSWebView) {
        this.h = sSWebView;
    }

    @Override // X.InterfaceC1556820qVR
    public void setCanScrollVertically(boolean z) {
        C1549290qJI c1549290qJI = this.a;
        if (c1549290qJI != null) {
            c1549290qJI.LIZIZ = z;
        }
    }

    @Override // X.InterfaceC1556820qVR
    public void setEnableScrollControl(boolean z) {
        C1549290qJI c1549290qJI = this.a;
        if (c1549290qJI != null) {
            c1549290qJI.LIZJ = z;
        }
    }

    public void setOutTouchDelegate(View.OnTouchListener onTouchListener) {
        C1549290qJI c1549290qJI = this.a;
        if (c1549290qJI != null) {
            c1549290qJI.LIZLLL = onTouchListener;
        }
    }

    @Override // X.InterfaceC1556820qVR
    public void setXPlayerTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.b = tag;
    }

    @Subscribe
    public final void onJsBroadcast(C1549550qJi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1549290qJI c1549290qJI = this.a;
        if (c1549290qJI != null) {
            c1549290qJI.LIZ(event);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.CommonBizWebView", "com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1556820qVR
    public final void LJIJI(String bid, C1541590q6s c1541590q6s) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        LJIJJ(bid, null, c1541590q6s, null);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        AdBulletRootContainer adBulletRootContainer;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        this.f = iBulletContainer;
        C1549300qJJ c1549300qJJ = this.e;
        if ((c1549300qJJ instanceof AdBulletRootContainer) && (adBulletRootContainer = (AdBulletRootContainer) c1549300qJJ) != null) {
            adBulletRootContainer.T = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onRuntimeReady(uri, iKitViewService);
        C1549300qJJ c1549300qJJ = this.e;
        if ((c1549300qJJ instanceof AdBulletRootContainer) && c1549300qJJ != null && (iKitViewService instanceof WebKitView)) {
            c1549300qJJ.b.attachWebJsBridge(((WebKitView) iKitViewService).e);
        }
    }

    @Override // X.InterfaceC1556820qVR
    public void onEvent(final String name, final JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        if (getSessionId().length() > 0 && jSONObject != null && !jSONObject.has("reactId")) {
            jSONObject.put("reactId", getSessionId());
        }
        onEvent(new IEvent(name, jSONObject) { // from class: X.0qJa
            public final String LIZ;
            public final Object LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = name;
                this.LIZIZ = jSONObject;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(android.net.Uri r14, android.os.Bundle r15) {
        /*
            r13 = this;
            r4 = r13
            android.view.View r0 = r4.k
            if (r0 == 0) goto L6
            return
        L6:
            boolean r0 = X.C1549370qJQ.LIZ(r14, r15)
            if (r0 == 0) goto L3a
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            android.content.Context r1 = r4.getContext()
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r1 = (int) r0
            r0 = -1
            r3.<init>(r0, r1)
            X.0LYW r2 = new X.0LYW
            android.content.Context r0 = r4.getContext()
            r2.<init>(r0)
            android.content.res.Resources r1 = r2.getResources()
            r0 = 2131105510(0x7f0616e6, float:1.7823545E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setColor(r0)
            r4.setLoadingView(r2, r3)
            r4.k = r2
            return
        L3a:
            com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend r2 = X.C1544500qBZ.LJ
            if (r2 == 0) goto L5b
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r5 = r2.getContainerLoadingView(r1)
            if (r5 == 0) goto L5b
            r6 = 0
            r11 = 62
            r12 = 0
            r7 = r6
            r8 = r6
            r9 = r6
            r10 = r6
            com.bytedance.ies.bullet.core.container.IBulletContainer.DefaultImpls.setLoadingView$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L58:
            r4.k = r5
            return
        L5b:
            r5 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView.LJJ(android.net.Uri, android.os.Bundle):void");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        SSWebView sSWebView;
        AdBulletRootContainer adBulletRootContainer;
        SSWebView sSWebView2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (iKitViewService instanceof IWebKitViewService) {
            IWebKitViewService iWebKitViewService = (IWebKitViewService) iKitViewService;
            iWebKitViewService.setAdditionalHttpHeaders(this.j);
            View viewRealView = iWebKitViewService.realView();
            if ((viewRealView instanceof SSWebView) && (sSWebView = (SSWebView) viewRealView) != null) {
                sSWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0qJU
                    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                    public final void onScrollChanged(int i, int i2, int i3, int i4) {
                        InterfaceC1549490qJc scrollListener = this.a.getScrollListener();
                        if (scrollListener != null) {
                            scrollListener.onScrollChanged(i, i2, i3, i4);
                        }
                    }
                });
                sSWebView.setWebOverScrollByListener(new SSWebView.WebOverScrollByListener() { // from class: X.0qJV
                    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebOverScrollByListener
                    public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
                        SSWebView.WebOverScrollByListener webOverScrollByListener = this.LIZ.getWebOverScrollByListener();
                        if (webOverScrollByListener != null) {
                            webOverScrollByListener.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
                        }
                    }
                });
                C1549290qJI c1549290qJI = new C1549290qJI(sSWebView);
                this.a = c1549290qJI;
                sSWebView.setWebViewEventDelegate(c1549290qJI);
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ2 != null) {
                    interfaceC1549190qJ8LIZ2.LJIIL(this.e, sSWebView);
                }
            } else {
                sSWebView = null;
            }
            this.h = sSWebView;
            if (!TextUtils.isEmpty(this.b) && (sSWebView2 = this.h) != null) {
                sSWebView2.setTag(this.b);
            }
            C1549300qJJ c1549300qJJ = this.e;
            if ((c1549300qJJ instanceof AdBulletRootContainer) && (adBulletRootContainer = (AdBulletRootContainer) c1549300qJJ) != null) {
                adBulletRootContainer.U = System.currentTimeMillis();
                adBulletRootContainer.b.attachMonitor((IMonitorReportService) iWebKitViewService.getContext().getService(IMonitorReportService.class));
            }
            if (iWebKitViewService.getContextProviderFactory() instanceof ContextProviderFactory) {
                C1033090csi.LIZ.LIZ().LJJII(this.f);
            }
            LJJI();
        } else if ((iKitViewService instanceof ILynxKitViewService) && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null) {
            interfaceC1549190qJ8LIZ.LJIIL(this.e, null);
        }
        C1549300qJJ c1549300qJJ2 = this.e;
        if (c1549300qJJ2 != null) {
            c1549300qJJ2.onKitViewCreate(uri, iKitViewService);
        }
        super.onKitViewCreate(uri, iKitViewService);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1549300qJJ c1549300qJJ = this.e;
        if (c1549300qJJ != null) {
            contextProviderFactory = c1549300qJJ.a;
        } else {
            contextProviderFactory = null;
        }
        LJIL(uri, bundle, contextProviderFactory, iBulletLifeCycle);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        C1549300qJJ c1549300qJJ = this.e;
        if (c1549300qJJ != null) {
            c1549300qJJ.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBizWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
        setAutoReleasableWhenDetached(true);
    }

    public /* synthetic */ CommonBizWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.InterfaceC1556820qVR
    public final void LJIIL(Uri uri, Map<String, String> map, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.j = map;
        loadUri(uri, bundle, iBulletLifeCycle);
    }

    @Override // X.InterfaceC1556820qVR
    public final void LJIL(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.call(new ACallableS61S0300000_31(this, uri, bundle, 2), Task.UI_THREAD_EXECUTOR);
        } else {
            LJJ(uri, bundle);
        }
        loadUri(uri, bundle, contextProviderFactory, iBulletLifeCycle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1556820qVR
    public final void LJIJJ(String bid, BulletWebViewClient bulletWebViewClient, C1541590q6s c1541590q6s, LifecycleOwner lifecycleOwner) {
        IBulletRootContainer iBulletRootContainerLIZ;
        C1549300qJJ c1549300qJJ;
        Intrinsics.checkNotNullParameter(bid, "bid");
        bind(bid);
        InterfaceC1547770qGq interfaceC1547770qGq = (InterfaceC1547770qGq) ServiceCenter.Companion.instance().get("ad_commerce", InterfaceC1547770qGq.class);
        Activity activity = null;
        if (interfaceC1547770qGq != null) {
            iBulletRootContainerLIZ = interfaceC1547770qGq.LIZ(getProviderFactory());
        } else {
            iBulletRootContainerLIZ = null;
        }
        if (iBulletRootContainerLIZ instanceof C1549300qJJ) {
            c1549300qJJ = (C1549300qJJ) iBulletRootContainerLIZ;
        } else {
            c1549300qJJ = null;
        }
        this.e = c1549300qJJ;
        if (c1549300qJJ != null) {
            c1549300qJJ.F = bulletWebViewClient;
            c1549300qJJ.G = new BulletWebChromeClient() { // from class: X.0qJR
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView webView, int i) {
                    View view;
                    CommonBizWebView commonBizWebView = this.a;
                    commonBizWebView.getClass();
                    if (!Intrinsics.areEqual((Object) null, "about:blank") && (view = commonBizWebView.k) != 0 && (view instanceof InterfaceC1547790qGs)) {
                        if (i == 100) {
                            view.setVisibility(8);
                        } else {
                            view.setVisibility(0);
                            ((InterfaceC1547790qGs) view).setProgress(i);
                        }
                    }
                }
            };
        }
        this.i = lifecycleOwner;
        setActivityWrapper(c1541590q6s);
        Activity activity2 = c1541590q6s.getActivity();
        if (activity2 != 0) {
            if ((activity2 instanceof LifecycleOwner) && this.i == null) {
                this.i = (LifecycleOwner) activity2;
            }
            C1549300qJJ c1549300qJJ2 = this.e;
            if (c1549300qJJ2 != null) {
                c1549300qJJ2.z = activity2;
                c1549300qJJ2.b.attachActivity(activity2);
            }
            activity = activity2;
        }
        this.g = activity;
        C1549300qJJ c1549300qJJ3 = this.e;
        if (c1549300qJJ3 != null) {
            getProviderFactory().registerWeakHolder(IBulletRootContainer.class, c1549300qJJ3);
        }
        C1549300qJJ c1549300qJJ4 = this.e;
        if (c1549300qJJ4 != null) {
            C1549280qJH c1549280qJH = new C1549280qJH(c1549300qJJ4);
            LifecycleOwner lifecycleOwner2 = this.i;
            if (lifecycleOwner2 != null) {
                c1549280qJH.a = this.g;
                lifecycleOwner2.getLifecycle().addObserver(c1549280qJH);
            }
            c1541590q6s.LJI(c1549280qJH);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        this.k = loadingView;
        super.setLoadingView(loadingView, i, i2, i3, i4, i5);
    }
}
