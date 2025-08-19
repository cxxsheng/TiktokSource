package com.bytedance.bdp.serviceapi.defaults.platform;

import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpPlatformService extends IBdpService {
    void notifyBdpAppLifeCycleChange(String str, JSONObject jSONObject);

    void open(String str, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener);

    void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener);
}
