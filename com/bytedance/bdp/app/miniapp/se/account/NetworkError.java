package com.bytedance.bdp.app.miniapp.se.account;

import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NetworkError extends GetIdentityInfoError {
    public final ErrorInfo errorInfo;

    public final ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkError(ErrorInfo errorInfo) {
        super("network error");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.errorInfo = errorInfo;
    }
}
