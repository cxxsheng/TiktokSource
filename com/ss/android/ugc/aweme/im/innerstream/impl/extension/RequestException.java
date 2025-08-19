package com.ss.android.ugc.aweme.im.innerstream.impl.extension;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RequestException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
