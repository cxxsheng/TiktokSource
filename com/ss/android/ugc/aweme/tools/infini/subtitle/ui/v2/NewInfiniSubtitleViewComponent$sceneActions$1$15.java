package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C1372400lhz;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$15(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "seekToSubtitleAt", "seekToSubtitleAt(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        UtteranceWithWords utteranceWithWords = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(newInfiniSubtitleViewComponent.Q0().np(), i);
        if (utteranceWithWords != null) {
            newInfiniSubtitleViewComponent.O0().tt0((utteranceWithWords.getStartTime() + 30) * 1000, C1372400lhz.LIZIZ.toString(), NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            newInfiniSubtitleViewComponent.setState(new ALambdaS913S0100000_29(utteranceWithWords, 1075));
        }
    }
}
