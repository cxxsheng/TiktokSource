package com.ss.android.socialbase.downloader.db;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorTeaListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadDBInitInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadDiskReporter {
    public static IDownloadMonitorTeaListener sMonitorTeaListener;

    public static int com_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(791925137);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static String getBizSizeSql() {
        return "SELECT monitorScene,SUM(curBytes) AS sumBytesAlias FROM downloader GROUP BY monitorScene";
    }

    public static boolean checkInterval() {
        int iOptInt = DownloadSetting.obtainGlobal().optInt("report_biz_disk_size_interval_d");
        if (iOptInt <= 0) {
            return true;
        }
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(DownloadComponentManager.getAppContext(), "sp_download_cache", 0);
            long j = sharedPreferences.getLong("key_last_report_tea_time", 0L);
            if (j > 0 && System.currentTimeMillis() - j < iOptInt * 86400000) {
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LastReportTime:");
                    sb.append(j);
                    Logger.globalDebug("DownloadDiskReporter", "checkEnabled", StringBuilderCache.release(sb));
                }
                return false;
            }
            sharedPreferences.edit().putLong("key_last_report_tea_time", System.currentTimeMillis()).apply();
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDiskReporter", "checkInterval", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(th);
            Logger.globalError("DownloadDiskReporter", "checkEnabled", StringBuilderCache.release(sb2));
            return true;
        }
    }

    public static void setDownloadMonitorTeaListener(IDownloadMonitorTeaListener iDownloadMonitorTeaListener) {
        if (iDownloadMonitorTeaListener == null) {
            return;
        }
        sMonitorTeaListener = iDownloadMonitorTeaListener;
    }

    public static JSONObject getBizSizeData(SQLiteDatabase sQLiteDatabase) {
        JSONObject jSONObject = new JSONObject();
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(getBizSizeSql(), null);
            int iCom_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex = com_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex(cursorRawQuery, "monitorScene");
            int iCom_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex2 = com_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex(cursorRawQuery, "sumBytesAlias");
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex);
                if (TextUtils.isEmpty(string)) {
                    string = "UNKNOWN";
                }
                jSONObject.put(string, cursorRawQuery.getLong(iCom_ss_android_socialbase_downloader_db_DownloadDiskReporter_791925137_android_database_Cursor_getColumnIndex2));
            }
            DownloadUtils.safeClose(cursorRawQuery);
            return jSONObject;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDiskReporter", "getBizSizeData", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadDiskReporter", "getBizSizeData", "Error:" + th);
                DownloadUtils.safeClose(cursorRawQuery);
                return jSONObject;
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    public static JSONObject getDbInitData(DownloadDBInitInfo downloadDBInitInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("db_init_duration", downloadDBInitInfo.initDuration);
            jSONObject.put("db_init_cpu_duration", (downloadDBInitInfo.initCpuDuration / 1000) / 1000);
            jSONObject.put("db_init_memory_cache_count", downloadDBInitInfo.memoryCacheCount);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDiskReporter", "getDbInitData", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.globalError("DownloadDiskReporter", "getDbInitData", StringBuilderCache.release(sb));
            return jSONObject;
        }
    }

    public static void reportDbInfo(DownloadDBInitInfo downloadDBInitInfo) {
        if (sMonitorTeaListener != null && DownloadSetting.obtainGlobal().optInt("enable_report_db_init") > 0) {
            try {
                JSONObject dbInitData = getDbInitData(downloadDBInitInfo);
                if (Logger.debug()) {
                    Logger.globalDebug("DownloadDiskReporter", "report", "DBInit Data:" + dbInitData);
                }
                if (dbInitData.length() > 0) {
                    sMonitorTeaListener.monitorEvent("download_ttnet_db_init", dbInitData);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDiskReporter", "reportDbInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadDiskReporter", "report", "Error:" + th);
            }
        }
    }

    public static void reportDiskInfo(SQLiteDatabase sQLiteDatabase) {
        if (sMonitorTeaListener != null && DownloadSetting.obtainGlobal().optInt("enable_report_biz_disk_size") > 0 && checkInterval()) {
            JSONObject bizSizeData = getBizSizeData(sQLiteDatabase);
            if (Logger.debug()) {
                Logger.globalDebug("DownloadDiskReporter", "report", "BizSize Data:" + bizSizeData);
            }
            try {
                if (bizSizeData.length() > 0) {
                    sMonitorTeaListener.monitorEvent("download_ttnet_disk", bizSizeData);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDiskReporter", "reportDiskInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadDiskReporter", "report", "Error:" + th);
            }
        }
    }
}
