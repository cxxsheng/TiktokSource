package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.VerifyAppsCheckEnabledResp;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class f0 extends a<VerifyAppsCheckEnabledResp> {
    public f0(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public VerifyAppsCheckEnabledResp a(String str, int i, String str2) throws s {
        try {
            VerifyAppsCheckEnabledResp verifyAppsCheckEnabledResp = new VerifyAppsCheckEnabledResp(str);
            verifyAppsCheckEnabledResp.setRtnCode(i);
            verifyAppsCheckEnabledResp.setErrorReason(str2);
            return verifyAppsCheckEnabledResp;
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
