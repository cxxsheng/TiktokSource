package com.ss.android.socialbase.appdownloader.view;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceManager;
import com.ss.android.socialbase.appdownloader.service.IDownloadHandlerService;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;

/* loaded from: classes3.dex */
public class DownloadHandleNotificationActivity extends Activity {
    public static final String[] NOTIFICATION_PERMISSION = {"android.permission.POST_NOTIFICATIONS"};

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_1303675018_android_app_Activity_onRequestPermissionsResult_super(Activity activity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, activity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, activity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(1303675018);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "android/app/Activity", "onRequestPermissionsResult", activity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public boolean com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private void requestNotificationPermission() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(this, NOTIFICATION_PERMISSION, 1000);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.DownloadHandleNotificationActivity", "requestNotificationPermission", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadNotificationJumpActivity", "requestNotificationPermission", "Error:" + th);
        }
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(DownloadHandleNotificationActivity downloadHandleNotificationActivity) {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(downloadHandleNotificationActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(downloadHandleNotificationActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.DownloadHandleNotificationActivity", "com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(DownloadHandleNotificationActivity downloadHandleNotificationActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(downloadHandleNotificationActivity);
        downloadHandleNotificationActivity.com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onResume$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(DownloadHandleNotificationActivity downloadHandleNotificationActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(downloadHandleNotificationActivity);
        downloadHandleNotificationActivity.com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onStart$___twin___();
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(DownloadHandleNotificationActivity downloadHandleNotificationActivity) {
        downloadHandleNotificationActivity.com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(downloadHandleNotificationActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.v.DownloadHandleNotificationActivity", "com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int intExtra;
        INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION".equals(intent.getAction())) {
            requestNotificationPermission();
        } else {
            if (DownloadUtils.optimizeMultiProcess() && (intExtra = intent.getIntExtra("extra_notification_pid", -1)) != -1 && intExtra != DownloadUtils.getPid()) {
                Intent intent2 = new Intent();
                intent2.setAction(intent.getAction());
                intent2.putExtras(intent.getExtras());
                sendBroadcast(intent2);
                finish();
                return;
            }
            ((IDownloadHandlerService) AppDownloadServiceManager.getService(IDownloadHandlerService.class)).onStartCommand(getApplicationContext(), intent);
        }
        finish();
    }

    public static void INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.v.DownloadHandleNotificationActivity", "INVOKESPECIAL_com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(DownloadHandleNotificationActivity downloadHandleNotificationActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), downloadHandleNotificationActivity.getClass().getName(), null);
        }
        return downloadHandleNotificationActivity.com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_1303675018_android_app_Activity_onRequestPermissionsResult_super(this, i, strArr, iArr);
        if (i == 1000 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadNotificationJumpActivity", "onRequestPermissionsResult", "Notification Permission grant");
            }
        } else {
            if (!Logger.debug()) {
                return;
            }
            Logger.globalDebug("DownloadNotificationJumpActivity", "onRequestPermissionsResult", "Notification Permission denied");
        }
    }

    public static void com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(DownloadHandleNotificationActivity downloadHandleNotificationActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        downloadHandleNotificationActivity.com_ss_android_socialbase_appdownloader_view_DownloadHandleNotificationActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }
}
