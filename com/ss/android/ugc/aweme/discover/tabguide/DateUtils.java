package com.ss.android.ugc.aweme.discover.tabguide;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DateUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(459));

    public static String LIZIZ() {
        String str = ((DateFormat) LIZ.getValue()).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static long LIZ(String str, String str2) throws ParseException {
        if (str == null) {
            return -1L;
        }
        try {
            Lazy lazy = LIZ;
            Date date = ((DateFormat) lazy.getValue()).parse(str);
            DateFormat dateFormat = (DateFormat) lazy.getValue();
            if (str2 == null) {
                str2 = LIZIZ();
            }
            Date date2 = dateFormat.parse(str2);
            if (date == null || date2 == null) {
                return -1L;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date2);
            return (calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000;
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.DateUtils", "calculateDaysBetweenDates", "java/text/ParseException", ProfileManager.VERSION);
            return -1L;
        }
    }
}
