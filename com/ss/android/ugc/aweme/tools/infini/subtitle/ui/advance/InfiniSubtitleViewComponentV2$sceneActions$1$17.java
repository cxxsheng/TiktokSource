package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$17 extends FunctionReferenceImpl implements Function1<List<? extends UtteranceWithWords>, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$17(Object obj) {
        super(1, obj, InfiniSubtitleDataComponent.class, "setRecognizeList", "setRecognizeList(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends UtteranceWithWords> list) {
        invoke2((List<UtteranceWithWords>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<UtteranceWithWords> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniSubtitleDataComponent infiniSubtitleDataComponent = (InfiniSubtitleDataComponent) this.receiver;
        infiniSubtitleDataComponent.getClass();
        if (infiniSubtitleDataComponent.A0()) {
            infiniSubtitleDataComponent.l = p0;
        } else {
            infiniSubtitleDataComponent.k = p0;
        }
    }
}
