package com.ss.android.ugc.aweme.framework.services.dyext.impl;

import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImmediateAsyncResult<R> extends AsyncResult<R> {
    public final R result;

    public ImmediateAsyncResult(R r) {
        this.result = r;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult
    public AsyncResult<R> onSuccess(Function1<? super R, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this.result);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult
    public AsyncResult<R> onComplete(Function1<? super Result<? extends R>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        R r = this.result;
        Result.m1866constructorimpl(r);
        action.invoke(Result.m1865boximpl(r));
        return this;
    }
}
