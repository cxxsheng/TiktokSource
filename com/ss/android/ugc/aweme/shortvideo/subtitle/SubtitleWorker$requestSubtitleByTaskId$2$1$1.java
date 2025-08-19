package com.ss.android.ugc.aweme.shortvideo.subtitle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class SubtitleWorker$requestSubtitleByTaskId$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public SubtitleWorker$requestSubtitleByTaskId$2$1$1(Object obj) {
        super(1, obj, SubtitleWorker.class, "requestSubtitleAfterGetAuthKey", "requestSubtitleAfterGetAuthKey(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((SubtitleWorker) this.receiver).LIZ(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
