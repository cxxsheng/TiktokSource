package com.ss.android.ugc.aweme.c2feed.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("preview_refresh_dc")
/* loaded from: classes42.dex */
public final class PreviewAutoRefreshExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(92));

    public static boolean LIZ() {
        PreviewRefreshConfig previewRefreshConfig = (PreviewRefreshConfig) LIZ.getValue();
        if (previewRefreshConfig != null && previewRefreshConfig.getEnable() == 1) {
            return true;
        }
        return false;
    }
}
