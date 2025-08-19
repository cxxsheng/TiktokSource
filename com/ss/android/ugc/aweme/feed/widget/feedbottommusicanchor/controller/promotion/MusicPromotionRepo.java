package com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class MusicPromotionRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(537));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(539));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(538));

    /* JADX WARN: Removed duplicated region for block: B:15:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C03UH LIZ() {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r4 = r0.getCurUserId()
            kotlin.Lazy r5 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZ
            java.lang.Object r0 = r5.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r3 = r0.get(r4)
            X.03UH r3 = (X.C03UH) r3
            if (r3 == 0) goto L49
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r0 = r3.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.isSameDay(r0)
            if (r0 != 0) goto L48
            X.03UH r3 = new X.03UH
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 0
            r3.<init>(r1, r0)
            java.lang.Object r0 = r5.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r3)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            io.reactivex.Scheduler r1 = (io.reactivex.Scheduler) r1
            X.03UF r0 = new X.03UF
            r0.<init>(r4, r3)
            r1.scheduleDirect(r0)
        L48:
            return r3
        L49:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZJ
            java.lang.Object r1 = r0.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "<get-mStorageCache>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r0 = ""
            java.lang.String r6 = r1.getString(r4, r0)
            if (r6 == 0) goto L98
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L79
            if (r0 != 0) goto L98
            X.03UI r0 = new X.03UI     // Catch: java.lang.Exception -> L79
            r0.<init>()     // Catch: java.lang.Exception -> L79
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L79
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L79
            java.lang.Object r5 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L79
            goto L99
        L79:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.w.fee6.con2.pro17.mus79"
            java.lang.String r2 = "gca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<X.03UH> r0 = X.C03UH.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r6)
            java.lang.String r0 = "KevaStoreGsonObjectError"
            com.ss.android.agilelogger.ALog.w(r0, r1, r5)
        L98:
            r5 = 0
        L99:
            X.03UH r5 = (X.C03UH) r5
            if (r5 == 0) goto Ld6
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZ
            java.lang.Object r0 = r3.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r5)
            long r0 = r5.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.utils.DateUtils.isSameDay(r0)
            if (r0 != 0) goto Ld5
            X.03UH r5 = new X.03UH
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 0
            r5.<init>(r1, r0)
            java.lang.Object r0 = r3.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r5)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            io.reactivex.Scheduler r1 = (io.reactivex.Scheduler) r1
            X.03UF r0 = new X.03UF
            r0.<init>(r4, r5)
            r1.scheduleDirect(r0)
        Ld5:
            return r5
        Ld6:
            X.03UH r3 = new X.03UH
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 0
            r3.<init>(r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZ
            java.lang.Object r0 = r0.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r3)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZIZ
            java.lang.Object r1 = r0.getValue()
            io.reactivex.Scheduler r1 = (io.reactivex.Scheduler) r1
            X.03UF r0 = new X.03UF
            r0.<init>(r4, r3)
            r1.scheduleDirect(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo.LIZ():X.03UH");
    }
}
