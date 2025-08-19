package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class NotThrowException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotThrowException(String msg) {
        super(msg, null, false, false);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
