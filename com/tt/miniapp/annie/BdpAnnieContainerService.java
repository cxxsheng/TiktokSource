package com.tt.miniapp.annie;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpAnnieContainerService extends IBdpService {
    void sendMsgToLynxTmaCore(BdpAppContext bdpAppContext, String str, JSONObject jSONObject);
}
