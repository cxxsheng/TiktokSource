package com.ss.android.socialbase.downloader.cleaner;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.cleaner.CleanerImpl;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class CacheKeyCleaner implements CleanerImpl.CleanerHandler {
    public Map<Integer, List<Integer>> mCleanCacheKeyMaps;
    public CleanerConfig mCleanerConfig;
    public CleanerImpl mCleanerImpl;

    public void finish() {
        this.mCleanerConfig.finish();
    }

    public void batchStart() {
        if (this.mCleanCacheKeyMaps.isEmpty()) {
            return;
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run");
            sb.append(this.mCleanCacheKeyMaps.size());
            Logger.globalDebug("CacheKeyCleaner", "loadDataAndStart", StringBuilderCache.release(sb));
        }
        start();
        this.mCleanerConfig.clearData();
    }

    @Override // com.ss.android.socialbase.downloader.cleaner.CleanerImpl.CleanerHandler
    public void start() {
        if (Logger.debug()) {
            Logger.globalDebug("CacheKeyCleaner", "start", "Run");
        }
        try {
            startImpl();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CacheKeyCleaner", "st", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.globalError("CacheKeyCleaner", "start", "Error:" + th);
                if (!Logger.debug()) {
                }
            } finally {
                if (Logger.debug()) {
                    Logger.globalDebug("CacheKeyCleaner", "start", "Run End");
                }
            }
        }
    }

    private void startImpl() {
        Iterator<Map.Entry<Integer, List<Integer>>> it = this.mCleanCacheKeyMaps.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, List<Integer>> next = it.next();
            int iIntValue = next.getKey().intValue();
            Iterator<Integer> it2 = next.getValue().iterator();
            while (it2.hasNext()) {
                CleanerImpl cleanerImpl = this.mCleanerImpl;
                if (cleanerImpl != null && cleanerImpl.isStop()) {
                    if (Logger.debug()) {
                        Logger.globalDebug("CacheKeyCleaner", "startImpl", "stop cleaning");
                        return;
                    }
                    return;
                }
                int iIntValue2 = it2.next().intValue();
                if (!this.mCleanerConfig.isExistInCleanSet(iIntValue2)) {
                    if (Logger.debug()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dwg888Find in visit history,can't do clean,downloadId=");
                        sb.append(iIntValue2);
                        Logger.globalDebug("CacheKeyCleaner", "startImpl", StringBuilderCache.release(sb));
                    }
                    it2.remove();
                } else {
                    DownloadUtils.clearDownloadFile(this.mCleanerConfig.getSavePath(iIntValue2), this.mCleanerConfig.getTempSavePath(iIntValue2), this.mCleanerConfig.getName(iIntValue2));
                    if (!this.mCleanerConfig.isOnlyCleanFile(iIntValue2)) {
                        DownloadComponentManager.getDownloadCache().removeDownloadTaskData(iIntValue2);
                    }
                    if (Logger.debug()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clean cache downloadId=");
                        sb2.append(iIntValue2);
                        Logger.globalDebug("CacheKeyCleaner", "startImpl", StringBuilderCache.release(sb2));
                    }
                    it2.remove();
                    this.mCleanerConfig.removeFromCleanDownloadIdSet(iIntValue2);
                }
            }
            it.remove();
            this.mCleanerConfig.updateCleanSetting(iIntValue);
        }
    }

    public static boolean isEnabled(CleanerConfig cleanerConfig) {
        if (!cleanerConfig.isNoCacheNeedClean() && !cleanerConfig.getCleanCacheKeyMaps().isEmpty()) {
            return true;
        }
        return false;
    }

    public CacheKeyCleaner(CleanerImpl cleanerImpl, CleanerConfig cleanerConfig) {
        this.mCleanerImpl = cleanerImpl;
        this.mCleanerConfig = cleanerConfig;
        this.mCleanCacheKeyMaps = cleanerConfig.getCleanCacheKeyMaps();
    }
}
