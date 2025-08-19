package com.bytedance.sdk.account.monitor;

import X.C14W1;
import com.bytedance.news.common.service.manager.IService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IAccountSdkMonitorService extends IService, C14W1 {
    Map<String, Object> getMonitorCommonParams(String str);

    Map<String, Object> getOverrideCommonParams(String str);

    boolean isDebug();

    /* synthetic */ boolean onEvent(String str, JSONObject jSONObject);
}
