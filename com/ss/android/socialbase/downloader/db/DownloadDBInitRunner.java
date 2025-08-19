package com.ss.android.socialbase.downloader.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Debug;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadDBListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadDBInitInfo;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes35.dex */
public class DownloadDBInitRunner {
    public List<DownloadInfo> mAutoResumeList;
    public SqlCacheLoadCompleteCallback mCallback;
    public ISqlCacheLoadCompleteCallbackAidl mCallbackAidl;
    public SparseArray<DownloadInfo> mCopyDownloadInfoMap;
    public SQLiteDatabase mDatabase;
    public DownloadDBInitInfo mDbInfo;
    public int mLruLimit = -1;
    public Set<Integer> mLruMemoryCacheId;
    public List<String> mMimeTypes;
    public int mSingleLoadCountLimit;
    public long mSingleLoadSleepTimeMs;
    public Set<Integer> mUnreadDBSet;

    private void startImpl() {
        DownloadDBInitInfo downloadDBInitInfo = this.mDbInfo;
        downloadDBInitInfo.diskCacheCount = -1;
        downloadDBInitInfo.diskCacheSize = -1L;
        if (this.mUnreadDBSet != null) {
            this.mLruLimit = SqlDownloadCache.DOWNLOAD_CACHE_LRU_CAPACITY_MAX;
            this.mLruMemoryCacheId = new HashSet();
        }
        loadNormalData();
        loadLruUnreadDBData();
    }

    private void loadLruUnreadDBData() {
        Set<Integer> set = this.mLruMemoryCacheId;
        if (set != null && set.size() >= this.mLruLimit) {
            String strBuildQuery = buildQuery("_id", -1);
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Run sql:");
                sb.append(strBuildQuery);
                Logger.globalDebug("DownloadDBInitRunner", "loadLruUnreadDBData", StringBuilderCache.release(sb));
            }
            handleUnreadDBIdData(strBuildQuery);
        }
    }

    private void loadNormalData() {
        String strBuildQuery = buildQuery("*", this.mLruLimit);
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run sql:");
            sb.append(strBuildQuery);
            Logger.globalDebug("DownloadDBInitRunner", "loadNormalData", StringBuilderCache.release(sb));
        }
        handleDownloadInfoData(strBuildQuery);
    }

    public void start() {
        if (Logger.alog()) {
            Logger.globalDebug("DownloadDBInitRunner", "start", "Run Start");
        }
        try {
            startImpl();
        } finally {
            callbackDownloadInfo(true);
            onInitEnd(this.mDbInfo);
            if (Logger.alog()) {
                Logger.globalDebug("DownloadDBInitRunner", "start", "Run End");
            }
            DownloadBackgroundCleaner.startBackgroundCleaner();
        }
    }

    public static void onInitEnd(DownloadDBInitInfo downloadDBInitInfo) {
        downloadDBInitInfo.initDuration = System.currentTimeMillis() - downloadDBInitInfo.initDuration;
        downloadDBInitInfo.initCpuDuration = Debug.threadCpuTimeNanos() - downloadDBInitInfo.initCpuDuration;
        DownloadMonitorHelper.monitorDownloadDB(downloadDBInitInfo);
        IDownloadDBListener downloadDBListener = DownloadComponentManager.getDownloadDBListener();
        if (downloadDBListener != null) {
            downloadDBListener.onInitFinish(downloadDBInitInfo);
        }
        DownloadDiskReporter.reportDbInfo(downloadDBInitInfo);
    }

    private void handleUnreadDBIdData(String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.mDatabase.rawQuery(str, null);
            if (Logger.alog()) {
                Logger.globalDebug("DownloadDBInitRunner", "handleUnreadDBIdData", "Count:" + cursorRawQuery.getCount());
            }
            while (cursorRawQuery.moveToNext()) {
                int downloadId = SqlDownloadHelper.parseDownloadId(cursorRawQuery);
                if (!this.mLruMemoryCacheId.contains(Integer.valueOf(downloadId))) {
                    this.mUnreadDBSet.add(Integer.valueOf(downloadId));
                }
            }
            DownloadUtils.safeClose(cursorRawQuery);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDBInitRunner", "handleUnreadDBIdData", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadDBInitRunner", "handleUnreadDBIdData", "Error:" + th);
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    private void callbackDownloadInfo(boolean z) {
        SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback = this.mCallback;
        if (sqlCacheLoadCompleteCallback != null) {
            sqlCacheLoadCompleteCallback.callback(z);
        }
        if (this.mCallbackAidl != null) {
            HashMap mapSparseArrayToHashMap = DownloadHelper.sparseArrayToHashMap(this.mCopyDownloadInfoMap);
            Map<Integer, DownloadInfo> mapListConvertToMap = DownloadHelper.listConvertToMap(this.mAutoResumeList);
            try {
                this.mCallbackAidl.callback(mapSparseArrayToHashMap, DownloadHelper.setConvertToList(this.mUnreadDBSet), mapListConvertToMap, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDBInitRunner", "callbackDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.globalError("DownloadDBInitRunner", "callbackDownloadInfo", StringBuilderCache.release(sb));
            }
        }
        this.mCopyDownloadInfoMap.clear();
        if (z) {
            if (Logger.debug()) {
                Logger.globalDebug("DownloadDBInitRunner", "callbackDownloadInfo", "Finish");
            }
        } else if (this.mSingleLoadSleepTimeMs > 0) {
            if (Logger.debug()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Sleep:");
                sb2.append(this.mSingleLoadSleepTimeMs);
                Logger.globalDebug("DownloadDBInitRunner", "callbackDownloadInfo", StringBuilderCache.release(sb2));
            }
            try {
                Thread.sleep(this.mSingleLoadSleepTimeMs);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.db.DownloadDBInitRunner", "callbackDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void handleDownloadInfoData(String str) {
        DownloadInfo partialDownloadInfo;
        List<String> list;
        DownloadHelper.SceneLruLimitInfo sceneLruLimitInfo;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = this.mDatabase.rawQuery(str, null);
            if (Logger.alog()) {
                Logger.globalDebug("DownloadDBInitRunner", "handleDownloadInfoData", "Count:" + cursorRawQuery.getCount());
            }
            SqlDownloadHelper.loadDownloadInfoIndex(cursorRawQuery);
            DownloadInfo.setOptimizeMonitorLoad(true);
            Map<String, DownloadHelper.SceneLruLimitInfo> dbInitSceneLruLimitMap = DownloadHelper.getDbInitSceneLruLimitMap();
            while (true) {
                int i = 0;
                while (cursorRawQuery.moveToNext()) {
                    if (dbInitSceneLruLimitMap != null) {
                        partialDownloadInfo = new DownloadInfo();
                        boolean monitorScene = SqlDownloadHelper.parseMonitorScene(cursorRawQuery, partialDownloadInfo);
                        String monitorScene2 = partialDownloadInfo.getMonitorScene();
                        if (!TextUtils.isEmpty(monitorScene2) && (sceneLruLimitInfo = dbInitSceneLruLimitMap.get(monitorScene2)) != null) {
                            int i2 = sceneLruLimitInfo.curCount;
                            if (i2 <= sceneLruLimitInfo.limit) {
                                sceneLruLimitInfo.curCount = i2 + 1;
                            } else {
                                continue;
                            }
                        }
                        SqlDownloadHelper.parsePartialDownloadInfo(cursorRawQuery, partialDownloadInfo, monitorScene);
                    } else {
                        partialDownloadInfo = SqlDownloadHelper.parsePartialDownloadInfo(cursorRawQuery);
                    }
                    SqlDownloadHelper.parseAllRemainingDownloadInfo(cursorRawQuery, partialDownloadInfo);
                    if (partialDownloadInfo.isCanResumeFromBreakPointStatus()) {
                        partialDownloadInfo.setDBInitStatus(partialDownloadInfo.getStatus());
                        partialDownloadInfo.setStatus(-5);
                    }
                    if (partialDownloadInfo.getStatus() != -3 && partialDownloadInfo.getStatus() != 11 && !partialDownloadInfo.isFileDataValidOptimize()) {
                        partialDownloadInfo.reset();
                    } else if (partialDownloadInfo.getStatus() == 11) {
                        partialDownloadInfo.setStatus(-5);
                    }
                    Set<Integer> set = this.mLruMemoryCacheId;
                    if (set != null) {
                        set.add(Integer.valueOf(partialDownloadInfo.getId()));
                        if (this.mAutoResumeList != null && (list = this.mMimeTypes) != null && !list.isEmpty() && this.mMimeTypes.contains(partialDownloadInfo.getMimeType()) && (DownloadSetting.obtain(partialDownloadInfo).optInt("enable_notification_ui") >= 2 || partialDownloadInfo.getRealStatus() != -2 || partialDownloadInfo.isPauseReserveOnWifi())) {
                            this.mAutoResumeList.add(partialDownloadInfo);
                        }
                    }
                    this.mCopyDownloadInfoMap.put(partialDownloadInfo.getId(), partialDownloadInfo);
                    int i3 = this.mSingleLoadCountLimit;
                    if (i3 <= 0 || (i = i + 1) < i3) {
                    }
                }
                this.mDbInfo.memoryCacheCount = this.mCopyDownloadInfoMap.size();
                DownloadUtils.safeClose(cursorRawQuery);
                return;
                callbackDownloadInfo(false);
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDBInitRunner", "handleDownloadInfoData", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("DownloadDBInitRunner", "handleDownloadInfoData", "Error:" + th);
                DownloadUtils.safeClose(cursorRawQuery);
            } catch (Throwable th2) {
                DownloadUtils.safeClose(cursorRawQuery);
                throw th2;
            }
        }
    }

    private String buildQuery(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        sb.append(str);
        sb.append(" FROM ");
        sb.append("downloader");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        buildQueryString(sb2, "monitorScene", DownloadHelper.getDbInitSceneSet());
        buildQueryString(sb2, "mimeType", DownloadHelper.getSkipDbInitExpectMimeTypeSet());
        if (i > 0) {
            sb2.append(" LIMIT ");
            sb2.append(i);
        }
        return sb2.toString();
    }

    private void buildQueryString(StringBuilder sb, String str, Set<String> set) {
        if (set != null && !set.isEmpty()) {
            if (sb.indexOf(" WHERE ") < 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                sb2.append(str);
                sb2.append(" IN (");
                sb.append(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" OR ");
                sb3.append(str);
                sb3.append(" IN (");
                sb.append(StringBuilderCache.release(sb3));
            }
            for (String str2 : set) {
                sb.append("\"");
                sb.append(str2);
                sb.append("\",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
        }
    }

    public DownloadDBInitRunner(SQLiteDatabase sQLiteDatabase, DownloadDBInitInfo downloadDBInitInfo, SparseArray<DownloadInfo> sparseArray, Set<Integer> set, List<DownloadInfo> list, List<String> list2, SqlCacheLoadCompleteCallback sqlCacheLoadCompleteCallback, ISqlCacheLoadCompleteCallbackAidl iSqlCacheLoadCompleteCallbackAidl, int i, long j) {
        this.mDatabase = sQLiteDatabase;
        this.mDbInfo = downloadDBInitInfo;
        this.mCopyDownloadInfoMap = sparseArray;
        this.mUnreadDBSet = set;
        this.mAutoResumeList = list;
        this.mMimeTypes = list2;
        this.mCallback = sqlCacheLoadCompleteCallback;
        this.mCallbackAidl = iSqlCacheLoadCompleteCallbackAidl;
        this.mSingleLoadCountLimit = i;
        this.mSingleLoadSleepTimeMs = j;
    }
}
