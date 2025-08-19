package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FoldEvent extends NotThrowException {
    public FoldEvent() {
        this("FoldEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldEvent(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
