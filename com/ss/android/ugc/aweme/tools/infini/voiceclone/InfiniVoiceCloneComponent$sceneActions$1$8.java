package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes30.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InfiniVoiceCloneComponent.class, "stopRecord", "stopRecord(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((InfiniVoiceCloneComponent) this.receiver).B0(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
