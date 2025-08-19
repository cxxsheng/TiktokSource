package com.bytedance.bdp.bdpplatform.service.saas;

import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpSaasServiceDefaultImpl implements BdpSaasService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService
    public boolean isSaas() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService
    public JSONObject getNetworkCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new JSONObject();
    }
}
