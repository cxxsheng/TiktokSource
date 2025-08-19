package com.bytedance.unitm.core;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unitm.api.IThermalStatusDetailListener;
import com.bytedance.unitm.api.IThermalStatusListener;
import com.bytedance.unitm.api.IThermalStatusManager;
import com.bytedance.unitm.api.IThermalSurgeListener;
import com.bytedance.unitm.api.ThermalStatus;
import com.bytedance.unitm.api.ThermalStatusConfig;
import com.bytedance.unitm.core.BaseThermalStatusGenerator;
import com.bytedance.unitm.util.TLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public class ThermalStatusManager implements IThermalStatusManager {
    public AospThermalStatusListener aospThermalStatusListener;
    public CommonThermalStatusListener commonThermalStatusListener;
    public Context context;
    public BaseThermalStatusGenerator mAosp;
    public BaseThermalStatusGenerator mCommon;
    public Handler mHandler;
    public BaseThermalStatusGenerator mOem;
    public OemThermalStatusListener oemThermalStatusListener;
    public ThermalStatus thermalStatus;
    public Object mLock = new Object();
    public long lastNotifyTime = -1;
    public List<IThermalStatusListener> thermalStatusListeners = new ArrayList();
    public List<IThermalStatusDetailListener> thermalStatusDetailListeners = new ArrayList();
    public Map<IThermalSurgeListener, SurgeConfig> thermalSurgeListenerMap = new HashMap();
    public ThermalStatusConfig config = ThermalStatusConfig.DEFAULT;

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public ThermalStatusConfig getCurrentConfig() {
        return this.config;
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public ThermalStatus getCurrentThermalStatusDetail() {
        return this.thermalStatus;
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public float getCurrentBatteryTemp() {
        return this.thermalStatus.batteryTemp;
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public int getCurrentThermalStatus() {
        return this.thermalStatus.status;
    }

    private void triggerNotifySurge() {
        if (HandlerMethodProxy.hasMessages(this.mHandler, 3)) {
            HandlerMethodProxy.removeMessages(this.mHandler, 3);
        }
        this.mHandler.sendEmptyMessageDelayed(3, 5000L);
    }

    private void updateThermalStatusGenerator() {
        updateCommonThermalStatusGenerator();
        updateAOSPThermalStatusGenerator();
        updateOemThermalStatusGenerator();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after update config:");
        sb.append(this.config);
        sb.append(", battery:");
        sb.append(this.mCommon);
        sb.append(", aosp:");
        sb.append(this.mAosp);
        sb.append(", oem:");
        sb.append(this.mOem);
        TLog.i(StringBuilderCache.release(sb));
    }

    public class SurgeConfig {
        public float baseTemp;
        public long baseTime = SystemClock.elapsedRealtime();
        public boolean needNotify = false;
        public float nowTemp;
        public long nowTime;
        public float targetDeltaTemp;
        public long targetDuration;
        public float targetSpeed;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SurgeConfig{baseTemp=");
            sb.append(this.baseTemp);
            sb.append(", baseTime=");
            sb.append(this.baseTime);
            sb.append(", targetDeltaTemp=");
            sb.append(this.targetDeltaTemp);
            sb.append(", targetDuration=");
            sb.append(this.targetDuration);
            sb.append(", targetSpeed=");
            sb.append(this.targetSpeed);
            sb.append(", needNotify=");
            sb.append(this.needNotify);
            sb.append(", nowTemp=");
            sb.append(this.nowTemp);
            sb.append(", nowTime=");
            sb.append(this.nowTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public SurgeConfig(float f, long j) {
            this.baseTemp = ThermalStatusManager.this.getCurrentBatteryTemp();
            this.targetDeltaTemp = f;
            this.targetDuration = j;
            this.targetSpeed = f / j;
        }
    }

    private ThermalStatus getCurrentThermalStatusFromGenerator() {
        BaseThermalStatusGenerator baseThermalStatusGenerator;
        BaseThermalStatusGenerator baseThermalStatusGenerator2;
        BaseThermalStatusGenerator baseThermalStatusGenerator3;
        ThermalStatus thermalStatus = new ThermalStatus();
        synchronized (this.mLock) {
            ThermalStatusConfig thermalStatusConfig = this.config;
            if (thermalStatusConfig != null) {
                if (thermalStatusConfig.enableStatusSourceBattery && (baseThermalStatusGenerator3 = this.mCommon) != null) {
                    thermalStatus.batteryTemp = baseThermalStatusGenerator3.getCurrentTemp();
                    int currentThermalStatus = this.mCommon.getCurrentThermalStatus();
                    thermalStatus.batteryStatus = currentThermalStatus;
                    if (this.config.statusSource == 0) {
                        thermalStatus.status = currentThermalStatus;
                    }
                }
                if (this.config.enableStatusSourceAosp && (baseThermalStatusGenerator2 = this.mAosp) != null) {
                    int currentThermalStatus2 = baseThermalStatusGenerator2.getCurrentThermalStatus();
                    thermalStatus.aospStatus = currentThermalStatus2;
                    if (this.config.statusSource == 1) {
                        thermalStatus.status = currentThermalStatus2;
                    }
                }
                if (this.config.enableStatusSourceOem && (baseThermalStatusGenerator = this.mOem) != null) {
                    thermalStatus.borderTemp = baseThermalStatusGenerator.getCurrentTemp();
                    int currentThermalStatus3 = this.mOem.getCurrentThermalStatus();
                    thermalStatus.oemStatus = currentThermalStatus3;
                    if (this.config.statusSource == 2) {
                        thermalStatus.status = currentThermalStatus3;
                    }
                }
            }
        }
        return thermalStatus;
    }

    private void updateAOSPThermalStatusGenerator() {
        if (this.config.enableStatusSourceAosp) {
            if (this.mAosp == null) {
                BaseThermalStatusGenerator baseThermalStatusGeneratorCreate = ThermalStatusGeneratorFactory.create(1, this.context);
                this.mAosp = baseThermalStatusGeneratorCreate;
                int i = 0;
                if (baseThermalStatusGeneratorCreate != null) {
                    if (this.aospThermalStatusListener == null) {
                        this.aospThermalStatusListener = new AospThermalStatusListener();
                    }
                    if (this.mAosp.setListener(this.aospThermalStatusListener)) {
                        return;
                    }
                }
                ThermalStatusConfig thermalStatusConfig = this.config;
                thermalStatusConfig.enableStatusSourceAosp = false;
                if (thermalStatusConfig.statusSource == 1) {
                    if (this.mCommon == null) {
                        i = -1;
                    }
                    thermalStatusConfig.statusSource = i;
                }
                BaseThermalStatusGenerator baseThermalStatusGenerator = this.mAosp;
                if (baseThermalStatusGenerator != null) {
                    baseThermalStatusGenerator.reset();
                    this.mAosp = null;
                    this.aospThermalStatusListener = null;
                }
                TLog.i("enable aosp thermal generator fail");
                return;
            }
            return;
        }
        BaseThermalStatusGenerator baseThermalStatusGenerator2 = this.mAosp;
        if (baseThermalStatusGenerator2 == null) {
            return;
        }
        baseThermalStatusGenerator2.reset();
        this.mAosp = null;
        this.aospThermalStatusListener = null;
    }

    private void updateCommonThermalStatusGenerator() {
        if (this.config.enableStatusSourceBattery) {
            if (this.mCommon == null) {
                BaseThermalStatusGenerator baseThermalStatusGeneratorCreate = ThermalStatusGeneratorFactory.create(0, this.context);
                this.mCommon = baseThermalStatusGeneratorCreate;
                if (baseThermalStatusGeneratorCreate != null) {
                    if (this.commonThermalStatusListener == null) {
                        this.commonThermalStatusListener = new CommonThermalStatusListener();
                    }
                    if (this.mCommon.setListener(this.commonThermalStatusListener)) {
                        return;
                    }
                }
                ThermalStatusConfig thermalStatusConfig = this.config;
                thermalStatusConfig.enableStatusSourceBattery = false;
                if (thermalStatusConfig.statusSource == 0) {
                    thermalStatusConfig.statusSource = -1;
                }
                BaseThermalStatusGenerator baseThermalStatusGenerator = this.mCommon;
                if (baseThermalStatusGenerator != null) {
                    baseThermalStatusGenerator.reset();
                    this.mCommon = null;
                    this.commonThermalStatusListener = null;
                }
                TLog.i("enable common thermal generator fail");
                return;
            }
            return;
        }
        BaseThermalStatusGenerator baseThermalStatusGenerator2 = this.mCommon;
        if (baseThermalStatusGenerator2 == null) {
            return;
        }
        baseThermalStatusGenerator2.reset();
        this.mCommon = null;
        this.commonThermalStatusListener = null;
    }

    public void notifyThermalSurge() {
        IThermalSurgeListener key;
        synchronized (this.thermalSurgeListenerMap) {
            for (Map.Entry<IThermalSurgeListener, SurgeConfig> entry : this.thermalSurgeListenerMap.entrySet()) {
                SurgeConfig value = entry.getValue();
                if (value != null && value.needNotify && (key = entry.getKey()) != null) {
                    key.onThermalSurge(value.baseTemp, value.nowTemp, value.nowTime - value.baseTime);
                    value.baseTemp = value.nowTemp;
                    value.baseTime = value.nowTime;
                    value.needNotify = false;
                    TLog.i("notify thermal surge");
                }
            }
        }
    }

    public void updateOemThermalStatusGenerator() {
        if (this.config.enableStatusSourceOem) {
            if (this.mOem == null) {
                BaseThermalStatusGenerator baseThermalStatusGeneratorCreate = ThermalStatusGeneratorFactory.create(2, this.context);
                this.mOem = baseThermalStatusGeneratorCreate;
                int i = 0;
                if (baseThermalStatusGeneratorCreate != null) {
                    if (this.oemThermalStatusListener == null) {
                        this.oemThermalStatusListener = new OemThermalStatusListener();
                    }
                    boolean listener = this.mOem.setListener(this.oemThermalStatusListener);
                    triggerCheckOem(30000L);
                    if (listener) {
                        return;
                    }
                }
                ThermalStatusConfig thermalStatusConfig = this.config;
                thermalStatusConfig.enableStatusSourceOem = false;
                if (thermalStatusConfig.statusSource == 2) {
                    if (this.mCommon == null) {
                        i = -1;
                    }
                    thermalStatusConfig.statusSource = i;
                }
                BaseThermalStatusGenerator baseThermalStatusGenerator = this.mOem;
                if (baseThermalStatusGenerator != null) {
                    baseThermalStatusGenerator.reset();
                    this.mOem = null;
                    this.oemThermalStatusListener = null;
                }
                TLog.i("enable oem thermal generator fail");
                return;
            }
            return;
        }
        BaseThermalStatusGenerator baseThermalStatusGenerator2 = this.mOem;
        if (baseThermalStatusGenerator2 == null) {
            return;
        }
        baseThermalStatusGenerator2.reset();
        this.mOem = null;
        this.oemThermalStatusListener = null;
    }

    public class AospThermalStatusListener extends BaseThermalStatusListener {
        public AospThermalStatusListener() {
            super(1);
        }

        @Override // com.bytedance.unitm.core.ThermalStatusManager.BaseThermalStatusListener, com.bytedance.unitm.core.BaseThermalStatusGenerator.IListener
        public void onStatusGenerate(int i, float f) {
            ThermalStatus thermalStatus = ThermalStatusManager.this.thermalStatus;
            if (thermalStatus != null) {
                thermalStatus.aospStatus = i;
                super.onStatusGenerate(i, f);
            }
        }
    }

    public class CommonThermalStatusListener extends BaseThermalStatusListener {
        public CommonThermalStatusListener() {
            super(0);
        }

        @Override // com.bytedance.unitm.core.ThermalStatusManager.BaseThermalStatusListener, com.bytedance.unitm.core.BaseThermalStatusGenerator.IListener
        public void onStatusGenerate(int i, float f) {
            ThermalStatusManager thermalStatusManager = ThermalStatusManager.this;
            ThermalStatus thermalStatus = thermalStatusManager.thermalStatus;
            if (thermalStatus != null) {
                thermalStatus.batteryStatus = i;
                thermalStatus.batteryTemp = f;
                BaseThermalStatusGenerator baseThermalStatusGenerator = thermalStatusManager.mOem;
                if (baseThermalStatusGenerator != null) {
                    thermalStatus.borderTemp = baseThermalStatusGenerator.getCurrentTemp();
                }
                super.onStatusGenerate(i, f);
                ThermalStatusManager.this.checkThermalSurge(f, SystemClock.elapsedRealtime());
            }
        }
    }

    public class OemThermalStatusListener extends BaseThermalStatusListener {
        public OemThermalStatusListener() {
            super(2);
        }

        @Override // com.bytedance.unitm.core.ThermalStatusManager.BaseThermalStatusListener, com.bytedance.unitm.core.BaseThermalStatusGenerator.IListener
        public void onStatusGenerate(int i, float f) {
            ThermalStatusManager thermalStatusManager = ThermalStatusManager.this;
            ThermalStatus thermalStatus = thermalStatusManager.thermalStatus;
            if (thermalStatus != null) {
                thermalStatus.oemStatus = i;
                thermalStatus.borderTemp = f;
                thermalStatusManager.triggerNotify(PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void setDebugTemp(float f) {
        BaseThermalStatusGenerator baseThermalStatusGenerator = this.mCommon;
        if (baseThermalStatusGenerator != null) {
            baseThermalStatusGenerator.setDebugTemp(f);
        }
    }

    private void triggerCheckOem(long j) {
        if (HandlerMethodProxy.hasMessages(this.mHandler, 2)) {
            HandlerMethodProxy.removeMessages(this.mHandler, 2);
        }
        this.mHandler.sendEmptyMessageDelayed(2, j);
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void removeThermalSurgeListener(IThermalSurgeListener iThermalSurgeListener) {
        synchronized (this.thermalSurgeListenerMap) {
            if (this.thermalSurgeListenerMap.get(iThermalSurgeListener) != null) {
                this.thermalSurgeListenerMap.remove(iThermalSurgeListener);
                TLog.i("remove thermal surge listener");
            }
        }
    }

    public void triggerNotify(long j) {
        if (HandlerMethodProxy.hasMessages(this.mHandler, 1)) {
            HandlerMethodProxy.removeMessages(this.mHandler, 1);
        }
        this.mHandler.sendEmptyMessageDelayed(1, j);
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void addThermalStatusDetailListener(IThermalStatusDetailListener iThermalStatusDetailListener) {
        synchronized (this.thermalStatusDetailListeners) {
            if (!this.thermalStatusDetailListeners.contains(iThermalStatusDetailListener)) {
                this.thermalStatusDetailListeners.add(iThermalStatusDetailListener);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add thermal detail status listener : ");
                sb.append(iThermalStatusDetailListener.getDescription());
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void addThermalStatusListener(IThermalStatusListener iThermalStatusListener) {
        synchronized (this.thermalStatusListeners) {
            if (!this.thermalStatusListeners.contains(iThermalStatusListener)) {
                this.thermalStatusListeners.add(iThermalStatusListener);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add thermal status listener : ");
                sb.append(iThermalStatusListener.getDescription());
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    public void notifyThermalStatusChanged(ThermalStatus thermalStatus) {
        synchronized (this.thermalStatusDetailListeners) {
            Iterator<IThermalStatusListener> it = this.thermalStatusListeners.iterator();
            while (it.hasNext()) {
                it.next().onThermalStatusChanged(thermalStatus.status);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify thermal status changed : ");
            sb.append(thermalStatus.status);
            TLog.i(StringBuilderCache.release(sb));
        }
    }

    public void notifyThermalStatusDetailedChanged(ThermalStatus thermalStatus) {
        synchronized (this.thermalStatusDetailListeners) {
            Iterator<IThermalStatusDetailListener> it = this.thermalStatusDetailListeners.iterator();
            while (it.hasNext()) {
                it.next().onThermalStatusChanged(thermalStatus);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify thermal status detailed changed : ");
            sb.append(thermalStatus);
            TLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void removeThermalStatusDetailListener(IThermalStatusDetailListener iThermalStatusDetailListener) {
        synchronized (this.thermalStatusDetailListeners) {
            if (this.thermalStatusDetailListeners.contains(iThermalStatusDetailListener)) {
                this.thermalStatusDetailListeners.remove(iThermalStatusDetailListener);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove thermal detail status listener : ");
                sb.append(iThermalStatusDetailListener.getDescription());
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void removeThermalStatusListener(IThermalStatusListener iThermalStatusListener) {
        synchronized (this.thermalStatusDetailListeners) {
            if (this.thermalStatusListeners.contains(iThermalStatusListener)) {
                this.thermalStatusListeners.remove(iThermalStatusListener);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove thermal status listener : ");
                sb.append(iThermalStatusListener.getDescription());
                TLog.i(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void setBatteryThermalThresholdList(List<Pair<Float, Float>> list) {
        BaseThermalStatusGenerator baseThermalStatusGenerator;
        if (list != null && list.size() == 7 && (baseThermalStatusGenerator = this.mCommon) != null) {
            baseThermalStatusGenerator.setThermalThresholdList(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set thermal threshold list");
            sb.append(list);
            TLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void updateConfig(ThermalStatusConfig thermalStatusConfig) {
        if (thermalStatusConfig != null) {
            synchronized (this.mLock) {
                this.config = thermalStatusConfig;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update config:");
                sb.append(thermalStatusConfig);
                TLog.i(StringBuilderCache.release(sb));
                updateThermalStatusGenerator();
                this.thermalStatus = getCurrentThermalStatusFromGenerator();
                triggerNotify(60000L);
            }
        }
    }

    public class ThermalHandler extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_bytedance_unitm_core_ThermalStatusManager$ThermalHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_bytedance_unitm_core_ThermalStatusManager$ThermalHandler_fork_by_async_handleMessage(Message message) {
            BaseThermalStatusGenerator baseThermalStatusGenerator;
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ThermalStatusManager.this.notifyThermalSurge();
                        return;
                    }
                    return;
                }
                ThermalStatusManager thermalStatusManager = ThermalStatusManager.this;
                if (!thermalStatusManager.config.enableStatusSourceOem || (baseThermalStatusGenerator = thermalStatusManager.mOem) == null) {
                    return;
                }
                if (baseThermalStatusGenerator.isEnable()) {
                    ThermalStatusManager thermalStatusManager2 = ThermalStatusManager.this;
                    thermalStatusManager2.thermalStatus.borderTemp = thermalStatusManager2.mOem.getCurrentTemp();
                    ThermalStatusManager thermalStatusManager3 = ThermalStatusManager.this;
                    thermalStatusManager3.thermalStatus.oemStatus = thermalStatusManager3.mOem.getCurrentThermalStatus();
                    return;
                }
                ThermalStatusManager thermalStatusManager4 = ThermalStatusManager.this;
                ThermalStatusConfig thermalStatusConfig = thermalStatusManager4.config;
                int i2 = 0;
                thermalStatusConfig.enableStatusSourceOem = false;
                if (thermalStatusConfig.statusSource == 2) {
                    if (thermalStatusManager4.mCommon == null) {
                        i2 = -1;
                    }
                    thermalStatusConfig.statusSource = i2;
                }
                thermalStatusManager4.updateOemThermalStatusGenerator();
                return;
            }
            ThermalStatusManager thermalStatusManager5 = ThermalStatusManager.this;
            thermalStatusManager5.notifyThermalStatusChanged(thermalStatusManager5.thermalStatus);
            ThermalStatusManager thermalStatusManager6 = ThermalStatusManager.this;
            thermalStatusManager6.notifyThermalStatusDetailedChanged(thermalStatusManager6.thermalStatus);
            ThermalStatusManager.this.lastNotifyTime = System.currentTimeMillis();
        }

        public ThermalHandler(Looper looper) {
            super(looper);
        }
    }

    public ThermalStatusManager(Context context) {
        this.context = context;
        FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("thermal_status");
        ThreadMethodProxy.start(fakeHandlerThread);
        ThermalHandler thermalHandler = new ThermalHandler(fakeHandlerThread.getLooper());
        QmiHandler.setName2(thermalHandler, "ThermalStatusManager_<init>");
        this.mHandler = HandlerHub.createHandler(thermalHandler);
        ThermalStatusGeneratorFactory.setLooper(fakeHandlerThread.getLooper());
        updateThermalStatusGenerator();
        this.thermalStatus = getCurrentThermalStatusFromGenerator();
        triggerNotify(60000L);
    }

    public class BaseThermalStatusListener implements BaseThermalStatusGenerator.IListener {
        public int statusSource;

        public BaseThermalStatusListener(int i) {
            this.statusSource = i;
        }

        @Override // com.bytedance.unitm.core.BaseThermalStatusGenerator.IListener
        public void onStatusGenerate(int i, float f) {
            ThermalStatus thermalStatus;
            int i2 = this.statusSource;
            ThermalStatusManager thermalStatusManager = ThermalStatusManager.this;
            ThermalStatusConfig thermalStatusConfig = thermalStatusManager.config;
            if (i2 == thermalStatusConfig.statusSource && (thermalStatus = thermalStatusManager.thermalStatus) != null) {
                if (thermalStatus.status == i) {
                    if (thermalStatusConfig.NO_STATUS_CHANGE_NOTIFY_DELTA_TIME >= 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ThermalStatusManager thermalStatusManager2 = ThermalStatusManager.this;
                        if (jCurrentTimeMillis - thermalStatusManager2.lastNotifyTime >= thermalStatusManager2.config.NO_STATUS_CHANGE_NOTIFY_DELTA_TIME) {
                            TLog.i("trigger no status changed notify");
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ThermalStatusManager thermalStatusManager3 = ThermalStatusManager.this;
                thermalStatusManager3.thermalStatus.status = i;
                thermalStatusManager3.triggerNotify(PageSessionHandleDelay.DEFAULT);
            }
        }
    }

    public void checkThermalSurge(float f, long j) {
        boolean z;
        synchronized (this.thermalSurgeListenerMap) {
            Iterator<Map.Entry<IThermalSurgeListener, SurgeConfig>> it = this.thermalSurgeListenerMap.entrySet().iterator();
            z = false;
            while (it.hasNext()) {
                SurgeConfig value = it.next().getValue();
                if (value != null && !value.needNotify) {
                    float f2 = f - value.baseTemp;
                    long j2 = j - value.baseTime;
                    float f3 = f2 / j2;
                    if (f2 >= value.targetDeltaTemp && (j2 <= value.targetDuration || f3 > value.targetSpeed)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("deltaSpeed ok, need notify surge, deltaTemp:");
                        sb.append(f2);
                        sb.append(", deltaDuration:");
                        sb.append(j2);
                        sb.append(", deltaSpeed:");
                        sb.append(f3);
                        sb.append(",targetSpeed:");
                        sb.append(value.targetSpeed);
                        TLog.i(StringBuilderCache.release(sb));
                        z = true;
                        value.needNotify = true;
                        value.nowTemp = f;
                        value.nowTime = j;
                    } else if (f2 >= 0.0f && f3 >= value.targetSpeed * 0.5d) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("deltaSpeed ok, need continue watch, deltaTemp:");
                        sb2.append(f2);
                        sb2.append(", deltaDuration:");
                        sb2.append(j2);
                        sb2.append(",deltaSpeed:");
                        sb2.append(f3);
                        sb2.append(",targetSpeed:");
                        sb2.append(value.targetSpeed);
                        TLog.i(StringBuilderCache.release(sb2));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("deltaSpeed not ok, need rebase surge config, deltaTemp:");
                        sb3.append(f2);
                        sb3.append(", deltaDuration:");
                        sb3.append(j2);
                        sb3.append(", deltaSpeed:");
                        sb3.append(f3);
                        sb3.append(",targetSpeed:");
                        sb3.append(value.targetSpeed);
                        TLog.i(StringBuilderCache.release(sb3));
                        value.baseTime = j;
                        value.baseTemp = f;
                    }
                }
            }
        }
        if (z) {
            triggerNotifySurge();
        }
    }

    @Override // com.bytedance.unitm.api.IThermalStatusManager
    public void addThermalSurgeListener(IThermalSurgeListener iThermalSurgeListener, float f, long j) {
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add thermal surge listener error, targetDeltaTemp:");
            sb.append(f);
            sb.append(",targetDuration:");
            sb.append(j);
            TLog.w(StringBuilderCache.release(sb));
            return;
        }
        synchronized (this.thermalSurgeListenerMap) {
            if (this.thermalSurgeListenerMap.get(iThermalSurgeListener) == null) {
                this.thermalSurgeListenerMap.put(iThermalSurgeListener, new SurgeConfig(f, j));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add thermal surge listener, targetDeltaTemp:");
                sb2.append(f);
                sb2.append(",targetDuration:");
                sb2.append(j);
                TLog.i(StringBuilderCache.release(sb2));
            }
        }
    }
}
