package com.bytedance.caijing.sdk.infra.base.api.pitaya;

import org.json.JSONObject;

/* loaded from: classes47.dex */
public interface PitayaCallBack {
    JSONObject getSettings(String str);

    void onResult(boolean z, String str);
}
