package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.UrlCheckResponse;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class a0 extends a<UrlCheckResponse> {
    public a0(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UrlCheckResponse a(String str, int i, String str2) throws s {
        try {
            return new UrlCheckResponse(str);
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
