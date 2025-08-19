package com.ss.android.ugc.aweme.compliance.business.guestmode.activity;

import X.AnonymousClass0362;
import X.C0L5V;
import X.C1238510iE2;
import X.C1240550iHK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1281390jLC;
import X.C1658040t8h;
import X.C2002107m4;
import X.C20058113Tk;
import X.C21600119Ym;
import X.C2209211BRs;
import X.C2209381BSj;
import X.C566560M3v;
import X.C788130Up6;
import X.C819790Vz4;
import X.InterfaceC1232080i3f;
import X.InterfaceC202449143g;
import X.InterfaceC2137908Ja;
import X.InterfaceC997803oT;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS131S0100000_44;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.activity.BasicFuncMainActivity;
import com.ss.android.ugc.aweme.compliance.business.guestmode.homepage.BFMainBottomTabView;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.maintab.FeedVideoSeekBarControlDelegate;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes40.dex */
public final class BasicFuncMainActivity extends AmeSSActivity implements InterfaceC997803oT {
    public Activity activity;
    public Disposable disposable;
    public PowerManager mPowerManager;
    public FeedVideoSeekBarControlDelegate mSeekBarControlDelegate;
    public PowerManager.WakeLock mWakeLock;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final String TAG = "BasicFuncMainActivity";

    public boolean com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onStart$___twin___() {
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final PowerManager getMPowerManager() {
        return this.mPowerManager;
    }

    public final FeedVideoSeekBarControlDelegate getMSeekBarControlDelegate() {
        return this.mSeekBarControlDelegate;
    }

    public final PowerManager.WakeLock getMWakeLock() {
        return this.mWakeLock;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    private final void acquireWakeLock() {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            wakeLock.acquire();
        }
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onStop$___twin___() {
        super.onStop();
        releaseWakeLock();
    }

    public void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onResume$___twin___() {
        super.onResume();
        getSupportFragmentManager().findFragmentByTag("feed");
        acquireWakeLock();
    }

    public final void openSearch() {
        C2002107m4.al1(this);
        SmartRouter.buildRoute(this, "//search").open();
    }

    private final void addAwemeChangeListener() {
        C2002107m4.bl1(this).observe(this, new AObjectS144S0100000_4((InterfaceC2137908Ja) new InterfaceC2137908Ja() { // from class: X.19Yl
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                if (aweme != null) {
                    GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
                    Integer numValueOf = Integer.valueOf(aweme.hashCode());
                    globalGrayManagerOp.getClass();
                    GlobalGrayManagerOp.LIZJ(numValueOf);
                }
            }
        }, 277), true);
    }

    private final void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            Intrinsics.checkNotNull(wakeLock);
            if (wakeLock.isHeld()) {
                PowerManager.WakeLock wakeLock2 = this.mWakeLock;
                Intrinsics.checkNotNull(wakeLock2);
                wakeLock2.release();
            }
        }
    }

    private final void setNavigationBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstBGInverse));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate = this.mSeekBarControlDelegate;
        if (feedVideoSeekBarControlDelegate != null) {
            feedVideoSeekBarControlDelegate.LIZIZ();
        }
        EventBusWrapper.unregister(this);
        releaseWakeLock();
    }

    private final void bindFragment() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        InterfaceC1232080i3f interfaceC1232080i3f = new InterfaceC1232080i3f() { // from class: X.19Yg
            @Override // X.InterfaceC1232080i3f
            public final boolean qT0(Aweme aweme, Fragment fragment, boolean z, Activity activity, String eventType) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                return z;
            }

            @Override // X.InterfaceC1232080i3f
            public final InterfaceC1690510tz4 Wy0() {
                return new InterfaceC1690510tz4() { // from class: X.19Yk
                    @Override // X.InterfaceC1690510tz4
                    public final boolean LIZ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
                        return !z;
                    }

                    @Override // X.InterfaceC1690510tz4
                    public final boolean LIZIZ(boolean z, boolean z2, boolean z3, boolean z4) {
                        return !z;
                    }
                };
            }
        };
        String simpleName = Reflection.getOrCreateKotlinClass(InterfaceC1232080i3f.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        c788130Up6.getClass();
        C788130Up6.LIZIZ(InterfaceC1232080i3f.class, interfaceC1232080i3f, simpleName);
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(this).g;
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
    }

    private final void prepareWakeLock() {
        if (this.mPowerManager == null) {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            this.mPowerManager = (PowerManager) systemService;
        }
        PowerManager powerManager = this.mPowerManager;
        if (powerManager != null) {
            Intrinsics.checkNotNull(powerManager);
            this.mWakeLock = powerManager.newWakeLock(26, "guestmode:wakelog");
        }
    }

    private final void setStatusBar() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 1024);
        showCustomToastStatusBar();
        try {
            StatusBarUtils.setTransparent(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.gue1.act.bas120", "sestabar", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (ToolUtils.isFlyme()) {
            StatusBarUtils.setTranslucent(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    private final void updateSecondTabName() {
        CharSequence text;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            TextView textView = (TextView) _$_findCachedViewById(R.id.qd3);
            Activity activity = this.activity;
            if (activity != null) {
                text = activity.getText(R.string.__res_0x7f111de4);
            } else {
                text = null;
            }
            textView.setText(text);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void showRefusePrivacyView() {
        String str;
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ.getClass();
        if (C819790Vz4.LJI == null) {
            C819790Vz4.LJI = C819790Vz4.LIZLLL.getString("guest_mode_enter_from", null);
            str = C819790Vz4.LJI;
        } else {
            str = C819790Vz4.LJI;
        }
        if (TextUtils.equals(str, "enter_from_privacy_dialog_refuse")) {
            _$_findCachedViewById(R.id.glh).setVisibility(0);
            _$_findCachedViewById(R.id.gl3).setVisibility(4);
            _$_findCachedViewById(R.id.gll).setVisibility(4);
            _$_findCachedViewById(R.id.gl__res_0x7f0a2eec).setVisibility(4);
            ((ImageView) _$_findCachedViewById(R.id.qek)).setVisibility(4);
            ((ImageView) _$_findCachedViewById(R.id.f_l_res_0x7f0a2c73)).setVisibility(4);
            ((ImageView) _$_findCachedViewById(R.id.f_t_res_0x7f0a2c7b)).setVisibility(0);
        }
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public final void setMPowerManager(PowerManager powerManager) {
        this.mPowerManager = powerManager;
    }

    public final void setMSeekBarControlDelegate(FeedVideoSeekBarControlDelegate feedVideoSeekBarControlDelegate) {
        this.mSeekBarControlDelegate = feedVideoSeekBarControlDelegate;
    }

    public final void setMWakeLock(PowerManager.WakeLock wakeLock) {
        this.mWakeLock = wakeLock;
    }

    public final void showExitDialog(View view) {
        GuestModeUtils.LIZJ(this);
    }

    public final void onClickSearch(View view) {
        loadSearchPlugin(new C1281390jLC("basic_func", "click", null));
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BasicFuncMainActivity basicFuncMainActivity) {
        com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(basicFuncMainActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(basicFuncMainActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.gue1.act.bas120", "com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(BasicFuncMainActivity basicFuncMainActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(basicFuncMainActivity);
        basicFuncMainActivity.com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(BasicFuncMainActivity basicFuncMainActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(basicFuncMainActivity);
        basicFuncMainActivity.com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onStart$___twin___();
    }

    public final void refreshFeed(View view) {
        AnonymousClass0362.LIZ().refreshFeedFragment(getSupportFragmentManager().findFragmentByTag("feed"), true);
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(BasicFuncMainActivity basicFuncMainActivity) {
        basicFuncMainActivity.com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(basicFuncMainActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.gue1.act.bas120", "com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private final void loadSearchPlugin(C1281390jLC c1281390jLC) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(this);
        asyncServiceFrom.setSnapshot(c1281390jLC);
        asyncServiceFrom.execute(new ALambdaS928S0100000_44(this, 83)).onFailure(AFLambdaS383S0000000_25.get$arr$(287));
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewFindViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Subscribe
    public final void onBottomTabTransParent(C1658040t8h event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            _$_findCachedViewById(R.id.bww).setBackgroundColor(0);
        } else {
            _$_findCachedViewById(R.id.bww).setBackgroundResource(R.color.ConstBGInverse);
        }
        ((BFMainBottomTabView) _$_findCachedViewById(R.id.bww)).LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, kotlin.Unit] */
    public void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onCreate$___twin___(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00dc);
        this.activity = this;
        if (bundle == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            C566560M3v c566560M3v = new C566560M3v();
            c566560M3v.c = new C0L5V((CustomizedUISeekBar) _$_findCachedViewById(R.id._4i__res_0x7f0ac61d), (RoundImageView) _$_findCachedViewById(R.id.qer), (LinearLayout) _$_findCachedViewById(R.id._4i__res_0x7f0ac61e));
            fragmentTransactionBeginTransaction.add(R.id.ggv, c566560M3v, "feed");
            fragmentTransactionBeginTransaction.commit();
            c566560M3v.setUserVisibleHint(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qd2), new ACListenerS50S0100000_13(c566560M3v, 79));
            final C21600119Ym c21600119Ym = new C21600119Ym((DoubleColorBallAnimationView) _$_findCachedViewById(R.id.gbi), _$_findCachedViewById(R.id.gmb), _$_findCachedViewById(R.id.mub), _$_findCachedViewById(R.id.f_l_res_0x7f0a2c73), _$_findCachedViewById(R.id.f_t_res_0x7f0a2c7b), _$_findCachedViewById(R.id.eti), Integer.valueOf(_$_findCachedViewById(R.id.f_l_res_0x7f0a2c73).getVisibility()), Integer.valueOf(_$_findCachedViewById(R.id.f_t_res_0x7f0a2c7b).getVisibility()));
            c566560M3v.r = new InterfaceC202449143g() { // from class: X.19Yi
                @Override // X.InterfaceC202449143g
                public final /* synthetic */ void LIZ(boolean z) {
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndRefresh() {
                    c21600119Ym.onReleaseAndRefresh();
                }

                @Override // X.InterfaceC202449143g
                public final void onReleaseAndScrollBack() {
                    c21600119Ym.onReleaseAndScrollBack();
                }

                @Override // X.InterfaceC202449143g
                public final void onRefreshFinish() {
                    Animation animation = this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb).getAnimation();
                    if (animation != null) {
                        animation.cancel();
                    }
                    ((ImageView) this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb)).setVisibility(4);
                    ((CustomizedUISeekBar) this.LIZ._$_findCachedViewById(R.id._4i__res_0x7f0ac61d)).setVisibility(8);
                    final BasicFuncMainActivity basicFuncMainActivity = this.LIZ;
                    Worker.postMain(new Runnable() { // from class: X.19Yh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            basicFuncMainActivity._$_findCachedViewById(R.id.qd2).setVisibility(0);
                        }
                    });
                    c21600119Ym.onRefreshFinish();
                    this.LIZ.showRefusePrivacyView();
                }

                @Override // X.InterfaceC202449143g
                public final void onRefreshStartManually() {
                    this.LIZ._$_findCachedViewById(R.id.qd2).setVisibility(4);
                    RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb).getWidth() / 2.0f, this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb).getHeight() / 2.0f);
                    rotateAnimation.setInterpolator(new LinearInterpolator());
                    rotateAnimation.setRepeatCount(-1);
                    rotateAnimation.setDuration(1000L);
                    rotateAnimation.setRepeatMode(1);
                    rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.19Yj
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }
                    });
                    ((ImageView) this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb)).setVisibility(0);
                    this.LIZ._$_findCachedViewById(R.id.vt__res_0x7f0a8efb).startAnimation(rotateAnimation);
                    c21600119Ym.onRefreshStartManually();
                }

                @Override // X.InterfaceC202449143g
                public final void onOverScroll(float f, float f2) {
                    c21600119Ym.onOverScroll(f, f2);
                }
            };
        }
        EventBusWrapper.register(this);
        C1240550iHK.LIZIZ();
        C1238510iE2.LIZIZ();
        AppUpdateService.LIZ().startCheckUpdateTask();
        DesktopAppServiceImpl.LJIIZILJ().LJIILLIIL();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.status_bar).getLayoutParams();
        layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
        setStatusBar();
        setNavigationBarColor();
        addAwemeChangeListener();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LocalTest.get().observeBottomTabLongClick(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(_$_findCachedViewById(R.id.gmu), new View.OnLongClickListener() { // from class: X.08Pv
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2155608Pv.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC2155608Pv viewOnLongClickListenerC2155608Pv, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC2155608Pv.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.act.BasicFuncMainActivity$onCreate$6", "com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity$onCreate$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC2155608Pv.getClass();
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                BasicFuncMainActivity basicFuncMainActivity = viewOnLongClickListenerC2155608Pv.a;
                c565630M0g.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(basicFuncMainActivity);
                abstractC21647719h2LIZ.getClass();
                abstractC21647719h2LIZ.f.setValue("USER");
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ.getClass();
        if (C819790Vz4.LJI == null) {
            C819790Vz4.LJI = C819790Vz4.LIZLLL.getString("guest_mode_enter_from", null);
            str = C819790Vz4.LJI;
        } else {
            str = C819790Vz4.LJI;
        }
        if (TextUtils.equals(str, "enter_from_privacy_dialog_refuse")) {
            showRefusePrivacyView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.glh), new ACListenerS40S0100000_2(this, 1715));
            this.disposable = C20058113Tk.LIZJ.distinct().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 84), 28));
        }
        updateSecondTabName();
        prepareWakeLock();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.FALSE;
        }
        callScope2.getCallResult();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BasicFuncMainActivity basicFuncMainActivity, Bundle bundle) {
        String name = basicFuncMainActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(basicFuncMainActivity.getSupportFragmentManager());
        }
        basicFuncMainActivity.com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(BasicFuncMainActivity basicFuncMainActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), basicFuncMainActivity.getClass().getName(), null);
        }
        return basicFuncMainActivity.com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncMainActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
