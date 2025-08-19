package com.bytedance.bdp.service.plug.network.ttnet;

import android.app.Application;
import android.net.Uri;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaDeviceInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.TTNetInit;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class BdpTTNetHelper {
    public static String LIZ;
    public static long LIZIZ;
    public static Integer LIZJ;
    public static long LIZLLL;
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(207));

    public static int LJ() {
        Integer num = LIZJ;
        long j = LIZLLL;
        if (j != 0 && num != null && System.currentTimeMillis() - j <= 500) {
            return num.intValue();
        }
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        LIZJ = Integer.valueOf(effectiveConnectionType);
        LIZLLL = System.currentTimeMillis();
        return effectiveConnectionType;
    }

    public static String LJFF() {
        String str = LIZ;
        long j = LIZIZ;
        if (j != 0 && str != null && System.currentTimeMillis() - j <= 500) {
            return str;
        }
        Object value = LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bpeaService>(...)");
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        String newNetType = ((BdpBpeaDeviceInfoService) value).getNewNetType(application, "bpea-miniapp_ttnetHelper_getNetworkType");
        LIZ = newNetType;
        LIZIZ = System.currentTimeMillis();
        return newNetType;
    }

    @JvmStatic
    public static final BdpNetHeaders LIZ(List<Header> list) {
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        if (list != null) {
            for (Header header : list) {
                String name = header.getName();
                String value = header.getValue();
                if (name != null && value != null) {
                    builder.addHeader(name, value);
                }
            }
        }
        return builder.build();
    }

    @JvmStatic
    public static final List<Header> LIZIZ(BdpNetHeaders bdpHeaders) {
        Intrinsics.checkNotNullParameter(bdpHeaders, "bdpHeaders");
        ArrayList arrayList = new ArrayList();
        for (BdpNetHeaders.Header header : bdpHeaders.getHeaderList()) {
            arrayList.add(new Header(header.getName(), header.getValue()));
        }
        return arrayList;
    }

    @JvmStatic
    public static final List LIZJ(BdpNetHeaders bdpHeaders) {
        Intrinsics.checkNotNullParameter(bdpHeaders, "bdpHeaders");
        ArrayList arrayList = new ArrayList();
        for (BdpNetHeaders.Header header : bdpHeaders.getHeaderList()) {
            if (!StringsKt__StringsJVMKt.equals(header.getName(), "bdp_ttnet_request_type", true)) {
                arrayList.add(new Header(header.getName(), header.getValue()));
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final String LJI(Uri uri) throws IOException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            StringBuilder sb = new StringBuilder();
            String scheme = uri.getScheme();
            String host = uri.getHost();
            int port = uri.getPort();
            if (host != null) {
                if (scheme != null) {
                    sb.append(scheme);
                    sb.append("://");
                }
                sb.append(host);
                if (port > 0) {
                    sb.append(':');
                    sb.append(port);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp13", "paur", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IOException("#parseUrl fail uri=" + uri, th);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e0 A[PHI: r7
      0x02e0: PHI (r7v14 int) = (r7v13 int), (r7v16 int), (r7v16 int), (r7v16 int) binds: [B:107:0x0216, B:112:0x022e, B:114:0x0236, B:116:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0201  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric LIZLLL(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo<?> r48, com.bytedance.retrofit2.RetrofitMetrics r49) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.service.plug.network.ttnet.BdpTTNetHelper.LIZLLL(com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo, com.bytedance.retrofit2.RetrofitMetrics):com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric");
    }
}
