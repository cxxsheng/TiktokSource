package com.bytedance.bdp.serviceapi.hostimpl.saas;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpSaasService extends IBdpService {
    JSONObject getNetworkCommonParams(String str);

    boolean isSaas();
}
