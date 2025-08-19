package com.bytedance.android.livesdk.padutils;

import X.C936980aNh;
import X.InterfaceC289920BHv;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;

/* loaded from: classes52.dex */
public final class PadOrientationHelperKt {
    public static final void centerToast(String str) {
        Context context;
        InterfaceC289920BHv interfaceC289920BHvLJ = C936980aNh.LJ();
        if (interfaceC289920BHvLJ != null && (context = interfaceC289920BHvLJ.getContext()) != null && !TextUtils.isEmpty(str)) {
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            if (iMiddlewareHostApp != null) {
                iMiddlewareHostApp.centerToast(context, str, 0);
                return;
            }
            Toast toastMakeText = Toast.makeText(context, str, 0);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }
}
