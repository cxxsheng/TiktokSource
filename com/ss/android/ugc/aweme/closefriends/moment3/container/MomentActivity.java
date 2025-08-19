package com.ss.android.ugc.aweme.closefriends.moment3.container;

import X.C1119940f8n;
import X.C1131000fQd;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1403760mWZ;
import X.C1404460mXh;
import X.C1405340mZ7;
import X.C551480LdH;
import X.C564150Lxi;
import X.C8284035j;
import X.InterfaceC1403590mWI;
import X.InterfaceC1403730mWW;
import X.InterfaceC1403770mWa;
import X.InterfaceC1403950mWs;
import X.InterfaceC1404480mXj;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentParamsProviderImp;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentActivity extends AppCompatActivity implements InterfaceC1403950mWs {
    public long a;
    public long b;
    public C1404460mXh c;
    public Bundle d;

    @Override // X.InterfaceC1403950mWs
    public final long launchTime() {
        return this.a;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        C551480LdH.LIZLLL(this);
    }

    @Override // X.InterfaceC1403950mWs
    public final void LJLLI() {
        C1403760mWZ c1403760mWZ;
        InterfaceC1404480mXj interfaceC1404480mXj;
        super.finish();
        overridePendingTransition(0, 0);
        C1404460mXh c1404460mXh = this.c;
        if (c1404460mXh != null && (c1403760mWZ = c1404460mXh.f) != null && (interfaceC1404480mXj = (InterfaceC1404480mXj) c1403760mWZ.LJLLLL(InterfaceC1404480mXj.class)) != null) {
            interfaceC1404480mXj.onActivityFinish();
        }
    }

    @Override // android.app.Activity, X.InterfaceC1403950mWs
    public final void finish() {
        C1403760mWZ c1403760mWZ;
        InterfaceC1404480mXj interfaceC1404480mXj;
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
        C1404460mXh c1404460mXh = this.c;
        if (c1404460mXh != null && (c1403760mWZ = c1404460mXh.f) != null && (interfaceC1404480mXj = (InterfaceC1404480mXj) c1403760mWZ.LJLLLL(InterfaceC1404480mXj.class)) != null) {
            interfaceC1404480mXj.onActivityFinish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1404460mXh c1404460mXh = this.c;
        if (c1404460mXh != null) {
            C1405340mZ7 c1405340mZ7 = c1404460mXh.d;
            if (c1405340mZ7 == null) {
                c1404460mXh.uV();
                return;
            }
            InterfaceC1403590mWI interfaceC1403590mWISL0 = c1405340mZ7.LIZJ.b.sL0();
            if (interfaceC1403590mWISL0 != null && interfaceC1403590mWISL0.handleBackPress()) {
                return;
            }
            c1405340mZ7.LIZJ.f.LIZ().LIZ(c1405340mZ7.LIZJ);
            c1404460mXh.uV();
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraMobService nowCameraMobService;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null && (nowCameraMobService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowCameraMobService()) != null) {
            nowCameraMobService.mobSocialMomentActivity(this.b, System.currentTimeMillis());
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        Bundle bundle = this.d;
        if (bundle != null) {
            this.d = null;
        } else {
            bundle = null;
        }
        if (!isFinishing() && Build.VERSION.SDK_INT >= 29) {
            Instrumentation instrumentation = new Instrumentation();
            if (bundle == null) {
                bundle = new Bundle();
            }
            instrumentation.callActivityOnSaveInstanceState(this, bundle);
        }
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.con.mom31", "com_ss_android_ugc_aweme_closefriends_moment3_container_MomentActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.mom1.con.mom31", "com_ss_android_ugc_aweme_closefriends_moment3_container_MomentActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.d = outState;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            C1131000fQd.LIZ.onNext(Boolean.valueOf(z));
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        C1131000fQd.LIZ.onNext(Boolean.valueOf(z));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        MomentFeedPageParam momentFeedPageParam;
        MomentFeedPageParam momentFeedPageParam2;
        MomentFeedPageParam momentFeedPageParam3;
        super.onNewIntent(intent);
        C1404460mXh c1404460mXh = this.c;
        if (c1404460mXh != null) {
            C1405340mZ7 c1405340mZ7 = c1404460mXh.d;
            if (c1405340mZ7 != null) {
                MomentParamsProviderImp momentParamsProviderImp = c1405340mZ7.LIZLLL;
                momentParamsProviderImp.getClass();
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("enter_type");
                    if (stringExtra != null && StringExtKt.isNotNullOrEmpty(stringExtra) && (momentFeedPageParam3 = momentParamsProviderImp.LIZ) != null) {
                        momentFeedPageParam3.setEnterType(stringExtra);
                    }
                    String stringExtra2 = intent.getStringExtra("enter_from");
                    if (stringExtra2 != null && StringExtKt.isNotNullOrEmpty(stringExtra2) && (momentFeedPageParam2 = momentParamsProviderImp.LIZ) != null) {
                        momentFeedPageParam2.setEnterFrom(stringExtra2);
                    }
                    String stringExtra3 = intent.getStringExtra("enter_method");
                    if (stringExtra3 != null && StringExtKt.isNotNullOrEmpty(stringExtra3) && (momentFeedPageParam = momentParamsProviderImp.LIZ) != null) {
                        momentFeedPageParam.setEnterMethodValue(stringExtra3);
                    }
                }
            }
            C1403760mWZ c1403760mWZ = c1404460mXh.f;
            if (c1403760mWZ != null) {
                List<InterfaceC1403770mWa> list = c1403760mWZ.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (InterfaceC1403730mWW.class.isAssignableFrom(obj.getClass())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC1403770mWa interfaceC1403770mWa = (InterfaceC1403770mWa) it.next();
                    Intrinsics.checkNotNull(interfaceC1403770mWa, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.closefriends.moment3.container.MomentFragmentPanel.findComponentAbilityList");
                    arrayList2.add(interfaceC1403770mWa);
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1403730mWW) it2.next()).onNewIntent(intent);
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        IExternalExperimentService experimentService;
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService;
        IInteractFloatWindowService iInteractFloatWindowServiceInteractFloatWindowService;
        int i;
        String name = MomentActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.b = System.currentTimeMillis();
        this.a = System.nanoTime();
        try {
            Result.m1866constructorimpl(Boolean.valueOf(getWindow().requestFeature(12)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.mom1.con.mom31", "com_ss_android_ugc_aweme_closefriends_moment3_container_MomentActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Bundle extras = null;
        if (!IExternalService.Companion.isInjected()) {
            super.onCreate(null);
            finish();
            return;
        }
        if (bundle != null) {
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            Map<String, Map<String, Object>> map = C564150Lxi.a;
            String string = bundle.getString("ezparam-page-kay");
            if (string != null) {
                intent.putExtra("ezparam-page-kay", string);
            }
        }
        if ((!C8284035j.LIZ() || CloseFriendsRelationService.LIZIZ.LIZ()) && Intrinsics.areEqual(getIntent().getStringExtra("message"), "message_page")) {
            overridePendingTransition(R.anim.slide_in_bottom, 0);
        }
        setTheme(R.style.__res_0x7f12077d);
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        if (!C1119940f8n.LIZ()) {
            Application application = getApplication();
            if (AccountProxyService.userService().getCurUser().isBusinessAccount()) {
                i = R.string.__res_0x7f112d6f;
            } else {
                i = R.string.__res_0x7f112d6e;
            }
            DmtToast.makeNeutralToast(application, getString(i)).show();
            finish();
            return;
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iInteractFloatWindowServiceInteractFloatWindowService = iExternalService.interactFloatWindowService()) != null && iInteractFloatWindowServiceInteractFloatWindowService.isLinkMicFloatWindowShowing()) {
            DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f112d55)).show();
            finish();
            return;
        }
        ImmersionBar.with(this).init();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0ff0);
        C1404460mXh c1404460mXh = new C1404460mXh();
        this.c = c1404460mXh;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            extras = intent2.getExtras();
        }
        c1404460mXh.setArguments(extras);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.rh__res_0x7f0a73e7, c1404460mXh);
        fragmentTransactionBeginTransaction.commit();
        findViewById(R.id.vt4);
        findViewById(R.id.vt4);
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null || (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) == null || !experimentService.LJJJJZI() || (iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class)) == null) {
            return;
        }
        iInnerLiveFloatWindowService.dismissFloatWindow("enterMomentActivity");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MomentActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
