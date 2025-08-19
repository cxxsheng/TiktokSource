package com.bytedance.bdp.serviceapi.defaults.permission;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpPermissionResult {
    public final boolean deniedAndNeverAsk;
    public final String permission;
    public final ResultType resultType;

    public enum ResultType {
        GRANTED,
        DENIED,
        NOT_FOUND
    }

    public BdpPermissionResult(ResultType resultType, String permission, boolean z) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.resultType = resultType;
        this.permission = permission;
        this.deniedAndNeverAsk = z;
    }
}
