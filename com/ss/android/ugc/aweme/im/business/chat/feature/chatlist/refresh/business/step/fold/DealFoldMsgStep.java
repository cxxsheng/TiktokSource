package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.fold;

import X.AbstractC1714170ubE;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1714240ubL;
import X.C582190Mli;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMMsgFoldConfigSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class DealFoldMsgStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 206));

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        return ABIMMsgFoldConfigSettings.LIZ();
    }

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C1713660uaP> it = copyOnWriteArrayListLJIIIIZZ.iterator();
        while (it.hasNext()) {
            C1713660uaP next = it.next();
            if (next instanceof C1714240ubL) {
                arrayList.add(next);
            }
        }
        C1713660uaP c1713660uaP = (C1713660uaP) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        if (c1713660uaP != null) {
            int i = ((C1714240ubL) c1713660uaP).LIZ;
            List list = LJII().LIZ;
            IMModuleTag iMModuleTag = IMModuleTag.FOLD_MSG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NoticeMsgFoldStep, process, messages = ");
            sb.append(list.size());
            sb.append(", refreshType = ");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C582190Mli c582190Mli = (C582190Mli) this.LJIIL.getValue();
            if (c582190Mli == null) {
                return new C1713620uaL<>(null, false, 3);
            }
            List listAl1 = c582190Mli.al1(LJI().k.getConversationId(), list);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NoticeMsgFoldStep, process, finalList = ");
            sb2.append(listAl1.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            list.clear();
            list.addAll(listAl1);
            return new C1713620uaL<>(null, false, 3);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getPrevStepData is null, check your code, class = ");
        sb3.append(C1714240ubL.class.getSimpleName());
        sb3.append(", size = ");
        sb3.append(LJIIIIZZ().size());
        throw new RuntimeException(StringBuilderCache.release(sb3));
    }
}
