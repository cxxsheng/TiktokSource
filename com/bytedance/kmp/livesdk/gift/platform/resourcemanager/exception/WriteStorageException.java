package com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception;

import X.C21215217tT;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class WriteStorageException extends BaseGetResourceException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteStorageException(C21215217tT request) {
        super(request);
        Intrinsics.checkNotNullParameter(request, "request");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteStorageException(String str, C21215217tT request) {
        super(str, request);
        Intrinsics.checkNotNullParameter(request, "request");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteStorageException(String str, Throwable th, C21215217tT request) {
        super(str, th, request);
        Intrinsics.checkNotNullParameter(request, "request");
    }
}
