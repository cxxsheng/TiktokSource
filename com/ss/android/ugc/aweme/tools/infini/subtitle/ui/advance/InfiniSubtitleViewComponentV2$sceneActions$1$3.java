package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniSubtitleWorkerComponent.class, "requestSubtitleAfterGetAuthKey", "requestSubtitleAfterGetAuthKey(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((InfiniSubtitleWorkerComponent) this.receiver).z0(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
