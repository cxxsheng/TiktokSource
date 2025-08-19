package com.bytedance.interaction.game.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1501000p3P;
import X.C1512550pM2;
import X.C1547850qGy;
import X.C1547860qGz;
import X.C1547870qH0;
import X.C1547900qH3;
import X.C1547950qH8;
import X.C1804620wx7;
import X.InterfaceC1547920qH5;
import X.InterfaceC1547940qH7;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.api.container.IGameContainerDelegate;
import com.bytedance.interaction.game.api.container.IGameContainerProvider;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.lynx.canvas.KryptonService;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS143S0110000_31;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.ALambdaS175S0101000_31;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS82S0100100_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class InteractiveActivity extends AbsBulletContainerActivity implements IGameContainerDelegate, InterfaceC1547920qH5 {
    public IGameContainer a;
    public C1547850qGy b;
    public C1547900qH3 c;
    public C1547860qGz d;
    public String g;
    public IKitViewService i;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final C1547950qH8 h = new C1547950qH8();

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void doPause(int i) {
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void doResume(int i) {
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public final String getBid() {
        return "interaction_game";
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final boolean isFullScreen() {
        return true;
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void noPermission() {
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void offline() {
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void showNotSupportView() {
    }

    public final IGameContainer getActivityProxy() {
        return this.a;
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final ViewGroup getRootView() {
        return getBulletContainerView();
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        W3(new ALambdaS862S0100000_31(this, 222));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        W3(new ALambdaS862S0100000_31(this, 224));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        W3(new ALambdaS862S0100000_31(this, 223));
        C1547860qGz c1547860qGz = this.d;
        if (c1547860qGz != null) {
            c1547860qGz.release();
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        W3(new ALambdaS862S0100000_31(this, 225));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void postEnterBackGroundEvent() {
        C1501000p3P.LIZ("interactive_page", "postEnterBackGroundEvent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("kitView", this.i)));
        IKitViewService iKitViewService = this.i;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void postEnterForegroundEvent() {
        C1501000p3P.LIZ("interactive_page", "postEnterForegroundEvent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("kitView", this.i)));
        IKitViewService iKitViewService = this.i;
        if (iKitViewService != null) {
            iKitViewService.onShow();
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void requestAppInfoSuccess() {
        BulletContainerView bulletContainerView;
        C1547850qGy c1547850qGy;
        C1501000p3P.LJ("interactive_page", "interactive game meta request success", null);
        this.e.compareAndSet(false, true);
        if (this.f.get() && (bulletContainerView = getBulletContainerView()) != null && (c1547850qGy = this.b) != null) {
            c1547850qGy.LIZ(bulletContainerView);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void onInitUI() {
        String string;
        IGameContainer iGameContainerProvideGameContainer;
        super.onInitUI();
        Bundle extras = getIntent().getExtras();
        Integer numValueOf = null;
        if (extras != null) {
            string = extras.getString("mini_game_origin_schema");
        } else {
            string = null;
        }
        this.g = string;
        IGameContainerProvider iGameContainerProvider = (IGameContainerProvider) InteractionServiceManager.INSTANCE.getService(IGameContainerProvider.class);
        if (iGameContainerProvider != null) {
            iGameContainerProvideGameContainer = iGameContainerProvider.provideGameContainer(this, this, this.g);
        } else {
            iGameContainerProvideGameContainer = null;
        }
        this.a = iGameContainerProvideGameContainer;
        if (iGameContainerProvideGameContainer != null) {
            numValueOf = Integer.valueOf(iGameContainerProvideGameContainer.hashCode());
        }
        C1501000p3P.LJ("interactive_page", "onInitUI", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gameContainerService hash", numValueOf)));
        IGameContainer iGameContainer = this.a;
        if (iGameContainer != null) {
            this.b = new C1547850qGy(iGameContainer);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        W3(new ALambdaS862S0100000_31(this, 226));
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.int1.gam.con.int63", "com_bytedance_interaction_game_container_InteractiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.int1.gam.con.int63", "com_bytedance_interaction_game_container_InteractiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1547920qH5
    public final void N0(long j) {
        W3(new ALambdaS82S0100100_31(this, j, 1));
    }

    @Override // X.InterfaceC1547920qH5
    public final void g(String str) {
        W3(new ALambdaS207S1100000_31(this, str, 18));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        W3(new ALambdaS556S0200000_31(this, intent, 39));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        W3(new ALambdaS556S0200000_31(this, bundle, 40));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        W3(new ALambdaS175S0101000_31(this, i, 0));
    }

    public final void W3(Function0 function0) {
        Boolean value;
        C1547900qH3 c1547900qH3 = this.c;
        if (c1547900qH3 != null) {
            BooleanParam booleanParam = c1547900qH3.LIZIZ;
            if (booleanParam != null) {
                value = booleanParam.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void attachTitleBar(android.view.View r5) {
        /*
            r4 = this;
            android.net.Uri r1 = r4.getCurrentUri()
            if (r1 == 0) goto L3e
            java.lang.String r0 = "show_mini_game_title_bar"
            java.lang.String r1 = r1.getQueryParameter(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L1c
            java.lang.String r0 = "true"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L3e
        L1c:
            r3 = 1
        L1d:
            java.lang.String r1 = "isShowMiniGameTitleBar"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r1 = "interactive_page"
            java.lang.String r0 = "attachTitleBar call "
            X.C1501000p3P.LIZIZ(r1, r0, r2)
            if (r3 == 0) goto L3d
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.getBulletContainerView()
            if (r0 == 0) goto L3d
            r0.addView(r5)
        L3d:
            return
        L3e:
            r3 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.interaction.game.container.InteractiveActivity.attachTitleBar(android.view.View):void");
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.int1.gam.con.int63", "INVOKESPECIAL_com_bytedance_interaction_game_container_InteractiveActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        W3(new ALambdaS556S0200000_31(this, newConfig, 38));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        C1547870qH0 c1547870qH0;
        String name = InteractiveActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1547860qGz c1547860qGz = this.d;
        if (c1547860qGz != null) {
            c1547860qGz.e = this;
        }
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null) {
            C1547860qGz c1547860qGz2 = this.d;
            if (c1547860qGz2 != null) {
                c1547870qH0 = c1547860qGz2.i;
            } else {
                c1547870qH0 = null;
            }
            bulletContainerView.addLifeCycleListener(c1547870qH0);
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null || (bundle2 = extras.getBundle("mp_launch_extra")) == null) {
            bundle2 = new Bundle();
        }
        String str = this.g;
        if (str != null) {
            W3(new ALambdaS159S1200000_31(this, bundle2, str, 12));
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            W3(new ALambdaS143S0110000_31(this, z, 1));
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        W3(new ALambdaS143S0110000_31(this, z, 1));
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), InteractiveActivity.class.getName(), null);
        }
        IGameContainer iGameContainer = this.a;
        if (iGameContainer != null && iGameContainer.onKeyDown(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        C1547900qH3 c1547900qH3;
        Boolean value;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (c1547900qH3 = this.c) != null) {
            BooleanParam booleanParam = c1547900qH3.LIZ;
            if (booleanParam != null) {
                value = booleanParam.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                try {
                    C1547950qH8 c1547950qH8 = this.h;
                    InterfaceC1547940qH7 interfaceC1547940qH7 = new InterfaceC1547940qH7() { // from class: X.0qH4
                        @Override // X.InterfaceC1547940qH7
                        public final void LIZ(long j) {
                            IGameContainer iGameContainer = this.LIZ.a;
                            if (iGameContainer != null) {
                                iGameContainer.createJsContext(j);
                            }
                        }
                    };
                    c1547950qH8.getClass();
                    c1547950qH8.LIZIZ = interfaceC1547940qH7;
                    C1804620wx7.LIZ((LynxView) viewRealView).registerService(KryptonService.class, this.h);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.int1.gam.con.int63", "okivc", "java/lang/NullPointerException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register krypton service error : ");
                    sb.append(e.getMessage());
                    C1501000p3P.LIZIZ("interactive_page", StringBuilderCache.release(sb), null);
                }
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        BulletContainerView bulletContainerView;
        C1547850qGy c1547850qGy;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        boolean z = false;
        if (this.b != null) {
            String queryParameter = uri.getQueryParameter("show_mini_game_loading");
            if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter) || Intrinsics.areEqual("true", queryParameter)) {
                z = true;
            }
        }
        C1501000p3P.LJ("interactive_page", "show mini game loading", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isShowMiniGameLoading", Boolean.valueOf(z))));
        if (z && (bulletContainerView = getBulletContainerView()) != null && (c1547850qGy = this.b) != null) {
            C1501000p3P.LJ("interactive_page", "showLoading", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isShowLoading", Boolean.valueOf(c1547850qGy.LIZIZ))));
            if (!c1547850qGy.LIZIZ) {
                bulletContainerView.addView(c1547850qGy.LIZJ);
                c1547850qGy.LIZLLL = System.currentTimeMillis();
                c1547850qGy.LIZIZ = true;
            }
        }
        C1547860qGz c1547860qGz = this.d;
        if (c1547860qGz != null) {
            c1547860qGz.d = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IGameContainerDelegate
    public final void requestAppInfoFail(String str, String str2) {
        C1547850qGy c1547850qGy;
        C1501000p3P.LJ("interactive_page", "interactive game meta request error", MapsKt__MapsKt.mapOf(TuplesKt.to("code", str), TuplesKt.to("errorMsg", str2)));
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null && (c1547850qGy = this.b) != null) {
            C1501000p3P.LJ("interactive_page", "showErrorView", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isShowErrorView", Boolean.valueOf(c1547850qGy.LJFF))));
            if (!c1547850qGy.LJFF) {
                bulletContainerView.addView(c1547850qGy.LIZJ);
                c1547850qGy.LJFF = true;
            }
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(final int i, final int i2, final Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("InteractiveActivity");
        }
        super.onActivityResult(i, i2, intent);
        W3(new Function0<Unit>() { // from class: com.bytedance.interaction.game.container.InteractiveActivity.onActivityResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IGameContainer iGameContainer = InteractiveActivity.this.a;
                if (iGameContainer != null) {
                    iGameContainer.onActivityResult(i, i2, intent);
                }
                return Unit.INSTANCE;
            }
        });
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(final int r11, final java.lang.String[] r12, final int[] r13) {
        /*
            r10 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L65
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L65
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -1969365734(0xffffffff8a9ddd1a, float:-1.5201719E-32)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "com/bytedance/ies/bullet/ui/common/AbsBulletContainerActivity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L65
        L5c:
            com.bytedance.interaction.game.container.InteractiveActivity$onRequestPermissionsResult$1 r0 = new com.bytedance.interaction.game.container.InteractiveActivity$onRequestPermissionsResult$1
            r0.<init>()
            r6.W3(r0)
            return
        L65:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.interaction.game.container.InteractiveActivity.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity
    public final void loadUri(Uri uri, ContextProviderFactory contextProviderFactory, Bundle bundle) {
        ContextProviderFactory contextProviderFactory2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (contextProviderFactory == null) {
            try {
                contextProviderFactory2 = new ContextProviderFactory();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.int1.gam.con.int63", "louri", "java/lang/Exception", ProfileManager.VERSION);
                C1501000p3P.LJ("interactive_page", "loadUri error", null);
                super.loadUri(uri, contextProviderFactory, bundle);
                return;
            }
        } else {
            contextProviderFactory2 = contextProviderFactory;
        }
        if (bundle == null) {
            string = null;
            string2 = null;
        } else {
            string = bundle.getString("monitor_id");
            string2 = bundle.getString("mini_game_origin_schema");
        }
        ConcurrentHashMap<String, C1547860qGz> concurrentHashMap = C1547860qGz.j;
        C1547860qGz c1547860qGz = concurrentHashMap.get(string);
        if (c1547860qGz == null && string != null && string2 != null) {
            c1547860qGz = new C1547860qGz(string2, string);
            concurrentHashMap.put(string, c1547860qGz);
        }
        this.d = c1547860qGz;
        C1501000p3P.LJ("interactive_page", "loadUri", MapsKt__MapsKt.mapOf(TuplesKt.to("monitorId", string), TuplesKt.to("originSchema", string2), TuplesKt.to("interactiveProvider", contextProviderFactory2)));
        C1547860qGz c1547860qGz2 = this.d;
        if (c1547860qGz2 == null) {
            super.loadUri(uri, contextProviderFactory2, bundle);
        } else {
            contextProviderFactory2.registerProvider(IBulletLifeCycleV2.class, c1547860qGz2);
            super.loadUri(uri, contextProviderFactory2, bundle);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Boolean value;
        C1547850qGy c1547850qGy;
        BooleanParam booleanParam;
        BooleanParam booleanParam2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.i = iKitViewService;
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        SchemaService.Companion companion = SchemaService.Companion;
        this.c = (C1547900qH3) companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, C1547900qH3.class);
        companion.getInstance().generateSchemaModel(schemaModelUnion.LIZ, C1512550pM2.class);
        Pair[] pairArr = new Pair[2];
        C1547900qH3 c1547900qH3 = this.c;
        Boolean value2 = null;
        if (c1547900qH3 != null && (booleanParam2 = c1547900qH3.LIZ) != null) {
            value = booleanParam2.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("injectMiniGameJsCore", value);
        C1547900qH3 c1547900qH32 = this.c;
        if (c1547900qH32 != null && (booleanParam = c1547900qH32.LIZIZ) != null) {
            value2 = booleanParam.getValue();
        }
        pairArr[1] = TuplesKt.to("reportMiniGameMonitor", value2);
        C1501000p3P.LIZ("interactive_page", "onLoadModelSuccess", MapsKt__MapsKt.mapOf(pairArr));
        this.f.compareAndSet(false, true);
        BulletContainerView bulletContainerView = getBulletContainerView();
        if (bulletContainerView != null && this.e.get() && (c1547850qGy = this.b) != null) {
            c1547850qGy.LIZ(bulletContainerView);
        }
    }
}
