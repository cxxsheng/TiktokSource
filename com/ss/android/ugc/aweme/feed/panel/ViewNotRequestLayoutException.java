package com.ss.android.ugc.aweme.feed.panel;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ViewNotRequestLayoutException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewNotRequestLayoutException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
