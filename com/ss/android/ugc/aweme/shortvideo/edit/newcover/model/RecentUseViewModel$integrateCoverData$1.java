package com.ss.android.ugc.aweme.shortvideo.edit.newcover.model;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel$integrateCoverData$1", f = "RecentUseViewModel.kt", i = {1}, l = {65, 70}, m = "invokeSuspend", n = {"dataFromRecent"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class RecentUseViewModel$integrateCoverData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isVerticalTemplate;
    public Object L$0;
    public int label;
    public final /* synthetic */ RecentUseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentUseViewModel$integrateCoverData$1(RecentUseViewModel recentUseViewModel, boolean z, Continuation<? super RecentUseViewModel$integrateCoverData$1> continuation) {
        super(2, continuation);
        this.this$0 = recentUseViewModel;
        this.$isVerticalTemplate = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentUseViewModel$integrateCoverData$1(this.this$0, this.$isVerticalTemplate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[LOOP:0: B:8:0x0021->B:10:0x0027, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0175  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel$integrateCoverData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
