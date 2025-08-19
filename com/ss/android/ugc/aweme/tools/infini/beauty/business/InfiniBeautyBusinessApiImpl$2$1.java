package com.ss.android.ugc.aweme.tools.infini.beauty.business;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl$2$1", f = "InfiniBeautyBusinessApiImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class InfiniBeautyBusinessApiImpl$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InfiniBeautyBusinessApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBeautyBusinessApiImpl$2$1(InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl, Continuation<? super InfiniBeautyBusinessApiImpl$2$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniBeautyBusinessApiImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniBeautyBusinessApiImpl$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        r3.add(r6);
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r1 = r16
            int r0 = r1.label
            if (r0 != 0) goto Le6
            kotlin.ResultKt.throwOnFailure(r17)
            com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl r0 = r1.this$0
            com.ss.android.ugc.aweme.tools.infini.beauty.data.InfiniBeautySourceManager r4 = r0.LJ()
            com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl r0 = r1.this$0
            com.ss.android.ugc.aweme.tools.infini.beauty.data.InfiniBeautySourceManager r7 = r0.LJ()
            com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext r0 = r7.LIZ
            X.0RKt r0 = r0.LIZ()
            java.util.List r0 = X.C1391630mD0.LIZJ(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L32:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0mD1 r0 = (X.C1391640mD1) r0
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L32
            r5.add(r1)
            goto L32
        L49:
            java.util.Iterator r8 = r5.iterator()
        L4d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r6 = r8.next()
            X.0mD1 r6 = (X.C1391640mD1) r6
            X.0mDg r0 = r7.LIZJ()
            boolean r0 = r0.LJ(r6)
            if (r0 != 0) goto L4d
            java.util.Iterator r5 = r3.iterator()
        L67:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r2 = r5.next()
            r0 = r2
            X.0mD1 r0 = (X.C1391640mD1) r0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ
            java.lang.String r1 = r0.getUnzipPath()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.LIZ
            java.lang.String r0 = r0.getUnzipPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L67
            if (r2 != 0) goto L4d
        L88:
            r3.add(r6)
            goto L4d
        L8c:
            r4.getClass()
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Le3
            long r0 = java.lang.System.currentTimeMillis()
            r4.LJI = r0
            java.util.Iterator r6 = r3.iterator()
        L9f:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r5 = r6.next()
            X.0mD1 r5 = (X.C1391640mD1) r5
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r7 = r4.LIZLLL
            java.lang.String r8 = "start"
            java.lang.String r9 = r5.LJI()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.LIZ
            java.lang.String r10 = r0.getName()
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 240(0xf0, float:3.36E-43)
            com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor.LIZ(r7, r8, r9, r10, r11, r13, r14, r15)
            X.0mDg r2 = r4.LIZJ()
            X.0mDn r1 = new X.0mDn
            r1.<init>(r5)
            X.0mDl r0 = r4.LJII
            r2.LJI(r1, r0)
            goto L9f
        Ld1:
            X.0mDg r0 = r4.LIZJ()
            r0.LJFF(r3)
            X.0mDg r0 = r4.LIZJ()
            com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler r0 = r0.LIZLLL()
            r0.LJIIJJI()
        Le3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Le6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
