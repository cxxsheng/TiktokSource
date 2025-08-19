package com.ss.android.ugc.aweme.search.ecommerce.api;

import com.bytedance.android.bcm.api.model.BcmParams;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface SearchBcmService {
    void LIZ(String str, JSONObject jSONObject);

    void appendStandardBcmParams(BcmParams bcmParams, String str);

    void appendStandardBcmParams(BcmParams bcmParams, JSONObject jSONObject);
}
