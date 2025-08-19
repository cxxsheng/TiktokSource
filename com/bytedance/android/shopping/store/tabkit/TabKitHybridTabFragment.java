package com.bytedance.android.shopping.store.tabkit;

import X.C0NHP;
import X.C0NKU;
import X.C0NLE;
import X.C357840Dtj;
import X.C598070NRa;
import X.C599050NUu;
import X.C599060NUv;
import X.C601500Nbl;
import X.C603290Nee;
import X.C603390Neo;
import X.C603510Nf0;
import X.C603520Nf1;
import X.C603900Nfd;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.AppLifecycleObserver;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.store.tabkit.DeviceUtil;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment$prefetchCallback$1;
import com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment$prefetchCallbackV2$1;
import com.bytedance.android.shopping.store.tabkit.monitor.TabKitAppMonitor;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS39S0310000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class TabKitHybridTabFragment extends TabKitTabFragment {
    public static final /* synthetic */ int C = 0;
    public C599060NUv f;
    public IECLiveHybridComponent g;
    public boolean h;
    public WebView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f7277m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f7278t;
    public boolean u;
    public C601500Nbl y;
    public FrameLayout z;
    public boolean j = true;
    public final C603510Nf0 v = new LynxViewClient() { // from class: X.0Nf0
        @Override // com.lynx.tasm.LynxViewClient
        public final void onLoadSuccess() {
            super.onLoadSuccess();
            this.a.JV("t_tab_container_load_success", null);
            this.a.getClass();
            ECLogService.ECLogger eCLoggerEV = TabKitHybridTabFragment.EV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load success, sync_update_v1:");
            sb.append(this.a.o);
            sb.append(", sync_update_v2:");
            sb.append(this.a.p);
            eCLoggerEV.i(StringBuilderCache.release(sb));
            TabKitHybridTabFragment tabKitHybridTabFragment = this.a;
            if (tabKitHybridTabFragment.q) {
                if (tabKitHybridTabFragment.p) {
                    NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                    String str = tabKitHybridTabFragment.r;
                    String str2 = tabKitHybridTabFragment.s;
                    TabKitHybridTabFragment$prefetchCallbackV2$1 tabKitHybridTabFragment$prefetchCallbackV2$1 = tabKitHybridTabFragment.B;
                    nativePrefetchUtil.getClass();
                    NativePrefetchUtil.LJ(str, str2, tabKitHybridTabFragment$prefetchCallbackV2$1);
                    return;
                }
                if (!tabKitHybridTabFragment.o) {
                    return;
                }
                NativePrefetchUtil nativePrefetchUtil2 = NativePrefetchUtil.INSTANCE;
                String str3 = tabKitHybridTabFragment.r;
                String str4 = tabKitHybridTabFragment.s;
                TabKitHybridTabFragment$prefetchCallback$1 tabKitHybridTabFragment$prefetchCallback$1 = tabKitHybridTabFragment.A;
                nativePrefetchUtil2.getClass();
                NativePrefetchUtil.LJ(str3, str4, tabKitHybridTabFragment$prefetchCallback$1);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onLynxViewAndJSRuntimeDestroy() {
            super.onLynxViewAndJSRuntimeDestroy();
            this.a.getClass();
            ECLogService.ECLogger eCLoggerEV = TabKitHybridTabFragment.EV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("runtime destroy, sync_update_v1:");
            sb.append(this.a.o);
            sb.append(", sync_update_v2:");
            sb.append(this.a.p);
            eCLoggerEV.i(StringBuilderCache.release(sb));
            TabKitHybridTabFragment tabKitHybridTabFragment = this.a;
            if (tabKitHybridTabFragment.o || tabKitHybridTabFragment.p) {
                NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                String str = tabKitHybridTabFragment.r;
                String str2 = tabKitHybridTabFragment.s;
                nativePrefetchUtil.getClass();
                NativePrefetchUtil.LJIILJJIL(str, str2);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onRuntimeReady() {
            super.onRuntimeReady();
            this.a.JV("t_tab_container_runtime_ready", null);
            this.a.getClass();
            ECLogService.ECLogger eCLoggerEV = TabKitHybridTabFragment.EV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("runtime ready, sync_update_v1:");
            sb.append(this.a.o);
            sb.append(", sync_update_v2:");
            sb.append(this.a.p);
            eCLoggerEV.i(StringBuilderCache.release(sb));
            TabKitHybridTabFragment tabKitHybridTabFragment = this.a;
            if (!tabKitHybridTabFragment.q) {
                if (tabKitHybridTabFragment.p) {
                    NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                    String str = tabKitHybridTabFragment.r;
                    String str2 = tabKitHybridTabFragment.s;
                    TabKitHybridTabFragment$prefetchCallbackV2$1 tabKitHybridTabFragment$prefetchCallbackV2$1 = tabKitHybridTabFragment.B;
                    nativePrefetchUtil.getClass();
                    NativePrefetchUtil.LJ(str, str2, tabKitHybridTabFragment$prefetchCallbackV2$1);
                    return;
                }
                if (!tabKitHybridTabFragment.o) {
                    return;
                }
                NativePrefetchUtil nativePrefetchUtil2 = NativePrefetchUtil.INSTANCE;
                String str3 = tabKitHybridTabFragment.r;
                String str4 = tabKitHybridTabFragment.s;
                TabKitHybridTabFragment$prefetchCallback$1 tabKitHybridTabFragment$prefetchCallback$1 = tabKitHybridTabFragment.A;
                nativePrefetchUtil2.getClass();
                NativePrefetchUtil.LJ(str3, str4, tabKitHybridTabFragment$prefetchCallback$1);
            }
        }
    };
    public final C599050NUu w = new IECLiveHybridCallback() { // from class: X.0NUu
        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onFirstScreen(View view) {
            IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onRuntimeReady(View view) {
            IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onLoadSuccess(View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            C599060NUv c599060NUv = this.a.f;
            if (c599060NUv != null) {
                c599060NUv.setVisibility(0);
            }
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onInnerFallback(int i, String str) {
            IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onPageFinished(View view, String str) {
            IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onPageStart(View view, String str) {
            IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final boolean onFallback(int i, String str) {
            return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onTemplateLoaded(View view, boolean z) {
            C603290Nee c603290Nee;
            TabKitHybridTabFragment tabKitHybridTabFragment = this.a;
            if (!tabKitHybridTabFragment.l && (c603290Nee = tabKitHybridTabFragment.uH().D) != null) {
                TabkitFramePref.recordTime$default(c603290Nee.LIZJ(tabKitHybridTabFragment.wV()), "t_render_tab_end", null, 2, null);
            }
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onLoadFailed(View lynxView, String str) {
            C603290Nee c603290Nee;
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            TabKitHybridTabFragment tabKitHybridTabFragment = this.a;
            C599060NUv c599060NUv = tabKitHybridTabFragment.f;
            if (c599060NUv != null) {
                c599060NUv.setVisibility(4);
            }
            IECLiveHybridComponent iECLiveHybridComponent = tabKitHybridTabFragment.g;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.release();
            }
            TabKitHybridTabFragment tabKitHybridTabFragment2 = this.a;
            if (tabKitHybridTabFragment2.l && (c603290Nee = tabKitHybridTabFragment2.uH().D) != null) {
                c603290Nee.LJ(3, null, null);
            }
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onReceivedError(View view, String str, String str2) {
            IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
            return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onTemplateLoaded(View view, boolean z, String resFrom) {
            Intrinsics.checkNotNullParameter(resFrom, "resFrom");
            C603900Nfd c603900NfdZV = this.a.zV();
            if (c603900NfdZV != null) {
                c603900NfdZV.LIZLLL = resFrom;
            }
        }
    };
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 530));
    public final TabKitHybridTabFragment$prefetchCallback$1 A = new NativePrefetchLepus.SyncCallback() { // from class: com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment$prefetchCallback$1
        @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
        public final void fail(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZ.getClass();
            ILogger.DefaultImpls.w$default(TabKitHybridTabFragment.EV(), "prefetch fail", null, 2, null);
            this.LIZ.IV();
        }

        @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
        public final void success(String result, boolean z) {
            View implView;
            View implView2;
            LynxView lynxView;
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZ.getClass();
            ECLogService.ECLogger eCLoggerEV = TabKitHybridTabFragment.EV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch success, bff_flag:");
            sb.append(this.LIZ.f7278t);
            sb.append(", lynx_view:");
            IECLiveHybridComponent iECLiveHybridComponent = this.LIZ.g;
            if (iECLiveHybridComponent != null) {
                implView = iECLiveHybridComponent.getImplView();
            } else {
                implView = null;
            }
            sb.append(implView);
            eCLoggerEV.i(StringBuilderCache.release(sb));
            TabKitHybridTabFragment tabKitHybridTabFragment = this.LIZ;
            String str = tabKitHybridTabFragment.f7278t;
            if (str == null) {
                return;
            }
            IECLiveHybridComponent iECLiveHybridComponent2 = tabKitHybridTabFragment.g;
            if (iECLiveHybridComponent2 != null) {
                implView2 = iECLiveHybridComponent2.getImplView();
            } else {
                implView2 = null;
            }
            if ((implView2 instanceof LynxView) && (lynxView = (LynxView) implView2) != null) {
                boolean zAreEqual = Intrinsics.areEqual(StringExtensionsKt.toJSONObject(result).optString(str), ProfileManager.VERSION);
                this.LIZ.getClass();
                ECLogService.ECLogger eCLoggerEV2 = TabKitHybridTabFragment.EV();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prefetch success, isBff:");
                sb2.append(zAreEqual);
                eCLoggerEV2.i(StringBuilderCache.release(sb2));
                if (zAreEqual) {
                    this.LIZ.IV();
                    this.LIZ.JV("t_tab_update_start_time", null);
                    TabKitHybridTabFragment tabKitHybridTabFragment2 = this.LIZ;
                    try {
                        TemplateData templateDataFromString = TemplateData.fromString(result);
                        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
                        TransmitHandler transmitHandler = CommonUtils.LIZ;
                        CommonUtils.LIZ(new ALambdaS39S0310000_14(tabKitHybridTabFragment2, z, lynxView, templateDataFromString, 0));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.TabKitHybridTabFragment$prefetchCallback$1", "su", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    };
    public final TabKitHybridTabFragment$prefetchCallbackV2$1 B = new NativePrefetchLepus.SyncCallback() { // from class: com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment$prefetchCallbackV2$1
        @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
        public final void fail(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZ.getClass();
            ILogger.DefaultImpls.w$default(TabKitHybridTabFragment.EV(), "prefetch fail", null, 2, null);
            this.LIZ.IV();
        }

        @Override // com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus.SyncCallback
        public final void success(String result, boolean z) {
            View implView;
            View implView2;
            LynxView lynxView;
            Intrinsics.checkNotNullParameter(result, "result");
            this.LIZ.getClass();
            ECLogService.ECLogger eCLoggerEV = TabKitHybridTabFragment.EV();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch success, lynx_view:");
            IECLiveHybridComponent iECLiveHybridComponent = this.LIZ.g;
            if (iECLiveHybridComponent != null) {
                implView = iECLiveHybridComponent.getImplView();
            } else {
                implView = null;
            }
            sb.append(implView);
            eCLoggerEV.i(StringBuilderCache.release(sb));
            IECLiveHybridComponent iECLiveHybridComponent2 = this.LIZ.g;
            if (iECLiveHybridComponent2 != null) {
                implView2 = iECLiveHybridComponent2.getImplView();
            } else {
                implView2 = null;
            }
            if ((implView2 instanceof LynxView) && (lynxView = (LynxView) implView2) != null) {
                this.LIZ.IV();
                this.LIZ.JV("t_tab_update_start_time", null);
                TabKitHybridTabFragment tabKitHybridTabFragment = this.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject(result);
                    TransmitHandler transmitHandler = CommonUtils.LIZ;
                    CommonUtils.LIZ(new ALambdaS39S0310000_14(tabKitHybridTabFragment, z, lynxView, jSONObject, 1));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.TabKitHybridTabFragment$prefetchCallbackV2$1", "su", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    };

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/tabkit/TabKitHybridTabFragment";
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabKitHybridTabFragment";
    }

    public static ECLogService.ECLogger EV() {
        return ECLogService.INSTANCE.tag("TabKitHybridTabFragment");
    }

    public final Map<String, Object> GV() {
        if (!this.p) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        String str = this.r;
        String str2 = this.s;
        nativePrefetchUtil.getClass();
        C0NHP c0nhpLJII = NativePrefetchUtil.LJII(str, str2);
        if (c0nhpLJII != null) {
            linkedHashMap.put("perf_timing", c0nhpLJII.LIZ());
            linkedHashMap.put("net_detail", c0nhpLJII.LJIIIIZZ);
        }
        JSONObject jSONObjectLJI = NativePrefetchUtil.LJI(this.r, this.s);
        if (jSONObjectLJI != null) {
            linkedHashMap.put("extra_info", jSONObjectLJI);
        }
        return linkedHashMap;
    }

    public final boolean HV() {
        C603390Neo c603390NeoVV;
        if (!this.l || (c603390NeoVV = vV()) == null || !ExtensionsKt.LJIIL(c603390NeoVV) || !Intrinsics.areEqual(uH().A.getValue(), Boolean.FALSE) || this.f7277m == null) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        C603390Neo c603390Neo;
        super.onPause();
        C598070NRa value = uH().k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        if (Intrinsics.areEqual(c603390Neo, vV()) && !Intrinsics.areEqual(uH().A.getValue(), Boolean.FALSE)) {
            KV(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        C603390Neo c603390Neo;
        super.onResume();
        C598070NRa value = uH().k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        if (Intrinsics.areEqual(c603390Neo, vV())) {
            KV(true);
        }
    }

    public final void IV() {
        C603900Nfd c603900NfdZV;
        C603900Nfd c603900NfdZV2;
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        String str = this.r;
        String str2 = this.s;
        nativePrefetchUtil.getClass();
        C0NHP c0nhpLJII = NativePrefetchUtil.LJII(str, str2);
        if (c0nhpLJII != null) {
            Long lLIZJ = c0nhpLJII.LIZJ();
            if (lLIZJ != null) {
                JV("t_tab_net_start_time", Long.valueOf(lLIZJ.longValue()));
            }
            Long lLIZIZ = c0nhpLJII.LIZIZ();
            if (lLIZIZ != null) {
                JV("t_tab_net_end_time", Long.valueOf(lLIZIZ.longValue()));
            }
            JSONObject jSONObjectLIZ = c0nhpLJII.LIZ();
            C603900Nfd c603900NfdZV3 = zV();
            if (c603900NfdZV3 != null) {
                c603900NfdZV3.LIZ = jSONObjectLIZ;
            }
            JSONObject jSONObject = c0nhpLJII.LJIIIIZZ;
            if (jSONObject != null && (c603900NfdZV2 = zV()) != null) {
                c603900NfdZV2.LIZIZ = jSONObject;
            }
        }
        JSONObject jSONObjectLJI = NativePrefetchUtil.LJI(this.r, this.s);
        if (jSONObjectLJI != null && (c603900NfdZV = zV()) != null) {
            c603900NfdZV.LIZJ = jSONObjectLJI;
        }
    }

    public final Map<String, Object> BV() {
        HashMap<String, String> paramsMap;
        TabKitRouterParams tabKitRouterParamsHl1 = uH().hl1();
        Integer numLJIILIIL = null;
        if (tabKitRouterParamsHl1 != null) {
            paramsMap = tabKitRouterParamsHl1.getParamsMap();
        } else {
            paramsMap = null;
        }
        if (!(paramsMap instanceof Map)) {
            paramsMap = null;
        }
        JSONObject jSONObject = new JSONObject(paramsMap);
        int i = !uH().v ? 1 : 0;
        HashMap map = new HashMap();
        map.put("frame_data", GsonProtectorUtils.toJson(new Gson(), uH().b.getValue()));
        map.put("tab_data", GsonProtectorUtils.toJson(new Gson(), vV()));
        map.put("router_params", jSONObject);
        map.put("screen_state", uH().a.getValue());
        map.put("monitor_enter_type", Integer.valueOf(i ^ 1));
        if (i != 0) {
            map.put("monitor_page_begin_time", C0NKU.LIZ);
            uH().v = true;
        }
        C603390Neo c603390NeoVV = vV();
        if (c603390NeoVV != null) {
            numLJIILIIL = c603390NeoVV.LJIILIIL();
        }
        map.put("monitor_tab_begin_time", C0NKU.LIZ(numLJIILIIL));
        HashMap map2 = new HashMap();
        map2.put("meta_info", map);
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void MV() {
        /*
            r7 = this;
            X.0Nea r0 = r7.uH()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.y
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Ld3
            X.0Neo r0 = r7.vV()
            r2 = 0
            if (r0 == 0) goto Ld0
            X.0Nf8 r1 = r0.LJIILL()
            if (r1 == 0) goto Ld0
            X.0Nea r0 = r7.uH()
            X.0Nf7 r4 = com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LJIILL(r1, r0)
        L27:
            X.0Nbl r0 = r7.y
            if (r0 == 0) goto L2e
            r0.setTabBarStyleConfig(r4)
        L2e:
            X.0Nbl r1 = r7.y
            if (r1 == 0) goto L3d
            X.0Nea r0 = r7.uH()
            boolean r0 = r0.isFullScreen()
            r1.setFullScreenState(r0)
        L3d:
            if (r4 == 0) goto Lcd
            java.lang.Integer r6 = r4.LIZJ()
        L43:
            r3 = 0
            if (r6 == 0) goto Lc5
            int r1 = r6.intValue()
            r0 = 2
            if (r1 != r0) goto Lb6
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L54
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
        L54:
            X.0Nea r0 = r7.uH()
            java.util.HashMap<X.0Neo, X.0Nfu> r1 = r0.u
            X.0Neo r0 = r7.vV()
            java.lang.Object r1 = r1.get(r0)
            X.0Nfu r1 = (X.C604070Nfu) r1
            X.0Nea r0 = r7.uH()
            boolean r0 = r0.isFullScreen()
            if (r0 != 0) goto Laf
            if (r1 == 0) goto Lb4
            java.lang.Boolean r1 = r1.LIZ
        L72:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 == 0) goto L9f
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L7f
            r0.setVisibility(r3)
        L7f:
            android.widget.FrameLayout r3 = r7.z
            if (r4 == 0) goto L87
            java.lang.Integer r2 = r4.LIZ()
        L87:
            X.0NfO r0 = r7.xV()
            com.bytedance.android.shopping.store.tabkit.TabKitPresenter r0 = r0.g5()
            android.view.View r1 = r0.h
            X.0NfO r0 = r7.xV()
            com.bytedance.android.shopping.store.tabkit.TabKitPresenter r0 = r0.g5()
            com.bytedance.android.shopping.store.tabkit.view.RightItemView r0 = r0.g
            com.bytedance.android.shopping.store.tabkit.ExtensionsKt.LIZ(r3, r2, r1, r0)
        L9e:
            return
        L9f:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7f
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L7f
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
            goto L7f
        Laf:
            if (r1 == 0) goto Lb4
            java.lang.Boolean r1 = r1.LIZIZ
            goto L72
        Lb4:
            r1 = r2
            goto L72
        Lb6:
            int r1 = r6.intValue()
            r0 = 1
            if (r1 != r0) goto Lc5
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L54
            r0.setVisibility(r3)
            goto L54
        Lc5:
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L54
            r0.setVisibility(r3)
            goto L54
        Lcd:
            r6 = r2
            goto L43
        Ld0:
            r4 = r2
            goto L27
        Ld3:
            android.widget.FrameLayout r0 = r7.z
            if (r0 == 0) goto L9e
            com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt.gone(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment.MV():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04f7  */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v138, types: [T, com.bytedance.android.ec.adapter.api.browser.IExternalAnnieComponent] */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV() {
        /*
            Method dump skipped, instructions count: 1484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.tabkit.TabKitHybridTabFragment.CV():void");
    }

    public final void KV(final boolean z) {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Neq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean zIsAppInBackground;
                    Object obj;
                    Object objCreateFailure;
                    Object objLJIILIIL;
                    AppLifecycleObserver appLifecycleObserver;
                    if (z && !this.isResumed()) {
                        return;
                    }
                    boolean z2 = z;
                    TabKitHybridTabFragment tabKitHybridTabFragment = this;
                    if (z2 != tabKitHybridTabFragment.j) {
                        IECLiveHybridComponent iECLiveHybridComponent = tabKitHybridTabFragment.g;
                        if (iECLiveHybridComponent != null) {
                            JSONObject jSONObjectPut = new JSONObject().put("visible", z);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                            iECLiveHybridComponent.sendJsEvent("H5_visibilityChange", jSONObjectPut);
                        }
                        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                        if (iEShoppingService != null && (appLifecycleObserver = iEShoppingService.getAppLifecycleObserver()) != null) {
                            zIsAppInBackground = appLifecycleObserver.isAppInBackground();
                        } else {
                            zIsAppInBackground = false;
                        }
                        TabKitHybridTabFragment tabKitHybridTabFragment2 = this;
                        if (tabKitHybridTabFragment2.n == zIsAppInBackground) {
                            obj = "page";
                        } else {
                            tabKitHybridTabFragment2.n = zIsAppInBackground;
                            obj = "app";
                        }
                        IECLiveHybridComponent iECLiveHybridComponent2 = tabKitHybridTabFragment2.g;
                        if (iECLiveHybridComponent2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("visible", z);
                            jSONObject.put("source", obj);
                            iECLiveHybridComponent2.sendJsEvent("pageVisibilityChange", jSONObject);
                        }
                        if (!Intrinsics.areEqual(obj, "app")) {
                            TabKitHybridTabFragment tabKitHybridTabFragment3 = this;
                            boolean z3 = z;
                            String str = tabKitHybridTabFragment3.uH().L;
                            if (str != null) {
                                try {
                                    IMarketingServiceV2 iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ();
                                    if (iMarketingServiceV2LIZIZ != null) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.putOpt("visible", Integer.valueOf(z3 ? 1 : 0));
                                        jSONObject2.putOpt("source", "page");
                                        C603390Neo c603390NeoVV = tabKitHybridTabFragment3.vV();
                                        if (c603390NeoVV == null || (objLJIILIIL = c603390NeoVV.LJIILIIL()) == null) {
                                            objLJIILIIL = "";
                                        }
                                        jSONObject2.putOpt("tab_id", objLJIILIIL);
                                        iMarketingServiceV2LIZIZ.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jSONObject2, null, null, str);
                                        objCreateFailure = Unit.INSTANCE;
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab9", "nomar1vischa", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                            }
                        }
                        this.j = z;
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Integer numLJIILIIL;
        boolean z;
        super.onCreate(bundle);
        Long l = uH().E;
        Observable<Boolean> observable = TabKitAppMonitor.LIZ;
        C603390Neo c603390NeoVV = vV();
        if (c603390NeoVV != null) {
            numLJIILIIL = c603390NeoVV.LJIILIIL();
        } else {
            numLJIILIIL = null;
        }
        TabKitAppMonitor.LIZJ(numLJIILIIL, l);
        C603290Nee c603290Nee = uH().D;
        if (c603290Nee != null) {
            TabkitFramePref.recordTime$default(c603290Nee.LIZJ(wV()), "t_tab_init", null, 2, null);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("need_title");
        } else {
            z = false;
        }
        this.h = z;
    }

    public final JSONObject FV(String str) {
        Object obj;
        int iIntValue;
        boolean z;
        Object obj2;
        Integer intOrNull;
        Object obj3 = null;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("ec_request_id");
            String queryParameter2 = uri.getQueryParameter("ec_prefetch_api_key");
            String bizTag = uH().hl1().getBizTag();
            Intrinsics.checkNotNull(uri);
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "na_prefetch_strategy");
            boolean z2 = false;
            if (queryParameterSafely != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameterSafely)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            if ((iIntValue & 1) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || C603520Nf1.LIZ(bizTag)) {
                z2 = true;
            }
            NativePrefetchUtil.INSTANCE.getClass();
            JSONObject jSONObjectLJFF = NativePrefetchUtil.LJFF(bizTag, queryParameter, queryParameter2, z2);
            if (jSONObjectLJFF != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("data", jSONObjectLJFF);
                jSONObject.putOpt("status", 1);
                obj2 = jSONObject;
            } else {
                obj2 = null;
            }
            Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab9", "gnapre3d", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (JSONObject) obj3;
    }

    public final void JV(String str, Long l) {
        TabkitFirstFramePref tabkitFirstFramePref;
        if (this.l) {
            C603290Nee c603290Nee = uH().D;
            if (c603290Nee != null && (tabkitFirstFramePref = c603290Nee.LIZIZ) != null) {
                tabkitFirstFramePref.recordTime(str, l);
                return;
            }
            return;
        }
        C603290Nee c603290Nee2 = uH().D;
        if (c603290Nee2 == null) {
            return;
        }
        c603290Nee2.LIZJ(wV()).recordTime(str, l);
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uH().f.observe(getViewLifecycleOwner(), new Observer<Float>() { // from class: X.03rq
            public final int a;

            {
                this.a = UIUtils.getStatusBarHeight(this.b.getContext());
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                float fFloatValue = ((Number) obj).floatValue();
                if (fFloatValue >= 0.0f) {
                    FrameLayout frameLayout = this.b.z;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (frameLayout != null) {
                        layoutParams = frameLayout.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (int) (this.a * fFloatValue), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    }
                    FrameLayout frameLayout2 = this.b.z;
                    if (frameLayout2 != null) {
                        frameLayout2.requestLayout();
                    }
                }
            }
        });
        uH().k.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 272));
        uH().a.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 275));
        uH().y.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 276));
        if (uH().cl1().LIZ("web_landing_opt") == 1 && this.l) {
            uH().A.observe(getViewLifecycleOwner(), new AObjectS152S0100000_14(this, 277));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NUv] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Integer numLJIILIIL;
        String strLJ;
        C599060NUv c599060NUv;
        String anchorBGColor;
        C599060NUv c599060NUv2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final Context context = inflater.getContext();
        if (this.f == null) {
            this.f = new FrameLayout(context) { // from class: X.0NUv
                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.TabKitHybridTabFragment$onCreateView$1", "com_bytedance_android_shopping_store_tabkit_TabKitHybridTabFragment$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // android.widget.FrameLayout, android.view.View
                public final void onMeasure(int i, int i2) {
                    LynxView lynxView;
                    super.onMeasure(i, i2);
                    TabKitHybridTabFragment tabKitHybridTabFragment = this;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    tabKitHybridTabFragment.getClass();
                    if (((Boolean) DeviceUtil.LIZ.getValue()).booleanValue()) {
                        IECLiveHybridComponent iECLiveHybridComponent = tabKitHybridTabFragment.g;
                        View implView = null;
                        if (iECLiveHybridComponent != null) {
                            implView = iECLiveHybridComponent.getImplView();
                        }
                        if ((implView instanceof LynxView) && (lynxView = (LynxView) implView) != null) {
                            lynxView.updateScreenMetrics(measuredWidth, measuredHeight);
                        }
                    }
                }
            };
            if (this.l && C0NLE.LIZ() != 0) {
                CV();
            }
            if (this.h) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C601500Nbl c601500Nbl = new C601500Nbl(contextRequireContext);
                c601500Nbl.setEnableImageIcon(false);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c601500Nbl, layoutParams);
                this.y = c601500Nbl;
                c601500Nbl.setTab(vV());
                C601500Nbl c601500Nbl2 = this.y;
                if (c601500Nbl2 != null) {
                    c601500Nbl2.setSelected(true);
                }
                MV();
                FrameLayout frameLayout = new FrameLayout(requireContext());
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZIZ(44));
                layoutParams2.gravity = 49;
                if (uH().isFullScreen()) {
                    layoutParams2.setMargins(layoutParams2.leftMargin, UIUtils.getStatusBarHeight(frameLayout.getContext()), layoutParams2.rightMargin, layoutParams2.bottomMargin);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                frameLayout.addView(this.y);
                this.z = frameLayout;
                C599060NUv c599060NUv3 = this.f;
                if (c599060NUv3 != null) {
                    c599060NUv3.addView(frameLayout);
                }
            }
            C603390Neo c603390NeoVV = vV();
            Unit unit = null;
            if (c603390NeoVV != null) {
                numLJIILIIL = c603390NeoVV.LJIILIIL();
            } else {
                numLJIILIIL = null;
            }
            if (Intrinsics.areEqual(numLJIILIIL, uH().hl1().getAnchorTabId())) {
                try {
                    C603390Neo c603390NeoVV2 = vV();
                    if (((c603390NeoVV2 != null && (anchorBGColor = c603390NeoVV2.LJ()) != null) || (anchorBGColor = uH().hl1().getAnchorBGColor()) != null) && (c599060NUv2 = this.f) != null) {
                        c599060NUv2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(anchorBGColor));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.tab9", "ubacgrocol", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                try {
                    C603390Neo c603390NeoVV3 = vV();
                    if (c603390NeoVV3 != null && (strLJ = c603390NeoVV3.LJ()) != null && (c599060NUv = this.f) != null) {
                        c599060NUv.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJ));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.tab1.tab9", "ubacgrocol", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        C599060NUv c599060NUv4 = this.f;
        Intrinsics.checkNotNull(c599060NUv4);
        return c599060NUv4;
    }
}
