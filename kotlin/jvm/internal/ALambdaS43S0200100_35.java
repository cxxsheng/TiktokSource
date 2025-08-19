package kotlin.jvm.internal;

import X.C1775490wC8;
import X.C1776000wCx;
import android.os.SystemClock;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.internal.ModelFetcher;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS43S0200100_35 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0200100_35 aLambdaS43S0200100_35, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS43S0200100_35.j2;
        if (!zBooleanValue) {
            ModelFetcher.LIZJ((String[]) aLambdaS43S0200100_35.l0);
        }
        ILASDKImpl iLASDKImpl = ILASDKImpl.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("cost", jElapsedRealtime);
        jSONObject.put("download", !zBooleanValue ? 1 : 0);
        iLASDKImpl.getClass();
        C1776000wCx c1776000wCx = ILASDKImpl.LJIILIIL;
        if (c1776000wCx != null) {
            c1776000wCx.onEventV3("ila_download_model", jSONObject);
        }
        C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
        if (c1775490wC8 != null) {
            int iSwigValue = LogSeverity.kLogInfo.swigValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchModels onSuccess, cost = ");
            sb.append(jElapsedRealtime);
            sb.append(", hitCache = ");
            sb.append(zBooleanValue);
            c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", StringBuilderCache.release(sb));
        }
        Function0 function0 = (Function0) aLambdaS43S0200100_35.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0200100_35 aLambdaS43S0200100_35, Object obj) {
        String message;
        Exception exc = (Exception) obj;
        if (!((Ref.BooleanRef) aLambdaS43S0200100_35.l1).element) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS43S0200100_35.j2;
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                int iSwigValue = LogSeverity.kLogError.swigValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchModelsV2 onFailed, cost = ");
                sb.append(jElapsedRealtime);
                sb.append(", errMsg = ");
                if (exc == null) {
                    message = null;
                } else {
                    message = exc.getMessage();
                }
                sb.append((Object) message);
                c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", StringBuilderCache.release(sb));
            }
            Function1 function1 = (Function1) aLambdaS43S0200100_35.l0;
            if (function1 != null) {
                function1.invoke(exc);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS43S0200100_35) (LINE:67239943) kotlin.jvm.internal.ALambdaS43S0200100_35.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS43S0200100_35(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, long j, Function1<? super Exception, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l1 = booleanRef;
        this.j2 = booleanRef2;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS43S0200100_35) (LINE:67305475) kotlin.jvm.internal.ALambdaS43S0200100_35.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS43S0200100_35) (LINE:67305477) kotlin.jvm.internal.ALambdaS43S0200100_35.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS43S0200100_35, kotlin.jvm.internal.Lambda] */
    public ALambdaS43S0200100_35(long j, long j2, String[] strArr, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = strArr;
        ?? lambda = new Lambda(1);
    }
}
