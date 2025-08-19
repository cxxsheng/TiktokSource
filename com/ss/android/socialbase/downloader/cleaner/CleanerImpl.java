package com.ss.android.socialbase.downloader.cleaner;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.cleaner.Detecter;
import com.ss.android.socialbase.downloader.logger.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Semaphore;

/* loaded from: classes35.dex */
public class CleanerImpl {
    public Semaphore mCleanCompletedSem = new Semaphore(0);
    public volatile boolean mIsStop = false;
    public List<CleanerHandler> mCleaners = new CopyOnWriteArrayList();

    public interface CleanerHandler {
        void start();
    }

    public boolean isStop() {
        return this.mIsStop;
    }

    public void startClean() {
        if (this.mIsStop) {
            return;
        }
        Iterator<CleanerHandler> it = this.mCleaners.iterator();
        while (it.hasNext()) {
            it.next().start();
            if (this.mIsStop) {
                this.mIsStop = false;
                return;
            }
        }
        this.mCleanCompletedSem.release();
    }

    public void startSync() throws InterruptedException {
        if (Logger.debug()) {
            Logger.globalDebug("CleanerImpl", "startSync", "Run");
        }
        if (this.mCleaners.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Detecter detecter = new Detecter(new Detecter.IDetecterEventCallback() { // from class: com.ss.android.socialbase.downloader.cleaner.CleanerImpl.1
            @Override // com.ss.android.socialbase.downloader.cleaner.Detecter.IDetecterEventCallback
            public void onSmooth() {
                if (Logger.debug()) {
                    Logger.globalDebug("CleanerImpl", "startSync", "enter onSmooth");
                }
                CleanerImpl.this.startClean();
            }

            @Override // com.ss.android.socialbase.downloader.cleaner.Detecter.IDetecterEventCallback
            public void onStuck() {
                if (Logger.debug()) {
                    Logger.globalDebug("CleanerImpl", "startSync", "enter onStuck");
                }
                CleanerImpl.this.mIsStop = true;
            }
        });
        detecter.start();
        startClean();
        this.mCleanCompletedSem.acquire();
        detecter.stop();
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear all cache end---cost time=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Logger.globalDebug("CleanerImpl", "startSync", StringBuilderCache.release(sb));
        }
    }

    public CleanerImpl(CleanerConfig cleanerConfig) {
        if (CacheKeyCleaner.isEnabled(cleanerConfig)) {
            this.mCleaners.add(new CacheKeyCleaner(this, cleanerConfig));
        }
        if (DirectoryCleaner.isEnabled()) {
            this.mCleaners.add(new DirectoryCleaner(this, cleanerConfig));
        }
    }
}
