package com.bytedance.timon.network.trans.detect;

import X.C959170axU;
import com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class CommonDataCache implements ISensitiveContentCache {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(319));
    public final int LIZIZ;

    @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
    public final void LIZIZ(Object obj) {
    }

    @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
    public final List<Object> LJ() {
        return null;
    }

    public final CopyOnWriteArrayList<C959170axU> LJFF() {
        return (CopyOnWriteArrayList) this.LIZ.getValue();
    }

    @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
    public final List<C959170axU> LIZ() {
        return LJFF();
    }

    @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
    public final boolean LIZLLL() {
        return !LJFF().isEmpty();
    }

    public CommonDataCache(int i) {
        this.LIZIZ = i;
    }

    @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
    public final void LIZJ(C959170axU c959170axU) {
        if (LJFF().contains(c959170axU)) {
            LJFF().remove(c959170axU);
        }
        while (this.LIZIZ > 0 && LJFF().size() >= this.LIZIZ) {
            LJFF().remove(0);
        }
        LJFF().add(c959170axU);
    }
}
