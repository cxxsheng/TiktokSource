package com.hihonor.mcs.system.diagnosis.manager;

import android.content.Context;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.hihonor.mcs.system.diagnosis.core.DiagHandlerExecutor;
import com.hihonor.mcs.system.diagnosis.core.DiagKitInterface;
import com.hihonor.mcs.system.diagnosis.core.ShareMemoryCallbackWrapper;
import com.hihonor.mcs.system.diagnosis.core.performance.Performance;
import com.hihonor.mcs.system.diagnosis.core.performance.PerformanceCallback;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermal;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalCallback;
import com.hihonor.mcs.system.diagnosis.core.stability.Stability;
import com.hihonor.mcs.system.diagnosis.core.stability.StabilityCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes36.dex */
public class FaultDiagnosis {
    public static FaultDiagnosis faultDiagnosis;
    public static Handler mainThreadHandler;
    public DiagKitInterface diagKitInterface = null;
    public static WeakHashMap<StabilityCallback, WeakReference<ShareMemoryCallbackWrapper>> stabilityWrappers = new WeakHashMap<>();
    public static WeakHashMap<PerformanceCallback, WeakReference<ShareMemoryCallbackWrapper>> performanceWrappers = new WeakHashMap<>();
    public static WeakHashMap<PowerThermalCallback, WeakReference<ShareMemoryCallbackWrapper>> powerThermalWrappers = new WeakHashMap<>();

    public static FaultDiagnosis getInstance(Context context) {
        FaultDiagnosis faultDiagnosis2;
        synchronized (FaultDiagnosis.class) {
            if (faultDiagnosis == null) {
                faultDiagnosis = new FaultDiagnosis();
            }
            TransmitHandler transmitHandler = new TransmitHandler(context.getMainLooper());
            QmiHandler.setName2(transmitHandler, "FaultDiagnosis_getInstance_mainThreadHandler");
            mainThreadHandler = transmitHandler;
            faultDiagnosis.diagKitInterface = DiagKitInterface.getInstance(context);
            faultDiagnosis2 = faultDiagnosis;
        }
        return faultDiagnosis2;
    }

    public void subscribePerformance(Performance performance, PerformanceCallback performanceCallback, Handler handler) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(performanceCallback, "performanceCallback must not be null.");
        if (handler == null) {
            handler = mainThreadHandler;
        }
        DiagHandlerExecutor diagHandlerExecutor = new DiagHandlerExecutor(handler);
        synchronized (performanceWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = performanceWrappers.get(performanceCallback);
            if (weakReference == null || (shareMemoryCallbackWrapper = weakReference.get()) == null) {
                shareMemoryCallbackWrapper = new ShareMemoryCallbackWrapper(performanceCallback);
                performanceWrappers.put(performanceCallback, new WeakReference<>(shareMemoryCallbackWrapper));
            }
        }
        shareMemoryCallbackWrapper.setExecutor(diagHandlerExecutor);
        this.diagKitInterface.registerPerformancePayload(performance, shareMemoryCallbackWrapper, diagHandlerExecutor);
    }

    public void subscribePowerThermal(PowerThermal powerThermal, PowerThermalCallback powerThermalCallback, Handler handler) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(powerThermalCallback, "powerThermalCallback must not be null.");
        if (handler == null) {
            handler = mainThreadHandler;
        }
        DiagHandlerExecutor diagHandlerExecutor = new DiagHandlerExecutor(handler);
        synchronized (powerThermalWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = powerThermalWrappers.get(powerThermalCallback);
            if (weakReference == null || (shareMemoryCallbackWrapper = weakReference.get()) == null) {
                shareMemoryCallbackWrapper = new ShareMemoryCallbackWrapper(powerThermalCallback);
                powerThermalWrappers.put(powerThermalCallback, new WeakReference<>(shareMemoryCallbackWrapper));
            }
        }
        shareMemoryCallbackWrapper.setExecutor(diagHandlerExecutor);
        this.diagKitInterface.registerPowerThermalPayload(powerThermal, shareMemoryCallbackWrapper, diagHandlerExecutor);
    }

    public void subscribeStability(Stability stability, StabilityCallback stabilityCallback, Handler handler) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(stabilityCallback, "stabilityCallback must not be null.");
        if (handler == null) {
            handler = mainThreadHandler;
        }
        DiagHandlerExecutor diagHandlerExecutor = new DiagHandlerExecutor(handler);
        synchronized (stabilityWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = stabilityWrappers.get(stabilityCallback);
            if (weakReference == null || (shareMemoryCallbackWrapper = weakReference.get()) == null) {
                shareMemoryCallbackWrapper = new ShareMemoryCallbackWrapper(stabilityCallback);
                stabilityWrappers.put(stabilityCallback, new WeakReference<>(shareMemoryCallbackWrapper));
            }
        }
        shareMemoryCallbackWrapper.setExecutor(diagHandlerExecutor);
        this.diagKitInterface.registerStabilityPayload(stability, shareMemoryCallbackWrapper, diagHandlerExecutor);
    }

    public void unSubscribePerformance(PerformanceCallback performanceCallback) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(performanceCallback, "performanceCallback must not be null.");
        synchronized (performanceWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = performanceWrappers.get(performanceCallback);
            shareMemoryCallbackWrapper = weakReference != null ? weakReference.get() : null;
        }
        if (shareMemoryCallbackWrapper == null) {
            return;
        }
        this.diagKitInterface.unregisterPerformancePayload(shareMemoryCallbackWrapper);
    }

    public void unSubscribePowerThermal(PowerThermalCallback powerThermalCallback) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(powerThermalCallback, "powerThermalCallback must not be null.");
        synchronized (powerThermalWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = powerThermalWrappers.get(powerThermalCallback);
            shareMemoryCallbackWrapper = weakReference != null ? weakReference.get() : null;
        }
        if (shareMemoryCallbackWrapper == null) {
            return;
        }
        this.diagKitInterface.unregisterPowerThermalPayload(shareMemoryCallbackWrapper);
    }

    public void unSubscribeStability(StabilityCallback stabilityCallback) {
        ShareMemoryCallbackWrapper shareMemoryCallbackWrapper;
        Objects.requireNonNull(stabilityCallback, "stabilityCallback must not be null.");
        synchronized (stabilityWrappers) {
            WeakReference<ShareMemoryCallbackWrapper> weakReference = stabilityWrappers.get(stabilityCallback);
            shareMemoryCallbackWrapper = weakReference != null ? weakReference.get() : null;
        }
        if (shareMemoryCallbackWrapper == null) {
            return;
        }
        this.diagKitInterface.unregisterStabilityPayload(shareMemoryCallbackWrapper);
    }
}
