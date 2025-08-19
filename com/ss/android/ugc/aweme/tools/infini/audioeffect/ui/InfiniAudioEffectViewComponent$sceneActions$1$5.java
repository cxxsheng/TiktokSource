package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$5(Object obj) {
        super(0, obj, InfiniVEApiComponentProxy.class, "clearAudioEffect", "clearAudioEffect()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((InfiniVEApiComponentProxy) this.receiver).LLZLLLL();
    }
}
