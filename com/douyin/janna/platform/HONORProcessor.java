package com.douyin.janna.platform;

import X.AbstractC20163113oA;
import X.C1282260jMb;
import X.C20037413Ll;
import X.C20038113Ls;
import X.C20156413n5;
import X.C20163613oF;
import X.C468450IIm;
import X.InterfaceC20165613oZ;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import com.douyin.janna.api.CapabilityType;
import com.douyin.janna.platform.HONORProcessor;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermal;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalCallback;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalMetric;
import com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalPayload;
import com.hihonor.mcs.system.diagnosis.core.pressure.CpuWatchPoint;
import com.hihonor.mcs.system.diagnosis.core.pressure.IoWatchPoint;
import com.hihonor.mcs.system.diagnosis.core.pressure.MemoryWatchPoint;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressureCallback;
import com.hihonor.mcs.system.diagnosis.core.pressure.PressurePayload;
import com.hihonor.mcs.system.diagnosis.core.pressure.Resource;
import com.hihonor.mcs.system.diagnosis.core.pressure.TemperatureWatchPoint;
import com.hihonor.mcs.system.diagnosis.core.resource.PowerUsageStats;
import com.hihonor.mcs.system.diagnosis.core.stability.KilledMetric;
import com.hihonor.mcs.system.diagnosis.core.stability.Stability;
import com.hihonor.mcs.system.diagnosis.core.stability.StabilityCallback;
import com.hihonor.mcs.system.diagnosis.core.stability.StabilityPayload;
import com.hihonor.mcs.system.diagnosis.manager.FaultDiagnosis;
import com.hihonor.mcs.system.diagnosis.manager.KitCapability;
import com.hihonor.mcs.system.diagnosis.manager.PressureDiagnosis;
import com.hihonor.mcs.system.diagnosis.manager.ResourceDiagnosis;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* loaded from: classes36.dex */
public final class HONORProcessor extends AbstractC20163113oA {
    public final boolean LJIJ;
    public PowerCallbackImpl LJIJI;
    public SystemPressureCallbackImpl LJIJJ;
    public StabilityCallbackImpl LJIJJLI;
    public final int LJIL;
    public long LJJ;
    public C20163613oF LJJI;

    @Override // X.AbstractC20163113oA
    public final void LJIIJJI() {
    }

    public class SystemPressureCallbackImpl implements PressureCallback {
        public boolean LIZ;
        public final HashMap<MemoryWatchPoint.MemoryStatus, Integer> LIZIZ = new HashMap() { // from class: com.douyin.janna.platform.HONORProcessor.SystemPressureCallbackImpl.1
            {
                put(MemoryWatchPoint.MemoryStatus.MEMORY_STATUS_NONE, 0);
                put(MemoryWatchPoint.MemoryStatus.MEMORY_STATUS_LOW, 1);
                put(MemoryWatchPoint.MemoryStatus.MEMORY_STATUS_MEDIUM, 2);
                put(MemoryWatchPoint.MemoryStatus.MEMORY_STATUS_HIGH, 3);
            }
        };
        public final HashMap<TemperatureWatchPoint.TemperatureStatus, Integer> LIZJ = new HashMap() { // from class: com.douyin.janna.platform.HONORProcessor.SystemPressureCallbackImpl.2
            {
                put(TemperatureWatchPoint.TemperatureStatus.THERMAL_STATUS_NONE, 0);
                put(TemperatureWatchPoint.TemperatureStatus.THERMAL_STATUS_LIGHT, 1);
                put(TemperatureWatchPoint.TemperatureStatus.THERMAL_STATUS_MODERATE, 2);
                put(TemperatureWatchPoint.TemperatureStatus.THERMAL_STATUS_SEVERE, 3);
                put(TemperatureWatchPoint.TemperatureStatus.THERMAL_STATUS_CRITICAL, 4);
            }
        };
        public final HashMap<CpuWatchPoint.CpuStatus, Integer> LIZLLL = new HashMap() { // from class: com.douyin.janna.platform.HONORProcessor.SystemPressureCallbackImpl.3
            {
                put(CpuWatchPoint.CpuStatus.CPU_STATUS_NONE, 0);
                put(CpuWatchPoint.CpuStatus.CPU_STATUS_LOW, 1);
                put(CpuWatchPoint.CpuStatus.CPU_STATUS_MEDIUM, 2);
                put(CpuWatchPoint.CpuStatus.CPU_STATUS_HIGH, 3);
            }
        };
        public final HashMap<IoWatchPoint.IoStatus, Integer> LJ = new HashMap() { // from class: com.douyin.janna.platform.HONORProcessor.SystemPressureCallbackImpl.4
            {
                put(IoWatchPoint.IoStatus.IO_STATUS_NONE, 0);
                put(IoWatchPoint.IoStatus.IO_STATUS_LOW, 1);
                put(IoWatchPoint.IoStatus.IO_STATUS_MEDIUM, 2);
                put(IoWatchPoint.IoStatus.IO_STATUS_HIGH, 3);
            }
        };

        public final void LIZIZ() {
            if (!this.LIZ) {
                C1282260jMb.LIZ("HONORProcessor", "already unregister pressure call back");
            }
            try {
                PressureDiagnosis.getInstance(HONORProcessor.this.LIZ).unSubscribePressure(this);
                C1282260jMb.LIZ("HONORProcessor", "do unregister pressure call back");
            } catch (RuntimeException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unregister pressure call back error :");
                sb.append(e.getMessage());
                C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb));
            }
        }

        public final void LIZ() {
            if (this.LIZ) {
                C1282260jMb.LIZ("HONORProcessor", "already register pressure call back");
                return;
            }
            Resource.Builder builder = new Resource.Builder();
            builder.withKind(Resource.Kind.RESOURCE_TEMPERATURE);
            builder.withKind(Resource.Kind.RESOURCE_CPU);
            builder.withKind(Resource.Kind.RESOURCE_MEMORY);
            builder.withKind(Resource.Kind.RESOURCE_IO);
            Resource resourceBuild = builder.build();
            try {
                PressureDiagnosis.getInstance(HONORProcessor.this.LIZ).subscribePressure(resourceBuild, this, HONORProcessor.this.LIZIZ);
                C1282260jMb.LIZ("HONORProcessor", "do register pressure call back");
                this.LIZ = true;
            } catch (RuntimeException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register pressure call back error :");
                sb.append(e.getMessage());
                C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb));
            }
        }

        public SystemPressureCallbackImpl() {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.pressure.PressureCallback
        public final void onPressureReported(PressurePayload pressurePayload) {
            MemoryWatchPoint memoryWatchPoint = pressurePayload.getMemoryWatchPoint();
            if (memoryWatchPoint != null && memoryWatchPoint.getMemoryStatus() != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("system_watch_point", 2);
                bundle.putInt("status", this.LIZIZ.get(memoryWatchPoint.getMemoryStatus()).intValue());
                HONORProcessor.this.LJIIJ(new C20037413Ll(30, bundle));
            }
            TemperatureWatchPoint temperatureWatchPoint = pressurePayload.getTemperatureWatchPoint();
            if (temperatureWatchPoint != null && temperatureWatchPoint.getTemperatureStatus() != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("thermal_status", this.LIZJ.get(temperatureWatchPoint.getTemperatureStatus()).intValue());
                HONORProcessor.this.LJIIJ(new C20037413Ll(1, bundle2));
            }
            CpuWatchPoint cpuWatchPoint = pressurePayload.getCpuWatchPoint();
            if (cpuWatchPoint != null && cpuWatchPoint.getCpuStatus() != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putInt("system_watch_point", 0);
                bundle3.putInt("status", this.LIZLLL.get(cpuWatchPoint.getCpuStatus()).intValue());
                HONORProcessor.this.LJIIJ(new C20037413Ll(30, bundle3));
            }
            IoWatchPoint ioWatchPoint = pressurePayload.getIoWatchPoint();
            if (ioWatchPoint != null && ioWatchPoint.getIoStatus() != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putInt("system_watch_point", 1);
                bundle4.putInt("status", this.LJ.get(ioWatchPoint.getIoStatus()).intValue());
                HONORProcessor.this.LJIIJ(new C20037413Ll(30, bundle4));
            }
        }
    }

    public class PowerCallbackImpl implements PowerThermalCallback {
        public boolean LIZ;
        public final Map<PowerThermalMetric.PowerType, Integer> LIZIZ = new HashMap<PowerThermalMetric.PowerType, Integer>() { // from class: com.douyin.janna.platform.HONORProcessor.PowerCallbackImpl.1
            {
                put(PowerThermalMetric.PowerType.CPU, 0);
                put(PowerThermalMetric.PowerType.WAKELOCK, 1);
                put(PowerThermalMetric.PowerType.GNSS, 2);
                put(PowerThermalMetric.PowerType.ALARM, 3);
                put(PowerThermalMetric.PowerType.BT_SCAN, 4);
                put(PowerThermalMetric.PowerType.WIFI_SCAN, 5);
                put(PowerThermalMetric.PowerType.NETWORK, 6);
                put(PowerThermalMetric.PowerType.NETLOCATION, 7);
                put(PowerThermalMetric.PowerType.AUTOSTART, 8);
            }
        };

        public PowerCallbackImpl() {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.powerthermal.PowerThermalCallback
        public final void onPowerThermalReported(PowerThermalPayload powerThermalPayload) {
            List<PowerThermalMetric> powerThermalMetrics = powerThermalPayload.getPowerThermalMetrics();
            if (powerThermalMetrics != null && powerThermalMetrics.size() != 0) {
                for (PowerThermalMetric powerThermalMetric : powerThermalMetrics) {
                    if (powerThermalMetric != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("abnormal_type", ((Integer) ((HashMap) this.LIZIZ).get(powerThermalMetric.getPowerType())).intValue());
                        HONORProcessor.this.LJIIJ(new C20037413Ll(10, bundle));
                    }
                }
            }
        }
    }

    public class StabilityCallbackImpl implements StabilityCallback {
        public boolean LIZ;
        public final HashMap<KilledMetric.KilledType, Integer> LIZIZ = new HashMap() { // from class: com.douyin.janna.platform.HONORProcessor.StabilityCallbackImpl.1
            {
                put(KilledMetric.KilledType.EXCESSIVE_CPU, 0);
                put(KilledMetric.KilledType.LOWMEM, 1);
                put(KilledMetric.KilledType.MEMORY_LEAK, 2);
                put(KilledMetric.KilledType.POWER_THERMAL, 3);
                put(KilledMetric.KilledType.SYSTEM_CLEAN, 5);
                put(KilledMetric.KilledType.USER_MANUAL, 6);
            }
        };

        public StabilityCallbackImpl() {
        }

        @Override // com.hihonor.mcs.system.diagnosis.core.stability.StabilityCallback
        public final void onStabilityReported(StabilityPayload stabilityPayload) {
            List<KilledMetric> killedMetrics = stabilityPayload.getKilledMetrics();
            if (killedMetrics != null && killedMetrics.size() != 0) {
                for (KilledMetric killedMetric : killedMetrics) {
                    if (killedMetric != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("stable_type", 4);
                        bundle.putInt(MiPushCommandMessage.KEY_REASON, this.LIZIZ.get(killedMetric.getType()).intValue());
                        HONORProcessor.this.LJIIJ(new C20037413Ll(40, bundle));
                    }
                }
            }
        }
    }

    public HONORProcessor(Context context) {
        super(context);
        boolean zSupportDiagKit = KitCapability.supportDiagKit(this.LIZ);
        this.LJIJ = zSupportDiagKit;
        int iLIZIZ = C468450IIm.LIZIZ("magic.config.support_low_framerate", 0);
        this.LJIL = iLIZIZ;
        if (iLIZIZ == 1) {
            ((HashSet) this.LJII).add(CapabilityType.SET_FPS);
            ((HashSet) this.LJII).add(CapabilityType.SET_REFRESH_RATE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupport:");
        sb.append(zSupportDiagKit);
        sb.append(", isSupportFrameRate:");
        sb.append(iLIZIZ);
        C1282260jMb.LIZ("HONORProcessor", StringBuilderCache.release(sb));
        if (zSupportDiagKit) {
            ((HashSet) this.LJII).add(CapabilityType.RECEIVE_THERMAL_STATUS_INFO);
            ((HashSet) this.LJII).add(CapabilityType.RECEIVE_POWER_INFO);
            ((HashSet) this.LJII).add(CapabilityType.RECEIVE_STABILITY_INFO);
            ((HashSet) this.LJII).add(CapabilityType.RECEIVE_SYSTEM_INFO);
            ((HashSet) this.LJII).add(CapabilityType.GET_POWER_STATS);
        }
        this.LIZJ = true;
        LJIIJ(new C20037413Ll(0, null));
    }

    @Override // X.AbstractC20163113oA
    public final int LJIILIIL(String str, int i) {
        return this.LJIL;
    }

    public final boolean LJIJJLI(long j, long j2) {
        boolean z = false;
        boolean z2 = true;
        if (C468450IIm.LIZIZ("debug.janna.powercheck", 0) != 1) {
            if (j2 > 1800000) {
                z = true;
            }
            z2 = z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPowerStats ,canCheck:");
        sb.append(z2);
        sb.append(", now:");
        sb.append(j);
        sb.append(", duration:");
        sb.append(j2);
        sb.append(",lastquery:");
        sb.append(this.LJJ);
        C1282260jMb.LIZ("HONORProcessor", StringBuilderCache.release(sb));
        return z2;
    }

    @Override // X.AbstractC20163113oA
    public final void LJIJJ(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        StabilityCallbackImpl stabilityCallbackImpl;
        SystemPressureCallbackImpl systemPressureCallbackImpl;
        PowerCallbackImpl powerCallbackImpl;
        SystemPressureCallbackImpl systemPressureCallbackImpl2;
        if (!this.LJIJ) {
            return;
        }
        if (list.size() > 0) {
            super.LJIJJ(interfaceC20165613oZ, list);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != 1) {
                if (iIntValue != 10) {
                    if (iIntValue != 30) {
                        if (iIntValue == 40 && LJI(CapabilityType.RECEIVE_STABILITY_INFO) && !LJII(40) && (stabilityCallbackImpl = this.LJIJJLI) != null) {
                            if (!stabilityCallbackImpl.LIZ) {
                                C1282260jMb.LIZ("HONORProcessor", "already unregister stability call back");
                            }
                            try {
                                FaultDiagnosis.getInstance(HONORProcessor.this.LIZ).unSubscribeStability(stabilityCallbackImpl);
                                C1282260jMb.LIZ("HONORProcessor", "do unregister stability call back");
                            } catch (RuntimeException e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("unregister stability call back error :");
                                sb.append(e.getMessage());
                                C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb));
                            }
                        }
                    } else if (LJI(CapabilityType.RECEIVE_SYSTEM_INFO) && !LJII(1) && !LJII(30) && (systemPressureCallbackImpl = this.LJIJJ) != null) {
                        systemPressureCallbackImpl.LIZIZ();
                    }
                } else if (LJI(CapabilityType.RECEIVE_POWER_INFO) && !LJII(10) && (powerCallbackImpl = this.LJIJI) != null) {
                    if (!powerCallbackImpl.LIZ) {
                        C1282260jMb.LIZ("HONORProcessor", "already unregister Power call back");
                    }
                    try {
                        FaultDiagnosis.getInstance(HONORProcessor.this.LIZ).unSubscribePowerThermal(powerCallbackImpl);
                        C1282260jMb.LIZ("HONORProcessor", "do unregister Power call back");
                    } catch (RuntimeException e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("unregister Power call back error :");
                        sb2.append(e2.getMessage());
                        C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb2));
                    }
                }
            } else if (LJI(CapabilityType.RECEIVE_THERMAL_STATUS_INFO) && !LJII(1) && !LJII(30) && (systemPressureCallbackImpl2 = this.LJIJJ) != null) {
                systemPressureCallbackImpl2.LIZIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.13oF] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // X.AbstractC20163113oA
    public final void LJIIL(InterfaceC20165613oZ interfaceC20165613oZ, List<Integer> list) {
        if (!this.LJIJ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 10) {
                    if (iIntValue != 30) {
                        if (iIntValue != 40) {
                            arrayList.add(num);
                        } else if (LJI(CapabilityType.RECEIVE_STABILITY_INFO)) {
                            arrayList.add(40);
                            if (this.LJIJJLI == null) {
                                this.LJIJJLI = new StabilityCallbackImpl();
                            }
                            StabilityCallbackImpl stabilityCallbackImpl = this.LJIJJLI;
                            if (stabilityCallbackImpl.LIZ) {
                                C1282260jMb.LIZ("HONORProcessor", "already register stability call back");
                            } else {
                                Stability.Builder builder = new Stability.Builder();
                                builder.withKind(Stability.Kind.KILLED);
                                try {
                                    FaultDiagnosis.getInstance(HONORProcessor.this.LIZ).subscribeStability(builder.build(), stabilityCallbackImpl, HONORProcessor.this.LIZIZ);
                                    C1282260jMb.LIZ("HONORProcessor", "do register stability call back");
                                    stabilityCallbackImpl.LIZ = true;
                                } catch (RuntimeException e) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("register stability call back error :");
                                    sb.append(e.getMessage());
                                    C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb));
                                }
                            }
                        }
                    } else if (LJI(CapabilityType.RECEIVE_SYSTEM_INFO)) {
                        arrayList.add(30);
                        if (this.LJIJJ == null) {
                            this.LJIJJ = new SystemPressureCallbackImpl();
                        }
                        this.LJIJJ.LIZ();
                    }
                } else if (LJI(CapabilityType.RECEIVE_POWER_INFO)) {
                    arrayList.add(10);
                    if (this.LJIJI == null) {
                        this.LJIJI = new PowerCallbackImpl();
                    }
                    PowerCallbackImpl powerCallbackImpl = this.LJIJI;
                    if (powerCallbackImpl.LIZ) {
                        C1282260jMb.LIZ("HONORProcessor", "already register Power call back");
                    } else {
                        PowerThermal.Builder builder2 = new PowerThermal.Builder();
                        builder2.withKind(PowerThermal.Kind.POWER_EXCESSIVE_DRAIN);
                        try {
                            FaultDiagnosis.getInstance(HONORProcessor.this.LIZ).subscribePowerThermal(builder2.build(), powerCallbackImpl, HONORProcessor.this.LIZIZ);
                            C1282260jMb.LIZ("HONORProcessor", "do register Power call back");
                            powerCallbackImpl.LIZ = true;
                        } catch (RuntimeException e2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("register Power call back error :");
                            sb2.append(e2.getMessage());
                            C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb2));
                        }
                    }
                }
            } else if (LJI(CapabilityType.RECEIVE_THERMAL_STATUS_INFO)) {
                arrayList.add(1);
                if (this.LJIJJ == null) {
                    this.LJIJJ = new SystemPressureCallbackImpl();
                }
                this.LJIJJ.LIZ();
            }
        }
        if (arrayList.size() > 0) {
            super.LJIIL(interfaceC20165613oZ, arrayList);
        }
        if (this.LIZJ && list.contains(11)) {
            if (this.LJIILJJIL == null) {
                this.LJIILJJIL = (PowerManager) this.LIZ.getSystemService("power");
            }
            if (this.LJIILJJIL != null && this.LJJI == null) {
                IntentFilter intentFilter = new IntentFilter("hihonor.intent.action.HWSYSTEMMANAGER_CHANGE_POWERMODE");
                intentFilter.addAction("hihonor.intent.action.HWSYSTEMMANAGER_SHUTDOWN_LIMIT_POWERMODE");
                intentFilter.addAction("hihonor.intent.action.HWSYSTEMMANAGER_CHANGE_POWERMODE");
                this.LJJI = new BroadcastReceiver() { // from class: X.13oF
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            if (intent != null) {
                                if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                            } else {
                                return;
                            }
                        } else if (intent == null) {
                            return;
                        }
                        if ("hihonor.intent.action.HWSYSTEMMANAGER_CHANGE_POWERMODE".equals(intent.getAction())) {
                            HONORProcessor hONORProcessor = this.LIZ;
                            hONORProcessor.LJFF = 1;
                            hONORProcessor.LJIIJ(AbstractC20163113oA.LIZIZ(1));
                        } else if ("hihonor.intent.action.HWSYSTEMMANAGER_SHUTDOWN_LIMIT_POWERMODE".equals(intent.getAction())) {
                            HONORProcessor hONORProcessor2 = this.LIZ;
                            hONORProcessor2.LJFF = 0;
                            hONORProcessor2.LJIIJ(AbstractC20163113oA.LIZIZ(0));
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("honor oem super power save mode changed:");
                        sb3.append(this.LIZ.LJFF);
                        C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb3));
                    }
                };
                Method method = C468450IIm.LIZJ;
                int i = 0;
                zBooleanValue = 0;
                zBooleanValue = 0;
                boolean zBooleanValue = 0;
                if (method != null) {
                    try {
                        zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"sys.super_power_save", Boolean.FALSE})).booleanValue();
                        i = zBooleanValue;
                    } catch (IllegalAccessException e3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        i = zBooleanValue;
                    } catch (IllegalArgumentException e4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        i = zBooleanValue;
                    } catch (InvocationTargetException e5) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        i = zBooleanValue;
                    }
                }
                this.LJFF = i;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get oem super power save mode:");
                sb3.append(this.LJFF);
                C1282260jMb.LIZIZ("HONORProcessor", StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, this.LJJI, intentFilter);
            }
            int i2 = this.LJFF;
            if (i2 == 1) {
                interfaceC20165613oZ.onEvent(AbstractC20163113oA.LIZIZ(i2));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.time.ZonedDateTime] */
    @Override // X.AbstractC20163113oA
    public final C20156413n5 LJFF(LocalDateTime localDateTime, LocalDateTime localDateTime2, long j) {
        long millis;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (localDateTime == null) {
            if (localDateTime2 == null && j > 0) {
                LocalDateTime localDateTimeLIZ = C20038113Ls.LIZ(jCurrentTimeMillis);
                LocalDateTime localDateTimeLIZ2 = C20038113Ls.LIZ(jCurrentTimeMillis - j);
                C1282260jMb.LIZ("HONORProcessor", "getPowerStats from duration");
                return LJIL(localDateTimeLIZ2, localDateTimeLIZ, jCurrentTimeMillis, j);
            }
            return null;
        }
        if (localDateTime2 != null && j == -1) {
            C1282260jMb.LIZ("HONORProcessor", "getPowerStats from local date");
            if (Build.VERSION.SDK_INT >= 26) {
                millis = Duration.between(localDateTime.atZone(ZoneId.systemDefault()).toInstant(), localDateTime2.atZone(ZoneId.systemDefault()).toInstant()).toMillis();
            } else {
                millis = -1;
            }
            return LJIL(localDateTime, localDateTime2, jCurrentTimeMillis, millis);
        }
        return null;
    }

    public final C20156413n5 LJIL(LocalDateTime localDateTime, LocalDateTime localDateTime2, long j, long j2) {
        ResourceDiagnosis resourceDiagnosis;
        C20156413n5 c20156413n5 = null;
        try {
            resourceDiagnosis = ResourceDiagnosis.getInstance(this.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try getPowerStats beginTime:");
            sb.append(localDateTime);
            sb.append(", endTime:");
            sb.append(localDateTime2);
            sb.append(",duration:");
            sb.append(j2);
            C1282260jMb.LIZ("HONORProcessor", StringBuilderCache.release(sb));
        } catch (RuntimeException e) {
            e = e;
        }
        if (!LJIJJLI(j, j2)) {
            C1282260jMb.LIZ("HONORProcessor", "canCheck: false, not query");
            return null;
        }
        Optional<PowerUsageStats> optionalQueryPowerUsage = resourceDiagnosis.queryPowerUsage(localDateTime, localDateTime2);
        if (Build.VERSION.SDK_INT >= 24) {
            if (optionalQueryPowerUsage.isPresent()) {
                PowerUsageStats powerUsageStats = optionalQueryPowerUsage.get();
                C20156413n5 c20156413n52 = new C20156413n5();
                try {
                    c20156413n52.LIZ = powerUsageStats.getAudio();
                    c20156413n52.LIZIZ = powerUsageStats.getBluetooth();
                    c20156413n52.LIZJ = powerUsageStats.getCamera();
                    c20156413n52.LIZLLL = powerUsageStats.getCpu();
                    c20156413n52.LJ = powerUsageStats.getDisplay();
                    c20156413n52.LJFF = powerUsageStats.getGnss();
                    c20156413n52.LJIIIZ = powerUsageStats.getGPU();
                    c20156413n52.LJI = powerUsageStats.getModem();
                    c20156413n52.LJIIIIZZ = powerUsageStats.getWifi();
                    c20156413n52.LJII = powerUsageStats.getSensor();
                    c20156413n52.LJIIJ = powerUsageStats.getOthers();
                    c20156413n5 = c20156413n52;
                } catch (RuntimeException e2) {
                    e = e2;
                    c20156413n5 = c20156413n52;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ResourceDiagnosis exception:");
                    sb2.append(e.getMessage());
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Janna_");
                    sb3.append("HONORProcessor");
                    DebugLog.LIZIZ(StringBuilderCache.release(sb3), strRelease);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getPowerStats ret:");
                    sb4.append(c20156413n5);
                    C1282260jMb.LIZ("HONORProcessor", StringBuilderCache.release(sb4));
                    return c20156413n5;
                }
            } else {
                C1282260jMb.LIZIZ("HONORProcessor", "getPowerStats ret not present");
            }
        }
        this.LJJ = j;
        StringBuilder sb42 = StringBuilderCache.get();
        sb42.append("getPowerStats ret:");
        sb42.append(c20156413n5);
        C1282260jMb.LIZ("HONORProcessor", StringBuilderCache.release(sb42));
        return c20156413n5;
    }
}
