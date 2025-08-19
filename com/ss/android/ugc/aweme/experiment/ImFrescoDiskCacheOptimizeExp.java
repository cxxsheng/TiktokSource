package com.ss.android.ugc.aweme.experiment;

import X.C1893980zHF;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("im_fresco_disk_cache_optimize")
/* loaded from: classes32.dex */
public final class ImFrescoDiskCacheOptimizeExp {

    @Group(isDefault = true, value = "对照组:默认不启用IM磁盘缓存")
    public static final C1893980zHF LIZ = new C1893980zHF(false, 0, 0, 0);
    public static final Lazy LIZIZ;

    static {
        new C1893980zHF(true, 100, 400, 700);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(462));
    }
}
