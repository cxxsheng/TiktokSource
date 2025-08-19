package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CancelEvent extends NotThrowException {
    public CancelEvent() {
        this("Canceled");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelEvent(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
