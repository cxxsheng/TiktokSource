package kotlin.jvm.internal;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS3S1110100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1110100_11 aLambdaS3S1110100_11) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_prefetch_first_hit");
        jSONObject.put("timestamp", aLambdaS3S1110100_11.j3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("url", aLambdaS3S1110100_11.s0);
        String str = "unknown";
        try {
            String host = Uri.parse(aLambdaS3S1110100_11.s0).getHost();
            if (host != null) {
                str = host;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pag22.PageTimeline$prefetchFirstHit$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        jSONObject2.put("host", str);
        if (aLambdaS3S1110100_11.z2) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject2.put("result_state", i);
        ((RouteIdData) aLambdaS3S1110100_11.l1).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S1110100_11 r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S1110100_11.invoke$0(kotlin.jvm.internal.ALambdaS3S1110100_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1110100_11(PageTimeline pageTimeline, String str, long j, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageTimeline;
        this.s0 = str;
        this.j3 = j;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1110100_11(long j, String str, boolean z, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.s0 = str;
        this.z2 = z;
        this.l1 = routeIdData;
    }
}
