package com.bytedance.bdp.bdpplatform.helper;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;

/* loaded from: classes4.dex */
public class BdpLogHelper {
    public static String LIZ = "";

    public static boolean LIZIZ() {
        if (TextUtils.isEmpty(LIZ)) {
            LIZ = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getChannel();
        }
        return "local_test".equals(LIZ);
    }

    public static void LIZ(String str, String str2) {
        if (!BdpManager.getInst().isDebugMode()) {
            LIZIZ();
        }
        ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).i(str, str2);
    }

    public static void e(String str, String str2) {
        if (!BdpManager.getInst().isDebugMode()) {
            LIZIZ();
        }
        ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e(str, str2);
    }
}
