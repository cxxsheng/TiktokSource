package com.bytedance.android.livesdkapi.strategy;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class StrategyConvertHelper {
    public static final Map<String, String> LIZ;
    public static final ConcurrentHashMap<Integer, Object> LIZIZ;

    static {
        new StrategyConvertHelper();
        LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("no_strategy", ProfileManager.VERSION));
        LIZIZ = new ConcurrentHashMap<>();
    }

    @JvmStatic
    public static final <T> T getObjectStrategyValue(String faName, T t2, boolean z, boolean z2) {
        Map<String, String> map;
        LiveData<T> factor;
        Intrinsics.checkNotNullParameter(faName, "faName");
        try {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService == null || (factor = iStrategyService.getFactor(faName, (String) LIZ, z, z2)) == null || (map = (Map) factor.getValue()) == null) {
                map = LIZ;
            }
            if (!Intrinsics.areEqual(map, LIZ) && t2 != null && map.hashCode() != 0) {
                ConcurrentHashMap<Integer, Object> concurrentHashMap = LIZIZ;
                if (concurrentHashMap.containsKey(Integer.valueOf(map.hashCode()))) {
                    return (T) concurrentHashMap.get(Integer.valueOf(map.hashCode()));
                }
                new Gson().toJson(map.toString());
                GsonHelper.get().fromJson(map.toString(), (Class) t2.getClass());
                T t3 = (T) GsonHelper.get().fromJson(map.toString(), (Class) t2.getClass());
                concurrentHashMap.put(Integer.valueOf(map.hashCode()), t3);
                return t3;
            }
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.str.str23", "gobstr3va", "java/lang/Exception", ProfileManager.VERSION);
            return t2;
        }
    }
}
