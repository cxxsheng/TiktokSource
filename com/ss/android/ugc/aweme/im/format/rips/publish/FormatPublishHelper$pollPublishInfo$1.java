package com.ss.android.ugc.aweme.im.format.rips.publish;

import X.C0LC8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$pollPublishInfo$1", f = "FormatPublishHelper.kt", i = {0, 1, 1, 2}, l = {340, 341, 343}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "response", "$this$flow"}, s = {"L$0", "L$0", "L$1", "L$0"})
/* loaded from: classes45.dex */
public final class FormatPublishHelper$pollPublishInfo$1 extends SuspendLambda implements Function2<FlowCollector<? super C0LC8>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $questId;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPublishHelper$pollPublishInfo$1(long j, Continuation<? super FormatPublishHelper$pollPublishInfo$1> continuation) {
        super(2, continuation);
        this.$questId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FormatPublishHelper$pollPublishInfo$1 formatPublishHelper$pollPublishInfo$1 = new FormatPublishHelper$pollPublishInfo$1(this.$questId, continuation);
        formatPublishHelper$pollPublishInfo$1.L$0 = obj;
        return formatPublishHelper$pollPublishInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C0LC8> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006f -> B:8:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 3
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L72
            if (r0 == r5) goto L29
            if (r0 == r6) goto L43
            if (r0 != r7) goto L7a
            java.lang.Object r4 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L18:
            com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi r0 = X.C1751770vZs.LIZ
            long r0 = r9.$questId
            r9.L$0 = r4
            r9.label = r5
            com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi r2 = X.C1751770vZs.LIZ
            java.lang.Object r10 = r2.getPublishVideoProgress(r0, r9)
            if (r10 != r8) goto L30
            return r8
        L29:
            java.lang.Object r4 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L30:
            com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse r10 = (com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse) r10
            DATA r1 = r10.LIZ
            X.0LC8 r1 = (X.C0LC8) r1
            r9.L$0 = r4
            r9.L$1 = r1
            r9.label = r6
            java.lang.Object r0 = r4.emit(r1, r9)
            if (r0 != r8) goto L4e
            return r8
        L43:
            java.lang.Object r1 = r9.L$1
            X.0LC8 r1 = (X.C0LC8) r1
            java.lang.Object r4 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r10)
        L4e:
            int r0 = r1.LIZJ()
            if (r0 != r5) goto L82
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishV2ConfigSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.09Ay r0 = (X.C2371709Ay) r0
            long r2 = r0.LIZJ()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            r9.L$0 = r4
            r0 = 0
            r9.L$1 = r0
            r9.label = r7
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r0 != r8) goto L18
            return r8
        L72:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r4 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            goto L18
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.publish.FormatPublishHelper$pollPublishInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
