package com.bytedance.android.shopping.collect.monitor.duration;

import X.C0E5M;
import X.InterfaceC338530D8u;
import com.bytedance.android.shopping.collect.monitor.error.CollectRunCatchExtKt;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CollectYataFirstScreenDurationMonitor {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final ConcurrentHashMap<CollectYataFirstScreenPoint, Long> LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public boolean LJI;

    public static void LIZ(CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        CollectRunCatchExtKt.LIZ(collectYataFirstScreenDurationMonitor.LIZ, "CollectYataFirstScreenDurationMonitor-addPointSafely", new ALambdaS281S0300000_7(collectYataFirstScreenDurationMonitor, point, (Long) null, 23));
    }

    public CollectYataFirstScreenDurationMonitor(String str, JSONObject baseParams) throws JSONException {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        this.LIZ = str;
        this.LIZIZ = baseParams;
        C0E5M c0e5m = C0E5M.LIZ;
        String strCreate = c0e5m.create("ec_perf_duration_collect");
        this.LIZJ = strCreate;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(355));
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(strCreate);
        if (interfaceC338530D8u != null) {
            Iterator<String> itKeys = baseParams.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = this.LIZIZ.get(next);
                Intrinsics.checkNotNull(next);
                Intrinsics.checkNotNull(obj);
                interfaceC338530D8u.LIZIZ(obj, next);
            }
        }
    }
}
