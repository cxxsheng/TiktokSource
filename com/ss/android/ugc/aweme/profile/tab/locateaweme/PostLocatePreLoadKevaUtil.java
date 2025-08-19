package com.ss.android.ugc.aweme.profile.tab.locateaweme;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.experiment.DeleteLocateLimit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class PostLocatePreLoadKevaUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(506));

    public static boolean LIZ() {
        if (((Boolean) DeleteLocateLimit.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_post_locate_net_");
            sb.append("0");
            return ((Keva) LIZ.getValue()).getBoolean(StringBuilderCache.release(sb), false);
        }
        return true;
    }
}
