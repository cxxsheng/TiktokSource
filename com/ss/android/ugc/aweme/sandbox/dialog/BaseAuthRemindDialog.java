package com.ss.android.ugc.aweme.sandbox.dialog;

import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BaseAuthRemindDialog {
    public final BaseScanAuthActivity LIZ;
    public final Lazy LIZIZ;

    public BaseAuthRemindDialog(BaseScanAuthActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 537));
    }
}
