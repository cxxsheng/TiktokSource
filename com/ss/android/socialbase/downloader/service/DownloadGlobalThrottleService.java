package com.ss.android.socialbase.downloader.service;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes35.dex */
public class DownloadGlobalThrottleService implements IDownloadGlobalThrottleService {
    public final int STOP_THROTTLE;
    public final String TAG = "globalThrottle";
    public final int NO_TASK_THROTTLE_VALUE_DEFAULT = 2097152;
    public final int SPEED_THRESHOLD_MIN = 512000;
    public final int TASK_SPEED_THRESHOLD_MIN = 51200;
    public final int DYNAMIC_AND_FIXED_THROTTLE = -1;
    public final int ONLY_DYNAMIC_THROTTLE = -2;
    public final double THROTTLE_FACTOR_LOW = 0.5d;
    public final int DOWNLOADER_VALID_TIME = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public final int VALID_NET_BANDWIDTH_MIN = 204800;
    public final SparseArray<DownloadTask> mAllTask = new SparseArray<>();
    public volatile int mThrottleSpeed = 0;
    public volatile int mPriority = 0;

    private int getBandwidth() {
        int iMax = Math.max(DownloadHelper.convertToBytes(NetTrafficManager.getInstance().getRealTimeSpeed()), DownloadHelper.convertToBytes(NetTrafficManager.getInstance().getDownloadKBitsPerSecond()));
        if (iMax < 0) {
            return 0;
        }
        return iMax;
    }

    private void dynamicThrottle() {
        for (int i = 0; i < this.mAllTask.size(); i++) {
            DownloadTask downloadTaskValueAt = this.mAllTask.valueAt(i);
            if (downloadTaskValueAt.getTaskPriority() <= this.mPriority) {
                long j = -1;
                downloadTaskValueAt.getDownloadInfo().setThrottleNetSpeed(j);
                Downloader.getInstance(DownloadComponentManager.getAppContext()).setThrottleNetSpeed(downloadTaskValueAt.getDownloadId(), j);
            }
        }
    }

    private int getThrottleTaskSize() {
        if (this.mAllTask.size() == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.mAllTask.size(); i2++) {
            if (this.mAllTask.valueAt(i2).getTaskPriority() <= this.mPriority) {
                i++;
            }
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("throttle task size=");
            sb.append(i);
            Logger.globalDebug("globalThrottle", "getThrottleTaskSize", StringBuilderCache.release(sb));
        }
        return i;
    }

    private void stopThrottle() {
        if (Logger.debug()) {
            Logger.globalDebug("globalThrottle", "stopThrottle", "stop throttle!");
        }
        for (int i = 0; i < this.mAllTask.size(); i++) {
            DownloadTask downloadTaskValueAt = this.mAllTask.valueAt(i);
            downloadTaskValueAt.getDownloadInfo().setThrottleNetSpeed(0L);
            if (Logger.debug()) {
                Logger.globalDebug("globalThrottle", "stopThrottle", "TTNet api set speed=0");
            }
            Downloader.getInstance(DownloadComponentManager.getAppContext()).setThrottleNetSpeed(downloadTaskValueAt.getDownloadId(), 0L);
        }
    }

    private int getGlobalThrottleSpeed() {
        int throttleTaskSize;
        double d;
        synchronized (this.mAllTask) {
            throttleTaskSize = getThrottleTaskSize();
        }
        int bandwidth = getBandwidth();
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bandwidth=");
            sb.append(bandwidth);
            sb.append(",taskRunningTime=");
            sb.append(NetTrafficManager.getInstance().getTaskRunningTime());
            sb.append(",taskCount=");
            sb.append(throttleTaskSize);
            Logger.globalDebug("globalThrottle", "getGlobalThrottleSpeed", StringBuilderCache.release(sb));
        }
        if (throttleTaskSize <= 0 || (NetTrafficManager.getInstance().getTaskRunningTime() < 2000 && bandwidth < 204800)) {
            d = 2097152.0d;
        } else {
            d = bandwidth * 0.5d;
            if (d < 512000.0d) {
                d = 512000.0d;
            }
        }
        if (Logger.debug()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("throttleSpeed=");
            sb2.append(d);
            Logger.globalDebug("globalThrottle", "getGlobalThrottleSpeed", StringBuilderCache.release(sb2));
        }
        return (int) d;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void throttleSpeedReset() {
        /*
            r9 = this;
            int r2 = r9.getThrottleTaskSize()
            int r0 = r9.mThrottleSpeed
            r6 = 0
            if (r0 <= 0) goto L89
            if (r2 <= 0) goto L89
            int r7 = r9.mThrottleSpeed
            int r7 = r7 / r2
        Le:
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
            java.lang.String r5 = "throttleSpeedReset"
            java.lang.String r4 = "globalThrottle"
            if (r0 == 0) goto L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mThrottleSpeed="
            r1.append(r0)
            int r0 = r9.mThrottleSpeed
            r1.append(r0)
            java.lang.String r0 = ",taskCount="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r4, r5, r0)
        L35:
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r9.mAllTask
            int r0 = r0.size()
            if (r6 >= r0) goto L93
            android.util.SparseArray<com.ss.android.socialbase.downloader.model.DownloadTask> r0 = r9.mAllTask
            java.lang.Object r8 = r0.valueAt(r6)
            com.ss.android.socialbase.downloader.model.DownloadTask r8 = (com.ss.android.socialbase.downloader.model.DownloadTask) r8
            int r1 = r8.getTaskPriority()
            int r0 = r9.mPriority
            if (r1 > r0) goto L84
            if (r7 == 0) goto L87
            r2 = 51200(0xc800, float:7.1746E-41)
            if (r7 >= r2) goto L87
        L54:
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()
            if (r0 == 0) goto L6d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TTNet api set speed="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.socialbase.downloader.logger.Logger.globalDebug(r4, r5, r0)
        L6d:
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r8.getDownloadInfo()
            long r2 = (long) r2
            r0.setThrottleNetSpeed(r2)
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            com.ss.android.socialbase.downloader.downloader.Downloader r1 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r0)
            int r0 = r8.getDownloadId()
            r1.setThrottleNetSpeed(r0, r2)
        L84:
            int r6 = r6 + 1
            goto L35
        L87:
            r2 = r7
            goto L54
        L89:
            int r0 = r9.mThrottleSpeed
            if (r0 != 0) goto L8f
            r7 = 0
            goto Le
        L8f:
            r7 = 2097152(0x200000, float:2.938736E-39)
            goto Le
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.service.DownloadGlobalThrottleService.throttleSpeedReset():void");
    }

    public void startInternal(DownloadTask downloadTask) {
        addTaskAndThrottleSpeedReset(downloadTask);
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService
    public void end(final DownloadTask downloadTask) {
        if (DownloadSetting.getGlobalSettings().optInt("global_throttle_enable", 0) <= 0) {
            return;
        }
        DownloadComponentManager.getGlobalThrottleThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.service.DownloadGlobalThrottleService.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadGlobalThrottleService.this.endInternal(downloadTask);
            }
        });
    }

    public void endInternal(DownloadTask downloadTask) {
        if (Logger.debugScene(downloadTask.getDownloadInfo())) {
            Logger.taskDebug("globalThrottle", downloadTask.getDownloadInfo(), "endInternal", "task end!");
        }
        deleteTaskAndThrottleSpeedReset(downloadTask);
    }

    private void addTaskAndThrottleSpeedReset(DownloadTask downloadTask) {
        if (Logger.debugScene(downloadTask.getDownloadInfo())) {
            Logger.taskDebug("globalThrottle", downloadTask.getDownloadInfo(), "addTaskAndThrottleSpeedReset", "add to map!");
        }
        if (downloadTask.getTaskPriority() > this.mPriority) {
            return;
        }
        synchronized (this.mAllTask) {
            this.mAllTask.put(downloadTask.getDownloadId(), downloadTask);
            if (this.mThrottleSpeed <= 0) {
                return;
            }
            throttleSpeedReset();
        }
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService
    public void start(final DownloadTask downloadTask) {
        if (DownloadSetting.getGlobalSettings().optInt("global_throttle_enable", 0) <= 0) {
            return;
        }
        if (Logger.debugScene(downloadTask.getDownloadInfo())) {
            Logger.taskDebug("globalThrottle", downloadTask.getDownloadInfo(), "start", "start throttle!");
        }
        if (DownloadUtils.isMainThread()) {
            DownloadComponentManager.getGlobalThrottleThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.service.DownloadGlobalThrottleService.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DownloadGlobalThrottleService.this.startInternal(downloadTask);
                }
            });
        } else {
            startInternal(downloadTask);
        }
    }

    private void deleteTaskAndThrottleSpeedReset(DownloadTask downloadTask) {
        synchronized (this.mAllTask) {
            this.mAllTask.remove(downloadTask.getDownloadId());
            if (Logger.debugScene(downloadTask.getDownloadInfo())) {
                DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("taskCount=");
                sb.append(this.mAllTask.size());
                sb.append(",mThrottleSpeed=");
                sb.append(this.mThrottleSpeed);
                Logger.taskDebug("globalThrottle", downloadInfo, "deleteTaskAndThrottleSpeedReset", StringBuilderCache.release(sb));
            }
            if (this.mThrottleSpeed == 0) {
                return;
            }
            throttleSpeedReset();
        }
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService
    public void setGlobalThrottleTaskPriority(final int i, final int i2) {
        if (DownloadSetting.getGlobalSettings().optInt("global_throttle_enable", 0) <= 0) {
            return;
        }
        DownloadComponentManager.getGlobalThrottleThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.service.DownloadGlobalThrottleService.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (DownloadGlobalThrottleService.this.mAllTask) {
                    DownloadTask downloadTask = DownloadGlobalThrottleService.this.mAllTask.get(i);
                    if (downloadTask == null) {
                        return;
                    }
                    int taskPriority = downloadTask.getTaskPriority();
                    downloadTask.setTaskPriority(i2);
                    if (DownloadGlobalThrottleService.this.mThrottleSpeed > 0) {
                        if (taskPriority <= DownloadGlobalThrottleService.this.mPriority && i2 > DownloadGlobalThrottleService.this.mPriority) {
                            if (Logger.debug()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("oldPriority=");
                                sb.append(taskPriority);
                                sb.append(",priority=");
                                sb.append(i2);
                                sb.append(",stop throttle!");
                                Logger.globalDebug("globalThrottle", "setGlobalThrottleTaskPriority", StringBuilderCache.release(sb));
                            }
                            downloadTask.getDownloadInfo().setThrottleNetSpeed(0L);
                            Downloader.getInstance(DownloadComponentManager.getAppContext()).setThrottleNetSpeed(downloadTask.getDownloadId(), 0L);
                        } else if (taskPriority > DownloadGlobalThrottleService.this.mPriority && i2 <= DownloadGlobalThrottleService.this.mPriority) {
                            if (Logger.debug()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("oldPriority=");
                                sb2.append(taskPriority);
                                sb2.append(",priority=");
                                sb2.append(i2);
                                sb2.append(",downloadId=");
                                sb2.append(i);
                                sb2.append(",start throttle!");
                                Logger.globalDebug("globalThrottle", "setGlobalThrottleTaskPriority", StringBuilderCache.release(sb2));
                            }
                            DownloadGlobalThrottleService.this.throttleSpeedReset();
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.service.IDownloadGlobalThrottleService
    public void setGlobalThrottle(final int i, final int i2) {
        if (DownloadSetting.getGlobalSettings().optInt("global_throttle_enable", 0) <= 0) {
            return;
        }
        if (DownloadUtils.isMainThread()) {
            DownloadComponentManager.getGlobalThrottleThreadExecutor().submit(new Runnable() { // from class: com.ss.android.socialbase.downloader.service.DownloadGlobalThrottleService.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DownloadGlobalThrottleService.this.setGlobalThrottleInternal(i, i2);
                }
            });
        } else {
            setGlobalThrottleInternal(i, i2);
        }
    }

    public void setGlobalThrottleInternal(int i, int i2) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("global throttle speed=");
            sb.append(i);
            sb.append(",priority=");
            sb.append(i2);
            Logger.globalDebug("globalThrottle", "setGlobalThrottleInternal", StringBuilderCache.release(sb));
        }
        this.mThrottleSpeed = i;
        if (i == -1) {
            this.mThrottleSpeed = getGlobalThrottleSpeed();
        }
        this.mPriority = i2;
        synchronized (this.mAllTask) {
            if (i <= 0 && i != -1) {
                if (i != -2) {
                    this.mThrottleSpeed = 0;
                    stopThrottle();
                } else {
                    dynamicThrottle();
                }
            } else {
                throttleSpeedReset();
            }
        }
    }
}
