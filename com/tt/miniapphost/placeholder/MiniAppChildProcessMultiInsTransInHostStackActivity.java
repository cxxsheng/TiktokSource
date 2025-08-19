package com.tt.miniapphost.placeholder;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.container.MiniAppTranslucentActivity;

/* loaded from: classes4.dex */
public class MiniAppChildProcessMultiInsTransInHostStackActivity extends MiniAppTranslucentActivity {
    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.container.MiniAppTranslucentActivity, com.tt.miniapp.container.BaseContainerActivity
    public boolean isInHostStack() {
        return true;
    }

    @Override // com.tt.miniapp.container.MiniAppTranslucentActivity, com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppChildProcessMultiInsTransInHostStackActivity miniAppChildProcessMultiInsTransInHostStackActivity) {
        miniAppChildProcessMultiInsTransInHostStackActivity.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppChildProcessMultiInsTransInHostStackActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppChildProcessMultiInsTransInHostStackActivity", "com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsTransInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
