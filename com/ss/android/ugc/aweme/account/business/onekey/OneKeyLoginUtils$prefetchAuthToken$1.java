package com.ss.android.ugc.aweme.account.business.onekey;

import X.C0VIV;
import X.C800460VLl;
import X.InterfaceC799770VIu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import java.util.concurrent.CountDownLatch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils$prefetchAuthToken$1", f = "OneKeyLoginUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class OneKeyLoginUtils$prefetchAuthToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $scene;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoginUtils$prefetchAuthToken$1(String str, long j, Continuation<? super OneKeyLoginUtils$prefetchAuthToken$1> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$startTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneKeyLoginUtils$prefetchAuthToken$1(this.$scene, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
            final String str = this.$scene;
            final long j = this.$startTime;
            interfaceC799770VIuLJIIJJI.LJ(new C0VIV() { // from class: X.0V1F
                @Override // X.C0VIV
                public final void LJ(C0V1C c0v1c) {
                    String str2;
                    String str3;
                    String str4 = str;
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (c0v1c != null) {
                        str2 = c0v1c.LIZJ;
                        str3 = c0v1c.LIZLLL;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    OneKeyLoginUtils.LJII(jCurrentTimeMillis, str4, str2, str3, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError msg is ");
                    sb.append(c0v1c);
                    AccountLog.LIZJ("OneKeyLoginUtils", StringBuilderCache.release(sb));
                    OneKeyLoginUtils.LIZ.set(false);
                    CountDownLatch countDownLatch = OneKeyLoginUtils.LIZJ;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                    OneKeyLoginUtils.LIZJ = null;
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
                @Override // X.C0VIV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.os.Bundle r12) {
                    /*
                        r11 = this;
                        java.lang.String r4 = r1
                        r7 = 1
                        long r2 = java.lang.System.currentTimeMillis()
                        long r0 = r2
                        long r2 = r2 - r0
                        r5 = 0
                        r6 = r5
                        com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils.LJII(r2, r4, r5, r6, r7)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "onSuccess bundle is "
                        r1.append(r0)
                        r1.append(r12)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "OneKeyLoginUtils"
                        com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
                        r3 = 0
                        if (r12 == 0) goto L7c
                        java.lang.String r0 = "access_token"
                        java.lang.String r5 = r12.getString(r0)
                        java.lang.String r0 = "carrier_from"
                        java.lang.String r8 = r12.getString(r0)
                        java.lang.String r0 = "carrier_app_id"
                        java.lang.String r9 = r12.getString(r0)
                        r1 = 0
                        if (r12 == 0) goto L76
                        java.lang.String r0 = "expires_time"
                        java.lang.String r0 = r12.getString(r0)
                        if (r0 == 0) goto L76
                        java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
                        if (r0 == 0) goto L76
                        long r6 = r0.longValue()
                    L4f:
                        java.lang.String r0 = "security_phone"
                        java.lang.String r10 = r12.getString(r0)
                    L55:
                        if (r5 == 0) goto L7c
                        int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                        if (r0 <= 0) goto L7c
                        if (r8 == 0) goto L7c
                        if (r9 == 0) goto L7c
                        X.0UZj r4 = new X.0UZj
                        r4.<init>(r5, r6, r8, r9, r10)
                    L64:
                        com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils.LIZIZ = r4
                        java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils.LIZ
                        r0 = 0
                        r1.set(r0)
                        java.util.concurrent.CountDownLatch r0 = com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils.LIZJ
                        if (r0 == 0) goto L73
                        r0.countDown()
                    L73:
                        com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils.LIZJ = r3
                        return
                    L76:
                        r6 = 0
                        if (r12 != 0) goto L4f
                        r10 = r3
                        goto L55
                    L7c:
                        r4 = r3
                        goto L64
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0V1F.LIZ(android.os.Bundle):void");
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
