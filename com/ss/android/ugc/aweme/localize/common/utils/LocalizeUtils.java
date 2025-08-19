package com.ss.android.ugc.aweme.localize.common.utils;

import X.InterfaceC377340Ek5;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        if (OutAbilityKt.LIZ().isLogin() && OutAbilityKt.LIZ().LJIIJ()) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        OutAbilityKt.LIZ().isDebug();
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorMsg);
        sb.append(", ");
        sb.append(Log.getStackTraceString(new RuntimeException("非crash，显示本地化线程异常堆栈")));
        LocalizeLog.LIZIZ(StringBuilderCache.release(sb));
    }

    public static String LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, Math.min(5, list.size())), null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(241), 25, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count:");
            sb.append(list.size());
            sb.append(", ");
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return "count:0";
    }

    public static String LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, Math.min(50, list.size())), null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(242), 25, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count:");
            sb.append(list.size());
            sb.append(", ");
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return "count:0";
    }
}
