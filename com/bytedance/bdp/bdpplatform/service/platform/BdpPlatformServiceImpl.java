package com.bytedance.bdp.bdpplatform.service.platform;

import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpplatform.Bdp;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class BdpPlatformServiceImpl implements BdpPlatformService {
    @Override // com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService
    public final void notifyBdpAppLifeCycleChange(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService
    public void open(String str, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) {
        Bdp.getInst().open(str, bdpStartUpParam, bdpAppStatusListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService
    public final void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        Bdp.getInst().preload(bdpAppPreloadEntity, map, bdpAppPreloadListener);
    }
}
