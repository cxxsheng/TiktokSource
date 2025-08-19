package com.bytedance.android.shopping.store.tabkit.events;

import com.bytedance.android.ec.store.api.ITabKitEventListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class TabKitEventCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(440));

    public static ITabKitEventListener LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!(!StringsKt__StringsKt.isBlank(id))) {
            return null;
        }
        return (ITabKitEventListener) ((ConcurrentHashMap) LIZ.getValue()).get(id);
    }
}
