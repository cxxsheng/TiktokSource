package com.bytedance.ttnet;

import X.C1A4M;
import X.C1A4P;
import X.C1A4R;
import X.C2177601A4d;
import X.InterfaceC1292740jdV;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.tnc.TNCManager;

/* loaded from: classes41.dex */
public class HttpClient {
    public static volatile boolean sCronetBootSucceed;
    public static String sCronetExceptionMessage;
    public static volatile C1A4R sHttpClientConfig;
    public static boolean sIsCronetException;
    public static final C1A4M OK3_IMPL = new C1A4M();
    public static final C1A4P CRONET_IMPL = new C1A4M() { // from class: X.1A4P
        @Override // X.C1A4M
        public final InterfaceC1292740jdV LIZ() {
            C1A5E c1a5eLIZIZ = C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext());
            if (C1A4Q.LIZJ == null) {
                synchronized (C1A4Q.class) {
                    if (C1A4Q.LIZJ == null) {
                        C1A4Q.LIZJ = new C1A4Q(c1a5eLIZIZ);
                    }
                }
            }
            return C1A4Q.LIZJ;
        }
    };

    public static String getCronetExceptionMessage() {
        return sCronetExceptionMessage;
    }

    public static boolean isCronetClientEnable() {
        if (sHttpClientConfig != null && SsOkHttp3Client.LIZIZ == 9) {
            Logger.debug();
            SsOkHttp3Client.LIZIZ = -1;
        }
        if (sHttpClientConfig == null && !C2177601A4d.LJFF.get()) {
            Logger.debug();
            TNCManager.getInstance().LJII();
            SsOkHttp3Client.LIZIZ = 9;
            return false;
        }
        if (sHttpClientConfig != null && !sHttpClientConfig.LJ()) {
            return false;
        }
        if (sIsCronetException && !sCronetBootSucceed) {
            SsOkHttp3Client.LIZIZ = 7;
            SsOkHttp3Client.LIZJ = sCronetExceptionMessage;
            return false;
        }
        return true;
    }

    public static void setCronetBootSucceed(boolean z) {
        sCronetBootSucceed = z;
    }

    public static void setHttpClientConfig(C1A4R c1a4r) {
        sHttpClientConfig = c1a4r;
    }

    public static InterfaceC1292740jdV getHttpClient(String str) {
        if (isCronetClientEnable()) {
            return CRONET_IMPL.LIZ();
        }
        return OK3_IMPL.LIZ();
    }

    public static InterfaceC1292740jdV getHttpClient(String str, boolean z) {
        if (isCronetClientEnable() && !z) {
            return CRONET_IMPL.LIZ();
        }
        return OK3_IMPL.LIZ();
    }
}
