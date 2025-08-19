package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$generateChapter$3", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {519, 525, 527}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$generateChapter$3 extends SuspendLambda implements Function3<FlowCollector<? super C407880FsF>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<List<C407880FsF>> $responseList;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$generateChapter$3(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Ref.ObjectRef<List<C407880FsF>> objectRef, Continuation<? super GenerateSmartChapterWithFlowHelper$generateChapter$3> continuation) {
        super(3, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$responseList = objectRef;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return new GenerateSmartChapterWithFlowHelper$generateChapter$3(this.this$0, this.$responseList, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r9 = r11
            int r0 = r9.label
            r3 = 3
            r4 = 2
            r10 = 1
            if (r0 == 0) goto L1a
            if (r0 == r10) goto L31
            if (r0 == r4) goto L80
            if (r0 == r3) goto L80
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r5 = r9.this$0
            r6 = 0
            int r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIIZ
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r8 = 98
            r9.label = r10
            java.lang.Object r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIILJJIL(r5, r6, r7, r8, r9, r10)
            if (r0 != r2) goto L34
            return r2
        L31:
            kotlin.ResultKt.throwOnFailure(r12)
        L34:
            kotlin.jvm.internal.Ref$ObjectRef<java.util.List<X.0FsF>> r0 = r9.$responseList
            T r1 = r0.element
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L5d
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5d
        L47:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZ
            long r5 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r3 = r9.this$0
            long r0 = r3.LJIJI
            long r5 = r5 - r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZJ = r5
            r9.label = r4
            java.lang.Object r0 = r3.LJFF(r9)
            if (r0 != r2) goto L83
            return r2
        L5d:
            java.util.Iterator r1 = r1.iterator()
        L61:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r1.next()
            X.0FsF r0 = (X.C407880FsF) r0
            int r0 = r0.LIZ()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r1 = r9.this$0
            r9.label = r3
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil$ResultType r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.ResultType.FAIL
            java.lang.Object r0 = r1.LJIILL(r0, r9)
            if (r0 != r2) goto L83
            return r2
        L80:
            kotlin.ResultKt.throwOnFailure(r12)
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$generateChapter$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
