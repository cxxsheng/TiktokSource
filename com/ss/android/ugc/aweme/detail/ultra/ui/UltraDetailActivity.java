package com.ss.android.ugc.aweme.detail.ultra.ui;

import X.AbstractC1979207iN;
import X.AbstractC551380Ld7;
import X.AnonymousClass1463;
import X.C0LNI;
import X.C0LOB;
import X.C0XIN;
import X.C1220930hlg;
import X.C1296640jjn;
import X.C1301940jsL;
import X.C1303230juQ;
import X.C20123413hl;
import X.C21634619ev;
import X.C454070HkY;
import X.C546350LOc;
import X.C549580LaD;
import X.C551160Lcl;
import X.C551250Lcu;
import X.C551480LdH;
import X.C553670Lgo;
import X.InterfaceC1017790cU2;
import X.InterfaceC1263580isT;
import X.InterfaceC1296730jjw;
import X.InterfaceC207641166y;
import X.InterfaceC21599019Yb;
import X.InterfaceC551340Ld3;
import X.InterfaceC714370RtQ;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.anim.exit.ExitAnimComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.fps.ActivityFinishFpsReporter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class UltraDetailActivity extends AmeSSActivity implements C0LNI, InterfaceC207641166y, InterfaceC21599019Yb, InterfaceC1263580isT, C0XIN, AnonymousClass1463 {
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 225));
    public final Lazy c = IMExtKt.LJIIIZ(new ALambdaS844S0100000_13(this, 226));
    public final C21634619ev d = new C21634619ev();
    public final Lazy e = IMExtKt.LJIIIZ(AFLambdaS326S0000000_28.get$arr$(259));

    @Override // X.AnonymousClass1463
    public final FrameLayout C0() {
        return null;
    }

    @Override // X.AnonymousClass1463
    public final void LLLLIILL(FeedParam feedParam) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean enableUIRefreshMonitor() {
        return true;
    }

    @Override // X.AnonymousClass1463
    public final FrameLayout u1() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
    }

    @Override // X.InterfaceC207641166y
    public final Aweme LJJLIIIJJI() {
        return Y3().Iw().LJIJJ();
    }

    @Override // X.AnonymousClass1463
    public final AbstractC1979207iN LLIFFJFJJ() {
        return Y3().R90();
    }

    @Override // X.InterfaceC207641166y
    public final boolean LLZZZIL() {
        return Y3().Iw().LJJIFFI();
    }

    public final UltraDetailFeedContextImpl Y3() {
        return (UltraDetailFeedContextImpl) this.b.getValue();
    }

    public final C1296640jjn Z3() {
        return (C1296640jjn) this.c.getValue();
    }

    public final Resources a4() {
        Resources resources = super.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    public final Resources.Theme c4() {
        Resources.Theme theme = super.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
        return theme;
    }

    @Override // X.InterfaceC207641166y
    public final String getEnterFrom() {
        return C549580LaD.LIZ(Y3());
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        return Z3().getInflater();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (Y3().onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // X.InterfaceC1263580isT
    public final Map<String, String> getExtraInfo() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", C549580LaD.LIZ(Y3())));
    }

    @Override // X.C0LNI
    public final InterfaceC1296730jjw getHelper() {
        return ((ViewPagerFragmentComponent) Y3().XR0(Reflection.getOrCreateKotlinClass(ViewPagerFragmentComponent.class))).c;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        IFeedViewHolder iFeedViewHolderLJIL = Y3().Iw().LJIL();
        if (iFeedViewHolderLJIL != null) {
            iFeedViewHolderLJIL.onUserLeaveHint();
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        if (!this.a) {
            AssetManager assets = super.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            return assets;
        }
        AssetManager assetManagerLIZIZ = C1220930hlg.LIZIZ(Z3().b);
        if (assetManagerLIZIZ == null) {
            AssetManager assets2 = super.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets2, "getAssets(...)");
            return assets2;
        }
        return assetManagerLIZIZ;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (!this.a) {
            Resources resources = super.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return resources;
        }
        Resources resourcesLIZLLL = C1220930hlg.LIZLLL(Z3().b);
        if (resourcesLIZLLL == null) {
            Resources resources2 = super.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            return resources2;
        }
        return resourcesLIZLLL;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        if (!this.a) {
            Resources.Theme theme = super.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
            return theme;
        }
        Resources.Theme themeLJ = C1220930hlg.LJ(Z3().b);
        if (themeLJ == null) {
            Resources.Theme theme2 = super.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme2, "getTheme(...)");
            return theme2;
        }
        return themeLJ;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ul.ui.UltraDetailActivity", "com_ss_android_ugc_aweme_detail_ultra_ui_UltraDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.de.ul.ui.UltraDetailActivity", "com_ss_android_ugc_aweme_detail_ultra_ui_UltraDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        ActivityFinishFpsReporter.LIZ(this, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_event_type", C549580LaD.LIZ(Y3()))));
        if (((Boolean) ((AbstractC551380Ld7) Y3().XR0(Reflection.getOrCreateKotlinClass(ExitAnimComponent.class))).c.getValue()).booleanValue()) {
            super.finish();
            Y3().finish();
        } else {
            ((AbstractC551380Ld7) Y3().XR0(Reflection.getOrCreateKotlinClass(ExitAnimComponent.class))).LJIJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        UltraDetailFeedContextImpl ultraDetailFeedContextImplY3 = Y3();
        Function1<InterfaceC551340Ld3, Unit> function1 = ultraDetailFeedContextImplY3.c.LJII;
        ultraDetailFeedContextImplY3.Iw().LJIJJ();
        function1.invoke(new InterfaceC551340Ld3() { // from class: X.0LdM
        });
        for (C0LOB c0lob : ultraDetailFeedContextImplY3.getComponents()) {
            if (c0lob.LJIILJJIL()) {
                EventBusWrapper.unregister(c0lob);
            }
        }
        ((Map) ultraDetailFeedContextImplY3.b.a.getValue()).clear();
        C551480LdH.LIZLLL(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Y3().onSaveInstanceState(outState);
    }

    @Override // X.InterfaceC21599019Yb
    public final boolean preloadView(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return Z3().preloadView(action);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void addLayoutInflaterFactory(C1301940jsL builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.addLayoutInflaterFactory(builder);
        if (MeasureOnceOpt.LIZ() == 3 || MeasureOnceOpt.LIZ() == 4) {
            builder.LIZ(new C1303230juQ());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((List) this.e.getValue()).contains(listener)) {
            ((List) this.e.getValue()).add(listener);
        }
    }

    @Override // android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        if (!this.a) {
            return;
        }
        C1220930hlg.LJIIIZ(Z3().b);
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.e.getValue()).remove(listener);
    }

    public final boolean X3(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Y3().dispatchTouchEvent(ev);
        C21634619ev c21634619ev = this.d;
        if (c21634619ev.LIZ) {
            if (c21634619ev.LIZ(ev)) {
                return true;
            }
            super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.ui.UltraDetailActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_detail_ultra_ui_UltraDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Y3().onConfigurationChanged(newConfig);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!this.a) {
            return super.getSystemService(name);
        }
        C1296640jjn c1296640jjnZ3 = Z3();
        c1296640jjnZ3.getClass();
        if (c1296640jjnZ3.a != null && Intrinsics.areEqual("layout_inflater", name) && !c1296640jjnZ3.LJIILL().getActivity().isFinishing() && C1220930hlg.LJI(c1296640jjnZ3.b)) {
            if (c1296640jjnZ3.LJIILL().getActivity().getBaseContext() != null) {
                C1220930hlg c1220930hlg = c1296640jjnZ3.b;
                if (c1220930hlg != null && (layoutInflaterLIZJ = c1220930hlg.LIZJ(c1296640jjnZ3.LJIILL().getActivity(), "detail")) != null) {
                    return layoutInflaterLIZJ;
                }
            } else {
                "System services not available to Activities before onCreate()".toString();
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(name);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            Y3().onWindowFocusChanged(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        Y3().onWindowFocusChanged(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = UltraDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (bundle != null) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            intent.putExtra("is_detail_rebuild", true);
            String key = bundle.getString("rebuild_uuid", "");
            Intrinsics.checkNotNull(key);
            Intrinsics.checkNotNullParameter(key, "key");
            Map<String, Pair<NavigationParams, Function2<C551160Lcl, NavigationParams, Unit>>> map = C551250Lcu.LIZ;
            Pair pair = null;
            if (!map.isEmpty() && (pair = (Pair) ((LinkedHashMap) map).get(key)) != null) {
                map.remove(key);
            } else {
                String stringExtra = intent.getStringExtra("ultra_scene");
                if (stringExtra == null) {
                    stringExtra = "none";
                }
                C553670Lgo.LIZ(stringExtra, "error_restore_param");
            }
            Serializable serializable = bundle.getSerializable("cover_model_url");
            if ((serializable instanceof UrlModel) && serializable != null) {
                intent.putExtra("cover_model_url", serializable);
            }
            Serializable serializable2 = bundle.getSerializable("cover_model_url");
            if ((serializable2 instanceof UrlModel) && serializable2 != null) {
                intent.putExtra("cover_model_url", serializable2);
            }
            intent.putExtra("cover_model_url_width", bundle.getFloat("cover_model_url_width", 0.0f));
            intent.putExtra("cover_model_url_height", bundle.getFloat("cover_model_url_height", 0.0f));
            intent.putExtra("cover_aid", bundle.getString("cover_aid"));
            if (pair != null) {
                intent.putExtra("ezparam-page-kay", new UltraDetailFeedContextImpl((NavigationParams) pair.getFirst(), (Function2) pair.getSecond()).f9335m);
            }
        }
        Y3().LJIJJLI(this);
        this.a = true;
        super.onCreate(bundle);
        C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b51, this);
        C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), C549580LaD.LIZ(Y3()), "activity_xml_has_cache");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, c546350LOcLIZIZ.LIZ);
        this.d.LIZIZ(this, "detail");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        if (r2.LJIL().ll1("page_profile") != false) goto L22;
     */
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r10, android.view.KeyEvent r11) {
        /*
            r9 = this;
            long r3 = com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet.getInteractionEventType(r10)
            boolean r0 = X.C1261570ipE.LIZIZ()
            if (r0 == 0) goto L22
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            boolean r0 = X.C1261510ip8.LIZ
            if (r0 == 0) goto L22
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.Class<com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity> r0 = com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity.class
            java.lang.String r7 = r0.getName()
            r8 = 0
            X.C1261570ipE.LJ(r3, r5, r7, r8)
        L22:
            kotlin.Lazy r0 = r9.e
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r2 = r0.iterator()
        L2e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0RtQ r0 = (X.InterfaceC714370RtQ) r0
            boolean r0 = r0.onKeyDown(r10, r11)
            if (r0 == 0) goto L2e
        L41:
            r3 = 1
            if (r1 != 0) goto L6d
            r0 = 4
            if (r10 != r0) goto L70
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl r1 = r9.Y3()
            java.lang.Class<com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent> r0 = com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.0LOB r2 = r1.XR0(r0)
            com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent r2 = (com.ss.android.ugc.aweme.detail.ultra.component.arch.ViewPagerFragmentComponent) r2
            X.19h2 r0 = r2.LJIL()
            java.lang.String r1 = "page_profile"
            boolean r0 = r0.isCurrentPager(r1)
            if (r0 == 0) goto L70
            X.19h2 r0 = r2.LJIL()
            boolean r0 = r0.ll1(r1)
            if (r0 == 0) goto L70
        L6d:
            return r3
        L6e:
            r1 = 0
            goto L41
        L70:
            boolean r3 = super.onKeyDown(r10, r11)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        if (!this.a) {
            return;
        }
        C1220930hlg.LJII(Z3().b);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("UltraDetailActivity");
        }
        super.onActivityResult(i, i2, intent);
        Y3().Iw().c = i;
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        C454070HkY.LIZ().onRequestPermissionResult(i, permissions, grantResults);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), permissions, grantResults};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1541847274);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/activity/AmeSSActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }
}
