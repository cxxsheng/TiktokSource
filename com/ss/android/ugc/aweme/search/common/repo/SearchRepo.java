package com.ss.android.ugc.aweme.search.common.repo;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchRepo {
    public static final Lazy<IRetrofit> LIZ;
    public static final ISearchAPi LIZIZ;
    public static final Lazy<IRetrofit> LIZJ;
    public static final IMallSearchAPi LIZLLL;

    static {
        Lazy<IRetrofit> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(674));
        LIZ = lazy;
        LIZIZ = (ISearchAPi) lazy.getValue().create(ISearchAPi.class);
        Lazy<IRetrofit> lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(673));
        LIZJ = lazy2;
        LIZLLL = (IMallSearchAPi) lazy2.getValue().create(IMallSearchAPi.class);
    }
}
