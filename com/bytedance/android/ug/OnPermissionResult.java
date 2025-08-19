package com.bytedance.android.ug;

import X.C0X1W;
import Y.ACListenerS562S0100000_42;
import android.app.Activity;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes38.dex */
public abstract class OnPermissionResult {
    public void onSuccess() {
    }

    public void onFailed() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            CrashlyticsWrapper.log(5, "UGFileUtils", "current Activity null, return.");
            return;
        }
        if (!(validTopActivity instanceof AppCompatActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current Activity is ");
            sb.append(validTopActivity.getComponentName());
            sb.append(", ot AppCompatActivity, return.");
            CrashlyticsWrapper.log(5, "UGFileUtils", StringBuilderCache.release(sb));
            return;
        }
        if (Build.VERSION.SDK_INT < 33 && ActivityCompat.shouldShowRequestPermissionRationale(validTopActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            CrashlyticsWrapper.log(5, "UGFileUtils", "not refused, no need to open setting activity.");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(validTopActivity, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS562S0100000_42(validTopActivity, 3)));
        }
    }
}
