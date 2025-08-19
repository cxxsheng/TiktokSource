package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedRefreshEndException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRefreshEndException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
