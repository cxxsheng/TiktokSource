package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$3(Object obj) {
        super(1, obj, ImagesPublishCoverComponent.class, "updateCoverIndexByUser", "updateCoverIndexByUser(I)V", 0);
    }

    public final void invoke(int i) {
        ((ImagesPublishCoverComponent) this.receiver).c1(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
