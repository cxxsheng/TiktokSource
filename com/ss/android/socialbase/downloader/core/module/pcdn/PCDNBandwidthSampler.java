package com.ss.android.socialbase.downloader.core.module.pcdn;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes35.dex */
public class PCDNBandwidthSampler implements DeviceBandwidthSampler.ISampleListener {
    public int mDownloadId;
    public volatile boolean mEnabled;
    public long mLastTimeReading;
    public int mLowSpeedSampleCount;
    public long mPcdnDegradeBandWidthLimit;
    public int mPcdnDegradeSampleCount;
    public long mPreviousBytes;
    public AtomicLong mPcdnTotalBytes = new AtomicLong(0);
    public List<LowSpeedListener> mLowSpeedListeners = new CopyOnWriteArrayList();

    public interface LowSpeedListener {
        void onLowSpeed();
    }

    public void startSampling() {
        this.mEnabled = true;
    }

    public void stopSampling() {
        this.mEnabled = false;
        DeviceBandwidthSampler.getInstance().removeSampleListener(this);
    }

    @Override // com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler.ISampleListener
    public void addSample() {
        if (!this.mEnabled) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.mPcdnTotalBytes.get();
        long j2 = this.mLastTimeReading;
        if (j2 <= 0) {
            this.mLastTimeReading = jUptimeMillis;
            this.mPreviousBytes = j;
        } else {
            addSampleImpl(j - this.mPreviousBytes, jUptimeMillis - j2);
            this.mLastTimeReading = jUptimeMillis;
            this.mPreviousBytes = j;
        }
    }

    public void addPcdnSample(long j) {
        this.mPcdnTotalBytes.addAndGet(j);
    }

    public void register(LowSpeedListener lowSpeedListener) {
        this.mLowSpeedListeners.add(lowSpeedListener);
    }

    private void addSampleImpl(long j, long j2) {
        if (j2 == 0) {
            return;
        }
        long j3 = j / j2;
        if (Logger.debug()) {
            int i = this.mDownloadId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Speed:");
            sb.append(j3);
            sb.append(" byteDiff:");
            sb.append(j);
            sb.append(" timeDiff:");
            sb.append(j2);
            Logger.taskDebug("PCDNBandwidthSampler", i, "addSampleImpl", StringBuilderCache.release(sb));
        }
        if (j3 < this.mPcdnDegradeBandWidthLimit) {
            int i2 = this.mLowSpeedSampleCount + 1;
            this.mLowSpeedSampleCount = i2;
            if (i2 > this.mPcdnDegradeSampleCount) {
                Iterator<LowSpeedListener> it = this.mLowSpeedListeners.iterator();
                while (it.hasNext()) {
                    it.next().onLowSpeed();
                }
                this.mLowSpeedSampleCount = 0;
                return;
            }
            return;
        }
        this.mLowSpeedSampleCount = 0;
    }

    public PCDNBandwidthSampler(int i, long j, int i2) {
        this.mDownloadId = i;
        this.mPcdnDegradeBandWidthLimit = j;
        this.mPcdnDegradeSampleCount = i2;
        if (j > 0 && i2 > 0) {
            DeviceBandwidthSampler.getInstance().registerSampleListener(this);
        }
    }
}
