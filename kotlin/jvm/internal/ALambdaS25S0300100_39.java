package kotlin.jvm.internal;

import X.C19705511wY;
import X.C19713611xr;
import X.C19862012gh;
import X.InterfaceC19626311jm;
import X.InterfaceC19710211xJ;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS25S0300100_39 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS25S0300100_39 aLambdaS25S0300100_39, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS25S0300100_39.l0;
        int i = intRef.element + 1;
        intRef.element = i;
        if (i == 4) {
            ((DouplusShowResultMethod) aLambdaS25S0300100_39.l2).LJIIJJI((JSONObject) aLambdaS25S0300100_39.l1, aLambdaS25S0300100_39.j3, false);
            ((DouplusShowResultMethod) aLambdaS25S0300100_39.l2).LJIIIIZZ();
            EventBusWrapper.post(new C19862012gh("order_check"));
        } else {
            ((DouplusShowResultMethod) aLambdaS25S0300100_39.l2).LJIIJ(i, aLambdaS25S0300100_39.j3, (JSONObject) aLambdaS25S0300100_39.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S0300100_39 aLambdaS25S0300100_39, Object obj) {
        String xTtLogId;
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            ToastUtil.LIZIZ(customApiServerException.getPrompt(), 0);
            xTtLogId = customApiServerException.getXTtLogId();
            Intrinsics.checkNotNullExpressionValue(xTtLogId, "getXTtLogId(...)");
        } else {
            xTtLogId = "";
        }
        Intrinsics.checkNotNull(th);
        StrategyMonitor.LJI(SystemClock.uptimeMillis() - aLambdaS25S0300100_39.j3, Integer.valueOf(C19713611xr.LIZ(th)), C19713611xr.LIZIZ(th), xTtLogId, (Map) aLambdaS25S0300100_39.l1);
        ((Function1) aLambdaS25S0300100_39.l0).invoke(C19705511wY.LIZJ((C19705511wY) aLambdaS25S0300100_39.l2, GameStrategyUIStyle.ERROR, null, 27));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS25S0300100_39 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS25S0300100_39.invoke$0(kotlin.jvm.internal.ALambdaS25S0300100_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS25S0300100_39) (LINE:84017155) kotlin.jvm.internal.ALambdaS25S0300100_39.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS25S0300100_39) (LINE:84017157) kotlin.jvm.internal.ALambdaS25S0300100_39.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS25S0300100_39, kotlin.jvm.internal.Lambda] */
    public ALambdaS25S0300100_39(long j, long j2, Map<String, String> map, StrategyFeedPlayController strategyFeedPlayController, Function1<? super List<? extends InterfaceC19710211xJ>, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.l2 = map;
        lambda.l0 = strategyFeedPlayController;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS25S0300100_39) (LINE:84082691) kotlin.jvm.internal.ALambdaS25S0300100_39.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS25S0300100_39) (LINE:84082693) kotlin.jvm.internal.ALambdaS25S0300100_39.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS25S0300100_39, kotlin.jvm.internal.Lambda] */
    public ALambdaS25S0300100_39(long j, long j2, Map<String, String> map, Function1<? super InterfaceC19626311jm, Unit> function1, C19705511wY c19705511wY) {
        long j3;
        Object obj;
        lambda.$t = c19705511wY;
        lambda.j3 = j3;
        lambda.l1 = obj;
        lambda.l0 = map;
        lambda.l2 = function1;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S0300100_39(Ref.IntRef intRef, DouplusShowResultMethod douplusShowResultMethod, long j, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = intRef;
        this.l2 = douplusShowResultMethod;
        this.j3 = j;
        this.l1 = jSONObject;
    }
}
