package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import X.InterfaceC482120Ioh;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.ILaunchStatus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes4.dex */
public class LaunchProgress implements Handler.Callback {
    public int mCurrentProgress;
    public volatile Handler mHandler;
    public InterfaceC482120Ioh mListener;
    public long mOpenSchemaCpuTime = -1;
    public StatusRecord[] mStatusRecords;
    public volatile boolean mStopped;
    public int mTargetProgress;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_minigame_merge_app_miniapp_business_launch_contextservice_LaunchProgress_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public synchronized int getProgress() {
        return this.mTargetProgress;
    }

    private void tick() {
        if (!this.mStopped && this.mHandler != null && this.mHandler != null) {
            this.mHandler.obtainMessage(1001).sendToTarget();
        }
    }

    public synchronized void stop() {
        this.mStopped = true;
        if (this.mHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
            this.mListener = null;
        }
    }

    public LaunchProgress() {
        ILaunchStatus.Status[] statusArrStatusArray = ILaunchStatus.statusArray();
        this.mStatusRecords = new StatusRecord[statusArrStatusArray.length];
        for (int i = 0; i < statusArrStatusArray.length; i++) {
            this.mStatusRecords[i] = new StatusRecord(statusArrStatusArray[i]);
        }
        StatusRecord statusRecord = this.mStatusRecords[ILaunchStatus.STATUS_INIT];
        statusRecord.arrived = true;
        statusRecord.mCpuTimeStamp = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.ArrayMap<java.lang.String, java.lang.Long> getDurationForOpen() {
        /*
            r9 = this;
            android.util.ArrayMap r6 = new android.util.ArrayMap
            r6.<init>()
            long r1 = r9.mOpenSchemaCpuTime
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L31
            r5 = 0
        Le:
            com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchProgress$StatusRecord[] r1 = r9.mStatusRecords
            int r0 = r1.length
            if (r5 >= r0) goto L31
            r4 = r1[r5]
            boolean r0 = r4.arrived
            if (r0 == 0) goto L2e
            long r2 = r4.mCpuTimeStamp
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L2e
            long r0 = r9.mOpenSchemaCpuTime
            long r2 = r2 - r0
        L22:
            java.lang.String r1 = r4.mName
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(r6, r1, r0)
            int r5 = r5 + 1
            goto Le
        L2e:
            r2 = -1
            goto L22
        L31:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchProgress.getDurationForOpen():android.util.ArrayMap");
    }

    public void setOpenSchemaTime(long j) {
        this.mOpenSchemaCpuTime = j;
    }

    public boolean com_bytedance_minigame_merge_app_miniapp_business_launch_contextservice_LaunchProgress_fork_by_async_handleMessage(Message message) {
        if (message.what == 1001) {
            QmiHandler.removeMessages2(this.mHandler, 1001);
            int i = this.mCurrentProgress;
            int i2 = this.mTargetProgress;
            if (i < i2) {
                this.mCurrentProgress = Math.min(i + ((i2 - i) / 5) + 2, i2);
                InterfaceC482120Ioh interfaceC482120Ioh = this.mListener;
                if (!this.mStopped && interfaceC482120Ioh != null) {
                    interfaceC482120Ioh.onProgressChanged(this.mCurrentProgress);
                }
                this.mHandler.sendEmptyMessageDelayed(1001, 40L);
                return true;
            }
            return true;
        }
        return false;
    }

    public synchronized void start(InterfaceC482120Ioh interfaceC482120Ioh) {
        if (!this.mStopped && this.mHandler == null) {
            this.mListener = interfaceC482120Ioh;
            BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(bdpHandler, "LaunchProgress_start_mHandler");
            this.mHandler = bdpHandler;
            this.mHandler.sendEmptyMessageDelayed(1001, 40L);
        }
    }

    public synchronized void updateStatus(int i) {
        StatusRecord statusRecord = this.mStatusRecords[i];
        if (statusRecord.mCpuTimeStamp < 0) {
            statusRecord.mCpuTimeStamp = SystemClock.elapsedRealtime();
        }
        StatusRecord statusRecord2 = this.mStatusRecords[i];
        if (!statusRecord2.arrived) {
            statusRecord2.arrived = true;
            this.mTargetProgress += statusRecord2.mScore;
            tick();
        }
        AppBrandLogger.i("LaunchProgress", "updateStatus", this.mStatusRecords[i].mName, " progress", Integer.valueOf(this.mTargetProgress));
    }

    public class StatusRecord extends ILaunchStatus.Status {
        public boolean arrived;
        public long mCpuTimeStamp;

        public static /* synthetic */ long access$114(StatusRecord statusRecord, long j) {
            long j2 = statusRecord.mCpuTimeStamp + j;
            statusRecord.mCpuTimeStamp = j2;
            return j2;
        }

        public StatusRecord(ILaunchStatus.Status status) {
            super(status.mIdx, status.mScore, status.mName);
            this.mCpuTimeStamp = -1L;
        }
    }

    public synchronized void updateStatus(int i, long j) {
        updateStatus(i);
        StatusRecord statusRecord = this.mStatusRecords[i];
        if (statusRecord.mCpuTimeStamp > 0) {
            StatusRecord.access$114(statusRecord, j);
        }
    }
}
