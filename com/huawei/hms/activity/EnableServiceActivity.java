package com.huawei.hms.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes53.dex */
public class EnableServiceActivity extends Activity {
    public boolean com_huawei_hms_activity_EnableServiceActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_huawei_hms_activity_EnableServiceActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_huawei_hms_activity_EnableServiceActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_huawei_hms_activity_EnableServiceActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d00f7);
    }

    public static void com_huawei_hms_activity_EnableServiceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(EnableServiceActivity enableServiceActivity) {
        enableServiceActivity.com_huawei_hms_activity_EnableServiceActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(enableServiceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(EnableServiceActivity enableServiceActivity) {
        com_huawei_hms_activity_EnableServiceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(enableServiceActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(enableServiceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(EnableServiceActivity enableServiceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(enableServiceActivity);
        enableServiceActivity.com_huawei_hms_activity_EnableServiceActivity__onResume$___twin___();
    }

    public static void com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(EnableServiceActivity enableServiceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(enableServiceActivity);
        enableServiceActivity.com_huawei_hms_activity_EnableServiceActivity__onStart$___twin___();
    }

    public static void INVOKESPECIAL_com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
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

    public static boolean com_huawei_hms_activity_EnableServiceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(EnableServiceActivity enableServiceActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), enableServiceActivity.getClass().getName(), null);
        }
        return enableServiceActivity.com_huawei_hms_activity_EnableServiceActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
