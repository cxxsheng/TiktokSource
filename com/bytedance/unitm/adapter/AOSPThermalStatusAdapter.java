package com.bytedance.unitm.adapter;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.PowerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unitm.core.BaseThermalStatusGenerator;
import com.bytedance.unitm.util.TLog;

/* loaded from: classes36.dex */
public class AOSPThermalStatusAdapter extends BaseThermalStatusGenerator {
    public PowerManager.OnThermalStatusChangedListener listener;
    public PowerManager mPowerManager;

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public int getCurrentThermalStatus() {
        if (this.mListener == null) {
            return getCurrentThermalStatusFromPowerManager();
        }
        return this.mStatus;
    }

    private int getCurrentThermalStatusFromPowerManager() {
        PowerManager powerManager;
        int currentThermalStatus = -1;
        if (Build.VERSION.SDK_INT >= 29 && (powerManager = this.mPowerManager) != null) {
            try {
                currentThermalStatus = powerManager.getCurrentThermalStatus();
                return currentThermalStatus;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.unitm.ada.AOSPThermalStatusAdapter", "getCurrentThermalStatusFromPowerManager", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return currentThermalStatus;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public void removeStatusListener() {
        PowerManager powerManager;
        PowerManager.OnThermalStatusChangedListener onThermalStatusChangedListener;
        if (Build.VERSION.SDK_INT >= 29 && (powerManager = this.mPowerManager) != null && (onThermalStatusChangedListener = this.listener) != null) {
            powerManager.removeThermalStatusListener(onThermalStatusChangedListener);
        }
        this.listener = null;
    }

    @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator
    public boolean addStatusListener() {
        if (Build.VERSION.SDK_INT < 29 || this.mPowerManager == null) {
            return false;
        }
        if (this.listener == null) {
            this.listener = new MyOnThermalStatusChangedListener();
        }
        try {
            try {
                this.mPowerManager.addThermalStatusListener(this.listener);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.unitm.ada.AOSPThermalStatusAdapter", "addStatusListener", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    this.listener = null;
                    return false;
                } catch (Throwable unused) {
                    return false;
                }
            }
        } catch (Throwable unused2) {
            return true;
        }
    }

    public class MyOnThermalStatusChangedListener implements PowerManager.OnThermalStatusChangedListener {
        public MyOnThermalStatusChangedListener() {
        }

        @Override // android.os.PowerManager.OnThermalStatusChangedListener
        public void onThermalStatusChanged(int i) {
            synchronized (AOSPThermalStatusAdapter.this) {
                AOSPThermalStatusAdapter aOSPThermalStatusAdapter = AOSPThermalStatusAdapter.this;
                BaseThermalStatusGenerator.IListener iListener = aOSPThermalStatusAdapter.mListener;
                if (iListener != null) {
                    aOSPThermalStatusAdapter.mStatus = i;
                    iListener.onStatusGenerate(i, -1.0f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aosp status changed ");
                    sb.append(i);
                    TLog.d(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public AOSPThermalStatusAdapter(Context context, Looper looper) {
        super(context, looper);
        this.mPowerManager = (PowerManager) context.getSystemService("power");
        this.mStatus = getCurrentThermalStatusFromPowerManager();
    }
}
