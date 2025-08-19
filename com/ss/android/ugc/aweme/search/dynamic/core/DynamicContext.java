package com.ss.android.ugc.aweme.search.dynamic.core;

import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class DynamicContext {
    public final Context a;
    public final Lazy b;

    public DynamicContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(823));
    }

    public final <T> T LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) ((Map) this.b.getValue()).get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void LIZIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            ((Map) this.b.getValue()).put(key, obj);
        } else {
            if (!((Map) this.b.getValue()).containsKey(key)) {
                return;
            }
            ((Map) this.b.getValue()).remove(key);
        }
    }
}
