package com.bytedance.bdturing.setting;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class DefaultSettings {
    public static final Lazy LIZ;
    public static final JSONObject LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(36));
        LIZ = lazy;
        LIZIZ = new JSONObject((String) lazy.getValue());
    }
}
