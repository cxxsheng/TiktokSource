package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.AbstractC1705740uNd;
import X.C0MQA;
import X.InterfaceC1710700uVd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CombineCellBuilder extends AbstractC1705740uNd {
    public final List<AbstractC1705740uNd> LIZJ;

    @Override // X.AbstractC1705740uNd
    public final void LIZ() {
        for (AbstractC1705740uNd abstractC1705740uNd : this.LIZJ) {
            abstractC1705740uNd.LIZ();
            ((ArrayList) this.LIZIZ).addAll(abstractC1705740uNd.LIZIZ);
        }
    }

    @Override // X.AbstractC1705740uNd
    public final List<InterfaceC1710700uVd<?>> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((AbstractC1705740uNd) it.next()).LIZIZ());
        }
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            C0MQA.LIZ(arrayList, new ALambdaS918S0100000_34(this, 532));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CombineCellBuilder(List<? extends AbstractC1705740uNd> subBuilders) {
        Intrinsics.checkNotNullParameter(subBuilders, "subBuilders");
        this.LIZJ = subBuilders;
    }
}
