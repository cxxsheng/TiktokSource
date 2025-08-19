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
public class MiniAppChildProcessMultiInsTransInHostStackActivity0 extends MiniAppChildProcessMultiInsTransInHostStackActivity {
    public boolean com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onResume$___twin___() {
        super.onResume();
    }

    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsTransInHostStackActivity, com.tt.miniapp.container.MiniAppTranslucentActivity, com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppChildProcessMultiInsTransInHostStackActivity0 miniAppChildProcessMultiInsTransInHostStackActivity0) {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(miniAppChildProcessMultiInsTransInHostStackActivity0);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppChildProcessMultiInsTransInHostStackActivity0.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppChildProcessMultiInsTransInHostStackActivity0", "com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MiniAppChildProcessMultiInsTransInHostStackActivity0 miniAppChildProcessMultiInsTransInHostStackActivity0) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(miniAppChildProcessMultiInsTransInHostStackActivity0);
        miniAppChildProcessMultiInsTransInHostStackActivity0.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onResume$___twin___();
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MiniAppChildProcessMultiInsTransInHostStackActivity0 miniAppChildProcessMultiInsTransInHostStackActivity0) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(miniAppChildProcessMultiInsTransInHostStackActivity0);
        miniAppChildProcessMultiInsTransInHostStackActivity0.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onStart$___twin___();
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MiniAppChildProcessMultiInsTransInHostStackActivity0 miniAppChildProcessMultiInsTransInHostStackActivity0) {
        miniAppChildProcessMultiInsTransInHostStackActivity0.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppChildProcessMultiInsTransInHostStackActivity0.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppChildProcessMultiInsTransInHostStackActivity0", "com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MiniAppChildProcessMultiInsTransInHostStackActivity0 miniAppChildProcessMultiInsTransInHostStackActivity0, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), miniAppChildProcessMultiInsTransInHostStackActivity0.getClass().getName(), null);
        }
        return miniAppChildProcessMultiInsTransInHostStackActivity0.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity0__onKeyDown$___twin___(i, keyEvent);
    }
}
