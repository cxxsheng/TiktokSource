package com.relax.relaxframework;

import X.C947860afF;
import X.C949590ai2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RxPageImpl extends RxElementImpl {
    public final Map<Integer, ArrayList<Function0<Unit>>> LIZJ;

    public final void LJIIJJI(int i) {
        ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RxPageImpl(PageWrapper pageWrapper) {
        long jLJJIII;
        RxElementTagName rxElementTagName = RxElementTagName.Page;
        if (pageWrapper != null) {
            jLJJIII = pageWrapper.rawRelaxPage();
        } else {
            RelaxInstance.Companion.getClass();
            jLJJIII = RelaxInstance.currentInstance.getRendererFunction().LJJIII();
        }
        super(rxElementTagName, jLJJIII);
        this.LIZJ = new LinkedHashMap();
        if (pageWrapper != null) {
            WeakReference weakReference = new WeakReference(this);
            Intrinsics.checkNotNull(pageWrapper);
            pageWrapper.setPagePhaseListener(new C949590ai2(new ALambdaS853S0100000_22(weakReference, (WeakReference<C947860afF>) 609), new ALambdaS853S0100000_22(weakReference, (WeakReference<C947860afF>) 610), new ALambdaS853S0100000_22(weakReference, (WeakReference<C947860afF>) 611)));
        }
    }
}
