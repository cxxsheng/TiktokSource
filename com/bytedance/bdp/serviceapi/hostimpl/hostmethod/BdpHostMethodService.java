package com.bytedance.bdp.serviceapi.hostimpl.hostmethod;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public interface BdpHostMethodService extends IBdpService {
    void callHostMethodInMainProcessAsync(String str, JSONObject jSONObject, BdpHostMethodCallback bdpHostMethodCallback);

    BdpHostMethodResult callHostMethodInMainProcessSync(String str, JSONObject jSONObject);

    boolean dispatchHostEvent(String str, String str2, JSONObject jSONObject);

    boolean dispatchHostEvent(String str, JSONObject jSONObject);

    boolean shouldCheckPermissionBeforeCallHostMethod();
}
