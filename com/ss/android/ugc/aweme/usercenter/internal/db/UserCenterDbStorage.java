package com.ss.android.ugc.aweme.usercenter.internal.db;

import X.C1787870wW6;
import X.C379140Emz;
import X.C379350EnK;
import X.C380210Eoi;
import X.C381440Eqh;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class UserCenterDbStorage {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS304S0000000_8.get$arr$(369));

    public static void LIZ(String str) {
        if (str != null) {
            C1787870wW6 c1787870wW6 = (C1787870wW6) LIZ.getValue();
            synchronized (c1787870wW6) {
                String str2 = (String) C379140Emz.LIZ(str).getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete db ");
                sb.append(str2);
                C379350EnK.LIZIZ(StringBuilderCache.release(sb));
                C380210Eoi c380210Eoi = c1787870wW6.LIZ.get(str);
                if (c380210Eoi != null && !c380210Eoi.LIZLLL) {
                    c380210Eoi.LIZIZ();
                }
                c1787870wW6.LIZ.remove(str);
                AppContextManager.INSTANCE.getApplicationContext().deleteDatabase(str2);
            }
        }
    }

    public static C380210Eoi LIZIZ(String str) {
        String curUserId = str;
        if (curUserId == null || StringsKt__StringsKt.isBlank(curUserId)) {
            curUserId = AccountProxyService.userService().getCurUserId();
        }
        C1787870wW6 c1787870wW6 = (C1787870wW6) LIZ.getValue();
        synchronized (c1787870wW6) {
            C380210Eoi c380210Eoi = null;
            if (!UserCenterUtils.LIZ()) {
                return null;
            }
            Pair pairLIZ = C379140Emz.LIZ(curUserId);
            String str2 = (String) pairLIZ.getFirst();
            String str3 = (String) pairLIZ.getSecond();
            ConcurrentHashMap<String, C380210Eoi> concurrentHashMap = c1787870wW6.LIZ;
            C380210Eoi c380210EoiPutIfAbsent = concurrentHashMap.get(str2);
            if (c380210EoiPutIfAbsent == null) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                try {
                    UserCenterDatabase userCenterDatabaseLIZ = C1787870wW6.LIZ(str3);
                    C381440Eqh.LJI(null, jElapsedRealtimeNanos, "create_db", 1, null, null, 96);
                    if (curUserId == null) {
                        curUserId = "";
                    }
                    c380210Eoi = new C380210Eoi(userCenterDatabaseLIZ, str3, curUserId);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.db.use19", "ofcuus", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createDb error ");
                    sb.append(str3);
                    sb.append(", ");
                    sb.append(e.getMessage());
                    C379350EnK.LIZIZ(StringBuilderCache.release(sb));
                    C381440Eqh.LJI(null, jElapsedRealtimeNanos, "create_db", 0, e, "db_error", 64);
                }
                c380210EoiPutIfAbsent = concurrentHashMap.putIfAbsent(str2, c380210Eoi);
                if (c380210EoiPutIfAbsent == null) {
                    c380210EoiPutIfAbsent = c380210Eoi;
                }
                return c380210EoiPutIfAbsent;
            }
            return c380210EoiPutIfAbsent;
        }
    }
}
