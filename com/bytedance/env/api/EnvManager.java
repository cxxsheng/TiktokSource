package com.bytedance.env.api;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class EnvManager {
    public static final Companion Companion = new Companion();
    public static final Lazy apiImpl$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(12));

    @JvmStatic
    public static final EnvManagerApi getService() {
        return Companion.getService();
    }

    public static final class Companion {
        @JvmStatic
        public final EnvManagerApi getService() {
            return (EnvManagerApi) EnvManager.apiImpl$delegate.getValue();
        }
    }
}
