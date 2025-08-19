package com.ss.android.ugc.aweme.follow.launch;

import X.C10W6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public final class FollowLaunchRecorder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(311));
    public static int LIZIZ;

    public static String LIZ() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        sb.append("_follow_launch_time_mills");
        return StringBuilderCache.release(sb);
    }
}
