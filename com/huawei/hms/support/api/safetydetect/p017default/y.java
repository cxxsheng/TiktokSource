package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.SysIntegrityResp;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class y extends a<SysIntegrityResp> {
    public y(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SysIntegrityResp a(String str, int i, String str2) throws s {
        try {
            SysIntegrityResp sysIntegrityResp = new SysIntegrityResp(str);
            sysIntegrityResp.setRtnCode(i);
            sysIntegrityResp.setErrorReason(str2);
            return sysIntegrityResp;
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
