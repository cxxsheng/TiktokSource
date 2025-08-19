package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C547570LSu;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0}, l = {795, 796}, m = "invokeSuspend", n = {"zipFilePath"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C547570LSu>, Object> {
    public final /* synthetic */ List<String> $bmpPathList;
    public Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1(List<String> list, GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1> continuation) {
        super(2, continuation);
        this.$bmpPathList = list;
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1(this.$bmpPathList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C547570LSu> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r5 = r17
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r9 = r16
            int r0 = r9.label
            r7 = 0
            r2 = 2
            r4 = 1
            if (r0 == 0) goto L17
            if (r0 == r4) goto L85
            if (r0 != r2) goto L99
            kotlin.ResultKt.throwOnFailure(r5)
        L16:
            return r5
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            android.content.Context r1 = X.C765500Tth.LIZIZ()
            java.util.List<java.lang.String> r6 = r9.$bmpPathList
            java.lang.String r0 = "bmpPathList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r1 == 0) goto L69
            java.io.File r0 = X.C548070LUs.LIZIZ(r1)
            java.lang.String r5 = r0.getPath()
            int r0 = r6.size()
            if (r0 <= 0) goto L69
            r0 = 0
            java.lang.Object r10 = r6.get(r0)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            java.lang.String r0 = "/"
            java.lang.String[] r11 = new java.lang.String[]{r0}
            r12 = 0
            r14 = 6
            r13 = r12
            r15 = r7
            java.util.List r0 = kotlin.text.StringsKt.split$default(r10, r11, r12, r13, r14, r15)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = ".zip"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r1 = X.C0HQ2.LJFF(r5, r0, r6)
            if (r1 != 0) goto L6b
        L69:
            java.lang.String r1 = ""
        L6b:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r9.this$0
            java.util.List<java.lang.String> r0 = r0.LJIIJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r5 = r9.this$0
            r6 = 0
            int r8 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIIJZLJL
            r10 = 3
            r9.L$0 = r1
            r9.label = r4
            java.lang.Object r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIILJJIL(r5, r6, r7, r8, r9, r10)
            if (r0 != r3) goto L8c
            return r3
        L85:
            java.lang.Object r1 = r9.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L8c:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r9.this$0
            r9.L$0 = r7
            r9.label = r2
            java.lang.Object r5 = r0.LJIL(r1, r9)
            if (r5 != r3) goto L16
            return r3
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$realExtractFrame$uploadDeferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
