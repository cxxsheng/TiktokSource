package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.AccessibilityManagerAccessibilityStateChangeListenerC1169440gQd;
import X.AccessibilityManagerTouchExplorationStateChangeListenerC1169450gQe;
import X.C0YHO;
import X.C0YHP;
import X.C1167280gN9;
import X.C1168500gP7;
import X.C1169150gQA;
import X.C1169230gQI;
import X.C1169240gQJ;
import X.C1169400gQZ;
import X.C1169410gQa;
import X.C1169460gQf;
import X.C1169490gQi;
import X.C1169500gQj;
import X.C1178660gfV;
import X.C1IUN;
import X.C230400nz;
import X.C889680YoV;
import X.C893960YvP;
import X.C899050Z8q;
import X.InterfaceC889820Yoj;
import X.InterfaceC893640Yut;
import X.ViewTreeObserverOnGlobalLayoutListenerC1169390gQY;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchAccessibilityStateSettings;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.helper.MiddlePageStatus;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateLynxEventAbility;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchIntermediateLynxEventAbility extends AbstractC892640YtH {
    public AccessibilityManager h;
    public ViewTreeObserverOnGlobalLayoutListenerC1169390gQY i;
    public ViewGroup k;

    /* renamed from: t, reason: collision with root package name */
    public Observer<BreakPointUpdate> f12138t;
    public final C1169490gQi u;
    public final String c = "SearchIntermediateLynxEventAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 928));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 929));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 930));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 931));
    public int j = -1;
    public int l = 1;

    /* renamed from: m, reason: collision with root package name */
    public int f12137m = -1;
    public int n = -1;
    public final AccessibilityManagerAccessibilityStateChangeListenerC1169440gQd o = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.0gQd
        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public final void onAccessibilityStateChanged(boolean z) throws JSONException {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = this.LIZ.LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isAccessibility", z ? 1 : 0);
                interfaceC889820YojLJIIJ.sendEvent("accessibilityStatusChange", jSONObject);
            }
        }
    };
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1169450gQe p = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.0gQe
        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public final void onTouchExplorationStateChanged(boolean z) throws JSONException {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = this.LIZ.LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isAccessibility", z ? 1 : 0);
                interfaceC889820YojLJIIJ.sendEvent("accessibilityStatusChange", jSONObject);
            }
        }
    };
    public final C1169460gQf q = new InterfaceC893640Yut() { // from class: X.0gQf
        @Override // X.InterfaceC893640Yut
        public final void onShow() throws JSONException {
            this.a.LJIJ(false);
        }

        @Override // X.InterfaceC893640Yut
        public final void onHidden() throws JSONException {
            SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.a;
            searchIntermediateLynxEventAbility.getClass();
            MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
            if (C1178660gfV.LIZ((SearchEnterParam) searchIntermediateLynxEventAbility.f.getValue())) {
                C1178660gfV.LIZJ(MiddlePageStatus.DISAPPEAR);
            }
        }
    };
    public final C1169400gQZ r = new ByteXGenericLifecycleObserver() { // from class: X.0gQZ
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() throws JSONException {
            Integer value = ((SearchIntermediateViewModel) this.a.e.getValue()).yl1().getValue();
            if (value == null || value.intValue() != 0) {
                SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.a;
                searchIntermediateLynxEventAbility.getClass();
                MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
                if (C1178660gfV.LIZ((SearchEnterParam) searchIntermediateLynxEventAbility.f.getValue())) {
                    C1178660gfV.LIZJ(MiddlePageStatus.DISAPPEAR);
                }
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() throws JSONException {
            Integer value = ((SearchIntermediateViewModel) this.a.e.getValue()).yl1().getValue();
            if (value == null || value.intValue() != 0) {
                this.a.LJIJ(true);
            }
        }
    };
    public final C1169410gQa s = new OnBreakPointChangeListener() { // from class: X.0gQa
        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
        public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
            Resources resources;
            Configuration configuration;
            Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
            SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.a;
            if (searchIntermediateLynxEventAbility.i == null) {
                ViewGroup viewGroup = searchIntermediateLynxEventAbility.k;
                ViewTreeObserver viewTreeObserver = null;
                if (viewGroup != null) {
                    viewTreeObserver = viewGroup.getViewTreeObserver();
                }
                FragmentActivity fragmentActivityLJIILLIIL = this.a.LJIILLIIL();
                if (fragmentActivityLJIILLIIL != null && (resources = fragmentActivityLJIILLIIL.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                    SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility2 = this.a;
                    searchIntermediateLynxEventAbility2.i = new ViewTreeObserverOnGlobalLayoutListenerC1169390gQY(searchIntermediateLynxEventAbility2, viewTreeObserver, configuration);
                }
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.a.i);
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    public final FragmentActivity LJIILLIIL() {
        return (FragmentActivity) this.d.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gQd] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0gQe] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0gQf] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0gQZ] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0gQa] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0gQi] */
    public SearchIntermediateLynxEventAbility() {
        EventBusWrapper.register(this);
        this.u = new C0YHP() { // from class: X.0gQi
            @Override // X.C0YHP, android.content.ComponentCallbacks
            public final /* synthetic */ void onLowMemory() {
            }

            @Override // X.C0YHP, android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                int i = newConfig.orientation;
                SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.a;
                if (i != searchIntermediateLynxEventAbility.l || newConfig.screenWidthDp != searchIntermediateLynxEventAbility.f12137m || newConfig.screenHeightDp != searchIntermediateLynxEventAbility.n) {
                    this.a.LJIILL(newConfig);
                    SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility2 = this.a;
                    searchIntermediateLynxEventAbility2.l = newConfig.orientation;
                    searchIntermediateLynxEventAbility2.f12137m = newConfig.screenWidthDp;
                    searchIntermediateLynxEventAbility2.n = newConfig.screenHeightDp;
                }
            }
        };
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        Lifecycle lifecycle;
        DynamicDocument dynamicDocument;
        AccessibilityManager accessibilityManager;
        super.LJIILIIL();
        if (SearchAccessibilityStateSettings.LIZ() && (accessibilityManager = this.h) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this.o);
        }
        AccessibilityManager accessibilityManager2 = this.h;
        if (accessibilityManager2 != null) {
            accessibilityManager2.removeTouchExplorationStateChangeListener(this.p);
        }
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
            dynamicDocument.LIZJ().remove(this.q);
        }
        FragmentActivity fragmentActivityLJIILLIIL = LJIILLIIL();
        if (fragmentActivityLJIILLIIL != null && (lifecycle = fragmentActivityLJIILLIIL.getLifecycle()) != null) {
            lifecycle.removeObserver(this.r);
        }
        C0YHO.d.LIZJ(this.u);
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJIIIZ(AnnieXLynxView annieXLynxView) {
        C1169230gQI c1169230gQILIZIZ;
        C1169240gQJ c1169240gQJ = (C1169240gQJ) this.g.getValue();
        if (c1169240gQJ != null && (c1169230gQILIZIZ = c1169240gQJ.LIZIZ()) != null) {
            c1169230gQILIZIZ.LJIILLIIL(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.f12138t;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.f12138t = null;
    }

    public final void LJIILL(Configuration configuration) {
        ViewTreeObserver viewTreeObserver;
        if (C899050Z8q.LIZ && configuration != null && this.i == null) {
            ViewGroup viewGroup = this.k;
            if (viewGroup != null) {
                viewTreeObserver = viewGroup.getViewTreeObserver();
            } else {
                viewTreeObserver = null;
            }
            this.i = new ViewTreeObserverOnGlobalLayoutListenerC1169390gQY(this, viewTreeObserver, configuration);
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.i);
            }
        }
    }

    public final void LJIJ(boolean z) throws JSONException {
        ViewGroup viewGroup;
        if (C899050Z8q.LIZ && (viewGroup = this.k) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0gQc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Configuration configuration;
                    Context context;
                    Resources resources;
                    SearchIntermediateLynxEventAbility searchIntermediateLynxEventAbility = this.a;
                    DynamicCardContext dynamicCardContextLJIIJJI = searchIntermediateLynxEventAbility.LJIIJJI();
                    if (dynamicCardContextLJIIJJI != null && (context = dynamicCardContextLJIIJJI.a) != null && (resources = context.getResources()) != null) {
                        configuration = resources.getConfiguration();
                    } else {
                        configuration = null;
                    }
                    searchIntermediateLynxEventAbility.LJIILL(configuration);
                }
            });
        }
        MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
        if (C1178660gfV.LIZ((SearchEnterParam) this.f.getValue())) {
            if (z) {
                C1178660gfV.LIZJ(MiddlePageStatus.RESUME);
                return;
            } else {
                C1178660gfV.LIZJ(MiddlePageStatus.APPEAR);
                return;
            }
        }
        String str = C1169150gQA.LIZIZ;
        if (str == null) {
            return;
        }
        C1169150gQA.LIZ(str, true);
    }

    @Subscribe
    public final void onSearchCardStatusEvent(C889680YoV event) throws JSONException {
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C230400nz.LIZ && (interfaceC889820YojLJIIJ = LJIIJ()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", event.LIZ);
            jSONObject.put("action", event.LIZIZ);
            jSONObject.put("source", event.LIZJ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, event.LIZLLL);
            interfaceC889820YojLJIIJ.sendEvent("searchCardStatusChange", jSONObject);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        FragmentActivity fragmentActivityLJIILLIIL = LJIILLIIL();
        if (fragmentActivityLJIILLIIL != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragmentActivityLJIILLIIL);
            breakPointConfig.setOrientation(3);
            C1169410gQa c1169410gQa = this.s;
            duxWindowAdaptManager.getClass();
            this.f12138t = DuxWindowAdaptManager.LIZ(breakPointConfig, c1169410gQa);
        }
    }

    @Subscribe
    public final void onSearchTransferPerformanceNativeEvent(C1169500gQj event) {
        String strOptString;
        String sessionId;
        C1169240gQJ c1169240gQJ;
        long j;
        AnnieXLynxModel annieXLynxModel;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObjectOptJSONObject = event.LIZ.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("containerID")) == null) {
            strOptString = "";
        }
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        } else {
            sessionId = null;
        }
        if (Intrinsics.areEqual(sessionId, strOptString) && (c1169240gQJ = (C1169240gQJ) this.g.getValue()) != null) {
            C1169230gQI c1169230gQILIZIZ = c1169240gQJ.LIZIZ();
            if (C1168500gP7.LJFF((SearchEnterParam) this.f.getValue())) {
                j = SearchAdvanceNetRequestPresenter.LJI;
            } else {
                j = SearchAdvanceNetRequestPresenter.LJFF;
            }
            c1169230gQILIZIZ.LIZLLL(Long.valueOf(j));
            c1169240gQJ.LIZIZ().LJI(Long.valueOf(SearchAdvanceNetRequestPresenter.LIZIZ));
            c1169240gQJ.LIZIZ().LJII(Long.valueOf(SearchAdvanceNetRequestPresenter.LJ));
            c1169240gQJ.LIZIZ().LJIIL(Long.valueOf(C1167280gN9.LIZIZ));
            c1169240gQJ.LIZIZ().LJIILIIL(Long.valueOf(C1167280gN9.LIZJ));
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                interfaceC889820YojLJIIJ.sendEvent("search_transfer_native", c1169240gQJ.LIZ());
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        ViewGroup viewGroup;
        DynamicDocument dynamicDocument;
        AccessibilityManager accessibilityManager;
        DynamicDocument dynamicDocument2;
        FragmentActivity fragmentActivityLJIILLIIL = LJIILLIIL();
        if (fragmentActivityLJIILLIIL != null) {
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            AccessibilityManager accessibilityManager2 = null;
            if (dynamicCardContextLJIIJJI != null && (dynamicDocument2 = dynamicCardContextLJIIJJI.c) != null) {
                viewGroup = (ViewGroup) dynamicDocument2.LIZ("parentView");
            } else {
                viewGroup = null;
            }
            this.k = viewGroup;
            C1IUN.LIZJ.LLLLZI().registerCoinTaskRequestCallback(new ALambdaS910S0100000_26(this, 538), fragmentActivityLJIILLIIL);
            Object systemService = fragmentActivityLJIILLIIL.getSystemService("accessibility");
            if (systemService instanceof AccessibilityManager) {
                accessibilityManager2 = (AccessibilityManager) systemService;
            }
            this.h = accessibilityManager2;
            if (SearchAccessibilityStateSettings.LIZ() && (accessibilityManager = this.h) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(this.o);
            }
            AccessibilityManager accessibilityManager3 = this.h;
            if (accessibilityManager3 != null) {
                accessibilityManager3.addTouchExplorationStateChangeListener(this.p);
            }
            DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
            if (dynamicCardContextLJIIJJI2 != null && (dynamicDocument = dynamicCardContextLJIIJJI2.c) != null) {
                dynamicDocument.LIZLLL(this.q);
            }
            fragmentActivityLJIILLIIL.getLifecycle().addObserver(this.r);
            C0YHO.d.LIZ(this.u);
            this.l = fragmentActivityLJIILLIIL.getResources().getConfiguration().orientation;
        }
    }
}
