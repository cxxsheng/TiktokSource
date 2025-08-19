package com.ss.android.ugc.aweme.detail.arch;

import android.app.Activity;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedRouterKt {
    public static final Lazy<DetailFeedParam> LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(activity, 155));
    }
}
