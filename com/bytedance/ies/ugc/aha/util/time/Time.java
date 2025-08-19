package com.bytedance.ies.ugc.aha.util.time;

import X.C1281640jLb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class Time {
    public static final Time LIZ = new Time();
    public static final C1281640jLb LIZIZ = new ThreadLocal<Map<String, ? extends SimpleDateFormat>>() { // from class: X.0jLb
        @Override // java.lang.ThreadLocal
        public final Map<String, ? extends SimpleDateFormat> initialValue() {
            return new HashMap();
        }
    };
    public static final String[] LIZJ = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};
    public static final int[] LIZLLL = {20, 19, 21, 21, 21, 22, 23, 23, 23, 24, 23, 22};
    public static final String[] LJ = {"水瓶座", "双鱼座", "白羊座", "金牛座", "双子座", "巨蟹座", "狮子座", "处女座", "天秤座", "天蝎座", "射手座", "魔羯座"};

    public static long LIZJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static SimpleDateFormat LIZIZ(String pattern) {
        SimpleDateFormat simpleDateFormat;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Map<String, ? extends SimpleDateFormat> map = LIZIZ.get();
        Map mutableMap = null;
        if (map == null || (mutableMap = MapsKt__MapsKt.toMutableMap(map)) == null || (simpleDateFormat = (SimpleDateFormat) mutableMap.get(pattern)) == null) {
            simpleDateFormat = new SimpleDateFormat(pattern);
            if (mutableMap != null) {
                mutableMap.put(pattern, simpleDateFormat);
            }
        }
        return simpleDateFormat;
    }

    public static String LIZ(String str, DateFormat format) throws ParseException {
        Date date;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            date = format.parse(str);
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.tim19.Time", "string2Date", "java/text/ParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            date = null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return LIZJ[calendar.get(1) % 12];
    }

    public static String LIZLLL(String str, DateFormat format) throws ParseException {
        Date date;
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            date = format.parse(str);
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.tim19.Time", "string2Date", "java/text/ParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            date = null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i = calendar.get(2) + 1;
        int i2 = calendar.get(5);
        String[] strArr = LJ;
        int i3 = i - 1;
        if (i2 < LIZLLL[i3]) {
            i3 = (i + 10) % 12;
        }
        return strArr[i3];
    }

    public final String millis2FitTimeSpan(long j, int i) {
        if (i <= 0) {
            return null;
        }
        int iMin = Math.min(i, 5);
        String[] strArr = {"天", "小时", "分钟", "秒", "毫秒"};
        if (j == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(strArr[iMin - 1]);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder();
        if (j < 0) {
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            j = -j;
        }
        int[] iArr = {86400000, 3600000, 60000, 1000, 1};
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = iArr[i2];
            if (j >= i3) {
                long j2 = j / i3;
                j -= i3 * j2;
                sb2.append(j2);
                sb2.append(strArr[i2]);
            }
        }
        return sb2.toString();
    }
}
