package com.ss.android.ugc.aweme.profile.panda.network;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UserDefineNotSuccessException extends IPandaNetResult {
    public UserDefineNotSuccessException() {
        this("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDefineNotSuccessException(String msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
