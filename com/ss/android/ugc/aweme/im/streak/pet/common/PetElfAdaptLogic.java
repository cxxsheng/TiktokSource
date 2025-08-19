package com.ss.android.ugc.aweme.im.streak.pet.common;

import X.C1747580vT7;
import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class PetElfAdaptLogic extends RipsServiceLogic {
    public final List<C1747580vT7> c;

    public abstract List<C1747580vT7> LJIILLIIL(InjectionAware injectionAware);

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onBootFinished() {
        super.onBootFinished();
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        List<C1747580vT7> listLJIILLIIL = LJIILLIIL(getInjectionAware());
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(listLJIILLIIL);
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetElfAdaptLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onHidden(boolean z) {
        super.onHidden(z);
        Iterator<C1747580vT7> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }
}
