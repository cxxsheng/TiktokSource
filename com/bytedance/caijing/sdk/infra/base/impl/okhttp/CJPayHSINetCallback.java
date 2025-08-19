package com.bytedance.caijing.sdk.infra.base.impl.okhttp;

import com.GlobalProxyLancet;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes43.dex */
public abstract class CJPayHSINetCallback implements Callback {
    public abstract void LIZ();

    public abstract void LIZIZ(String str, Response response);

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(iOException);
        Request request = call.request();
        if (request != null) {
            boolean z = request.tag() instanceof CJPayHSINetRequest;
        }
        LIZ();
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        String strString = response.body().string();
        Request request = response.request();
        if (request != null) {
            boolean z = request.tag() instanceof CJPayHSINetRequest;
        }
        LIZIZ(strString, response);
    }
}
