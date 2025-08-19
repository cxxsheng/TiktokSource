package com.google.ar.core;

import X.C0QQN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C21738919vk;
import X.C21739319vo;
import X.C21739419vp;
import X.InterfaceC21738419vf;
import X.RunnableC21738019vb;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInstaller;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.ar.core.ArCoreApk;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.google.ar.core.u;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import t.TimonTransmit;

/* loaded from: classes41.dex */
public class InstallActivity extends Activity {
    public boolean finished;
    public ArCoreApk.InstallBehavior installBehavior;
    public boolean installStarted;
    public ArCoreApk.UserMessageType messageType;
    public boolean waitingForCompletion;
    public final ContextThemeWrapper themeWrapper = new ContextThemeWrapper(this, R.style.Theme.Material.Light.Dialog.Alert);
    public u lastEvent = u.CANCELLED;

    public boolean com_google_ar_core_InstallActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_google_ar_core_InstallActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_google_ar_core_InstallActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_google_ar_core_InstallActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_google_ar_core_InstallActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
    }

    @Override // android.app.Activity
    public void onResume() {
        com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private boolean isOptional() {
        if (this.installBehavior == ArCoreApk.InstallBehavior.OPTIONAL) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        finishWithFailure(new UnavailableUserDeclinedInstallationException());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (!this.finished) {
            C21739419vp.LJIIJJI.LIZIZ();
        }
        super.onDestroy();
    }

    public void closeInstaller() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, new Intent(this, (Class<?>) InstallActivity.class).setFlags(67108864));
    }

    public void com_google_ar_core_InstallActivity__onResume$___twin___() {
        super.onResume();
        if (!this.installStarted) {
            if (this.messageType == ArCoreApk.UserMessageType.USER_ALREADY_INFORMED) {
                startInstaller();
            }
        } else if (!this.finished) {
            synchronized (this) {
                u uVar = this.lastEvent;
                if (uVar == u.CANCELLED) {
                    finish();
                } else if (uVar == u.ACCEPTED) {
                    this.waitingForCompletion = true;
                } else {
                    finishWithFailure(C21739419vp.LJIIJJI.LIZ);
                }
            }
        }
    }

    private void showEducationDialog() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d00a4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.o__res_0x7f0a02ca), new C0QQN(this, 0));
        if (!isOptional()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.o__res_0x7f0a02ca).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.pa), new C0QQN(this));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.pc);
        ArCoreApk.Availability availability = ArCoreApk.Availability.UNKNOWN_ERROR;
        if (this.messageType.ordinal() != 1) {
            textView.setText(com.ss.android.ugc.aweme.R.string.__res_0x7f110101);
        } else {
            textView.setText(com.ss.android.ugc.aweme.R.string.__res_0x7f110102);
        }
    }

    public void animateToSpinner() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        final int i = (int) (displayMetrics.density * 280.0f);
        final int width = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getWidth();
        final int height = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getHeight();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, new RelativeLayout(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setMinimumWidth(i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.19vr
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
                float animatedFraction2 = valueAnimator.getAnimatedFraction();
                float f = i * animatedFraction2;
                this.d.getWindow().setLayout((int) ((width * animatedFraction) + f), (int) ((height * animatedFraction) + f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.d.getWindow()).refreshDrawableState();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.19vs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.showSpinner();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public void showSpinner() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = (int) (displayMetrics.density * 280.0f);
        getWindow().setLayout(i, i);
        RelativeLayout relativeLayout = new RelativeLayout(this.themeWrapper);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        ProgressBar progressBar = new ProgressBar(this.themeWrapper);
        progressBar.setIndeterminate(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressBar, layoutParams);
        relativeLayout.addView(progressBar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = (int) (displayMetrics.density * 30.0f);
        TextView textView = new TextView(this.themeWrapper);
        textView.setText(com.ss.android.ugc.aweme.R.string.__res_0x7f110103);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        relativeLayout.addView(textView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, relativeLayout);
        getWindow().setLayout(i, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.19vl, android.content.pm.PackageInstaller$SessionCallback] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.19vn, android.content.BroadcastReceiver] */
    public void startInstaller() {
        this.installStarted = true;
        this.lastEvent = u.CANCELLED;
        final C21738919vk c21738919vkLIZ = C21739419vp.LJIIJJI.LIZ(this);
        final C21739319vo c21739319vo = new C21739319vo(this);
        if (c21738919vkLIZ.LJII == null) {
            c21738919vkLIZ.LJI = getPackageManager().getPackageInstaller();
            ?? r1 = new PackageInstaller.SessionCallback() { // from class: X.19vl
                public final Map<Integer, PackageInstaller.SessionInfo> LIZ = new HashMap();

                @Override // android.content.pm.PackageInstaller.SessionCallback
                public final void onActiveChanged(int i, boolean z) {
                }

                @Override // android.content.pm.PackageInstaller.SessionCallback
                public final void onBadgingChanged(int i) {
                }

                @Override // android.content.pm.PackageInstaller.SessionCallback
                public final void onProgressChanged(int i, float f) {
                }

                @Override // android.content.pm.PackageInstaller.SessionCallback
                public final void onCreated(int i) {
                    PackageInstaller.SessionInfo sessionInfo = c21738919vkLIZ.LJI.getSessionInfo(i);
                    ((HashMap) this.LIZ).put(Integer.valueOf(i), sessionInfo);
                }

                @Override // android.content.pm.PackageInstaller.SessionCallback
                public final void onFinished(int i, boolean z) {
                    PackageInstaller.SessionInfo sessionInfo = (PackageInstaller.SessionInfo) ((HashMap) this.LIZ).remove(Integer.valueOf(i));
                    if (sessionInfo != null && "com.google.ar.core".equals(sessionInfo.getAppPackageName())) {
                        c21739319vo.LIZ(u.COMPLETED);
                    }
                }
            };
            c21738919vkLIZ.LJII = r1;
            c21738919vkLIZ.LJI.registerSessionCallback(r1);
        }
        if (c21738919vkLIZ.LJ == null) {
            ?? r2 = new BroadcastReceiver() { // from class: X.19vn
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    String action = intent.getAction();
                    Bundle extras = intent.getExtras();
                    if ("com.google.android.play.core.install.ACTION_INSTALL_STATUS".equals(action) && extras != null && extras.containsKey("install.status")) {
                        int i = extras.getInt("install.status");
                        if (i != 1 && i != 2 && i != 3) {
                            if (i != 4) {
                                if (i == 6) {
                                    c21739319vo.LIZ(u.CANCELLED);
                                    return;
                                }
                                return;
                            }
                            c21739319vo.LIZ(u.COMPLETED);
                            return;
                        }
                        c21739319vo.LIZ(u.ACCEPTED);
                    }
                }
            };
            c21738919vkLIZ.LJ = r2;
            c21738919vkLIZ.LJFF = this;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, r2, new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"));
        }
        try {
            c21738919vkLIZ.LJ(new RunnableC21738019vb(c21738919vkLIZ, this, c21739319vo));
        } catch (ae unused) {
            C21738919vk.LJFF(this, c21739319vo);
        }
    }

    public void finishWithFailure(Exception exc) {
        C21739419vp c21739419vp = C21739419vp.LJIIJJI;
        c21739419vp.LIZ = exc;
        c21739419vp.LIZIZ();
        this.finished = true;
        super.finish();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("didResume", true);
    }

    public static void com_google_ar_core_InstallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(InstallActivity installActivity) {
        installActivity.com_google_ar_core_InstallActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(installActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(InstallActivity installActivity) {
        com_google_ar_core_InstallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(installActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(installActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(InstallActivity installActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(installActivity);
        installActivity.com_google_ar_core_InstallActivity__onResume$___twin___();
    }

    public static void com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(InstallActivity installActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(installActivity);
        installActivity.com_google_ar_core_InstallActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        try {
            if (bundle != null) {
                finishWithFailure(new FatalException("Install activity was suspended and recreated."));
                return;
            }
            this.messageType = (ArCoreApk.UserMessageType) getIntent().getSerializableExtra("message");
            ArCoreApk.InstallBehavior installBehavior = (ArCoreApk.InstallBehavior) getIntent().getSerializableExtra("behavior");
            this.installBehavior = installBehavior;
            if (this.messageType != null && installBehavior != null) {
                setTheme(R.style.Theme.Material.Light.Dialog.Alert);
                getWindow().requestFeature(1);
                setFinishOnTouchOutside(isOptional());
                if (this.messageType == ArCoreApk.UserMessageType.USER_ALREADY_INFORMED) {
                    showSpinner();
                    return;
                }
                final AtomicReference atomicReference = new AtomicReference(ArCoreApk.Availability.UNKNOWN_CHECKING);
                C21739419vp.LJIIJJI.LIZ(this).LIZJ(this, new InterfaceC21738419vf() { // from class: X.19vj
                    @Override // X.InterfaceC21738419vf
                    public final void LIZ(ArCoreApk.Availability availability) {
                        atomicReference.set(availability);
                    }
                });
                if (((ArCoreApk.Availability) atomicReference.get()).ordinal() != 3) {
                    showEducationDialog();
                    return;
                } else {
                    finishWithFailure(new UnavailableDeviceNotCompatibleException());
                    return;
                }
            }
            finishWithFailure(new FatalException("Install activity launched without config data."));
        } catch (RuntimeException e) {
            finishWithFailure(new FatalException("Exception starting install flow", e));
        }
    }

    public static void INVOKESPECIAL_com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public void com_google_ar_core_InstallActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public static boolean com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(InstallActivity installActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), installActivity.getClass().getName(), null);
        }
        return installActivity.com_google_ar_core_InstallActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void com_google_ar_core_InstallActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(InstallActivity installActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(installActivity.getClass().getSimpleName());
        }
        installActivity.com_google_ar_core_InstallActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
