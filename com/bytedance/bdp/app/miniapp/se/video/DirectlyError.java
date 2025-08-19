package com.bytedance.bdp.app.miniapp.se.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DirectlyError extends VideoProcessError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectlyError(String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
