package com.bytedance.android.livesdk.revenue.network;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.AbstractMap;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ProxyRetrofitQueryMap extends AbstractMap<String, String> {
    public final Map<String, List<String>> a;
    public final Lazy b;

    @Override // kotlin.collections.AbstractMap
    public final Set<Map.Entry<String, String>> getEntries() {
        return (Set) this.b.getValue();
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return super.containsValue(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return super.get(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProxyRetrofitQueryMap(Map<String, ? extends List<String>> original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.a = original;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 10));
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return super.getOrDefault(obj, obj2);
    }
}
