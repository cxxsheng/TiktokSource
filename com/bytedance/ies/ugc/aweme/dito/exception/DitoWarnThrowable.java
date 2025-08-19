package com.bytedance.ies.ugc.aweme.dito.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoWarnThrowable extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoWarnThrowable(String msg, Throwable throwable) {
        super(msg, throwable);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
