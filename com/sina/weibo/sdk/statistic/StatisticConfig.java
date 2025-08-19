package com.sina.weibo.sdk.statistic;

import android.content.Context;

/* loaded from: classes3.dex */
public class StatisticConfig {
    public static boolean ACTIVITY_DURATION_OPEN = true;
    public static long kContinueSessionMillis = 30000;
    public static long kForceUploadInterval = 30000;
    public static long kUploadInterval = 90000;
    public static String mAppkey = null;
    public static String mChannel = null;
    public static boolean mNeedGizp = true;

    public static long getForceUploadInterval() {
        return kForceUploadInterval;
    }

    public static long getUploadInterval() {
        return kUploadInterval;
    }

    public static boolean isNeedGizp() {
        return mNeedGizp;
    }

    public static void setAppkey(String str) {
        mAppkey = str;
    }

    public static void setChannel(String str) {
        mChannel = str;
    }

    public static void setForceUploadInterval(long j) {
        kForceUploadInterval = j;
    }

    public static void setNeedGizp(boolean z) {
        mNeedGizp = z;
    }

    public static String getAppkey(Context context) {
        if (mAppkey == null) {
            mAppkey = LogBuilder.getAppKey(context);
        }
        return mAppkey;
    }

    public static String getChannel(Context context) {
        if (mChannel == null) {
            mChannel = LogBuilder.getChannel(context);
        }
        return mChannel;
    }

    public static void setUploadInterval(long j) throws Exception {
        if (j >= 30000 && j <= 28800000) {
            kUploadInterval = j;
            return;
        }
        throw new Exception("The interval must be between 30 seconds and 8 hours");
    }
}
