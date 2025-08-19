package com.tt.miniapp.time;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class CustomizeTimer {
    public boolean isStarted;
    public long mDurationTime;
    public long startTime;

    public long getTime() {
        if (this.startTime == 0) {
            return 0L;
        }
        if (this.isStarted) {
            return this.mDurationTime + (SystemClock.uptimeMillis() - this.startTime);
        }
        return this.mDurationTime;
    }

    public void pause() {
        if (this.isStarted) {
            this.mDurationTime += SystemClock.uptimeMillis() - this.startTime;
            this.isStarted = false;
        }
    }

    public void begin() {
        if (!this.isStarted) {
            this.startTime = SystemClock.uptimeMillis();
            if (BdpTrace.ENABLE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.startTime);
                sb.append("");
                BdpTrace.appendTrace("CustomizeTimer begin startTime", StringBuilderCache.release(sb));
            }
            this.isStarted = true;
        }
    }

    public void begin(long j) {
        if (!this.isStarted) {
            this.startTime = j;
            if (BdpTrace.ENABLE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append("");
                BdpTrace.appendTrace("CustomizeTimer begin timeMeter=", StringBuilderCache.release(sb));
            }
            this.isStarted = true;
        }
    }
}
