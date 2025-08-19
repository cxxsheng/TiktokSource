package com.sina.weibo.sdk.statistic;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class PageLog {
    public static String FILE_SESSION = "session";
    public static long MIN_ENDTIME = 1000;
    public long mDuration;
    public long mEnd_time;
    public String mPage_id;
    public long mStart_time;
    public LogType mType;

    public PageLog() {
    }

    public long getDuration() {
        return this.mDuration;
    }

    public long getEndTime() {
        return this.mEnd_time;
    }

    public String getPage_id() {
        return this.mPage_id;
    }

    public long getStartTime() {
        return this.mStart_time;
    }

    public LogType getType() {
        return this.mType;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setType(LogType logType) {
        this.mType = logType;
    }

    public void setmStart_time(long j) {
        this.mStart_time = j;
    }

    public PageLog(String str) {
        this.mPage_id = str;
        this.mStart_time = System.currentTimeMillis();
    }

    public PageLog(Context context) {
        this.mStart_time = getSessionTime(context, "starttime");
        long sessionTime = getSessionTime(context, "endtime");
        this.mEnd_time = sessionTime;
        this.mDuration = sessionTime - this.mStart_time;
    }

    public PageLog(String str, long j) {
        this.mPage_id = str;
        this.mStart_time = j;
    }

    public static long getSessionTime(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, FILE_SESSION, 0).getLong(str, 0L);
    }

    public PageLog(Context context, long j) {
        this.mStart_time = j;
        this.mEnd_time = MIN_ENDTIME;
        updateSession(context, null, Long.valueOf(j), Long.valueOf(this.mEnd_time));
    }

    public static boolean isNewSession(Context context, long j) {
        long sessionTime = getSessionTime(context, "endtime");
        long j2 = MIN_ENDTIME;
        if (sessionTime > j2) {
            if (j - sessionTime <= StatisticConfig.kContinueSessionMillis) {
                return false;
            }
            return true;
        }
        if (sessionTime == j2) {
            return false;
        }
        return true;
    }

    public static void updateSession(Context context, String str, Long l, Long l2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, FILE_SESSION, 0).edit();
        if (l.longValue() != 0) {
            editorEdit.putLong("starttime", l.longValue());
        }
        editorEdit.putLong("endtime", l2.longValue());
        editorEdit.commit();
    }
}
