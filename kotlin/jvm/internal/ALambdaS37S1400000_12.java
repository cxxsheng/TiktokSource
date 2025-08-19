package kotlin.jvm.internal;

import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class ALambdaS37S1400000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1400000_12 aLambdaS37S1400000_12) {
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "LabelTabSessionListLogic_batchRefresh", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS37S1400000_12.l3).LIZ)), TuplesKt.to("itemsSize", Integer.valueOf(((List) aLambdaS37S1400000_12.l1).size())), TuplesKt.to("readOnlyListSize", Integer.valueOf(((List) aLambdaS37S1400000_12.l2).size())), TuplesKt.to("from", aLambdaS37S1400000_12.s0)));
        LabelTabSessionListLogic.onRefreshUI$default((LabelTabSessionListLogic) aLambdaS37S1400000_12.l4, (List) aLambdaS37S1400000_12.l2, false, false, (TraceLog) aLambdaS37S1400000_12.l3, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1400000_12 aLambdaS37S1400000_12) {
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[4];
        TraceLog traceLog = (TraceLog) aLambdaS37S1400000_12.l3;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("items size", Integer.valueOf(((List) aLambdaS37S1400000_12.l1).size()));
        pairArr[2] = TuplesKt.to("all size", Integer.valueOf(((List) aLambdaS37S1400000_12.l2).size()));
        pairArr[3] = TuplesKt.to("from", aLambdaS37S1400000_12.s0);
        IMLog2.LJIIJ(iMModuleTag, "SessionListLogic_batchRefresh1", MapsKt__MapsKt.mapOf(pairArr));
        MessageListPerfMonitor.LIZ.LJIIJJI(aLambdaS37S1400000_12.s0);
        List<Long> list = ImDropMonitor.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("11_");
        sb.append(aLambdaS37S1400000_12.s0);
        ImDropMonitor.LJI(StringBuilderCache.release(sb));
        SessionListLogic.onRefreshUI$default((SessionListLogic) aLambdaS37S1400000_12.l4, (List) aLambdaS37S1400000_12.l2, null, true, false, null, (TraceLog) aLambdaS37S1400000_12.l3, "batch", 18, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S1400000_12(TraceLog traceLog, TraceLog traceLog2, List<? extends SessionInteract> list, List<? extends SessionInteract> list2, String str, LabelTabSessionListLogic labelTabSessionListLogic) {
        super(0);
        this.$t = labelTabSessionListLogic;
        this.l3 = traceLog;
        this.l1 = traceLog2;
        this.l2 = list;
        this.s0 = list2;
        this.l4 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S1400000_12(TraceLog traceLog, TraceLog traceLog2, List<? extends SessionInteract> list, List<? extends SessionInteract> list2, String str, SessionListLogic sessionListLogic) {
        super(0);
        this.$t = sessionListLogic;
        this.l3 = traceLog;
        this.l1 = traceLog2;
        this.l2 = list;
        this.s0 = list2;
        this.l4 = str;
    }
}
