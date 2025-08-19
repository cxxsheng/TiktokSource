package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.base.step;

import X.AbstractC1714260ubN;
import X.AbstractC1714550ubq;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1714230ubK;
import X.C1714590ubu;
import X.C1714710uc6;
import X.C1714720uc7;
import X.InterfaceC1714580ubt;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsSubStepChain<S extends C1713660uaP, H extends C1714710uc6, P extends C1714720uc7> extends AbstractC1714550ubq<S, H, P> {
    public final List<InterfaceC1714580ubt<?>> LJFF = new ArrayList();
    public final List<InterfaceC1714580ubt<?>> LJI = new ArrayList();

    public abstract List<InterfaceC1714580ubt<?>> LJIILIIL();

    public boolean LJIILJJIL() {
        return this instanceof C1714230ubK;
    }

    public List<InterfaceC1714580ubt<?>> LJIIL() {
        return new ArrayList();
    }

    @Override // X.AbstractC1714550ubq, X.InterfaceC1714580ubt
    public final void LIZLLL() {
        Iterator<InterfaceC1714580ubt<?>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        Iterator<InterfaceC1714580ubt<?>> it2 = this.LJI.iterator();
        while (it2.hasNext()) {
            it2.next().LIZLLL();
        }
    }

    @Override // X.AbstractC1714550ubq
    public C1713620uaL<S> LJIIJ() {
        CopyOnWriteArrayList<C1713660uaP> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
        final AbstractC1714260ubN abstractC1714260ubN = this.LIZJ;
        if (abstractC1714260ubN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineHandler");
            abstractC1714260ubN = null;
        }
        final P pLJII = LJII();
        final List<C1714590ubu> list = this.LIZ;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pipelineInfoList");
            list = null;
        }
        if (LJIILL(this.LJFF, copyOnWriteArrayListLJIIIIZZ, abstractC1714260ubN, pLJII, list)) {
            return new C1713620uaL<>(null, true, 1);
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (!((ArrayList) this.LJI).isEmpty()) {
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(copyOnWriteArrayListLJIIIIZZ);
                NoticeSessionUtilsKt.runOnMain(this, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.base.step.AbsSubStepChain$process$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/refresh/base/step/AbsSubStepChain<TS;TH;TP;>;Ljava/util/concurrent/CopyOnWriteArrayList<LX/0uaP;>;LX/0ubN;TP;Ljava/util/List<LX/0ubu;>;)V */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        AbsSubStepChain.LJIILL(this.this$0.LJI, copyOnWriteArrayList, abstractC1714260ubN, pLJII, list);
                        return Unit.INSTANCE;
                    }
                });
            }
        } else if (!((ArrayList) this.LJI).isEmpty()) {
            LJIILL(this.LJI, new CopyOnWriteArrayList(copyOnWriteArrayListLJIIIIZZ), abstractC1714260ubN, pLJII, list);
        }
        return new C1713620uaL<>(null, LJIILJJIL(), 1);
    }

    @Override // X.AbstractC1714550ubq, X.InterfaceC1714580ubt
    public final void LIZ(List<C1714590ubu> pipelineInfoList) {
        Intrinsics.checkNotNullParameter(pipelineInfoList, "pipelineInfoList");
        Iterator<InterfaceC1714580ubt<?>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZ(pipelineInfoList);
        }
        Iterator<InterfaceC1714580ubt<?>> it2 = this.LJI.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ(pipelineInfoList);
        }
    }

    @Override // X.AbstractC1714550ubq, X.InterfaceC1714580ubt
    public final void LIZIZ(C1714710uc6 handlerContext) {
        Intrinsics.checkNotNullParameter(handlerContext, "handlerContext");
        super.LIZIZ(handlerContext);
        Iterator<T> it = LJIILIIL().iterator();
        while (it.hasNext()) {
            InterfaceC1714580ubt interfaceC1714580ubt = (InterfaceC1714580ubt) it.next();
            interfaceC1714580ubt.LIZIZ(handlerContext);
            ((ArrayList) this.LJFF).add(interfaceC1714580ubt);
        }
        Iterator<T> it2 = LJIIL().iterator();
        while (it2.hasNext()) {
            InterfaceC1714580ubt interfaceC1714580ubt2 = (InterfaceC1714580ubt) it2.next();
            interfaceC1714580ubt2.LIZIZ(handlerContext);
            ((ArrayList) this.LJI).add(interfaceC1714580ubt2);
        }
    }

    public static boolean LJIILL(List list, CopyOnWriteArrayList copyOnWriteArrayList, AbstractC1714260ubN abstractC1714260ubN, C1714720uc7 c1714720uc7, List list2) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC1714580ubt interfaceC1714580ubt = (InterfaceC1714580ubt) it.next();
            interfaceC1714580ubt.LIZJ(copyOnWriteArrayList, abstractC1714260ubN, c1714720uc7, list2);
            if (interfaceC1714580ubt.LJ()) {
                return true;
            }
        }
        return false;
    }
}
