package com.ss.android.ugc.aweme.im.service;

import X.C2214361Bep;
import X.InterfaceC1865410yXA;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* loaded from: classes43.dex */
public abstract class AbsFrequencyControl implements InterfaceC1865410yXA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 187));

    public abstract boolean LIZJ();

    public abstract boolean LIZLLL();

    public abstract int LJFF();

    @Override // X.InterfaceC1865410yXA
    public boolean LIZIZ() {
        if (this.LIZ.getValue() == null) {
            return LIZLLL();
        }
        if (LIZLLL() && LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1865410yXA
    public final void LIZ() {
        C2214361Bep c2214361Bep = (C2214361Bep) this.LIZ.getValue();
        if (c2214361Bep != null) {
            int iLJ = c2214361Bep.LJ() + 1;
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getMiscService().syncFrequencyControlSettings2Server(iLJ, CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(LJFF())));
            IImMiscService miscService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getMiscService();
            c2214361Bep.LJI(iLJ);
            miscService.setFrequencyControlSettings(CollectionsKt__CollectionsJVMKt.listOf(c2214361Bep));
        }
    }

    public final boolean LJ() {
        C2214361Bep c2214361Bep = (C2214361Bep) this.LIZ.getValue();
        if (c2214361Bep != null) {
            if (c2214361Bep.LJFF() == 1 && c2214361Bep.LJ() < c2214361Bep.LIZLLL()) {
                if (c2214361Bep.LIZIZ() != -1 && (System.currentTimeMillis() / 1000) - c2214361Bep.LIZJ() < c2214361Bep.LIZIZ()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
