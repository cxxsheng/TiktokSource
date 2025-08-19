package com.relax.relaxframework;

import X.InterfaceC500170Jci;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class RxElementImpl implements InterfaceC500170Jci {
    public final long LIZ;
    public boolean LIZIZ;

    public final void LJFF() {
        if (RelaxFrameworkKt.LJFF == 0) {
            FeatureList feature = FeatureList.RendererDestroyElement;
            Intrinsics.checkNotNullParameter(feature, "feature");
            RelaxFrameworkKt.LJFF = 2;
        }
        if (RelaxFrameworkKt.LJFF == 2) {
            long j = this.LIZ;
            RelaxInstance.Companion.getClass();
            RelaxInstance.currentInstance.getRendererFunction().LJJJJL(j);
        }
    }

    public final void LJI(InterfaceC500170Jci interfaceC500170Jci) {
        if (interfaceC500170Jci != null) {
            LJ(interfaceC500170Jci);
        }
    }

    public final void LJIIIZ(Function0<? extends ArrayList<InterfaceC500170Jci>> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        LJII(children.invoke());
    }

    public final void LJ(InterfaceC500170Jci element) {
        Intrinsics.checkNotNullParameter(element, "element");
        long j = this.LIZ;
        long j2 = ((RxElementImpl) element).LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LIZJ(j, j2);
    }

    public final void LJIIIIZZ(RxElementImpl element) {
        Intrinsics.checkNotNullParameter(element, "element");
        long j = this.LIZ;
        long j2 = element.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJJJZ(j, j2);
    }

    public final void LJII(ArrayList<InterfaceC500170Jci> arrayList) {
        if (arrayList != null) {
            int i = 0;
            while (true) {
                IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
                int size = arrayList.size();
                Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
                if (i < size) {
                    InterfaceC500170Jci interfaceC500170Jci = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(interfaceC500170Jci, "(children)!![Int32.toInt(i)]");
                    LJ(interfaceC500170Jci);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public RxElementImpl(RxElementTagName tagName, long j) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = 0;
        this.LIZIZ = true;
        this.LIZ = j;
    }

    public final <T> void LJIIJ(T t2, Function1<? super T, Unit> refFn) {
        Intrinsics.checkNotNullParameter(refFn, "refFn");
        refFn.invoke(t2);
        RelaxFrameworkKt.LJJI(new ALambdaS547S0200000_22((Function1) refFn, this, (RxElementImpl) 164));
    }
}
