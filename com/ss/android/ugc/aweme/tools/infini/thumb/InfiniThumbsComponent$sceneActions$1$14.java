package com.ss.android.ugc.aweme.tools.infini.thumb;

import X.C0UCF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniThumbsComponent$sceneActions$1$14(Object obj) {
        super(1, obj, InfiniThumbsComponent.class, "onCenterAnimStart", "onCenterAnimStart(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        if (z) {
            C0UCF c0ucf = (C0UCF) infiniThumbsComponent.r.getValue(infiniThumbsComponent, InfiniThumbsComponent.V[13]);
            if (c0ucf != null) {
                c0ucf.A60();
                return;
            }
            return;
        }
        infiniThumbsComponent.getClass();
    }
}
