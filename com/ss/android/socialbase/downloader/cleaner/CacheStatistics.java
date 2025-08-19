package com.ss.android.socialbase.downloader.cleaner;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CacheStatistics {
    public static final int TEMP_SUFFIX_LENGTH = 3;
    public Map<String, Map<String, DownloadDiskInfo>> mPathDiskInfoMap = new HashMap();
    public int mTopCacheCount;

    public class CacheSize implements Comparable<CacheSize> {
        public int mCount;
        public long mDuration;
        public String mName;
        public long mSize;
        public long mTpSize;

        public int hashCode() {
            return Objects.hash(this.mName);
        }

        public CacheSize() {
        }

        @Override // java.lang.Comparable
        public int compareTo(CacheSize cacheSize) {
            long j = this.mSize + this.mTpSize;
            long j2 = cacheSize.mSize + cacheSize.mTpSize;
            if (j == j2) {
                return 0;
            }
            if (j > j2) {
                return -1;
            }
            return 1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return Objects.equals(this.mName, ((CacheSize) obj).mName);
            }
            return false;
        }
    }

    private void report() throws JSONException {
        if (this.mPathDiskInfoMap.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Map<String, DownloadDiskInfo>> entry : this.mPathDiskInfoMap.entrySet()) {
            String key = entry.getKey();
            Map<String, DownloadDiskInfo> value = entry.getValue();
            if (!value.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, DownloadDiskInfo> entry2 : value.entrySet()) {
                    String key2 = entry2.getKey();
                    DownloadDiskInfo value2 = entry2.getValue();
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("size", value2.mTotalCache.mSize);
                    jSONObject4.put("tpSize", value2.mTotalCache.mTpSize);
                    jSONObject4.put("duration", value2.mTotalCache.mDuration);
                    jSONObject4.put("count", value2.mTotalCache.mCount);
                    jSONObject3.put("totalCache", jSONObject4);
                    JSONArray jSONArray = new JSONArray();
                    int i = 0;
                    for (CacheSize cacheSize : value2.mTopCache) {
                        i++;
                        if (i <= this.mTopCacheCount) {
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("size", cacheSize.mSize);
                            jSONObject5.put("tpSize", cacheSize.mTpSize);
                            jSONObject5.put("name", cacheSize.mName);
                            jSONObject5.put("duration", cacheSize.mDuration);
                            jSONArray.put(jSONObject5);
                        }
                    }
                    jSONObject3.put("topCache", jSONArray);
                    jSONObject2.put(key2, jSONObject3);
                }
                jSONObject.put(key, jSONObject2);
            }
        }
        if (jSONObject.length() <= 0) {
            return;
        }
        DownloadMonitorHelper.monitorDownloadDiskCache(jSONObject);
    }

    public class DownloadDiskInfo {
        public Set<CacheSize> mTopCache;
        public CacheSize mTotalCache;

        public DownloadDiskInfo() {
            this.mTotalCache = new CacheSize();
            this.mTopCache = new TreeSet();
        }
    }

    public void runImpl(CleanerConfig cleanerConfig) throws JSONException {
        this.mTopCacheCount = DownloadSetting.obtainGlobal().optInt("monitor_cache_top_count");
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TopCacheCount:");
            sb.append(this.mTopCacheCount);
            Logger.globalDebug("CleanerStatistics", "run", StringBuilderCache.release(sb));
        }
        if (this.mTopCacheCount <= 0) {
            return;
        }
        handleCachePath(cleanerConfig);
        report();
    }

    private void handleCachePath(File file) {
        Map<String, DownloadDiskInfo> map = this.mPathDiskInfoMap.get(file.getAbsolutePath());
        if (map == null) {
            map = new HashMap<>();
            this.mPathDiskInfoMap.put(file.getAbsolutePath(), map);
        }
        Downloader downloader = Downloader.getInstance(DownloadComponentManager.getAppContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("%");
        List<DownloadInfo> downloadInfosBySavePath = downloader.getDownloadInfosBySavePath(StringBuilderCache.release(sb));
        HashMap map2 = new HashMap();
        if (downloadInfosBySavePath != null && !downloadInfosBySavePath.isEmpty()) {
            for (DownloadInfo downloadInfo : downloadInfosBySavePath) {
                map2.put(new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName()).getAbsolutePath(), downloadInfo);
            }
        }
        handleCacheSize(file, map, map2);
    }

    public static void start(final CleanerConfig cleanerConfig) {
        if (Logger.debug()) {
            Logger.globalDebug("CleanerStatistics", "start", "Run");
        }
        int iOptInt = DownloadSetting.obtainGlobal().optInt("monitor_cache_delay_time_s");
        if (iOptInt <= 0) {
            return;
        }
        int iOptInt2 = DownloadSetting.obtainGlobal().optInt("monitor_cache_interval_d");
        if (iOptInt2 > 0) {
            long cacheLastReportTime = cleanerConfig.getCacheLastReportTime();
            if (cacheLastReportTime > 0 && System.currentTimeMillis() - cacheLastReportTime < iOptInt2 * 86400000) {
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("It has already been reported, lastReportTime:");
                    sb.append(cacheLastReportTime);
                    Logger.globalDebug("CleanerStatistics", "start", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            cleanerConfig.updateCacheReportTime();
        }
        if (DownloadComponentManager.getAppContext() == null) {
            return;
        }
        DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.CacheStatistics.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (Logger.debug()) {
                    Logger.globalDebug("CleanerStatistics", "start", "Run Start");
                }
                try {
                    new CacheStatistics().runImpl(cleanerConfig);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CacheStatistics$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.globalError("CleanerStatistics", "start", "Error:" + th);
                }
                if (Logger.debug()) {
                    Logger.globalDebug("CleanerStatistics", "start", "Run End");
                }
            }
        }, iOptInt, TimeUnit.SECONDS);
    }

    private void handleCachePath(CleanerConfig cleanerConfig) {
        JSONArray jSONArrayOptJSONArray;
        if (!TextUtils.isEmpty(DownloadComponentManager.getAppContext().getPackageName()) && (jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("monitor_cache_path_list")) != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                File realExternalFile = CleanerConfig.getRealExternalFile(strOptString, cleanerConfig.getPackageName());
                if (realExternalFile != null && realExternalFile.isDirectory()) {
                    handleCachePath(realExternalFile);
                } else {
                    File realInternalFile = CleanerConfig.getRealInternalFile(strOptString, cleanerConfig.getPackageName());
                    if (realInternalFile != null && realInternalFile.isDirectory()) {
                        handleCachePath(realInternalFile);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleCacheSize(java.io.File r9, java.util.Map<java.lang.String, com.ss.android.socialbase.downloader.cleaner.CacheStatistics.DownloadDiskInfo> r10, java.util.Map<java.lang.String, com.ss.android.socialbase.downloader.model.DownloadInfo> r11) {
        /*
            r8 = this;
            if (r9 == 0) goto Lc1
            boolean r0 = r9.exists()
            if (r0 == 0) goto Lc1
            boolean r0 = r9.isFile()
            r2 = 0
            if (r0 == 0) goto La5
            java.lang.String r3 = r9.getAbsolutePath()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L1a
            return
        L1a:
            java.lang.String r0 = ".tp"
            boolean r0 = r3.endsWith(r0)
            if (r0 == 0) goto La3
            int r0 = r3.length()
            int r1 = com.ss.android.socialbase.downloader.cleaner.CacheStatistics.TEMP_SUFFIX_LENGTH
            if (r0 <= r1) goto La3
            int r0 = r3.length()
            int r0 = r0 - r1
            java.lang.String r3 = r3.substring(r2, r0)
        L33:
            java.lang.Object r0 = r11.get(r3)
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = (com.ss.android.socialbase.downloader.model.DownloadInfo) r0
            if (r0 != 0) goto L96
            java.lang.String r5 = "NoMatchDB"
        L3d:
            java.lang.Object r7 = r10.get(r5)
            com.ss.android.socialbase.downloader.cleaner.CacheStatistics$DownloadDiskInfo r7 = (com.ss.android.socialbase.downloader.cleaner.CacheStatistics.DownloadDiskInfo) r7
            r0 = 0
            if (r7 != 0) goto L4b
            com.ss.android.socialbase.downloader.cleaner.CacheStatistics$DownloadDiskInfo r7 = new com.ss.android.socialbase.downloader.cleaner.CacheStatistics$DownloadDiskInfo
            r7.<init>()
        L4b:
            com.ss.android.socialbase.downloader.cleaner.CacheStatistics$CacheSize r4 = new com.ss.android.socialbase.downloader.cleaner.CacheStatistics$CacheSize
            r4.<init>()
            if (r2 == 0) goto L8f
            long r0 = r9.length()
            r4.mSize = r0
        L58:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r9.lastModified()
            long r0 = r0 - r2
            r4.mDuration = r0
            java.lang.String r0 = r9.getName()
            r4.mName = r0
            java.util.Set<com.ss.android.socialbase.downloader.cleaner.CacheStatistics$CacheSize> r0 = r7.mTopCache
            r0.add(r4)
            com.ss.android.socialbase.downloader.cleaner.CacheStatistics$CacheSize r6 = r7.mTotalCache
            long r2 = r6.mSize
            long r0 = r4.mSize
            long r2 = r2 + r0
            r6.mSize = r2
            long r2 = r6.mTpSize
            long r0 = r4.mTpSize
            long r2 = r2 + r0
            r6.mTpSize = r2
            long r0 = r6.mDuration
            long r2 = r4.mDuration
            long r0 = r0 + r2
            r6.mDuration = r0
            int r0 = r6.mCount
            int r0 = r0 + 1
            r6.mCount = r0
            r10.put(r5, r7)
            return
        L8f:
            long r0 = r9.length()
            r4.mTpSize = r0
            goto L58
        L96:
            java.lang.String r5 = r0.getMonitorScene()
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L3d
            java.lang.String r5 = "UNKNOWN"
            goto L3d
        La3:
            r2 = 1
            goto L33
        La5:
            boolean r0 = r9.isDirectory()
            if (r0 != 0) goto Lac
            return
        Lac:
            java.io.File[] r1 = r9.listFiles()
            if (r1 == 0) goto Lc1
            int r0 = r1.length
            if (r0 > 0) goto Lb6
            return
        Lb6:
            int r0 = r1.length
            if (r2 >= r0) goto Lc1
            r0 = r1[r2]
            r8.handleCacheSize(r0, r10, r11)
            int r2 = r2 + 1
            goto Lb6
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.cleaner.CacheStatistics.handleCacheSize(java.io.File, java.util.Map, java.util.Map):void");
    }
}
