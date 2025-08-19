package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview;

import X.AbstractC1210290hUW;
import X.C0YN2;
import X.C0ZHL;
import X.C1181120gjT;
import X.C1183050gma;
import X.C1183210gmq;
import X.C1214220har;
import X.C1501505nW;
import X.HandlerC1210280hUV;
import X.InterfaceC1214210haq;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.SearchRenderCompleteTrackAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchWebViewModule extends AbstractC1210290hUW {
    public final SearchWebViewModuleConfig e;
    public JSONObject f;
    public String g;
    public boolean h;
    public boolean i;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 723));
    public final HandlerC1210280hUV k;

    public static void J0(AbstractC1210290hUW abstractC1210290hUW) {
        boolean zPush = SceneContextTracker.push(abstractC1210290hUW, "onDestroy", "business");
        abstractC1210290hUW.onDestroy();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C1210310hUY, X.InterfaceC892040YsJ
    public final boolean LJJLIIJ() {
        return !this.i;
    }

    public final AbstractC1210290hUW K0() {
        return (AbstractC1210290hUW) this.j.getValue();
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        AbstractC1210290hUW abstractC1210290hUWK0;
        if (this.i && (abstractC1210290hUWK0 = K0()) != null) {
            abstractC1210290hUWK0.onViewRecycled();
        }
    }

    @Override // X.AbstractC1210290hUW, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        if (this.i) {
            AbstractC1210290hUW abstractC1210290hUWK0 = K0();
            if (abstractC1210290hUWK0 != null) {
                J0(abstractC1210290hUWK0);
            }
        } else if (QmiHandler.hasMessages2(this.k, 1)) {
            QmiHandler.removeMessages2(this.k, 1);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void XO() {
        final SSWebView sSWebView;
        SearchWebViewModuleConfig searchWebViewModuleConfig = this.e;
        if (searchWebViewModuleConfig != null && Intrinsics.areEqual(searchWebViewModuleConfig.isHandleScrollConflict(), Boolean.TRUE) && (sSWebView = (SSWebView) C0YN2.LIZIZ(I0().f, SSWebView.class)) != null) {
            sSWebView.setOverScrollMode(2);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            sSWebView.setWebViewEventDelegate(new SSWebView.WebViewEventDelegate(booleanRef, booleanRef2) { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule$onBindEnd$1$1
                public float LIZ;
                public float LIZIZ;
                public float LIZJ;
                public float LIZLLL;
                public final Lazy LJ;
                public final /* synthetic */ Ref.BooleanRef LJI;
                public final /* synthetic */ Ref.BooleanRef LJII;

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean hasClickInTimeInterval() {
                    return SSWebView.WebViewEventDelegate.DefaultImpls.hasClickInTimeInterval(this);
                }

                public final ViewGroup LIZ() {
                    return (ViewGroup) this.LJ.getValue();
                }

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    int action = event.getAction();
                    if (action != 0) {
                        if (action == 2) {
                            this.LIZ = this.LIZJ;
                            this.LIZIZ = this.LIZLLL;
                            this.LIZJ = event.getX();
                            this.LIZLLL = event.getY();
                            float fAbs = (float) Math.abs(this.LIZ - this.LIZJ);
                            float fAbs2 = (float) Math.abs(this.LIZIZ - this.LIZLLL);
                            Ref.BooleanRef booleanRef3 = this.LJII;
                            if (booleanRef3.element) {
                                if (this.LJI.element) {
                                    ViewGroup viewGroupLIZ = LIZ();
                                    if (viewGroupLIZ != null) {
                                        viewGroupLIZ.requestDisallowInterceptTouchEvent(false);
                                    }
                                } else {
                                    ViewGroup viewGroupLIZ2 = LIZ();
                                    if (viewGroupLIZ2 != null) {
                                        viewGroupLIZ2.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            } else if (1.5f * fAbs > fAbs2) {
                                if (this.LJI.element) {
                                    ViewGroup viewGroupLIZ3 = LIZ();
                                    if (viewGroupLIZ3 != null) {
                                        viewGroupLIZ3.requestDisallowInterceptTouchEvent(false);
                                    }
                                } else {
                                    booleanRef3.element = true;
                                    ViewGroup viewGroupLIZ4 = LIZ();
                                    if (viewGroupLIZ4 != null) {
                                        viewGroupLIZ4.requestDisallowInterceptTouchEvent(true);
                                    }
                                }
                            } else {
                                ViewGroup viewGroupLIZ5 = LIZ();
                                if (viewGroupLIZ5 != null) {
                                    viewGroupLIZ5.requestDisallowInterceptTouchEvent(false);
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("moveX=");
                            sb.append(fAbs);
                            sb.append(", moveY=");
                            sb.append(fAbs2);
                            sb.append("  allowParentScroll=");
                            sb.append(this.LJI.element);
                            sb.append(" webView.scrollY=");
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LJFF));
                            sb.append(' ');
                            StringBuilderCache.release(sb);
                        }
                    } else {
                        this.LJI.element = false;
                        this.LJII.element = false;
                        this.LIZJ = event.getX();
                        this.LIZLLL = event.getY();
                        ViewGroup viewGroupLIZ6 = LIZ();
                        if (viewGroupLIZ6 != null) {
                            viewGroupLIZ6.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
                }

                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
                public final boolean canScrollVertically(int i, boolean z) {
                    return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
                }

                {
                    this.LJI = booleanRef;
                    this.LJII = booleanRef2;
                    this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(this, this.LJFF, 19));
                }
            });
            sSWebView.setWebViewScrollDelegate(new SSWebView.WebViewScrollDelegate() { // from class: X.0hUa
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewScrollDelegate
                public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
                    booleanRef.element = z;
                    SSWebView.WebViewScrollDelegate.DefaultImpls.onOverScrolled(this, i, i2, z, z2);
                }
            });
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void Ug() {
        Context context;
        if (this.i) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null) {
                I0().f.setStatusView(new C1501505nW(context));
                return;
            }
            return;
        }
        I0().f.setTag(R.id.w_q_res_0x7f0a9862, 1);
        I0().f.setOnRetryClickListener(new ALambdaS857S0100000_26(this, 191));
        this.g = null;
        sendEmptyMessageDelayed(1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void Gr(ViewGroup.LayoutParams layoutParams) {
        AbstractC1210290hUW abstractC1210290hUWK0;
        if (this.i && (abstractC1210290hUWK0 = K0()) != null) {
            abstractC1210290hUWK0.Gr(layoutParams);
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void EM(SearchWebViewContainer host) {
        Intrinsics.checkNotNullParameter(host, "host");
        super.EM(host);
        AbstractC1210290hUW abstractC1210290hUWK0 = K0();
        if (abstractC1210290hUWK0 != null) {
            abstractC1210290hUWK0.EM(host);
        }
    }

    @Subscribe
    public final void onEvent(C1183210gmq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1183050gma c1183050gmaD0 = D0();
        if (c1183050gmaD0 != null && c1183050gmaD0.LIZ == event.LIZ) {
            this.f = event.LIZIZ;
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public final void onLoadFail(String str) {
        if (this.i) {
            AbstractC1210290hUW abstractC1210290hUWK0 = K0();
            if (abstractC1210290hUWK0 != null) {
                abstractC1210290hUWK0.onLoadFail(str);
                return;
            }
            return;
        }
        this.g = str;
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        AbstractC1210290hUW abstractC1210290hUWK0;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i && (abstractC1210290hUWK0 = K0()) != null) {
            abstractC1210290hUWK0.onViewAttachedToWindow(v);
        }
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        AbstractC1210290hUW abstractC1210290hUWK0;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i && (abstractC1210290hUWK0 = K0()) != null) {
            abstractC1210290hUWK0.onViewDetachedFromWindow(v);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        AbstractC1210290hUW abstractC1210290hUWK0 = K0();
        if (abstractC1210290hUWK0 != null) {
            abstractC1210290hUWK0.u(moduleContext);
        }
        EventBusWrapper.register(this);
    }

    public SearchWebViewModule(SearchWebViewModuleConfig searchWebViewModuleConfig) {
        this.e = searchWebViewModuleConfig;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hUV
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        SearchWebViewModule searchWebViewModule = this.r;
                        searchWebViewModule.h = true;
                        C1214220har c1214220har = searchWebViewModule.I0().f;
                        if (c1214220har != null) {
                            c1214220har.LIZ("SearchWebViewModule wait over time 10000ms.");
                        }
                        this.r.L0(true, null);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SearchWebViewModule_<init>_mainHandler");
        this.k = (HandlerC1210280hUV) transmitHandler;
    }

    @Override // X.AbstractC1210290hUW, X.C1IWY
    public void onReceivedFeEvent(Js2NativeEvent event) {
        C1214220har c1214220har;
        InterfaceC1214210haq interfaceC1214210haq;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getEventName(), "search_card_performance")) {
            if (QmiHandler.hasMessages2(this.k, 1)) {
                QmiHandler.removeMessages2(this.k, 1);
            }
            if (!this.h) {
                L0(false, event);
            }
        }
        if (Intrinsics.areEqual(event.getEventName(), "search_webview_resize") && this.h && (c1214220har = I0().f) != null && (interfaceC1214210haq = c1214220har.c) != null) {
            interfaceC1214210haq.hideError();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c A[LOOP:0: B:8:0x0021->B:32:0x009c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004d A[SYNTHETIC] */
    @Override // X.C1210310hUY, X.InterfaceC892000YsF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZJ(X.C892340Ysn r8) {
        /*
            r7 = this;
            java.lang.String r0 = "webViewConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r0 = r8.d
            r5 = 0
            if (r0 == 0) goto La9
            java.lang.String r1 = r0.getCardTypeName()
        Le:
            java.lang.String r0 = "douyin_smart_canvas"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r7.i = r0
            r3 = 32
            java.lang.String r2 = "SearchWebViewModule"
            if (r0 == 0) goto L83
            r0 = 1
            r8.r = r0
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r6 = r8.e
        L21:
            if (r6 == 0) goto La6
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r6.m1036getParent()
            if (r0 == 0) goto La6
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r6.m1036getParent()
            if (r0 == 0) goto La4
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r0.getBusinessDataItem()
            if (r0 == 0) goto La4
            java.lang.Object r4 = r0.getData()
        L39:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.search.model.FusionCardData
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.search.model.FusionCardData r4 = (com.ss.android.ugc.aweme.search.model.FusionCardData) r4
            if (r4 == 0) goto La2
            java.lang.String r1 = r4.getCardTypeName()
        L45:
            java.lang.String r0 = "foldable_place_holder"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            if (r4 == 0) goto La6
            com.ss.android.ugc.aweme.search.FoldableData r0 = r4.getFoldableData()
            if (r0 == 0) goto La6
            int r0 = r0.getFoldHeight()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            if (r5 == 0) goto La6
            int r0 = r5.intValue()
        L63:
            int r0 = X.C850710XIs.LIZJ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.l = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBindStart: topOneFoldHeight="
            r1.append(r0)
            r1.append(r5)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZLLL(r2, r0)
        L83:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBindStart: isAiCanvas="
            r1.append(r0)
            boolean r0 = r7.i
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZLLL(r2, r0)
            return
        L9c:
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r6 = r6.m1036getParent()
            goto L21
        La1:
            r4 = r5
        La2:
            r1 = r5
            goto L45
        La4:
            r4 = r5
            goto L39
        La6:
            r0 = 400(0x190, float:5.6E-43)
            goto L63
        La9:
            r1 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule.LLLILZJ(X.0Ysn):void");
    }

    public final void L0(boolean z, Js2NativeEvent js2NativeEvent) {
        Long lValueOf;
        Long lValueOf2;
        JSONObject jSONObject;
        XReadableMap params;
        if (this.f != null) {
            Lazy lazy = SearchRenderCompleteTrackAB.LIZ;
            if (((Boolean) SearchRenderCompleteTrackAB.LIZ.getValue()).booleanValue()) {
                try {
                    JSONObject jSONObject2 = this.f;
                    if (jSONObject2 != null) {
                        lValueOf = Long.valueOf(jSONObject2.optLong("triggerStart"));
                    } else {
                        lValueOf = null;
                    }
                    if (js2NativeEvent != null && (params = js2NativeEvent.getParams()) != null) {
                        lValueOf2 = Long.valueOf((long) params.getDouble("fmp_timestamp"));
                    } else {
                        lValueOf2 = null;
                    }
                    if (lValueOf == null || lValueOf2 == null) {
                        JSONObject jSONObject3 = this.f;
                        if (jSONObject3 != null) {
                            jSONObject3.put("fmp_cost", 0);
                        }
                    } else {
                        JSONObject jSONObject4 = this.f;
                        if (jSONObject4 != null) {
                            jSONObject4.put("fmp_cost", lValueOf2.longValue() - lValueOf.longValue());
                        }
                        JSONObject jSONObject5 = this.f;
                        if (jSONObject5 != null) {
                            jSONObject5.put("complete_status", 0);
                        }
                    }
                    if (this.g != null) {
                        JSONObject jSONObject6 = this.f;
                        if (jSONObject6 != null) {
                            jSONObject6.put("complete_status", 1);
                        }
                        JSONObject jSONObject7 = this.f;
                        if (jSONObject7 != null) {
                            jSONObject7.put("complete_error_code", this.g);
                        }
                    }
                    if (z && (jSONObject = this.f) != null) {
                        jSONObject.put("complete_status", 2);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.we.SearchWebViewModule", "poe", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_render_complete_monitor", this.f, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview.SearchWebViewModule", "postEvent", "(ZLcom/bytedance/ies/xbridge/event/Js2NativeEvent;)V", "0");
                TerminalMonitor.monitorCommonLog("search_render_complete_monitor", this.f);
                this.f = null;
            }
        }
        C1181120gjT.LIZLLL("search_render_complete_monitor", "refreshMonitorParams is null");
    }

    @Override // X.C1210310hUY, X.InterfaceC892000YsF
    public final JSONObject LLFII(DynamicCardData dynamicCardData, String str, JSONObject jSONObject) {
        AbstractC1210290hUW abstractC1210290hUWK0;
        if (this.i && (abstractC1210290hUWK0 = K0()) != null) {
            return abstractC1210290hUWK0.LLFII(dynamicCardData, str, jSONObject);
        }
        return null;
    }
}
