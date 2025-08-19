package com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception;

import X.C1899220zPh;
import X.C21215217tT;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkException extends BaseGetResourceException {
    public int errorCode;
    public C1899220zPh mDownloadRequest;

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Override // com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mDownloadRequest);
        sb.append('\n');
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(C21215217tT request, int i, C1899220zPh r) {
        super(request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(r, "r");
        this.errorCode = i;
        this.mDownloadRequest = r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(String str, C21215217tT request, int i, C1899220zPh r) {
        super(str, request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(r, "r");
        this.errorCode = i;
        this.mDownloadRequest = r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkException(String str, Throwable th, C21215217tT request, int i, C1899220zPh r) {
        super(str, th, request);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(r, "r");
        this.errorCode = i;
        this.mDownloadRequest = r;
    }
}
