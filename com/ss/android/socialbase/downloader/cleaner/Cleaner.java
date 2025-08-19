package com.ss.android.socialbase.downloader.cleaner;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes35.dex */
public class Cleaner {
    public volatile CleanerConfig mCleanerConfig = new CleanerConfig();
    public static AtomicBoolean mIsRunCleaner = new AtomicBoolean();
    public static volatile Cleaner INSTANCE = null;

    public CleanerConfig getCleanerConfig() {
        return this.mCleanerConfig;
    }

    public boolean isNeedClean() {
        return this.mCleanerConfig.isNeedClean();
    }

    public void start() {
        start(false);
    }

    public CacheKeyCleaner getCacheKeyCleaner() {
        return new CacheKeyCleaner(null, this.mCleanerConfig);
    }

    public static Cleaner getInstance() {
        if (INSTANCE == null) {
            synchronized (Cleaner.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Cleaner();
                }
            }
        }
        return INSTANCE;
    }

    public void init() {
        long jCurrentTimeMillis;
        if (Logger.debug()) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.mCleanerConfig.init();
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cleaner init cost time=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Logger.globalDebug("Cleaner", "init", StringBuilderCache.release(sb));
        }
    }

    public void removeFromCleanSet(int i) {
        this.mCleanerConfig.removeFromCleanDownloadIdSet(i);
    }

    public boolean updateCleanDownloadId(CleanDownloadInfo cleanDownloadInfo) {
        return this.mCleanerConfig.updateCleanDownloadId(cleanDownloadInfo);
    }

    public boolean isExistInCleanSet(int i) {
        if (i == 0) {
            return false;
        }
        return this.mCleanerConfig.isExistInCleanSet(i);
    }

    public void start(boolean z) {
        if (mIsRunCleaner.compareAndSet(false, true)) {
            startImpl(z);
        }
    }

    public boolean updateCleanDownloadId(DownloadInfo downloadInfo) {
        return updateCleanDownloadId(new CleanDownloadInfo(downloadInfo));
    }

    private void startImpl(boolean z) {
        if (Logger.debug()) {
            Logger.globalDebug("Cleaner", "start", "enter Cleaner start");
        }
        if (!DownloadHelper.isMainProcess()) {
            this.mCleanerConfig.finish();
            return;
        }
        FastDownloadCleaner.start();
        CacheStatistics.start(this.mCleanerConfig);
        int iOptInt = DownloadSetting.obtainGlobal().optInt("start_clean_delay_time_s");
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Run cleaner startCleanDelayTime: ");
            sb.append(iOptInt);
            sb.append(" isCacheCleanEnabled:");
            sb.append(this.mCleanerConfig.isCacheCleanEnabled());
            Logger.globalDebug("Cleaner", "run", StringBuilderCache.release(sb));
        }
        if (iOptInt > 0 && this.mCleanerConfig.isCacheCleanEnabled()) {
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.Cleaner.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        new CleanerImpl(Cleaner.this.mCleanerConfig).startSync();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            };
            if (z) {
                runnable.run();
                return;
            } else {
                DownloadComponentManager.submitScheduleTask(runnable, iOptInt, TimeUnit.SECONDS);
                return;
            }
        }
        this.mCleanerConfig.finish();
    }

    public boolean forceUpdateCleanDownloadId(CleanDownloadInfo cleanDownloadInfo, boolean z) {
        return this.mCleanerConfig.forceUpdateCleanDownloadId(cleanDownloadInfo, z);
    }

    public boolean forceUpdateCleanDownloadId(DownloadInfo downloadInfo, boolean z) {
        return forceUpdateCleanDownloadId(new CleanDownloadInfo(downloadInfo), z);
    }
}
