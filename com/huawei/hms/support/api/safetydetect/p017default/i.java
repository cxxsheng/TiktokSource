package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import com.huawei.hms.support.api.entity.safetydetect.RiskTokenResponse;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class i extends a<RiskTokenResponse> {
    public final Context c;

    public i(Context context, String str, String str2, boolean z) {
        super(context, str, str2, z);
        this.c = context;
    }

    @Override // com.huawei.hms.support.api.safetydetect.p017default.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RiskTokenResponse a(String str, int i, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, s, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        try {
            RiskTokenResponse riskTokenResponse = new RiskTokenResponse(str);
            q.a(this.c, str);
            return riskTokenResponse;
        } catch (JSONException e) {
            throw new s(e.getLocalizedMessage());
        }
    }
}
