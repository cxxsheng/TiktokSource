package com.ss.android.ugc.aweme.lancet;

import X.C21572219Nt;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;

/* loaded from: classes40.dex */
public class ResourceLancet {
    public static void displayToast(Context context, int i) {
        String string;
        if (context == null) {
            return;
        }
        if (SettingManager.inst().getGlobalTips() != null) {
            string = AwemeSettings.GlobalTips.buildGlobalTipsMap(SettingManager.inst().getGlobalTips()).get(i);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = context.getString(i);
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            C21572219Nt c21572219Nt = new C21572219Nt();
            c21572219Nt.LIZ(context, string);
            try {
                Toast toast = c21572219Nt.LIZ;
                if (toast != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.toa.dmt5", "s", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        DmtToast.makeNeutralToast(context, string).show();
    }
}
