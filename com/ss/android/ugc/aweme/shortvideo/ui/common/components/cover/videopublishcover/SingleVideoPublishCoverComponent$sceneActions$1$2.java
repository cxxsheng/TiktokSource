package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SingleVideoPublishCoverComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public SingleVideoPublishCoverComponent$sceneActions$1$2(Object obj) {
        super(0, obj, SingleVideoPublishCoverComponent.class, "clickChooseCover", "clickChooseCover()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws Resources.NotFoundException {
        ((SingleVideoPublishCoverComponent) this.receiver).s0();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
        invoke2();
        return Unit.INSTANCE;
    }
}
