package com.bytedance.bdp.appbase.strategy;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface TaskResultCallback {
    void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo);
}
