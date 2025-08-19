package com.ss.android.ugc.aweme.account.business.network;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface BusinessAccountApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/account/v1/api/b/back/c/can")
    Object checkAccountBack(@Query("UID") String str, @Query("Types") List<Integer> list, Continuation<? super CheckAccountBackResponse> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<BusinessAccountApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(162));

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.lang.String r6, java.util.List<java.lang.Integer> r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.account.business.network.CheckAccountBackResponse> r8) {
            /*
                r5 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion$checkAccountBack$1
                if (r0 == 0) goto L20
                r4 = r8
                com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion$checkAccountBack$1 r4 = (com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion$checkAccountBack$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 1
                if (r0 == 0) goto L2e
                if (r0 != r2) goto L26
                goto L47
            L20:
                com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion$checkAccountBack$1 r4 = new com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion$checkAccountBack$1
                r4.<init>(r5, r8)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Lazy<com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi> r0 = com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi.Companion.LIZIZ     // Catch: java.lang.Throwable -> L50
                java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L50
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L50
                com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi r1 = (com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi) r1     // Catch: java.lang.Throwable -> L50
                r4.label = r2     // Catch: java.lang.Throwable -> L50
                java.lang.Object r1 = r1.checkAccountBack(r6, r7, r4)     // Catch: java.lang.Throwable -> L50
                if (r1 != r3) goto L4a
                return r3
            L47:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L50
            L4a:
                com.ss.android.ugc.aweme.account.business.network.CheckAccountBackResponse r1 = (com.ss.android.ugc.aweme.account.business.network.CheckAccountBackResponse) r1     // Catch: java.lang.Throwable -> L50
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L50
                goto L63
            L50:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.ac.bu.n.bus4"
                java.lang.String r0 = "chacc1bac"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r1)
            L63:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 == 0) goto L6a
                r1 = 0
            L6a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi.Companion.LIZ(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
