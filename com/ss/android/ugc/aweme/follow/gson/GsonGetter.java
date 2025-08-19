package com.ss.android.ugc.aweme.follow.gson;

import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GsonGetter {
    public static final Lazy LIZ;

    public static final Gson LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    static {
        new GsonGetter();
        LIZ = LazyKt__LazyJVMKt.lazy((GsonGetter$gson$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.follow.gson.GsonGetter$gson$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                return GsonHolder.LIZ().create();
            }
        });
    }
}
