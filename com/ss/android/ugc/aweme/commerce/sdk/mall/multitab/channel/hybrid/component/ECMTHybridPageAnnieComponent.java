package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component;

import X.C01ZB;
import X.C039G;
import X.C0O4K;
import X.C2260831DUg;
import X.C508840Jqh;
import X.C582920Mmt;
import X.C592850N6y;
import X.C593130N8a;
import X.C593140N8b;
import X.C593180N8f;
import X.C593220N8j;
import X.C593250N8m;
import X.C593290N8q;
import X.InterfaceC593150N8c;
import X.InterfaceC593240N8l;
import X.InterfaceC593360N8x;
import X.RunnableC593230N8k;
import X.RunnableC593270N8o;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.channel.hybrid.component.ECMTHybridPageAnnieComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECMTHybridPageAnnieComponent extends MallBaseViewComponent<C593130N8a, C582920Mmt> implements InterfaceC593150N8c, InterfaceC593360N8x {
    public static final /* synthetic */ Collection o;
    public FrameLayout e;
    public WebView f;
    public IECAnnieCardComponent g;
    public boolean h;
    public final Set<InterfaceC593240N8l> d = new LinkedHashSet();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(551));
    public final C593290N8q j = new IAccountService.ILoginOrLogoutListener() { // from class: X.0N8q
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "ECMTHybridPageAnnieComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (z) {
                this.a.LJIIIIZZ("login");
            }
        }
    };
    public final ASListenerS7S0100000_14 k = new ASListenerS7S0100000_14(this, 32);
    public final RunnableC593230N8k l = new Runnable() { // from class: X.0N8k
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIIIZ();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC593270N8o f9106m = new Runnable() { // from class: X.0N8o
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LJIIIZ();
        }
    };
    public final C593220N8j n = new IECAnnieCardCallback() { // from class: X.0N8j
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ba, code lost:
        
            ((com.google.android.material.appbar.AppBarLayout) r1).addOnOffsetChangedListener(new X.C593200N8h());
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onLoadSuccess(android.view.View r9) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C593220N8j.onLoadSuccess(android.view.View):void");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback
        public final void onPrepareTemplateEnd(boolean z, String str) {
            IECAnnieCardCallback.DefaultImpls.onPrepareTemplateEnd(this, z, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECAnnieCardCallback
        public final void onLoadFail(View view, String str, String str2) {
            Iterator<InterfaceC593240N8l> it = this.LIZ.d.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
            ECMTHybridPageAnnieComponent eCMTHybridPageAnnieComponent = this.LIZ;
            eCMTHybridPageAnnieComponent.h = false;
            eCMTHybridPageAnnieComponent.LJIIIZ();
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.LIZ.l);
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(5);
        o = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(203, 0, MallPageState.VISIBILITY_CHANGED, false, "visibilityChanged"));
        arrayList.add(new C0O4K(204, 0, MallPageState.ON_REFRESH, false, "onRefresh"));
        arrayList.add(new C0O4K(205, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return o;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "ECMTHybridPageAnnieComponent";
    }

    @Override // X.InterfaceC593360N8x
    public final void onRefreshEnd() {
        LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ() {
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_removeCallbacks(frameLayout, this.f9106m);
        }
        EzMallMultiTab.INSTANCE.getClass();
        IMultiTabRefreshAbility iMultiTabRefreshAbilityLJFF = EzMallMultiTab.LJFF();
        if (iMultiTabRefreshAbilityLJFF != null) {
            iMultiTabRefreshAbilityLJFF.onFinishRefresh(((C593130N8a) getViewModel()).d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        String string;
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        if (LIZJ().getContext() != null && this.e != null) {
            WebView webView = this.f;
            Uri.Builder builderClearQuery = null;
            if (webView != null) {
                webView.setOnScrollChangeListener(null);
            }
            IECAnnieCardComponent iECAnnieCardComponent = this.g;
            if (iECAnnieCardComponent != null) {
                iECAnnieCardComponent.release();
            }
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            C593140N8b c593140N8b = ((C593130N8a) getViewModel()).a;
            Uri uri = Uri.parse(c593140N8b.LIZ);
            if (uri != null && (builderBuildUpon = uri.buildUpon()) != null) {
                builderClearQuery = builderBuildUpon.clearQuery();
            }
            for (Map.Entry<String, Object> entry : c593140N8b.LIZJ.entrySet()) {
                if (builderClearQuery != null) {
                    builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                }
            }
            if (builderClearQuery == null || (uriBuild = builderClearQuery.build()) == null || (string = uriBuild.toString()) == null) {
                string = "";
            }
            c593140N8b.LIZ = string;
            Map<String, Object> map = ((C593130N8a) getViewModel()).a.LIZIZ;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (!C01ZB.LIZ && !C01ZB.LIZIZ) {
                C2260831DUg.LIZ.getClass();
                C2260831DUg.LIZ();
                LJFF((IECBulletService) ECSdk.INSTANCE.getService(IECBulletService.class), map);
                return;
            }
            ECSdk.INSTANCE.getService(IECBulletService.class, new ALambdaS237S0300000_14(booleanRef, (Ref.BooleanRef) this, (ECMTHybridPageAnnieComponent) map, (Map<String, Object>) 52));
        }
    }

    @Override // X.InterfaceC593150N8c
    public final void CA(InterfaceC593240N8l callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d.add(callback);
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent instanceof FrameLayout) {
            frameLayout = (FrameLayout) parent;
        } else {
            frameLayout = null;
        }
        this.e = frameLayout;
        return frameLayout;
    }

    @Override // X.InterfaceC593150N8c
    public final void tB(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C593250N8m.LIZ(this.g, "ec.event.tabContextChanged", params);
    }

    @Override // X.InterfaceC593360N8x
    public final void LIZ(JSONObject jSONObject) {
        Iterator<InterfaceC593240N8l> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(jSONObject);
        }
    }

    public static WebView LJI(View view) {
        if (view instanceof WebView) {
            return (WebView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                WebView webViewLJI = LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (webViewLJI != null) {
                    return webViewLJI;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(String str) {
        if (!this.h) {
            ((C593130N8a) getViewModel()).h.setValue(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        C593250N8m.LIZ(this.g, "ec.event.tabStartRefresh", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("refreshType", str)));
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout, this.f9106m, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(IECBulletService iECBulletService, Map<String, Object> map) {
        IECAnnieCardComponent iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor;
        boolean z;
        if (C01ZB.LJ && !LiveOuterService.LLLLLLIL().LLF().LIZLLL()) {
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout == null) {
            return;
        }
        String str = ((C593130N8a) getViewModel()).a.LIZ;
        if (iECBulletService != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (((C593130N8a) getViewModel()).e == 2) {
                z = true;
            } else {
                z = false;
            }
            iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor = iECBulletService.createAnnieCardComponentAndRegisterCrashMonitor(context, frameLayout, str, z, map, this.n);
        } else {
            iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor = null;
        }
        this.g = iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor;
        if (iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor != null) {
            iECAnnieCardComponentCreateAnnieCardComponentAndRegisterCrashMonitor.registerMethod("ec.tabEndRefresh", new BaseStatelessMethod<Object, Object>(this) { // from class: X.0N8w
                public final InterfaceC593360N8x a;

                {
                    Intrinsics.checkNotNullParameter(this, "hybridPageJSBHandler");
                    this.a = this;
                }

                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final Object invoke(Object params, CallContext context2) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.a.onRefreshEnd();
                    return null;
                }
            });
        }
        IECAnnieCardComponent iECAnnieCardComponent = this.g;
        if (iECAnnieCardComponent != null) {
            iECAnnieCardComponent.registerMethod("ec.tab.performance", new BaseStatelessMethod<JSONObject, Object>(this) { // from class: X.0N8v
                public final InterfaceC593360N8x a;

                {
                    Intrinsics.checkNotNullParameter(this, "hybridPageJSBHandler");
                    this.a = this;
                }

                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final Object invoke(JSONObject jSONObject, CallContext context2) {
                    JSONObject params = jSONObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.a.LIZ(params);
                    return null;
                }
            });
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            TimonTransmit.android_view_View_postDelayed(frameLayout2, this.l, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        C593180N8f c593180N8f;
        RefreshType refreshType;
        C593180N8f c593180N8f2;
        Boolean bool;
        C593180N8f c593180N8f3;
        SourceType sourceType;
        String str;
        if (i == 201) {
            FragmentActivity activity = LIZJ().getActivity();
            if (activity != null) {
                EzMallMultiTab.INSTANCE.getClass();
                EzMallMultiTab.LIZ(InterfaceC593150N8c.class, this);
                IAccountService iAccountService = (IAccountService) this.i.getValue();
                if (iAccountService != null) {
                    iAccountService.addLoginOrLogoutListener(this.j);
                }
                ((C593130N8a) getViewModel()).h.observe(activity, new C508840Jqh(new ALambdaS898S0100000_14(this, 556)));
                return;
            }
            return;
        }
        if (i == 202) {
            LJII();
            return;
        }
        if (i == 203) {
            boolean z = c039g instanceof C593180N8f;
            if (z && (c593180N8f2 = (C593180N8f) c039g) != null && (bool = c593180N8f2.LJ) != null) {
                boolean zBooleanValue = bool.booleanValue();
                if (z && (c593180N8f3 = (C593180N8f) c039g) != null && (sourceType = c593180N8f3.LJFF) != null) {
                    C593250N8m.LIZ(this.g, "H5_visibilityChange", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("visible", Boolean.valueOf(zBooleanValue))));
                    int i2 = C592850N6y.LIZ[sourceType.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    str = "";
                                } else {
                                    str = "slide";
                                }
                            } else {
                                str = "top_tap";
                            }
                        } else {
                            str = "bottom_tap";
                        }
                    } else {
                        str = "app";
                    }
                    C593250N8m.LIZ(this.g, "ec.event.tabVisibilityChange", MapsKt__MapsKt.mapOf(TuplesKt.to("visible", Boolean.valueOf(zBooleanValue)), TuplesKt.to("source", str), TuplesKt.to("timestamp", Long.valueOf(System.currentTimeMillis())), TuplesKt.to("tabId", ((C593130N8a) getViewModel()).d)));
                    return;
                }
                return;
            }
            return;
        }
        if (i == 204) {
            if ((c039g instanceof C593180N8f) && (c593180N8f = (C593180N8f) c039g) != null && (refreshType = c593180N8f.LIZLLL) != null) {
                LJIIIIZZ(refreshType.getValue());
                return;
            }
            return;
        }
        if (i == 205) {
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_removeCallbacks(frameLayout, this.l);
            }
            FrameLayout frameLayout2 = this.e;
            if (frameLayout2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(frameLayout2, this.f9106m);
            }
            IECAnnieCardComponent iECAnnieCardComponent = this.g;
            if (iECAnnieCardComponent != null) {
                iECAnnieCardComponent.release();
            }
            this.e = null;
            WebView webView = this.f;
            if (webView != null) {
                webView.setOnScrollChangeListener(null);
            }
            this.f = null;
            IAccountService iAccountService2 = (IAccountService) this.i.getValue();
            if (iAccountService2 != null) {
                iAccountService2.removeLoginOrLogoutListener(this.j);
            }
        }
    }
}
