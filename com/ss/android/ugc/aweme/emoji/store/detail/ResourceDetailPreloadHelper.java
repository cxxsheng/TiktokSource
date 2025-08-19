package com.ss.android.ugc.aweme.emoji.store.detail;

import android.util.LruCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class ResourceDetailPreloadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(78));

    public static void LIZ(Long l) {
        if (l != null) {
            l.longValue();
            ((LruCache) LIZ.getValue()).remove(l);
        }
    }
}
