package com.tt.miniapp.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tt.miniapp.util.ActivityUtil;

/* loaded from: classes53.dex */
public class MoveHostFrontActivity extends Activity {
    public static String TAG = "MoveHostFrontActivity";

    public boolean com_tt_miniapp_activity_MoveHostFrontActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_activity_MoveHostFrontActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_activity_MoveHostFrontActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_tt_miniapp_activity_MoveHostFrontActivity__onResume$___twin___() {
        super.onResume();
        if (!isFinishing()) {
            BdpLogger.i(TAG, "finish onResume");
            finish();
        }
    }

    public static void com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MoveHostFrontActivity moveHostFrontActivity) {
        com_tt_miniapp_activity_MoveHostFrontActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(moveHostFrontActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(moveHostFrontActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.act.MoveHostFrontActivity", "com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MoveHostFrontActivity moveHostFrontActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(moveHostFrontActivity);
        moveHostFrontActivity.com_tt_miniapp_activity_MoveHostFrontActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MoveHostFrontActivity moveHostFrontActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(moveHostFrontActivity);
        moveHostFrontActivity.com_tt_miniapp_activity_MoveHostFrontActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        if (ActivityUtil.isMoveActivityToFrontSilentIntent(getIntent())) {
            ActivityUtil.changeToSilentHideActivityAnimation(this);
        }
    }

    public static void com_tt_miniapp_activity_MoveHostFrontActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MoveHostFrontActivity moveHostFrontActivity) {
        moveHostFrontActivity.com_tt_miniapp_activity_MoveHostFrontActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(moveHostFrontActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.act.MoveHostFrontActivity", "com_tt_miniapp_activity_MoveHostFrontActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0 && !isFinishing()) {
            BdpLogger.i(TAG, "finish onTouch");
            finish();
        }
        return super.onTouchEvent(motionEvent);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.act.MoveHostFrontActivity", "INVOKESPECIAL_com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static boolean com_tt_miniapp_activity_MoveHostFrontActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MoveHostFrontActivity moveHostFrontActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), moveHostFrontActivity.getClass().getName(), null);
        }
        return moveHostFrontActivity.com_tt_miniapp_activity_MoveHostFrontActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
