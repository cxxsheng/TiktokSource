package com.ss.ugc.android.cachalot.common.monitor.event;

import com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class BaseMonitorEvent<T extends BaseMonitorEvent<T>> {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final CachalotContext LIZLLL;
    public Map<String, Object> LJ;
    public final String LJFF;
    public final Lazy LJI;

    public Map<String, Object> LIZIZ() {
        return new LinkedHashMap();
    }

    public Map<String, Object> LIZJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("log_pb", this.LJFF);
        return linkedHashMap;
    }

    public Map<String, Object> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.APP_ID, Integer.valueOf(this.LIZJ));
        linkedHashMap.put("os", "Android");
        linkedHashMap.put("business_id", this.LIZIZ);
        return linkedHashMap;
    }

    public BaseMonitorEvent(String serviceName, String businessId, int i, CachalotContext cachalotContext) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = serviceName;
        this.LIZIZ = businessId;
        this.LIZJ = i;
        this.LIZLLL = cachalotContext;
        this.LJFF = "";
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(646));
    }
}
