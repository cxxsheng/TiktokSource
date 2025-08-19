package kotlin.jvm.internal;

import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.bdauditsdkbase.core.problemscan.ServiceReason;
import com.bytedance.timonbase.report.TMDataCollector;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ALambdaS21S1001000_20 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1001000_20 aLambdaS21S1001000_20) {
        ToastUtil.LIZIZ(aLambdaS21S1001000_20.s0, aLambdaS21S1001000_20.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S1001000_20 aLambdaS21S1001000_20) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("limit_action", "force_not_sticky");
        jSONObject.put("extra_origin_value", String.valueOf(aLambdaS21S1001000_20.i1));
        jSONObject.put("component_name", aLambdaS21S1001000_20.s0);
        TMDataCollector.INSTANCE.reportAppLog("timon_process_killer", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1001000_20 aLambdaS21S1001000_20) {
        ServiceReason serviceReason = ServiceReason.h;
        Map<String, Integer> map = ServiceReason.e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(aLambdaS21S1001000_20.s0) == null) {
            map.put(aLambdaS21S1001000_20.s0, Integer.valueOf(aLambdaS21S1001000_20.i1));
            String str = aLambdaS21S1001000_20.s0;
            serviceReason.getClass();
            ServiceReason.LIZ(str);
        } else {
            Integer num = (Integer) linkedHashMap.get(aLambdaS21S1001000_20.s0);
            if (num != null) {
                int iIntValue = num.intValue();
                int i = aLambdaS21S1001000_20.i1;
                if ((iIntValue & i) <= 0) {
                    map.put(aLambdaS21S1001000_20.s0, Integer.valueOf(iIntValue | i));
                    String str2 = aLambdaS21S1001000_20.s0;
                    serviceReason.getClass();
                    ServiceReason.LIZ(str2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1001000_20(String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1001000_20(int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
