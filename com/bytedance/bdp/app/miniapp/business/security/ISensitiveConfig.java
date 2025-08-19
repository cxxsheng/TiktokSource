package com.bytedance.bdp.app.miniapp.business.security;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface ISensitiveConfig {
    String getConfigUserId();

    JSONObject toJSONObject();
}
