package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniVoiceCloneComponent.class, "setRecordedDuration", "setRecordedDuration(I)V", 0);
    }

    public final void invoke(int i) {
        ((InfiniVoiceCloneComponent) this.receiver).i = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
