package com.ss.android.ugc.aweme.im.innerstream.impl.extension;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AlreadyLoadingException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlreadyLoadingException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
