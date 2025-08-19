package kotlin.jvm.internal;

import X.C1223310hpW;
import com.bytedance.android.annie.monitor.common.performance.Perf;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS11S3000000_41 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S3000000_41 aLambdaS11S3000000_41) throws JSONException {
        String strLIZ;
        String str = aLambdaS11S3000000_41.s1;
        if (str != null) {
            strLIZ = C1223310hpW.LIZ(str);
        } else {
            strLIZ = null;
        }
        Perf perf = Perf.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterOpen(url=");
        sb.append(strLIZ);
        sb.append(')');
        Perf.LJIIIIZZ(StringBuilderCache.release(sb));
        String str2 = aLambdaS11S3000000_41.s2;
        JSONObject jSONObjectLJFF = Perf.LJFF();
        String str3 = aLambdaS11S3000000_41.s0;
        if (str3 == null) {
            str3 = "host";
        }
        Perf.LJIIJ(Perf.LJII().LJFF(), strLIZ, str2, "event_annie_perf_base_after", str3, jSONObjectLJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S3000000_41 aLambdaS11S3000000_41) throws JSONException {
        String strLIZ;
        String str = aLambdaS11S3000000_41.s1;
        if (str != null) {
            strLIZ = C1223310hpW.LIZ(str);
        } else {
            strLIZ = null;
        }
        Perf perf = Perf.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeOpen(url=");
        sb.append(strLIZ);
        sb.append(')');
        Perf.LJIIIIZZ(StringBuilderCache.release(sb));
        String str2 = aLambdaS11S3000000_41.s2;
        JSONObject jSONObjectLJFF = Perf.LJFF();
        String str3 = aLambdaS11S3000000_41.s0;
        if (str3 == null) {
            str3 = "host";
        }
        Perf.LJIIJ(Perf.LJII().LJFF(), strLIZ, str2, "event_annie_perf_base_before", str3, jSONObjectLJFF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S3000000_41(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
    }
}
