package com.bytedance.android.livesdk.widget;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Break extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Break(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
