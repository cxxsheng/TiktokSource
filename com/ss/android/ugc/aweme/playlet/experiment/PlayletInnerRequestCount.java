package com.ss.android.ugc.aweme.playlet.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("playlet_inner_request_count")
/* loaded from: classes22.dex */
public final class PlayletInnerRequestCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(455));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static int LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if ((iAwemeServiceLJIJI != null && iAwemeServiceLJIJI.getAwemeById(str) != null) || LIZ() <= 0) {
                return 0;
            }
            return LIZ();
        }
        if (LIZ() <= 0) {
            return 0;
        }
        return LIZ();
    }
}
