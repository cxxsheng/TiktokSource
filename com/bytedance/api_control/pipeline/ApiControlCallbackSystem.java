package com.bytedance.api_control.pipeline;

import X.C0ITF;
import X.C0ITG;
import X.C1237540iCT;
import X.C1237550iCU;
import X.C1244540iNl;
import X.C1246360iQh;
import X.C1246840iRT;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.report.TMDataCollector;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ApiControlCallbackSystem implements TimonSystem {
    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ApiControlCallbackSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        List<String> list;
        final boolean z;
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(PrivacyEvent.class);
        if (c0itfLIZLLL != null) {
            final PrivacyEvent privacyEvent = (PrivacyEvent) c0itfLIZLLL;
            long jNanoTime = System.nanoTime();
            final C1237550iCU c1237550iCULIZ = C1237540iCT.LIZ(Integer.valueOf(privacyEvent.LJI()));
            if (c1237550iCULIZ != null) {
                c1237550iCULIZ.LIZJ = privacyEvent;
            }
            C1246840iRT c1246840iRT = C1246840iRT.LJ;
            int iLJI = privacyEvent.LJI();
            c1246840iRT.getClass();
            C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(iLJI);
            CertContext certContext = null;
            if (c1246360iQhLIZ != null) {
                list = c1246360iQhLIZ.LJII;
            } else {
                list = null;
            }
            final String strValueOf = String.valueOf(list);
            if (c1237550iCULIZ != null) {
                certContext = c1237550iCULIZ.LIZIZ;
            }
            if (certContext != null) {
                z = true;
            } else {
                z = false;
            }
            final long jNanoTime2 = System.nanoTime() - jNanoTime;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.api_control.pipeline.ApiControlCallbackSystem$preInvoke$reportAction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    CertContext certContext2;
                    CertContext certContext3;
                    Cert cert;
                    String strCertType;
                    String str;
                    String entryToken;
                    Integer entryCategory;
                    String strCertToken;
                    Cert cert2;
                    Cert cert3;
                    ApiControlCallbackSystem apiControlCallbackSystem = this.this$0;
                    String str2 = strValueOf;
                    PrivacyEvent privacyEvent2 = privacyEvent;
                    C1237550iCU c1237550iCU = c1237550iCULIZ;
                    String strCertToken2 = null;
                    if (c1237550iCU != null) {
                        certContext2 = c1237550iCU.LIZIZ;
                    } else {
                        certContext2 = null;
                    }
                    boolean z2 = z;
                    apiControlCallbackSystem.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        if (certContext2 != null && (cert3 = certContext2.getCert()) != null) {
                            strCertType = cert3.certType();
                        } else {
                            strCertType = null;
                        }
                        if (Intrinsics.areEqual(strCertType, "HybridTokenCert")) {
                            str = "Hybrid";
                        } else {
                            str = "Regular";
                        }
                        jSONObject.put("certType", str);
                        if (certContext2 != null) {
                            entryToken = certContext2.getEntryToken();
                        } else {
                            entryToken = null;
                        }
                        jSONObject.put("entryToken", entryToken);
                        if (certContext2 != null) {
                            entryCategory = certContext2.getEntryCategory();
                        } else {
                            entryCategory = null;
                        }
                        jSONObject.put("entryCategory", entryCategory);
                        jSONObject.put("isCoverByBpea", z2);
                        jSONObject.put("apiId", privacyEvent2.LJI());
                        if (certContext2 != null && (cert2 = certContext2.getCert()) != null) {
                            strCertToken = cert2.certToken();
                        } else {
                            strCertToken = null;
                        }
                        jSONObject2.put("certToken", strCertToken);
                        jSONObject.put("dataTypes", str2);
                        TMDataCollector.INSTANCE.reportMonitorEvent("bpea_cover_rate", jSONObject, null, null, 0, false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.api8.pip1.ApiControlCallbackSystem", "rbpeacovrate", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
                    C1237550iCU c1237550iCU2 = c1237550iCULIZ;
                    if (c1237550iCU2 != null && (certContext3 = c1237550iCU2.LIZIZ) != null && (cert = certContext3.getCert()) != null) {
                        strCertToken2 = cert.certToken();
                    }
                    AppLogReportUtil.LIZLLL(jNanoTime2 / 1000000.0f, strCertToken2, z, strValueOf, privacyEvent.LJI(), privacyEvent.LJIJJLI().toString());
                    return Unit.INSTANCE;
                }
            };
            if (C1244540iNl.LIZ) {
                C0ITG.LIZ(timonEntity, function0);
                return true;
            }
            function0.invoke();
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.consumer.PrivacyEvent");
    }
}
