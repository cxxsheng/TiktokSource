package com.ss.android.ugc.aweme.utils;

import X.C561410LtI;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes19.dex */
public class DateUtils {
    public static Calendar LIZ;

    public static C561410LtI LIZJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long time = calendar.getTime().getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        calendar2.set(14, 999);
        long time2 = calendar2.getTime().getTime();
        C561410LtI c561410LtI = new C561410LtI();
        c561410LtI.LIZ = time;
        c561410LtI.LIZIZ = time2;
        return c561410LtI;
    }

    public static C561410LtI LIZLLL() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long time = calendar.getTime().getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        calendar2.set(14, 999);
        long time2 = calendar2.getTime().getTime();
        C561410LtI c561410LtI = new C561410LtI();
        c561410LtI.LIZ = time;
        c561410LtI.LIZIZ = time2;
        return c561410LtI;
    }

    public static C561410LtI LJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long time = calendar.getTime().getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, -1);
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        calendar2.set(14, 999);
        long time2 = calendar2.getTime().getTime();
        C561410LtI c561410LtI = new C561410LtI();
        c561410LtI.LIZ = time;
        c561410LtI.LIZIZ = time2;
        return c561410LtI;
    }

    public static int LIZIZ(long j) {
        return UnitUtils.mill2Day(LJII(j));
    }

    public static long LJII(long j) {
        return j + TimeZone.getDefault().getRawOffset();
    }

    public static boolean LJFF(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis <= 86400000 && jCurrentTimeMillis >= 0) {
            return true;
        }
        return false;
    }

    public static boolean isSameDay(long j) {
        C561410LtI c561410LtILIZJ = LIZJ();
        if (j > c561410LtILIZJ.LIZ && j < c561410LtILIZJ.LIZIZ) {
            return true;
        }
        return false;
    }

    public static boolean isYesterday(long j) {
        C561410LtI c561410LtILJ = LJ();
        if (j > c561410LtILJ.LIZ && j < c561410LtILJ.LIZIZ) {
            return true;
        }
        return false;
    }

    public static String LJIIIIZZ(long j) {
        SimpleDateFormat simpleDateFormat;
        Date date = new Date(j);
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        calendar.setTime(date);
        if (i == calendar.get(1)) {
            simpleDateFormat = new SimpleDateFormat("M月dd日");
        } else {
            simpleDateFormat = new SimpleDateFormat("yyyy年M月dd日");
        }
        return simpleDateFormat.format(date);
    }

    public static C561410LtI LIZ(int i) {
        Calendar calendar = Calendar.getInstance();
        int i2 = -i;
        calendar.add(5, i2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long time = calendar.getTime().getTime();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, i2);
        calendar2.set(11, 23);
        calendar2.set(12, 59);
        calendar2.set(13, 59);
        calendar2.set(14, 999);
        long time2 = calendar2.getTime().getTime();
        C561410LtI c561410LtI = new C561410LtI();
        c561410LtI.LIZ = time;
        c561410LtI.LIZIZ = time2;
        return c561410LtI;
    }

    public static boolean LJI(long j, long j2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return TextUtils.equals(simpleDateFormat.format(Long.valueOf(j)), simpleDateFormat.format(Long.valueOf(j2)));
    }
}
