package com.huawei.hms.framework.common.grs;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.StringUtils;
import java.util.Locale;

/* loaded from: classes3.dex */
public class GrsUtils {
    public static boolean isGRSSchema(String str) {
        if (str != null && str.startsWith("grs://")) {
            return true;
        }
        return false;
    }

    public static String[] parseParams(String str) {
        if (str.endsWith("/")) {
            str = StringUtils.substring(str, str.indexOf("grs://"), str.length() - 1);
        }
        return parseGRSSchema(str);
    }

    public static String[] parseGRSSchema(String str) {
        String[] strArrSplit = StringUtils.substring(str, str.toLowerCase(Locale.ENGLISH).indexOf("grs://") + 6).split("/", 3);
        if (strArrSplit.length == 1) {
            return new String[]{strArrSplit[0], "ROOT"};
        }
        return strArrSplit;
    }

    public static String fixResult(String[] strArr, String str) {
        if (strArr.length > 2) {
            if (str.endsWith("/")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(strArr[2]);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("/");
            sb2.append(strArr[2]);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }
}
