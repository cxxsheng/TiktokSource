package com.bytedance.common.wschannel.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;

/* loaded from: classes3.dex */
public class RomVersionParamHelper {
    public static final SystemPropertiesProxy sPropertiesProxy = new SystemPropertiesProxy();

    public static boolean isMIUI12() {
        if (!ToolUtils.isMiui()) {
            return false;
        }
        try {
            if (Integer.parseInt(getSystemProperty("ro.miui.ui.version.name").substring(1)) < 12) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.RomVersionParamHelper", "isMIUI12", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String getSystemProperty(String str) {
        return sPropertiesProxy.get(str);
    }
}
