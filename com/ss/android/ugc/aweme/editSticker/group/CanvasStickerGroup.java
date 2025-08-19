package com.ss.android.ugc.aweme.editSticker.group;

import X.C509210JrI;
import X.C763070Tpm;
import X.InterfaceC1921570zzk;
import X.InterfaceC1921580zzl;
import X.InterfaceC727550SZa;
import X.InterfaceC739630St4;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CanvasStickerGroup implements InterfaceC739630St4 {
    public final Lifecycle LIZ;
    public final List<InterfaceC1921570zzk> LIZIZ;
    public InterfaceC1921580zzl LIZJ;
    public InterfaceC727550SZa LIZLLL;

    @Override // X.InterfaceC739630St4
    public final InterfaceC727550SZa LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC739630St4
    public final void setup() {
        InterfaceC1921580zzl interfaceC1921580zzl = this.LIZJ;
        if (interfaceC1921580zzl != null) {
            interfaceC1921580zzl.LIZJ().observe(new LifecycleOwner() { // from class: X.0zzm
                @Override // androidx.lifecycle.LifecycleOwner
                public final Lifecycle getLifecycle() {
                    return this.a.LIZ;
                }
            }, new C509210JrI(new ALambdaS922S0100000_38(this, 273)));
            interfaceC1921580zzl.LIZIZ().observe(new LifecycleOwner() { // from class: X.0zzn
                @Override // androidx.lifecycle.LifecycleOwner
                public final Lifecycle getLifecycle() {
                    return this.a.LIZ;
                }
            }, new C509210JrI(new ALambdaS922S0100000_38(this, 274)));
            interfaceC1921580zzl.LIZ().observe(new LifecycleOwner() { // from class: X.0zzo
                @Override // androidx.lifecycle.LifecycleOwner
                public final Lifecycle getLifecycle() {
                    return this.a.LIZ;
                }
            }, new C509210JrI(new ALambdaS922S0100000_38(this, 275)));
        }
    }

    @Override // X.InterfaceC739630St4
    public final void I0(C763070Tpm director) {
        Intrinsics.checkNotNullParameter(director, "director");
        this.LIZJ = director;
    }

    @Override // X.InterfaceC739630St4
    public final void H0(InterfaceC1921570zzk performer) {
        Intrinsics.checkNotNullParameter(performer, "performer");
        performer.LIZJ(this);
        ((ArrayList) this.LIZIZ).add(performer);
    }

    public CanvasStickerGroup(Lifecycle _lifecycle) {
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        this.LIZ = _lifecycle;
        this.LIZIZ = new ArrayList();
    }

    @Override // X.InterfaceC739630St4
    public final void J0(InterfaceC727550SZa interfaceC727550SZa) {
        this.LIZLLL = interfaceC727550SZa;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1921570zzk) it.next()).LIZIZ();
        }
    }
}
