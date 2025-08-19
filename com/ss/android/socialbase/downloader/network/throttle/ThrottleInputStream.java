package com.ss.android.socialbase.downloader.network.throttle;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes35.dex */
public class ThrottleInputStream extends InputStream {
    public final InputStream in;
    public long overReadAndSleepTime;
    public long periodStartTime;
    public long readBytesInPeriod;
    public long throttleNetSpeed;
    public volatile long throttlePeriod;
    public volatile long throttlePeriodBytes;
    public int throttleSmoothness = 40;

    @Override // java.io.InputStream
    public int available() {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.in.read();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.in.reset();
    }

    public void setThrottleNetSpeed(long j) {
        setThrottleNetSpeed(j, 0);
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return this.in.skip(j);
    }

    public ThrottleInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.in.mark(i);
    }

    public void setThrottleNetSpeed(long j, int i) {
        this.throttleNetSpeed = j;
        if (i >= 1 && i <= 100) {
            this.throttleSmoothness = i;
        }
        this.throttlePeriod = 1000 / this.throttleSmoothness;
        this.throttlePeriodBytes = j / this.throttleSmoothness;
    }

    public int superRead(byte[] bArr, int i, int i2) {
        return super.read(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        if (this.throttlePeriodBytes > 0) {
            if (this.periodStartTime == 0) {
                this.periodStartTime = System.currentTimeMillis();
            }
            long j = this.throttlePeriodBytes - this.readBytesInPeriod;
            if (j > 0 && i2 > j) {
                i2 = (int) j;
            }
            int i3 = this.in.read(bArr, i, i2);
            if (i3 != -1) {
                this.readBytesInPeriod += i3;
            }
            if (this.readBytesInPeriod >= this.throttlePeriodBytes) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = jCurrentTimeMillis - this.periodStartTime;
                this.periodStartTime = jCurrentTimeMillis;
                long j3 = this.throttlePeriod - j2;
                if (j3 > 0) {
                    long j4 = this.overReadAndSleepTime;
                    if (j3 > j4) {
                        long j5 = j3 - j4;
                        this.overReadAndSleepTime = 0L;
                        if (j5 > 0) {
                            this.periodStartTime += j5;
                            try {
                                Thread.sleep(j5);
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.n.throttle.ThrottleInputStream", "rea", "java/lang/InterruptedException", ProfileManager.VERSION);
                                throw new IOException(e);
                            }
                        }
                    } else {
                        this.overReadAndSleepTime = j4 - j3;
                    }
                } else if (j3 < 0) {
                    long j6 = this.overReadAndSleepTime + (-j3);
                    this.overReadAndSleepTime = j6;
                    if (j6 > 100) {
                        this.overReadAndSleepTime = 100L;
                    }
                }
                this.readBytesInPeriod = 0L;
            }
            return i3;
        }
        return this.in.read(bArr, i, i2);
    }
}
