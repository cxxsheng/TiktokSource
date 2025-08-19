package com.ss.android.ugc.aweme.cert_api;

import X.C0UM7;
import X.InterfaceC807610VfQ;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface CertService {
    public static final Companion Companion = Companion.LIZ;

    boolean LIZ(String str);

    void LIZIZ(Context context, String str, String str2, HashMap map, IAwemeCert.ICertResultCallbackProxy iCertResultCallbackProxy);

    void LIZJ(Activity activity, HashMap<String, String> map, IAwemeCert.H5CallbackProxy h5CallbackProxy, IAwemeCert.IWebEventCallbackProxy iWebEventCallbackProxy, boolean z);

    void LIZLLL(Context context, IAwemeCert.FaceLivenessParams faceLivenessParams, IAwemeCert.FaceLiveProxyCallback faceLiveProxyCallback, C0UM7 c0um7);

    void LJ(Context context, String str, String str2, HashMap<String, String> map, boolean z, IAwemeCert.FaceLiveProxyCallback faceLiveProxyCallback);

    void LJFF(Activity activity, HashMap<String, String> map, IAwemeCert.H5CallbackProxy h5CallbackProxy, IAwemeCert.IWebEventCallbackProxy iWebEventCallbackProxy);

    void LJI(Context context, String str, InterfaceC807610VfQ<Boolean> interfaceC807610VfQ);

    String getBytedCertVersionCode();

    void startBytedCertFlow(Context context, HashMap<String, String> map, IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy);

    void tryInit();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final CertService get() {
            CertService certServiceLJII = CertServiceImpl.LJII();
            Intrinsics.checkNotNullExpressionValue(certServiceLJII, "getService(...)");
            return certServiceLJII;
        }
    }
}
