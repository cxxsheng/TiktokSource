package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021420cZt;
import X.AbstractC1021500ca1;
import X.C1013470cN4;
import X.C967120bAJ;
import X.C972810bJU;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachGlobalContext {
    public final AbstractC1021500ca1 LIZ;
    public final C1013470cN4 LIZIZ;
    public final AbstractC1021420cZt LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public C967120bAJ LJFF;
    public boolean LJI;
    public Map<String, ? extends List<C972810bJU>> LJII;
    public Set<String> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final MsgReachSceneContext LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Map map = (Map) this.LJIIIZ.getValue();
        Object msgReachSceneContext = map.get(tabId);
        if (msgReachSceneContext == null) {
            msgReachSceneContext = new MsgReachSceneContext(this, tabId);
            map.put(tabId, msgReachSceneContext);
        }
        return (MsgReachSceneContext) msgReachSceneContext;
    }

    public final C972810bJU LIZ(String tabId, String str) {
        List<C972810bJU> list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Map<String, ? extends List<C972810bJU>> map = this.LJII;
        Object obj = null;
        if (map == null || (list = map.get(tabId)) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C972810bJU) next).LIZIZ(), str)) {
                obj = next;
                break;
            }
        }
        return (C972810bJU) obj;
    }

    public MsgReachGlobalContext(AbstractC1021500ca1 trigger, C1013470cN4 c1013470cN4, AbstractC1021420cZt commonMetric) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(commonMetric, "commonMetric");
        this.LIZ = trigger;
        this.LIZIZ = c1013470cN4;
        this.LIZJ = commonMetric;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(499));
    }
}
