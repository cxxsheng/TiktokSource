package com.bytedance.common.utility.date;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class DateUtils implements DateDef {
    public static final SimpleDateFormat YEAR_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat DAY_FORMAT = new SimpleDateFormat("MM-dd HH:mm");

    public static boolean isCurrentYear(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        if (i == calendar.get(1)) {
            return true;
        }
        return false;
    }

    public static String getDateString(Context context, long j) {
        if (!isCurrentYear(j)) {
            return YEAR_FORMAT.format(Long.valueOf(j));
        }
        if (!android.text.format.DateUtils.isToday(j)) {
            return DAY_FORMAT.format(Long.valueOf(j));
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis >= 3600000) {
            return context.getString(R.string.hours_ago, Long.valueOf(jCurrentTimeMillis / 3600000));
        }
        if (jCurrentTimeMillis >= 60000) {
            return context.getString(R.string.minutes_ago, Long.valueOf(jCurrentTimeMillis / 60000));
        }
        return context.getString(R.string.just_now);
    }
}
