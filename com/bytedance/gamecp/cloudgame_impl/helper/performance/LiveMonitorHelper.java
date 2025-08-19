package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.AbstractC197420125v;
import X.AnonymousClass1241;
import X.AnonymousClass1242;
import X.AnonymousClass1258;
import X.C126J;
import X.C1478570oTE;
import X.C19599911fW;
import X.C197371123y;
import X.C197458127h;
import X.C1EWE;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.LiveMonitorHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveMonitorHelper extends AbstractC197420125v {
    public final Lazy c;
    public Integer d;
    public AnonymousClass1242 e;
    public boolean f;
    public C197458127h g;
    public boolean h;
    public boolean i;
    public boolean j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C126J f7541m;

    public final boolean LJIIJJI() {
        boolean zLIZ;
        Integer num = this.d;
        if (num != null) {
            zLIZ = C197371123y.LIZ(num.intValue());
        } else {
            zLIZ = false;
        }
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((AnonymousClass1241) value).LIZIZ() || !zLIZ) {
            return false;
        }
        return true;
    }

    public final void LJIILIIL() {
        if (LJIIJJI() && !this.f) {
            Object value = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            long jLJ = ((AnonymousClass1241) value).LJ();
            QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.f7541m);
            ThreadUtils.LIZ().postDelayed(this.f7541m, jLJ);
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        C197458127h c197458127h;
        String str;
        String str2;
        String str3;
        Disposable disposable;
        Disposable disposable2 = this.k;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.k) != null) {
            disposable.dispose();
        }
        this.h = false;
        QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.f7541m);
        if (LJIIJJI() && (c197458127h = this.g) != null) {
            AnonymousClass1242 anonymousClass1242 = this.e;
            boolean z = this.f;
            int i = c197458127h.LJI;
            if (i > 0) {
                float f = (c197458127h.LIZLLL / i) - c197458127h.LIZ;
                double d = i;
                double d2 = (c197458127h.LJ / d) - c197458127h.LIZIZ;
                double d3 = (c197458127h.LJFF / d) - c197458127h.LIZJ;
                IHostLogService logService = HostProxy.getHostService().getLogService();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str4 = "";
                if (anonymousClass1242 == null || (str = anonymousClass1242.LIZ) == null) {
                    str = "";
                }
                linkedHashMap.put("game_id", str);
                if (anonymousClass1242 != null && (str3 = anonymousClass1242.LIZIZ) != null) {
                    str4 = str3;
                }
                linkedHashMap.put("game_name", str4);
                linkedHashMap.put("init_temperature", String.valueOf(c197458127h.LIZ));
                linkedHashMap.put("init_cpu_rate", String.valueOf(c197458127h.LIZIZ));
                linkedHashMap.put("init_gpu_used", String.valueOf(c197458127h.LIZJ));
                linkedHashMap.put("temperature_delta", String.valueOf(f));
                linkedHashMap.put("cpu_rate_delta", String.valueOf(d2));
                linkedHashMap.put("gpu_used_delta", String.valueOf(d3));
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                linkedHashMap.put("has_exception", str2);
                linkedHashMap.put("monitor_count", String.valueOf(c197458127h.LJI));
                logService.logV3("livesdk_cloud_game_live_performance_delta", linkedHashMap);
            }
        }
        this.d = null;
        this.e = null;
        this.g = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.126J] */
    public LiveMonitorHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(245));
        this.h = true;
        this.f7541m = new Runnable() { // from class: X.126J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Float temperature;
                Double cpuRate;
                LiveMonitorHelper liveMonitorHelper = this.a;
                C197458127h c197458127h = liveMonitorHelper.g;
                if (c197458127h != null && liveMonitorHelper.h && !liveMonitorHelper.f) {
                    ILiveMonitorService liveMonitorService = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                    Double gpuUsed = null;
                    if (liveMonitorService != null) {
                        temperature = liveMonitorService.getTemperature();
                    } else {
                        temperature = null;
                    }
                    ILiveMonitorService liveMonitorService2 = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                    if (liveMonitorService2 != null) {
                        cpuRate = liveMonitorService2.getCpuRate();
                    } else {
                        cpuRate = null;
                    }
                    ILiveMonitorService liveMonitorService3 = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                    if (liveMonitorService3 != null) {
                        gpuUsed = liveMonitorService3.getGpuUsed();
                    }
                    this.a.getClass();
                    if (LiveMonitorHelper.LJIIJ(temperature, cpuRate, gpuUsed)) {
                        Intrinsics.checkNotNull(temperature);
                        float fFloatValue = temperature.floatValue();
                        Intrinsics.checkNotNull(cpuRate);
                        double dDoubleValue = cpuRate.doubleValue();
                        Intrinsics.checkNotNull(gpuUsed);
                        double dDoubleValue2 = gpuUsed.doubleValue();
                        c197458127h.LIZLLL += fFloatValue;
                        c197458127h.LJ += dDoubleValue;
                        c197458127h.LJFF += dDoubleValue2;
                        c197458127h.LJI++;
                        this.a.LJIILIIL();
                        return;
                    }
                    this.a.f = true;
                }
            }
        };
    }

    @Override // X.AbstractC197420125v
    public final void LJI(boolean z) {
        String str;
        String str2;
        this.h = z;
        if (!this.j) {
            if (z) {
                LJIILIIL();
                Pair[] pairArr = new Pair[2];
                AnonymousClass1242 anonymousClass1242 = this.e;
                String str3 = "";
                if (anonymousClass1242 == null || (str = anonymousClass1242.LIZ) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("game_id", str);
                AnonymousClass1242 anonymousClass12422 = this.e;
                if (anonymousClass12422 != null && (str2 = anonymousClass12422.LIZIZ) != null) {
                    str3 = str2;
                }
                pairArr[1] = TuplesKt.to("game_name", str3);
                LJIIL(MapsKt__MapsKt.mutableMapOf(pairArr), true);
                return;
            }
            QmiHandler.removeCallbacks2(ThreadUtils.LIZ(), this.f7541m);
            LJIIL(null, false);
        }
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        Float temperature;
        Double cpuRate;
        this.d = Integer.valueOf(this.a.LJJIJ);
        AnonymousClass1258 anonymousClass1258 = this.a;
        this.e = new AnonymousClass1242(anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ);
        if (!this.i) {
            this.i = true;
            if (LJIIJJI()) {
                ILiveMonitorService liveMonitorService = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                Double gpuUsed = null;
                if (liveMonitorService != null) {
                    temperature = liveMonitorService.getTemperature();
                } else {
                    temperature = null;
                }
                ILiveMonitorService liveMonitorService2 = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                if (liveMonitorService2 != null) {
                    cpuRate = liveMonitorService2.getCpuRate();
                } else {
                    cpuRate = null;
                }
                ILiveMonitorService liveMonitorService3 = HostProxy.getHostService().getLiveService().getLiveMonitorService();
                if (liveMonitorService3 != null) {
                    gpuUsed = liveMonitorService3.getGpuUsed();
                }
                if (LJIIJ(temperature, cpuRate, gpuUsed)) {
                    Intrinsics.checkNotNull(temperature);
                    float fFloatValue = temperature.floatValue();
                    Intrinsics.checkNotNull(cpuRate);
                    double dDoubleValue = cpuRate.doubleValue();
                    Intrinsics.checkNotNull(gpuUsed);
                    this.g = new C197458127h(fFloatValue, dDoubleValue, gpuUsed.doubleValue());
                } else {
                    this.f = true;
                }
            }
            if (LJIIJJI() && !this.f) {
                this.k = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 415), 112));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(Map map, boolean z) {
        if (!LJIIJJI()) {
            return;
        }
        this.l = z;
        if (z) {
            ILiveMonitorService liveMonitorService = HostProxy.getHostService().getLiveService().getLiveMonitorService();
            if (liveMonitorService != 0) {
                if (map == null) {
                    map = new LinkedHashMap();
                }
                liveMonitorService.onModuleStart("live_cloud_game", map);
                return;
            }
            return;
        }
        ILiveMonitorService liveMonitorService2 = HostProxy.getHostService().getLiveService().getLiveMonitorService();
        if (liveMonitorService2 == null) {
            return;
        }
        liveMonitorService2.onModuleStop("live_cloud_game");
    }

    public static boolean LJIIJ(Float f, Double d, Double d2) {
        if (f != null && d != null && d2 != null) {
            if (d.doubleValue() >= 0.0d && d2.doubleValue() >= 0.0d) {
                C1EWE.LIZIZ(4, "LiveMonitorHelper", "checkValid true");
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkValid, temperature = ");
            sb.append(f);
            sb.append(", cpuRate = ");
            sb.append(d);
            sb.append(", gpuUsed = ");
            sb.append(d2);
            C1EWE.LIZIZ(5, "LiveMonitorHelper", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkValid false, temperature = ");
        sb2.append(f);
        sb2.append(", cpuRate = ");
        sb2.append(d);
        sb2.append(", gpuUsed = ");
        sb2.append(d2);
        C1EWE.LIZIZ(5, "LiveMonitorHelper", StringBuilderCache.release(sb2));
        return false;
    }
}
