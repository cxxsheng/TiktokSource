package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.C719490S4a;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$22 extends FunctionReferenceImpl implements Function1<UtteranceWithWords, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$22(Object obj) {
        super(1, obj, C719490S4a.class, "refreshSubtitleContentByUUID", "refreshSubtitleContentByUUID(Lcom/ss/android/ugc/aweme/shortvideo/subtitle/UtteranceWithWords;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UtteranceWithWords utteranceWithWords) {
        invoke2(utteranceWithWords);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UtteranceWithWords p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C719490S4a) this.receiver).LJIIIZ(p0);
    }
}
