package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$40 extends FunctionReferenceImpl implements Function0<Boolean> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$40(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "isSingleEditMode", "isSingleEditMode()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(Intrinsics.areEqual(((NewInfiniSubtitleViewComponent) this.receiver).h, "edit_single"));
    }
}
