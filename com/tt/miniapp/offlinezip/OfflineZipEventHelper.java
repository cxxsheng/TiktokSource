package com.tt.miniapp.offlinezip;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;

/* loaded from: classes30.dex */
public class OfflineZipEventHelper {
    public static void mpOfflineZipUse(String str, String str2, int i, String str3, String str4, String str5) {
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_offline_zip_use", null);
        builder.kv("module_name", str);
        builder.kv("result_type", str2);
        builder.kv("md5", str3);
        builder.kv("is_local", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str4)) {
            builder.kv("version", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            builder.kv("_param_for_special", str5);
        }
        builder.flush();
    }

    public static void mpOfflineZipUpdate(String str, String str2, int i, String str3, int i2, String str4) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_offline_zip_update", (IAppInfo) null);
        builder.kv("module_name", str);
        builder.kv("md5", str2);
        if (i2 >= 0) {
            builder.kv("duration", Integer.valueOf(i2));
        }
        if (i != -1) {
            builder.kv("error_code", Integer.valueOf(i));
        }
        if (!TextUtils.isEmpty(str3)) {
            builder.kv("error_msg", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            builder.kv("version", str4);
        }
        builder.build().flush();
    }
}
