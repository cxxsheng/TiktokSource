package com.bytedance.ttcjpaysdk.code.common.service;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.common.util.CJReferrerUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CJCodeCommonInnerServiceImpl implements CJCodeCommonInnerService {
    @Override // com.bytedance.ttcjpaysdk.code.common.service.CJCodeCommonInnerService
    public final String getReferrer(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            if (Build.VERSION.SDK_INT <= 29) {
                String[] strArrLIZJ = CJReferrerUtil.LIZJ(activity);
                String str = (String) CJReferrerUtil.LIZ(activity);
                if (strArrLIZJ != null) {
                    for (String str2 : strArrLIZJ) {
                        if (TextUtils.equals(str2, str)) {
                            return str2;
                        }
                    }
                    return strArrLIZJ[0];
                }
            }
            return (String) CJReferrerUtil.LIZ(activity);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttcjpaysdk.code.com.uti.CJReferrerUtil", "reflectGetSecurityReferrer", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
