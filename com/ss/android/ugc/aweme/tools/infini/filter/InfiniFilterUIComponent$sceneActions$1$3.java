package com.ss.android.ugc.aweme.tools.infini.filter;

import X.C723980SLh;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniFilterUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniFilterUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, InfiniFilterUIComponent.class, "onHideAnimateEnd", "onHideAnimateEnd()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) this.receiver;
        if (CreationReviewerExtKt.p(infiniFilterUIComponent.getCreationData()) || C723980SLh.LIZ()) {
            infiniFilterUIComponent.hide();
        }
    }
}
