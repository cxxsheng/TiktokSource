package com.bytedance.sdk.openadsdk.playable;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes40.dex */
public class CrashMonitor {
    public long checkTimeStart;
    public ScheduledExecutorService executorService;
    public PlayablePlugin mPlugin;
    public int mStuckTime;
    public OnCrashedListener onCrashedListener;

    public interface OnCrashedListener {
        void onCrashed();
    }

    public void cancel() {
        ScheduledExecutorService scheduledExecutorService = this.executorService;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public boolean isWorking() {
        if (this.executorService != null) {
            return true;
        }
        return false;
    }

    public boolean isShutdown() {
        ScheduledExecutorService scheduledExecutorService = this.executorService;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void setOnCrashedListener(OnCrashedListener onCrashedListener) {
        this.onCrashedListener = onCrashedListener;
    }

    public void setStuckTime(int i) {
        this.mStuckTime = i;
    }

    public void updateTimer(long j) {
        this.checkTimeStart = j;
    }

    public void monitorPageCrashed(int i) {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
        this.executorService = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.playable.CrashMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-- check page stuck  ");
                sb.append(System.currentTimeMillis() - CrashMonitor.this.checkTimeStart);
                PlayableLog.d("Playable_CrashMonitor", StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                CrashMonitor crashMonitor = CrashMonitor.this;
                if (jCurrentTimeMillis - crashMonitor.checkTimeStart > crashMonitor.mStuckTime) {
                    crashMonitor.executorService.shutdown();
                    PlayablePlugin playablePlugin = CrashMonitor.this.mPlugin;
                    if (playablePlugin != null) {
                        playablePlugin.reportPageStuck(0, "自动检测卡死");
                    }
                    OnCrashedListener onCrashedListener = CrashMonitor.this.onCrashedListener;
                    if (onCrashedListener != null) {
                        onCrashedListener.onCrashed();
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public CrashMonitor(PlayablePlugin playablePlugin, int i) {
        this.mPlugin = playablePlugin;
        this.mStuckTime = i;
    }
}
