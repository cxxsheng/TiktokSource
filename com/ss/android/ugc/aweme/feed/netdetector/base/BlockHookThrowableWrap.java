package com.ss.android.ugc.aweme.feed.netdetector.base;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BlockHookThrowableWrap extends RuntimeException {
    public final Throwable realThrowable;

    public final Throwable getRealThrowable() {
        return this.realThrowable;
    }

    public BlockHookThrowableWrap(Throwable realThrowable) {
        Intrinsics.checkNotNullParameter(realThrowable, "realThrowable");
        this.realThrowable = realThrowable;
    }
}
