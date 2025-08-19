package com.ss.android.ugc.aweme.search;

import X.C885590Yhu;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ParamsBundle implements Serializable {
    public static final C885590Yhu Companion = new Object() { // from class: X.0Yhu
    };
    public final Lazy mParams$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(805));

    public final void clear() {
        ((Map) this.mParams$delegate.getValue()).clear();
    }

    public final <T> T get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) ((Map) this.mParams$delegate.getValue()).get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T> T get(Class<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String canonicalName = key.getCanonicalName();
        if (canonicalName == null) {
            return null;
        }
        Map map = (Map) this.mParams$delegate.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.ss.android.ugc.aweme.utils.ParamsBundle:");
        sb.append(canonicalName);
        T t2 = (T) map.get(StringBuilderCache.release(sb));
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T> T get(String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t3 = (T) get(key);
        if (t3 != null) {
            return t3;
        }
        return t2;
    }

    public final <T> void put(String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Map) this.mParams$delegate.getValue()).put(key, t2);
    }

    public final <T> T get(Class<T> key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t3 = (T) get(key);
        if (t3 != null) {
            return t3;
        }
        return t2;
    }

    public final <T> void put(Class<T> key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        String canonicalName = key.getCanonicalName();
        if (canonicalName != null) {
            Map map = (Map) this.mParams$delegate.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.ss.android.ugc.aweme.utils.ParamsBundle:");
            sb.append(canonicalName);
            map.put(StringBuilderCache.release(sb), t2);
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can't be the key of ParamBundle");
    }
}
