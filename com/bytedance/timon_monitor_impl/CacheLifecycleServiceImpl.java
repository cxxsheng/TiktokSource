package com.bytedance.timon_monitor_impl;

import X.C1243360iLr;
import X.C1243460iM1;
import X.C1243510iM6;
import X.C1243720iMR;
import X.C1246910iRa;
import X.C1246920iRb;
import X.C1246950iRe;
import X.C1246970iRg;
import X.C1246980iRh;
import X.C1248280iTn;
import X.C617350O3e;
import X.C833450Wg0;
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
import com.bytedance.timonbase.commoncache.CacheGroup;
import com.bytedance.timonbase.commoncache.TMCacheConfig;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes21.dex */
public final class CacheLifecycleServiceImpl implements ITMLifecycleService {
    public static volatile CacheLifecycleServiceImpl LIZ;

    public static CacheLifecycleServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CacheLifecycleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CacheLifecycleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "timon_cache";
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
        if (TMEnv.LIZLLL) {
            return C1243360iLr.LIZ("init.timon_cache.enable", true);
        }
        return C833450Wg0.LIZ(this);
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
        Object objCreateFailure;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_cache");
        if (jsonObjectLIZ != null) {
            try {
                objCreateFailure = (TMCacheConfig) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, TMCacheConfig.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.CacheLifecycleServiceImpl", "onConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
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
                        linkedHashMap.put(String.valueOf(((Number) it.next()).intValue()), new C1246910iRa(interfaceC1247010iRkLIZ, interfaceC1247000iRj, AFLambdaS385S0000000_27.get$arr$(25), interfaceC1246960iRf, cacheGroup.getIntercept(), ""));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register ");
                    sb.append(cacheGroup.getApiIds());
                    sb.append(" cache group with ");
                    sb.append(cacheGroup.getStore());
                    sb.append("(store), ");
                    sb.append(cacheGroup.getStrategy());
                    sb.append("(strategy)");
                    C1243720iMR.LIZ("CacheEnv", StringBuilderCache.release(sb));
                }
            }
        }
        C1246970iRg.LIZIZ.LIZ = linkedHashMap;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6) {
        Object objCreateFailure;
        JsonObject jsonObjectLIZ = C1243460iM1.LIZ("timon_cache");
        if (jsonObjectLIZ != null) {
            try {
                objCreateFailure = (TMCacheConfig) TMInjection.LIZ().fromJson((JsonElement) jsonObjectLIZ, TMCacheConfig.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.CacheLifecycleServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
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
