package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$7(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "requestSubtitlesTemplateList", "requestSubtitlesTemplateList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        ((TextTemplateEffectHelper) newInfiniSubtitleViewComponent.D.getValue()).LJII(AFLambdaS362S0000000_9.get$arr$(561), new ALambdaS913S0100000_29(newInfiniSubtitleViewComponent, 1073));
    }
}
