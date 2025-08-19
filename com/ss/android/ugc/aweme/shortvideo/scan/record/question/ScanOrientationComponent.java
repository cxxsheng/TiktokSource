package com.ss.android.ugc.aweme.shortvideo.scan.record.question;

import X.C683990QlW;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684040Qlb;
import X.InterfaceC684520QmN;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.scan.record.orientation.OrientationManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanOrientationComponent extends LogicComponent<InterfaceC684040Qlb> implements InterfaceC684040Qlb, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public boolean b;
    public final Lazy c;
    public final ScanOrientationComponent d;
    public final C692300Qyv<C683990QlW> e;
    public final C692300Qyv f;
    public final C692300Qyv<Pair<Integer, Integer>> g;
    public final C692300Qyv h;

    @Override // X.InterfaceC684040Qlb
    public final C692300Qyv SO() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC684040Qlb
    public final C692300Qyv vI0() {
        return this.h;
    }

    @Override // X.InterfaceC684040Qlb
    public final void Ia() {
        if (this.b) {
            t0();
        }
        this.b = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (this.b) {
            t0();
        }
    }

    public final OrientationManager s0() {
        return (OrientationManager) this.c.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (this.b) {
            this.b = false;
            InterfaceC684520QmN interfaceC684520QmN = (InterfaceC684520QmN) s0().LIZ.getValue();
            if (interfaceC684520QmN != null) {
                interfaceC684520QmN.Ia();
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        InterfaceC684520QmN interfaceC684520QmN;
        super.onResume();
        if (this.b && (interfaceC684520QmN = (InterfaceC684520QmN) s0().LIZ.getValue()) != null) {
            interfaceC684520QmN.cb();
        }
    }

    public final void t0() {
        InterfaceC684520QmN interfaceC684520QmN = (InterfaceC684520QmN) s0().LIZ.getValue();
        if (interfaceC684520QmN != null) {
            interfaceC684520QmN.Ia();
        }
        this.g.LJFF(new Pair<>(0, 0));
        this.e.LJFF(new C683990QlW(true, true));
    }

    @Override // X.InterfaceC684040Qlb
    public final void cb() {
        this.b = true;
        OrientationManager orientationManagerS0 = s0();
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 599);
        orientationManagerS0.getClass();
        InterfaceC684520QmN interfaceC684520QmN = (InterfaceC684520QmN) orientationManagerS0.LIZ.getValue();
        if (interfaceC684520QmN != null) {
            interfaceC684520QmN.LIZIZ(aLambdaS900S0100000_16);
        }
        OrientationManager orientationManagerS02 = s0();
        ALambdaS900S0100000_16 aLambdaS900S0100000_162 = new ALambdaS900S0100000_16(this, 600);
        orientationManagerS02.getClass();
        InterfaceC684520QmN interfaceC684520QmN2 = (InterfaceC684520QmN) orientationManagerS02.LIZ.getValue();
        if (interfaceC684520QmN2 != null) {
            interfaceC684520QmN2.LIZ(aLambdaS900S0100000_162);
        }
        InterfaceC684520QmN interfaceC684520QmN3 = (InterfaceC684520QmN) s0().LIZ.getValue();
        if (interfaceC684520QmN3 != null) {
            interfaceC684520QmN3.cb();
        }
    }

    public ScanOrientationComponent(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(584));
        this.d = this;
        C692300Qyv<C683990QlW> c692300Qyv = new C692300Qyv<>(new C683990QlW(true, true));
        this.e = c692300Qyv;
        this.f = c692300Qyv;
        C692300Qyv<Pair<Integer, Integer>> c692300Qyv2 = new C692300Qyv<>(new Pair(0, 0));
        this.g = c692300Qyv2;
        this.h = c692300Qyv2;
    }
}
