package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DslTemplateException extends BaseDslException {
    public DslTemplateException() {
        this("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DslTemplateException(String msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
