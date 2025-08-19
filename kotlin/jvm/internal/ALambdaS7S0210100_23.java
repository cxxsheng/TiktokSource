package kotlin.jvm.internal;

import X.AbstractC1021420cZt;
import X.C1007780cDt;
import X.C1021060cZJ;
import X.C1021390cZq;
import X.C1021430cZu;
import X.C972810bJU;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public class ALambdaS7S0210100_23 extends Lambda implements Function2 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0210100_23 aLambdaS7S0210100_23, Object obj, Object obj2) {
        Map<String, Object> mapEmptyMap;
        C972810bJU c972810bJULIZ;
        Long l = (Long) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS7S0210100_23.l0;
        long jLongValue = aLambdaS7S0210100_23.j3;
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS7S0210100_23.l1;
        boolean z = aLambdaS7S0210100_23.z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l2 = AbstractC1021420cZt.LIZIZ;
        boolean zLIZ = C1021430cZu.LIZ(c1021060cZJ.LJ);
        if (l != null) {
            jLongValue = l.longValue();
        }
        C1021390cZq c1021390cZqLJIIIIZZ = msgReachHandler.LJIIIIZZ(c1021060cZJ);
        if (c1021390cZqLJIIIIZZ == null || (mapEmptyMap = c1021390cZqLJIIIIZZ.LIZ(c1021060cZJ, z, zLIZ, jLongValue, jCurrentTimeMillis)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C1021390cZq c1021390cZqLJIIIIZZ2 = msgReachHandler.LJIIIIZZ(c1021060cZJ);
        if (c1021390cZqLJIIIIZZ2 != null && zLIZ) {
            linkedHashMap.put("time_consuming", String.valueOf(jCurrentTimeMillis - c1021390cZqLJIIIIZZ2.LIZIZ()));
        }
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
        if (msgReachGlobalContextLIZ != null && (c972810bJULIZ = msgReachGlobalContextLIZ.LIZ(c1021060cZJ.LJ, c1021060cZJ.LIZ)) != null) {
            linkedHashMap.put("verify_result", String.valueOf(c972810bJULIZ.LIZJ()));
            linkedHashMap.put("verify_block_desc", String.valueOf(c972810bJULIZ.LIZ()));
        }
        linkedHashMap.put("optimize_link_enable", String.valueOf(MsgReachOptimizeLinkAB.LIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("badge metric: ");
        sb.append(linkedHashMap);
        ALog.i("MsgReachHandler", StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0210100_23 aLambdaS7S0210100_23, Object obj, Object obj2) {
        Map<String, Object> mapEmptyMap;
        C972810bJU c972810bJULIZ;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS7S0210100_23.l0;
        MsgReachHandler msgReachHandler = (MsgReachHandler) aLambdaS7S0210100_23.l1;
        boolean z = aLambdaS7S0210100_23.z2;
        long j = aLambdaS7S0210100_23.j3;
        Long l = AbstractC1021420cZt.LIZIZ;
        boolean zLIZ = C1021430cZu.LIZ(c1021060cZJ.LJ);
        C1021390cZq c1021390cZqLJIIIIZZ = msgReachHandler.LJIIIIZZ(c1021060cZJ);
        if (c1021390cZqLJIIIIZZ == null || (mapEmptyMap = c1021390cZqLJIIIIZZ.LIZ(c1021060cZJ, z, zLIZ, j, jCurrentTimeMillis)) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        C1021390cZq c1021390cZqLJIIIIZZ2 = msgReachHandler.LJIIIIZZ(c1021060cZJ);
        if (c1021390cZqLJIIIIZZ2 != null && zLIZ) {
            linkedHashMap.put("time_consuming", String.valueOf(jCurrentTimeMillis - c1021390cZqLJIIIIZZ2.LIZIZ()));
        }
        MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021060cZJ);
        if (msgReachGlobalContextLIZ != null && (c972810bJULIZ = msgReachGlobalContextLIZ.LIZ(c1021060cZJ.LJ, c1021060cZJ.LIZ)) != null) {
            linkedHashMap.put("verify_result", String.valueOf(c972810bJULIZ.LIZJ()));
            linkedHashMap.put("verify_block_desc", String.valueOf(c972810bJULIZ.LIZ()));
        }
        linkedHashMap.put("optimize_link_enable", String.valueOf(MsgReachOptimizeLinkAB.LIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble metric: ");
        sb.append(linkedHashMap);
        ALog.e("MsgReachHandler", StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0210100_23(C1021060cZJ c1021060cZJ, MsgReachHandler msgReachHandler, boolean z, long j, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1021060cZJ;
        this.l1 = msgReachHandler;
        this.z2 = z;
        this.j3 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0210100_23(C1021060cZJ c1021060cZJ, long j, MsgReachHandler msgReachHandler, boolean z, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1021060cZJ;
        this.j3 = j;
        this.l1 = msgReachHandler;
        this.z2 = z;
    }
}
