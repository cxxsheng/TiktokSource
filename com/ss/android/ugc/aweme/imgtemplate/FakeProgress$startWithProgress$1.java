package com.ss.android.ugc.aweme.imgtemplate;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.imgtemplate.FakeProgress$startWithProgress$1", f = "FakeProgress.kt", i = {0, 1}, l = {55, 57, BaseNotice.CREATOR}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes24.dex */
public final class FakeProgress$startWithProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FakeProgress this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeProgress$startWithProgress$1(FakeProgress fakeProgress, Continuation<? super FakeProgress$startWithProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = fakeProgress;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FakeProgress$startWithProgress$1 fakeProgress$startWithProgress$1 = new FakeProgress$startWithProgress$1(this.this$0, continuation);
        fakeProgress$startWithProgress$1.L$0 = obj;
        return fakeProgress$startWithProgress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r4 = 3
            r7 = 2
            r6 = 1
            if (r0 == 0) goto L28
            if (r0 == r6) goto L20
            if (r0 == r7) goto L20
            if (r0 != r4) goto L94
            kotlin.ResultKt.throwOnFailure(r12)
        L14:
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress r0 = r11.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJII
            if (r0 == 0) goto L1d
            r0.invoke()
        L1d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L20:
            java.lang.Object r5 = r11.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r12)
            goto L2f
        L28:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r5 = r11.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
        L2f:
            boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r5)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress r10 = r11.this$0
            float r9 = r10.LIZIZ
            float r8 = r10.LIZJ
            int r0 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r0 >= 0) goto L7e
            boolean r0 = r10.LJI
            if (r0 != 0) goto L7e
            float r2 = r10.LIZLLL
            float r2 = r2 * r8
            float r1 = (float) r6
            float r0 = r9 / r8
            float r1 = r1 - r0
            float r2 = r2 * r1
            float r9 = r9 + r2
            r10.LIZIZ = r9
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r1 = r10.LIZ
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r9)
            r1.invoke(r0)
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress r10 = r11.this$0
            long r1 = r10.LJ
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L6c
            r11.L$0 = r5
            r11.label = r6
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r1, r11)
            if (r0 != r3) goto L2f
            return r3
        L6c:
            r0 = 500(0x1f4, float:7.0E-43)
            float r1 = (float) r0
            float r0 = r10.LIZLLL
            float r1 = r1 * r0
            long r0 = (long) r1
            r11.L$0 = r5
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r11)
            if (r0 != r3) goto L2f
            return r3
        L7e:
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress r2 = r11.this$0
            float r1 = r2.LIZIZ
            float r0 = r2.LIZJ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 == 0) goto L14
            r0 = 0
            r11.L$0 = r0
            r11.label = r4
            java.lang.Object r0 = r2.LIZ(r11)
            if (r0 != r3) goto L14
            return r3
        L94:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.imgtemplate.FakeProgress$startWithProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
