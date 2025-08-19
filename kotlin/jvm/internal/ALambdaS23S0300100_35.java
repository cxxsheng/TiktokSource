package kotlin.jvm.internal;

import X.C1775490wC8;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.krypton.KryptonCanvasRenderer;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.internal.ModelFetcher;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.memoryx.StringBuilderCache;
import com.he.jsbinding.JsScopedContext;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonViewAdaptor;
import com.ss.android.ugc.effectmanager.model.LocalModelInfo;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public class ALambdaS23S0300100_35 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S0300100_35 aLambdaS23S0300100_35, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup canvas id = ");
        sb.append(aLambdaS23S0300100_35.j3);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        KryptonApp kryptonApp = ((KryptonCanvasRenderer) aLambdaS23S0300100_35.l2).LIZIZ;
        if (kryptonApp != null) {
            ((KryptonViewAdaptor) aLambdaS23S0300100_35.l0).setup(String.valueOf(aLambdaS23S0300100_35.j3), kryptonApp);
        }
        ((Canvas.AddViewResultListener) aLambdaS23S0300100_35.l1).onSuccess(aLambdaS23S0300100_35.j3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S0300100_35 aLambdaS23S0300100_35, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setup canvas id = ");
        sb.append(aLambdaS23S0300100_35.j3);
        BdpLogger.i("KryptonCanvas", StringBuilderCache.release(sb));
        KryptonApp kryptonApp = ((KryptonCanvasRenderer) aLambdaS23S0300100_35.l2).LIZIZ;
        if (kryptonApp != null) {
            ((KryptonViewAdaptor) aLambdaS23S0300100_35.l0).setup(String.valueOf(aLambdaS23S0300100_35.j3), kryptonApp);
        }
        ((Canvas.AddViewResultListener) aLambdaS23S0300100_35.l1).onSuccess(aLambdaS23S0300100_35.j3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S0300100_35 aLambdaS23S0300100_35, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Pair pairLIZLLL = ModelFetcher.LIZLLL((String[]) aLambdaS23S0300100_35.l1);
        if (!((Ref.BooleanRef) aLambdaS23S0300100_35.l0).element) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS23S0300100_35.j3;
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                int iSwigValue = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchModelsV2 onSuccess, cost = ");
                sb.append(jElapsedRealtime);
                sb.append(", hitCache = ");
                sb.append(zBooleanValue);
                c1775490wC8.print(iSwigValue, "ILA-[Fetcher]", StringBuilderCache.release(sb));
            }
            Function2 function2 = (Function2) aLambdaS23S0300100_35.l2;
            if (function2 != null) {
                function2.invoke(pairLIZLLL.getFirst(), Boolean.valueOf(zBooleanValue));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S0300100_35(long j, KryptonCanvasRenderer kryptonCanvasRenderer, Canvas.AddViewResultListener addViewResultListener, KryptonViewAdaptor kryptonViewAdaptor, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l2 = kryptonCanvasRenderer;
        this.l1 = addViewResultListener;
        this.l0 = kryptonViewAdaptor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS23S0300100_35) (LINE:84082697) kotlin.jvm.internal.ALambdaS23S0300100_35.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS23S0300100_35(String[] strArr, String[] strArr2, Ref.BooleanRef booleanRef, long j, Function2<? super Map<String, ? extends LocalModelInfo>, ? super Boolean, Unit> function2) {
        Object obj;
        super(1);
        this.$t = function2;
        this.l1 = strArr;
        this.l0 = strArr2;
        this.j3 = booleanRef;
        this.l2 = obj;
    }
}
