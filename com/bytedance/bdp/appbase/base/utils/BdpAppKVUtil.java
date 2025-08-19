package com.bytedance.bdp.appbase.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.bdpbase.manager.BdpManager;

/* loaded from: classes4.dex */
public class BdpAppKVUtil {
    public static BdpAppKVUtil LIZ;

    public static BdpAppKVUtil getInstance() {
        if (LIZ == null) {
            synchronized (BdpAppKVUtil.class) {
                if (LIZ == null) {
                    LIZ = new BdpAppKVUtil();
                }
            }
        }
        return LIZ;
    }

    public SharedPreferences getProcessSafeSp(Context context, String str) {
        return ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(context, str);
    }

    public SharedPreferences getSharedPreferences(Context context, String str) {
        return ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getSharedPreferences(context, str);
    }
}
