package kotlin.jvm.internal;

import X.C1260090imq;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.feeback.UploadResultResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS21S1100100_27 extends Lambda implements Function1 {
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
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S1100100_27 aLambdaS21S1100100_27, Object obj) {
        C1260090imq.LIZJ(0, SystemClock.elapsedRealtime() - aLambdaS21S1100100_27.j2, aLambdaS21S1100100_27.s0, ((JSONObject) aLambdaS21S1100100_27.l1).optString("abnor_abclone"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S1100100_27 aLambdaS21S1100100_27, Object obj) {
        C1260090imq.LIZIZ(0, SystemClock.elapsedRealtime() - aLambdaS21S1100100_27.j2, aLambdaS21S1100100_27.s0, "success", (Map) aLambdaS21S1100100_27.l1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S1100100_27 aLambdaS21S1100100_27, Object obj) {
        String strOptString = ((JSONObject) aLambdaS21S1100100_27.l1).optString("abnor_abclone");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS21S1100100_27.j2;
        if (((UploadResultResponse) obj).getStatusCode() == 0) {
            C1260090imq.LIZJ(1, jElapsedRealtime, aLambdaS21S1100100_27.s0, strOptString);
        } else {
            C1260090imq.LIZJ(0, jElapsedRealtime, aLambdaS21S1100100_27.s0, strOptString);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S1100100_27 aLambdaS21S1100100_27, Object obj) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS21S1100100_27.j2;
        if (((UploadResultResponse) obj).getStatusCode() == 0) {
            C1260090imq.LIZIZ(1, jElapsedRealtime, aLambdaS21S1100100_27.s0, "success", (Map) aLambdaS21S1100100_27.l1, true);
        } else {
            C1260090imq.LIZIZ(0, jElapsedRealtime, aLambdaS21S1100100_27.s0, "success", (Map) aLambdaS21S1100100_27.l1, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS21S1100100_27) (LINE:67239939) kotlin.jvm.internal.ALambdaS21S1100100_27.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS21S1100100_27) (LINE:67239941) kotlin.jvm.internal.ALambdaS21S1100100_27.s0 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS21S1100100_27, kotlin.jvm.internal.Lambda] */
    public ALambdaS21S1100100_27(long j, long j2, String str, Map<String, String> map) {
        long j3;
        String str2;
        lambda.$t = map;
        lambda.j2 = j3;
        lambda.s0 = str2;
        lambda.l1 = str;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S1100100_27(JSONObject jSONObject, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.j2 = j;
        this.s0 = str;
    }
}
