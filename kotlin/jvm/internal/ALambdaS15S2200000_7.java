package kotlin.jvm.internal;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpPendantVmSDKManager;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS15S2200000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S2200000_7 aLambdaS15S2200000_7, Object obj) {
        JsWorkerWrapper jsWorker;
        IVmSdkService iVmSdkService = (IVmSdkService) obj;
        if (iVmSdkService != null && (jsWorker = iVmSdkService.getJsWorker((Activity) aLambdaS15S2200000_7.l2, new VmSdkConfig("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_vmsdk/pendant_layout/index.js", aLambdaS15S2200000_7.s1, false, null, null, 508))) != null) {
            jsWorker.executeJsFunction(aLambdaS15S2200000_7.s0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS15S2200000_7.l3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S2200000_7 aLambdaS15S2200000_7, Object obj) {
        JsWorkerWrapper jsWorker;
        IVmSdkService iVmSdkService = (IVmSdkService) obj;
        PdpPendantVmSDKManager pdpPendantVmSDKManager = (PdpPendantVmSDKManager) aLambdaS15S2200000_7.l3;
        Object obj2 = pdpPendantVmSDKManager.LIZIZ;
        Activity activity = (Activity) aLambdaS15S2200000_7.l2;
        String str = aLambdaS15S2200000_7.s0;
        String str2 = aLambdaS15S2200000_7.s1;
        synchronized (obj2) {
            if (!pdpPendantVmSDKManager.LIZ) {
                if (iVmSdkService == null) {
                    jsWorker = null;
                } else {
                    jsWorker = iVmSdkService.getJsWorker(activity, new VmSdkConfig("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_vmsdk/pendant_layout/index.js", "pdp_vmsdk_pendant", false, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_pdp_vmsdk/config_vmsdk/init.js", AFLambdaS488S0000000_31.get$arr$(0), 460));
                }
                pdpPendantVmSDKManager.LIZLLL = jsWorker;
                if (jsWorker != null) {
                    jsWorker.executeJsFunction("app.initContainerLayout", str, str2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S2200000_7(Activity activity, String str, String str2, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S2200000_7(PdpPendantVmSDKManager pdpPendantVmSDKManager, Activity activity, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = pdpPendantVmSDKManager;
        this.l2 = activity;
        this.s0 = str;
        this.s1 = str2;
    }
}
