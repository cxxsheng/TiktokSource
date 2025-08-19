package com.bytedance.bdp.serviceapi.defaults.platform.internal;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface AMglInvCallerService extends IBdpService {
    BdpHostMethodResult callHostMethodInMainProc(String str, JSONObject jSONObject);

    void callHostMethodInMainProc(String str, JSONObject jSONObject, BdpHostMethodCallback bdpHostMethodCallback);

    void dispatchHostEvent(String str, JSONObject jSONObject);

    String getDeviceId();

    String getInstallId();

    JSONObject getSettings(String str);
}
