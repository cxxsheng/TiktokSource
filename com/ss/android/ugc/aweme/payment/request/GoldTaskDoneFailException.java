package com.ss.android.ugc.aweme.payment.request;

import X.C0GAS;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GoldTaskDoneFailException extends Throwable {
    public final C0GAS res;

    public final C0GAS getRes() {
        return this.res;
    }

    public GoldTaskDoneFailException(C0GAS res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.res = res;
    }
}
