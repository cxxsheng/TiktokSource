package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GRP;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InspireUIComponent$sceneActions$1$1(Object obj) {
        super(1, obj, InspireUIComponent.class, "backToRecord", "backToRecord(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        C0GRP c0grp = (C0GRP) ((InspireUIComponent) this.receiver).a.LJIILIIL(null, C0GRP.class);
        if (c0grp != null) {
            c0grp.fr();
        }
    }
}
