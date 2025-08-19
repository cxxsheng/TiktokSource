package com.ss.android.ugc.aweme.closefriends;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class OnboardingStatusManager {
    public static Long LIZ;
    public static int LIZIZ;
    public static final ConcurrentHashMap<String, Function1<Boolean, Unit>> LIZJ = new ConcurrentHashMap<>();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(151));

    public static long LIZ() {
        Long l = LIZ;
        if (l != null) {
            return l.longValue();
        }
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_close_friends_onboarding_cache");
        sb.append(AccountProxyService.userService().getCurUserId());
        return ((Keva) value).getLong(StringBuilderCache.release(sb), 0L);
    }

    public static void LIZIZ(long j) {
        if (j <= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateOnboarding timeStamp ");
        sb.append(j);
        RelationLog.i("OnboardingStatusManager", StringBuilderCache.release(sb));
        LIZ = Long.valueOf(j);
        Object value = LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_close_friends_onboarding_cache");
        sb2.append(AccountProxyService.userService().getCurUserId());
        ((Keva) value).storeLong(StringBuilderCache.release(sb2), j);
        Iterator<Map.Entry<String, Function1<Boolean, Unit>>> it = LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().invoke(true);
        }
    }
}
