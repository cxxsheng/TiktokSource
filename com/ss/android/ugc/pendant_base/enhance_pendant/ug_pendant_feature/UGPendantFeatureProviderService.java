package com.ss.android.ugc.pendant_base.enhance_pendant.ug_pendant_feature;

import X.AbstractC8145030a;
import X.C1134250fVs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceMainSwitch;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class UGPendantFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile UGPendantFeatureProviderService LIZIZ;

    public static UGPendantFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (UGPendantFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UGPendantFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C1134250fVs c1134250fVs = new AbstractC8145030a() { // from class: X.0fVs
            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return "ug_pendant_feature_info";
            }

            @Override // X.AbstractC8145030a
            public final void LJIIIZ(C030M context) throws JSONException {
                boolean z;
                boolean z2;
                InterfaceC1132130fSS interfaceC1132130fSS;
                Intrinsics.checkNotNullParameter(context, "context");
                if (EnhanceMainSwitch.LIZ()) {
                    C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
                    JSONObject jSONObject = new JSONObject();
                    boolean z3 = false;
                    if (barResponse != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    try {
                        jSONObject.put("after_process_bar", z);
                        GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                        InterfaceC1132130fSS interfaceC1132130fSS2 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                        if (interfaceC1132130fSS2 != null && interfaceC1132130fSS2.LLIIIZ() && ((interfaceC1132130fSS = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class)) == null || !interfaceC1132130fSS.LLZILL())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jSONObject.put("enhance_pendant_can_show", z2);
                        jSONObject.put("pendant_hidden_status", C1131490fRQ.LIZ);
                        InterfaceC1132130fSS interfaceC1132130fSS3 = (InterfaceC1132130fSS) goldPendantService.query(InterfaceC1132130fSS.class);
                        if (interfaceC1132130fSS3 != null && interfaceC1132130fSS3.LLJJI()) {
                            z3 = true;
                        }
                        jSONObject.put("enhance_manual_reach_max_amount", z3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.ug_pendant_feature.UGPendantFeatureProvider", "seva", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C886603Rt<Value> c886603Rt = this.a;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    c886603Rt.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        };
        c1134250fVs.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ug_pendant_feature_info", c1134250fVs));
    }
}
