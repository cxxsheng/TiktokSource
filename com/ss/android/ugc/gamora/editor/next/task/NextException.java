package com.ss.android.ugc.gamora.editor.next.task;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NextException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NextException(String msg, Throwable error) {
        super(msg, error);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(error, "error");
    }
}
