package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.C719490S4a;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$20 extends FunctionReferenceImpl implements Function3<List<? extends UtteranceWithWords>, Float, Float, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$20(Object obj) {
        super(3, obj, C719490S4a.class, "addSubtitlesForNewFramework", "addSubtitlesForNewFramework(Ljava/util/List;FF)V", 0);
    }

    public final void invoke(List<UtteranceWithWords> p0, float f, float f2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C719490S4a) this.receiver).LIZIZ(p0, f, f2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends UtteranceWithWords> list, Float f, Float f2) {
        invoke((List<UtteranceWithWords>) list, f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }
}
