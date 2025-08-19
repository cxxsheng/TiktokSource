package com.bytedance.locallife.aweme.groupon.experiment;

import X.C319820CYv;
import X.C967810bBQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("life_mall_feeds_lynx_template_preload")
/* loaded from: classes17.dex */
public final class LifeMallFeedsLynxTemplatePreloadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(105));
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static List LIZ(List list, TriggerAction triggerAction) {
        C319820CYv c319820CYv = (C319820CYv) LIZ.getValue();
        if (c319820CYv != null && c319820CYv.LIZ() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C967810bBQ c967810bBQ = (C967810bBQ) obj;
                if (c967810bBQ.LIZIZ() == triggerAction.ordinal() && c967810bBQ.LIZ() != null && !LIZIZ.contains(c967810bBQ.LIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C967810bBQ) it.next()).LIZ());
            }
            LIZIZ.addAll(arrayList2);
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
