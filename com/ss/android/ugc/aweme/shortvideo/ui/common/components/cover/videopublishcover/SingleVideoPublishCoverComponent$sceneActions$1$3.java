package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.C0TMB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SingleVideoPublishCoverComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SingleVideoPublishCoverComponent$sceneActions$1$3(Object obj) {
        super(1, obj, SingleVideoPublishCoverComponent.class, "resetEditorContainerHeight", "resetEditorContainerHeight(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        C0TMB c0tmbI0 = ((SingleVideoPublishCoverComponent) this.receiver).I0();
        if (c0tmbI0 != null) {
            c0tmbI0.P51(i);
        }
    }
}
