package kotlin.jvm.internal;

import X.C1189360gwl;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.common.aisearch.ECAISugApi;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ALambdaS121S1000000_26 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
        }
        return this.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS121S1000000_26 aLambdaS121S1000000_26) {
        ECAISugApi.LIZ.getClass();
        return C1189360gwl.LIZIZ.getAISugs(aLambdaS121S1000000_26.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS121S1000000_26 aLambdaS121S1000000_26) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(SearchTool.LJ(), aLambdaS121S1000000_26.s0, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS121S1000000_26 aLambdaS121S1000000_26) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = aLambdaS121S1000000_26.s0;
        jSONObject.put("search_type", "sug");
        jSONObject.put("pull_type", "0");
        jSONObject.put("search_keyword", str);
        jSONObject.put("search_source_gs", 0);
        jSONObject.put("filter_search", 0);
        jSONObject.put("flow_net", 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_trigger", jSONObject, "com.ss.android.ugc.aweme.search.monitor.SearchCoreSugEventTracker", "com.ss.android.ugc.aweme.search.monitor.SearchCoreSugEventTracker$start$mobRunnable$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS121S1000000_26(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
