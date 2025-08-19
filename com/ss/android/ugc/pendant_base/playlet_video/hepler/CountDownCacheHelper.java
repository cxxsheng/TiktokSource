package com.ss.android.ugc.pendant_base.playlet_video.hepler;

import X.C1136590fZe;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountDownCacheHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(610));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(609));

    public static ConcurrentHashMap LIZ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static C1136590fZe LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (LIZ().containsKey(aid)) {
            return (C1136590fZe) LIZ().get(aid);
        }
        return null;
    }
}
