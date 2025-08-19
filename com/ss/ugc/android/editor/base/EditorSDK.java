package com.ss.ugc.android.editor.base;

import X.C0SV7;
import X.C726170STs;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditorSDK {
    public static final Lazy<EditorSDK> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS315S0000000_17.get$arr$(433));
    public Context LIZ;
    public C726170STs LIZIZ;
    public boolean LIZJ;

    public final C0SV7 LIZIZ() {
        return LIZ().LIZJ;
    }

    public final C726170STs LIZ() {
        C726170STs c726170STs = this.LIZIZ;
        if (c726170STs != null) {
            return c726170STs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }
}
