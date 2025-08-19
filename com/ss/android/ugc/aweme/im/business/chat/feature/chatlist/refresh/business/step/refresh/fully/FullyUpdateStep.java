package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.refresh.fully;

import X.AbstractC1714170ubE;
import X.C1713620uaL;
import X.C1713650uaO;
import X.C1713660uaP;
import X.C1713810uae;
import X.C1713870uak;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS145S0110000_34;

/* loaded from: classes29.dex */
public final class FullyUpdateStep extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        int size;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C1713660uaP> it = copyOnWriteArrayListLJIIIIZZ.iterator();
        while (it.hasNext()) {
            C1713660uaP next = it.next();
            if (next instanceof C1713650uaO) {
                arrayList.add(next);
            }
        }
        C1713660uaP c1713660uaP = (C1713660uaP) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        if (c1713660uaP != null) {
            List<CellInteract> list = ((C1713650uaO) c1713660uaP).LIZ;
            CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ2 = LJIIIIZZ();
            ArrayList arrayList2 = new ArrayList();
            Iterator<C1713660uaP> it2 = copyOnWriteArrayListLJIIIIZZ2.iterator();
            while (it2.hasNext()) {
                C1713660uaP next2 = it2.next();
                if (next2 instanceof C1713810uae) {
                    arrayList2.add(next2);
                }
            }
            C1713660uaP c1713660uaP2 = (C1713660uaP) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList2);
            if (c1713660uaP2 != null) {
                List<CellInteract> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1713810uae) c1713660uaP2).LIZ);
                CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ3 = LJIIIIZZ();
                ArrayList arrayList3 = new ArrayList();
                Iterator<C1713660uaP> it3 = copyOnWriteArrayListLJIIIIZZ3.iterator();
                while (it3.hasNext()) {
                    C1713660uaP next3 = it3.next();
                    if (next3 instanceof C1713870uak) {
                        arrayList3.add(next3);
                    }
                }
                C1713660uaP c1713660uaP3 = (C1713660uaP) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList3);
                if (c1713660uaP3 != null) {
                    int i = ((C1713870uak) c1713660uaP3).LIZ;
                    if (LJII().LIZIZ == 5) {
                        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load old size = ");
                        sb.append(mutableList.size() - i);
                        sb.append(", finalList size = ");
                        sb.append(mutableList.size());
                        sb.append(", preSize = ");
                        sb.append(i);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        size = mutableList.size() - i;
                    } else {
                        size = -1;
                    }
                    boolean z = LJI().P0;
                    LJI().LJIIJJI(LJIILJJIL().LJIILIIL());
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    CellAdapterController cellAdapterControllerLJIIL = LJIIL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(FullyUpdateStep.class.getSimpleName());
                    sb2.append("_notifyDataSetChangedCanTrace");
                    cellAdapterControllerLJIIL.LJJI(StringBuilderCache.release(sb2), size, list, mutableList, new ALambdaS145S0110000_34(this, z, 1));
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    IMModuleTag iMModuleTag2 = IMModuleTag.REFRESH;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("notifyDataSetChanged cost = ");
                    sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                    sb3.append("ms, pre cost = ");
                    sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    sb3.append("ms");
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    return new C1713620uaL<>(null, false, 3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getPrevStepData is null, check your code, class = ");
                sb4.append(C1713870uak.class.getSimpleName());
                sb4.append(", size = ");
                sb4.append(LJIIIIZZ().size());
                throw new RuntimeException(StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("getPrevStepData is null, check your code, class = ");
            sb5.append(C1713810uae.class.getSimpleName());
            sb5.append(", size = ");
            sb5.append(LJIIIIZZ().size());
            throw new RuntimeException(StringBuilderCache.release(sb5));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("getPrevStepData is null, check your code, class = ");
        sb6.append(C1713650uaO.class.getSimpleName());
        sb6.append(", size = ");
        sb6.append(LJIIIIZZ().size());
        throw new RuntimeException(StringBuilderCache.release(sb6));
    }
}
