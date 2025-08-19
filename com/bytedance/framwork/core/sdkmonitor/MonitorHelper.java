package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import com.bytedance.framwork.core.sdklib.util.ProcessUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes21.dex */
public class MonitorHelper {
    public static String sProcessName;
    public static String sShortProcessName;

    public static String getProcessName(Context context) {
        if (sProcessName == null) {
            sProcessName = ProcessUtils.getCurProcessName(context);
        }
        return sProcessName;
    }

    public static String getShortProcessName(Context context) {
        if (sShortProcessName == null) {
            String strReplace = ProcessUtils.getCurProcessName(context).replace(context.getPackageName(), "p").replace(Constants.COLON_SEPARATOR, "_");
            sShortProcessName = strReplace;
            sShortProcessName = strReplace.replace(".", "_");
        }
        return sShortProcessName;
    }
}
