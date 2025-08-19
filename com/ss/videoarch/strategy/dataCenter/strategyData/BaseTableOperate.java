package com.ss.videoarch.strategy.dataCenter.strategyData;

import android.content.ContentValues;
import android.database.Cursor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public class BaseTableOperate {
    public static String getCurrentTimeFormat() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    public static long insert(String str, ContentValues contentValues) {
        return StrategySQLiteWrapper.insert(str, contentValues);
    }

    public static Cursor querySQL(String str, String str2) {
        return StrategySQLiteWrapper.queryBySQL(str, str2);
    }

    public static long calDiffOfTime(String str, String str2) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        Date date2 = new Date();
        try {
            date = simpleDateFormat.parse(str);
            date2 = simpleDateFormat.parse(str2);
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.BaseTableOperate", "calDiffOfTime", "java/text/ParseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return date2.getTime() - date.getTime();
    }

    public static long getCount(String str, String str2, String[] strArr) {
        return StrategySQLiteWrapper.getCount(str, str2, strArr);
    }

    public static long replaceAll(String str, String[] strArr, List<ContentValues> list) {
        return StrategySQLiteWrapper.replaceAll(str, strArr, list);
    }

    public static long update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return StrategySQLiteWrapper.update(str, contentValues, str2, strArr);
    }

    public static long replace(String str, String[] strArr, ContentValues contentValues, String str2, String[] strArr2) {
        return StrategySQLiteWrapper.replace(str, strArr, contentValues, str2, strArr2);
    }

    public static Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return StrategySQLiteWrapper.query(str, strArr, str2, strArr2, str3, str4, str5);
    }
}
