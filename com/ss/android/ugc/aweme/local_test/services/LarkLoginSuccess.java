package com.ss.android.ugc.aweme.local_test.services;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface LarkLoginSuccess {

    public static final class DefaultImpls {
        public static void onFailed(LarkLoginSuccess larkLoginSuccess, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        }
    }

    void onFailed(String str);

    void onSuccess();
}
