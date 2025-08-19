package com.bytedance.android.livesdk.log;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes51.dex */
public class LiveAssetLogger {
    public static void logMsgError(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("asset_id", str2);
        }
        LiveTraceLogger.inst().LJI("ttlive_asset", map);
    }
}
