package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import X.C719490S4a;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$21 extends FunctionReferenceImpl implements Function2<List<? extends UtteranceWithWords>, List<? extends String>, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$21(Object obj) {
        super(2, obj, C719490S4a.class, "refreshCurrentSubtitleContent", "refreshCurrentSubtitleContent(Ljava/util/List;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends UtteranceWithWords> list, List<? extends String> list2) {
        invoke2((List<UtteranceWithWords>) list, (List<String>) list2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<UtteranceWithWords> p0, List<String> list) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C719490S4a) this.receiver).LJII(p0, list);
    }
}
