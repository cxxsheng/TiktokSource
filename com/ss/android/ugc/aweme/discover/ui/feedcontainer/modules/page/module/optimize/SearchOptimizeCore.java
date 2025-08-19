package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize;

import X.AbstractC898750Z7m;
import X.C0Z6C;
import X.C0Z84;
import X.C1181120gjT;
import X.C2295601EmZ;
import X.C894310Yvy;
import X.C898710Z7i;
import X.C898760Z7n;
import X.C898800Z7r;
import X.C898850Z7w;
import X.InterfaceC898660Z7d;
import X.InterfaceC898670Z7e;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.discover.absettings.SearchLocalTestToastSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchOptimizeBugFix;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicCardCheckSwitch;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeManager;
import com.ss.android.ugc.aweme.search.optimize.parallelRefresh.ParallelRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadBeforeRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadOptimize;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.PreloadForecastBeforeRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.SearchPreloadForecastOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import com.ss.ugc.android.cachalot.common.async.tasks.MainThreadCheckTask;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchOptimizeCore<CARD_DATA> implements C0Z6C, InterfaceC898670Z7e<CARD_DATA> {
    public InterfaceC898660Z7d<CARD_DATA> a;
    public SearchOptimizeManager.EventDispatcher b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(328));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 695));

    @Override // X.InterfaceC898670Z7e
    public final ExecutorService LIZ() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    @Override // X.InterfaceC898670Z7e
    public final void LIZJ() {
        C0Z84 c0z84T = LJI().T();
        if (c0z84T != null) {
            c0z84T.LIZ();
        }
    }

    public final InterfaceC898660Z7d<CARD_DATA> LJI() {
        InterfaceC898660Z7d<CARD_DATA> interfaceC898660Z7d = this.a;
        if (interfaceC898660Z7d != null) {
            return interfaceC898660Z7d;
        }
        Intrinsics.throwUninitializedPropertyAccessException("host");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII() {
        SearchOptimizeManager searchOptimizeManager;
        Map<String, Object> map = C894310Yvy.LIZ;
        SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ(LJI().getPageName());
        SearchOptimizeManager.EventDispatcher eventDispatcher = null;
        if (searchOptimizeConfigLIZ == null) {
            C1181120gjT.LIZJ("SearchOptimizeCore", "config == null", null);
            return;
        }
        FragmentActivity activity = LJI().getActivity();
        if (activity != null && !activity.isFinishing() && (searchOptimizeManager = ((C898850Z7w) ViewModelProviders.of(activity).get(C898850Z7w.class)).a) != null) {
            String pageName = LJI().getPageName();
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            ArrayList arrayList = new ArrayList();
            PreloadBeforeRefreshConfig preloadBeforeRefresh = searchOptimizeConfigLIZ.getPreloadBeforeRefresh();
            if (preloadBeforeRefresh != null) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.optimize.IOptimizeCore<kotlin.Any>");
                arrayList.add(new SearchPreloadOptimize(preloadBeforeRefresh, this));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("injectOptimize: SearchPreloadOptimize, ");
                sb.append(preloadBeforeRefresh);
                StringBuilderCache.release(sb);
            }
            PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh = searchOptimizeConfigLIZ.getPreloadForecastBeforeRefresh();
            if (preloadForecastBeforeRefresh != null) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.optimize.IOptimizeCore<kotlin.Any>");
                arrayList.add(new SearchPreloadForecastOptimize(preloadForecastBeforeRefresh, this));
            }
            final ParallelRefreshConfig parallelRefreshConfig = searchOptimizeConfigLIZ.getParallelRefreshConfig();
            if (parallelRefreshConfig != null) {
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.optimize.IOptimizeCore<kotlin.Any>");
                arrayList.add(new AbstractC898750Z7m<Object>(parallelRefreshConfig, this) { // from class: X.0Z7Z
                    public final ParallelRefreshConfig LIZIZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(parallelRefreshConfig, "config");
                        Intrinsics.checkNotNullParameter(this, "core");
                        this.LIZIZ = parallelRefreshConfig;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x0120 A[PHI: r10
                      0x0120: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:53:0x011d, B:40:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.AbstractC898750Z7m, X.InterfaceC898840Z7v
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJJJIL(java.lang.Object r25, X.C898760Z7n r26) {
                        /*
                            Method dump skipped, instructions count: 301
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0Z7Z.LJJJIL(java.lang.Object, X.0Z7n):void");
                    }
                });
            }
            eventDispatcher = new SearchOptimizeManager.EventDispatcher(pageName, arrayList);
            searchOptimizeManager.LIZ.put(pageName, new Object(pageName, this, eventDispatcher, arrayList) { // from class: X.0Z7l
                public final String LIZ;
                public final InterfaceC898670Z7e<?> LIZIZ;
                public final InterfaceC898840Z7v LIZJ;
                public final ArrayList<C0Z8B> LIZLLL;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C898740Z7l) {
                        return CheckNpe.checkEqual(((C898740Z7l) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("PreloadData:%s,%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(pageName, "pageName");
                    Intrinsics.checkNotNullParameter(this, "preloadPage");
                    Intrinsics.checkNotNullParameter(eventDispatcher, "trigger");
                    Intrinsics.checkNotNullParameter(arrayList, "abilityList");
                    this.LIZ = pageName;
                    this.LIZIZ = this;
                    this.LIZJ = eventDispatcher;
                    this.LIZLLL = arrayList;
                }
            });
        }
        this.b = eventDispatcher;
    }

    public final void LJIIIIZZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        SearchOptimizeManager.EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.LIZIZ(scene);
        }
    }

    @Override // X.InterfaceC898670Z7e
    public final int LJIILIIL(CARD_DATA card_data) {
        return LJI().LJIILIIL(card_data);
    }

    @Override // X.InterfaceC898670Z7e
    public final List<CARD_DATA> LJIJ(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return LJI().LJIJ(model);
    }

    @Override // X.InterfaceC898670Z7e
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return LJI().LJJIIJZLJL(model);
    }

    @Override // X.InterfaceC898670Z7e
    public final void LIZIZ(RecyclerView.ViewHolder holder) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (DynamicCardCheckSwitch.LIZ() && (adapter = LJI().getRecyclerView().getAdapter()) != null) {
            adapter.onViewRecycled(holder);
        }
        LJI().getRecyclerView().getRecycledViewPool().putRecycledView(holder);
    }

    public final void LJIIIZ(boolean z, C898760Z7n c898760Z7n) {
        SearchOptimizeManager.EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.LIZJ(z, c898760Z7n);
        }
    }

    @Override // X.InterfaceC898670Z7e
    public final void LJFF(int i, int i2) {
        LJI().getRecyclerView().getRecycledViewPool().setMaxRecycledViews(i, i2);
    }

    public final void LJIIJ(ResponseStatus responseStatus, C898710Z7i c898710Z7i) {
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
        SearchOptimizeManager.EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.LIZ(responseStatus, c898710Z7i);
        }
    }

    @Override // X.InterfaceC898670Z7e
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        return LJI().LJIJI(preloadCardConfig, map);
    }

    @Override // X.C0Z6C
    public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
        SearchOptimizeManager.EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.LJJJIL(model, c898760Z7n);
        }
    }

    @Override // X.InterfaceC898670Z7e
    public final void LJIL(String schema, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJI().LJIL(schema, callback);
    }

    @Override // X.InterfaceC898670Z7e
    public final Object LJJIJIIJIL(int i, String schema, String rawData) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        return LJI().LJJIJIIJIL(i, schema, rawData);
    }

    @Override // X.InterfaceC898670Z7e
    public final C898800Z7r LJ(int i, IndividualBindConfig config, Trigger trigger) {
        C2295601EmZ c2295601EmZLJIIZILJ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C0Z84 c0z84T = LJI().T();
        if (c0z84T != null && (c2295601EmZLJIIZILJ = c0z84T.LJIIZILJ()) != null) {
            return c2295601EmZLJIIZILJ.LIZIZ(i, config, trigger);
        }
        return new C898800Z7r(false, "preloader is null.");
    }

    @Override // X.InterfaceC898670Z7e
    public final void LIZLLL(final Object obj, final Function1 function1, final Function1 function12, final boolean z) {
        Runnable runnable = new Runnable() { // from class: X.0Z7c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PreloadBeforeRefreshConfig preloadBeforeRefresh;
                PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh;
                PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh2;
                PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh3;
                PreloadBeforeRefreshConfig preloadBeforeRefresh2;
                PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh4;
                try {
                    if (this.a.LJI().LLILLIZIL()) {
                        int iLJIILIIL = this.a.LJI().LJIILIIL(obj);
                        TraceEvent.beginSection("PreloadView");
                        try {
                            final RecyclerView.ViewHolder recycledView = this.a.LJI().getRecyclerView().getRecycledViewPool().getRecycledView(iLJIILIIL);
                            if (recycledView == null) {
                                recycledView = this.a.LJI().getAdapter().LJLJLLL(iLJIILIIL, true);
                            }
                            if (recycledView.itemView.getParent() == null) {
                                if (C2291491Efw.LJ == null) {
                                    C2291491Efw.LJ = C704002iB.LIZ(recycledView, "mItemViewType");
                                }
                                Field field = C2291491Efw.LJ;
                                if (field != null) {
                                    field.set(recycledView, Integer.valueOf(iLJIILIIL));
                                }
                                final InterfaceC889970Yoy interfaceC889970YoyLJJII = this.a.LJI().LJJII(recycledView);
                                if (interfaceC889970YoyLJJII != null) {
                                    interfaceC889970YoyLJJII.LJIIJJI().j.LIZLLL = z;
                                    if (((Boolean) SearchOptimizeBugFix.LIZ.getValue()).booleanValue()) {
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJIILLIIL = true;
                                    }
                                    Map<String, Object> map = C894310Yvy.LIZ;
                                    SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ(this.a.LJI().getPageName());
                                    if (searchOptimizeConfigLIZ != null && (((preloadBeforeRefresh2 = searchOptimizeConfigLIZ.getPreloadBeforeRefresh()) != null && preloadBeforeRefresh2.getEnableSyncReuse()) || ((preloadForecastBeforeRefresh4 = searchOptimizeConfigLIZ.getPreloadForecastBeforeRefresh()) != null && preloadForecastBeforeRefresh4.getEnableSyncReuse()))) {
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJIJJLI = true;
                                    }
                                    boolean z2 = interfaceC889970YoyLJJII.LJIIJJI().j.LJJI;
                                    boolean z3 = interfaceC889970YoyLJJII.LJIIJJI().j.LJJIFFI;
                                    if (searchOptimizeConfigLIZ != null && (preloadForecastBeforeRefresh3 = searchOptimizeConfigLIZ.getPreloadForecastBeforeRefresh()) != null && preloadForecastBeforeRefresh3.getEnablePendingUiOp()) {
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJJI = true;
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJJIFFI = false;
                                        Lazy lazy = SearchLocalTestToastSettings.LIZ;
                                        SearchLocalTestToastSettings.LIZ(this.a.LJI().getActivity());
                                    }
                                    DynamicCardEngine dynamicCardEngineLJLILLLLZI = interfaceC889970YoyLJJII.LJLILLLLZI();
                                    final Function1 function13 = function1;
                                    final Function1 function14 = function12;
                                    dynamicCardEngineLJLILLLLZI.LJIILIIL(new IAnnieXLifeCycle() { // from class: X.0Ysg
                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingSetup(Map<String, Object> map2) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final String shouldRedirectImageUrl(String str) {
                                            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateReady(String str, boolean z4) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFail(Uri uri, Throwable e) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                                            interfaceC889970YoyLJJII.LJLILLLLZI().LJ(this);
                                            Function1<Throwable, Unit> function15 = function14;
                                            if (function15 != null) {
                                                function15.invoke(e);
                                            }
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                                            Function1<Throwable, Unit> function15 = function14;
                                            if (function15 != null) {
                                                if (str == null) {
                                                    str = "";
                                                }
                                                function15.invoke(new Exception(str));
                                            }
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                                            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                                            interfaceC889970YoyLJJII.LJLILLLLZI().LJ(this);
                                            Function1<RecyclerView.ViewHolder, Unit> function15 = function13;
                                            if (function15 != null) {
                                                function15.invoke(recycledView);
                                            }
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onModuleMethodInvoked(String str, String str2, int i) {
                                            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                                        }
                                    });
                                    this.a.LJI().m(recycledView, obj);
                                    if (searchOptimizeConfigLIZ != null && (preloadForecastBeforeRefresh2 = searchOptimizeConfigLIZ.getPreloadForecastBeforeRefresh()) != null && preloadForecastBeforeRefresh2.getEnablePendingUiOp()) {
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJJI = z2;
                                        interfaceC889970YoyLJJII.LJIIJJI().j.LJJIFFI = z3;
                                    }
                                } else {
                                    final InterfaceC892290Ysi interfaceC892290YsiK = this.a.LJI().k(recycledView);
                                    if (interfaceC892290YsiK != null) {
                                        interfaceC892290YsiK.LJIIJJI().j.LIZLLL = z;
                                        if (((Boolean) SearchOptimizeBugFix.LIZ.getValue()).booleanValue()) {
                                            interfaceC892290YsiK.LJIIJJI().j.LJIILLIIL = true;
                                        }
                                        Map<String, Object> map2 = C894310Yvy.LIZ;
                                        SearchOptimizeConfig searchOptimizeConfigLIZ2 = C894310Yvy.LIZ(this.a.LJI().getPageName());
                                        if (searchOptimizeConfigLIZ2 != null && (((preloadBeforeRefresh = searchOptimizeConfigLIZ2.getPreloadBeforeRefresh()) != null && preloadBeforeRefresh.getEnableSyncReuse()) || ((preloadForecastBeforeRefresh = searchOptimizeConfigLIZ2.getPreloadForecastBeforeRefresh()) != null && preloadForecastBeforeRefresh.getEnableSyncReuse()))) {
                                            interfaceC892290YsiK.LJIIJJI().j.LJIJJLI = true;
                                        }
                                        DynamicCardEngine dynamicCardEngineLJLILLLLZI2 = interfaceC892290YsiK.LJLILLLLZI();
                                        final Function1 function15 = function1;
                                        final Function1 function16 = function12;
                                        dynamicCardEngineLJLILLLLZI2.LJIILIIL(new IAnnieXLifeCycle() { // from class: X.0Ysh
                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onTimingSetup(Map<String, Object> map3) {
                                                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map3);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final String shouldRedirectImageUrl(String str) {
                                                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                                                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                                                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onTemplateReady(String str, boolean z4) {
                                                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z4);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                                                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onLoadFail(Uri uri, Throwable e) {
                                                Intrinsics.checkNotNullParameter(uri, "uri");
                                                Intrinsics.checkNotNullParameter(e, "e");
                                                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                                                interfaceC892290YsiK.LJLILLLLZI().LJ(this);
                                                Function1<Throwable, Unit> function17 = function16;
                                                if (function17 != null) {
                                                    function17.invoke(e);
                                                }
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                                                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                                                Function1<Throwable, Unit> function17 = function16;
                                                if (function17 != null) {
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    function17.invoke(new Exception(str));
                                                }
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                                                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                                                interfaceC892290YsiK.LJLILLLLZI().LJ(this);
                                                Function1<RecyclerView.ViewHolder, Unit> function17 = function15;
                                                if (function17 != null) {
                                                    function17.invoke(recycledView);
                                                }
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onModuleMethodInvoked(String str, String str2, int i) {
                                                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void onTimingUpdate(Map<String, Object> map3, Map<String, Long> map4, String str) {
                                                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map3, map4, str);
                                            }

                                            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                            public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                                            }
                                        });
                                        this.a.LJI().m(recycledView, obj);
                                    } else {
                                        this.a.LJI().m(recycledView, obj);
                                        Function1 function17 = function1;
                                        if (function17 != null) {
                                            function17.invoke(recycledView);
                                        }
                                    }
                                }
                                return;
                            }
                            throw new IllegalStateException("ViewHolder views must not be attached when created.");
                        } finally {
                            TraceEvent.endSection("PreloadView");
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.opt.SearchOptimizeCore$bindCard$$inlined$Runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    Function1 function18 = function12;
                    if (function18 != null) {
                        function18.invoke(e);
                    }
                }
            }
        };
        if (z) {
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ExecutorService) value).submit(new MainThreadCheckTask(new ALambdaS852S0100000_21(runnable, 696), null, 14));
            return;
        }
        runnable.run();
    }
}
