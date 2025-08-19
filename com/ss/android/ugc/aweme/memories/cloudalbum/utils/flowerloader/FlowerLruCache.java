package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C1G59;
import X.C418110GKw;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class FlowerLruCache {
    public final String LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    static {
        Reflection.getOrCreateKotlinClass(FlowerLruCache.class).getSimpleName();
    }

    public final Map<String, Object> LIZJ() {
        return (Map) this.LIZLLL.getValue();
    }

    public final void LIZIZ() {
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "ec", "clear lru cache map");
        Iterator<Map.Entry<String, Object>> it = LIZJ().entrySet().iterator();
        while (it.hasNext()) {
            ((Keva) this.LIZJ.getValue()).erase(it.next().getKey());
        }
        LIZJ().clear();
    }

    public FlowerLruCache(String kevaRepo, int i) {
        Intrinsics.checkNotNullParameter(kevaRepo, "kevaRepo");
        this.LIZ = kevaRepo;
        this.LIZIZ = i;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 383));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 384));
    }

    public final void LIZ(String key, String path) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        if (LIZJ().containsKey(key)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FlowerLruCache$add$1(this, key, path, null), 2, null);
    }
}
