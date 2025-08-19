package com.ss.android.ugc.aweme.imgtemplate;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class FakeProgress {
    public final Function1<Float, Unit> LIZ;
    public float LIZIZ;
    public final float LIZJ;
    public float LIZLLL;
    public long LJ;
    public Job LJFF;
    public boolean LJI;
    public Function0<Unit> LJII;

    public final void LIZIZ() {
        Job job = this.LJFF;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZIZ = 0.0f;
        this.LJI = false;
        this.LIZ.invoke(Float.valueOf(0.0f));
        this.LJFF = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FakeProgress$start$1(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FakeProgress(Function1<? super Float, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        this.LIZ = progressCallback;
        this.LIZJ = 100.0f;
        this.LIZLLL = 1.0f;
    }

    public final void LIZJ(float f) {
        Job job = this.LJFF;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZIZ = f;
        this.LJI = false;
        this.LIZ.invoke(Float.valueOf(f));
        this.LJFF = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new FakeProgress$startWithProgress$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.imgtemplate.FakeProgress$fastIncreaseToMax$1
            if (r0 == 0) goto L50
            r7 = r9
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress$fastIncreaseToMax$1 r7 = (com.ss.android.ugc.aweme.imgtemplate.FakeProgress$fastIncreaseToMax$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L4b
            if (r0 != r5) goto L64
            java.lang.Object r4 = r7.L$0
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress r4 = (com.ss.android.ugc.aweme.imgtemplate.FakeProgress) r4
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            float r3 = r4.LIZIZ
            float r2 = r4.LIZJ
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 >= 0) goto L56
            r0 = 1008981770(0x3c23d70a, float:0.01)
            float r2 = r2 * r0
            float r3 = r3 + r2
            r4.LIZIZ = r3
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r1 = r4.LIZ
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
            r1.invoke(r0)
            r7.L$0 = r4
            r7.label = r5
            r0 = 1
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r6) goto L26
            return r6
        L4b:
            kotlin.ResultKt.throwOnFailure(r1)
            r4 = r8
            goto L26
        L50:
            com.ss.android.ugc.aweme.imgtemplate.FakeProgress$fastIncreaseToMax$1 r7 = new com.ss.android.ugc.aweme.imgtemplate.FakeProgress$fastIncreaseToMax$1
            r7.<init>(r8, r9)
            goto L12
        L56:
            r4.LIZIZ = r2
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r1 = r4.LIZ
            java.lang.Float r0 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.imgtemplate.FakeProgress.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
