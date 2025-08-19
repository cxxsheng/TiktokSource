package com.tt.miniapphost.placeholder;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.container.MiniAppBaseContainerActivity;
import com.tt.miniapp.container.TranslucentHelper;

/* loaded from: classes4.dex */
public class MiniAppChildProcessMultiInsInHostStackActivity extends MiniAppBaseContainerActivity {
    public void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsInHostStackActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity
    public boolean isInHostStack() {
        return true;
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity, com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.tt.miniapp.container.MiniAppBaseContainerActivity
    public boolean useTransparentConvert() {
        return TranslucentHelper.INSTANCE.getUseTransparentConvert();
    }

    public static void com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MiniAppChildProcessMultiInsInHostStackActivity miniAppChildProcessMultiInsInHostStackActivity) {
        miniAppChildProcessMultiInsInHostStackActivity.com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsInHostStackActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(miniAppChildProcessMultiInsInHostStackActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.pla20.MiniAppChildProcessMultiInsInHostStackActivity", "com_tt_miniapphost_placeholder_MiniAppChildProcessMultiInsInHostStackActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
