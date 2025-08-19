package com.bytedance.timon.network.trans.detect.v2;

import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes21.dex */
public final class NetworkLogIdProvider implements IDataProvider {
    public static volatile NetworkLogIdProvider LIZ;

    public static NetworkLogIdProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkLogIdProvider.class) {
                if (LIZ == null) {
                    LIZ = new NetworkLogIdProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "network_logid";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY_REPORT;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        return String.valueOf(obj);
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        interfaceC1242780iKv.LJ();
        Object extra = interfaceC1242780iKv.getExtra("x-logid");
        Object objFirstOrNull = null;
        if (!(extra instanceof List)) {
            extra = null;
        }
        List list = (List) extra;
        if (list != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
        }
        return String.valueOf(objFirstOrNull);
    }
}
