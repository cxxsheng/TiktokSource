package com.ss.android.ugc.aweme.commerce.sdk.ecomfollow;

import X.C047S;
import X.C08CP;
import X.C14B3;
import X.C14B5;
import X.C14B8;
import X.C14HE;
import X.C1690660tzJ;
import X.C1B2O;
import X.C554401z9;
import X.C556160Lkp;
import X.InterfaceC1992507kW;
import X.InterfaceC202383140s;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS177S0100000_40;
import Y.ASListenerS9S0000000_42;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class EcomFollowStoreFragment extends C1B2O implements InterfaceC202384140t, InterfaceC202383140s, LazyFragmentPagerAdapter.Laziable, ByteXGenericLifecycleObserver {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IECLiveHybridComponent f9059m;
    public InterfaceC202449143g n;
    public FeedSwipeRefreshLayout o;
    public FrameLayout p;
    public DmtStatusView q;
    public View r;
    public BottomSpace s;

    /* renamed from: t, reason: collision with root package name */
    public final int f9060t = C047S.LIZ(44);
    public final int u = C047S.LIZ(58);
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(241));
    public final C14B8 w = new IECLiveHybridCallback() { // from class: X.14B8
        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onFirstScreen(View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onInnerFallback(int i, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onPageStart(View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onRuntimeReady(View lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onTemplateLoaded(View view, boolean z) {
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onLoadSuccess(View lynxView) {
            Unit unit;
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            EcomFollowStoreFragment ecomFollowStoreFragment = this.a;
            ecomFollowStoreFragment.l = true;
            DmtStatusView dmtStatusView = ecomFollowStoreFragment.q;
            if (dmtStatusView != null) {
                dmtStatusView.reset(true);
            }
            EcomFollowStoreFragment ecomFollowStoreFragment2 = this.a;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.LynxView");
                Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("findViewByName", String.class), lynxView, new Object[]{"follow_shop_list"});
                ecomFollowStoreFragment2.getClass();
                if (recyclerView == null) {
                    unit = null;
                } else {
                    recyclerView.addOnScrollListener(new ASListenerS9S0000000_42(0));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ecomfollow.EcomFollowStoreFragment$liveLynxCallback$1", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onPageFinished(View view, String str) {
            IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final boolean onFallback(int i, String str) {
            return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onLoadFailed(View lynxView, String str) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, lynxView, str);
            DmtStatusView dmtStatusView = this.a.q;
            if (dmtStatusView != null) {
                dmtStatusView.showError(false);
            }
            this.a.l = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", (String) this.a.v.getValue());
            eventMapBuilderNewBuilder.appendParam("error_desc", str);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_follow_group_lynx_container_error_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment", "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment$liveLynxCallback$1", "onLoadFailed", "(Landroid/view/View;Ljava/lang/String;)V", "0");
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onTemplateLoaded(View view, boolean z, String str) {
            IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
            return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
        }

        @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
        public final void onReceivedError(View view, String str, String str2) {
            Intrinsics.checkNotNullParameter(view, "view");
            IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
            DmtStatusView dmtStatusView = this.a.q;
            if (dmtStatusView != null) {
                dmtStatusView.showError(false);
            }
            this.a.l = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("error_desc", str2);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "2");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_follow_group_lynx_container_error_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment", "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment$liveLynxCallback$1", "onReceivedError", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    };
    public final C14B3 x = new C14B5() { // from class: X.14B3
        @Override // X.C14B5
        public final void LIZ(C554401z9 params) {
            Intrinsics.checkNotNullParameter(params, "params");
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.LIZ.o;
            if (feedSwipeRefreshLayout != null) {
                feedSwipeRefreshLayout.setRefreshing(false);
            }
            EventBusWrapper.post(new C20222813xn());
        }
    };

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/ecomfollow/EcomFollowStoreFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EcomFollowStoreFragment";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC202383140s
    public final View I5() {
        return this.r;
    }

    @Override // X.InterfaceC202383140s
    public final View v8() {
        return this.p;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        BV(false);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        super.onResume();
        if (getUserVisibleHint()) {
            BV(true);
        }
    }

    public final int CV() {
        Integer numValueOf;
        View rootView;
        FrameLayout frameLayout = this.p;
        if (frameLayout != null && (rootView = frameLayout.getRootView()) != null) {
            numValueOf = Integer.valueOf(rootView.getHeight());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        return (numValueOf.intValue() - ScreenUtils.getStatusBarHeight()) - this.u;
    }

    public final void EV() {
        IECLiveHybridComponent iECLiveHybridComponentCreateLiveHybridComponent;
        if (getContext() != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06082d);
            Uri.Builder builderBuildUpon = Uri.parse((String) this.v.getValue()).buildUpon();
            FrameLayout frameLayout = this.p;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
            FrameLayout frameLayout2 = this.p;
            int statusBarHeight = this.f9060t;
            if (C14HE.LJIIJJI() < 1) {
                statusBarHeight += ScreenUtils.getStatusBarHeight();
            }
            FV(frameLayout2, statusBarHeight);
            IECLiveHybridComponent iECLiveHybridComponent = this.f9059m;
            if (iECLiveHybridComponent != null) {
                iECLiveHybridComponent.release();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("url", (String) this.v.getValue());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_follow_group_lynx_container_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment", "com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreFragment", "loadLynxContainer", "()V", "0");
            FrameLayout frameLayout3 = this.p;
            if (frameLayout3 != null) {
                IECBulletService iECBulletService = (IECBulletService) ECSdk.INSTANCE.getService(IECBulletService.class);
                if (iECBulletService != null) {
                    Context context = frameLayout3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    int iPx2dip = UIUtils.px2dip(getContext(), CV() - this.f9060t);
                    if (Intrinsics.areEqual(Uri.parse((String) this.v.getValue()).getQueryParameter("follow_tab_fullscreen"), ProfileManager.VERSION)) {
                        iPx2dip = UIUtils.px2dip(getContext(), CV());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("group_name", ""), JsonDslUtilKt.objto("group_type", ""))));
                    linkedHashMap.put("preferredHeight", Integer.valueOf(iPx2dip));
                    iECLiveHybridComponentCreateLiveHybridComponent = iECBulletService.createLiveHybridComponent(context, string, linkedHashMap, frameLayout3, this.w, true);
                } else {
                    iECLiveHybridComponentCreateLiveHybridComponent = null;
                }
                this.f9059m = iECLiveHybridComponentCreateLiveHybridComponent;
                if (iECLiveHybridComponentCreateLiveHybridComponent != null) {
                    final C14B3 c14b3 = this.x;
                    iECLiveHybridComponentCreateLiveHybridComponent.registerMethod("ecFollowGroupEvent", new BaseStatelessMethod<C554401z9, Object>(c14b3) { // from class: X.14B6
                        public final C14B5 a;

                        {
                            Intrinsics.checkNotNullParameter(c14b3, "stateChangedHandler");
                            this.a = c14b3;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final Object invoke(C554401z9 params, CallContext context2) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            this.a.LIZ(new C554401z9("endRefresh", 2));
                            return null;
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.n = interfaceC202449143g;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) throws JSONException {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        BV(false);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) throws JSONException {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        BV(true);
    }

    public final void BV(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        IECLiveHybridComponent iECLiveHybridComponent = this.f9059m;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("H5_visibilityChange", jSONObject);
        }
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) throws JSONException {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(true);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refresh", true);
        IECLiveHybridComponent iECLiveHybridComponent = this.f9059m;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("ecom.follow.beginRefresh", jSONObject);
            return false;
        }
        return false;
    }

    @Override // X.C1B2O
    public final void vV(long j) {
        StayTimeEvent stayTimeEvent = new StayTimeEvent();
        stayTimeEvent.LJJJJZ = String.valueOf(j);
        stayTimeEvent.LIZJ = "homepage_follow";
        stayTimeEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", InterfaceC1992507kW.LIZ);
        stayTimeEvent.post();
    }

    @Override // X.InterfaceC202383140s
    public final void K9(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.p;
            int statusBarHeight = this.f9060t;
            if (C14HE.LJIIJJI() < 1) {
                statusBarHeight += ScreenUtils.getStatusBarHeight();
            }
            FV(frameLayout, statusBarHeight - C047S.LIZ(30));
            return;
        }
        FrameLayout frameLayout2 = this.p;
        int statusBarHeight2 = this.f9060t;
        if (C14HE.LJIIJJI() < 1) {
            statusBarHeight2 += ScreenUtils.getStatusBarHeight();
        }
        FV(frameLayout2, statusBarHeight2);
    }

    public final void FV(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C14HE.LIZ(this.p, this.r, this.s, getActivity(), null);
        Context context = getContext();
        if (context != null) {
            this.q = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
            builder.LJFF("页面加载失败");
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.LIZ(ButtonStyle.BORDER, "重试", new ACListenerS42S0100000_4(this, 197));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setColorMode(1);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.q;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.q;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            DmtStatusView dmtStatusView3 = this.q;
            if (dmtStatusView3 != null) {
                dmtStatusView3.setForceDarkTheme(Boolean.TRUE);
            }
        }
        EV();
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS924S0100000_40(this, 43)), new AObjectS177S0100000_40(this, 36));
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0738, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FeedSwipeRefreshLayout) {
            feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            feedSwipeRefreshLayout = null;
        }
        this.o = feedSwipeRefreshLayout;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.LJI(false, C047S.LIZ(49), C047S.LIZ(113));
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.o;
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.14B4
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("refresh", true);
                    IECLiveHybridComponent iECLiveHybridComponent = this.a.f9059m;
                    if (iECLiveHybridComponent != null) {
                        iECLiveHybridComponent.sendJsEvent("ecom.follow.beginRefresh", jSONObject);
                    }
                }
            });
        }
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qbb);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00y_res_0x7f0aafb6);
        this.s = (BottomSpace) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bottom_space);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
