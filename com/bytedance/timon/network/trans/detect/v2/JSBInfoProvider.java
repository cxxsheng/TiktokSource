package com.bytedance.timon.network.trans.detect.v2;

import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.providers.DataProviderType;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import com.google.gson.Gson;

/* loaded from: classes21.dex */
public final class JSBInfoProvider implements IDataProvider {
    public static final Gson LIZ = new Gson();
    public static volatile JSBInfoProvider LIZIZ;

    public static JSBInfoProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (JSBInfoProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new JSBInfoProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String getKey() {
        return "jsb_info";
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
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (iUITrackerServiceLIZ != null) {
            return iUITrackerServiceLIZ.getJSBInfo();
        }
        return null;
    }

    @Override // com.bytedance.timonbase.v2.kit.providers.IDataProvider
    public final String LIZJ(Object obj) {
        if (!(obj instanceof JSBInfoData) || obj == null) {
            return null;
        }
        return GsonProtectorUtils.toJson(LIZ, obj);
    }
}
