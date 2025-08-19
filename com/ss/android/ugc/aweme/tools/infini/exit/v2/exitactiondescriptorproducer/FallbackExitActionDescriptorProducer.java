package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import X.C1385760m3X;
import X.C2397811In2;
import X.InterfaceC1385860m3h;
import X.InterfaceC2397861In7;
import X.InterfaceC680210QfQ;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class FallbackExitActionDescriptorProducer implements InterfaceC1385860m3h, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC2397861In7 b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1385860m3h
    public final C1385760m3X LIZ(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        return C1385760m3X.LIZ(((C2397811In2) this.c.getValue()).LIZJ(anchorView), "FallbackExitActionDescriptorProducer", null, null, 13);
    }

    public FallbackExitActionDescriptorProducer(ObjectContainer diContainer, InterfaceC2397861In7 dialogAbility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        this.a = diContainer;
        this.b = dialogAbility;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 93));
    }
}
