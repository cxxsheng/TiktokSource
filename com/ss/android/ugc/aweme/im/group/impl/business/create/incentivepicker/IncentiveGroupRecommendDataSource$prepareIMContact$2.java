package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2", f = "IncentiveGroupRecommendDataSource.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_BRAKE}, m = "invokeSuspend", n = {"destination$iv$iv", "id"}, s = {"L$0", "J$0"})
/* loaded from: classes45.dex */
public final class IncentiveGroupRecommendDataSource$prepareIMContact$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMContact>>, Object> {
    public final /* synthetic */ List<Long> $userIds;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveGroupRecommendDataSource$prepareIMContact$2(List<Long> list, Continuation<? super IncentiveGroupRecommendDataSource$prepareIMContact$2> continuation) {
        super(2, continuation);
        this.$userIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveGroupRecommendDataSource$prepareIMContact$2(this.$userIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMContact>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0016, code lost:
    
        if (r11 != r7) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r6 = 1
            if (r0 == 0) goto L69
            if (r0 != r6) goto L79
            java.lang.Object r8 = r10.L$1
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r5 = r10.L$0
            java.util.Collection r5 = (java.util.Collection) r5
            kotlin.ResultKt.throwOnFailure(r11)
        L16:
            if (r11 == 0) goto L1b
            r5.add(r11)
        L1b:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r8.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            r10.L$0 = r5
            r10.L$1 = r8
            r10.L$2 = r10
            r10.J$0 = r3
            r10.label = r6
            kotlin.coroutines.SafeContinuation r9 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r10)
            r9.<init>(r0)
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.String r1 = java.lang.String.valueOf(r3)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.String r0 = "IncentiveGroupRecommendDataSource"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r1 = r2.LIZ
            r1.LJ = r0
            com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2$1$1$1 r0 = new com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2$1$1$1
            r0.<init>()
            com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r1, r0)
            java.lang.Object r11 = r9.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r11 != r0) goto L66
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r10)
        L66:
            if (r11 != r7) goto L16
            return r7
        L69:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List<java.lang.Long> r0 = r10.$userIds
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r8 = r0.iterator()
            goto L1b
        L78:
            return r5
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource$prepareIMContact$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
