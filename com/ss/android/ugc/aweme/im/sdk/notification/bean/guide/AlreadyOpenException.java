package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlreadyOpenException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlreadyOpenException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
