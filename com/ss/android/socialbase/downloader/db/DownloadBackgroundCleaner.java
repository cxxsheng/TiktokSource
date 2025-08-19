package com.ss.android.socialbase.downloader.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.cleaner.CacheKeyCleaner;
import com.ss.android.socialbase.downloader.cleaner.CleanDownloadInfo;
import com.ss.android.socialbase.downloader.cleaner.Cleaner;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.depend.IMemoryListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache;
import com.ss.android.socialbase.downloader.impls.DefaultDownloadCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadBackgroundCleaner {
    public static IMemoryListener sMemoryListener;
    public static AtomicBoolean sRunCleaner = new AtomicBoolean(false);
    public static boolean sHighMemoryStop = false;

    /* renamed from: com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_-1839834918_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m797xa5b2187f(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1839834918);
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

    /* renamed from: com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_-586817624_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m798xab27b1b4(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-586817624);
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

    /* renamed from: com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_-604434602_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m799x6a474b04(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-604434602);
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

    public static int com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(587755569);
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

    public static String getCleanDownloadInfoSql() {
        return "SELECT _id,name,savePath,tempPath,monitorScene,url FROM downloader WHERE cacheLifeTimeMax = 0 ";
    }

    public static String getForceCleanDownloadInfoSql() {
        StringBuilder sb = new StringBuilder("SELECT _id,name,savePath,tempPath FROM downloader WHERE ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (DownloadSetting.getGlobalSettings().optInt("is_check_cache_enable", 0) > 0) {
            sb.append("(cacheLifeTimeMax > 0 AND downloadStartTimeStamp > 0 AND (downloadStartTimeStamp+cacheLifeTimeMax*1000 ) < ");
            sb.append(jCurrentTimeMillis);
            sb.append(") OR ");
        }
        long jOptLong = DownloadSetting.obtainGlobal().optLong("incomplete_file_expired_time");
        if (jOptLong > 0) {
            sb.append("(status != -3 AND downloadStartTimeStamp > 0 AND  downloadStartTimeStamp<");
            sb.append(jCurrentTimeMillis - (jOptLong * 1000));
            sb.append(") OR ");
        }
        sb.append(" (status = 1 AND curBytes <= 0)");
        return sb.toString();
    }

    public static void startBackgroundCleaner() {
        final int iOptInt;
        final int iOptInt2;
        if (DownloadComponentManager.getAppContext() == null || !DownloadHelper.isMainProcess() || !Cleaner.getInstance().getCleanerConfig().checkTimeInterval() || (iOptInt = DownloadSetting.obtainGlobal().optInt("run_cleaner_background_delay_time_s")) <= 0 || (iOptInt2 = DownloadSetting.obtainGlobal().optInt("cleaner_background_single_load_count_limit")) <= 0) {
            return;
        }
        final long jOptLong = DownloadSetting.obtainGlobal().optLong("cleaner_background_single_load_sleep_time_ms");
        if (jOptLong <= 0) {
            return;
        }
        final AppStatusManager appStatusManager = AppStatusManager.getInstance();
        appStatusManager.init(DownloadComponentManager.getAppContext());
        appStatusManager.registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: com.ss.android.socialbase.downloader.db.DownloadBackgroundCleaner.1
            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppForeground() {
            }

            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppBackground() {
                if (DownloadBackgroundCleaner.sRunCleaner.compareAndSet(false, true)) {
                    AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                    DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.DownloadBackgroundCleaner.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            DownloadBackgroundCleaner.startCleanerImpl(iOptInt2, jOptLong, appStatusManager);
                        }
                    }, iOptInt, TimeUnit.SECONDS);
                }
            }
        });
    }

    public static Map<String, Pair<Long, Double>> getDiskSizeLimitConfig() {
        try {
            JSONArray jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("max_disk_size_limit");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("monitor_scene");
                    if (!TextUtils.isEmpty(strOptString)) {
                        long jOptLong = jSONObjectOptJSONObject.optLong("max_size");
                        if (jOptLong > 0) {
                            double dOptDouble = jSONObjectOptJSONObject.optDouble("delete_percent");
                            if (dOptDouble > 0.0d && dOptDouble < 1.0d) {
                                map.put(strOptString, new Pair(Long.valueOf(jOptLong), Double.valueOf(dOptDouble)));
                            }
                        }
                    }
                }
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadBackgroundCleaner", "getDiskSizeLimitConfig", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.globalError("DownloadBackgroundCleaner", "getDiskSizeLimitConfig", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static void setDownloadMemoryListener(IMemoryListener iMemoryListener) {
        if (sMemoryListener == null) {
            return;
        }
        sMemoryListener = iMemoryListener;
    }

    public static String getMonitorSceneCleanSql(int i) {
        return "SELECT _id,name,savePath,tempPath FROM downloader WHERE monitorScene = ?  ORDER BY downloadStartTimeStamp LIMIT " + i;
    }

    public static String getMonitorSceneDiskSizeSql(int i) {
        StringBuilder sb = new StringBuilder("SELECT ");
        sb.append("monitorScene,SUM(curBytes) AS sumBytesAlias,COUNT(*) AS countAlias FROM downloader WHERE monitorScene IN (");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?,");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" ) GROUP BY ");
        sb.append("monitorScene");
        return sb.toString();
    }

    public static boolean isEnabled(AppStatusManager appStatusManager) {
        IMemoryListener iMemoryListener;
        if (appStatusManager.isAppForeground()) {
            if (Logger.alog()) {
                Logger.globalDebug("DownloadBackgroundCleaner", "startCleanerImpl", "AppForeground");
            }
            return false;
        }
        if (sHighMemoryStop && (iMemoryListener = sMemoryListener) != null && iMemoryListener.getMemoryLevel() >= 3) {
            if (Logger.alog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("High Memory:");
                sb.append(sMemoryListener.getMemoryLevel());
                Logger.globalDebug("DownloadBackgroundCleaner", "startCleanerImpl", StringBuilderCache.release(sb));
            }
            return false;
        }
        return true;
    }

    public static List<Pair<String, Integer>> getSceneDeleteList(SQLiteDatabase sQLiteDatabase, Map<String, Pair<Long, Double>> map) {
        Cursor cursorRawQuery;
        Pair<Long, Double> pair;
        int i;
        try {
            String[] strArr = new String[map.size()];
            map.keySet().toArray(strArr);
            cursorRawQuery = sQLiteDatabase.rawQuery(getMonitorSceneDiskSizeSql(map.size()), strArr);
            try {
                int iM798xab27b1b4 = m798xab27b1b4(cursorRawQuery, "monitorScene");
                int iM798xab27b1b42 = m798xab27b1b4(cursorRawQuery, "sumBytesAlias");
                int iM798xab27b1b43 = m798xab27b1b4(cursorRawQuery, "countAlias");
                if (Logger.alog()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Count:");
                    sb.append(cursorRawQuery.getCount());
                    Logger.globalDebug("DownloadBackgroundCleaner", "getSceneDeleteList", StringBuilderCache.release(sb));
                }
                ArrayList arrayList = new ArrayList();
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(iM798xab27b1b4);
                    if (!TextUtils.isEmpty(string) && (pair = map.get(string)) != null && cursorRawQuery.getLong(iM798xab27b1b42) > ((Long) pair.first).longValue() && (i = (int) (cursorRawQuery.getInt(iM798xab27b1b43) * ((Double) pair.second).doubleValue())) > 0) {
                        arrayList.add(new Pair(string, Integer.valueOf(i)));
                    }
                }
                DownloadUtils.safeClose(cursorRawQuery);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadBackgroundCleaner", "getSceneDeleteList", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error:");
                    sb2.append(th);
                    Logger.globalError("DownloadBackgroundCleaner", "getSceneDeleteList", StringBuilderCache.release(sb2));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return null;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
    }

    public static void startCleanerImpl(int i, long j, AppStatusManager appStatusManager) {
        boolean z;
        SQLiteDatabase database;
        if (DownloadSetting.obtainGlobal().optInt("cleaner_background_high_memory_stop") > 0) {
            z = true;
        } else {
            z = false;
        }
        sHighMemoryStop = z;
        if (!isEnabled(appStatusManager)) {
            return;
        }
        IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();
        if (!(downloadCache instanceof DefaultDownloadCache)) {
            return;
        }
        ISqlDownloadCache sqlDownloadCache = ((DefaultDownloadCache) downloadCache).getSqlDownloadCache();
        if ((sqlDownloadCache != null && !(sqlDownloadCache instanceof SqlDownloadCache)) || (database = ((SqlDownloadCache) sqlDownloadCache).getDatabase()) == null) {
            return;
        }
        Cleaner cleaner = Cleaner.getInstance();
        cleaner.init();
        CacheKeyCleaner cacheKeyCleaner = cleaner.getCacheKeyCleaner();
        forceCleanImpl(database, cleaner, cacheKeyCleaner, i, j, appStatusManager);
        forceCleanDiskSizeLimitImpl(database, cleaner, cacheKeyCleaner, i, j, appStatusManager);
        normalCleanImpl(database, cleaner, cacheKeyCleaner, i, j, appStatusManager);
        cacheKeyCleaner.finish();
        if (Logger.alog()) {
            Logger.globalDebug("DownloadBackgroundCleaner", "startCleanerImpl", "End");
        }
        if (isEnabled(appStatusManager)) {
            DownloadDiskReporter.reportDiskInfo(database);
        }
    }

    public static void forceCleanDiskSizeLimitImpl(SQLiteDatabase sQLiteDatabase, Cleaner cleaner, CacheKeyCleaner cacheKeyCleaner, int i, long j, AppStatusManager appStatusManager) {
        Map<String, Pair<Long, Double>> diskSizeLimitConfig;
        List<Pair<String, Integer>> sceneDeleteList;
        if (isEnabled(appStatusManager) && (diskSizeLimitConfig = getDiskSizeLimitConfig()) != null && !diskSizeLimitConfig.isEmpty() && (sceneDeleteList = getSceneDeleteList(sQLiteDatabase, diskSizeLimitConfig)) != null && !sceneDeleteList.isEmpty()) {
            int iRealForceCleanDiskSizeLimitImpl = 0;
            for (Pair<String, Integer> pair : sceneDeleteList) {
                if (!isEnabled(appStatusManager)) {
                    return;
                } else {
                    iRealForceCleanDiskSizeLimitImpl = realForceCleanDiskSizeLimitImpl(sQLiteDatabase, cleaner, cacheKeyCleaner, i, j, appStatusManager, getMonitorSceneCleanSql(((Integer) pair.second).intValue()), iRealForceCleanDiskSizeLimitImpl, (String) pair.first);
                }
            }
        }
    }

    public static void forceCleanImpl(SQLiteDatabase sQLiteDatabase, Cleaner cleaner, CacheKeyCleaner cacheKeyCleaner, int i, long j, AppStatusManager appStatusManager) {
        if (!isEnabled(appStatusManager)) {
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(getForceCleanDownloadInfoSql(), null);
            if (Logger.alog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Force Clean Count:");
                sb.append(cursorRawQuery.getCount());
                Logger.globalDebug("DownloadBackgroundCleaner", "forceCleanImpl", StringBuilderCache.release(sb));
            }
            int iM799x6a474b04 = m799x6a474b04(cursorRawQuery, "_id");
            int iM799x6a474b042 = m799x6a474b04(cursorRawQuery, "name");
            int iM799x6a474b043 = m799x6a474b04(cursorRawQuery, "savePath");
            int iM799x6a474b044 = m799x6a474b04(cursorRawQuery, "tempPath");
            while (true) {
                int i2 = 0;
                while (cursorRawQuery.moveToNext()) {
                    CleanDownloadInfo cleanDownloadInfo = new CleanDownloadInfo();
                    cleanDownloadInfo.setId(cursorRawQuery.getInt(iM799x6a474b04));
                    cleanDownloadInfo.setName(cursorRawQuery.getString(iM799x6a474b042));
                    cleanDownloadInfo.setSavePath(cursorRawQuery.getString(iM799x6a474b043));
                    cleanDownloadInfo.setTempPath(cursorRawQuery.getString(iM799x6a474b044));
                    cleaner.forceUpdateCleanDownloadId(cleanDownloadInfo, false);
                    i2++;
                    if (i2 > i) {
                        if (isEnabled(appStatusManager)) {
                            cacheKeyCleaner.batchStart();
                            if (Logger.debug()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Sleep:");
                                sb2.append(j);
                                Logger.globalDebug("DownloadBackgroundCleaner", "forceCleanImpl", StringBuilderCache.release(sb2));
                            }
                            Thread.sleep(j);
                        } else {
                            DownloadUtils.safeClose(cursorRawQuery);
                            return;
                        }
                    }
                }
                Thread.sleep(j);
                cacheKeyCleaner.batchStart();
                DownloadUtils.safeClose(cursorRawQuery);
                return;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadBackgroundCleaner", "forceCleanImpl", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error:");
                sb3.append(th);
                Logger.globalError("DownloadBackgroundCleaner", "forceCleanImpl", StringBuilderCache.release(sb3));
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    public static void normalCleanImpl(SQLiteDatabase sQLiteDatabase, Cleaner cleaner, CacheKeyCleaner cacheKeyCleaner, int i, long j, AppStatusManager appStatusManager) {
        if (!isEnabled(appStatusManager)) {
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(getCleanDownloadInfoSql(), null);
            if (Logger.alog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Normal Clean Count:");
                sb.append(cursorRawQuery.getCount());
                Logger.globalDebug("DownloadBackgroundCleaner", "normalCleanImpl", StringBuilderCache.release(sb));
            }
            int iM797xa5b2187f = m797xa5b2187f(cursorRawQuery, "_id");
            int iM797xa5b2187f2 = m797xa5b2187f(cursorRawQuery, "name");
            int iM797xa5b2187f3 = m797xa5b2187f(cursorRawQuery, "savePath");
            int iM797xa5b2187f4 = m797xa5b2187f(cursorRawQuery, "tempPath");
            int iM797xa5b2187f5 = m797xa5b2187f(cursorRawQuery, "monitorScene");
            int iM797xa5b2187f6 = m797xa5b2187f(cursorRawQuery, "url");
            while (true) {
                int i2 = 0;
                while (cursorRawQuery.moveToNext()) {
                    CleanDownloadInfo cleanDownloadInfo = new CleanDownloadInfo();
                    cleanDownloadInfo.setId(cursorRawQuery.getInt(iM797xa5b2187f));
                    cleanDownloadInfo.setName(cursorRawQuery.getString(iM797xa5b2187f2));
                    cleanDownloadInfo.setSavePath(cursorRawQuery.getString(iM797xa5b2187f3));
                    cleanDownloadInfo.setTempPath(cursorRawQuery.getString(iM797xa5b2187f4));
                    cleanDownloadInfo.setMonitorScene(cursorRawQuery.getString(iM797xa5b2187f5));
                    cleanDownloadInfo.setUrl(cursorRawQuery.getString(iM797xa5b2187f6));
                    cleaner.updateCleanDownloadId(cleanDownloadInfo);
                    i2++;
                    if (i2 > i) {
                        if (isEnabled(appStatusManager)) {
                            cacheKeyCleaner.batchStart();
                            if (Logger.debug()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Sleep:");
                                sb2.append(j);
                                Logger.globalDebug("DownloadBackgroundCleaner", "normalCleanImpl", StringBuilderCache.release(sb2));
                            }
                            Thread.sleep(j);
                        } else {
                            DownloadUtils.safeClose(cursorRawQuery);
                            return;
                        }
                    }
                }
                Thread.sleep(j);
                cacheKeyCleaner.batchStart();
                DownloadUtils.safeClose(cursorRawQuery);
                return;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadBackgroundCleaner", "normalCleanImpl", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error:");
                sb3.append(th);
                Logger.globalError("DownloadBackgroundCleaner", "normalCleanImpl", StringBuilderCache.release(sb3));
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    public static int realForceCleanDiskSizeLimitImpl(SQLiteDatabase sQLiteDatabase, Cleaner cleaner, CacheKeyCleaner cacheKeyCleaner, int i, long j, AppStatusManager appStatusManager, String str, int i2, String str2) {
        int i3 = i2;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(str, new String[]{str2});
            if (Logger.alog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Clean Count:");
                sb.append(cursorRawQuery.getCount());
                Logger.globalDebug("DownloadBackgroundCleaner", "realForceCleanDiskSizeLimitImpl", StringBuilderCache.release(sb));
            }
            int iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex = com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex(cursorRawQuery, "_id");
            int iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex2 = com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex(cursorRawQuery, "name");
            int iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex3 = com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex(cursorRawQuery, "savePath");
            int iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex4 = com_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex(cursorRawQuery, "tempPath");
            while (cursorRawQuery.moveToNext()) {
                try {
                    CleanDownloadInfo cleanDownloadInfo = new CleanDownloadInfo();
                    cleanDownloadInfo.setId(cursorRawQuery.getInt(iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex));
                    cleanDownloadInfo.setName(cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex2));
                    cleanDownloadInfo.setSavePath(cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex3));
                    cleanDownloadInfo.setTempPath(cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_DownloadBackgroundCleaner_587755569_android_database_Cursor_getColumnIndex4));
                    cleaner.forceUpdateCleanDownloadId(cleanDownloadInfo, false);
                    i3++;
                    if (i3 > i) {
                        if (isEnabled(appStatusManager)) {
                            try {
                                cacheKeyCleaner.batchStart();
                                if (Logger.debug()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Sleep:");
                                    sb2.append(j);
                                    Logger.globalDebug("DownloadBackgroundCleaner", "realForceCleanDiskSizeLimitImpl", StringBuilderCache.release(sb2));
                                }
                                Thread.sleep(j);
                                i3 = 0;
                            } catch (Throwable th) {
                                th = th;
                                i3 = 0;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadBackgroundCleaner", "realForceCleanDiskSizeLimitImpl", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Error:");
                                    sb3.append(th);
                                    Logger.globalError("DownloadBackgroundCleaner", "realForceCleanDiskSizeLimitImpl", StringBuilderCache.release(sb3));
                                    DownloadUtils.safeClose(cursorRawQuery);
                                    return i3;
                                } catch (Throwable th2) {
                                    DownloadUtils.safeClose(cursorRawQuery);
                                    throw th2;
                                }
                            }
                        } else {
                            DownloadUtils.safeClose(cursorRawQuery);
                            return i3;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            Thread.sleep(j);
            cacheKeyCleaner.batchStart();
            DownloadUtils.safeClose(cursorRawQuery);
            return i3;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
