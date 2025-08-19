package com.ss.android.ugc.aweme.im.innerstream.impl.extension;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DeleteCheckException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteCheckException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
