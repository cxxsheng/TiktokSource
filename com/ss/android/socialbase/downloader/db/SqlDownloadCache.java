package com.ss.android.socialbase.downloader.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.cleaner.Cleaner;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler;
import com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* loaded from: classes35.dex */
public class SqlDownloadCache extends ISqlDownloadCacheAidl.Stub implements ISqlDownloadCache {
    public static volatile SQLiteDatabase database;
    public volatile boolean cacheSynced;
    public ISqlCacheLoadCompleteCallbackAidl callback;
    public TableStatements downloadTableStatements;
    public boolean isCheckCacheEnable;
    public volatile boolean mDownloadDBOptimize;
    public TableStatements segmentTableStatements;
    public int singleLoadCountLimit;
    public long singleLoadSleepTimeMs;
    public static final int DOWNLOAD_CACHE_LRU_CAPACITY_MAX = getLRUCapacityMax();
    public static volatile HashMap<String, Integer> lruHotCacheKeysMap = null;
    public static final int mainThreadDbOPMaxTime = getMainThreadDbOPMaxTime();
    public static final boolean mEnableRemoveDownloadSPInfo = isRemoveDownloadSPInfo();
    public static boolean mExternalDownload = DownloadFileUtils.isExternalDownloadEnabled();
    public static Set<Integer> mExternalDownloadIdSets = new CopyOnWriteArraySet();

    public interface Fallback<T> {
        T getDefaultValue();
    }

    public static int com_ss_android_socialbase_downloader_db_SqlDownloadCache_1528630293_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1528630293);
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

    public static int com_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2034245810);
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

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void clearMemoryCacheData(double d) {
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean ensureDownloadCacheSyncSuccess() {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getDownloadInfosByFilters(String str, String str2) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void initImmediately() {
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo onDownloadTaskStart(int i) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public void syncDownloadInfo(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public void syncDownloadInfoFromOtherCache(int i) {
    }

    public SQLiteDatabase getDatabase() {
        return database;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean isDownloadCacheSyncSuccess() {
        return this.cacheSynced;
    }

    public SqlDownloadCache() {
        this(false);
    }

    private void safeBeginTransaction() {
        database.beginTransaction();
    }

    public void resetNewBatchInit() {
        this.singleLoadCountLimit = UserPublishActiveness.INVALID_VALUE;
    }

    private List<String> getMimeTypes() {
        IDownloadLaunchHandler downloadLaunchHandler = DownloadComponentManager.getDownloadLaunchHandler();
        if (downloadLaunchHandler != null) {
            return downloadLaunchHandler.getResumeMimeTypes();
        }
        return null;
    }

    public static boolean isRemoveDownloadSPInfo() {
        if (DownloadSetting.obtainGlobal().optInt("enable_remove_download_sp_info") > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public void clearData() {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database == null) {
                    return;
                }
                SqlDownloadCache.this.clearDataInSubThread();
            }
        });
    }

    public static void getHotCacheKeys() {
        if (lruHotCacheKeysMap != null) {
            return;
        }
        lruHotCacheKeysMap = DownloadHelper.jsonObjectToHashMap(DownloadSetting.getGlobalSettings().optJSONObject("lru_preload_hot_cache_keys"));
    }

    public static int getLRUCapacityMax() {
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("lru_download_info_capacity_max", 300);
        if (iOptInt < 100) {
            return 300;
        }
        return iOptInt;
    }

    public static int getMainThreadDbOPMaxTime() {
        int iOptInt = DownloadSetting.obtainGlobal().optInt("main_thread_db_op_max_time_ms");
        if (iOptInt >= 0 && DownloadComponentManager.isEnableLruCache()) {
            return ReportExperiment.REPORT_RANDOM_MAX;
        }
        return iOptInt;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getAllDownloadInfo() {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.12
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getAllDownloadInfoImpl();
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.13
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    private void safeEndTransaction() {
        try {
            if (database != null && database.inTransaction()) {
                database.endTransaction();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "safeEndTransaction", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("SqlDownloadCache", "safeEndTransaction", "Error:" + th);
        }
    }

    public void deleteChunkTable() {
        if (database == null) {
            return;
        }
        try {
            database.execSQL("DROP TABLE IF EXISTS downloadChunk");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "deleteChunkTable", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("SqlDownloadCache", "deleteChunkTable", "Error:" + th);
        }
    }

    public synchronized void clearDataInSubThread() {
        synchronized (this) {
            try {
                safeBeginTransaction();
                database.delete("downloader", null, null);
                database.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public void ensureDataBaseInit() {
        if (database == null) {
            synchronized (SqlDownloadCache.class) {
                if (database == null) {
                    try {
                        if (DownloadComponentManager.getAppContext() == null) {
                            Logger.globalError("SqlDownloadCache", "ensureDataBaseInit", "Context is null");
                            return;
                        }
                        if (DownloadUtils.isMultiProcessDBMode()) {
                            dbInitDataBase();
                        } else {
                            database = DownloadDBHelper.getInstance().getWritableDatabase();
                        }
                        this.downloadTableStatements = new TableStatements(database, "downloader", DBDefinition.DOWNLOAD_ALL_COLUMNS, DBDefinition.DOWNLOAD_PK_COLUMNS);
                        this.segmentTableStatements = new TableStatements(database, "segments", DBDefinition.SEGMENT_ALL_COLUMNS, DBDefinition.SEGMENT_PK_COLUMNS);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "ensureDataBaseInit", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(th);
                        Logger.globalError("SqlDownloadCache", "ensureDataBaseInit", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public List<DownloadInfo> getAllDownloadInfoImpl() {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s", "downloader"), null);
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getAllDownloadInfoImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.globalError("SqlDownloadCache", "getAllDownloadInfoImpl", StringBuilderCache.release(sb));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    private boolean dbInitDataBase() {
        String strRelease;
        String curProcessName = DownloadUtils.getCurProcessName(DownloadComponentManager.getAppContext());
        if (TextUtils.isEmpty(curProcessName)) {
            Logger.globalError("SqlDownloadCache", "dbInitDataBase", "ProcessName is null");
            return false;
        }
        if (curProcessName.contains(Constants.COLON_SEPARATOR)) {
            String[] strArrSplit = curProcessName.split(Constants.COLON_SEPARATOR);
            if (strArrSplit != null && strArrSplit.length == 2) {
                String str = strArrSplit[1];
                if (TextUtils.isEmpty(str)) {
                    Logger.globalError("SqlDownloadCache", "dbInitDataBase", "TargetProcess empty");
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloader_");
                sb.append(str);
                sb.append(".db");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error process name:");
                sb2.append(curProcessName);
                Logger.globalError("SqlDownloadCache", "dbInitDataBase", StringBuilderCache.release(sb2));
                return false;
            }
        } else {
            strRelease = "downloader.db";
        }
        database = DownloadDBHelper.getInstance(strRelease).getWritableDatabase();
        if (Logger.debug()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DB name:");
            sb3.append(strRelease);
            Logger.globalDebug("SqlDownloadCache", "dbInitDataBase", StringBuilderCache.release(sb3));
        }
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public void setInitCallback(ISqlCacheLoadCompleteCallbackAidl iSqlCacheLoadCompleteCallbackAidl) {
        this.callback = iSqlCacheLoadCompleteCallbackAidl;
    }

    public SqlDownloadCache(boolean z) {
        if (!z) {
            return;
        }
        this.cacheSynced = false;
        init(false);
    }

    private void addDownloadInfo(final DownloadInfo downloadInfo) {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache sqlDownloadCache;
                TableStatements tableStatements;
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database != null && (tableStatements = (sqlDownloadCache = SqlDownloadCache.this).downloadTableStatements) != null) {
                    try {
                        sqlDownloadCache.insertDownloadInfoInner(downloadInfo, tableStatements.getInsertStatement());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache$14", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        int id = downloadInfo.getId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(th);
                        Logger.taskError("SqlDownloadCache", id, "addDownloadInfo", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo getDownloadInfo(final int i) {
        return (DownloadInfo) runImpl(new Callable<DownloadInfo>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DownloadInfo call() {
                return SqlDownloadCache.this.getDownloadInfoImpl(i);
            }
        }, null);
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean removeDownloadInfo(final int i) {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database != null) {
                    SqlDownloadCache sqlDownloadCache = SqlDownloadCache.this;
                    if (sqlDownloadCache.downloadTableStatements != null) {
                        try {
                            if (sqlDownloadCache.mDownloadDBOptimize) {
                                SqlDownloadCache.this.deleteInner(i, "downloader");
                            } else {
                                SqlDownloadCache sqlDownloadCache2 = SqlDownloadCache.this;
                                sqlDownloadCache2.deleteInner(i, sqlDownloadCache2.downloadTableStatements.getDeleteStatement());
                            }
                            SqlDownloadCache.this.handleDBRelatedData(i, null);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache$16", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            int i2 = i;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Error:");
                            sb.append(th);
                            Logger.taskError("SqlDownloadCache", i2, "removeDownloadInfo", StringBuilderCache.release(sb));
                        }
                    }
                }
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean removeDownloadTaskData(final int i) {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.removeDownloadInfo(i);
                SqlDownloadCache.this.removeSegments(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean updateDownloadInfo(final DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database == null) {
                    return;
                }
                SqlDownloadCache.this.updateDownloadInfoForCurrentThread(downloadInfo);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskIntercept(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskPrepare(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskRetry(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    public void checkAndReportToMonitor(DownloadInfo downloadInfo) {
        int statusAtDbInit;
        if (downloadInfo != null && (statusAtDbInit = downloadInfo.getStatusAtDbInit()) >= 1 && statusAtDbInit <= 11) {
            DownloadMonitorHelper.monitorSendWithGlobalSdkMonitor(DownloadComponentManager.getDownloadMonitorListener(), null, downloadInfo, null, -5);
        }
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getDownloadInfoList(final String str) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.3
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getDownloadInfoListImpl(str);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.4
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getDownloadInfosByFileExtension(final String str) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.10
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getDownloadInfosByFileExtensionImpl(str);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.11
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getDownloadInfosByMonitorScene(final List<String> list) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.19
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getDownloadInfosByMonitorSceneImpl(list);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.20
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    public List<DownloadInfo> getDownloadInfosBySavePath(final String str) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.22
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getDownloadInfosBySavePathImpl(str);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.23
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    public Map<String, Pair<Integer, Long>> getInstalledTimeStampBySavePath(final String str) {
        return (Map) runImpl(new Callable<Map<String, Pair<Integer, Long>>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.24
            @Override // java.util.concurrent.Callable
            public Map<String, Pair<Integer, Long>> call() {
                return SqlDownloadCache.this.getInstalledTimeStampBySavePathImpl(str);
            }
        }, new Fallback<Map<String, Pair<Integer, Long>>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.25
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public Map<String, Pair<Integer, Long>> getDefaultValue() {
                return new HashMap();
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public ArrayList<Segment> getSegments(int i) {
        Map<Long, Segment> segmentMap = getSegmentMap(i);
        if (segmentMap != null && !segmentMap.isEmpty()) {
            return new ArrayList<>(segmentMap.values());
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(final String str) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.6
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getSuccessedDownloadInfosWithMimeTypeImpl(str);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.7
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(final String str) {
        return (List) runImpl(new Callable<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.8
            @Override // java.util.concurrent.Callable
            public List<DownloadInfo> call() {
                return SqlDownloadCache.this.getUnCompletedDownloadInfosWithMimeTypeImpl(str);
            }
        }, new Fallback<List<DownloadInfo>>() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.9
            @Override // com.ss.android.socialbase.downloader.db.SqlDownloadCache.Fallback
            public List<DownloadInfo> getDefaultValue() {
                return new ArrayList();
            }
        });
    }

    public static boolean checkCacheLifeTimeAndRemove(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.getCacheLifeTimeMax() <= 0 || downloadInfo.getDownloadStartTimeStamp() <= 0 || downloadInfo.getDownloadStartTimeStamp() + (downloadInfo.getCacheLifeTimeMax() * 1000) >= System.currentTimeMillis()) {
            return false;
        }
        DownloadUtils.deleteAllDownloadFiles(downloadInfo, true);
        return true;
    }

    public static boolean isHoldDownloadInfo(String str) {
        if (lruHotCacheKeysMap != null && !lruHotCacheKeysMap.isEmpty() && str != null) {
            Iterator<Map.Entry<String, Integer>> it = lruHotCacheKeysMap.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (key != null && str.indexOf(key) != -1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public boolean cacheExist(int i) {
        try {
            if (getDownloadInfo(i) == null) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "cacheExist", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.taskError("SqlDownloadCache", i, "cacheExist", StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public void init(boolean z) {
        if (z) {
            init(new SparseArray<>(), new HashSet(), new ArrayList(), getMimeTypes(), null);
        } else {
            init(new SparseArray<>(), null, null, null, null);
        }
    }

    public void clearAntiHijackDirIfNeeded(List<DownloadInfo> list) {
        if (list == null) {
            return;
        }
        try {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null) {
                    if (downloadInfo.isSavePathRedirected()) {
                        DownloadUtils.clearAntiHijackDir(downloadInfo);
                    }
                    handleDBRelatedData(downloadInfo.getId(), downloadInfo.getSavePath());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "clearAntiHijackDirIfNeeded", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("SqlDownloadCache", "clearAntiHijackDirIfNeeded", "Error:" + th);
        }
    }

    public DownloadInfo getDownloadInfoImpl(int i) {
        Cursor cursorRawQuery;
        ensureDataBaseInit();
        if (database != null) {
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "_id"), new String[]{Integer.toString(i)});
                try {
                    if (cursorRawQuery.moveToNext()) {
                        DownloadInfo downloadInfo = DownloadHelper.parseDownloadInfo(cursorRawQuery);
                        DownloadUtils.safeClose(cursorRawQuery);
                        return downloadInfo;
                    }
                    DownloadUtils.safeClose(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getDownloadInfoImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(th);
                        Logger.taskError("SqlDownloadCache", i, "getDownloadInfoImpl", StringBuilderCache.release(sb));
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
        return null;
    }

    public List<DownloadInfo> getDownloadInfoListImpl(String str) {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "url"), new String[]{str});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getDownloadInfoListImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.globalError("SqlDownloadCache", "getDownloadInfoListImpl", StringBuilderCache.release(sb));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    public List<DownloadInfo> getDownloadInfosBySavePathImpl(String str) {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s LIKE ?", "downloader", "savePath"), new String[]{str});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getDownloadInfosBySavePathImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.globalError("SqlDownloadCache", "getDownloadInfosBySaveInfoImpl", StringBuilderCache.release(sb));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public void removeSegments(int i) {
        ensureDataBaseInit();
        if (database == null) {
            return;
        }
        try {
            if (this.mDownloadDBOptimize) {
                deleteInner(i, "segments");
            } else {
                deleteInner(i, this.segmentTableStatements.getDeleteStatement());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "removeSegments", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.taskError("SqlDownloadCache", i, "removeSegments", StringBuilderCache.release(sb));
        }
    }

    public synchronized void updateDownloadInfoForCurrentThread(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        try {
            if (!cacheExist(downloadInfo.getId())) {
                addDownloadInfo(downloadInfo);
            } else {
                TableStatements tableStatements = this.downloadTableStatements;
                if (tableStatements == null) {
                } else {
                    updateDownloadInfoInner(downloadInfo, tableStatements.getUpdateStatement());
                }
            }
        } finally {
        }
    }

    public List<DownloadInfo> getDownloadInfosByFileExtensionImpl(String str) {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                SQLiteDatabase sQLiteDatabase = database;
                String str2 = String.format("SELECT * FROM %s WHERE %s LIKE ?", "downloader", "name");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%");
                sb.append(str);
                cursorRawQuery = sQLiteDatabase.rawQuery(str2, new String[]{StringBuilderCache.release(sb)});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getDownloadInfosByFileExtensionImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error:");
                    sb2.append(th);
                    Logger.globalError("SqlDownloadCache", "getDownloadInfosByFileExtensionImpl", StringBuilderCache.release(sb2));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    public List<DownloadInfo> getDownloadInfosByMonitorSceneImpl(List<String> list) {
        Cursor cursorRawQuery = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ensureDataBaseInit();
        if (database == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder(String.format("SELECT * FROM %s WHERE %s IN (", "downloader", "monitorScene"));
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append("?,");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            cursorRawQuery = database.rawQuery(sb.toString(), strArr);
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
            }
            DownloadUtils.safeClose(cursorRawQuery);
            return arrayList;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getDownloadInfosByMonitorSceneImpl", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error:");
                sb2.append(th);
                Logger.globalError("SqlDownloadCache", "getDownloadInfosByMonitorSceneImpl", StringBuilderCache.release(sb2));
                DownloadUtils.safeClose(cursorRawQuery);
                return arrayList;
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    public Map<String, Pair<Integer, Long>> getInstalledTimeStampBySavePathImpl(String str) {
        ensureDataBaseInit();
        HashMap map = new HashMap();
        if (database != null) {
            Cursor cursor = null;
            try {
                Cursor cursorRawQuery = database.rawQuery(String.format("SELECT %s, %s, %s, %s FROM %s WHERE %s LIKE ?", "_id", "savePath", "name", "installedTimeStamp", "downloader", "savePath"), new String[]{str});
                try {
                    int iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex = com_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex(cursorRawQuery, "_id");
                    if (iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex == -1) {
                        DownloadUtils.safeClose(cursorRawQuery);
                        return null;
                    }
                    int iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex2 = com_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex(cursorRawQuery, "savePath");
                    if (iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex2 == -1) {
                        DownloadUtils.safeClose(cursorRawQuery);
                        return null;
                    }
                    int iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex3 = com_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex(cursorRawQuery, "name");
                    if (iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex3 == -1) {
                        DownloadUtils.safeClose(cursorRawQuery);
                        return null;
                    }
                    int iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex4 = com_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex(cursorRawQuery, "installedTimeStamp");
                    if (iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex4 == -1) {
                        DownloadUtils.safeClose(cursorRawQuery);
                        return null;
                    }
                    while (cursorRawQuery.moveToNext()) {
                        String absolutePath = new DownloadFile(cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex2), cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex3)).getAbsolutePath();
                        if (!TextUtils.isEmpty(absolutePath)) {
                            map.put(absolutePath, new Pair(Integer.valueOf(cursorRawQuery.getInt(iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex)), Long.valueOf(cursorRawQuery.getLong(iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_2034245810_android_database_Cursor_getColumnIndex4))));
                        }
                    }
                    DownloadUtils.safeClose(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getInstalledTimeStampBySavePathImpl", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(th);
                        Logger.globalError("SqlDownloadCache", "getDownloadInfosBySaveInfoImpl", StringBuilderCache.release(sb));
                        DownloadUtils.safeClose(cursor);
                        return map;
                    } catch (Throwable th2) {
                        DownloadUtils.safeClose(cursor);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return map;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public Map<Long, Segment> getSegmentMap(int i) {
        Cursor cursorRawQuery;
        String string;
        ensureDataBaseInit();
        if (database != null) {
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "segments", "_id"), new String[]{Integer.toString(i)});
                try {
                    if (cursorRawQuery.moveToNext()) {
                        int iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_1528630293_android_database_Cursor_getColumnIndex = com_ss_android_socialbase_downloader_db_SqlDownloadCache_1528630293_android_database_Cursor_getColumnIndex(cursorRawQuery, "info");
                        if (iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_1528630293_android_database_Cursor_getColumnIndex >= 0) {
                            string = cursorRawQuery.getString(iCom_ss_android_socialbase_downloader_db_SqlDownloadCache_1528630293_android_database_Cursor_getColumnIndex);
                        } else {
                            string = null;
                        }
                        HashMap map = new HashMap();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            Segment segment = new Segment(jSONArray.getJSONObject(i2));
                            map.put(Long.valueOf(segment.getStartOffset()), segment);
                        }
                        DownloadUtils.safeClose(cursorRawQuery);
                        return map;
                    }
                    DownloadUtils.safeClose(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getSegmentMap", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(th);
                        Logger.taskError("SqlDownloadCache", i, "getSegmentMap", StringBuilderCache.release(sb));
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
        return null;
    }

    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeTypeImpl(String str) {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s = ? AND %s = ?", "downloader", "mimeType", "status"), new String[]{str, String.valueOf(-3)});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getSuccessedDownloadInfosWithMimeTypeImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.globalError("SqlDownloadCache", "getSuccessedDownloadInfosWithMimeTypeImpl", StringBuilderCache.release(sb));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeTypeImpl(String str) {
        ensureDataBaseInit();
        ArrayList arrayList = new ArrayList();
        if (database != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = database.rawQuery(String.format("SELECT * FROM %s WHERE %s = ? AND %s IN (?,?,?,?,?)", "downloader", "mimeType", "status"), new String[]{str, String.valueOf(-1), String.valueOf(-2), String.valueOf(-7), String.valueOf(-4), String.valueOf(-5)});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(DownloadHelper.parseDownloadInfo(cursorRawQuery));
                }
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "getUnCompletedDownloadInfosWithMimeTypeImpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.globalError("SqlDownloadCache", "getUnCompletedDownloadInfosWithMimeTypeImpl", StringBuilderCache.release(sb));
                    DownloadUtils.safeClose(cursorRawQuery);
                    return arrayList;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    private void update(final int i, final ContentValues contentValues) {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database == null) {
                    return;
                }
                SqlDownloadCache.this.updateInner(i, contentValues);
            }
        });
    }

    public void clearDBSuccessedDownloadInfo(final String str, final String str2) {
        DownloadComponentManager.submitDBTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SqlDownloadCache.this.ensureDataBaseInit();
                if (SqlDownloadCache.database == null) {
                    return;
                }
                SqlDownloadCache.this.clearDBSuccessedDownloadInfoImpl(str, str2);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskCancel(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-4));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskPause(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskProgress(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskCompleted(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskError(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j));
        if (j > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        update(i, contentValues);
        return null;
    }

    public void deleteInner(int i, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                sQLiteStatement.bindLong(1, i);
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "deleteInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.taskError("SqlDownloadCache", i, "deleteInner", StringBuilderCache.release(sb));
        }
    }

    private <T> T runImpl(Callable<T> callable, Fallback<T> fallback) {
        int i = mainThreadDbOPMaxTime;
        if (i > 0 && DownloadUtils.isMainThread()) {
            try {
                return DownloadComponentManager.getDBThreadExecutorService().submit(callable).get(i, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "runImpl", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.globalError("SqlDownloadCache", "runImpl", "Get Error: " + th);
            }
        } else {
            try {
                return callable.call();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.db.SqlDownloadCache", "runImpl", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                Logger.globalError("SqlDownloadCache", "runImpl", "Call Error: " + th2);
            }
        }
        if (fallback != null) {
            return fallback.getDefaultValue();
        }
        return null;
    }

    private void updateDownloadInfoInner(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo != null && sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    downloadInfo.bindValue(sQLiteStatement);
                    sQLiteStatement.bindLong(downloadInfo.getBindValueCount() + 1, downloadInfo.getId());
                    sQLiteStatement.execute();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "updateDownloadInfoInner", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                int id = downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.taskError("SqlDownloadCache", id, "updateDownloadInfoInner", StringBuilderCache.release(sb));
            }
        }
    }

    public void clearDBSuccessedDownloadInfoImpl(String str, String str2) {
        try {
            safeBeginTransaction();
            database.delete("downloader", String.format("%s LIKE ? AND %s LIKE ? AND %s = ?", "savePath", "name", "status"), new String[]{str, str2, String.valueOf(-3)});
            database.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    public void deleteInner(int i, String str) {
        try {
            safeBeginTransaction();
            database.delete(str, "_id = ?", new String[]{String.valueOf(i)});
            database.setTransactionSuccessful();
        } finally {
            try {
            } finally {
            }
        }
    }

    public void handleDBRelatedData(int i, String str) {
        DownloadInfo downloadInfo;
        if (mEnableRemoveDownloadSPInfo) {
            KevaSpAopHook.getSharedPreferences(DownloadComponentManager.getAppContext(), "sp_download_info", 0).edit().remove(Integer.toString(i)).apply();
        }
        if (mExternalDownload && mExternalDownloadIdSets.contains(Integer.valueOf(i))) {
            mExternalDownloadIdSets.remove(Integer.valueOf(i));
            try {
                if (TextUtils.isEmpty(str) && (downloadInfo = getDownloadInfo(i)) != null) {
                    str = downloadInfo.getSavePath();
                }
                if (!TextUtils.isEmpty(str)) {
                    DownloadFileUtils.deleteUri(Uri.parse(str));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "handleDBRelatedData", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.taskError("SqlDownloadCache", i, "handleRelatedData", StringBuilderCache.release(sb));
            }
        }
    }

    public void insertDownloadInfoInner(DownloadInfo downloadInfo, SQLiteStatement sQLiteStatement) {
        if (downloadInfo != null && sQLiteStatement != null) {
            try {
                synchronized (sQLiteStatement) {
                    downloadInfo.bindValue(sQLiteStatement);
                    sQLiteStatement.executeInsert();
                }
                if (mExternalDownload && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())) {
                    mExternalDownloadIdSets.add(Integer.valueOf(downloadInfo.getId()));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "insertDownloadInfoInner", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                int id = downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.taskError("SqlDownloadCache", id, "insertDownloadInfoInner", StringBuilderCache.release(sb));
            }
        }
    }

    public void updateInner(int i, ContentValues contentValues) {
        int i2 = 10;
        while (database.isDbLockedByCurrentThread() && i2 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "updateInner", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error:");
                    sb.append(th);
                    Logger.taskError("SqlDownloadCache", i, "updateInner", StringBuilderCache.release(sb));
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.db.SqlDownloadCache", "updateInner", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error2:");
                sb2.append(th2);
                Logger.taskError("SqlDownloadCache", i, "updateInner", StringBuilderCache.release(sb2));
                return;
            }
        }
        database.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
    }

    public void loadCacheFromDB(List<DownloadInfo> list, SparseArray<DownloadInfo> sparseArray) {
        int size = sparseArray.size();
        if (size >= 0 && database != null) {
            synchronized (database) {
                try {
                    safeBeginTransaction();
                    if (!list.isEmpty()) {
                        String[] strArr = new String[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            strArr[i] = String.valueOf(list.get(i).getId());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CAST(_id AS TEXT) IN (");
                        sb.append(new String(new char[list.size() - 1]).replace("\u0000", "?,"));
                        sb.append("?)");
                        database.delete("downloader", StringBuilderCache.release(sb), strArr);
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        int iKeyAt = sparseArray.keyAt(i2);
                        DownloadInfo downloadInfo = sparseArray.get(iKeyAt);
                        database.delete("downloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                        database.insert("downloader", null, DownloadHelper.toContentValues(downloadInfo));
                    }
                    database.setTransactionSuccessful();
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadCache
    public boolean updateSegments(int i, Map<Long, Segment> map) throws SQLException {
        ensureDataBaseInit();
        if (database == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Long, Segment> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    jSONArray.put(entry.getValue().toJson());
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "updateSegments", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(th);
            Logger.taskError("SqlDownloadCache", i, "updateSegments", StringBuilderCache.release(sb));
        }
        SQLiteStatement insertOrReplaceStatement = this.segmentTableStatements.getInsertOrReplaceStatement();
        if (insertOrReplaceStatement == null) {
            Logger.taskError("SqlDownloadCache", i, "updateSegments", "UpdateSegments statement is null");
            return false;
        }
        synchronized (insertOrReplaceStatement) {
            insertOrReplaceStatement.clearBindings();
            insertOrReplaceStatement.bindLong(1, i);
            insertOrReplaceStatement.bindString(2, jSONArray.toString());
            insertOrReplaceStatement.execute();
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.db.ISqlDownloadCacheAidl
    public DownloadInfo OnDownloadTaskConnected(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        update(i, contentValues);
        return null;
    }

    public boolean checkAndRemoveDownloadInfo(DownloadInfo downloadInfo, boolean z, long j, boolean z2) {
        if (this.isCheckCacheEnable && downloadInfo.getCacheLifeTimeMax() > 0 && downloadInfo.getDownloadStartTimeStamp() > 0 && downloadInfo.getDownloadStartTimeStamp() + (downloadInfo.getCacheLifeTimeMax() * 1000) < System.currentTimeMillis()) {
            if (z2) {
                return true;
            }
            DownloadUtils.deleteAllDownloadFiles(downloadInfo, true);
            return true;
        }
        if (z && DownloadFileUtils.isAtLeastAndroidQ() && !DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()) && DownloadFileUtils.isFilePathInExternalPublicDir(downloadInfo.getSavePath())) {
            return true;
        }
        if (j <= 0 || downloadInfo.getStatus() == -3 || downloadInfo.getLastDownloadTime() + (j * 1000) >= System.currentTimeMillis()) {
            return false;
        }
        if (z2) {
            return true;
        }
        DownloadUtils.deleteAllDownloadFiles(downloadInfo, false);
        return true;
    }

    public void onInitFinish(SparseArray<DownloadInfo> sparseArray, Set<Integer> set, List<DownloadInfo> list, boolean z) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run onInitFinish:");
            sb.append(this.callback);
            Logger.globalDebug("SqlDownloadCache", "onInitFinish", StringBuilderCache.release(sb));
        }
        try {
            HashMap mapSparseArrayToHashMap = DownloadHelper.sparseArrayToHashMap(sparseArray);
            Map<Integer, DownloadInfo> mapListConvertToMap = DownloadHelper.listConvertToMap(list);
            List<Integer> convertToList = DownloadHelper.setConvertToList(set);
            ISqlCacheLoadCompleteCallbackAidl iSqlCacheLoadCompleteCallbackAidl = this.callback;
            if (iSqlCacheLoadCompleteCallbackAidl != null) {
                iSqlCacheLoadCompleteCallbackAidl.callback(mapSparseArrayToHashMap, convertToList, mapListConvertToMap, z);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "oinfin1", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error:");
                sb2.append(th);
                Logger.globalDebug("SqlDownloadCache", "onInitFinish", StringBuilderCache.release(sb2));
            }
        }
    }

    public boolean handleSuccess(DownloadInfo downloadInfo, boolean z, boolean z2, Cleaner cleaner, boolean z3) {
        boolean z4;
        if (downloadInfo.getStatus() != -3) {
            return z2;
        }
        boolean zIsFileExist = DownloadUtils.isFileExist(downloadInfo.getSavePath(), downloadInfo.getName());
        if (downloadInfo.getInstalledTimeStamp() > 0 && (DownloadDirUtils.isSavePathSecurity(downloadInfo.getSavePath()) || (mExternalDownload && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath())))) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (zIsFileExist) {
            if (z4) {
                if (z3) {
                    cleaner.forceUpdateCleanDownloadId(downloadInfo, true);
                    return z2;
                }
                DownloadUtils.deleteAllDownloadFiles(downloadInfo);
            }
            return z2;
        }
        if (z) {
            return true;
        }
        if (!z4) {
            downloadInfo.erase();
        }
        return z2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ISqlDownloadCache
    public void init(final SparseArray<DownloadInfo> sparseArray, final Set<Integer> set, final List<DownloadInfo> list, final List<String> list2, final SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback) {
        try {
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.db.SqlDownloadCache.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:229:0x04c7  */
                /* JADX WARN: Removed duplicated region for block: B:232:0x04e8  */
                /* JADX WARN: Removed duplicated region for block: B:238:0x052c  */
                /* JADX WARN: Removed duplicated region for block: B:241:0x054d  */
                /* JADX WARN: Removed duplicated region for block: B:244:0x0567 A[PHI: r0 r4
                  0x0567: PHI (r0v35 com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback) = 
                  (r0v68 com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback)
                  (r0v89 com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback)
                 binds: [B:234:0x0500, B:243:0x0565] A[DONT_GENERATE, DONT_INLINE]
                  0x0567: PHI (r4v1 boolean) = (r4v4 boolean), (r4v5 boolean) binds: [B:234:0x0500, B:243:0x0565] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:283:0x02ab A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:287:0x0294 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:290:0x03b3 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:295:0x045e A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0203  */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0208  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x022a A[Catch: all -> 0x0479, TryCatch #6 {all -> 0x0479, blocks: (B:67:0x01e9, B:69:0x01ed, B:71:0x01f1, B:73:0x01fc, B:78:0x020c, B:80:0x0212, B:81:0x021e, B:83:0x022a, B:85:0x0241, B:87:0x0247, B:88:0x024b, B:91:0x0253), top: B:271:0x01e9 }] */
                /* JADX WARN: Removed duplicated region for block: B:85:0x0241 A[Catch: all -> 0x0479, TryCatch #6 {all -> 0x0479, blocks: (B:67:0x01e9, B:69:0x01ed, B:71:0x01f1, B:73:0x01fc, B:78:0x020c, B:80:0x0212, B:81:0x021e, B:83:0x022a, B:85:0x0241, B:87:0x0247, B:88:0x024b, B:91:0x0253), top: B:271:0x01e9 }] */
                /* JADX WARN: Removed duplicated region for block: B:90:0x0251  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 1528
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.db.SqlDownloadCache.AnonymousClass1.run():void");
                }
            };
            ExecutorService dBThreadExecutorService = DownloadComponentManager.getDBThreadExecutorService();
            if (dBThreadExecutorService != null) {
                dBThreadExecutorService.execute(runnable);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error2:");
            sb.append(th);
            Logger.globalError("SqlDownloadCache", "init", StringBuilderCache.release(sb));
        }
    }

    private void callbackDownloadInfo(boolean z, List<DownloadInfo> list, SparseArray<DownloadInfo> sparseArray, SparseArray<DownloadInfo> sparseArray2, Set<Integer> set, List<DownloadInfo> list2, SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback) {
        if (Logger.alog()) {
            Logger.globalDebug("SqlDownloadCache", "callbackDownloadInfo", "Run");
        }
        clearAntiHijackDirIfNeeded(list);
        loadCacheFromDB(list, sparseArray);
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run Callback:");
            sb.append(sqlCacheLoadCompleteCallback);
            Logger.globalDebug("SqlDownloadCache", "callbackDownloadInfo", StringBuilderCache.release(sb));
        }
        if (sqlCacheLoadCompleteCallback != null) {
            sqlCacheLoadCompleteCallback.callback(z);
        }
        onInitFinish(sparseArray2, set, list2, z);
        sparseArray.clear();
        list.clear();
        sparseArray2.clear();
        if (z) {
            return;
        }
        try {
            if (Logger.debug()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Sleep:");
                sb2.append(this.singleLoadSleepTimeMs);
                Logger.globalDebug("SqlDownloadCache", "newInit", StringBuilderCache.release(sb2));
            }
            Thread.sleep(this.singleLoadSleepTimeMs);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.SqlDownloadCache", "callbackDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Sleep:");
            sb3.append(th);
            Logger.globalError("SqlDownloadCache", "newInit", StringBuilderCache.release(sb3));
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type int to boolean for r0v17 ??
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:138)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.inline(CodeShrinkVisitor.java:213)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:73)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:48)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:39)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r56v0, types: [com.ss.android.socialbase.downloader.db.SqlDownloadCache] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public void newBatchInit(com.ss.android.socialbase.downloader.model.DownloadDBInitInfo r57, android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadInfo> r58, java.util.Set<java.lang.Integer> r59, java.util.List<com.ss.android.socialbase.downloader.model.DownloadInfo> r60, java.util.List<java.lang.String> r61, com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback r62, com.ss.android.socialbase.downloader.cleaner.Cleaner r63) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.db.SqlDownloadCache.newBatchInit(com.ss.android.socialbase.downloader.model.DownloadDBInitInfo, android.util.SparseArray, java.util.Set, java.util.List, java.util.List, com.ss.android.socialbase.downloader.db.SqlCacheLoadCompleteCallback, com.ss.android.socialbase.downloader.cleaner.Cleaner):void");
    }
}
