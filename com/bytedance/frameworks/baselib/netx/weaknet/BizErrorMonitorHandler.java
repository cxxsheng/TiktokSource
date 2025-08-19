package com.bytedance.frameworks.baselib.netx.weaknet;

import X.C1142780fjd;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1142790fje;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.retrofit2.RetrofitMetrics;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BizErrorMonitorHandler implements InterfaceC1115790f26 {
    public static final BizErrorMonitorHandler LIZIZ = new BizErrorMonitorHandler();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(81));

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Class<?> cls;
        Class cls2;
        Map<String, Object> map;
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Lazy lazy = LIZ;
        boolean z = true;
        boolean z2 = !((ConcurrentHashMap) lazy.getValue()).isEmpty();
        int i = response.LIZIZ;
        if (i < 200 || i >= 300) {
            z = false;
        }
        if (z2 & z) {
            Iterator it = ((ConcurrentHashMap) lazy.getValue()).keySet().iterator();
            do {
                cls = null;
                if (it.hasNext()) {
                    cls2 = (Class) it.next();
                    T t2 = response.LJI;
                    if (t2 != 0) {
                        cls = t2.getClass();
                    }
                } else {
                    return;
                }
            } while (!cls2.isAssignableFrom(cls));
            InterfaceC1142790fje interfaceC1142790fje = (InterfaceC1142790fje) ((ConcurrentHashMap) LIZ.getValue()).get(cls2);
            if (interfaceC1142790fje != null) {
                C1142780fjd c1142780fjdLIZ = interfaceC1142790fje.LIZ(response.LJI);
                RetrofitMetrics retrofitMetrics = chain.LIZIZ;
                if (retrofitMetrics != null && (map2 = retrofitMetrics.bizExtraInfo) != null) {
                    map2.put("biz_resp_code", Integer.valueOf(c1142780fjdLIZ.LIZ));
                }
                RetrofitMetrics retrofitMetrics2 = chain.LIZIZ;
                if (retrofitMetrics2 != null && (map = retrofitMetrics2.bizExtraInfo) != null) {
                    map.put("biz_resp_msg", c1142780fjdLIZ.LIZIZ);
                }
            }
        }
    }
}
