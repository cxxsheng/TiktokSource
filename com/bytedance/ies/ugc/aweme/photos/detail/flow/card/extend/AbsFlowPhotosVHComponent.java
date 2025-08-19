package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.extend;

import X.C1072310dty;
import X.C1076210e0G;
import X.C1079290e5E;
import X.C506570Jn2;
import X.InterfaceC1074910dyA;
import X.InterfaceC1074920dyB;
import X.InterfaceC1074930dyC;
import X.InterfaceC1074990dyI;
import X.InterfaceC1078530e40;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.BasePhotosVH;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public abstract class AbsFlowPhotosVHComponent implements InterfaceC1074930dyC {
    public final InterfaceC1074910dyA LIZ;
    public final InterfaceC1078530e40 LIZIZ;
    public final ChainLifecycleOwner LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1074930dyC
    public final void onViewCreated() {
    }

    public final InterfaceC1074990dyI LIZLLL() {
        return this.LIZ.getViewContext();
    }

    public final C1072310dty LIZJ() {
        return this.LIZ.getDataContext().LIZ();
    }

    @Override // X.InterfaceC1074930dyC
    public void LIZ() {
        InterfaceC1074920dyB interfaceC1074920dyB = (InterfaceC1074920dyB) this.LIZLLL.getValue();
        interfaceC1074920dyB.m41().LJFF(this.LIZIZ, new C506570Jn2(new ALambdaS908S0100000_24(this, 17)));
        interfaceC1074920dyB.Sc0().LJFF(this.LIZIZ, new C506570Jn2(new ALambdaS908S0100000_24(this, 18)));
        interfaceC1074920dyB.C31().LJFF(this.LIZIZ, new C506570Jn2(new ALambdaS908S0100000_24(this, 19)));
    }

    public AbsFlowPhotosVHComponent(InterfaceC1074910dyA vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LIZ = vhContext;
        BasePhotosVH owner = vhContext.getOwner();
        this.LIZIZ = owner;
        this.LIZJ = C1076210e0G.LIZIZ(owner);
        this.LIZLLL = C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1074920dyB.class), new ALambdaS855S0100000_24(this, 24));
    }
}
