package com.ss.android.cert.manager.api;

import android.app.Activity;
import android.content.Context;
import com.ss.android.cert.manager.ablity.IEventParamsInterceptor;
import com.ss.android.cert.manager.ablity.IRequestExtraInterceptor;
import com.ss.android.cert.manager.callback.CertResultCallback;
import java.util.Map;

/* loaded from: classes43.dex */
public interface IBytedCert extends IPlugin {
    IEventParamsInterceptor getEventParamsInterceptor();

    IRequestExtraInterceptor getExtraInterceptor();

    void init(Context context);

    void startCertFlow(Activity activity, Map<String, String> map, CertResultCallback certResultCallback);

    void startFaceLiveness(Activity activity, Map<String, String> map, CertResultCallback certResultCallback);
}
