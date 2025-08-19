package com.ss.android.ugc.aweme.discover.lynx.delegate;

import X.AccessibilityManagerAccessibilityStateChangeListenerC1169200gQF;
import X.AccessibilityManagerTouchExplorationStateChangeListenerC1169210gQG;
import X.C010W;
import X.C0YD0;
import X.C0Z7H;
import X.C1166630gM6;
import X.C1166800gMN;
import X.C1167280gN9;
import X.C1167880gO7;
import X.C1167890gO8;
import X.C1168140gOX;
import X.C1168380gOv;
import X.C1168440gP1;
import X.C1168460gP3;
import X.C1168500gP7;
import X.C1168620gPJ;
import X.C1169060gQ1;
import X.C1169080gQ3;
import X.C1169100gQ5;
import X.C1169120gQ7;
import X.C1169140gQ9;
import X.C1169150gQA;
import X.C1169170gQC;
import X.C1169190gQE;
import X.C1169370gQW;
import X.C1169910gRO;
import X.C1170960gT5;
import X.C1178660gfV;
import X.C1181120gjT;
import X.C1IUN;
import X.C230400nz;
import X.C3266018j;
import X.C777000UTf;
import X.C876030YIc;
import X.C888910YnG;
import X.C889680YoV;
import X.C890080Yp9;
import X.C890900YqT;
import X.C899050Z8q;
import X.InterfaceC1169330gQS;
import X.InterfaceC889500YoD;
import X.ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8;
import Y.ACallableS121S0200000_26;
import Y.AObjectS164S0100000_26;
import Y.AObjectS505S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchAccessibilityStateSettings;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.lynx.abtest.EnableThreadStrategyExperiment;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.ui.NestedWebScrollView;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.helper.MiddlePageStatus;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferCommunicationExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchConfigExp;
import com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchTimeParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.ui.SearchContainerConfigProvider;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@Deprecated(message = "will be remove, use AnnieX")
/* loaded from: classes20.dex */
public abstract class SearchIntermediateBulletDelegate extends SearchBaseBulletDelegate {
    public final AObjectS164S0100000_26 H0;
    public final AObjectS164S0100000_26 L0;
    public final AccessibilityManagerAccessibilityStateChangeListenerC1169200gQF P0;
    public final CachalotContext Q;
    public NestedWebScrollView R;
    public final C890900YqT S;
    public final SearchIntermediateViewModel T;
    public final C1169120gQ7 U;
    public String V;
    public final AccessibilityManagerTouchExplorationStateChangeListenerC1169210gQG V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f9411X;

    /* renamed from: Y, reason: collision with root package name */
    public int f9412Y;
    public final AObjectS164S0100000_26 Z;
    public final String b1;
    public boolean g1;
    public final C1169140gQ9 p1;
    public Observer<BreakPointUpdate> u1;
    public ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8 v1;
    public int x1;

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final int LJJIJ() {
        return -1;
    }

    public void LL(Map<String, String> customRnGlobalProps, Map<String, String> customWebUserAgent) {
        Intrinsics.checkNotNullParameter(customRnGlobalProps, "customRnGlobalProps");
        Intrinsics.checkNotNullParameter(customWebUserAgent, "customWebUserAgent");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public String LJLZ() {
        return this.b1;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJIJ() {
        this.b = -1;
        this.S.LIZIZ();
        DynamicPatch dynamicPatch = this.v;
        if (dynamicPatch != null) {
            this.S.LIZIZ = new C0YD0(dynamicPatch);
            this.b = this.S.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final boolean LJIJJLI() {
        if (((Number) EnableThreadStrategyExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final int LJJIIZI() {
        View viewLJIIIIZZ = this.H;
        if (C010W.LIZ) {
            InterfaceC889500YoD interfaceC889500YoD = this.I;
            if (interfaceC889500YoD != null) {
                viewLJIIIIZZ = interfaceC889500YoD.LJIIIIZZ();
            } else {
                return -1;
            }
        }
        if (viewLJIIIIZZ != null) {
            return viewLJIIIIZZ.getHeight();
        }
        return -1;
    }

    public final float LJLLLL() {
        ILargeFontModeService iLargeFontModeServiceLIZ;
        ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ2 != null && iLargeFontModeServiceLIZ2.isLargeFontMode() && (iLargeFontModeServiceLIZ = LargeFontModeService.LIZ()) != null) {
            return iLargeFontModeServiceLIZ.getCurrentFontScale();
        }
        return 1.0f;
    }

    public void LJZI() {
        C1169060gQ1.LIZIZ("INTERMEDIATE_PAGE", new Type[]{SearchMixFeedList.class, SearchCommodityAggregateResponse.class});
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void onPause() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = this.T;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            return;
        }
        LLFFF();
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void onResume() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = this.T;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            return;
        }
        LLFF(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJLLLLLL() {
        /*
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r1 = r3.H
            boolean r0 = X.C010W.LIZ
            if (r0 == 0) goto Le
            X.0YoD r0 = r3.I
            if (r0 == 0) goto L1c
            android.view.View r1 = r0.LJIIIIZZ()
        Le:
            if (r1 == 0) goto L1c
            int r1 = r1.getHeight()
        L14:
            androidx.fragment.app.FragmentActivity r2 = r3.h
            float r0 = (float) r1
            int r0 = com.bytedance.common.utility.UIUtils.px2dip(r2, r0)
            return r0
        L1c:
            androidx.fragment.app.FragmentActivity r0 = r3.h
            int r1 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getStatusBarHeight()
            int r1 = r1 - r0
            androidx.fragment.app.FragmentActivity r0 = r3.h
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getNavigationBarHeight(r0)
            int r1 = r1 - r0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate.LJLLLLLL():int");
    }

    public final void LLFFF() {
        if (!TextUtils.equals("viewDisappear", this.V)) {
            this.V = "viewDisappear";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enterFrom", "search_transfer");
            LJJZZI("viewDisappear", jSONObject);
        }
        MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
        if (C1178660gfV.LIZ(C1168140gOX.LJIJJLI(this.h))) {
            C1178660gfV.LIZJ(MiddlePageStatus.DISAPPEAR);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.InterfaceC373400Edj
    public Map<String, Object> OD() {
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object objLJFF = this.Q.LJFF("lynx_data");
        Map<String, Object> mutableMap = null;
        if ((objLJFF instanceof JSONObject) && (jSONObject2 = (JSONObject) objLJFF) != null) {
            obj = jSONObject2.get("globalProps");
        } else {
            obj = null;
        }
        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("biz");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optJSONObject("gsDataObject") != null) {
                this.g1 = true;
                C1169120gQ7 c1169120gQ7 = this.U;
                if (c1169120gQ7 != null) {
                    c1169120gQ7.e = true;
                }
            }
            Map<String, Object> map = JsonExtKt.toMap(jSONObject);
            if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
                mutableMap.put("pageSafeHeight", Integer.valueOf(LJLLLLLL()));
            }
        }
        if (C1168140gOX.LJJIFFI(this.Q.LIZJ) && mutableMap != null) {
            mutableMap.put("appTheme", "light");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIntermediateBulletDelegate, send CustomGlobalProps: ");
        sb.append(mutableMap);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        return mutableMap;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public void onDestroy() {
        Object systemService;
        super.onDestroy();
        C1169120gQ7 c1169120gQ7 = this.U;
        AccessibilityManager accessibilityManager = null;
        if (c1169120gQ7 != null) {
            NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
            nextLiveData.removeObserver(c1169120gQ7);
            C1167280gN9 c1167280gN9 = C1167280gN9.LIZ;
            C1167280gN9.LIZLLL.removeObserver(c1169120gQ7);
            nextLiveData.setValue(null);
            c1167280gN9.reset();
            EventBusWrapper.unregister(c1169120gQ7);
            ((ArrayList) C1169150gQA.LIZ).remove(Long.valueOf(c1169120gQ7.d));
            Iterator it = ((ArrayList) c1169120gQ7.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC1169330gQS) it.next()).removeListener();
            }
        }
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null) {
            systemService = fragmentActivity.getSystemService("accessibility");
        } else {
            systemService = null;
        }
        if (systemService instanceof AccessibilityManager) {
            accessibilityManager = (AccessibilityManager) systemService;
        }
        if (SearchAccessibilityStateSettings.LIZ()) {
            if (accessibilityManager != null) {
                accessibilityManager.removeAccessibilityStateChangeListener(this.P0);
                accessibilityManager.removeTouchExplorationStateChangeListener(this.V0);
            }
        } else if (accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(this.V0);
        }
        if (SearchTransferFeedPrefetchConfigExp.INSTANCE.enable()) {
            C1169080gQ3 c1169080gQ3 = C1169080gQ3.LIZ;
            C1169080gQ3.LIZIZ.removeObserver(this.H0);
            c1169080gQ3.resetGold();
            C1169100gQ5.LIZ.removeObserver(this.L0);
            C1169100gQ5.LIZ();
        }
    }

    @Subscribe
    public final void onWebViewScrollToTop(C1169370gQW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        NestedWebScrollView nestedWebScrollView = this.R;
        if (nestedWebScrollView != null) {
            nestedWebScrollView.setTop(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C876030YIc.LIZ.LIZIZ(this.b);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.u1;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.u1 = null;
        super.onViewDetachedFromWindow(v);
    }

    public final void LJLLL(Configuration configuration) {
        ViewTreeObserver viewTreeObserver;
        if (C899050Z8q.LIZ && configuration != null && this.v1 == null) {
            RecyclerView recyclerView = this.H;
            if (recyclerView != null) {
                viewTreeObserver = recyclerView.getViewTreeObserver();
            } else {
                viewTreeObserver = null;
            }
            this.v1 = new ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8(this, viewTreeObserver, configuration);
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.v1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation != this.W || newConfig.screenWidthDp != this.f9411X || newConfig.screenHeightDp != this.f9412Y) {
            LJLLL(newConfig);
            this.W = newConfig.orientation;
            this.f9411X = newConfig.screenWidthDp;
            this.f9412Y = newConfig.screenHeightDp;
        }
    }

    @Subscribe
    public final void onSearchCardStatusEvent(C889680YoV event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C230400nz.LIZ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", event.LIZ);
            jSONObject.put("action", event.LIZIZ);
            jSONObject.put("source", event.LIZJ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, event.LIZLLL);
            LJJZZI("searchCardStatusChange", jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        C876030YIc.LIZ.LIZIZ(this.b);
        if (this.h != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            FragmentActivity fragmentActivity = this.h;
            if (!(fragmentActivity instanceof LifecycleOwner)) {
                fragmentActivity = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragmentActivity);
            breakPointConfig.setOrientation(3);
            C1169140gQ9 c1169140gQ9 = this.p1;
            duxWindowAdaptManager.getClass();
            this.u1 = DuxWindowAdaptManager.LIZ(breakPointConfig, c1169140gQ9);
        }
        super.onViewAttachedToWindow(v);
    }

    public final void LLFF(boolean z) {
        RecyclerView recyclerView;
        if (!TextUtils.equals("viewAppear", this.V)) {
            this.V = "viewAppear";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enterFrom", "search_transfer");
            LJJZZI("viewAppear", jSONObject);
        }
        if (C899050Z8q.LIZ && (recyclerView = this.H) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0gQ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Configuration configuration;
                    Resources resources;
                    SearchIntermediateBulletDelegate searchIntermediateBulletDelegate = this.a;
                    FragmentActivity fragmentActivity = searchIntermediateBulletDelegate.h;
                    if (fragmentActivity != null && (resources = fragmentActivity.getResources()) != null) {
                        configuration = resources.getConfiguration();
                    } else {
                        configuration = null;
                    }
                    searchIntermediateBulletDelegate.LJLLL(configuration);
                }
            });
        }
        MiddlePageStatus middlePageStatus = C1178660gfV.LIZ;
        if (C1178660gfV.LIZ(C1168140gOX.LJIJJLI(this.h))) {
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

    public void LJZ(IKitViewService iKitViewService) {
        FragmentActivity fragmentActivity;
        KitType kitType;
        FragmentActivity fragmentActivity2;
        FragmentActivity fragmentActivity3;
        FragmentActivity fragmentActivity4;
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this.h).a;
        KitType kitType2 = null;
        if (C1168140gOX.LJIIJJI(searchEnterParam)) {
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX) {
                if (C1167890gO8.LIZ) {
                    NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
                    C1167880gO7 value = nextLiveData.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update gs data: ");
                    sb.append(value);
                    C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
                    if (value == null) {
                        C1169120gQ7 c1169120gQ7 = this.U;
                        if (c1169120gQ7 != null && (fragmentActivity4 = c1169120gQ7.b) != null) {
                            nextLiveData.observe(fragmentActivity4, this.Z);
                        }
                    } else {
                        LJZL(value);
                    }
                }
                if (searchEnterParam != null) {
                    if (searchEnterParam.getCoinTouchPrefetch()) {
                        if (!C1169080gQ3.LIZ.notPrefetchCoinData()) {
                            NextLiveData<C1166800gMN> nextLiveData2 = C1169080gQ3.LIZIZ;
                            C1166800gMN value2 = nextLiveData2.getValue();
                            if (value2 == null) {
                                C1169120gQ7 c1169120gQ72 = this.U;
                                if (c1169120gQ72 != null && (fragmentActivity3 = c1169120gQ72.b) != null) {
                                    nextLiveData2.observe(fragmentActivity3, this.H0);
                                }
                            } else {
                                LLD(value2, null);
                            }
                        }
                        if (searchEnterParam != null) {
                            searchEnterParam.setCoinTouchPrefetch(false);
                        } else {
                            return;
                        }
                    }
                    if (searchEnterParam.getHotTouchPrefetch()) {
                        if (!C1169080gQ3.LIZ.notPrefetchHotData()) {
                            NextLiveData<C777000UTf> nextLiveData3 = C1169100gQ5.LIZ;
                            C777000UTf value3 = nextLiveData3.getValue();
                            if (value3 == null) {
                                C1169120gQ7 c1169120gQ73 = this.U;
                                if (c1169120gQ73 != null && (fragmentActivity2 = c1169120gQ73.b) != null) {
                                    nextLiveData3.observe(fragmentActivity2, this.L0);
                                }
                            } else {
                                LLF(value3, null);
                            }
                        }
                        if (searchEnterParam != null) {
                            searchEnterParam.setHotTouchPrefetch(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (!C1168140gOX.LJIILJJIL(searchEnterParam)) {
            return;
        }
        if (iKitViewService != null) {
            kitType2 = iKitViewService.getKitType();
        }
        if (kitType2 != KitType.LYNX || !C3266018j.LIZ) {
            return;
        }
        NextLiveData<C1167880gO7> nextLiveData4 = SearchAdvanceNetRequestPresenter.LIZ;
        C1167880gO7 value4 = nextLiveData4.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update gs data: ");
        sb2.append(value4);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb2));
        if (value4 == null) {
            C1169120gQ7 c1169120gQ74 = this.U;
            if (c1169120gQ74 == null || (fragmentActivity = c1169120gQ74.b) == null) {
                return;
            }
            nextLiveData4.observe(fragmentActivity, this.Z);
            return;
        }
        LJZL(value4);
    }

    public final void LJZL(C1167880gO7 c1167880gO7) {
        IKitViewService iKitViewService;
        String str;
        if (c1167880gO7 == null) {
            return;
        }
        if ((!SearchTransferCommunicationExperiment.LIZ() || !this.g1) && !C1168620gPJ.LIZ(this.h) && (iKitViewService = this.q) != null) {
            SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this.h).a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str2 = c1167880gO7.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("response", str2);
            linkedHashMap.put("code", Integer.valueOf(c1167880gO7.LIZ));
            if (c1167880gO7.LIZ == 1) {
                str = "success";
            } else {
                str = "fail";
            }
            linkedHashMap.put("msg", str);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("clickMagnifyingGlassTime", C1168500gP7.LIZIZ(searchEnterParam));
            linkedHashMap2.put("requestGSTime", String.valueOf(SearchAdvanceNetRequestPresenter.LIZIZ));
            linkedHashMap2.put("responseGSTime", String.valueOf(SearchAdvanceNetRequestPresenter.LJ));
            linkedHashMap2.put("postDataGSTime", String.valueOf(System.currentTimeMillis()));
            linkedHashMap2.put("placeholderUpdateTime", Long.valueOf(SearchAdvanceNetRequestPresenter.LJIIIZ));
            linkedHashMap.put("performance", linkedHashMap2);
            C1181120gjT.LIZLLL("SearchLog", "sendGuessDataToLynx");
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LJLZ(), linkedHashMap)));
        }
        Task.callInBackground(new ACallableS121S0200000_26(c1167880gO7, this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.ies.bullet.core.model.context.ContextProviderFactory LJIJJ(com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r9) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate.LJIJJ(com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper):com.bytedance.ies.bullet.core.model.context.ContextProviderFactory");
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final void LJLJJI(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null && this.a.getNeedMatchWidth()) {
            layoutParams.width = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        }
    }

    public final void LLF(C777000UTf c777000UTf, AnnieXLynxView annieXLynxView) {
        if (C1169080gQ3.LIZ.notPrefetchHotData()) {
            return;
        }
        C1169080gQ3.LJII(c777000UTf, this.L0, "bullet", this.q, null, 16);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        C1181120gjT.LIZJ("SearchLog", "SearchIntermediateBulletDelegate, onLoadFail", e);
        JatoSearchTool.LIZIZ(8);
    }

    public final void LLD(C1166800gMN c1166800gMN, AnnieXLynxView annieXLynxView) {
        C1169120gQ7 c1169120gQ7;
        FragmentActivity fragmentActivity;
        C1166630gM6 c1166630gM6;
        if (!C1169080gQ3.LIZ.notPrefetchCoinData() && (c1169120gQ7 = this.U) != null && (fragmentActivity = c1169120gQ7.b) != null && c1166800gMN != null && (c1166630gM6 = c1166800gMN.LIZIZ) != null) {
            C1169080gQ3.LJI(c1166630gM6, fragmentActivity, this.H0, "bullet", null, this.q, 16);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        ContainerIntermediateFragment containerIntermediateFragment;
        List<InterfaceC1169330gQS> list;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZLLL = System.currentTimeMillis();
        }
        IECSearchMiddleBusinessService.LIZ.getClass();
        IECSearchMiddleBusinessService iECSearchMiddleBusinessService = (IECSearchMiddleBusinessService) ServiceManagerExt.getOrNull(IECSearchMiddleBusinessService.class);
        if (iECSearchMiddleBusinessService != null) {
            iECSearchMiddleBusinessService.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIntermediateBulletDelegate, onLoadStart: uri = ");
        sb.append(uri);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        Object objLIZLLL = this.Q.LIZLLL(C0Z7H.class);
        if (objLIZLLL instanceof ContainerIntermediateFragment) {
            containerIntermediateFragment = (ContainerIntermediateFragment) objLIZLLL;
        } else {
            containerIntermediateFragment = null;
        }
        C1169120gQ7 c1169120gQ7 = this.U;
        if (c1169120gQ7 != null && (list = c1169120gQ7.f) != null) {
            ((ArrayList) list).add(new C1169170gQC(containerIntermediateFragment, this.a.getBulletContainerView()));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws JSONException {
        KitType kitType;
        String str;
        View viewRealView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        SearchIntermediateViewModel searchIntermediateViewModel = this.T;
        if (searchIntermediateViewModel != null) {
            searchIntermediateViewModel.Ll1(new AObjectS505S0100000_26(iKitViewService, 1));
        }
        KitType kitType2 = null;
        if (iKitViewService != null) {
            kitType2 = iKitViewService.getKitType();
        }
        if (kitType2 == KitType.WEB && iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNull(context);
            NestedWebScrollView nestedWebScrollView = new NestedWebScrollView(context);
            this.R = nestedWebScrollView;
            ViewParent parent = viewRealView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRealView);
                nestedWebScrollView.addView(viewRealView, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(nestedWebScrollView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        JSONObject jSONObject = new JSONObject();
        if (iKitViewService == null || (kitType = iKitViewService.getKitType()) == null) {
            kitType = KitType.UNKNOWN;
        }
        int i = C1169190gQE.LIZ[kitType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "web";
            } else {
                str = "rn";
            }
        } else {
            str = "lynx";
        }
        jSONObject.put("container_type", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_middle_show", jSONObject, "com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate", "com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate", "onKitViewCreate", "(Landroid/net/Uri;Lcom/bytedance/ies/bullet/service/base/IKitViewService;)V", "0");
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZJ = System.currentTimeMillis();
        }
        IECSearchMiddleBusinessService.LIZ.getClass();
        IECSearchMiddleBusinessService iECSearchMiddleBusinessService = (IECSearchMiddleBusinessService) ServiceManagerExt.getOrNull(IECSearchMiddleBusinessService.class);
        if (iECSearchMiddleBusinessService != null) {
            iECSearchMiddleBusinessService.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        KitType kitType;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIntermediateBulletDelegate, onLoadSuccess: kitView = ");
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        sb.append(kitType);
        sb.append(", uri = ");
        sb.append(uri);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        LJZ(iKitViewService);
        C1170960gT5.LIZLLL("intermediate", null);
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZ = System.currentTimeMillis();
        }
        C1168440gP1.LIZ();
        IECSearchMiddleBusinessService.LIZ.getClass();
        IECSearchMiddleBusinessService iECSearchMiddleBusinessService = (IECSearchMiddleBusinessService) ServiceManagerExt.getOrNull(IECSearchMiddleBusinessService.class);
        if (iECSearchMiddleBusinessService != null) {
            iECSearchMiddleBusinessService.LIZLLL();
        }
        IECSearchMiddleBusinessService iECSearchMiddleBusinessService2 = (IECSearchMiddleBusinessService) ServiceManagerExt.getOrNull(IECSearchMiddleBusinessService.class);
        if (iECSearchMiddleBusinessService2 != null) {
            iECSearchMiddleBusinessService2.end();
        }
        LJZI();
        Context context = this.Q.LIZJ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        C1169910gRO.LIZ((Activity) context).LIZJ(When.SEARCH_PAGE_BOOT_FINISH, null);
        JatoSearchTool.LIZIZ(8);
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        String scheme = uri.getScheme();
        if (scheme != null && (Intrinsics.areEqual(scheme, "https") || Intrinsics.areEqual(scheme, "http"))) {
            this.a.getLayoutParams().height = LJJIIZI();
            this.a.getLayoutParams().width = -1;
        }
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZIZ = System.currentTimeMillis();
        }
        IECSearchMiddleBusinessService.LIZ.getClass();
        IECSearchMiddleBusinessService iECSearchMiddleBusinessService = (IECSearchMiddleBusinessService) ServiceManagerExt.getOrNull(IECSearchMiddleBusinessService.class);
        if (iECSearchMiddleBusinessService != null) {
            iECSearchMiddleBusinessService.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0gQ9] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0gQG, android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0gQF, android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener] */
    public SearchIntermediateBulletDelegate(final RecyclerView recyclerView, InterfaceC889500YoD interfaceC889500YoD, BulletWrapperView itemView, CachalotContext cachalotContext) {
        AccessibilityManager accessibilityManager;
        NextLiveData<Integer> nextLiveDataYl1;
        super(recyclerView, interfaceC889500YoD, itemView, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.Q = cachalotContext;
        this.S = new C890900YqT();
        this.V = "";
        this.W = 1;
        this.f9411X = -1;
        this.f9412Y = -1;
        this.Z = new AObjectS164S0100000_26(this, 20);
        this.H0 = new AObjectS164S0100000_26(this, 18);
        this.L0 = new AObjectS164S0100000_26(this, 19);
        ?? r5 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.0gQF
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) throws JSONException {
                SearchIntermediateBulletDelegate searchIntermediateBulletDelegate = this.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isAccessibility", z ? 1 : 0);
                searchIntermediateBulletDelegate.LJJZZI("accessibilityStatusChange", jSONObject);
            }
        };
        this.P0 = r5;
        ?? r2 = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.0gQG
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) throws JSONException {
                SearchIntermediateBulletDelegate searchIntermediateBulletDelegate = this.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isAccessibility", z ? 1 : 0);
                searchIntermediateBulletDelegate.LJJZZI("accessibilityStatusChange", jSONObject);
            }
        };
        this.V0 = r2;
        this.b1 = "gsDataObject";
        this.p1 = new OnBreakPointChangeListener() { // from class: X.0gQ9
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Resources resources;
                Configuration configuration;
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                if (this.a.v1 == null) {
                    RecyclerView recyclerView2 = recyclerView;
                    ViewTreeObserver viewTreeObserver = null;
                    if (recyclerView2 != null) {
                        viewTreeObserver = recyclerView2.getViewTreeObserver();
                    }
                    FragmentActivity fragmentActivity = this.a.h;
                    if (fragmentActivity != null && (resources = fragmentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                        SearchIntermediateBulletDelegate searchIntermediateBulletDelegate = this.a;
                        searchIntermediateBulletDelegate.v1 = new ViewTreeObserverOnGlobalLayoutListenerC1169130gQ8(searchIntermediateBulletDelegate, viewTreeObserver, configuration);
                    }
                    if (viewTreeObserver != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.a.v1);
                    }
                }
            }
        };
        FragmentActivity fragmentActivity = this.h;
        if (fragmentActivity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
            this.T = searchIntermediateViewModelLIZIZ;
            this.U = new C1169120gQ7(itemView, this.h);
            C1IUN.LIZJ.LLLLZI().registerCoinTaskRequestCallback(new ALambdaS910S0100000_26(this, 59), this.h);
            if (SearchTools.LJIIZILJ()) {
                if (searchIntermediateViewModelLIZIZ != null && (nextLiveDataYl1 = searchIntermediateViewModelLIZIZ.yl1()) != null) {
                    FragmentActivity fragmentActivity2 = this.h;
                    Intrinsics.checkNotNull(fragmentActivity2);
                    nextLiveDataYl1.observe(fragmentActivity2, new AObjectS164S0100000_26(this, 16));
                }
            } else {
                Lazy lazy = SearchTools.LIZ;
                SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0gQB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NextLiveData<Integer> nextLiveDataYl12;
                        SearchIntermediateViewModel searchIntermediateViewModel = this.a.T;
                        if (searchIntermediateViewModel != null && (nextLiveDataYl12 = searchIntermediateViewModel.yl1()) != null) {
                            FragmentActivity fragmentActivity3 = this.a.h;
                            Intrinsics.checkNotNull(fragmentActivity3);
                            nextLiveDataYl12.observe(fragmentActivity3, new AObjectS164S0100000_26(this.a, 17));
                        }
                    }
                });
            }
            Object systemService = this.h.getSystemService("accessibility");
            if (systemService instanceof AccessibilityManager) {
                accessibilityManager = (AccessibilityManager) systemService;
            } else {
                accessibilityManager = 0;
            }
            if (SearchAccessibilityStateSettings.LIZ()) {
                if (accessibilityManager != 0) {
                    accessibilityManager.addAccessibilityStateChangeListener(r5);
                    accessibilityManager.addTouchExplorationStateChangeListener(r2);
                }
                SearchContainerConfigProvider searchContainerConfigProviderLIZIZ = C888910YnG.LIZIZ(this.h);
                FragmentActivity context = this.h;
                searchContainerConfigProviderLIZIZ.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                searchContainerConfigProviderLIZIZ.a.LIZIZ(context);
                this.f9407J = null;
                this.W = this.h.getResources().getConfiguration().orientation;
            } else {
                if (accessibilityManager != 0) {
                    accessibilityManager.addTouchExplorationStateChangeListener(r2);
                }
                SearchContainerConfigProvider searchContainerConfigProviderLIZIZ2 = C888910YnG.LIZIZ(this.h);
                FragmentActivity context2 = this.h;
                searchContainerConfigProviderLIZIZ2.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                searchContainerConfigProviderLIZIZ2.a.LIZIZ(context2);
                this.f9407J = null;
                this.W = this.h.getResources().getConfiguration().orientation;
            }
        }
        this.x1 = -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBaseBulletDelegate, com.ss.android.ugc.aweme.discover.lynx.delegate.DefaultBulletContainer
    public final boolean LJIILLIIL(DynamicPatch dynamicPatch, Integer num, LogPbBean logPbBean, boolean z, int i, C890080Yp9 c890080Yp9) {
        SearchTimeParam searchTimeParamWl1;
        SearchIntermediateViewModel searchIntermediateViewModel = this.T;
        if (searchIntermediateViewModel != null && (searchTimeParamWl1 = searchIntermediateViewModel.wl1()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - searchTimeParamWl1.getClickMagnifyingGlassTime();
            LynxCardLoadDurationHelper lynxCardLoadDurationHelperLJLJLLL = LJLJLLL();
            Long value = Long.valueOf(jCurrentTimeMillis);
            lynxCardLoadDurationHelperLJLJLLL.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                JSONObject jSONObject = lynxCardLoadDurationHelperLJLJLLL.LJIIIIZZ;
                jSONObject.put("duration_before_bind", value);
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.mob.lyn10", "seexd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return super.LJIILLIIL(dynamicPatch, num, logPbBean, z, i, c890080Yp9);
    }
}
