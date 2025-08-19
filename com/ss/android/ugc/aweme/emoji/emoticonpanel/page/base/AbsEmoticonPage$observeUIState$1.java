package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base;

import X.C1739970vGq;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage$observeUIState$1", f = "AbsEmoticonPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class AbsEmoticonPage$observeUIState$1 extends SuspendLambda implements Function2<C1739970vGq, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbsEmoticonPage<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsEmoticonPage$observeUIState$1(AbsEmoticonPage<T> absEmoticonPage, Continuation<? super AbsEmoticonPage$observeUIState$1> continuation) {
        super(2, continuation);
        this.this$0 = absEmoticonPage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsEmoticonPage$observeUIState$1 absEmoticonPage$observeUIState$1 = new AbsEmoticonPage$observeUIState$1(this.this$0, continuation);
        absEmoticonPage$observeUIState$1.L$0 = obj;
        return absEmoticonPage$observeUIState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1739970vGq c1739970vGq, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1739970vGq, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            if (r0 != 0) goto L6a
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r3 = r4.L$0
            X.0vGq r3 = (X.C1739970vGq) r3
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<T> r0 = r4.this$0
            java.lang.String r2 = r0.LJIILIIL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dataList-onEach ,data.size="
            r1.append(r0)
            java.util.List<com.ss.android.ugc.aweme.emoji.base.BaseEmoji> r0 = r3.LIZIZ
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = ",currentStatus="
            r1.append(r0)
            X.0vHc r0 = r3.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r2, r0)
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<T> r1 = r4.this$0
            android.view.View r0 = r1.LJ
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM r0 = r1.LIZ
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r0 = r0.LJIIJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<T> r1 = r4.this$0
            boolean r0 = r1.LJIIL
            if (r0 != 0) goto L5f
            java.lang.String r1 = r1.LJIILIIL()
            java.lang.String r0 = "observeUIState but firRender not complete"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1, r0)
        L5c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<T> r1 = r4.this$0
            java.lang.String r0 = "observeUIState"
            r1.LJJIIJ(r0)
            goto L5c
        L67:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage$observeUIState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
