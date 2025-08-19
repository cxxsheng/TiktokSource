package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "clickRecordBtn", "clickRecordBtn()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        if (infiniVoiceCloneComponent.getState().LIZ) {
            infiniVoiceCloneComponent.B0(false);
        } else {
            infiniVoiceCloneComponent.s0();
        }
    }
}
