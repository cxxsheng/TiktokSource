package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$5(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "cancelCreateVoiceClone", "cancelCreateVoiceClone()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        Disposable disposable = infiniVoiceCloneComponent.l;
        if (disposable != null) {
            disposable.dispose();
        }
        infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(165));
    }
}
