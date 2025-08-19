package com.bytedance.sdk.xbridge.cn.protocol;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.MethodRepository;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StatefulMethodRepository extends MethodRepository {
    public StatefulMethodRepository() {
        super(50);
    }

    public final void release() {
        ConcurrentHashMap<String, ConcurrentHashMap<String, IDLXBridgeMethod>> concurrentHashMap = this.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            Iterator<Map.Entry<String, ConcurrentHashMap<String, IDLXBridgeMethod>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                for (Map.Entry<String, IDLXBridgeMethod> entry : it.next().getValue().entrySet()) {
                    if (entry.getValue() instanceof StatefulMethod) {
                        IDLXBridgeMethod value = entry.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod");
                        ((StatefulMethod) value).release();
                    }
                }
            }
        }
        this.LIZIZ.clear();
    }
}
