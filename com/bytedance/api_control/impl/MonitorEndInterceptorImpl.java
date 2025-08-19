package com.bytedance.api_control.impl;

import X.C1237540iCT;
import X.C1237550iCU;
import X.C1237560iCV;
import X.C1243880iMh;
import X.C1244150iN8;
import X.C1246360iQh;
import X.C1246840iRT;
import com.GlobalProxyLancet;
import com.bytedance.api_control.event.ExceptionReporter;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MonitorEndInterceptorImpl implements EventHandler {
    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final int stage() {
        return 2;
    }

    @Override // com.bytedance.helios.api.consumer.EventHandler
    public final void LIZ(final PrivacyEventLegacy privacyEventLegacy) {
        Object objCreateFailure;
        CertContext certContext;
        final boolean z;
        boolean z2;
        List<String> list;
        CertContext certContext2;
        Cert cert;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            long jNanoTime = System.nanoTime();
            Boolean isIntercept = (Boolean) privacyEventLegacy.u1.getInterceptResult().first;
            final C1237550iCU c1237550iCULIZ = C1237540iCT.LIZ(Integer.valueOf(privacyEventLegacy.K));
            if (c1237550iCULIZ != null) {
                C1237560iCV c1237560iCV = c1237550iCULIZ.LIZLLL;
                if (c1237560iCV.LJ > 0 && (jSONObject2 = c1237560iCV.LIZIZ) != null) {
                    jSONObject2.put("before_monitor_end_duration", Float.valueOf((System.nanoTime() - c1237550iCULIZ.LIZLLL.LJ) / 1000000.0f));
                }
            }
            String strCertToken = null;
            if (c1237550iCULIZ != null) {
                certContext = c1237550iCULIZ.LIZIZ;
            } else {
                certContext = null;
            }
            if (certContext != null) {
                z = true;
            } else {
                z = false;
                Throwable th = new Throwable();
                String string = privacyEventLegacy.P0.toString();
                Intrinsics.checkExpressionValueIsNotNull(isIntercept, "isIntercept");
                boolean zBooleanValue = isIntercept.booleanValue();
                if (!privacyEventLegacy.P0.isEmpty()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C1243880iMh c1243880iMh = new C1243880iMh(string, 0, zBooleanValue, z2, null, 0L, 25);
                if (th == null) {
                    Intrinsics.throwNpe();
                }
                C1244150iN8.LIZIZ(c1243880iMh, th, "Monitor", null, privacyEventLegacy.K);
            }
            C1246840iRT c1246840iRT = C1246840iRT.LJ;
            int i = privacyEventLegacy.K;
            c1246840iRT.getClass();
            C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(i);
            if (c1246360iQhLIZ != null) {
                list = c1246360iQhLIZ.LJII;
            } else {
                list = null;
            }
            final String strValueOf = String.valueOf(list);
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.api_control.impl.MonitorEndInterceptorImpl$handleEvent$$inlined$runCatching$lambda$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    CertContext certContext3;
                    String strCertType;
                    String str;
                    String entryToken;
                    Integer entryCategory;
                    Cert cert2;
                    Cert cert3;
                    MonitorEndInterceptorImpl monitorEndInterceptorImpl = this;
                    String str2 = strValueOf;
                    PrivacyEventLegacy privacyEventLegacy2 = privacyEventLegacy;
                    C1237550iCU c1237550iCU = c1237550iCULIZ;
                    String strCertToken2 = null;
                    if (c1237550iCU != null) {
                        certContext3 = c1237550iCU.LIZIZ;
                    } else {
                        certContext3 = null;
                    }
                    boolean z3 = z;
                    monitorEndInterceptorImpl.getClass();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        if (certContext3 != null && (cert3 = certContext3.getCert()) != null) {
                            strCertType = cert3.certType();
                        } else {
                            strCertType = null;
                        }
                        if (Intrinsics.areEqual(strCertType, "HybridTokenCert")) {
                            str = "Hybrid";
                        } else {
                            str = "Regular";
                        }
                        jSONObject3.put("certType", str);
                        if (certContext3 != null) {
                            entryToken = certContext3.getEntryToken();
                        } else {
                            entryToken = null;
                        }
                        jSONObject3.put("entryToken", entryToken);
                        if (certContext3 != null) {
                            entryCategory = certContext3.getEntryCategory();
                        } else {
                            entryCategory = null;
                        }
                        jSONObject3.put("entryCategory", entryCategory);
                        jSONObject3.put("isCoverByBpea", z3);
                        jSONObject3.put("apiId", privacyEventLegacy2.K);
                        if (certContext3 != null && (cert2 = certContext3.getCert()) != null) {
                            strCertToken2 = cert2.certToken();
                        }
                        jSONObject4.put("certToken", strCertToken2);
                        jSONObject3.put("dataTypes", str2);
                        TMDataCollector.INSTANCE.reportMonitorEvent("bpea_cover_rate", jSONObject3, null, null, 0, false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.api8.im.mon15", "rbpeacovrate", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return Unit.INSTANCE;
                }
            });
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (c1237550iCULIZ != null) {
                C1237560iCV c1237560iCV2 = c1237550iCULIZ.LIZLLL;
                if (c1237560iCV2 != null && (jSONObject = c1237560iCV2.LIZIZ) != null) {
                    jSONObject.put("monitor_intercept_end", Float.valueOf(jNanoTime2 / 1000000.0f));
                }
                c1237550iCULIZ.LIZJ = privacyEventLegacy;
                C1237560iCV c1237560iCV3 = c1237550iCULIZ.LIZLLL;
                if (c1237560iCV3 != null) {
                    c1237560iCV3.LJ = System.nanoTime();
                }
            }
            ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
            if (c1237550iCULIZ != null && (certContext2 = c1237550iCULIZ.LIZIZ) != null && (cert = certContext2.getCert()) != null) {
                strCertToken = cert.certToken();
            }
            AppLogReportUtil.LIZLLL(jNanoTime2 / 1000000.0f, strCertToken, z, strValueOf, privacyEventLegacy.K, privacyEventLegacy.P0.toString());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.api8.im.mon15", "he", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionReporter.LIZIZ(thM1869exceptionOrNullimpl, privacyEventLegacy);
        }
    }
}
