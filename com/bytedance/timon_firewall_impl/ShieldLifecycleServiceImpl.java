package com.bytedance.timon_firewall_impl;

import X.C1243360iLr;
import X.C1243460iM1;
import X.C1243510iM6;
import X.C1243720iMR;
import X.C1246910iRa;
import X.C1246920iRb;
import X.C1246950iRe;
import X.C1246980iRh;
import X.C1246990iRi;
import X.C1248280iTn;
import X.C617350O3e;
import X.InterfaceC1246960iRf;
import X.InterfaceC1247000iRj;
import X.InterfaceC1247010iRk;
import X.InterfaceC1248320iTr;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.apicache.ShieldCache;
import com.bytedance.timonbase.commoncache.CacheGroup;
import com.bytedance.timonbase.commoncache.TMCacheConfig;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes21.dex */
public final class ShieldLifecycleServiceImpl implements ITMLifecycleService {
    public static volatile ShieldLifecycleServiceImpl LIZIZ;
    public final double LIZ = 10.0d;

    public static ShieldLifecycleServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ShieldLifecycleServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShieldLifecycleServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "timon_shield";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.MIDDLE;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        JsonElement jsonElement;
        if (TMEnv.LIZLLL) {
            return C1243360iLr.LIZ("init.timon_shield.enable", false);
        }
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_shield");
        if (jsonObjectLIZ == null || (jsonElement = jsonObjectLIZ.get("enable")) == null) {
            return false;
        }
        return jsonElement.getAsBoolean();
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        Object objCreateFailure;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_shield");
        if (jsonObjectLIZ != null) {
            try {
                objCreateFailure = (TMCacheConfig) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, TMCacheConfig.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.timon_firewall_impl.ShieldLifecycleServiceImpl", "onConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            LIZJ((TMCacheConfig) objCreateFailure);
        }
    }

    public final void LIZJ(TMCacheConfig tMCacheConfig) {
        List<CacheGroup> cacheGroups;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (tMCacheConfig != null && (cacheGroups = tMCacheConfig.getCacheGroups()) != null) {
            for (CacheGroup cacheGroup : cacheGroups) {
                C617350O3e c617350O3e = C1246980iRh.LIZ;
                InterfaceC1247000iRj interfaceC1247000iRj = C1246980iRh.LIZIZ.get(cacheGroup.getStore());
                if (interfaceC1247000iRj == null) {
                    interfaceC1247000iRj = C1246980iRh.LIZ;
                }
                ConcurrentHashMap<String, InterfaceC1248320iTr> concurrentHashMap = C1248280iTn.LIZ;
                InterfaceC1247010iRk interfaceC1247010iRkLIZ = C1248280iTn.LIZ(cacheGroup.getStrategy(), cacheGroup.getParams());
                if (interfaceC1247010iRkLIZ != null) {
                    Map<String, InterfaceC1246960iRf<C1246920iRb>> map = C1246950iRe.LIZ;
                    InterfaceC1246960iRf<C1246920iRb> interfaceC1246960iRf = C1246950iRe.LIZ.get(cacheGroup.getFilter());
                    Iterator<T> it = cacheGroup.getApiIds().iterator();
                    while (it.hasNext()) {
                        String strValueOf = String.valueOf(((Number) it.next()).intValue());
                        AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(24);
                        boolean intercept = cacheGroup.getIntercept();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(cacheGroup.getIntercept());
                        sb.append('_');
                        sb.append(cacheGroup.getStrategy());
                        sb.append('_');
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(cacheGroup.getParams().values(), null, null, null, 0, null, null, 63, null));
                        linkedHashMap.put(strValueOf, new C1246910iRa(interfaceC1247010iRkLIZ, interfaceC1247000iRj, aFLambdaS385S0000000_27, interfaceC1246960iRf, intercept, StringBuilderCache.release(sb)));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("register ");
                    sb2.append(cacheGroup.getApiIds());
                    sb2.append(" cache group with ");
                    sb2.append(cacheGroup.getStore());
                    sb2.append("(store), ");
                    sb2.append(cacheGroup.getStrategy());
                    sb2.append("(strategy)");
                    C1243720iMR.LIZ("CacheEnv", StringBuilderCache.release(sb2));
                }
            }
        }
        ((C1246990iRi) ShieldCache.LIZIZ.getValue()).LIZ = linkedHashMap;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        Object objCreateFailure;
        InterfaceC1248320iTr interfaceC1248320iTr = new InterfaceC1248320iTr() { // from class: X.0iTl
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) {
                String strValueOf = map.get("period");
                if (strValueOf == null) {
                    strValueOf = String.valueOf(60000L);
                }
                for (int i2 = 0; i2 < strValueOf.length(); i2++) {
                    if (!Character.isDigit(strValueOf.charAt(i2))) {
                        return new C1248340iTt(60000L);
                    }
                }
                return new C1248340iTt(Long.parseLong(strValueOf));
            }
        };
        ConcurrentHashMap<String, InterfaceC1248320iTr> concurrentHashMap = C1248280iTn.LIZ;
        concurrentHashMap.put("period", interfaceC1248320iTr);
        concurrentHashMap.put("period_scene", new InterfaceC1248320iTr() { // from class: X.0iTm
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) {
                String strValueOf = map.get("period");
                if (strValueOf == null) {
                    strValueOf = String.valueOf(60000L);
                }
                for (int i2 = 0; i2 < strValueOf.length(); i2++) {
                    if (!Character.isDigit(strValueOf.charAt(i2))) {
                        return new C1248340iTt(60000L);
                    }
                }
                return new C1248340iTt(Long.parseLong(strValueOf));
            }
        });
        concurrentHashMap.put("rate_limiter", new InterfaceC1248320iTr() { // from class: X.0iTk
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) throws NumberFormatException {
                String strValueOf = map.get("rate");
                if (strValueOf == null) {
                    strValueOf = String.valueOf(this.LIZ.LIZ);
                }
                for (int i2 = 0; i2 < strValueOf.length(); i2++) {
                    if (!Character.isDigit(strValueOf.charAt(i2))) {
                        final double d = this.LIZ.LIZ;
                        return new InterfaceC1247010iRk(d) { // from class: X.0iaU
                            public final C1252470iaY LIZ;

                            /* JADX WARN: Type inference failed for: r4v0, types: [X.0iaR, X.0iaX] */
                            /* JADX WARN: Type inference failed for: r9v0, types: [X.0iaV, X.0iaW, X.0iaY] */
                            {
                                boolean z;
                                final ?? r4 = new AbstractC1252460iaX() { // from class: X.0iaR
                                    public final C1252390iaQ LIZ;

                                    @Override // X.AbstractC1252460iaX
                                    public final long LIZ() {
                                        C1252390iaQ c1252390iaQ = this.LIZ;
                                        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                        long jNanoTime = 0;
                                        if (c1252390iaQ.LIZIZ) {
                                            c1252390iaQ.LIZ.getClass();
                                            jNanoTime = 0 + (System.nanoTime() - c1252390iaQ.LIZJ);
                                        }
                                        return timeUnit.convert(jNanoTime, TimeUnit.NANOSECONDS);
                                    }

                                    {
                                        C1252390iaQ c1252390iaQ = new C1252390iaQ();
                                        if (!c1252390iaQ.LIZIZ) {
                                            c1252390iaQ.LIZIZ = true;
                                            c1252390iaQ.LIZ.getClass();
                                            c1252390iaQ.LIZJ = System.nanoTime();
                                            this.LIZ = c1252390iaQ;
                                            return;
                                        }
                                        throw new IllegalStateException("This stopwatch is already running.");
                                    }

                                    @Override // X.AbstractC1252460iaX
                                    public final void LIZIZ(long j) {
                                        if (j > 0) {
                                            boolean z2 = false;
                                            try {
                                                long nanos = TimeUnit.MICROSECONDS.toNanos(j);
                                                long jNanoTime = System.nanoTime() + nanos;
                                                while (true) {
                                                    try {
                                                        TimeUnit.NANOSECONDS.sleep(nanos);
                                                        break;
                                                    } catch (InterruptedException e) {
                                                        CatcherTrace.reportThrowable(e, "c.b.timonbase.commoncache.ratelimiter.RateLimiter$SleepingStopwatch", "sleepUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                        z2 = true;
                                                        nanos = jNanoTime - System.nanoTime();
                                                    }
                                                }
                                            } finally {
                                                if (z2) {
                                                    ThreadMethodProxy.currentThread().interrupt();
                                                }
                                            }
                                        }
                                    }
                                };
                                ?? r9 = new AbstractC1252450iaW(r4) { // from class: X.0iaY
                                };
                                if (d > 0.0d && !Double.isNaN(d)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    synchronized (r9.LIZ()) {
                                        r9.LIZIZ(r4.LIZ());
                                        r9.LJ = TimeUnit.SECONDS.toMicros(1L) / d;
                                        double d2 = r9.LIZLLL;
                                        double d3 = 1.0d * d;
                                        r9.LIZLLL = d3;
                                        if (d2 != Double.POSITIVE_INFINITY) {
                                            r9.LIZJ = d2 != 0.0d ? (r9.LIZJ * d3) / d2 : 0.0d;
                                        } else {
                                            r9.LIZJ = d3;
                                        }
                                    }
                                    this.LIZ = r9;
                                    return;
                                }
                                throw new IllegalArgumentException("rate must be positive");
                            }

                            @Override // X.InterfaceC1247010iRk
                            public final boolean LIZ(InterfaceC1247000iRj interfaceC1247000iRj, String str2) {
                                boolean z;
                                boolean z2;
                                C1252470iaY c1252470iaY = this.LIZ;
                                c1252470iaY.getClass();
                                long jMax = Math.max(TimeUnit.MICROSECONDS.toMicros(0L), 0L);
                                synchronized (c1252470iaY.LIZ()) {
                                    long jLIZ = c1252470iaY.LIZ.LIZ();
                                    if (c1252470iaY.LJFF - jMax <= jLIZ) {
                                        c1252470iaY.LIZIZ(jLIZ);
                                        long j = c1252470iaY.LJFF;
                                        double d2 = 1;
                                        double dMin = Math.min(d2, c1252470iaY.LIZJ);
                                        double d3 = c1252470iaY.LIZJ;
                                        long j2 = ((long) ((d2 - dMin) * c1252470iaY.LJ)) + 0;
                                        long j3 = c1252470iaY.LJFF;
                                        long j4 = j3 + j2;
                                        if ((j2 ^ j3) < 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if ((j3 ^ j4) >= 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (!(z | z2)) {
                                            j4 = ((j4 >>> 63) ^ 1) + Long.MAX_VALUE;
                                        }
                                        c1252470iaY.LJFF = j4;
                                        c1252470iaY.LIZJ = d3 - dMin;
                                        c1252470iaY.LIZ.LIZIZ(Math.max(j - jLIZ, 0L));
                                        if (TMEnv.LIZ) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str2);
                                            sb.append(" 拿到令牌");
                                            C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb));
                                        }
                                        return true;
                                    }
                                    boolean z3 = !interfaceC1247000iRj.LIZ(str2);
                                    if (TMEnv.LIZ) {
                                        if (z3) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(str2);
                                            sb2.append(" 没拿到令牌且没有拿到缓存");
                                            C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb2));
                                            return z3;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(str2);
                                        sb3.append(" 没拿到令牌且拿到缓存");
                                        C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb3));
                                        return z3;
                                    }
                                    return z3;
                                }
                            }
                        };
                    }
                }
                final double d2 = Double.parseDouble(strValueOf);
                return new InterfaceC1247010iRk(d2) { // from class: X.0iaU
                    public final C1252470iaY LIZ;

                    /* JADX WARN: Type inference failed for: r4v0, types: [X.0iaR, X.0iaX] */
                    /* JADX WARN: Type inference failed for: r9v0, types: [X.0iaV, X.0iaW, X.0iaY] */
                    {
                        boolean z;
                        final C1252400iaR r4 = new AbstractC1252460iaX() { // from class: X.0iaR
                            public final C1252390iaQ LIZ;

                            @Override // X.AbstractC1252460iaX
                            public final long LIZ() {
                                C1252390iaQ c1252390iaQ = this.LIZ;
                                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                long jNanoTime = 0;
                                if (c1252390iaQ.LIZIZ) {
                                    c1252390iaQ.LIZ.getClass();
                                    jNanoTime = 0 + (System.nanoTime() - c1252390iaQ.LIZJ);
                                }
                                return timeUnit.convert(jNanoTime, TimeUnit.NANOSECONDS);
                            }

                            {
                                C1252390iaQ c1252390iaQ = new C1252390iaQ();
                                if (!c1252390iaQ.LIZIZ) {
                                    c1252390iaQ.LIZIZ = true;
                                    c1252390iaQ.LIZ.getClass();
                                    c1252390iaQ.LIZJ = System.nanoTime();
                                    this.LIZ = c1252390iaQ;
                                    return;
                                }
                                throw new IllegalStateException("This stopwatch is already running.");
                            }

                            @Override // X.AbstractC1252460iaX
                            public final void LIZIZ(long j) {
                                if (j > 0) {
                                    boolean z2 = false;
                                    try {
                                        long nanos = TimeUnit.MICROSECONDS.toNanos(j);
                                        long jNanoTime = System.nanoTime() + nanos;
                                        while (true) {
                                            try {
                                                TimeUnit.NANOSECONDS.sleep(nanos);
                                                break;
                                            } catch (InterruptedException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.timonbase.commoncache.ratelimiter.RateLimiter$SleepingStopwatch", "sleepUninterruptibly", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                z2 = true;
                                                nanos = jNanoTime - System.nanoTime();
                                            }
                                        }
                                    } finally {
                                        if (z2) {
                                            ThreadMethodProxy.currentThread().interrupt();
                                        }
                                    }
                                }
                            }
                        };
                        ?? r9 = new AbstractC1252450iaW(r4) { // from class: X.0iaY
                        };
                        if (d2 > 0.0d && !Double.isNaN(d2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            synchronized (r9.LIZ()) {
                                r9.LIZIZ(r4.LIZ());
                                r9.LJ = TimeUnit.SECONDS.toMicros(1L) / d2;
                                double d22 = r9.LIZLLL;
                                double d3 = 1.0d * d2;
                                r9.LIZLLL = d3;
                                if (d22 != Double.POSITIVE_INFINITY) {
                                    r9.LIZJ = d22 != 0.0d ? (r9.LIZJ * d3) / d22 : 0.0d;
                                } else {
                                    r9.LIZJ = d3;
                                }
                            }
                            this.LIZ = r9;
                            return;
                        }
                        throw new IllegalArgumentException("rate must be positive");
                    }

                    @Override // X.InterfaceC1247010iRk
                    public final boolean LIZ(InterfaceC1247000iRj interfaceC1247000iRj, String str2) {
                        boolean z;
                        boolean z2;
                        C1252470iaY c1252470iaY = this.LIZ;
                        c1252470iaY.getClass();
                        long jMax = Math.max(TimeUnit.MICROSECONDS.toMicros(0L), 0L);
                        synchronized (c1252470iaY.LIZ()) {
                            long jLIZ = c1252470iaY.LIZ.LIZ();
                            if (c1252470iaY.LJFF - jMax <= jLIZ) {
                                c1252470iaY.LIZIZ(jLIZ);
                                long j = c1252470iaY.LJFF;
                                double d22 = 1;
                                double dMin = Math.min(d22, c1252470iaY.LIZJ);
                                double d3 = c1252470iaY.LIZJ;
                                long j2 = ((long) ((d22 - dMin) * c1252470iaY.LJ)) + 0;
                                long j3 = c1252470iaY.LJFF;
                                long j4 = j3 + j2;
                                if ((j2 ^ j3) < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if ((j3 ^ j4) >= 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!(z | z2)) {
                                    j4 = ((j4 >>> 63) ^ 1) + Long.MAX_VALUE;
                                }
                                c1252470iaY.LJFF = j4;
                                c1252470iaY.LIZJ = d3 - dMin;
                                c1252470iaY.LIZ.LIZIZ(Math.max(j - jLIZ, 0L));
                                if (TMEnv.LIZ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(" 拿到令牌");
                                    C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb));
                                }
                                return true;
                            }
                            boolean z3 = !interfaceC1247000iRj.LIZ(str2);
                            if (TMEnv.LIZ) {
                                if (z3) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(" 没拿到令牌且没有拿到缓存");
                                    C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb2));
                                    return z3;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(str2);
                                sb3.append(" 没拿到令牌且拿到缓存");
                                C1243720iMR.LIZ("RateLimiterCacheStrategy", StringBuilderCache.release(sb3));
                                return z3;
                            }
                            return z3;
                        }
                    }
                };
            }
        });
        concurrentHashMap.put("persist", new InterfaceC1248320iTr() { // from class: X.0iTq
            @Override // X.InterfaceC1248320iTr
            public final InterfaceC1247010iRk LIZ(Map<String, String> map) {
                return new C1248350iTu();
            }
        });
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_shield");
        if (jsonObjectLIZ != null) {
            try {
                objCreateFailure = (TMCacheConfig) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, TMCacheConfig.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.timon_firewall_impl.ShieldLifecycleServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            LIZJ((TMCacheConfig) objCreateFailure);
        }
    }
}
