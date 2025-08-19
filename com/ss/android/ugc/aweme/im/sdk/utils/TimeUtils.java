package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C1730050v0q;
import X.C1740710vI2;
import X.C20433714qi;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABChatTimeTsVXStyleSetting;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Pair;

/* loaded from: classes38.dex */
public class TimeUtils {
    public static final SimpleDateFormat SCURTIMEFORMAT;
    public static final SimpleDateFormat SCURTIMEFORMAT2;
    public static final SimpleDateFormat SDETAILTIMEFORMAT2;
    public static final SimpleDateFormat SHOURMINUTETIMEFORMAT;
    public static final SimpleDateFormat SMMDDTIMEFORMAT;
    public static final SimpleDateFormat SMMDDTIMEFORMAT2;
    public static final ThreadLocal<SimpleDateFormat> s24HourTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> s60MinuteTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> sCurTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> sFullMonthTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> sFullMonthTimeFormatV2;
    public static final ThreadLocal<SimpleDateFormat> sFullMonthTimeFormatVXStyle;
    public static final ThreadLocal<SimpleDateFormat> sFullYearTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> sFullYearTimeFormatVXStyle;
    public static Locale sLocale;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeMonthFormat;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeMonthFormatCompress;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeMonthFormatVXStyle;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeMonthHourFormat;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeMonthHourFormatVXStyle;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeYearFormat;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeYearFormatCompress;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeYearFormatVXStyle;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeYearHourFormat;
    public static final ThreadLocal<SimpleDateFormat> sNewCurTimeYearHourFormatVXStyle;
    public static final ThreadLocal<SimpleDateFormat> sOnlyYearFormat;
    public static final ThreadLocal<SimpleDateFormat> sSpaceYearTimeFormat;
    public static final ThreadLocal<SimpleDateFormat> simpleDateFormat;

    public static long getServerTimeMillis() {
        long jLongValue;
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        return System.currentTimeMillis() + jLongValue;
    }

    public static long getServerTimeSecond() {
        long jLongValue;
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        return (System.currentTimeMillis() + jLongValue) / 1000;
    }

    public static long getTodayEndTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    static {
        Locale locale = Locale.US;
        sCurTimeFormat = createThreadLocalSimpleDateFormat("MM-dd", locale);
        s24HourTimeFormat = createThreadLocalSimpleDateFormat("HH:mm", locale);
        sFullYearTimeFormat = createThreadLocalSimpleDateFormat("yyyy年MM月dd日HH时mm分", Locale.CHINA);
        sFullYearTimeFormatVXStyle = createThreadLocalSimpleDateFormat("yyyy年M月d日HH时mm分", Locale.CHINA);
        sFullMonthTimeFormat = createThreadLocalSimpleDateFormat("MM月dd日HH时mm分", Locale.CHINA);
        sFullMonthTimeFormatVXStyle = createThreadLocalSimpleDateFormat("M月d日HH时mm分", Locale.CHINA);
        sFullMonthTimeFormatV2 = createThreadLocalSimpleDateFormat(" M 月 d 日 HH:mm", Locale.CHINA);
        sOnlyYearFormat = createThreadLocalSimpleDateFormat("yyyy", locale);
        sNewCurTimeYearFormat = createThreadLocalSimpleDateFormat("yyyy/MM/dd", locale);
        sNewCurTimeYearFormatCompress = createThreadLocalSimpleDateFormat("yyyy/M/d", locale);
        sNewCurTimeYearFormatVXStyle = createThreadLocalSimpleDateFormat("yyyy年M月d日", locale);
        sNewCurTimeYearHourFormat = createThreadLocalSimpleDateFormat("yyyy/MM/dd HH:mm", locale);
        sNewCurTimeYearHourFormatVXStyle = createThreadLocalSimpleDateFormat("yyyy年M月d日 HH:mm", locale);
        sNewCurTimeMonthFormat = createThreadLocalSimpleDateFormat("MM/dd", locale);
        sNewCurTimeMonthFormatCompress = createThreadLocalSimpleDateFormat("M/d", locale);
        sNewCurTimeMonthFormatVXStyle = createThreadLocalSimpleDateFormat("M月d日", locale);
        sNewCurTimeMonthHourFormat = createThreadLocalSimpleDateFormat("MM/dd HH:mm", locale);
        sNewCurTimeMonthHourFormatVXStyle = createThreadLocalSimpleDateFormat("M月d日 HH:mm", locale);
        s60MinuteTimeFormat = createThreadLocalSimpleDateFormat("mm:ss", locale);
        sSpaceYearTimeFormat = createThreadLocalSimpleDateFormat("yyyy 年 M 月", Locale.CHINA);
        simpleDateFormat = createThreadLocalSimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        sLocale = Locale.getDefault();
        SDETAILTIMEFORMAT2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", sLocale);
        SHOURMINUTETIMEFORMAT = new SimpleDateFormat("HH:mm", sLocale);
        SMMDDTIMEFORMAT2 = new SimpleDateFormat("MM/dd", sLocale);
        SMMDDTIMEFORMAT = new SimpleDateFormat("MM-dd", sLocale);
        SCURTIMEFORMAT = new SimpleDateFormat("yyyy-MM-dd", sLocale);
        SCURTIMEFORMAT2 = new SimpleDateFormat("yyyy/MM/dd", sLocale);
    }

    public static String format2(long j) {
        Date date;
        if (j < 2147483647L) {
            date = new Date(j * 1000);
        } else {
            date = new Date(j);
        }
        return SDETAILTIMEFORMAT2.format(date);
    }

    public static String getMonthDayHourMinuteStr(long j) {
        return sFullMonthTimeFormatV2.get().format(new Date(j));
    }

    public static String getOnlyYear(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return sOnlyYearFormat.get().format(calendar.getTime());
    }

    public static String getYearMonthDayHourMinuteStr(long j) {
        return sFullYearTimeFormat.get().format(new Date(j * 1000));
    }

    public static String getYearMonthDaySpaceStr(long j) {
        return sSpaceYearTimeFormat.get().format(new Date(j * 1000));
    }

    public static String getYearMonthDayStr(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return sNewCurTimeYearFormat.get().format(calendar.getTime());
    }

    public static String stampMinuteTimeToDate(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return s60MinuteTimeFormat.get().format(Long.valueOf(calendar.getTimeInMillis()));
    }

    public static String stampToDate(long j) {
        return simpleDateFormat.get().format(new Date(getCorrectTs(j)));
    }

    public static long getCorrectTs(long j) {
        if (j > 1000000000000000000L) {
            j /= 1000;
        }
        if (j > 1000000000000000L) {
            j /= 1000;
        }
        if (j < 9999999999L) {
            return j * 1000;
        }
        return j;
    }

    public static long getCurrentHourTimestampZone(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static long getCurrentTimestampZone(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static String getWeekOfDate(Date date) throws Resources.NotFoundException {
        String[] stringArray = C1740710vI2.LIZJ().getResources().getStringArray(R.array.__res_0x7f030023);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i = calendar.get(7) - 1;
        if (i < 0) {
            i = 0;
        }
        return stringArray[i];
    }

    public static String getWeekOfDateNew(Date date) throws Resources.NotFoundException {
        String[] stringArray = C1740710vI2.LIZJ().getResources().getStringArray(R.array.__res_0x7f030023);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i = calendar.get(7) - 1;
        if (i < 0) {
            i = 0;
        }
        return stringArray[i];
    }

    public static String stampHourOrMinuteTimeToDate(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (j > 3600000) {
            return s24HourTimeFormat.get().format(Long.valueOf(calendar.getTimeInMillis()));
        }
        return s60MinuteTimeFormat.get().format(Long.valueOf(calendar.getTimeInMillis()));
    }

    public static Pair<Long, Long> getHourMinuteFromSecond(long j) {
        long j2 = 0;
        if (j <= 0) {
            return new Pair<>(0L, 0L);
        }
        long jFloor = (long) Math.floor(j / 3600000.0d);
        long jCeil = (long) Math.ceil((j - (3600000 * jFloor)) / 60000.0d);
        if (jCeil >= 60) {
            jFloor++;
        } else {
            j2 = jCeil;
        }
        return new Pair<>(Long.valueOf(jFloor), Long.valueOf(j2));
    }

    public static ThreadLocal<SimpleDateFormat> createThreadLocalSimpleDateFormat(final String str, final Locale locale) {
        return new ThreadLocal<SimpleDateFormat>() { // from class: X.0jLc
            @Override // java.lang.ThreadLocal
            public final SimpleDateFormat initialValue() {
                return new SimpleDateFormat(str, locale);
            }
        };
    }

    public static String getCreateTimeDescriptionForSessionList(Context context, long j) {
        return getNewCreateTimeDescriptionForSessionList(context, j);
    }

    public static String getNewCreateTimeDescriptionForChat(Context context, long j) {
        return getNewCreateTimeDescriptionForChat(context, j, false);
    }

    public static int calculateIntervalDayCount(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return ((int) (calendar2.getTimeInMillis() / 86400000)) - ((int) (calendar.getTimeInMillis() / 86400000));
    }

    public static long getStartTimestampFromTime(long j, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.add(5, i);
        return calendar.getTime().getTime();
    }

    public static String formatCreateTimeDesc(Context context, long j) {
        String str;
        String str2;
        String strRelease;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis < 60000) {
            return context.getString(R.string.__res_0x7f11442b);
        }
        if (timeInMillis < 3600000) {
            return context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (j >= timeInMillis2) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis3 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis3) {
            SimpleDateFormat simpleDateFormat2 = SHOURMINUTETIMEFORMAT;
            synchronized (simpleDateFormat2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat2.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        calendar.add(6, -2);
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(((timeInMillis2 - j) / 86400000) + 1));
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 0);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat3 = SMMDDTIMEFORMAT;
            synchronized (simpleDateFormat3) {
                str2 = simpleDateFormat3.format(calendar2.getTime());
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat4 = SCURTIMEFORMAT;
        synchronized (simpleDateFormat4) {
            str = simpleDateFormat4.format(calendar2.getTime());
        }
        return str;
    }

    public static String formatCreateTimeDesc2(Context context, long j) {
        String str;
        String str2;
        String strRelease;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - j;
        if (timeInMillis < 60000) {
            return context.getString(R.string.__res_0x7f11442b);
        }
        if (timeInMillis < 3600000) {
            return context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (j >= timeInMillis2) {
            return context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
        }
        calendar.add(6, -1);
        long timeInMillis3 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        if (j >= timeInMillis3) {
            SimpleDateFormat simpleDateFormat2 = SHOURMINUTETIMEFORMAT;
            synchronized (simpleDateFormat2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat2.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        calendar.add(6, -2);
        if (j >= calendar.getTimeInMillis()) {
            return context.getString(R.string.__res_0x7f1122b9, Long.valueOf(((timeInMillis2 - j) / 86400000) + 1));
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 0);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (j >= calendar3.getTimeInMillis()) {
            synchronized (SMMDDTIMEFORMAT2) {
                str2 = SMMDDTIMEFORMAT.format(calendar2.getTime());
            }
            return str2;
        }
        synchronized (SCURTIMEFORMAT2) {
            str = SCURTIMEFORMAT.format(calendar2.getTime());
        }
        return str;
    }

    public static String getCreateTimeDescription(Context context, long j) {
        if (j == 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        if (calendar.get(1) < Calendar.getInstance().get(1)) {
            return sCurTimeFormat.get().format(calendar.getTime());
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis <= com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return context.getResources().getString(R.string.__res_0x7f11442b);
        }
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            return context.getResources().getString(R.string.__res_0x7f114d95);
        }
        if (jCurrentTimeMillis <= 259200000) {
            return getWeekOfDate(new Date(j));
        }
        return sCurTimeFormat.get().format(calendar.getTime());
    }

    public static String getNewCreateTimeDescriptionForSessionList(Context context, long j) {
        if (j == 0) {
            return "";
        }
        if (ABChatTimeTsVXStyleSetting.LIZ()) {
            return getNewCreateTimeDescriptionForSessionListVXStyle(context, j);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - j;
        if (j2 < com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return context.getResources().getString(R.string.__res_0x7f11442b);
        }
        if (j2 < 3600000) {
            return context.getResources().getString(R.string.__res_0x7f114271, Integer.valueOf((int) (j2 / 60000)));
        }
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -2)) {
            return context.getResources().getString(R.string.__res_0x7f1146df);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -6)) {
            return getWeekOfDateNew(new Date(j));
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            return sNewCurTimeYearFormat.get().format(calendar.getTime());
        }
        return sNewCurTimeMonthFormat.get().format(calendar.getTime());
    }

    public static String getNewCreateTimeDescriptionForSessionListVXStyle(Context context, long j) {
        if (j == 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -6)) {
            return getWeekOfDateNew(new Date(j));
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            return sNewCurTimeYearFormatVXStyle.get().format(calendar.getTime());
        }
        return sNewCurTimeMonthFormatVXStyle.get().format(calendar.getTime());
    }

    public static String getSlideBarNoticeTimeDescription(Context context, long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return context.getResources().getString(R.string.__res_0x7f11442b);
        }
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            return context.getResources().getString(R.string.__res_0x7f114d95);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -6)) {
            return getWeekOfDateNew(new Date(j));
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            return sNewCurTimeYearFormatCompress.get().format(calendar.getTime());
        }
        return sNewCurTimeMonthFormatCompress.get().format(calendar.getTime());
    }

    public static Pair<String, String> getNewCreateTimeDescriptionForChat2(Context context, long j) throws Resources.NotFoundException {
        if (j == 0) {
            return new Pair<>("", "");
        }
        if (ABChatTimeTsVXStyleSetting.LIZ()) {
            return getNewCreateTimeDescriptionForChat2VXStyle(context, j);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis < com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            String string = context.getResources().getString(R.string.__res_0x7f11442b);
            return new Pair<>(string, string);
        }
        if (DateUtils.isSameDay(j)) {
            String str = s24HourTimeFormat.get().format(calendar.getTime());
            return new Pair<>(str, str);
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            String strRelease = StringBuilderCache.release(sb);
            return new Pair<>(strRelease, strRelease);
        }
        if (jCurrentTimeMillis <= 259200000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getWeekOfDateNew(new Date(j)));
            sb2.append(" ");
            sb2.append(s24HourTimeFormat.get().format(calendar.getTime()));
            String strRelease2 = StringBuilderCache.release(sb2);
            return new Pair<>(strRelease2, strRelease2);
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            return new Pair<>(sNewCurTimeYearHourFormat.get().format(calendar.getTime()), sFullYearTimeFormat.get().format(calendar.getTime()));
        }
        return new Pair<>(sNewCurTimeMonthHourFormat.get().format(calendar.getTime()), sFullMonthTimeFormat.get().format(calendar.getTime()));
    }

    public static Pair<String, String> getNewCreateTimeDescriptionForChat2VXStyle(Context context, long j) {
        if (j == 0) {
            return new Pair<>("", "");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (DateUtils.isSameDay(j)) {
            String str = s24HourTimeFormat.get().format(calendar.getTime());
            return new Pair<>(str, str);
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            String strRelease = StringBuilderCache.release(sb);
            return new Pair<>(strRelease, strRelease);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -6)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getWeekOfDateNew(new Date(j)));
            sb2.append(" ");
            sb2.append(s24HourTimeFormat.get().format(calendar.getTime()));
            String strRelease2 = StringBuilderCache.release(sb2);
            return new Pair<>(strRelease2, strRelease2);
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            return new Pair<>(sNewCurTimeYearHourFormatVXStyle.get().format(calendar.getTime()), sFullYearTimeFormatVXStyle.get().format(calendar.getTime()));
        }
        return new Pair<>(sNewCurTimeMonthHourFormatVXStyle.get().format(calendar.getTime()), sFullMonthTimeFormatVXStyle.get().format(calendar.getTime()));
    }

    public static String getCreateTimeDescriptionInChat(Context context, long j, boolean z) {
        return getNewCreateTimeDescriptionForChat(context, j, z);
    }

    public static String getNewCreateTimeDescriptionForChat(Context context, long j, boolean z) {
        ThreadLocal<SimpleDateFormat> threadLocal;
        ThreadLocal<SimpleDateFormat> threadLocal2;
        if (j == 0) {
            return "";
        }
        if (ABChatTimeTsVXStyleSetting.LIZ()) {
            return getNewCreateTimeDescriptionForChatVXStyle(context, j, z);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis < com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return context.getResources().getString(R.string.__res_0x7f11442b);
        }
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb);
        }
        if (jCurrentTimeMillis <= 259200000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getWeekOfDateNew(new Date(j)));
            sb2.append(" ");
            sb2.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb2);
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            if (z) {
                threadLocal2 = sFullYearTimeFormat;
            } else {
                threadLocal2 = sNewCurTimeYearHourFormat;
            }
            return threadLocal2.get().format(calendar.getTime());
        }
        if (z) {
            threadLocal = sFullMonthTimeFormat;
        } else {
            threadLocal = sNewCurTimeMonthHourFormat;
        }
        return threadLocal.get().format(calendar.getTime());
    }

    public static String getNewCreateTimeDescriptionForChatVXStyle(Context context, long j, boolean z) {
        ThreadLocal<SimpleDateFormat> threadLocal;
        ThreadLocal<SimpleDateFormat> threadLocal2;
        if (j == 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (DateUtils.isSameDay(j)) {
            return s24HourTimeFormat.get().format(calendar.getTime());
        }
        if (DateUtils.isYesterday(j)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getResources().getString(R.string.__res_0x7f114d95));
            sb.append(" ");
            sb.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb);
        }
        if (j >= getStartTimestampFromTime(jCurrentTimeMillis, -6)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getWeekOfDateNew(new Date(j)));
            sb2.append(" ");
            sb2.append(s24HourTimeFormat.get().format(calendar.getTime()));
            return StringBuilderCache.release(sb2);
        }
        if (calendar.get(1) != Calendar.getInstance().get(1)) {
            if (z) {
                threadLocal2 = sFullYearTimeFormatVXStyle;
            } else {
                threadLocal2 = sNewCurTimeYearHourFormatVXStyle;
            }
            return threadLocal2.get().format(calendar.getTime());
        }
        if (z) {
            threadLocal = sFullMonthTimeFormatVXStyle;
        } else {
            threadLocal = sNewCurTimeMonthHourFormatVXStyle;
        }
        return threadLocal.get().format(calendar.getTime());
    }
}
