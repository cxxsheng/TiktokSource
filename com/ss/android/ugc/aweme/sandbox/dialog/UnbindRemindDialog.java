package com.ss.android.ugc.aweme.sandbox.dialog;

import com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UnbindRemindDialog {
    public final DebugSettingActivity LIZ;
    public final Lazy LIZIZ;

    public UnbindRemindDialog(DebugSettingActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 374));
    }
}
