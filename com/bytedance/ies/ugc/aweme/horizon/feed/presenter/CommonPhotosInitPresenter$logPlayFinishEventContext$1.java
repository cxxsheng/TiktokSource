package com.bytedance.ies.ugc.aweme.horizon.feed.presenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes28.dex */
public /* synthetic */ class CommonPhotosInitPresenter$logPlayFinishEventContext$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public CommonPhotosInitPresenter$logPlayFinishEventContext$1(Object obj) {
        super(1, obj, CommonPhotosInitPresenter.class, "logPhotosPlayFinishEvent", "logPhotosPlayFinishEvent(J)V", 0);
    }

    public final void invoke(long j) {
        ((CommonPhotosInitPresenter) this.receiver).Z(j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }
}
