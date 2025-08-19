package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.MaliciousAppsListResp;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class h extends a<MaliciousAppsListResp> {
    public h(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaliciousAppsListResp a(String str, int i, String str2) throws s {
        try {
            MaliciousAppsListResp maliciousAppsListResp = new MaliciousAppsListResp(str);
            maliciousAppsListResp.setRtnCode(i);
            maliciousAppsListResp.setErrorReason(str2);
            return maliciousAppsListResp;
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
