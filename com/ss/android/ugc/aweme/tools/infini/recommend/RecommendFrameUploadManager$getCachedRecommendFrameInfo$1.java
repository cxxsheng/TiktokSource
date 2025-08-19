package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C521140KPd;
import X.C731250SfY;
import X.InterfaceC521120KPb;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1", f = "RecommendFrameUploadManager.kt", i = {1}, l = {MotionEventCompat.AXIS_GENERIC_14, 51, 58}, m = "invokeSuspend", n = {"filePath"}, s = {"L$1"})
/* loaded from: classes5.dex */
public final class RecommendFrameUploadManager$getCachedRecommendFrameInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.BooleanRef $allMatch;
    public final /* synthetic */ InterfaceC521120KPb $callback;
    public final /* synthetic */ List<String> $filePathList;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameUploadManager$getCachedRecommendFrameInfo$1(List<String> list, Ref.BooleanRef booleanRef, InterfaceC521120KPb interfaceC521120KPb, Continuation<? super RecommendFrameUploadManager$getCachedRecommendFrameInfo$1> continuation) {
        super(2, continuation);
        this.$filePathList = list;
        this.$allMatch = booleanRef;
        this.$callback = interfaceC521120KPb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFrameUploadManager$getCachedRecommendFrameInfo$1(this.$filePathList, this.$allMatch, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$1", f = "RecommendFrameUploadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC521120KPb $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC521120KPb interfaceC521120KPb, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = interfaceC521120KPb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, continuation);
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
                this.$callback.LIZ(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$2", f = "RecommendFrameUploadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.BooleanRef $allMatch;
        public final /* synthetic */ InterfaceC521120KPb $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.BooleanRef booleanRef, InterfaceC521120KPb interfaceC521120KPb, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$allMatch = booleanRef;
            this.$callback = interfaceC521120KPb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$allMatch, this.$callback, continuation);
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
                C731250SfY c731250SfY = null;
                if (this.$allMatch.element) {
                    InterfaceC521120KPb interfaceC521120KPb = this.$callback;
                    C521140KPd c521140KPd = RecommendFrameUploadManager.LIZIZ;
                    if (c521140KPd != null) {
                        c731250SfY = c521140KPd.LIZJ;
                    }
                    interfaceC521120KPb.LIZ(c731250SfY);
                } else {
                    RecommendFrameUploadManager.LIZIZ = null;
                    this.$callback.LIZ(null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0051 -> B:22:0x005d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r6 = 3
            r3 = 2
            r7 = 1
            r4 = 0
            if (r0 == 0) goto L18
            if (r0 == r7) goto Lc5
            if (r0 == r3) goto L54
            if (r0 != r6) goto Lbd
            kotlin.ResultKt.throwOnFailure(r12)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0KPd r0 = com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager.LIZIZ
            if (r0 != 0) goto L33
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$1 r1 = new com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$1
            X.0KPb r0 = r11.$callback
            r1.<init>(r0, r4)
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r11)
            if (r0 != r5) goto Lc8
            return r5
        L33:
            java.util.List<java.lang.String> r0 = r11.$filePathList
            java.util.Iterator r2 = r0.iterator()
        L39:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r10 = r2.next()
            java.lang.String r10 = (java.lang.String) r10
            com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager r0 = com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager.LIZ
            r11.L$0 = r2
            r11.L$1 = r10
            r11.label = r3
            java.lang.Object r12 = r0.LIZ(r10, r11)
            if (r12 != r5) goto L5d
            return r5
        L54:
            java.lang.Object r10 = r11.L$1
            java.lang.Object r2 = r11.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r12)
        L5d:
            kotlin.Pair r12 = (kotlin.Pair) r12
            java.lang.Object r9 = r12.getFirst()
            java.lang.Object r8 = r12.getSecond()
            X.0KPd r0 = com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager.LIZIZ
            if (r0 == 0) goto L9c
            java.util.List<X.0KPc> r0 = r0.LIZIZ
            if (r0 == 0) goto L9c
            java.util.Iterator r7 = r0.iterator()
        L73:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r1 = r7.next()
            r0 = r1
            X.0KPc r0 = (X.C521130KPc) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto L73
        L88:
            X.0KPc r1 = (X.C521130KPc) r1
            if (r1 == 0) goto L9c
            java.lang.String r0 = r1.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L9c
            java.lang.String r0 = r1.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L39
        L9c:
            kotlin.jvm.internal.Ref$BooleanRef r1 = r11.$allMatch
            r0 = 0
            r1.element = r0
        La1:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$2 r2 = new com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1$2
            kotlin.jvm.internal.Ref$BooleanRef r1 = r11.$allMatch
            X.0KPb r0 = r11.$callback
            r2.<init>(r1, r0, r4)
            r11.L$0 = r4
            r11.L$1 = r4
            r11.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r11)
            if (r0 != r5) goto L15
            return r5
        Lbb:
            r1 = r4
            goto L88
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc5:
            kotlin.ResultKt.throwOnFailure(r12)
        Lc8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.recommend.RecommendFrameUploadManager$getCachedRecommendFrameInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
