package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class Event extends NotThrowException {
    public Event() {
        this("Chain Event NotThrowException");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Event(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
