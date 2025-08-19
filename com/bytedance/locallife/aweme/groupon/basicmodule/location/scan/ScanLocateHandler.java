package com.bytedance.locallife.aweme.groupon.basicmodule.location.scan;

import X.C1289660jYX;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@ScanHandler(desc = "扫描线下商场或者门店二维码时触发定位", owner = "zhuwen.alex@bytedance.com", priority = 990, uri = {".*"})
/* loaded from: classes21.dex */
public final class ScanLocateHandler extends AbstractScanResultHandler {
    public static final C1289660jYX Companion = new Object() { // from class: X.0jYX
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "others";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        final String result = scanResult.getResult();
        if (result != null) {
            Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0cOT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    final String uri = result;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    C303700zo.LIZ.getClass();
                    Iterator<String> it = C303700zo.LIZJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        String next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        final String str = next;
                        if (Pattern.matches(str, uri)) {
                            SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-locate_after_scan_life_service_page");
                            tokenCertWith.auth("sktk");
                            LocationCallback locationCallback = new LocationCallback() { // from class: X.0cOS
                                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                public final void onLocationError(LocationException locationException) {
                                    Intrinsics.checkNotNullParameter(locationException, "locationException");
                                    C1014320cOR.LIZ(uri, str, locationException);
                                }

                                @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                public final void onLocationSuccess(LocationResult locationResult) {
                                    C1014320cOR.LIZ(uri, str, null);
                                }
                            };
                            C1014360cOV c1014360cOV = new C1014360cOV();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("scan_uri", uri);
                            c1014360cOV.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            instance.tryToLocate(tokenCertWith, locationCallback, c1014360cOV);
                            return;
                        }
                    }
                }
            });
            return false;
        }
        return false;
    }
}
