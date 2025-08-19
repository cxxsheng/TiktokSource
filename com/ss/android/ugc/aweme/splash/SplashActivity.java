package com.ss.android.ugc.aweme.splash;

import X.AbstractC1270880j4F;
import X.C01Z8;
import X.C1259950imc;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1268670j0g;
import X.C1270020j2r;
import X.C1270110j30;
import X.C1277020jE9;
import X.C1289400jY7;
import X.C997103oM;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.service.MainLooperOptService;
import com.ss.android.ugc.aweme.legoImp.task.LogLaunchModeTask;
import com.ss.android.ugc.aweme.legoImp.task.MobLaunchEventTask;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.requesttask.p0.FeedPreloadRequest;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes21.dex */
public class SplashActivity extends FragmentActivity implements WeakHandler.IHandler {
    public static ConfirmWelcomeType sConfirmWelcomeType = ConfirmWelcomeType.FULL_SCREEN_WELCOME;
    public static boolean sShowWelcomeCheckBox;
    public boolean isFirstShow;
    public Dialog mDialog;
    public boolean mDirectlyGoMain;
    public final Handler mHandler;
    public boolean mInited;
    public boolean mJumped;
    public C1270110j30 mSubmitPreloadHelper;
    public boolean mTrackSession;
    public volatile boolean mAlive = true;
    public boolean mFirstResume = true;
    public boolean mAllowAd = true;

    public boolean com_ss_android_ugc_aweme_splash_SplashActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void doInit() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_splash_SplashActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    public void onDialogShowOrDismiss(DialogInterface dialogInterface, boolean z) {
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public boolean quickLaunch() {
        return false;
    }

    private void hotStartIntercept() {
        isHotStart();
    }

    public void com_ss_android_ugc_aweme_splash_SplashActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_splash_SplashActivity__onStop$___twin___() {
        super.onStop();
    }

    public void tryShowAdAndGoNext() {
        goMainActivity();
    }

    public void goMainActivity() {
        goMainActivity(null);
    }

    public void tryInit() {
        if (!this.mInited) {
            doInit();
            this.mInited = true;
        }
    }

    public void tryShowShortCutDlg() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_splash_try_show_ad_duration", false);
        tryShowAdAndGoNext();
        c1259950imc.LJI("method_splash_try_show_ad_duration", false);
    }

    public static boolean enableSplashLaunchFix() {
        try {
            return C01Z8.LIZIZ.LIZ.getEnableSplashLaunchFix().booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.spl26", "enasplaufix", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        QmiHandler.removeMessages2(this.mHandler, 100);
        this.mAlive = false;
        super.onDestroy();
    }

    public SplashActivity() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "SplashActivity_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mDialog = null;
        this.mSubmitPreloadHelper = new C1270110j30();
    }

    private boolean isHotStart() {
        Intent intent = getIntent();
        if (isTaskRoot() && intent != null && intent.hasCategory("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intent.getAction())) {
            return true;
        }
        return false;
    }

    private void submitPreload() {
        C1270110j30 c1270110j30 = this.mSubmitPreloadHelper;
        if (!c1270110j30.LIZ) {
            c1270110j30.LIZ = true;
            Lego lego = Lego.INSTANCE;
            Lego.RequestTransaction requestTransaction = lego.requestTransaction();
            requestTransaction.addRequest((LegoRequest) new FeedPreloadRequest());
            requestTransaction.commit();
            C1259950imc c1259950imc = C997103oM.LIZ;
            if (c1259950imc.LJ) {
                c1259950imc.LIZLLL("feed_lego_add_to_request", false);
            }
            BootMessageScheduler.LIZIZ = true;
            if (!BootMessageScheduler.LIZLLL) {
                ((MainLooperOptService) lego.getService(MainLooperOptService.class)).LJIIIZ(BootMessageScheduler.WatchState.WATCH_ACTIVITY);
            }
        }
    }

    private void mobLaunchMob() {
        Uri data;
        String queryParameter;
        try {
            Intent intent = getIntent();
            if (intent != null) {
                data = intent.getData();
                boolean booleanExtra = getIntent().getBooleanExtra("from_notification", false);
                if (data == null) {
                    queryParameter = "";
                } else {
                    queryParameter = data.getQueryParameter("gd_label");
                }
                if (booleanExtra || queryParameter != null) {
                    Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                    taskTransaction.addTask((LegoTask) new LogLaunchModeTask(data, ""));
                    taskTransaction.commit();
                    C1270020j2r.LIZ().LIZIZ = false;
                    return;
                }
            } else {
                data = null;
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("launch_app");
            mobClickObtain.setLabelName("enter_launch");
            MobClickHelper.onEvent(mobClickObtain);
            Lego.TaskTransaction taskTransaction2 = Lego.INSTANCE.taskTransaction();
            taskTransaction2.addTask((LegoTask) new LogLaunchModeTask(data, ""));
            taskTransaction2.commit();
            C1270020j2r.LIZ().LIZIZ = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.spl26", "mlaum", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void reportLaunchTime() {
        long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        int iLIZ = C1268670j0g.LIZ();
        C1277020jE9 c1277020jE9LIZ = AbstractC1270880j4F.LIZ();
        int i = c1277020jE9LIZ.LIZ;
        boolean z = true;
        if (i == -1 || i == 0 || i == 1) {
            c1277020jE9LIZ.LIZ = (int) AppContextManager.INSTANCE.getBussinessVersionCode();
        }
        int i2 = c1277020jE9LIZ.LIZ;
        if (iLIZ == i2) {
            z = false;
        }
        if (C1270020j2r.LIZ().LIZ) {
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask((LegoTask) new MobLaunchEventTask(z, jCurrentTimeMillis));
            taskTransaction.commit();
        }
        if (iLIZ == 0) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "app_setting", 0).edit();
            editorEdit.putInt("last_version_code", i2);
            SharedPrefsEditorCompat.apply(editorEdit);
        }
    }

    public void com_ss_android_ugc_aweme_splash_SplashActivity__onResume$___twin___() {
        Bundle extras;
        C997103oM.LIZ.LJ = false;
        C1289400jY7.LIZ();
        super.onResume();
        if (this.mDirectlyGoMain) {
            goMainActivity();
            return;
        }
        Intent intent = getIntent();
        if (this.mFirstResume && !this.mJumped) {
            this.mFirstResume = false;
            if (intent != null && (extras = intent.getExtras()) != null && extras.getBoolean("from_notification")) {
                MobClickCombiner.onEvent(this, "more_tab", "notify_click");
                MobClickCombiner.onEvent(this, "apn", "recall");
            }
            if (quickLaunch()) {
                goMainActivity();
            }
        }
    }

    public Intent getMainIntent() {
        Intent intent = getIntent();
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(335544320);
        if (intent != null) {
            intent2.setAction(intent.getAction());
            Set<String> categories = intent.getCategories();
            if (!CollectionUtils.isEmpty(categories)) {
                Iterator<String> it = categories.iterator();
                while (it.hasNext()) {
                    intent2.addCategory(it.next());
                }
            }
            if (intent.getExtras() != null) {
                intent2.putExtras(intent.getExtras());
            }
        }
        return intent2;
    }

    public static void com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(SplashActivity splashActivity) {
        com_ss_android_ugc_aweme_splash_SplashActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(splashActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(splashActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spl.spl26", "com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(SplashActivity splashActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(splashActivity);
        splashActivity.com_ss_android_ugc_aweme_splash_SplashActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(SplashActivity splashActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(splashActivity);
        splashActivity.com_ss_android_ugc_aweme_splash_SplashActivity__onStart$___twin___();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (this.mAlive && message.what == 100) {
            goMainActivity(message.getData());
        }
    }

    public static void com_ss_android_ugc_aweme_splash_SplashActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(SplashActivity splashActivity) {
        splashActivity.com_ss_android_ugc_aweme_splash_SplashActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(splashActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spl.spl26", "com_ss_android_ugc_aweme_splash_SplashActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void goMainActivity(Bundle bundle) {
        submitPreload();
        QmiHandler.removeMessages2(this.mHandler, 100);
        if (this.mJumped) {
            return;
        }
        this.mJumped = true;
        if (!this.mAlive) {
            return;
        }
        Intent mainIntent = getMainIntent();
        if (bundle != null) {
            mainIntent.putExtra("extra_splash_data", bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, mainIntent);
        if (!isFinishing()) {
            finish();
        }
    }

    public void com_ss_android_ugc_aweme_splash_SplashActivity__onCreate$___twin___(Bundle bundle) {
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZJ(this);
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LJI("cold_boot_application_to_splash", true);
        c1259950imc.LIZLLL("cold_boot_splash_duration", true);
        HomepageComplexServiceImpl.LIZ().LJIJ(this);
        c1259950imc.LIZLLL("method_splash_super_duration", false);
        setTheme(R.style.__res_0x7f12055f);
        super.onCreate(bundle);
        c1259950imc.LJI("method_splash_super_duration", false);
        SplashAdServices.getSplashAdService().LJIJI(this);
        if (getIntent() != null && TextUtils.equals(getIntent().getAction(), "android.intent.action.MAIN") && getIntent().getCategories() != null && getIntent().getCategories().size() > 0 && getIntent().getCategories().contains("android.intent.category.LAUNCHER") && !isTaskRoot() && AppMonitor.INSTANCE.isAppHot() && enableSplashLaunchFix()) {
            CrashlyticsWrapper.log(4, "SplashActivity", "finish SplashActivity directly");
            finish();
            return;
        }
        if (!isTaskRoot()) {
            goMainActivity();
            return;
        }
        this.mAlive = true;
        this.mFirstResume = true;
        this.mJumped = false;
        reportLaunchTime();
        mobLaunchMob();
        C1270020j2r.LIZ().LIZ = false;
        HomepageComplexServiceImpl.LIZ().LJIIIZ();
        if (sConfirmWelcomeType == ConfirmWelcomeType.NO_WELCOME) {
            this.mTrackSession = true;
            tryInit();
        }
        hotStartIntercept();
        if (!this.mJumped) {
            tryInit();
            if (!quickLaunch()) {
                tryShowShortCutDlg();
            }
        }
        HomepageComplexServiceImpl.LIZ().LJIILL();
        c1259950imc.LJI("cold_boot_splash_duration", true);
        c1259950imc.LIZLLL("cold_boot_splash_to_main", true);
    }

    public static void com_ss_android_ugc_aweme_splash_SplashActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(SplashActivity splashActivity, Bundle bundle) {
        String name = splashActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(splashActivity.getSupportFragmentManager());
        }
        splashActivity.com_ss_android_ugc_aweme_splash_SplashActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_ss_android_ugc_aweme_splash_SplashActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(SplashActivity splashActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), splashActivity.getClass().getName(), null);
        }
        return splashActivity.com_ss_android_ugc_aweme_splash_SplashActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
