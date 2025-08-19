package com.ss.android.ugc.aweme.framework.services.dyext;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use com.ss.android.ugc.aweme.framework.services.dyext.AsyncServiceCaller")
/* loaded from: classes47.dex */
public class AsyncResult<R> {
    public AsyncResult<R> onComplete(Function1<? super Result<? extends R>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this;
    }

    public AsyncResult<R> onFailure(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this;
    }

    public AsyncResult<R> onSuccess(Function1<? super R, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "onFailure(action)", imports = {}))
    public final AsyncResult<R> onError(Function1<? super Throwable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        onFailure(action);
        return this;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "onComplete(action)", imports = {}))
    public final AsyncResult<R> onResult(Function1<? super Result<? extends R>, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        onComplete(action);
        return this;
    }
}
