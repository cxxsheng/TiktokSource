package kotlin.jvm.internal;

import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.slice.action.PdpHandleActionIndexHandler;
import com.bytedance.android.ui.ec.widget.tools.ECToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS25S1110000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S1110000_7 aLambdaS25S1110000_7) {
        if (!aLambdaS25S1110000_7.z2) {
            OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS25S1110000_7.l1;
            orderCommonBusinessMonitor.LIZJ("loading_end", new ALambdaS183S1100000_7(orderCommonBusinessMonitor, aLambdaS25S1110000_7.s0, 20));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1110000_7 aLambdaS25S1110000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS25S1110000_7.s0);
        sb.append(", forward: ");
        sb.append((Boolean) aLambdaS25S1110000_7.l1);
        sb.append(", reuse: ");
        sb.append(aLambdaS25S1110000_7.z2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1110000_7 aLambdaS25S1110000_7) {
        ECToastUtils eCToastUtils = ECToastUtils.INSTANCE;
        Context currentActivity = (Context) aLambdaS25S1110000_7.l1;
        if (currentActivity == null) {
            currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        }
        String str = aLambdaS25S1110000_7.s0;
        if (str == null) {
            str = "";
        }
        eCToastUtils.showToast(currentActivity, str, Boolean.valueOf(!aLambdaS25S1110000_7.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS25S1110000_7 aLambdaS25S1110000_7) {
        ECToastUtils eCToastUtils = ECToastUtils.INSTANCE;
        Context currentActivity = (Context) aLambdaS25S1110000_7.l1;
        if (currentActivity == null) {
            currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        }
        String str = aLambdaS25S1110000_7.s0;
        if (str == null) {
            str = "";
        }
        eCToastUtils.showToast(currentActivity, str, Boolean.valueOf(!aLambdaS25S1110000_7.z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS25S1110000_7 aLambdaS25S1110000_7) throws JSONException {
        int i;
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        String str = aLambdaS25S1110000_7.s0;
        PdpHandleActionIndexHandler pdpHandleActionIndexHandler = (PdpHandleActionIndexHandler) aLambdaS25S1110000_7.l1;
        boolean z = aLambdaS25S1110000_7.z2;
        jSONObject.put("action_name", str);
        if (pdpHandleActionIndexHandler.a.G != null) {
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("action_list_ready", i);
        jSONObject.put("is_retry", z ? 1 : 0);
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
        eCEventService.logV3("ec_pdp_index_action_monitor", jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1110000_7(String str, PdpHandleActionIndexHandler pdpHandleActionIndexHandler, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = pdpHandleActionIndexHandler;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1110000_7(Context context, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1110000_7(String str, Boolean bool, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1110000_7(boolean z, OrderCommonBusinessMonitor orderCommonBusinessMonitor, String str, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l1 = orderCommonBusinessMonitor;
        this.s0 = str;
    }
}
