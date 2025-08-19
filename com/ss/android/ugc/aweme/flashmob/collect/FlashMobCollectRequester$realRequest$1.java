package com.ss.android.ugc.aweme.flashmob.collect;

import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class FlashMobCollectRequester$realRequest$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public FlashMobCollectRequester$realRequest$1(Object obj) {
        super(0, obj, Disposable.class, "dispose", "dispose()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((Disposable) this.receiver).dispose();
    }
}
