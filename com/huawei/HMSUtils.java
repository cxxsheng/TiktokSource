package com.huawei;

import X.C0HZA;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;

/* loaded from: classes3.dex */
public class HMSUtils {
    public static int isHuaweiMobileServicesAvailable(Context context) {
        return HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context);
    }

    public static boolean isHMSAvailable(Context context) {
        int iIsHuaweiMobileServicesAvailable = isHuaweiMobileServicesAvailable(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHMSAvailableCode = ");
        sb.append(iIsHuaweiMobileServicesAvailable);
        C0HZA.LJI("HWPush", StringBuilderCache.release(sb));
        if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) == 0) {
            return true;
        }
        return false;
    }
}
