package com.ss.android.ugc.aweme.notification.adapter;

import com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2$generateAdapterData$1", f = "UrgeAdapterV2.kt", i = {0, 1, 2, 3}, l = {191, 193, 196, 197}, m = "invokeSuspend", n = {"$this$sequence", "$this$sequence", "$this$sequence", "$this$sequence"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes22.dex */
public final class UrgeAdapterV2$generateAdapterData$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super UrgeAdapterV2.UrgeListElement>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UrgeModelV2.Data $data;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrgeAdapterV2$generateAdapterData$1(UrgeModelV2.Data data, Continuation<? super UrgeAdapterV2$generateAdapterData$1> continuation) {
        super(2, continuation);
        this.$data = data;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UrgeAdapterV2$generateAdapterData$1 urgeAdapterV2$generateAdapterData$1 = new UrgeAdapterV2$generateAdapterData$1(this.$data, continuation);
        urgeAdapterV2$generateAdapterData$1.L$0 = obj;
        return urgeAdapterV2$generateAdapterData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super UrgeAdapterV2.UrgeListElement> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r7 = 0
            r3 = 4
            r6 = 3
            r8 = 2
            r9 = 1
            if (r0 == 0) goto L4a
            if (r0 == r9) goto L7d
            if (r0 == r8) goto L3e
            if (r0 == r6) goto Lc9
            if (r0 != r3) goto Ldc
            java.lang.Object r0 = r10.L$1
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r2 = r10.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.ResultKt.throwOnFailure(r11)
        L20:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le4
            java.lang.Object r5 = r0.next()
            com.ss.android.ugc.aweme.message.model.UrgeUserStruct r5 = (com.ss.android.ugc.aweme.message.model.UrgeUserStruct) r5
            X.0kV2 r1 = new X.0kV2
            r1.<init>(r5)
            r10.L$0 = r2
            r10.L$1 = r0
            r10.label = r3
            java.lang.Object r1 = r2.yield(r1, r10)
            if (r1 != r4) goto L20
            return r4
        L3e:
            java.lang.Object r5 = r10.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r2 = r10.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8e
        L4a:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r2 = r10.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data r0 = r10.$data
            java.util.List r0 = r0.LJII()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C1857550yKU.LIZ()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.profile.model.UrgeStruct r5 = r0.getUrgeDetail()
            if (r5 == 0) goto L84
            X.0kV1 r1 = new X.0kV1
            com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data r0 = r10.$data
            r1.<init>(r5, r0)
            r10.L$0 = r2
            r10.label = r9
            java.lang.Object r0 = r2.yield(r1, r10)
            if (r0 != r4) goto L84
            return r4
        L7d:
            java.lang.Object r2 = r10.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.ResultKt.throwOnFailure(r11)
        L84:
            com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data r0 = r10.$data
            java.util.List r0 = r0.LJII()
            java.util.Iterator r5 = r0.iterator()
        L8e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r1 = r5.next()
            com.ss.android.ugc.aweme.message.model.UrgeUserStruct r1 = (com.ss.android.ugc.aweme.message.model.UrgeUserStruct) r1
            X.0kV2 r0 = new X.0kV2
            r0.<init>(r1)
            r10.L$0 = r2
            r10.L$1 = r5
            r10.label = r8
            java.lang.Object r0 = r2.yield(r0, r10)
            if (r0 != r4) goto L8e
            return r4
        Lac:
            com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data r0 = r10.$data
            java.util.List r0 = r0.LIZLLL()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Le4
            X.0kV3 r0 = X.C1325940kV3.LIZIZ
            r10.L$0 = r2
            r10.L$1 = r7
            r10.label = r6
            java.lang.Object r0 = r2.yield(r0, r10)
            if (r0 != r4) goto Ld0
            return r4
        Lc9:
            java.lang.Object r2 = r10.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.ResultKt.throwOnFailure(r11)
        Ld0:
            com.ss.android.ugc.aweme.notification.model.UrgeModelV2$Data r0 = r10.$data
            java.util.List r0 = r0.LIZLLL()
            java.util.Iterator r0 = r0.iterator()
            goto L20
        Ldc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Le4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2$generateAdapterData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
