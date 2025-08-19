package com.ss.android.ugc.aweme.im.sdk.components.common.priority;

import X.AbstractC2386941IPh;
import X.C2386991IPm;
import X.InterfaceC2386981IPl;
import Y.AObjectS155S0100000_17;
import Y.AObjectS187S0100000_52;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.SortedSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PriorityVisibleWrapper {
    public static final C2386991IPm LIZJ = new Object() { // from class: X.1IPm
    };
    public final WeakReference<InterfaceC2386981IPl> LIZ;
    public final AbstractC2386941IPh LIZIZ;

    /* loaded from: classes17.dex */
    public static final class WrapperPoolViewModel extends ViewModel {
        public static final /* synthetic */ int b = 0;
        public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(702));
    }

    public final void LIZIZ(AbstractC2386941IPh abstractC2386941IPh) {
        if (abstractC2386941IPh != null && abstractC2386941IPh.compareTo(this.LIZIZ) == 0) {
            abstractC2386941IPh.getClass();
            LIZ(0);
        } else {
            LIZ(8);
        }
    }

    public final void LIZ(int i) {
        WeakReference<InterfaceC2386981IPl> weakReference;
        InterfaceC2386981IPl interfaceC2386981IPl;
        WeakReference<InterfaceC2386981IPl> weakReference2;
        InterfaceC2386981IPl interfaceC2386981IPl2;
        if ((i != 0 || (weakReference2 = this.LIZ) == null || (interfaceC2386981IPl2 = weakReference2.get()) == null || interfaceC2386981IPl2.getVisibility() != 0) && (weakReference = this.LIZ) != null && (interfaceC2386981IPl = weakReference.get()) != null) {
            interfaceC2386981IPl.setVisibility(i, false);
        }
    }

    public final void LIZJ(int i) {
        PriorityVisibleWrapper priorityVisibleWrapper;
        WeakReference<InterfaceC2386981IPl> weakReference;
        InterfaceC2386981IPl interfaceC2386981IPl;
        PriorityVisibleWrapper priorityVisibleWrapper2;
        WeakReference<PriorityVisibleWrapper> weakReference2;
        PriorityVisibleWrapper priorityVisibleWrapper3;
        WeakReference<InterfaceC2386981IPl> weakReference3;
        InterfaceC2386981IPl interfaceC2386981IPl2;
        WeakReference<PriorityVisibleWrapper> weakReference4;
        PriorityVisibleWrapper priorityVisibleWrapper4;
        if (i != 0) {
            if (i != 8) {
                LIZ(i);
                return;
            }
            LIZ(i);
            AbstractC2386941IPh abstractC2386941IPh = this.LIZIZ;
            PriorityManager priorityManagerLf = abstractC2386941IPh.b.lf(abstractC2386941IPh.getClass());
            if (priorityManagerLf == null || ((SortedSet) priorityManagerLf.LJ.getValue()).isEmpty()) {
                return;
            }
            AbstractC2386941IPh abstractC2386941IPh2 = (AbstractC2386941IPh) ((SortedSet) priorityManagerLf.LJ.getValue()).last();
            if (abstractC2386941IPh2 != null && (weakReference4 = abstractC2386941IPh2.c) != null && (priorityVisibleWrapper4 = weakReference4.get()) != null) {
                priorityVisibleWrapper4.LIZJ(0);
            }
            ((SortedSet) priorityManagerLf.LJ.getValue()).remove(abstractC2386941IPh2);
            return;
        }
        WeakReference<InterfaceC2386981IPl> weakReference5 = this.LIZ;
        if (weakReference5 == null || weakReference5.get() == null) {
            return;
        }
        AbstractC2386941IPh abstractC2386941IPh3 = this.LIZIZ;
        abstractC2386941IPh3.getClass();
        abstractC2386941IPh3.c = new WeakReference<>(this);
        AObjectS187S0100000_52 aObjectS187S0100000_52 = new AObjectS187S0100000_52(this, 14);
        PriorityManager priorityManagerLf2 = abstractC2386941IPh3.b.lf(abstractC2386941IPh3.getClass());
        if (priorityManagerLf2 == null) {
            return;
        }
        AbstractC2386941IPh abstractC2386941IPh4 = (AbstractC2386941IPh) ((LiveData) priorityManagerLf2.LIZJ.getValue()).getValue();
        if (abstractC2386941IPh4 == null || (weakReference2 = abstractC2386941IPh4.c) == null || (priorityVisibleWrapper3 = weakReference2.get()) == null || (weakReference3 = priorityVisibleWrapper3.LIZ) == null || (interfaceC2386981IPl2 = weakReference3.get()) == null || interfaceC2386981IPl2.getVisibility() != 0) {
            abstractC2386941IPh4 = new AbstractC2386941IPh(priorityManagerLf2.LIZIZ) { // from class: X.1IPi
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(Float.MIN_VALUE, provider);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                }
            };
        }
        if (abstractC2386941IPh4.compareTo(abstractC2386941IPh3) < 0) {
            WeakReference<PriorityVisibleWrapper> weakReference6 = abstractC2386941IPh3.c;
            if (weakReference6 != null && (priorityVisibleWrapper2 = weakReference6.get()) != null) {
                priorityVisibleWrapper2.LIZ(0);
            }
            WeakReference<PriorityVisibleWrapper> weakReference7 = abstractC2386941IPh3.c;
            if (weakReference7 != null && (priorityVisibleWrapper = weakReference7.get()) != null && (weakReference = priorityVisibleWrapper.LIZ) != null && (interfaceC2386981IPl = weakReference.get()) != null && interfaceC2386981IPl.getVisibility() == 0) {
                ((LiveData) priorityManagerLf2.LIZJ.getValue()).setValue(abstractC2386941IPh3);
            }
        }
        ((HashSet) priorityManagerLf2.LIZLLL.getValue()).add(aObjectS187S0100000_52);
        if (((LiveData) priorityManagerLf2.LIZJ.getValue()).hasObservers()) {
            return;
        }
        ((LiveData) priorityManagerLf2.LIZJ.getValue()).observe(priorityManagerLf2.LIZ, new AObjectS155S0100000_17(priorityManagerLf2, 227));
    }

    public PriorityVisibleWrapper(InterfaceC2386981IPl interfaceC2386981IPl, AbstractC2386941IPh abstractC2386941IPh) {
        this.LIZ = new WeakReference<>(interfaceC2386981IPl);
        this.LIZIZ = abstractC2386941IPh;
    }
}
