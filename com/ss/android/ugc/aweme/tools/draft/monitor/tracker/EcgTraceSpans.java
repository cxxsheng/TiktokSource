package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import X.C1G59;
import X.C1G5C;
import X.C2330901G5t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EcgTraceSpans {
    public static final EcgTraceSpans LIZ = new EcgTraceSpans();
    public static final ConcurrentHashMap<String, C1G5C> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(668));

    static {
        C2330901G5t.LIZ();
    }

    public final synchronized C1G5C LIZ(String str) {
        Object obj;
        Object obj2 = null;
        if (str == null) {
            str = "异常草稿Id";
        }
        try {
            ConcurrentHashMap<String, C1G5C> concurrentHashMap = LIZIZ;
            C1G5C c1g5c = concurrentHashMap.get(str);
            C1G5C c1g5c2 = c1g5c;
            if (c1g5c == null) {
                int i = C1G59.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pid=");
                LIZ.getClass();
                sb.append(((Number) LIZJ.getValue()).intValue());
                C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(System.currentTimeMillis()), "草稿", StringBuilderCache.release(sb));
                if (c1g5cLIZ == null) {
                    return null;
                }
                concurrentHashMap.put(str, c1g5cLIZ);
                c1g5c2 = c1g5cLIZ;
            }
            c1g5c2.setAttribute("creationId", str);
            c1g5c2.end();
            Result.m1866constructorimpl(c1g5c2);
            obj = c1g5c2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.EcgTraceSpans", "getParentSpan", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C1G5C) obj2;
    }

    public final synchronized C1G5C LIZIZ(String draftId, String mainTag, String subTag, String msg) {
        Object obj;
        C1G5C c1g5cLIZ;
        Object obj2;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(mainTag, "mainTag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj3 = null;
        try {
            c1g5cLIZ = LIZ(draftId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.EcgTraceSpans", "logEcg", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (c1g5cLIZ == null) {
            return null;
        }
        int i = C1G59.LIZ;
        C1G5C c1g5cLIZIZ = C1G59.LIZIZ(mainTag, subTag, c1g5cLIZ, System.currentTimeMillis());
        if (c1g5cLIZIZ != null) {
            c1g5cLIZIZ.setAttribute("creationId", draftId);
            c1g5cLIZIZ.LIZIZ(URLEncoder.encode(msg, "UTF-8"));
            C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(System.currentTimeMillis()));
            obj2 = c1g5cLIZIZ;
        } else {
            obj2 = null;
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (C1G5C) obj3;
    }

    public final synchronized C1G5C LIZJ(String draftId, String mainTag, String subTag, Throwable error) {
        Object obj;
        C1G5C c1g5cLIZ;
        Object obj2;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(mainTag, "mainTag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(error, "error");
        Object obj3 = null;
        try {
            c1g5cLIZ = LIZ.LIZ(draftId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.EcgTraceSpans", "logEcg", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (c1g5cLIZ == null) {
            return null;
        }
        int i = C1G59.LIZ;
        C1G5C c1g5cLIZIZ = C1G59.LIZIZ(mainTag, subTag, c1g5cLIZ, System.currentTimeMillis());
        if (c1g5cLIZIZ != null) {
            c1g5cLIZIZ.setAttribute("creationId", draftId);
            String strEncode = URLEncoder.encode(error.getMessage(), "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            C1G59.LJIIJJI(c1g5cLIZIZ, strEncode, Long.valueOf(System.currentTimeMillis()));
            obj2 = c1g5cLIZIZ;
        } else {
            obj2 = null;
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (C1G5C) obj3;
    }
}
