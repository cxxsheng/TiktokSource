package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {1028, 1029}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $maxProgress;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, int i, Continuation<? super GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
        this.$maxProgress = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1(this.this$0, this.$maxProgress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $maxProgress;
        public int label;
        public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = generateSmartChapterWithFlowHelper;
            this.$maxProgress = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$maxProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Job job = this.this$0.LJIIZILJ;
                if (job != null && job.isCancelled()) {
                    return Unit.INSTANCE;
                }
                GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
                int i = generateSmartChapterWithFlowHelper.LJJIFFI;
                int i2 = this.$maxProgress;
                if (i >= i2) {
                    return Unit.INSTANCE;
                }
                int i3 = i + 1;
                generateSmartChapterWithFlowHelper.LJIJJLI = i3;
                GenerateSmartChapterWithFlowHelper.LJIJ(generateSmartChapterWithFlowHelper, RangesKt___RangesKt.coerceAtMost(i3, i2), 300L, 4);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004f -> B:9:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L16
            if (r0 == r5) goto L38
            if (r0 == r6) goto L16
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L16:
            kotlin.ResultKt.throwOnFailure(r9)
        L19:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r0 = r8.this$0
            int r1 = r0.LJIJJLI
            int r0 = r8.$maxProgress
            if (r1 >= r0) goto L55
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterOptExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0LRx r0 = (X.C547340LRx) r0
            if (r0 == 0) goto L52
            long r0 = r0.LJFF()
        L2f:
            r8.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
            if (r0 != r7) goto L3b
            return r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
        L3b:
            kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1$1 r3 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1$1
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r2 = r8.this$0
            int r1 = r8.$maxProgress
            r0 = 0
            r3.<init>(r2, r1, r0)
            r8.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r4, r3, r8)
            if (r0 != r7) goto L19
            return r7
        L52:
            r0 = 1000(0x3e8, double:4.94E-321)
            goto L2f
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$doUpdateGenerateProgressUIOpt$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
