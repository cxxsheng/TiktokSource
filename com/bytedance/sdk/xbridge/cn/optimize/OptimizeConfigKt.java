package com.bytedance.sdk.xbridge.cn.optimize;

import X.C1520830pZO;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class OptimizeConfigKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(97));

    public static final IDLXBridgeMethod.XBridgeThreadType LIZ(List<C1520830pZO> list, BaseBridgeCall<?> call) {
        boolean z;
        Intrinsics.checkNotNullParameter(call, "call");
        if (list != null) {
            for (C1520830pZO c1520830pZO : list) {
                HashSet<String> hashSet = c1520830pZO.LIZ;
                if (hashSet != null) {
                    Iterator<String> it = hashSet.iterator();
                    while (true) {
                        z = true;
                        while (it.hasNext()) {
                            String next = it.next();
                            if (!Intrinsics.areEqual(next, "bdx_thread_opt_all_schema")) {
                                if (!StringsKt__StringsKt.contains$default((CharSequence) call.LIZLLL(), (CharSequence) next, false, 2, (Object) null)) {
                                    z = false;
                                }
                            }
                        }
                    }
                    if (!z) {
                    }
                }
                HashSet<String> hashSet2 = c1520830pZO.LIZIZ;
                if (hashSet2 != null && hashSet2.contains(call.getMethodName())) {
                    return IDLXBridgeMethod.XBridgeThreadType.SYNC_THREAD;
                }
                HashSet<String> hashSet3 = c1520830pZO.LIZJ;
                if (hashSet3 != null && hashSet3.contains(call.getMethodName())) {
                    return IDLXBridgeMethod.XBridgeThreadType.ASYNC_THREAD;
                }
                HashSet<String> hashSet4 = c1520830pZO.LIZLLL;
                if (hashSet4 != null && hashSet4.contains(call.getMethodName())) {
                    return IDLXBridgeMethod.XBridgeThreadType.MAIN_THREAD;
                }
                HashSet<String> hashSet5 = c1520830pZO.LJ;
                if (hashSet5 != null && hashSet5.contains(call.getMethodName())) {
                    return IDLXBridgeMethod.XBridgeThreadType.MAIN_THREAD_OPT;
                }
            }
        }
        return null;
    }
}
