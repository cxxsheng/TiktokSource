package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$observeBizTopPositionChange$1", f = "MateListSimpleSortVM.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$observeBizTopPositionChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow<Integer> $bizTopPosition;
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListSimpleSortVM$observeBizTopPositionChange$1(Flow<Integer> flow, MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSimpleSortVM$observeBizTopPositionChange$1> continuation) {
        super(2, continuation);
        this.$bizTopPosition = flow;
        this.this$0 = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$observeBizTopPositionChange$1(this.$bizTopPosition, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Flow<Integer> flow = this.$bizTopPosition;
            final MateListSimpleSortVM mateListSimpleSortVM = this.this$0;
            FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0EYr
                /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r16, kotlin.coroutines.Continuation r17) {
                    /*
                        r15 = this;
                        r0 = r16
                        java.lang.Number r0 = (java.lang.Number) r0
                        int r5 = r0.intValue()
                        com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM r3 = r1
                        X.0EYo r0 = r3.d
                        if (r0 == 0) goto L7c
                        java.util.List r0 = r0.GL0()
                        if (r0 == 0) goto L7c
                        X.0EYo r0 = r3.d
                        if (r0 == 0) goto L7c
                        java.util.List r2 = r0.GL0()
                        if (r2 == 0) goto L7c
                        int r1 = r2.size()
                        if (r1 == 0) goto L7c
                        r7 = 1
                        int r1 = r1 - r7
                        r4 = 0
                        int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r5)
                        int r9 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
                        java.lang.Object r1 = r2.get(r9)
                        X.0EgV r1 = (X.InterfaceC375120EgV) r1
                        boolean r0 = r1 instanceof X.C370810EYy
                        java.lang.String r8 = "onListScroll_"
                        r10 = 0
                        java.lang.String r6 = "mate_list_sort"
                        if (r0 != 0) goto Lc9
                        boolean r0 = r1 instanceof X.C370800EYx
                        if (r0 != 0) goto Lc9
                        boolean r0 = r1 instanceof X.C375070EgQ
                        if (r0 == 0) goto L7c
                        com.ss.android.ugc.aweme.utils.SocialLog r5 = com.ss.android.ugc.aweme.utils.SocialLog.LIZ
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        r2.append(r8)
                        r2.append(r9)
                        java.lang.String r0 = "_mate"
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        r5.LIZLLL(r6, r0)
                        X.0EgQ r1 = (X.C375070EgQ) r1
                        com.ss.android.ugc.aweme.profile.model.User r0 = r1.LIZ
                        boolean r0 = com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM.al1(r0)
                        if (r0 == 0) goto L7f
                        X.0EYy r1 = new X.0EYy
                        r1.<init>(r7)
                    L6d:
                        kotlinx.coroutines.CoroutineScope r9 = r3.f
                        if (r9 == 0) goto L7c
                        com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$onListScroll$1 r12 = new com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$onListScroll$1
                        r12.<init>(r1, r3, r10)
                        r13 = 3
                        r11 = r10
                        r14 = r10
                        kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
                    L7c:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L7f:
                        com.ss.android.ugc.aweme.profile.model.User r0 = r1.LIZ
                        java.lang.String r2 = com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM.Zk1(r0, r7)
                        java.util.Locale r1 = java.util.Locale.ROOT
                        java.lang.String r0 = "ROOT"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        java.lang.String r2 = r2.toLowerCase(r1)
                        java.lang.String r0 = "toLowerCase(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "createLetterTitle_firstLetterKey_"
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r5.LIZLLL(r6, r0)
                        int r0 = r2.length()
                        if (r0 == 0) goto L7c
                        java.lang.String r0 = "#"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 == 0) goto Lbd
                        X.0EYx r1 = new X.0EYx
                        r0 = -1
                        r1.<init>(r0)
                        goto L6d
                    Lbd:
                        X.0EYx r1 = new X.0EYx
                        char r0 = r2.charAt(r4)
                        int r0 = r0 + (-97)
                        r1.<init>(r0)
                        goto L6d
                    Lc9:
                        com.ss.android.ugc.aweme.utils.SocialLog r4 = com.ss.android.ugc.aweme.utils.SocialLog.LIZ
                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                        r2.append(r8)
                        r2.append(r9)
                        java.lang.String r0 = "_title_split"
                        r2.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                        r4.LIZLLL(r6, r0)
                        if (r1 != 0) goto L6d
                        goto L7c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C370740EYr.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
