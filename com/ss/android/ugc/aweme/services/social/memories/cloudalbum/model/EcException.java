package com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcException(String msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
