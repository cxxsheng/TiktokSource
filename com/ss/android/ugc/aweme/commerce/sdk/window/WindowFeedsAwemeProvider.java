package com.ss.android.ugc.aweme.commerce.sdk.window;

import com.bytedance.android.shopping.api.window.AwemeLoadMoreFetcher;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowFeedsAwemeProvider {
    public final AwemeLoadMoreFetcher LIZ;
    public final Gson LIZIZ;
    public final Lazy LIZJ;

    public WindowFeedsAwemeProvider(AwemeLoadMoreFetcher awemeFetcher) {
        Intrinsics.checkNotNullParameter(awemeFetcher, "awemeFetcher");
        this.LIZ = awemeFetcher;
        this.LIZIZ = new Gson();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 910));
    }
}
