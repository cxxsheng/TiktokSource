package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GRP;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public AICreationComponent$sceneActions$1$1(Object obj) {
        super(1, obj, AICreationComponent.class, "backToRecord", "backToRecord(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        C0GRP c0grp = (C0GRP) ((AICreationComponent) this.receiver).a.LJIILIIL(null, C0GRP.class);
        if (c0grp != null) {
            c0grp.fr();
        }
    }
}
