package kotlin.jvm.internal;

import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS30S1100100_50 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S1100100_50 aLambdaS30S1100100_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        long j = 100;
        jSONObject.put("delay_time", (aLambdaS30S1100100_50.j2 / j) * j);
        jSONObject.put("hybrid_page_state", (BtmPageLifecycle.State) aLambdaS30S1100100_50.l1);
        jSONObject.put("btm", aLambdaS30S1100100_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S1100100_50 aLambdaS30S1100100_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        long j = 100;
        jSONObject.put("delay_time", (aLambdaS30S1100100_50.j2 / j) * j);
        jSONObject.put("hybrid_page_state", (BtmPageLifecycle.State) aLambdaS30S1100100_50.l1);
        jSONObject.put("btm", aLambdaS30S1100100_50.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S1100100_50 aLambdaS30S1100100_50, Object obj) {
        String str;
        EventJsonBuilder it = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.addValuePair("show_order", Integer.valueOf(((AwemeAuthFragment) aLambdaS30S1100100_50.l1).getCurrentPageIndex()));
        it.addValuePair("click_position", aLambdaS30S1100100_50.s0);
        it.addValuePair("duration", Long.valueOf(aLambdaS30S1100100_50.j2));
        if (((AwemeAuthFragment) aLambdaS30S1100100_50.l1).hasEnterBackground) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.addValuePair("is_back", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1100100_50(long j, BtmPageLifecycle.State state, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = state;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S1100100_50(AwemeAuthFragment awemeAuthFragment, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeAuthFragment;
        this.s0 = str;
        this.j2 = j;
    }
}
