package com.ss.android.ugc.aweme.discover.utils.actionrecord;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class ActionNet {
    public static final Lazy LIZ;
    public static final IActionApi LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(294));
        LIZ = lazy;
        LIZIZ = (IActionApi) ((IRetrofit) lazy.getValue()).create(IActionApi.class);
    }
}
