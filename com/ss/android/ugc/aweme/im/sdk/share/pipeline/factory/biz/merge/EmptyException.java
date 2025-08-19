package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EmptyException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
