package com.bytedance.bdp.bdpbase.core;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpBaseHostSettingsService extends IBdpService {
    boolean closeOpt();

    JSONObject getSettingJson(String str);
}
