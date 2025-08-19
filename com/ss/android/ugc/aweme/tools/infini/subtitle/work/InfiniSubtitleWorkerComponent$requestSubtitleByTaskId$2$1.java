package com.ss.android.ugc.aweme.tools.infini.subtitle.work;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class InfiniSubtitleWorkerComponent$requestSubtitleByTaskId$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniSubtitleWorkerComponent$requestSubtitleByTaskId$2$1(Object obj) {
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
