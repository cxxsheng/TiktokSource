package com.bytedance.timonbase.v2.kit.providers;

import X.C1242550iKY;
import com.bytedance.timonbase.v2.kit.HookType;

/* loaded from: classes21.dex */
public final class DataFlowSceneProvider<T> implements IDataProvider<T> {
    public static volatile DataFlowSceneProvider LIZ;

    public static DataFlowSceneProvider LIZLLL() {
        if (LIZ == null) {
            synchronized (DataFlowSceneProvider.class) {
                if (LIZ == null) {
                    LIZ = new DataFlowSceneProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final Object LIZIZ(C1242550iKY<T> c1242550iKY) {
        return "im,xxcard";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "data_flow_scene";
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final HookType LIZ() {
        return HookType.ALL;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final DataProviderType type() {
        return DataProviderType.LAZY_REPORT;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        if (!(obj instanceof String)) {
            obj = null;
        }
        return (String) obj;
    }
}
