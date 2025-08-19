package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.plugin;

import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface ILigoEventProcessPlugin {
    String getRuleName();

    void onEventReceived(String str, JSONObject jSONObject);
}
