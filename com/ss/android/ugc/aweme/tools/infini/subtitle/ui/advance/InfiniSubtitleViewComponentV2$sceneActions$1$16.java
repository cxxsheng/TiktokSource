package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$16 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$16(Object obj) {
        super(0, obj, InfiniSubtitleDataComponent.class, "clearRecognizeList", "clearRecognizeList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniSubtitleDataComponent infiniSubtitleDataComponent = (InfiniSubtitleDataComponent) this.receiver;
        infiniSubtitleDataComponent.getClass();
        infiniSubtitleDataComponent.k = CollectionsKt__CollectionsKt.emptyList();
        infiniSubtitleDataComponent.l = CollectionsKt__CollectionsKt.emptyList();
    }
}
