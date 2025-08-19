package com.bytedance.minigame.merge.appbase.service.protocol.rank;

import com.minigame.merge.miniapp.business.rank.ResultType;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface RankListDataCallback {
    void onFail(ResultType resultType, String str);

    void onSuccess(JSONObject jSONObject);
}
