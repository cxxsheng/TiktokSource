package org.chromium.diagnosis;

import X.C2377861Hvx;
import X.InterfaceC2374691Hqq;
import X.InterfaceC2374701Hqr;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.TTNetDiagnosisRequest;
import java.util.List;
import org.chromium.CronetClient;

/* loaded from: classes49.dex */
public class CronetDiagnosisRequestImpl implements InterfaceC2374691Hqq {
    public static final String TAG = "CronetDiagnosisRequestImpl";
    public static CronetEngine sCronetEngine;
    public InterfaceC2374701Hqr mCallback;
    public C2377861Hvx mCronetCallback = new TTNetDiagnosisRequest.Callback() { // from class: X.1Hvx
        @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest.Callback
        public final void onNetDiagnosisRequestComplete(TTNetDiagnosisRequest tTNetDiagnosisRequest, String str) {
            this.LIZ.mCallback.LIZ(str);
        }
    };
    public TTNetDiagnosisRequest mRequest;

    @Override // X.InterfaceC2374691Hqq
    public void cancel() {
        TTNetDiagnosisRequest tTNetDiagnosisRequest = this.mRequest;
        if (tTNetDiagnosisRequest != null) {
            tTNetDiagnosisRequest.cancel();
        }
    }

    @Override // X.InterfaceC2374691Hqq
    public void start() {
        TTNetDiagnosisRequest tTNetDiagnosisRequest = this.mRequest;
        if (tTNetDiagnosisRequest != null) {
            tTNetDiagnosisRequest.start();
        }
    }

    private CronetEngine getCronetEngine() {
        Logger.debug();
        try {
            loadCronetKernel();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.debug();
        }
        return CronetClient.getCronetEngine();
    }

    public static void loadCronetKernel() {
        Reflect.on(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance()).call("preInitCronetKernel");
    }

    @Override // X.InterfaceC2374691Hqq
    public void doExtraCommand(String str, String str2) {
        TTNetDiagnosisRequest tTNetDiagnosisRequest = this.mRequest;
        if (tTNetDiagnosisRequest != null) {
            tTNetDiagnosisRequest.doExtraCommand(str, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Hvx] */
    public CronetDiagnosisRequestImpl(InterfaceC2374701Hqr interfaceC2374701Hqr, int i, List<String> list, int i2, int i3, int i4) {
        this.mCallback = interfaceC2374701Hqr;
        if (sCronetEngine == null) {
            sCronetEngine = getCronetEngine();
        }
        CronetEngine cronetEngine = sCronetEngine;
        if (cronetEngine != null) {
            TTNetDiagnosisRequest.Builder builderNewNetDiagnosisRequestBuilder = cronetEngine.newNetDiagnosisRequestBuilder(this.mCronetCallback, null);
            builderNewNetDiagnosisRequestBuilder.setRequestType(i);
            builderNewNetDiagnosisRequestBuilder.setTargets(list);
            builderNewNetDiagnosisRequestBuilder.setNetDetectType(i2);
            builderNewNetDiagnosisRequestBuilder.setMultiNetAction(i3);
            builderNewNetDiagnosisRequestBuilder.setTimeout(i4);
            this.mRequest = builderNewNetDiagnosisRequestBuilder.build();
            return;
        }
        throw new UnsupportedOperationException("Can not get cronet engine.");
    }
}
