package com.ss.android.ugc.aweme.ai.repo;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class AiSearchRepo {
    public static final Lazy<IRetrofit> LIZ;
    public static final IAiSearchAPi LIZIZ;

    static {
        Lazy<IRetrofit> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(24));
        LIZ = lazy;
        LIZIZ = (IAiSearchAPi) lazy.getValue().create(IAiSearchAPi.class);
    }
}
