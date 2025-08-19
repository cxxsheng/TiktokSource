package kotlin.jvm.internal;

import X.C0K3V;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.album.check.XiguaLongVideoLegalChecker;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes5.dex */
public class ALambdaS5S0500100_12 extends Lambda implements Function2 {
    public final int $t;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0500100_12 aLambdaS5S0500100_12, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((MediaModel) aLambdaS5S0500100_12.l1).getWidth(), ((MediaModel) aLambdaS5S0500100_12.l1).getHeight());
        if (RangesKt___RangesKt.coerceAtMost(((MediaModel) aLambdaS5S0500100_12.l1).getWidth(), ((MediaModel) aLambdaS5S0500100_12.l1).getHeight()) < 4320 && iCoerceAtLeast < 8192) {
            Function1 function1 = (Function1) aLambdaS5S0500100_12.l3;
            ((XiguaLongVideoLegalChecker) aLambdaS5S0500100_12.l4).getClass();
            function1.invoke(new C0K3V(true, "XiguaLongVideoLegalChecker", System.currentTimeMillis() - aLambdaS5S0500100_12.j5, (String) ((Ref.ObjectRef) aLambdaS5S0500100_12.l0).element, 0, ""));
        } else {
            Function1 function12 = (Function1) aLambdaS5S0500100_12.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS5S0500100_12.l0;
            ((XiguaLongVideoLegalChecker) aLambdaS5S0500100_12.l4).getClass();
            XiguaLongVideoLegalChecker.LIZJ(function12, objectRef, System.currentTimeMillis() - aLambdaS5S0500100_12.j5, -12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0500100_12 aLambdaS5S0500100_12, Object obj, Object obj2) {
        Long lValueOf;
        DiffUtil.DiffResult diff = (DiffUtil.DiffResult) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(diff, "diff");
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[7];
        TraceLog traceLog = (TraceLog) aLambdaS5S0500100_12.l3;
        String strLIZ = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("useTime", Long.valueOf(System.currentTimeMillis() - aLambdaS5S0500100_12.j5));
        pairArr[2] = TuplesKt.to("oldSize", Integer.valueOf(((List) aLambdaS5S0500100_12.l1).size()));
        pairArr[3] = TuplesKt.to("newSize", Integer.valueOf(((List) aLambdaS5S0500100_12.l0).size()));
        TraceLog traceLog2 = (TraceLog) aLambdaS5S0500100_12.l3;
        if (traceLog2 != null) {
            strLIZ = traceLog2.LIZ();
        }
        pairArr[4] = TuplesKt.to("callPath", strLIZ);
        pairArr[5] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(iIntValue));
        pairArr[6] = TuplesKt.to("hashCode", Integer.toHexString(((RipsSessionListAdapter) aLambdaS5S0500100_12.l4).hashCode()));
        IMLog2.LJIIJ(iMModuleTag, "RipsSessionListAdapter_updateAllDataByDiff all diff get result", MapsKt__MapsKt.mapOf(pairArr));
        ((RipsSessionListAdapter) aLambdaS5S0500100_12.l4).LLLLLZIL((List) aLambdaS5S0500100_12.l0);
        diff.dispatchUpdatesTo(new AdapterListUpdateCallback((RipsSessionListAdapter) aLambdaS5S0500100_12.l4));
        Function0 function0 = (Function0) aLambdaS5S0500100_12.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S0500100_12) (LINE:117637129) kotlin.jvm.internal.ALambdaS5S0500100_12.l3 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S0500100_12(MediaModel mediaModel, MediaModel mediaModel2, XiguaLongVideoLegalChecker xiguaLongVideoLegalChecker, long j, Function1<? super C0K3V, Unit> function1, Ref.ObjectRef<String> objectRef, Function1<? super C0K3V, Unit> function12) {
        Object obj;
        super(2);
        this.$t = function12;
        this.l1 = mediaModel;
        this.l4 = mediaModel2;
        this.j5 = xiguaLongVideoLegalChecker;
        this.l3 = obj;
        this.l0 = function1;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS5S0500100_12) (LINE:117702663) kotlin.jvm.internal.ALambdaS5S0500100_12.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS5S0500100_12(TraceLog traceLog, TraceLog traceLog2, long j, List<? extends Object> list, List<? extends Object> list2, RipsSessionListAdapter ripsSessionListAdapter, Function0<Unit> function0) {
        Object obj;
        super(2);
        this.$t = function0;
        this.l3 = traceLog;
        this.j5 = traceLog2;
        this.l1 = obj;
        this.l0 = list;
        this.l4 = list2;
        this.l2 = ripsSessionListAdapter;
    }
}
