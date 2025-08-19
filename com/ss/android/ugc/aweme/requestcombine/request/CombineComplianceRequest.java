package com.ss.android.ugc.aweme.requestcombine.request;

import X.AbstractC1294860jgv;
import X.C1294960jh5;
import X.C461700Hwr;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;
import com.ss.android.ugc.aweme.requestcombine.model.ComplianceSettingCombineModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CombineComplianceRequest extends AbstractC1294860jgv {
    public static volatile Boolean LIZLLL;
    public long LIZ;
    public final String LIZIZ = "/aweme/v1/compliance/settings/";
    public BaseCombineMode LIZJ;

    @Override // X.AbstractC1294860jgv
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1294860jgv
    public final BaseCombineMode LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1294860jgv
    public final Map<String, String> LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ComplianceServiceProvider.settingsService().LIZJ("TeenGateway-CombineComplianceRequest, tfe start request");
        ComplianceServiceProvider.settingsService().LJII();
        this.LIZ = SystemClock.elapsedRealtime();
        return null;
    }

    @Override // X.AbstractC1294860jgv
    public final void LJ(Lego.RequestTransaction transaction) throws JSONException {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        ComplianceServiceProvider.settingsService().LIZJ("TeenGateway-CombineComplianceRequest onFail");
        LIZLLL = null;
        EventBusWrapper.postSticky(new C1294960jh5());
        transaction.addRequest(ComplianceServiceProvider.netWorkControlService().LIZ());
        LJII(99);
    }

    @Override // X.AbstractC1294860jgv
    public final SettingCombineModel LJI(SettingCombineModel settingModel) {
        ComplianceSettingCombineModel complianceSetting;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        if (!C461700Hwr.LIZJ()) {
            return settingModel;
        }
        SettingCombineDataModel data = settingModel.getData();
        if (data != null) {
            complianceSetting = data.getComplianceSetting();
        } else {
            complianceSetting = null;
        }
        return new SettingCombineModel(new SettingCombineDataModel(null, null, null, null, null, null, null, null, null, null, null, null, complianceSetting, null, null, null, null, null, null, null));
    }

    public final void LJII(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put("token", "combine_request");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cost", SystemClock.elapsedRealtime() - this.LIZ);
        ApmAgent.monitorEvent("dev_compliance_result", jSONObject, jSONObject2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    @Override // X.AbstractC1294860jgv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel r12) throws org.json.JSONException {
        /*
            r11 = this;
            if (r12 == 0) goto L77
            com.ss.android.ugc.aweme.requestcombine.model.SettingCombineDataModel r0 = r12.getData()
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.requestcombine.model.ComplianceSettingCombineModel r4 = r0.getComplianceSetting()
        Lc:
            r2 = 509(0x1fd, float:7.13E-43)
            r6 = 1
            r1 = 0
            if (r4 == 0) goto L7b
            int r0 = r4.getHttpCode()
            if (r0 != r2) goto L1d
            r11.LJII(r2)
            if (r4 == 0) goto L7b
        L1d:
            com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting r0 = r4.getComplianceSetting()
            if (r0 == 0) goto L7b
            int r0 = r0.status_code
            if (r0 != 0) goto L7b
            r11.LIZJ = r4
            r3 = 200(0xc8, float:2.8E-43)
            if (r4 == 0) goto L5d
            int r0 = r4.getHttpCode()
            if (r0 != r3) goto L5d
            com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting r4 = r4.getComplianceSetting()
            if (r4 == 0) goto L5a
            r11.LJII(r1)
            X.0hmu r0 = X.C1221690hmu.LIZ
            r0.getClass()
            boolean r0 = X.C2319031FjG.LJ()
            if (r0 == 0) goto L68
            r0 = 5000(0x1388, double:2.4703E-320)
        L49:
            bolts.Task r2 = bolts.Task.delay(r0)
            X.0kFD r1 = new X.0kFD
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
            bolts.Task r0 = r2.continueWith(r1, r0)
            if (r0 != 0) goto L5d
        L5a:
            r11.LJII(r6)
        L5d:
            com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode r0 = r11.LIZJ
            if (r0 == 0) goto L79
            int r0 = r0.getHttpCode()
            if (r0 != r3) goto L79
            return r6
        L68:
            com.bytedance.ies.abmock.ABManager r5 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r7 = "combine_compliance_request_delay_time"
            r8 = 31744(0x7c00, float:4.4483E-41)
            r9 = 0
            long r0 = r5.getLongValue(r6, r7, r8, r9)
            goto L49
        L77:
            r4 = 0
            goto Lc
        L79:
            r6 = 0
            return r6
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.requestcombine.request.CombineComplianceRequest.LJFF(com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel):boolean");
    }
}
