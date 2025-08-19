package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish;

import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$5", f = "SearchAiVideoPublish.kt", i = {0, 1}, l = {204, 207}, m = "invokeSuspend", n = {"progress", "progress"}, s = {"I$0", "I$0"})
/* loaded from: classes45.dex */
public final class SearchAiVideoPublish$Companion$shareVideo$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ProgressBar $circularProgress;
    public final /* synthetic */ boolean $disableNLE;
    public final /* synthetic */ Ref.BooleanRef $isRenderingVideo;
    public final /* synthetic */ TextView $progressText;
    public int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiVideoPublish$Companion$shareVideo$5(Ref.BooleanRef booleanRef, ProgressBar progressBar, boolean z, TextView textView, Continuation<? super SearchAiVideoPublish$Companion$shareVideo$5> continuation) {
        super(2, continuation);
        this.$isRenderingVideo = booleanRef;
        this.$circularProgress = progressBar;
        this.$disableNLE = z;
        this.$progressText = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiVideoPublish$Companion$shareVideo$5(this.$isRenderingVideo, this.$circularProgress, this.$disableNLE, this.$progressText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003a -> B:24:0x004f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0047 -> B:24:0x004f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L16
            if (r0 == r3) goto L4a
            if (r0 == r4) goto L4a
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L16:
            kotlin.ResultKt.throwOnFailure(r8)
            r2 = 0
        L1a:
            r1 = 99
            if (r2 >= r1) goto L6c
            kotlin.jvm.internal.Ref$BooleanRef r0 = r7.$isRenderingVideo
            boolean r0 = r0.element
            if (r0 == 0) goto L6c
            android.widget.ProgressBar r0 = r7.$circularProgress
            int r0 = r0.getProgress()
            if (r0 == r1) goto L6c
            boolean r0 = r7.$disableNLE
            if (r0 == 0) goto L3d
            r7.I$0 = r2
            r7.label = r3
            r0 = 50
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r5) goto L4f
            return r5
        L3d:
            r7.I$0 = r2
            r7.label = r4
            r0 = 150(0x96, double:7.4E-322)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r5) goto L4f
            return r5
        L4a:
            int r2 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
        L4f:
            int r2 = r2 + 1
            android.widget.ProgressBar r0 = r7.$circularProgress
            r0.setProgress(r2)
            android.widget.TextView r6 = r7.$progressText
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 37
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.setText(r0)
            goto L1a
        L6c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
