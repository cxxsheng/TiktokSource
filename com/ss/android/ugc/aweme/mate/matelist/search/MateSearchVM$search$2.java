package com.ss.android.ugc.aweme.mate.matelist.search;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2", f = "MateSearchVM.kt", i = {}, l = {73, 76, 81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSearchVM$search$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $keyword;
    public int label;
    public final /* synthetic */ MateSearchVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchVM$search$2(String str, MateSearchVM mateSearchVM, Continuation<? super MateSearchVM$search$2> continuation) {
        super(2, continuation);
        this.$keyword = str;
        this.this$0 = mateSearchVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSearchVM$search$2(this.$keyword, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 3
            r8 = 2
            r5 = 1
            if (r0 == 0) goto L17
            if (r0 == r5) goto L25
            if (r0 == r8) goto L5e
            if (r0 != r7) goto L85
            kotlin.ResultKt.throwOnFailure(r10)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            r9.label = r5
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r6) goto L28
            return r6
        L25:
            kotlin.ResultKt.throwOnFailure(r10)
        L28:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "search start "
            r1.append(r0)
            java.lang.String r0 = r9.$keyword
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.mate.matelist.MateListUtils.LJFF(r0)
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM r1 = r9.this$0
            java.lang.String r0 = r9.$keyword
            r1.getClass()
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM.el1(r0)
            kotlinx.coroutines.CoroutineDispatcher r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2$foundList$1 r3 = new com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2$foundList$1
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM r2 = r9.this$0
            java.lang.String r1 = r9.$keyword
            r0 = 0
            r3.<init>(r2, r1, r0)
            r9.label = r8
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r9)
            if (r10 != r6) goto L61
            return r6
        L5e:
            kotlin.ResultKt.throwOnFailure(r10)
        L61:
            java.util.List r10 = (java.util.List) r10
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "search finish, found:"
            r1.append(r0)
            int r0 = r10.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.mate.matelist.MateListUtils.LJFF(r0)
            com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM r0 = r9.this$0
            r9.label = r7
            java.lang.Object r0 = r0.cl1(r10, r5, r9)
            if (r0 != r6) goto L14
            return r6
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM$search$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
