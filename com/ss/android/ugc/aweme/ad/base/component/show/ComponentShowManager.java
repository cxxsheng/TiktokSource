package com.ss.android.ugc.aweme.ad.base.component.show;

import X.C146D;
import X.InterfaceC21422818lr;
import X.InterfaceC21423018lt;
import X.InterfaceC944300aZV;
import X.InterfaceC944310aZW;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ComponentShowManager implements InterfaceC944300aZV {
    public final C146D LIZ;
    public final InterfaceC21423018lt LIZIZ;
    public final InterfaceC944310aZW LIZJ;
    public final Set<InterfaceC21422818lr> LIZLLL;

    @Override // X.InterfaceC944300aZV
    public final void LIZIZ() {
        Iterator<InterfaceC21422818lr> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC944300aZV
    public final void LIZ() {
        this.LIZLLL.addAll(this.LIZIZ.LJJ());
        if (this.LIZLLL.isEmpty()) {
            return;
        }
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 36);
        for (InterfaceC21422818lr interfaceC21422818lr : this.LIZLLL) {
            interfaceC21422818lr.LIZ(this.LIZ, new ALambdaS569S0200000_44((Function1) aLambdaS928S0100000_44, (Function1<? super InterfaceC21422818lr, Unit>) interfaceC21422818lr, (InterfaceC21422818lr) 8));
        }
    }

    public ComponentShowManager(C146D provider, InterfaceC21423018lt component, InterfaceC944310aZW componentEnum) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentEnum, "componentEnum");
        this.LIZ = provider;
        this.LIZIZ = component;
        this.LIZJ = componentEnum;
        this.LIZLLL = new LinkedHashSet();
    }
}
