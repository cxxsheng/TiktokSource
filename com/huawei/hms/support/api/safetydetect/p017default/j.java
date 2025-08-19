package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.WifiDetectResponse;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class j extends a<WifiDetectResponse> {
    public j(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public WifiDetectResponse a(String str, int i, String str2) throws s {
        try {
            WifiDetectResponse wifiDetectResponse = new WifiDetectResponse(str);
            wifiDetectResponse.setRtnCode(i);
            wifiDetectResponse.setErrorReason(str2);
            return wifiDetectResponse;
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
