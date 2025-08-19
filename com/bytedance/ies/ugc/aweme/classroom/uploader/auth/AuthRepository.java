package com.bytedance.ies.ugc.aweme.classroom.uploader.auth;

import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes14.dex */
public final class AuthRepository {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(75));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(74));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(77));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(76));

    public static Object LIZ(Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AuthRepository$getImageXUploadAuth$2(null), continuation);
    }

    public static Object LIZIZ(Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AuthRepository$getVideoUploadAuth$2(null), continuation);
    }
}
