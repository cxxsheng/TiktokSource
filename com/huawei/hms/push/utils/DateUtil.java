package com.huawei.hms.push.utils;

import O.O;
import com.huawei.hms.support.log.HMSLog;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class DateUtil {
    public static String parseMilliSecondToString(Long l) {
        if (l == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(l);
        } catch (Exception e) {
            HMSLog.e("DateUtil", "parseMilliSecondToString Exception.", e);
            return null;
        }
    }

    public static long parseUtcToMillisecond(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String strSubstring = str.substring(0, str.indexOf("."));
        String strSubstring2 = str.substring(str.indexOf("."));
        new StringBuilder();
        String strC = O.C(strSubstring2.substring(0, 4), "Z");
        new StringBuilder();
        return simpleDateFormat.parse(O.C(strSubstring, strC)).getTime();
    }
}
