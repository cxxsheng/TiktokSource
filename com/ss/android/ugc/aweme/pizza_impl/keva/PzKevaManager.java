package com.ss.android.ugc.aweme.pizza_impl.keva;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

/* loaded from: classes30.dex */
public final class PzKevaManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(195));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r12) {
        /*
            java.lang.String r0 = "componentId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key_pz_current_version_show_times_"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.keva.Keva r1 = LIZ()
            java.lang.String r12 = "<get-keva>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            java.lang.String r0 = ""
            java.lang.String r5 = r1.getString(r4, r0)
            java.lang.String r3 = "CommonKevaUtils"
            java.lang.String r10 = "1"
            java.lang.String r9 = "java/lang/Exception"
            java.lang.String r8 = "sto1cuves"
            java.lang.String r7 = "c.s.a.u.aw.piz.kev.pzk"
            if (r5 == 0) goto L6d
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L48
            if (r0 != 0) goto L6d
            X.0wbC r0 = new X.0wbC     // Catch: java.lang.Exception -> L48
            r0.<init>()     // Catch: java.lang.Exception -> L48
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L48
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L48
            java.lang.Object r11 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L48
            goto L6e
        L48:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r8, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can not read or parse data to "
            r1.append(r0)
            java.lang.Class<X.0IQy> r0 = X.C470650IQy.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = ", content="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.w(r3, r0, r2)
        L6d:
            r11 = 0
        L6e:
            X.0IQy r11 = (X.C470650IQy) r11
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            long r5 = r0.getUpdateVersionCode()
            if (r11 == 0) goto L8c
            long r1 = r11.LIZ
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L8c
            int r0 = r11.LIZIZ
            int r0 = r0 + 1
            r11.LIZIZ = r0
        L84:
            com.bytedance.keva.Keva r1 = LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)
            goto L92
        L8c:
            X.0IQy r11 = new X.0IQy
            r11.<init>(r5)
            goto L84
        L92:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r11)     // Catch: java.lang.Exception -> L9a
            r1.storeString(r4, r0)     // Catch: java.lang.Exception -> L9a
            return
        L9a:
            r2 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r7, r8, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can storeGsonObject "
            r1.append(r0)
            java.lang.Class<X.0IQy> r0 = X.C470650IQy.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = ", key="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.w(r3, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.keva.PzKevaManager.LIZIZ(java.lang.String):void");
    }
}
