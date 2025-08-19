package com.ss.android.ugc.tools.service.impl;

import X.C0S1Y;
import X.C2313301Fa1;
import X.InterfaceC701290RWa;
import com.ss.android.ugc.tools.launcher.Cukaie;
import com.ss.android.ugc.tools.service.ICreativexLibApiModelService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public final class CreativexLibApiModelServiceImpl implements ICreativexLibApiModelService {
    public static volatile CreativexLibApiModelServiceImpl LIZ;

    public static CreativexLibApiModelServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (CreativexLibApiModelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CreativexLibApiModelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiModelService
    public final Function1<InterfaceC701290RWa, Unit> LIZ() {
        C2313301Fa1 c2313301Fa1LIZ = Cukaie.LIZ();
        c2313301Fa1LIZ.LIZLLL();
        return c2313301Fa1LIZ.LIZ;
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiModelService
    public final Function1<InterfaceC701290RWa, Unit> LIZIZ() {
        C2313301Fa1 c2313301Fa1LIZ = Cukaie.LIZ();
        c2313301Fa1LIZ.LIZLLL();
        return c2313301Fa1LIZ.LIZIZ;
    }

    @Override // com.ss.android.ugc.tools.service.ICreativexLibApiModelService
    public final Function1<C0S1Y, Unit> LIZJ() {
        C2313301Fa1 c2313301Fa1LIZ = Cukaie.LIZ();
        c2313301Fa1LIZ.LIZLLL();
        return c2313301Fa1LIZ.LIZJ;
    }
}
