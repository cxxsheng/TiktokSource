package com.tt.miniapp.monitor.performance.task;

import android.os.Handler;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.utils.BatteryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BatteryMonitorTask extends BaseMonitorTask {
    public final BatteryUtil.BatteryProperties mBatteryProperties;

    private final PerformanceEntity.BatteryInfo getBatteryInfo() {
        PerformanceEntity.BatteryInfo batteryInfo = new PerformanceEntity.BatteryInfo();
        if (this.mBatteryProperties != null) {
            batteryInfo.timestamp = System.currentTimeMillis();
            batteryInfo.health = this.mBatteryProperties.getHealth();
            batteryInfo.present = this.mBatteryProperties.getPresent();
            batteryInfo.technology = this.mBatteryProperties.getTechnology();
            batteryInfo.temperature = this.mBatteryProperties.getTemperature();
            batteryInfo.energy = this.mBatteryProperties.getEnergyCounter();
            batteryInfo.thermalStatus = this.mBatteryProperties.getCurrentThermalStatus();
            batteryInfo.capacity = this.mBatteryProperties.getCapacity();
            batteryInfo.voltage = this.mBatteryProperties.getVoltage();
            batteryInfo.batteryStatus = this.mBatteryProperties.getStatus();
            batteryInfo.batteryLow = this.mBatteryProperties.getBatteryLow();
        }
        return batteryInfo;
    }

    @Override // com.tt.miniapp.monitor.performance.task.BaseMonitorTask
    public void collect(final PerfMonitor.MonitorScene monitorScene) {
        PerfMonitor.InnerPerformanceListener innerPerformanceListener = this.mListener;
        if (innerPerformanceListener != null) {
            innerPerformanceListener.onPerfData(getBatteryInfo());
        }
        if (checkPollingState()) {
            this.mHandler.postDelayed(new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.BatteryMonitorTask.collect.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BatteryMonitorTask.this.collect(monitorScene);
                }
            }, getTimeInterval());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryMonitorTask(BdpAppContext appContext, Handler handler, int[] interval) {
        BatteryUtil.BatteryProperties batteryUtil;
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(interval, "interval");
        this.mHandler = handler;
        this.mIntervalConfig = interval;
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext != null) {
            batteryUtil = BatteryUtil.INSTANCE.getInstance(bdpAppContext.getApplicationContext());
        } else {
            batteryUtil = null;
        }
        this.mBatteryProperties = batteryUtil;
    }
}
