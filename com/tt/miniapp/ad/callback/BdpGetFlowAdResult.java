package com.tt.miniapp.ad.callback;

import com.tt.miniapp.ad.model.AbsFlowAdResult;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface BdpGetFlowAdResult {
    void onEvent(String str, JSONObject jSONObject);

    void onFail(Integer num, String str);

    void onSuccess(AbsFlowAdResult absFlowAdResult);
}
