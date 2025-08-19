package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$16 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$16(Object obj) {
        super(1, obj, InfiniVoiceCloneComponent.class, "setIsLoading", "setIsLoading(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((InfiniVoiceCloneComponent) this.receiver).u = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
