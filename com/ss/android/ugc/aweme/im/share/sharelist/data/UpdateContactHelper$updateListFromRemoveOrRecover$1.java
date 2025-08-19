package com.ss.android.ugc.aweme.im.share.sharelist.data;

import X.C1082780eAr;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromRemoveOrRecover$1", f = "UpdateContactHelper.kt", i = {1}, l = {67, 70}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class UpdateContactHelper$updateListFromRemoveOrRecover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C1082780eAr> $list;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateContactHelper$updateListFromRemoveOrRecover$1(List<C1082780eAr> list, Continuation<? super UpdateContactHelper$updateListFromRemoveOrRecover$1> continuation) {
        super(2, continuation);
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateContactHelper$updateListFromRemoveOrRecover$1(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r5 = 2
            r6 = 1
            java.lang.String r4 = "remove_list"
            if (r0 == 0) goto L2f
            if (r0 == r6) goto L9c
            if (r0 != r5) goto L94
            java.lang.Object r3 = r13.L$0
            java.util.List r3 = (java.util.List) r3
            kotlin.ResultKt.throwOnFailure(r14)
        L17:
            X.0yIq r2 = X.C1856490yIm.LIZ(r4)
            if (r2 != 0) goto L25
            X.0yIq r2 = new X.0yIq
            java.lang.String r1 = "remove_list"
            r0 = 0
            r2.<init>(r1, r0, r0, r0)
        L25:
            X.0yIq r0 = X.C1856530yIq.LIZ(r2, r3)
            X.C1856490yIm.LJ(r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.List<X.0eAr> r1 = r13.$list
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L43:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r1.next()
            X.0eAr r0 = (X.C1082780eAr) r0
            X.0Lr3 r7 = new X.0Lr3
            java.lang.Integer r8 = r0.LIZJ()
            r9 = 0
            java.lang.String r10 = r0.LIZLLL()
            java.lang.String r11 = r0.LIZIZ()
            r12 = r9
            r7.<init>(r8, r9, r10, r11, r12)
            r3.add(r7)
            goto L43
        L66:
            boolean r0 = com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper.LIZ(r4)
            if (r0 != 0) goto L77
            r13.label = r6
            java.lang.String r0 = "updateShareContact key: remove_list disallowed by server"
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r13)
            if (r0 != r2) goto L9f
            return r2
        L77:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CrossUpdateContactSource updateShareContact key: remove_list, result: "
            r1.append(r0)
            java.util.List<X.0eAr> r0 = r13.$list
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r13.L$0 = r3
            r13.label = r5
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r13)
            if (r0 != r2) goto L17
            return r2
        L94:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9c:
            kotlin.ResultKt.throwOnFailure(r14)
        L9f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.data.UpdateContactHelper$updateListFromRemoveOrRecover$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
