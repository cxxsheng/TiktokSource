package com.bytedance.timon.bpea.impl.serviceimpl;

import X.C0USM;
import X.C1242400iKJ;
import X.C1242410iKK;
import X.C1246500iQv;
import X.InterfaceC1241650iJ6;
import android.app.Application;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bpea.checker.fact.CertStatementsManager;
import com.bytedance.bpea.checker.fact.StatementConverter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.IBpeaBusinessService;
import com.bytedance.timon.bpea.impl.monitor.PerfReport;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BpeaBusinessServiceImpl implements IBpeaBusinessService {
    public static volatile BpeaBusinessServiceImpl LIZ;

    public static BpeaBusinessServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (BpeaBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BpeaBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final void LJJIJL() {
        CertStatementsManager.INSTANCE.manualLoadBusinessInfo();
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final void LJJIIZI(Map<String, C0USM> map) {
        CertStatementsManager.INSTANCE.injectLocalStatement(map);
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final void LJJIL(JsonObject jsonObject) {
        CertStatementsManager.INSTANCE.updateStatementsByCloud(jsonObject);
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final Object LJJIIZ(String str) {
        return CertStatementsManager.INSTANCE.getCertStatement(str, "appjump");
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final <T> void LJJI(String str, final InterfaceC1241650iJ6<T> interfaceC1241650iJ6) {
        CertStatementsManager.INSTANCE.addConverter(str, new StatementConverter<T>() { // from class: X.0iJ7
            @Override // com.bytedance.bpea.checker.fact.StatementConverter, X.InterfaceC1241650iJ6
            public final T convert(JsonObject jsonObject) {
                return (T) interfaceC1241650iJ6.convert(jsonObject);
            }
        });
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final void LJIJ(Application application, JSONObject jSONObject) throws JSONException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C1242400iKJ.LIZIZ(jSONObject);
        PerfReport perfReport = new PerfReport();
        perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), "bpea_set_cert_auth_info_cost");
        String strLIZ = C1246500iQv.LIZ();
        if (strLIZ != null) {
            perfReport.LIZIZ.put("processName", strLIZ);
        }
        perfReport.LIZIZ();
    }

    @Override // com.bytedance.timon.bpea.IBpeaBusinessService
    public final void LJIILIIL(Application application, JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C1242410iKK c1242410iKK = C1242400iKJ.LIZ;
        try {
            jSONObject.optString("limitVersion");
            jSONObject.optString("maxAppVersion");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("certToLimit");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("limitToCondition");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("conditions");
            C1242410iKK c1242410iKK2 = C1242400iKJ.LIZ;
            c1242410iKK2.LIZ = jSONObjectOptJSONObject;
            c1242410iKK2.LIZIZ = jSONObjectOptJSONObject2;
            c1242410iKK2.LIZJ = jSONObjectOptJSONObject3;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.che.condition.con1.aut.CertAuthConfigCenter", "setLocalLimitConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        PerfReport perfReport = new PerfReport();
        perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), "bpea_set_limit_config");
        String strLIZ = C1246500iQv.LIZ();
        if (strLIZ != null) {
            perfReport.LIZIZ.put("processName", strLIZ);
        }
        perfReport.LIZIZ();
    }
}
