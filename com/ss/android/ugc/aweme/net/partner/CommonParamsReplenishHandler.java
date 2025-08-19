package com.ss.android.ugc.aweme.net.partner;

import X.C1288920jXL;
import X.C1289040jXX;
import X.C709802j7;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.net.AwemeDeviceInterceptorHostConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CommonParamsReplenishHandler implements InterfaceC1291470jbS {
    public static volatile boolean LIZIZ;
    public static final CommonParamsReplenishHandler LIZ = new CommonParamsReplenishHandler();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    public static void LJIIL() {
        if (!C709802j7.LIZIZ() || !LIZIZ || !LIZJ.compareAndSet(false, true)) {
            return;
        }
        Map<String, String> requestHeader = DeviceRegisterManager.getRequestHeader();
        Keva repo = Keva.getRepo("headers_repo");
        repo.clear();
        if (requestHeader != null) {
            for (Map.Entry<String, String> entry : requestHeader.entrySet()) {
                String key = entry.getKey();
                if (key != null && key.length() > 0) {
                    repo.storeString(entry.getKey(), entry.getValue());
                }
            }
        }
        LIZJ.set(false);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Map<String, Object> mapBuildNewMap;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (request.LIZ && C709802j7.LIZIZ() && LIZIZ) {
            C1289040jXX c1289040jXX = request.LIZIZ.LJI;
            Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
            ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(Keva.getRepo("params_repo"), 96);
            LJIIJ(c1289040jXX, "device_id", aLambdaS895S0100000_11);
            LJIIJ(c1289040jXX, "aid", aLambdaS895S0100000_11);
            LJIIJ(c1289040jXX, "iid", aLambdaS895S0100000_11);
            LJIIJ(c1289040jXX, "cdid", aLambdaS895S0100000_11);
            AwemeDeviceInterceptorHostConfig awemeDeviceInterceptorHostConfig = AwemeDeviceInterceptorHostConfig.LIZ;
            String str = request.LIZIZ.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(str, "getHost(...)");
            if (awemeDeviceInterceptorHostConfig.LIZ(str)) {
                return;
            }
            C1288920jXL c1288920jXL = request.LIZJ;
            String strLIZJ = c1288920jXL.LIZJ("x-tt-dt");
            if ((strLIZJ == null || strLIZJ.length() <= 0) && (mapBuildNewMap = Keva.getRepo("headers_repo").buildNewMap(new LinkedHashMap())) != null) {
                for (Map.Entry<String, Object> entry : mapBuildNewMap.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && key.length() > 0 && entry.getValue() != null) {
                        String key2 = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                        c1288920jXL.LJFF(key2, entry.getValue().toString());
                    }
                }
            }
        }
    }

    public static void LJIIJ(C1289040jXX c1289040jXX, String str, Function1 function1) {
        String strLIZJ = c1289040jXX.LIZJ(str);
        if (strLIZJ == null || strLIZJ.length() == 0) {
            String str2 = (String) function1.invoke(str);
            c1289040jXX.LIZLLL(str, str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("append param: ");
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            StringBuilderCache.release(sb);
        }
    }

    public static void LJIILIIL(Keva keva, String str, String str2, boolean z) {
        if (!z && Intrinsics.areEqual(str2, keva.getString(str, null))) {
            return;
        }
        keva.storeString(str, str2);
    }

    public static void LJIIJJI(CommonParamsReplenishHandler commonParamsReplenishHandler, String str, String str2, String str3, String str4) {
        commonParamsReplenishHandler.getClass();
        if (C709802j7.LIZIZ() && LIZIZ) {
            Keva repo = Keva.getRepo("params_repo");
            CommonParamsReplenishHandler commonParamsReplenishHandler2 = LIZ;
            Intrinsics.checkNotNull(repo);
            commonParamsReplenishHandler2.getClass();
            LJIILIIL(repo, "device_id", str, false);
            LJIILIIL(repo, "aid", str2, false);
            LJIILIIL(repo, "iid", str3, false);
            LJIILIIL(repo, "cdid", str4, false);
        }
    }
}
