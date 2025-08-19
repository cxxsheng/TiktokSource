package com.bytedance.pitaya.api.mutilinstance;

import com.bytedance.pitaya.api.CoreProvider;
import com.bytedance.pitaya.api.IPitayaCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DelegateCoreProvider implements CoreProvider {
    public static final DelegateCoreProvider INSTANCE = new DelegateCoreProvider();
    public static final Map<String, IPitayaCore> cores = new LinkedHashMap();
    public static CoreProvider realProvider;

    public final CoreProvider getRealProvider() {
        return realProvider;
    }

    @Override // com.bytedance.pitaya.api.CoreProvider
    public IPitayaCore getCore(String aid) {
        IPitayaCore delegateCore;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Map<String, IPitayaCore> map = cores;
        synchronized (map) {
            delegateCore = map.get(aid);
            if (delegateCore == null) {
                CoreProvider coreProvider = realProvider;
                if (coreProvider == null || (delegateCore = coreProvider.getCore(aid)) == null) {
                    delegateCore = new DelegateCore(aid);
                }
                map.put(aid, delegateCore);
            }
        }
        return delegateCore;
    }

    public final void setRealProvider(CoreProvider coreProvider) {
        IPitayaCore core;
        Map<String, IPitayaCore> map = cores;
        synchronized (map) {
            if (coreProvider != null) {
                if (realProvider == null) {
                    realProvider = coreProvider;
                    for (Map.Entry<String, IPitayaCore> entry : map.entrySet()) {
                        if (entry.getValue() instanceof DelegateCore) {
                            IPitayaCore value = entry.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.pitaya.api.mutilinstance.DelegateCore");
                            DelegateCore delegateCore = (DelegateCore) value;
                            CoreProvider coreProvider2 = realProvider;
                            if (coreProvider2 != null) {
                                core = coreProvider2.getCore(entry.getKey());
                            } else {
                                core = null;
                            }
                            delegateCore.setRealCore$pitayacore_release(core);
                        }
                    }
                }
            }
        }
    }
}
