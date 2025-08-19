package kotlin.jvm.internal;

import X.AbstractC1294860jgv;
import X.C1237550iCU;
import X.C1237560iCV;
import X.C1294870jgw;
import android.content.Context;
import com.bytedance.api_control.impl.BpeaInterceptorImpl;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.helios.api.consumer.PrivacyEvent;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import com.ss.android.ugc.aweme.requestcombine.model.SettingCombineModel;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS14S0400100_27 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0400100_27 aLambdaS14S0400100_27) {
        ColdLaunchRequestCombiner coldLaunchRequestCombiner = ColdLaunchRequestCombiner.LIZ;
        ColdLaunchRequestCombiner.LJ((Context) aLambdaS14S0400100_27.l1, (LinkedHashMap) aLambdaS14S0400100_27.l3, (C1294870jgw) aLambdaS14S0400100_27.l0, (LinkedHashMap) aLambdaS14S0400100_27.l2, aLambdaS14S0400100_27.j4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0400100_27 aLambdaS14S0400100_27) throws JSONException {
        C1237560iCV c1237560iCV;
        JSONObject jSONObject;
        C1237550iCU c1237550iCU = (C1237550iCU) aLambdaS14S0400100_27.l2;
        if (c1237550iCU != null && (c1237560iCV = c1237550iCU.LIZLLL) != null) {
            JSONObject jSONObject2 = c1237560iCV.LIZIZ;
            if (jSONObject2 != null) {
                jSONObject2.put("bpea_entry_end_duration", Float.valueOf(aLambdaS14S0400100_27.j4 / 1000000.0f));
            }
            if (c1237560iCV.LIZJ > 0) {
                long j = ((Ref.LongRef) aLambdaS14S0400100_27.l0).element;
                if (j > 0 && (jSONObject = c1237560iCV.LIZIZ) != null) {
                    jSONObject.put("api_call_total_cost", Float.valueOf(j / 1000000.0f));
                }
            }
            JSONObject jSONObject3 = c1237560iCV.LIZ;
            if (jSONObject3 != null) {
                String strValueOf = String.valueOf(((CertContext) aLambdaS14S0400100_27.l1).getApiId());
                PrivacyEvent privacyEvent = ((C1237550iCU) aLambdaS14S0400100_27.l2).LIZJ;
                if (privacyEvent != null) {
                    strValueOf = privacyEvent.LJIIIIZZ();
                }
                jSONObject3.put("api_name", strValueOf);
                jSONObject3.put("api_id", ((CertContext) aLambdaS14S0400100_27.l1).getApiId());
                jSONObject3.put("enterCategory", String.valueOf(((CertContext) aLambdaS14S0400100_27.l1).getEntryCategory()));
            }
            TMDataCollector.INSTANCE.reportMonitorEvent("timon_api_control_performance", c1237560iCV.LIZ, c1237560iCV.LIZIZ, null, 0, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS14S0400100_27) (LINE:100859904) kotlin.jvm.internal.ALambdaS14S0400100_27.$t int, block:B:2:0x0000 */
    public ALambdaS14S0400100_27(Context context, Context context2, LinkedHashMap<String, SettingCombineModel> linkedHashMap, C1294870jgw c1294870jgw, LinkedHashMap<String, AbstractC1294860jgv> linkedHashMap2, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l3 = context2;
        this.l0 = linkedHashMap;
        this.l2 = c1294870jgw;
        this.j4 = linkedHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0400100_27(C1237550iCU c1237550iCU, long j, Ref.LongRef longRef, BpeaInterceptorImpl bpeaInterceptorImpl, CertContext certContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1237550iCU;
        this.j4 = j;
        this.l0 = longRef;
        this.l3 = bpeaInterceptorImpl;
        this.l1 = certContext;
    }
}
