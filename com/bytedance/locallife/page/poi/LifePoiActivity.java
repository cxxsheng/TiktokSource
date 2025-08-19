package com.bytedance.locallife.page.poi;

import X.C1220910hle;
import X.C1220950hli;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C20645915jq;
import X.C207649167g;
import X.C2249061Cth;
import X.InterfaceC1178070geY;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.activity.AwemeDefaultDitoActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifePoiActivity extends AwemeDefaultDitoActivity {
    public final C1220950hli f;
    public final Lazy g;
    public final C207649167g h;
    public ActivityResultListener i;

    @Override // com.bytedance.locallife.activity.AwemeDefaultDitoActivity, X.InterfaceC2383571ICi
    public final void M0() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1220950hli c1220950hli = this.f;
        if (c1220950hli != null) {
            c1220950hli.LIZJ();
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme themeLJIIIIZZ;
        C1220950hli c1220950hli = this.f;
        if (c1220950hli == null || (themeLJIIIIZZ = c1220950hli.LJIIIIZZ((C1220910hle) this.g.getValue())) == null) {
            Resources.Theme theme = super.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
            return theme;
        }
        return themeLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        Resources resourcesLJII;
        AssetManager assets;
        C1220950hli c1220950hli = this.f;
        if (c1220950hli != null) {
            C1220910hle c1220910hle = (C1220910hle) this.g.getValue();
            if (!C1220950hli.LJIIL && c1220910hle != null && c1220950hli.LJI() != 0 && (resourcesLJII = c1220950hli.LJII(c1220910hle)) != null && (assets = resourcesLJII.getAssets()) != null) {
                return assets;
            }
        }
        AssetManager assets2 = super.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets2, "getAssets(...)");
        return assets2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.locallife.activity.AwemeDefaultDitoActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pag.p.LifePoiActivity", "com_bytedance_locallife_page_poi_LifePoiActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.pag.p.LifePoiActivity", "com_bytedance_locallife_page_poi_LifePoiActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.167g] */
    public LifePoiActivity() {
        boolean z;
        if (ABManager.getInstance().getIntValue(true, "tempo2_context_asset_opt", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        C1220950hli c1220950hli = null;
        if (z && Build.VERSION.SDK_INT >= 26 && !C1220950hli.LJIIL) {
            c1220950hli = new C1220950hli(16);
        }
        this.f = c1220950hli;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 14));
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 129);
        this.h = new C20645915jq(this, aLambdaS926S0100000_42) { // from class: X.167g
            public final Function1<PoiBundle, Unit> b;

            @Override // X.C20645915jq
            public final void LJ() {
                Float density = HostServiceUtilsKt.LJJLI().getDensity();
                if (density != null) {
                    density.floatValue();
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    LynxViewBuilder.setDefaultDensity(null);
                }
                FragmentActivity fragmentActivity = this.a;
                if (fragmentActivity != null) {
                    ImmersionBar.with(fragmentActivity).destroy();
                }
            }

            @Override // X.C20645915jq
            public final void LJFF() {
                Float density = HostServiceUtilsKt.LJJLI().getDensity();
                if (density != null) {
                    density.floatValue();
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    LynxViewBuilder.setDefaultDensity(null);
                }
            }

            @Override // X.C20645915jq
            public final void LJII() {
                Float density = HostServiceUtilsKt.LJJLI().getDensity();
                if (density != null) {
                    float fFloatValue = density.floatValue();
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    LynxViewBuilder.setDefaultDensity(Float.valueOf(fFloatValue));
                }
            }

            @Override // X.C20645915jq
            public final void LJI(Bundle bundle) {
                if (bundle != null) {
                    bundle.remove("android:fragments");
                    bundle.remove("android:support:fragments");
                    Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    if (bundle2 != null) {
                        bundle2.remove("android:support:fragments");
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x015e A[Catch: Exception -> 0x0192, TryCatch #0 {Exception -> 0x0192, blocks: (B:86:0x0158, B:88:0x015e, B:90:0x016b, B:92:0x0175, B:94:0x017f, B:96:0x0187, B:97:0x018b), top: B:110:0x0158 }] */
            @Override // X.C20645915jq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.os.Bundle r16) {
                /*
                    Method dump skipped, instructions count: 457
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C207649167g.LIZLLL(android.os.Bundle):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "activity");
                Intrinsics.checkNotNullParameter(aLambdaS926S0100000_42, "onFragmentShow");
                this.b = aLambdaS926S0100000_42;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        INearbyService iNearbyService;
        InterfaceC1178070geY interfaceC1178070geYLJJJJJ;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iNearbyService = (INearbyService) serviceManager.getService(INearbyService.class)) != null && (interfaceC1178070geYLJJJJJ = iNearbyService.LJJJJJ(getIntent().getStringExtra("life_mall_subpage_open_id"))) != null && interfaceC1178070geYLJJJJJ.LIZIZ(this, true)) {
            return;
        }
        super.finish();
        if (!TextUtils.isEmpty(getIntent().getStringExtra("backurl"))) {
            C1272600j71.LIZ(this);
        } else {
            if (!isTaskRoot()) {
                return;
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(this, "aweme://main");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.bytedance.locallife.activity.AwemeDefaultDitoActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = LifePoiActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        super.attachBaseContext(context);
        getClass();
        if (context != null && HostServiceUtilsKt.LJJLI().getDensity() != null) {
            int i = context.getResources().getConfiguration().mcc;
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.mcc = 305627614;
            Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
            Resources resources = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources();
            Configuration configuration2 = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getConfiguration();
            if (configuration2 != null) {
                configuration2.mcc = i;
            } else {
                configuration2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration2, contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getDisplayMetrics());
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LifePoiActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("LifePoiActivity");
        }
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.i;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
