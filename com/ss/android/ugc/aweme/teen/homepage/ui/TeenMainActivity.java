package com.ss.android.ugc.aweme.teen.homepage.ui;

import X.ActivityC1298470jmk;
import X.C1239470iFa;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1294810jgq;
import X.C1304530jwW;
import X.C1304540jwX;
import X.C1305420jxx;
import X.C1305640jyJ;
import X.C1305660jyL;
import X.C1315680kEV;
import X.C3218016n;
import X.C405450FoK;
import X.C954403hT;
import X.InterfaceC1303770jvI;
import X.InterfaceC1303780jvJ;
import X.InterfaceC1314980kDN;
import X.InterfaceC539630KzG;
import X.RunnableC1239480iFb;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.recommendfeed.api.IRecommendFeedService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class TeenMainActivity extends ActivityC1298470jmk implements InterfaceC539630KzG, InterfaceC1314980kDN, ActivityStack.OnAppBackGroundListener {
    public long a;
    public C1305640jyJ b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 809));
    public final int g = SettingsManager.getInstance().getIntValue("teen_mode_grayscale_update_version_code", 0);
    public boolean h;
    public C1315680kEV i;
    public final boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12979m;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1314980kDN
    public final boolean LLLLII() {
        if (!this.d && !this.h) {
            return true;
        }
        return false;
    }

    public final C1304540jwX d4() {
        return (C1304540jwX) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        IHomepageBackStrategy.LIZ.getClass();
        C1305660jyL.LIZ().handleAppEnterForeground(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        C1304540jwX mainPageSchemaDataVM = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM, "mainPageSchemaDataVM");
        TeenLaunchSession.LJIIJ = true;
        IHomepageBackStrategy.LIZ.getClass();
        C1305660jyL.LIZ().handleAppEnterBackground(this);
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1239470iFa.LIZ = false;
        C1239470iFa.LIZIZ = false;
        TeenModeBusinessServiceImpl.LIZLLL().LIZJ();
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        NavigationBarUtil.navigationBarDark(this);
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 815), AFLambdaS326S0000000_28.get$arr$(582));
    }

    public final boolean h4() {
        InterfaceC1303770jvI interfaceC1303770jvI;
        C1305640jyJ c1305640jyJ = this.b;
        if (c1305640jyJ != null) {
            ActivityResultCaller activityResultCaller = c1305640jyJ.LIZJ;
            if (activityResultCaller == null) {
                C405450FoK.LIZ(4, "MainFragmentSwitchHelper", "interruptBack currentFragment == null");
                finish();
                return true;
            }
            if ((activityResultCaller instanceof InterfaceC1303770jvI) && (interfaceC1303770jvI = (InterfaceC1303770jvI) activityResultCaller) != null) {
                return interfaceC1303770jvI.interruptBack(this);
            }
            return false;
        }
        return false;
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.ui.tee41", "com_ss_android_ugc_aweme_teen_homepage_ui_TeenMainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.ho.ui.tee41", "com_ss_android_ugc_aweme_teen_homepage_ui_TeenMainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public TeenMainActivity() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.j = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC539630KzG
    public final void e0() {
        C1305640jyJ c1305640jyJ = this.b;
        if (c1305640jyJ != null) {
            FragmentManager supportFragmentManager = c1305640jyJ.LIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("TAG_FRAGMENT_MAIN");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchToPluginMainFragment ");
            sb.append(fragmentFindFragmentByTag);
            C405450FoK.LIZ(4, "MainFragmentSwitchHelper", StringBuilderCache.release(sb));
            if (fragmentFindFragmentByTag != null && Intrinsics.areEqual("com.ss.android.ugc.aweme.teen.fallback.TeenMainFallbackFragment", fragmentFindFragmentByTag.getClass().getName())) {
                c1305640jyJ.LIZJ = C1305640jyJ.LIZ(true, false, true);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                int i = c1305640jyJ.LIZIZ;
                Fragment fragment = c1305640jyJ.LIZJ;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.replace(i, fragment, "TAG_FRAGMENT_MAIN");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        C1304540jwX mainPageSchemaDataVM = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM, "mainPageSchemaDataVM");
        long j = mainPageSchemaDataVM.f;
        TeenLaunchSessionManager.LIZ.getClass();
        TeenLaunchSessionManager.LJFF(j, "section_activity_resume");
        mainPageSchemaDataVM.f = j;
        super.onResume();
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 813), AFLambdaS326S0000000_28.get$arr$(580));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TeenMainActivity_com_ss_android_ugc_aweme_teen_homepage_ui_TeenMainActivity__onResume$___twin___");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0aYJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1239470iFa.LIZIZ();
            }
        }, 101000L);
        C1304540jwX mainPageSchemaDataVM2 = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM2, "mainPageSchemaDataVM");
        TeenLaunchSessionManager.LIZIZ(mainPageSchemaDataVM2.f, "section_activity_resume");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (h4()) {
            return;
        }
        if (System.currentTimeMillis() - this.a <= 2000) {
            this.a = 0L;
            if (C3218016n.LIZ) {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                intent.setFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
            } else {
                super.onBackPressed();
            }
            c4(false);
            return;
        }
        this.a = System.currentTimeMillis();
        DuxToastV2.INSTANCE.LJFF(this, new DuxToastContent.DuxToastTextContent(getResources().getText(R.string.__res_0x7f1187fd).toString()), new C954403hT(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, true, false);
        c4(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() {
        /*
            r13 = this;
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.inner.IBtmService r0 = r0.getService()
            com.bytedance.android.btm.api.inner.IActivityLifeCycleAopListener r0 = r0.getActivityLifeCycleAopListener()
            r0.onActivityPreStartAop(r13)
            X.0jwX r6 = r13.d4()
            java.lang.String r5 = "mainPageSchemaDataVM"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            long r1 = r6.f
            r11 = 0
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r10 = 0
            r4 = 1
            if (r0 <= 0) goto La5
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession> r3 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r3.get(r0)
            if (r0 == 0) goto La5
        L31:
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession r7 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZLLL(r1)
            if (r7 == 0) goto L54
            long r8 = java.lang.System.currentTimeMillis()
            int r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession.LJIIIZ
            if (r0 != r4) goto L7a
            long r3 = r7.LJIIIIZZ
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 <= 0) goto L8d
            int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r0 <= 0) goto L8d
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchType.COLD
            r7.LIZJ = r0
        L52:
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession.LJIIJ = r10
        L54:
            java.lang.String r4 = "section_activity_start"
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LJFF(r1, r4)
            r6.f = r1
            super.onStart()
            X.0jwX r0 = r13.d4()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            long r2 = r0.f
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZIZ(r2, r4)
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZLLL(r2)
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r1 = r0.LIZJ
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchType.HOT
            if (r1 != r0) goto L79
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZJ(r2)
        L79:
            return
        L7a:
            if (r0 <= r4) goto L8b
            long r3 = r7.LJIIIIZZ
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 <= 0) goto L8d
            int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r0 <= 0) goto L8d
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchType.WARM
            r7.LIZJ = r0
            goto L52
        L8b:
            if (r0 < r4) goto La0
        L8d:
            long r3 = r7.LJIIIIZZ
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 > 0) goto La0
            int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r0 <= 0) goto La0
            boolean r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession.LJIIJ
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchType.HOT
            r7.LIZJ = r0
            goto L52
        La0:
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchType r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchType.UNKNOWN
            r7.LIZJ = r0
            goto L52
        La5:
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession r0 = com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager.LJI(r10)
            long r1 = r0.LIZIZ
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity.onStart():void");
    }

    public final void Z3() {
        String str;
        String queryParameter;
        Uri data = getIntent().getData();
        if (data == null || this.f12979m) {
            return;
        }
        this.f12979m = true;
        C1304540jwX c1304540jwXD4 = d4();
        c1304540jwXD4.getClass();
        String lastPathSegment = data.getLastPathSegment();
        if (lastPathSegment != null) {
            int iHashCode = lastPathSegment.hashCode();
            String str2 = "";
            String strAl1 = null;
            if (iHashCode != -1829734769) {
                if (iHashCode != -1727448327) {
                    if (iHashCode == 1931469663 && lastPathSegment.equals("land_teen_discovery") && (queryParameter = data.getQueryParameter("channel_id")) != null) {
                        String queryParameter2 = data.getQueryParameter("enter_from");
                        if (queryParameter2 != null) {
                            strAl1 = C1304540jwX.al1(queryParameter2);
                        }
                        MutableLiveData<C1305420jxx> mutableLiveData = c1304540jwXD4.d;
                        if (strAl1 != null) {
                            str2 = strAl1;
                        }
                        mutableLiveData.setValue(new C1305420jxx(queryParameter, str2));
                        return;
                    }
                    return;
                }
                if (!lastPathSegment.equals("land_teen_subscribe")) {
                    return;
                }
            } else if (!lastPathSegment.equals("land_teen_feed")) {
                return;
            }
            if (Intrinsics.areEqual(data.getLastPathSegment(), "land_teen_feed")) {
                str = "TEEN_TAB_HOME_RECOMMEND";
            } else {
                str = "TEEN_TAB_HOME_SUBSCRIBE";
            }
            c1304540jwXD4.e = str;
            String queryParameter3 = data.getQueryParameter("stick_item_ids");
            if (queryParameter3 == null || queryParameter3.length() <= 0) {
                return;
            }
            String queryParameter4 = data.getQueryParameter("enter_from");
            if (queryParameter4 != null) {
                str2 = queryParameter4;
            }
            String queryParameter5 = data.getQueryParameter("stick_after_age_change");
            if (queryParameter5 == null) {
                queryParameter5 = "0";
            }
            boolean zAreEqual = Intrinsics.areEqual(queryParameter5, ProfileManager.VERSION);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            StringBuilder sb = new StringBuilder();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            boolean z = true;
            for (Object obj : listSplit$default) {
                if (!linkedHashSet.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next(), obj)) {
                            break;
                        }
                    }
                }
                if (z) {
                    z = false;
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(String.valueOf(obj));
                linkedHashSet.add(String.valueOf(obj));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (Intrinsics.areEqual(str, "TEEN_TAB_HOME_RECOMMEND")) {
                C1304530jwW c1304530jwW = new C1304530jwW(string, str2);
                c1304540jwXD4.a = c1304530jwW;
                if (!zAreEqual) {
                    return;
                }
                c1304540jwXD4.b = c1304530jwW;
                return;
            }
            if (!Intrinsics.areEqual(str, "TEEN_TAB_HOME_SUBSCRIBE")) {
                return;
            }
            c1304540jwXD4.c = new C1304530jwW(string, str2);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Subscribe(sticky = true)
    public final void onSettingSyncDone(C1294810jgq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.j) {
            Worker.postMain(new Runnable() { // from class: X.0jyS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TeenMainActivity teenMainActivity = this.a;
                    if (!teenMainActivity.c) {
                        teenMainActivity.c = true;
                        MiraPluginInternalServiceImpl.LJIIL().LJIIJ(false);
                    }
                }
            });
        }
    }

    @Override // android.app.Activity
    public final void setIntent(Intent intent) {
        super.setIntent(intent);
        this.f12979m = false;
        TeenLaunchTaskUtils.LIZ(new ALambdaS859S0100000_28(this, 814), AFLambdaS326S0000000_28.get$arr$(581));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity$onCreate$2", f = "TeenMainActivity.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity$onCreate$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
                    if (iRecommendFeedService != null) {
                        this.label = 1;
                        if (iRecommendFeedService.LIZ(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.TeenMainActivity$onCreate$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1314980kDN
    public final boolean LLJLLIL(Integer num) {
        C1305640jyJ c1305640jyJ;
        InterfaceC1303780jvJ interfaceC1303780jvJ;
        int i = this.g;
        if (num == null || num.intValue() != i || (c1305640jyJ = this.b) == null) {
            return false;
        }
        ActivityResultCaller activityResultCaller = c1305640jyJ.LIZJ;
        if (!(activityResultCaller instanceof InterfaceC1303780jvJ) || (interfaceC1303780jvJ = (InterfaceC1303780jvJ) activityResultCaller) == null || !interfaceC1303780jvJ.isHomepageVisible() || this.d || this.e) {
            return false;
        }
        return true;
    }

    public final void c4(boolean z) {
        try {
            IHomepageBackStrategy.LIZ.getClass();
            if (C1305660jyL.LIZ().isEnableBackOptimize()) {
                C1305660jyL.LIZ().handleBackEvent(this, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.tee41", "dis2bace", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // X.InterfaceC1314980kDN
    public final void w2(Integer num) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Comparable comparableValueOf = num;
        if (num == null) {
            comparableValueOf = String.valueOf(this.g);
        }
        eventMapBuilderNewBuilder.appendParam("current_update_version_code", comparableValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_upgrade_window_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity", "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity", "mobTeenModeUpdateDialogShow", "(Ljava/lang/Integer;)V", "0");
        this.h = true;
    }

    public final void a4(boolean z) {
        C1304540jwX mainPageSchemaDataVM = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM, "mainPageSchemaDataVM");
        if (z) {
            long j = mainPageSchemaDataVM.f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LJFF(j, "section_activity_window_focused");
            mainPageSchemaDataVM.f = j;
        }
        super.onWindowFocusChanged(z);
        if (z && !this.l) {
            this.l = true;
            FpsMonitorFactory.Companion.create("Teen.Launch").LJIIIIZZ(6000L);
            if (!C1239470iFa.LIZ()) {
                EnsureManager.ensureNotReachHere("TeenLaunchTaskManager.notifyFirstWindowFocused inUiThread");
            } else {
                C1239470iFa.LIZ = true;
                List<RunnableC1239480iFb> windowFocusTaskList = C1239470iFa.LIZJ;
                Intrinsics.checkNotNullExpressionValue(windowFocusTaskList, "windowFocusTaskList");
                if (true ^ windowFocusTaskList.isEmpty()) {
                    for (RunnableC1239480iFb runnableC1239480iFb : windowFocusTaskList) {
                        TransmitHandler transmitHandler = C1239470iFa.LJ;
                        QmiHandler.removeCallbacks2(transmitHandler, runnableC1239480iFb);
                        transmitHandler.post(runnableC1239480iFb);
                    }
                }
            }
        }
        C1304540jwX mainPageSchemaDataVM2 = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM2, "mainPageSchemaDataVM");
        if (z) {
            long j2 = mainPageSchemaDataVM2.f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LIZIZ(j2, "section_activity_window_focused");
        }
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
            a4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        a4(z);
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewLIZJ;
        List<Aweme> listLIZIZ;
        Aweme aweme;
        String name = TeenMainActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        TeenColdLaunchOptExp teenColdLaunchOptExp = TeenColdLaunchOptExp.INSTANCE;
        teenColdLaunchOptExp.LIZ(new ALambdaS859S0100000_28(this, 810));
        if (TeenColdLaunchPreloadExp.LIZIZ("TeenMainActivity_onCreate_suspendRecommendFeed")) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(null), 3, null);
        }
        if (TeenColdLaunchPreloadExp.LIZIZ("TeenMainActivity_prepareAweme") && !this.k) {
            this.k = true;
            IRecommendFeedService iRecommendFeedService = (IRecommendFeedService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IRecommendFeedService.class));
            if (iRecommendFeedService != null && (listLIZIZ = iRecommendFeedService.LIZIZ()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TeenMainActivity$prepareAweme$1$1(aweme, null), 3, null);
            }
        }
        super.onCreate(bundle);
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class));
        if (iTeenHomepageService != null && (viewLIZJ = iTeenHomepageService.LIZJ(this)) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, viewLIZJ);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3690);
        }
        this.b = new C1305640jyJ(this);
        Z3();
        String stringExtra = getIntent().getStringExtra("enter_from");
        Bundle bundle2 = new Bundle();
        bundle2.putString("enter_from", stringExtra);
        Hive.INSTANCE.getClass();
        if (!Hive.LIZJ("com.ss.android.ugc.aweme.teen")) {
            String str = TeenPluginManager.LIZ;
            TeenPluginManager.LIZJ(new ALambdaS604S0200000_28(this, bundle2, 11), this);
        } else {
            C1305640jyJ c1305640jyJ = this.b;
            if (c1305640jyJ != null) {
                c1305640jyJ.LIZIZ(bundle2, true, false);
            }
        }
        teenColdLaunchOptExp.LIZ(new ALambdaS859S0100000_28(this, 812));
        C1304540jwX mainPageSchemaDataVM = d4();
        Intrinsics.checkNotNullParameter(mainPageSchemaDataVM, "mainPageSchemaDataVM");
        long j = mainPageSchemaDataVM.f;
        TeenLaunchSessionManager.LIZ.getClass();
        TeenLaunchSessionManager.LIZIZ(j, "section_activity_create");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenMainActivity.class.getName(), null);
        }
        if (!isViewValid()) {
            return false;
        }
        if (i == 4 && h4()) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.InterfaceC1314980kDN
    public final void r2(Integer num, boolean z) {
        String str;
        if (z) {
            str = "update";
        } else {
            str = FreeSpaceBox.TYPE;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Comparable comparableValueOf = num;
        if (num == null) {
            comparableValueOf = String.valueOf(this.g);
        }
        eventMapBuilderNewBuilder.appendParam("current_update_version_code", comparableValueOf);
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_upgrade_window_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity", "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainActivity", "mobTeenModeUpdateDialogClick", "(ZLjava/lang/Integer;)V", "0");
        this.h = false;
    }
}
