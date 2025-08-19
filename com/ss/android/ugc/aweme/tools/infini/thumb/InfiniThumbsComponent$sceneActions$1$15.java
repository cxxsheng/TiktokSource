package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C0UC9;
import X.C772590UCg;
import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniThumbsComponent$sceneActions$1$15(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onCenterAnimEnd", "onCenterAnimEnd(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        if (z) {
            if (infiniThumbsComponent.C == null) {
                infiniThumbsComponent.C = new C772590UCg("btm_bar", SystemClock.elapsedRealtime());
            }
            C0UC9 c0uc9 = (C0UC9) infiniThumbsComponent.p.getValue(infiniThumbsComponent, InfiniThumbsComponent.V[11]);
            if (c0uc9 != null) {
                C772590UCg c772590UCg = infiniThumbsComponent.C;
                Intrinsics.checkNotNull(c772590UCg);
                c0uc9.z51(c772590UCg);
                return;
            }
            return;
        }
        infiniThumbsComponent.getClass();
    }
}
