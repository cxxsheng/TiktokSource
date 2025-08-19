package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import X.C19VI;
import X.C532140KnB;
import X.C532160KnD;
import X.C532170KnE;
import io.reactivex.functions.Consumer;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes5.dex */
public final class VisualSpeechRepository {
    public static MutableSharedFlow LIZIZ;
    public static Deferred<? extends Object> LIZJ;
    public static final VisualSpeechRepository LIZ = new VisualSpeechRepository();
    public static final Mutex LIZLLL = MutexKt.Mutex$default(false, 1, null);

    public static final class UncaughtCoroutineExceptionHandler extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final Consumer<C532140KnB> a;

        public UncaughtCoroutineExceptionHandler(Consumer<C532140KnB> consumer) {
            super(CoroutineExceptionHandler.Key);
            this.a = consumer;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public final void handleException(CoroutineContext context, Throwable exception) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(exception, "exception");
            BuildersKt__Builders_commonKt.launch$default(C532160KnD.b, null, null, new VisualSpeechRepository$UncaughtCoroutineExceptionHandler$handleException$1(this, exception, null), 3, null);
        }
    }

    public static void LIZ(C19VI c19vi, Consumer consumer) {
        C532170KnE c532170KnE = C532170KnE.b;
        LIZJ = BuildersKt__Builders_commonKt.async$default(c532170KnE, c532170KnE.getCoroutineContext().plus(new UncaughtCoroutineExceptionHandler(consumer)), null, new VisualSpeechRepository$paragraphs$1(c19vi, consumer, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.ss.android.ugc.aweme.feed.model.VideoItemParams] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C19VI r11, io.reactivex.functions.Consumer<X.C532140KnB> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZIZ(X.19VI, io.reactivex.functions.Consumer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Type inference failed for: r13v3, types: [io.reactivex.functions.Consumer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C19VI r12, Y.AConsumerS273S0200000_12 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsWithLock$1
            if (r0 == 0) goto L29
            r6 = r14
            com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsWithLock$1 r6 = (com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsWithLock$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L29
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r7 = 2
            r10 = 1
            if (r0 == 0) goto L51
            if (r0 == r10) goto L3f
            if (r0 != r7) goto L37
            java.lang.Object r4 = r6.L$1
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            goto L2f
        L29:
            com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsWithLock$1 r6 = new com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository$paragraphsWithLock$1
            r6.<init>(r11, r14)
            goto L12
        L2f:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L34
            goto Lbb
        L34:
            r0 = move-exception
            goto Lc2
        L37:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3f:
            java.lang.Object r4 = r6.L$3
            java.lang.Object r3 = r6.L$2
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r13 = r6.L$1
            io.reactivex.functions.Consumer r13 = (io.reactivex.functions.Consumer) r13
            java.lang.Object r12 = r6.L$0
            X.19VI r12 = (X.C19VI) r12
            kotlin.ResultKt.throwOnFailure(r1)
            goto L69
        L51:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.sync.Mutex r3 = com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZLLL
            kotlinx.coroutines.flow.MutableSharedFlow r4 = com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZIZ
            r6.L$0 = r12
            r6.L$1 = r13
            r6.L$2 = r3
            r6.L$3 = r4
            r6.label = r10
            java.lang.Object r0 = r3.lock(r4, r6)
            if (r0 != r5) goto L69
            return r5
        L69:
            java.lang.String r8 = "VisualSpeechRepo"
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = "paragraphs request for "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lc1
            r2 = 0
            if (r12 == 0) goto L78
            goto L7a
        L78:
            r0 = r2
            goto L84
        L7a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.getAweme()     // Catch: java.lang.Throwable -> Lc1
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.getAid()     // Catch: java.lang.Throwable -> Lc1
        L84:
            r9.append(r0)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = " ..., enqueue: "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lc1
            kotlinx.coroutines.flow.MutableSharedFlow r0 = com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZIZ     // Catch: java.lang.Throwable -> Lc1
            r1 = 0
            if (r0 != 0) goto L92
            r10 = 0
        L92:
            r9.append(r10)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = ", "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lc1
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Throwable -> Lc1
            r9.append(r0)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r9)     // Catch: java.lang.Throwable -> Lc1
            X.C19VL.LIZIZ(r8, r0, r1)     // Catch: java.lang.Throwable -> Lc1
            com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository r0 = com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZ     // Catch: java.lang.Throwable -> Lc1
            r6.L$0 = r3     // Catch: java.lang.Throwable -> Lc1
            r6.L$1 = r4     // Catch: java.lang.Throwable -> Lc1
            r6.L$2 = r2     // Catch: java.lang.Throwable -> Lc1
            r6.L$3 = r2     // Catch: java.lang.Throwable -> Lc1
            r6.label = r7     // Catch: java.lang.Throwable -> Lc1
            java.lang.Object r0 = r0.LIZIZ(r12, r13, r6)     // Catch: java.lang.Throwable -> Lc1
            if (r0 != r5) goto Lbb
            return r5
        Lbb:
            r3.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc1:
            r0 = move-exception
        Lc2:
            r3.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository.LIZJ(X.19VI, Y.AConsumerS273S0200000_12, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
