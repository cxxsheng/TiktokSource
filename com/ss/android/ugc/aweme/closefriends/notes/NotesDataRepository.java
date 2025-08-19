package com.ss.android.ugc.aweme.closefriends.notes;

import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NotesDataRepository<V> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(181));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(180));

    public final ConcurrentHashSet<V> LIZIZ() {
        return (ConcurrentHashSet) this.LIZIZ.getValue();
    }

    public final ConcurrentHashMap<String, V> LIZJ() {
        return (ConcurrentHashMap) this.LIZ.getValue();
    }

    public final V LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZJ().get(key);
    }
}
