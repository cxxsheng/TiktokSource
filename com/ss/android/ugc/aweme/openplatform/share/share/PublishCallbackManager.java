package com.ss.android.ugc.aweme.openplatform.share.share;

import X.C0LHD;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishCallbackManager {
    public static final Lazy<PublishCallbackManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS309S0000000_12.get$arr$(347));
    public final HashMap<String, C0LHD> LIZ = new HashMap<>();

    public final C0LHD LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }
}
