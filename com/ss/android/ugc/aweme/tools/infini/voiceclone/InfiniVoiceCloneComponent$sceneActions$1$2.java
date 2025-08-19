package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes44.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniVoiceCloneComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "recordAgain", "recordAgain()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer = infiniVoiceCloneComponent.v;
        if (voiceClonePreviewMusicPlayer != null) {
            voiceClonePreviewMusicPlayer.LIZIZ();
        }
        infiniVoiceCloneComponent.k.LIZ(CollectionsKt__CollectionsJVMKt.listOf(String.valueOf(infiniVoiceCloneComponent.p)), new ALambdaS932S0100000_48(infiniVoiceCloneComponent, 484), new ALambdaS1030S0100000_48(infiniVoiceCloneComponent, 35));
        infiniVoiceCloneComponent.z0();
        infiniVoiceCloneComponent.x0();
        infiniVoiceCloneComponent.setState(AFLambdaS407S0000000_48.get$arr$(175));
    }
}
