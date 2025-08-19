package com.ss.android.ugc.aweme.ml.video.channel.utils;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(563));
    public static Boolean LIZIZ;
    public static Boolean LIZJ;
    public static Long LIZLLL;
    public static Integer LJ;
    public static boolean LJFF;
    public static Integer LJI;
    public static Long LJII;

    public static Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static int LIZIZ() {
        Integer num = LJI;
        if (num != null) {
            return num.intValue();
        }
        int i = LIZLLL().getInt("no_click_shown_revisit_video_cnt", 0);
        LJI = Integer.valueOf(i);
        return i;
    }

    public static long LIZJ() {
        Long l = LJII;
        if (l != null) {
            return l.longValue();
        }
        long j = LIZLLL().getLong("no_click_shown_revisit_video_time", 0L);
        LJII = Long.valueOf(j);
        return j;
    }

    public static void LJI() {
        Boolean bool = LIZIZ;
        if (bool == null) {
            return;
        }
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        boolean z = !bool.booleanValue();
        LIZIZ = Boolean.valueOf(z);
        LIZ().storeBoolean("enable_auto_small_window", z);
    }

    public static Keva LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        sb.append("medium_video_channel");
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LJ(int i) {
        LJI = Integer.valueOf(i);
        LIZLLL().storeInt("no_click_shown_revisit_video_cnt", i);
    }

    public static void LJFF(long j) {
        LJII = Long.valueOf(j);
        LIZLLL().storeLong("no_click_shown_revisit_video_time", j);
    }
}
