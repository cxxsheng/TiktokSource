package com.ss.android.ugc.aweme.im.format.rips.publish;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$pollProgress$1", f = "FormatPublishHelper.kt", i = {0, 0, 0, 1, 1, 1}, l = {389, 391}, m = "invokeSuspend", n = {"$this$flow", "count", "delayTime", "$this$flow", "count", "delayTime"}, s = {"L$0", "I$0", "J$0", "L$0", "I$0", "J$0"})
/* loaded from: classes45.dex */
public final class FormatPublishHelper$pollProgress$1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
    public int I$0;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;

    public FormatPublishHelper$pollProgress$1(Continuation<? super FormatPublishHelper$pollProgress$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FormatPublishHelper$pollProgress$1 formatPublishHelper$pollProgress$1 = new FormatPublishHelper$pollProgress$1(continuation);
        formatPublishHelper$pollProgress$1.L$0 = obj;
        return formatPublishHelper$pollProgress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006a -> B:7:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L20
            if (r0 == r5) goto L51
            if (r0 != r6) goto L6d
            long r0 = r8.J$0
            int r3 = r8.I$0
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r9)
        L19:
            r2 = 100
            if (r3 < r2) goto L3e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishV2ConfigSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.09Ay r0 = (X.C2371709Ay) r0
            long r2 = r0.LIZLLL()
            r0 = 10
            long r0 = (long) r0
            long r2 = r2 * r0
            r0 = 150(0x96, double:7.4E-322)
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            r3 = 0
        L3e:
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r8.L$0 = r4
            r8.I$0 = r3
            r8.J$0 = r0
            r8.label = r5
            java.lang.Object r2 = r4.emit(r2, r8)
            if (r2 != r7) goto L5c
            return r7
        L51:
            long r0 = r8.J$0
            int r3 = r8.I$0
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r9)
        L5c:
            int r3 = r3 + 1
            r8.L$0 = r4
            r8.I$0 = r3
            r8.J$0 = r0
            r8.label = r6
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r0, r8)
            if (r2 != r7) goto L19
            return r7
        L6d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$pollProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
