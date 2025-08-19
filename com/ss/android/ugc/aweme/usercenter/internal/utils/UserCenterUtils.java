package com.ss.android.ugc.aweme.usercenter.internal.utils;

import X.C1381380lwT;
import X.C379350EnK;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.experiment.EnableUserCenterExp;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserCenterUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (EnableUserCenterExp.LIZ() && AccountProxyService.userService().isLogin() && C1381380lwT.LIZ()) {
            return true;
        }
        return false;
    }

    public static long LIZJ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        long currentTime = timeManager.getCurrentTime();
        if (currentTime <= 0) {
            return System.currentTimeMillis();
        }
        return currentTime;
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C379350EnK.LIZIZ(msg);
    }

    public static String LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, Math.min(5, list.size())), null, "[", "]", 0, null, AFLambdaS360S0000000_8.get$arr$(330), 25, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count:");
            sb.append(list.size());
            sb.append(", ");
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return "count:0";
    }

    public static String LJ(List list) {
        if (list != null && !list.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list.subList(0, Math.min(5, list.size())), null, "[", "]", 0, null, null, 57, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count:");
            sb.append(list.size());
            sb.append(", ");
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return "count:0";
    }

    public static String LIZLLL(List list, Function1 function1) {
        String strJoinToString$default;
        if (list != null && !list.isEmpty()) {
            if (function1 == null) {
                strJoinToString$default = "";
            } else {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(list, 5), null, null, null, 0, null, new ALambdaS888S0100000_4(function1, 790), 31, null);
            }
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
