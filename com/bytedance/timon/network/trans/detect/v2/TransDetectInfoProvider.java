package com.bytedance.timon.network.trans.detect.v2;

import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes21.dex */
public final class TransDetectInfoProvider implements IDataProvider {
    public static volatile TransDetectInfoProvider LIZ;

    public static TransDetectInfoProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (TransDetectInfoProvider.class) {
                if (LIZ == null) {
                    LIZ = new TransDetectInfoProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        return null;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "trans_detect_info";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        return new TransDetectInputItems(interfaceC1242780iKv.getHost(), interfaceC1242780iKv.getPath(), TMContentDetectionItemType.NETWORKREQUEST, interfaceC1242780iKv.getQueries(), interfaceC1242780iKv.getRequestHeaders(), interfaceC1242780iKv.LIZJ(), null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source", interfaceC1242780iKv.source())), 64);
    }
}
