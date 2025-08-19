package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck$check$1", f = "PublishCheck.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PublishCheck$check$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<PublishCheckModel, Unit> $onSuccess;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublishCheck$check$1(Function1<? super PublishCheckModel, Unit> function1, Continuation<? super PublishCheck$check$1> continuation) {
        super(2, continuation);
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishCheck$check$1 publishCheck$check$1 = new PublishCheck$check$1(this.$onSuccess, continuation);
        publishCheck$check$1.L$0 = obj;
        return publishCheck$check$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:13:0x0031, B:8:0x001b], limit reached: 22 */
    /* JADX WARN: Path cross not found for [B:8:0x001b, B:13:0x0031], limit reached: 22 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[PHI: r5 r6 r7
      0x0035: PHI (r5v1 kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel, kotlin.Unit>) = 
      (r5v0 kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel, kotlin.Unit>)
      (r5v2 kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel, kotlin.Unit>)
     binds: [B:12:0x0029, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:12:0x0029, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:12:0x0029, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005f -> B:6:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r10 = 0
            r8 = 1
            if (r0 == 0) goto L29
            if (r0 != r8) goto L62
            int r7 = r11.I$1
            int r6 = r11.I$0
            java.lang.Object r5 = r11.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r12)
        L17:
            com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel r0 = com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LIZIZ
            if (r0 == 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L31
        L24:
            com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LJI = r10
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel, kotlin.Unit> r5 = r11.$onSuccess
            r6 = 5
            r7 = 0
            goto L35
        L31:
            int r7 = r7 + 1
            if (r7 >= r6) goto L24
        L35:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LIZIZ()
            if (r0 == 0) goto L24
            java.lang.String r4 = com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r3 = com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            float r2 = com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LJFF
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 170(0xaa, float:2.38E-43)
            r1.<init>(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck.LIZJ(r4, r3, r2, r1)
            r11.L$0 = r5
            r11.I$0 = r6
            r11.I$1 = r7
            r11.label = r8
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r11)
            if (r0 != r9) goto L17
            return r9
        L62:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck$check$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
