package com.ss.android.ugc.aweme.framework.services.dyext;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes45.dex */
public class DeferredJob<R> {
    public Deferred<? extends Result<? extends R>> deferred;

    public final Deferred<Result<R>> getDeferred() {
        Deferred<? extends Result<? extends R>> deferred = this.deferred;
        if (deferred != null) {
            return deferred;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deferred");
        return null;
    }

    public final void setDeferred(Deferred<? extends Result<? extends R>> deferred) {
        Intrinsics.checkNotNullParameter(deferred, "<set-?>");
        this.deferred = deferred;
    }
}
