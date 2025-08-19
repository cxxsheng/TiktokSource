package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class OfgException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfgException(String errMsg) {
        super(errMsg);
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
    }
}
