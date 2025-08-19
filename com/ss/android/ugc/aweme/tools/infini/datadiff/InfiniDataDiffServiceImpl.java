package com.ss.android.ugc.aweme.tools.infini.datadiff;

import X.AbstractC756710TfW;
import X.C0SG4;
import X.C0SJ4;
import X.C0SJM;
import X.C0SJN;
import X.C1G59;
import X.C725290SQi;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class InfiniDataDiffServiceImpl implements C0SG4 {
    public final CreationData LIZ;
    public final Lazy LIZIZ;

    public InfiniDataDiffServiceImpl(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(290));
    }

    @Override // X.C0SG4
    public final void LIZ(InfiniPackData pack, DataDiff$Stage stage) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(stage, "stage");
        C0SJN c0sjn = C0SJN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save diff for stage ");
        sb.append(stage);
        C1G59.LJIILIIL(c0sjn, StringBuilderCache.release(sb));
        if (stage == DataDiff$Stage.INIT && CreationReviewerExtKt.LLZLLIL(this.LIZ) && CreationReviewerExtKt.LLLIIIIL(this.LIZ)) {
            Iterator it = ((ArrayList) ((C0SJ4) this.LIZIZ.getValue()).LIZ(C725290SQi.LIZIZ)).iterator();
            while (it.hasNext()) {
                ((C0SJM) it.next()).LIZIZ(this.LIZ, pack, stage);
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniDataDiffServiceImpl$storeEditState$2(this, pack, stage, null), 3, null);
    }

    @Override // X.C0SG4
    public final void LIZJ(InfiniPackData pack, DataDiff$Stage stage, AbstractC756710TfW strategyGroup) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(strategyGroup, "strategyGroup");
        Iterator it = ((ArrayList) ((C0SJ4) this.LIZIZ.getValue()).LIZ(strategyGroup)).iterator();
        while (it.hasNext()) {
            ((C0SJM) it.next()).LIZIZ(this.LIZ, pack, stage);
        }
    }

    @Override // X.C0SG4
    public final boolean LIZIZ(InfiniPackData pack, DataDiff$Stage stage, AbstractC756710TfW strategyGroup) {
        Object next;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(strategyGroup, "strategyGroup");
        C0SJN c0sjn = C0SJN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do diff for stage ");
        sb.append(stage);
        sb.append(" from strategiesGroup ");
        sb.append(strategyGroup);
        C1G59.LIZJ(c0sjn, StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) ((C0SJ4) this.LIZIZ.getValue()).LIZ(strategyGroup)).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C0SJM c0sjm = (C0SJM) next;
                C0SJN c0sjn2 = C0SJN.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do diff in strategyId ");
                sb2.append(c0sjm.LJFF());
                C1G59.LIZJ(c0sjn2, StringBuilderCache.release(sb2));
                CreationData creationData = this.LIZ;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String simpleName = c0sjm.getClass().getSimpleName();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(simpleName);
                sb3.append(" diff start");
                C1G59.LIZJ(c0sjn2, StringBuilderCache.release(sb3));
                Object objLIZLLL = c0sjm.LIZLLL(creationData, pack);
                Object objLIZJ = c0sjm.LIZJ(objLIZLLL);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(simpleName);
                sb4.append(" diff: key-");
                sb4.append(pack.getUuid());
                sb4.append('\n');
                sb4.append(objLIZJ);
                sb4.append('\n');
                Map map = (Map) ((LinkedHashMap) c0sjm.LIZ).get(pack.getUuid());
                if (map != null) {
                    obj = map.get(stage);
                } else {
                    obj = null;
                }
                sb4.append(obj);
                C1G59.LIZJ(c0sjn2, StringBuilderCache.release(sb4));
                Map map2 = (Map) ((LinkedHashMap) c0sjm.LIZ).get(pack.getUuid());
                if (map2 != null) {
                    obj2 = map2.get(stage);
                } else {
                    obj2 = null;
                }
                c0sjm.LJ(creationData, pack, stage, objLIZJ, obj2);
                boolean zLIZ = c0sjm.LIZ(pack.getUuid(), objLIZLLL, stage);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(simpleName);
                sb5.append(" diff end, cost: ");
                sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1G59.LIZJ(c0sjn2, StringBuilderCache.release(sb5));
                if (zLIZ) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("[diffWith] result: ");
                    sb6.append(zLIZ);
                    sb6.append(",  strategy: ");
                    sb6.append(c0sjm);
                    sb6.append(", stage: ");
                    sb6.append(stage);
                    C1G59.LIZJ(c0sjn2, StringBuilderCache.release(sb6));
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0SJM c0sjm2 = (C0SJM) next;
        if (c0sjm2 != null) {
            C0SJN c0sjn3 = C0SJN.LIZIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("find diff for stage ");
            sb7.append(stage);
            sb7.append(" in strategyId ");
            sb7.append(c0sjm2.LJFF());
            C1G59.LJIILIIL(c0sjn3, StringBuilderCache.release(sb7));
            return true;
        }
        C0SJN c0sjn4 = C0SJN.LIZIZ;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("no diff for stage ");
        sb8.append(stage);
        sb8.append(" from strategiesGroup ");
        sb8.append(strategyGroup);
        C1G59.LJIILIIL(c0sjn4, StringBuilderCache.release(sb8));
        return false;
    }
}
