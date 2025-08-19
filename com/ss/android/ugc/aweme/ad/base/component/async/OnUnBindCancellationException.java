package com.ss.android.ugc.aweme.ad.base.component.async;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class OnUnBindCancellationException extends CancellationException {
    public final CoroutineScope coroutineScope;

    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public OnUnBindCancellationException(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
    }
}
