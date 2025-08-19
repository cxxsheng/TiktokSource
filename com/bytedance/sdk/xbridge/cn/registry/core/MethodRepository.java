package com.bytedance.sdk.xbridge.cn.registry.core;

import X.C1507960pEd;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.utils.ThreadPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class MethodRepository {
    public final int LIZ;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, IDLXBridgeMethod>> LIZIZ = new ConcurrentHashMap<>();

    public MethodRepository(int i) {
        this.LIZ = i;
    }

    public final IDLXBridgeMethod get(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        ConcurrentHashMap<String, IDLXBridgeMethod> concurrentHashMap = this.LIZIZ.get(bizId);
        if (concurrentHashMap != null && concurrentHashMap.containsKey(methodName)) {
            return concurrentHashMap.get(methodName);
        }
        return null;
    }

    public final void put(String bizId, IDLXBridgeMethod method) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(method, "method");
        String name = method.getName();
        ConcurrentHashMap<String, IDLXBridgeMethod> concurrentHashMap = this.LIZIZ.get(bizId);
        if (concurrentHashMap != null && concurrentHashMap.containsKey(name)) {
            return;
        }
        if (!method.getCompatibility().getValue()) {
            final Class<?> clazz = method.getClass();
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            if (!C1507960pEd.LIZ.contains(clazz)) {
                ThreadPool.LIZIZ(new Runnable() { // from class: X.0pBL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Class<? extends IDLXBridgeMethod> clazz2 = clazz;
                        ConcurrentHashMap<Class<? extends IDLXBridgeMethod>, C1506130pBg> concurrentHashMap2 = C1507960pEd.LIZ;
                        if (concurrentHashMap2.contains(clazz2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(clazz2.getName());
                            sb.append(" already cached");
                            XBridge.LIZ(StringBuilderCache.release(sb));
                            return;
                        }
                        Class clsLIZ = C1507960pEd.LIZ(clazz2, XBridgeParamModel.class);
                        if (clsLIZ == null && (clsLIZ = C1505900pBJ.LIZJ(clazz2)) == null) {
                            return;
                        }
                        Class clsLIZ2 = C1507960pEd.LIZ(clazz2, XBridgeResultModel.class);
                        if (clsLIZ2 == null) {
                            Intrinsics.checkNotNullParameter(clazz2, "clazz");
                            clsLIZ2 = C1505900pBJ.LIZIZ(clazz2, XBridgeResultModel.class);
                            if (clsLIZ2 == null) {
                                return;
                            }
                        }
                        HashMap map = new HashMap();
                        C1506130pBg c1506130pBg = new C1506130pBg(clsLIZ, clsLIZ2, C1507960pEd.LIZIZ(clsLIZ, map), C1507960pEd.LIZIZ(clsLIZ2, map), map);
                        concurrentHashMap2.put(clazz2, c1506130pBg);
                        C1507960pEd.LIZIZ.put(c1506130pBg.LIZIZ, clazz2);
                    }
                });
            }
        }
        if (concurrentHashMap == null) {
            this.LIZIZ.put(bizId, new ConcurrentHashMap<>(this.LIZ));
        }
        ConcurrentHashMap<String, IDLXBridgeMethod> concurrentHashMap2 = this.LIZIZ.get(bizId);
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put(name, method);
        }
    }
}
