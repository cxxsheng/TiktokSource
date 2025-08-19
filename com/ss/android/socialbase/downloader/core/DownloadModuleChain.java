package com.ss.android.socialbase.downloader.core;

import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes35.dex */
public class DownloadModuleChain implements IDownloadModuleChain {
    public DownloadCommonParams mCommonParams;
    public int mIndex;
    public List<IDownloadModule> mDownloadModules = new CopyOnWriteArrayList();
    public volatile boolean mStartDownload = false;

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModuleChain
    public void onDownloadStart() {
        this.mStartDownload = true;
    }

    public boolean isStartDownload() {
        return this.mStartDownload;
    }

    public void reset() {
        this.mIndex = 0;
        this.mCommonParams.mHasRunNetworkModule = false;
    }

    public void cancel() {
        Iterator<IDownloadModule> it = this.mDownloadModules.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    public void pause() {
        Iterator<IDownloadModule> it = this.mDownloadModules.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModuleChain
    public void proceed() {
        if (this.mIndex == this.mDownloadModules.size()) {
            return;
        }
        IDownloadModule iDownloadModule = this.mDownloadModules.get(this.mIndex);
        this.mIndex++;
        iDownloadModule.proceed(this);
    }

    public DownloadModuleChain(DownloadCommonParams downloadCommonParams) {
        this.mCommonParams = downloadCommonParams;
    }

    public DownloadModuleChain addDownloadModule(IDownloadModule iDownloadModule) {
        IDownloadModule iDownloadModuleInit = iDownloadModule.init(this.mCommonParams);
        if (iDownloadModuleInit == null) {
            return this;
        }
        this.mDownloadModules.add(iDownloadModuleInit);
        return this;
    }

    public void setThrottleNetSpeed(long j, int i) {
        Iterator<IDownloadModule> it = this.mDownloadModules.iterator();
        while (it.hasNext()) {
            it.next().setThrottleNetSpeed(j, i);
        }
    }
}
