package com.bytedance.bdp.serviceapi.defaults.log;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface AppCommonService extends IBdpService {
    Object appContext(String str);

    JSONObject getSettings(String str);
}
