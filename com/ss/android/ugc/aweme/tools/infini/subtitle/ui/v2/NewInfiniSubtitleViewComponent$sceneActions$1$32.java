package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$32 extends FunctionReferenceImpl implements Function1<UtteranceWithWords, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$32(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "deleteSubtitleOnMultiEdit", "deleteSubtitleOnMultiEdit(Lcom/ss/android/ugc/aweme/shortvideo/subtitle/UtteranceWithWords;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UtteranceWithWords utteranceWithWords) {
        invoke2(utteranceWithWords);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UtteranceWithWords p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.g = true;
        newInfiniSubtitleViewComponent.Q0().lE0(p0);
        newInfiniSubtitleViewComponent.I0().I0(p0);
        newInfiniSubtitleViewComponent.setState(new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent, 1063));
    }
}
