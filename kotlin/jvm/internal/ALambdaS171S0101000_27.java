package kotlin.jvm.internal;

import X.C1246500iQv;
import android.app.Application;
import com.bytedance.timon_monitor_impl.fuse.RunningProcessFuseSystem;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS171S0101000_27 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS171S0101000_27 aLambdaS171S0101000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("api_id", String.valueOf(aLambdaS171S0101000_27.i1));
        Map<Integer, String> map = RunningProcessFuseSystem.LIZ;
        jSONObject.put("issue_type", Intrinsics.stringPlus(RunningProcessFuseSystem.LIZ.get(Integer.valueOf(aLambdaS171S0101000_27.i1)), "在隐私弹窗前不可使用"));
        jSONObject.put("stack_trace", ((Throwable) aLambdaS171S0101000_27.l0).getStackTrace());
        TMDataCollector.INSTANCE.reportMonitorEvent("timon_major_issue", jSONObject, null, jSONObject2, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS171S0101000_27 aLambdaS171S0101000_27) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("api_id", String.valueOf(aLambdaS171S0101000_27.i1));
        jSONObject.put("issue_type", "importance 隐私弹窗前使用");
        jSONObject.put("stack_trace", ((Throwable) aLambdaS171S0101000_27.l0).getStackTrace());
        Application application = TMEnv.LJ;
        if (application != null) {
            jSONObject.put("is_main", C1246500iQv.LIZJ(application));
        }
        TMDataCollector.INSTANCE.reportMonitorEvent("timon_major_issue", jSONObject, null, jSONObject2, 0, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS171S0101000_27(int i, Throwable th, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = th;
    }
}
