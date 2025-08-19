package com.tt.miniapphost.placeholder;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes4.dex */
public class MiniAppHostStackActivity3 extends MiniAppHostBaseActivity {
    public boolean com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapphost.placeholder.MiniAppHostBaseActivity, com.tt.miniapp.container.BaseContainerActivity
    public boolean isInHostStack() {
        return true;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapphost.placeholder.MiniAppHostBaseActivity, com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppHostStackActivity3 miniAppHostStackActivity3) {
        com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(miniAppHostStackActivity3);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppHostStackActivity3.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppHostStackActivity3", "com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MiniAppHostStackActivity3 miniAppHostStackActivity3) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(miniAppHostStackActivity3);
        miniAppHostStackActivity3.com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onResume$___twin___();
    }

    public static void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MiniAppHostStackActivity3 miniAppHostStackActivity3) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(miniAppHostStackActivity3);
        miniAppHostStackActivity3.com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onStart$___twin___();
    }

    public static void com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MiniAppHostStackActivity3 miniAppHostStackActivity3) {
        miniAppHostStackActivity3.com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppHostStackActivity3.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppHostStackActivity3", "com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_tt_miniapphost_placeholder_MiniAppHostStackActivity3_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MiniAppHostStackActivity3 miniAppHostStackActivity3, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), miniAppHostStackActivity3.getClass().getName(), null);
        }
        return miniAppHostStackActivity3.com_tt_miniapphost_placeholder_MiniAppHostStackActivity3__onKeyDown$___twin___(i, keyEvent);
    }
}
