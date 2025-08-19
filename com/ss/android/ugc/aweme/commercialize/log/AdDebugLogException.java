package com.ss.android.ugc.aweme.commercialize.log;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdDebugLogException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdDebugLogException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
