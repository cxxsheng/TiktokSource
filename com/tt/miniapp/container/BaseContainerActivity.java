package com.tt.miniapp.container;

import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.SafeBundle;
import com.tt.miniapphost.view.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseContainerActivity extends BaseActivity {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public void com_tt_miniapp_container_BaseContainerActivity__onStop$___twin___() {
        super.onStop();
    }

    public abstract boolean isInHostStack();

    public void moveBackOrFinish(int i) {
    }

    public boolean onCustomEvent(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_container_BaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void overrideActivityExitAnimation() {
        Bundle bundle;
        int i;
        Intent intent = getIntent();
        if (intent != null) {
            bundle = (Bundle) intent.getParcelableExtra("mp_launch_extra");
        } else {
            bundle = null;
        }
        SafeBundle safeBundle = new SafeBundle(bundle);
        synchronized (safeBundle) {
            i = safeBundle.a.getInt("start_up_animation_config", -1);
        }
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(this, R.anim.microapp_i_slide_in_no, R.anim.microapp_i_slide_in_bottom, 2, "app");
                    return;
                } else {
                    overridePendingTransition(R.anim.microapp_i_slide_in_no, R.anim.microapp_i_slide_out_right);
                    return;
                }
            }
            overridePendingTransition(R.anim.microapp_i_slide_in_no, R.anim.microapp_i_slide_in_bottom);
            return;
        }
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(this, R.anim.microapp_i_slide_in_no, R.anim.microapp_i_slide_in_bottom, 2, "app");
    }

    public static void com_tt_miniapp_container_BaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BaseContainerActivity baseContainerActivity) {
        baseContainerActivity.com_tt_miniapp_container_BaseContainerActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(baseContainerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.con.bas215", "com_tt_miniapp_container_BaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void overrideActivityInAnimation(boolean z, boolean z2) {
        Bundle bundle;
        int i;
        if (!z) {
            Intent intent = getIntent();
            if (intent != null) {
                bundle = (Bundle) intent.getParcelableExtra("mp_launch_extra");
            } else {
                bundle = null;
            }
            SafeBundle safeBundle = new SafeBundle(bundle);
            synchronized (safeBundle) {
                i = safeBundle.a.getInt("start_up_animation_config", -1);
            }
            if (i != -1) {
                if (i != 0) {
                    if (i != 1) {
                        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(this, R.anim.microapp_i_slide_in_top, R.anim.microapp_i_slide_in_no, 1, "app");
                        return;
                    } else {
                        overridePendingTransition(R.anim.microapp_i_slide_in_right, R.anim.microapp_i_slide_in_no);
                        return;
                    }
                }
                overridePendingTransition(R.anim.microapp_i_slide_in_top, R.anim.microapp_i_slide_in_no);
                return;
            }
            ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).overridePendingTransition(this, R.anim.microapp_i_slide_in_top, R.anim.microapp_i_slide_in_no, 1, "app");
        }
    }
}
