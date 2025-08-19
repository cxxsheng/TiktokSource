package com.ss.android.ugc.aweme.o.c2feed.core.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("c2_feed_disk_cache_opt")
/* loaded from: classes.dex */
public final class C2FeedDiskCacheOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((C2FeedDiskCacheOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskCacheOpt$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Lazy lazy = C2FeedDiskCacheOpt.LIZ;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_feed_disk_cache_opt", 31744, 0));
            }
            return Integer.valueOf(((Number) callScope.getCallResult().value).intValue());
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((C2FeedDiskCacheOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskCacheOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (C2FeedDiskCacheOpt.LIZ() != 1 && C2FeedDiskCacheOpt.LIZ() != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((C2FeedDiskCacheOpt$saveTimeOpt$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskCacheOpt$saveTimeOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (C2FeedDiskCacheOpt.LIZ() != 2 && C2FeedDiskCacheOpt.LIZ() != 3) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
