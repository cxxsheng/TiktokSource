package com.huawei.hms.push;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes3.dex */
public class b {
    public static byte[] a(Bundle bundle, String str) {
        try {
            byte[] byteArray = bundle.getByteArray(str);
            if (byteArray == null) {
                return new byte[0];
            }
            return byteArray;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getByteArray exception");
            sb.append(e.getMessage());
            HMSLog.i("BundleUtil", StringBuilderCache.release(sb));
            return new byte[0];
        }
    }

    public static String b(Bundle bundle, String str) {
        try {
            return bundle.getString(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString exception");
            sb.append(e.getMessage());
            HMSLog.i("BundleUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static String c(Bundle bundle, String str) {
        try {
            String string = bundle.getString(str);
            if (string == null) {
                return "";
            }
            return string;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString exception");
            sb.append(e.getMessage());
            HMSLog.i("BundleUtil", StringBuilderCache.release(sb));
            return "";
        }
    }
}
