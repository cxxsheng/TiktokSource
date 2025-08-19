package com.hihonor.mcs.system.diagnosis.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.mcs.system.diagnosis.BuildConfig;
import com.hihonor.mcs.system.diagnosis.core.ICallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.IDiagKitInterface;
import com.hihonor.mcs.system.diagnosis.core.IPressureCallbackPayload;
import com.hihonor.mcs.system.diagnosis.core.performance.Performance;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermal;
import com.hihonor.mcs.system.diagnosis.core.pressure.Resource;
import com.hihonor.mcs.system.diagnosis.core.resource.PowerUsageCallbackWrapper;
import com.hihonor.mcs.system.diagnosis.core.resource.PowerUsageStats;
import com.hihonor.mcs.system.diagnosis.core.stability.Stability;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;

/* loaded from: classes36.dex */
public class DiagKitInterface {
    public static DiagKitInterface diagKitInstance;
    public Context appContext;
    public DiagKitServiceConnection diagKitServiceConnection;
    public PowerUsageCallbackWrapper powerUsageCallback;
    public Condition powerUsageCondition;
    public Lock powerUsageLock;
    public Object lock = new Object();
    public IDiagKitInterface diagKitInterface = null;
    public Map<ICallbackPayload, Stability> stabilityCallbacks = new ArrayMap();
    public Map<ICallbackPayload, Performance> performanceCallbacks = new ArrayMap();
    public Map<ICallbackPayload, PowerThermal> powerThermalCallbacks = new ArrayMap();
    public Map<IPressureCallbackPayload, Resource> pressureCallbacks = new ArrayMap();
    public String serviceVersion = null;
    public final AtomicBoolean done = new AtomicBoolean();

    public class DiagKitServiceConnection implements ServiceConnection {
        public AsyncContext _async_context;

        public DiagKitServiceConnection() {
        }

        public void com_hihonor_mcs_system_diagnosis_core_DiagKitInterface$DiagKitServiceConnection_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            DiagKitInterface diagKitInterface;
            synchronized (DiagKitInterface.this.lock) {
                try {
                    DiagKitInterface.this.diagKitInterface = IDiagKitInterface.Stub.asInterface(iBinder);
                    diagKitInterface = DiagKitInterface.this;
                } catch (RemoteException | RuntimeException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onServiceConnected exception:");
                    sb.append(e.getMessage());
                    StringBuilderCache.release(sb);
                }
                if (diagKitInterface.diagKitInterface == null) {
                    return;
                }
                diagKitInterface.restoreRegisterStabilityCallbackLocked();
                DiagKitInterface.this.restoreRegisterPerformanceCallbackLocked();
                DiagKitInterface.this.restoreRegisterPowerThermalCallbackLocked();
                DiagKitInterface.this.restoreRegisterPressureCallbackLocked();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("service version is ");
                sb2.append(DiagKitInterface.this.diagKitInterface.getServiceVersion());
                StringBuilderCache.release(sb2);
                DiagKitInterface diagKitInterface2 = DiagKitInterface.this;
                diagKitInterface2.serviceVersion = diagKitInterface2.diagKitInterface.getServiceVersion();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("client versionName:");
                sb3.append("1.0.0.304");
                sb3.append(", versionCode:");
                sb3.append(BuildConfig.versionCode);
                StringBuilderCache.release(sb3);
                DiagKitInterface.this.diagKitInterface.pushAarVersionToService("1.0.0.304");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_hihonor_mcs_system_diagnosis_core_DiagKitInterface$DiagKitServiceConnection_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (DiagKitInterface.this.lock) {
                DiagKitInterface.this.diagKitInterface = null;
            }
        }
    }

    public DiagKitInterface(Context context) {
        this.appContext = null;
        this.appContext = context;
    }

    /* renamed from: com_hihonor_mcs_system_diagnosis_core_DiagKitInterface_-1042811710_android_content_Context_bindService, reason: not valid java name */
    public static boolean m692xe5724802(Context context, Intent intent, int i, Executor executor, ServiceConnection serviceConnection) {
        if (HeliosOptimize.shouldSkip(101401, context)) {
            return context.bindService(intent, i, executor, serviceConnection);
        }
        Object[] objArr = {intent, Integer.valueOf(i), executor, serviceConnection};
        if (HeliosOptimize.shouldSkip(101401, context, objArr)) {
            return context.bindService(intent, i, executor, serviceConnection);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;ILjava/util/concurrent/Executor;Landroid/content/ServiceConnection;)Z");
        extraInfo.setHashTokenValue(-1042811710);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101401, "android/content/Context", "bindService", context, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : context.bindService(intent, i, executor, serviceConnection);
    }

    private List<String> getFromStringStabilityKinds(Stability stability) {
        ArrayList arrayList = new ArrayList();
        Iterator<Stability.Kind> it = stability.getKinds().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }

    public static DiagKitInterface getInstance(Context context) {
        DiagKitInterface diagKitInterface;
        synchronized (DiagKitInterface.class) {
            if (diagKitInstance == null) {
                diagKitInstance = new DiagKitInterface(context);
            }
            diagKitInterface = diagKitInstance;
        }
        return diagKitInterface;
    }

    public static DiagKitInterface getInstance(Context context, Handler handler) {
        DiagKitInterface diagKitInterface;
        synchronized (DiagKitInterface.class) {
            if (diagKitInstance == null) {
                diagKitInstance = new DiagKitInterface(context);
            }
            diagKitInstance.lazyBindDiagkitService(new DiagHandlerExecutor(handler));
            diagKitInterface = diagKitInstance;
        }
        return diagKitInterface;
    }

    private List<String> getStringFromPerofrmanceKinds(Performance performance) {
        ArrayList arrayList = new ArrayList();
        Iterator<Performance.Kind> it = performance.getKinds().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }

    private List<String> getStringFromPowerThermalKinds(PowerThermal powerThermal) {
        ArrayList arrayList = new ArrayList();
        Iterator<PowerThermal.Kind> it = powerThermal.getKinds().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }

    private List<String> getStringFromResourceKinds(Resource resource) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource.Kind> it = resource.getKinds().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        return arrayList;
    }

    private boolean isEligibleVersion(String str) {
        String str2 = this.serviceVersion;
        if (str2 == null || str == null) {
            return false;
        }
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        if (strArrSplit.length != 4) {
            return false;
        }
        if (this.serviceVersion.equals(str)) {
            return true;
        }
        int i = 0;
        do {
            try {
                if (Integer.parseInt(strArrSplit[i]) > Integer.parseInt(strArrSplit2[i])) {
                    return true;
                }
                if (Integer.parseInt(strArrSplit[i]) < Integer.parseInt(strArrSplit2[i])) {
                    return false;
                }
                i++;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        } while (i < 4);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreRegisterPerformanceCallbackLocked$1(ICallbackPayload iCallbackPayload, Performance performance) {
        try {
            List<String> stringFromPerofrmanceKinds = getStringFromPerofrmanceKinds(performance);
            if (stringFromPerofrmanceKinds.size() > 0) {
                this.diagKitInterface.registerPerformancePayload(stringFromPerofrmanceKinds, iCallbackPayload);
            }
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreRegisterPowerThermalCallbackLocked$2(ICallbackPayload iCallbackPayload, PowerThermal powerThermal) {
        try {
            List<String> stringFromPowerThermalKinds = getStringFromPowerThermalKinds(powerThermal);
            if (stringFromPowerThermalKinds.size() > 0) {
                this.diagKitInterface.registerPowerThermalPayload(stringFromPowerThermalKinds, iCallbackPayload);
            }
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreRegisterPressureCallbackLocked$3(IPressureCallbackPayload iPressureCallbackPayload, Resource resource) {
        try {
            List<String> stringFromResourceKinds = getStringFromResourceKinds(resource);
            if (stringFromResourceKinds.size() > 0) {
                this.diagKitInterface.registerPressurePayload(stringFromResourceKinds, iPressureCallbackPayload);
            }
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreRegisterStabilityCallbackLocked$0(ICallbackPayload iCallbackPayload, Stability stability) {
        try {
            List<String> fromStringStabilityKinds = getFromStringStabilityKinds(stability);
            if (fromStringStabilityKinds.size() > 0) {
                this.diagKitInterface.registerStabilityPayload(fromStringStabilityKinds, iCallbackPayload);
            }
        } catch (RemoteException unused) {
        }
    }

    public PowerUsageStats getPowerUsage(long j, long j2) {
        synchronized (this.lock) {
            if (this.diagKitInterface == null) {
                return null;
            }
            if (isEligibleVersion("1.0.0.304")) {
                ReentrantLock reentrantLock = new ReentrantLock();
                this.powerUsageLock = reentrantLock;
                this.powerUsageCondition = reentrantLock.newCondition();
                this.powerUsageCallback = new PowerUsageCallbackWrapper(this.powerUsageLock, this.powerUsageCondition);
                this.powerUsageLock.lock();
                try {
                    try {
                        this.diagKitInterface.queryPowerUsage(j, j2, this.powerUsageCallback);
                        this.powerUsageCondition.await(3L, TimeUnit.SECONDS);
                        PowerUsageStats powerStats = this.powerUsageCallback.getPowerStats();
                        Lock lock = this.powerUsageLock;
                        if (lock != null) {
                            try {
                                lock.unlock();
                            } catch (Exception e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getPowerUsage unlock Exception");
                                sb.append(e.getMessage());
                                StringBuilderCache.release(sb);
                            }
                        }
                        return powerStats;
                    } catch (Throwable th) {
                        Lock lock2 = this.powerUsageLock;
                        if (lock2 != null) {
                            try {
                                lock2.unlock();
                            } catch (Exception e2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getPowerUsage unlock Exception");
                                sb2.append(e2.getMessage());
                                StringBuilderCache.release(sb2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getPowerUsage:");
                    sb3.append(e3.getMessage());
                    StringBuilderCache.release(sb3);
                    Lock lock3 = this.powerUsageLock;
                    if (lock3 != null) {
                        try {
                            lock3.unlock();
                        } catch (Exception e4) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("getPowerUsage unlock Exception");
                            sb4.append(e4.getMessage());
                            StringBuilderCache.release(sb4);
                        }
                    }
                }
            }
            return null;
        }
    }

    public void registerPerformancePayload(Performance performance, ICallbackPayload iCallbackPayload, Executor executor) {
        synchronized (this.lock) {
            this.performanceCallbacks.put(iCallbackPayload, performance);
            if (this.diagKitInterface == null) {
                lazyBindDiagkitService(executor);
                return;
            }
            try {
                List<String> stringFromPerofrmanceKinds = getStringFromPerofrmanceKinds(performance);
                if (stringFromPerofrmanceKinds.size() > 0) {
                    this.diagKitInterface.registerPerformancePayload(stringFromPerofrmanceKinds, iCallbackPayload);
                }
            } catch (RemoteException e) {
                this.performanceCallbacks.remove(iCallbackPayload);
                throw new RuntimeException(e);
            }
        }
    }

    public void registerPowerThermalPayload(PowerThermal powerThermal, ICallbackPayload iCallbackPayload, Executor executor) {
        synchronized (this.lock) {
            this.powerThermalCallbacks.put(iCallbackPayload, powerThermal);
            if (this.diagKitInterface == null) {
                lazyBindDiagkitService(executor);
                return;
            }
            try {
                List<String> stringFromPowerThermalKinds = getStringFromPowerThermalKinds(powerThermal);
                if (stringFromPowerThermalKinds.size() > 0) {
                    this.diagKitInterface.registerPowerThermalPayload(stringFromPowerThermalKinds, iCallbackPayload);
                }
            } catch (RemoteException e) {
                this.powerThermalCallbacks.remove(iCallbackPayload);
                throw new RuntimeException(e);
            }
        }
    }

    public void registerPressurePayload(Resource resource, IPressureCallbackPayload iPressureCallbackPayload, Executor executor) {
        synchronized (this.lock) {
            this.pressureCallbacks.put(iPressureCallbackPayload, resource);
            if (this.diagKitInterface == null) {
                lazyBindDiagkitService(executor);
                return;
            }
            try {
                List<String> stringFromResourceKinds = getStringFromResourceKinds(resource);
                if (stringFromResourceKinds.size() > 0) {
                    this.diagKitInterface.registerPressurePayload(stringFromResourceKinds, iPressureCallbackPayload);
                }
            } catch (RemoteException e) {
                this.pressureCallbacks.remove(iPressureCallbackPayload);
                throw new RuntimeException(e);
            }
        }
    }

    public void registerStabilityPayload(Stability stability, ICallbackPayload iCallbackPayload, Executor executor) {
        synchronized (this.lock) {
            this.stabilityCallbacks.put(iCallbackPayload, stability);
            if (this.diagKitInterface == null) {
                lazyBindDiagkitService(executor);
                return;
            }
            try {
                List<String> fromStringStabilityKinds = getFromStringStabilityKinds(stability);
                if (fromStringStabilityKinds.size() > 0) {
                    this.diagKitInterface.registerStabilityPayload(fromStringStabilityKinds, iCallbackPayload);
                }
            } catch (RemoteException e) {
                this.stabilityCallbacks.remove(iCallbackPayload);
                throw new RuntimeException(e);
            }
        }
    }

    public void restoreRegisterPerformanceCallbackLocked() {
        this.performanceCallbacks.forEach(new BiConsumer() { // from class: X.14Dv
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.LIZ.lambda$restoreRegisterPerformanceCallbackLocked$1((ICallbackPayload) obj, (Performance) obj2);
            }
        });
    }

    public void restoreRegisterPowerThermalCallbackLocked() {
        this.powerThermalCallbacks.forEach(new BiConsumer() { // from class: X.14Dx
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.LIZ.lambda$restoreRegisterPowerThermalCallbackLocked$2((ICallbackPayload) obj, (PowerThermal) obj2);
            }
        });
    }

    public void restoreRegisterPressureCallbackLocked() {
        this.pressureCallbacks.forEach(new BiConsumer() { // from class: X.14Dw
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.LIZ.lambda$restoreRegisterPressureCallbackLocked$3((IPressureCallbackPayload) obj, (Resource) obj2);
            }
        });
    }

    public void restoreRegisterStabilityCallbackLocked() {
        this.stabilityCallbacks.forEach(new BiConsumer() { // from class: X.14Du
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.LIZ.lambda$restoreRegisterStabilityCallbackLocked$0((ICallbackPayload) obj, (Stability) obj2);
            }
        });
    }

    public void unregisterPerformancePayload(ICallbackPayload iCallbackPayload) {
        synchronized (this.lock) {
            this.performanceCallbacks.remove(iCallbackPayload);
            IDiagKitInterface iDiagKitInterface = this.diagKitInterface;
            if (iDiagKitInterface == null) {
                return;
            }
            try {
                iDiagKitInterface.unregisterPerformancePayload(iCallbackPayload);
            } catch (RemoteException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterPowerThermalPayload");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    public void unregisterPowerThermalPayload(ICallbackPayload iCallbackPayload) {
        synchronized (this.lock) {
            this.powerThermalCallbacks.remove(iCallbackPayload);
            IDiagKitInterface iDiagKitInterface = this.diagKitInterface;
            if (iDiagKitInterface == null) {
                return;
            }
            try {
                iDiagKitInterface.unregisterPowerThermalPayload(iCallbackPayload);
            } catch (RemoteException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterPowerThermalPayload");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    public void unregisterPressurePayload(IPressureCallbackPayload iPressureCallbackPayload) {
        synchronized (this.lock) {
            this.pressureCallbacks.remove(iPressureCallbackPayload);
            IDiagKitInterface iDiagKitInterface = this.diagKitInterface;
            if (iDiagKitInterface == null) {
                return;
            }
            try {
                iDiagKitInterface.unregisterPressurePayload(iPressureCallbackPayload);
            } catch (RemoteException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterPressurePayload");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    public void unregisterStabilityPayload(ICallbackPayload iCallbackPayload) {
        synchronized (this.lock) {
            this.stabilityCallbacks.remove(iCallbackPayload);
            IDiagKitInterface iDiagKitInterface = this.diagKitInterface;
            if (iDiagKitInterface == null) {
                return;
            }
            try {
                iDiagKitInterface.unregisterStabilityPayload(iCallbackPayload);
            } catch (RemoteException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregisterStabilityPayload");
                sb.append(e);
                StringBuilderCache.release(sb);
            }
        }
    }

    private void lazyBindDiagkitService(Executor executor) {
        if (!this.done.get() && this.done.compareAndSet(false, true)) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.hihonor.hiview", "com.hihonor.mcs.system.diagnosis.service.DiagKitService"));
            DiagKitServiceConnection diagKitServiceConnection = new DiagKitServiceConnection();
            this.diagKitServiceConnection = diagKitServiceConnection;
            m692xe5724802(this.appContext, intent, 1, executor, diagKitServiceConnection);
        }
    }
}
