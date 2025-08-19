package com.ss.android.ugc.aweme.tools.draft.monitor.tracker;

import X.C2268221DjV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class DraftEventTracker {
    public static final DraftEventTracker LIZ = new DraftEventTracker();
    public static final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);
    public static final CoroutineScope LIZJ;
    public static final Channel<String> LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    static {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        LIZJ = CoroutineScope;
        LIZLLL = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(666));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(667));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$1", f = "DraftEventTracker.kt", i = {}, l = {31, 32}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003f -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 2
                r3 = 1
                if (r0 == 0) goto L42
                if (r0 == r3) goto L20
                if (r0 != r4) goto L4c
                java.lang.Object r2 = r6.L$0
                kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
                kotlin.ResultKt.throwOnFailure(r7)
            L15:
                r6.L$0 = r2
                r6.label = r3
                java.lang.Object r7 = r2.hasNext(r6)
                if (r7 != r5) goto L27
                return r5
            L20:
                java.lang.Object r2 = r6.L$0
                kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
                kotlin.ResultKt.throwOnFailure(r7)
            L27:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r0 = r7.booleanValue()
                if (r0 == 0) goto L54
                java.lang.Object r1 = r2.next()
                java.lang.String r1 = (java.lang.String) r1
                com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker r0 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker.LIZ
                r6.L$0 = r2
                r6.label = r4
                java.lang.Object r0 = r0.LIZIZ(r1, r6)
                if (r0 != r5) goto L15
                return r5
            L42:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.channels.Channel<java.lang.String> r0 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker.LIZLLL
                kotlinx.coroutines.channels.ChannelIterator r2 = r0.iterator()
                goto L15
            L4c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L54:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void LIZ(DraftTrackEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((Number) LJ.getValue()).intValue());
            sb.append(" | ");
            sb.append((Integer) LJFF.getValue());
            sb.append(" | ");
            sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
            sb.append(" | ");
            Result.m1866constructorimpl(BuildersKt__Builders_commonKt.launch$default(LIZJ, null, null, new DraftEventTracker$log$1$1(event, StringBuilderCache.release(sb), null), 3, null));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.DraftEventTracker", "l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            r14 = this;
            java.lang.String r8 = "1"
            java.lang.String r7 = "wrtfi"
            java.lang.String r6 = "c.s.a.u.aw.t.dr.mon.tra8.DraftEventTracker"
            r4 = r16
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$writeToFile$1
            if (r0 == 0) goto L34
            r3 = r4
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$writeToFile$1 r3 = (com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$writeToFile$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L34
            int r2 = r2 - r1
            r3.label = r2
        L1a:
            java.lang.Object r2 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r9 = 1
            r5 = 0
            if (r0 == 0) goto L42
            if (r0 != r9) goto L3a
            java.lang.Object r4 = r3.L$1
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            java.lang.Object r15 = r3.L$0
            java.lang.String r15 = (java.lang.String) r15
            kotlin.ResultKt.throwOnFailure(r2)
            goto L54
        L34:
            com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$writeToFile$1 r3 = new com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker$writeToFile$1
            r3.<init>(r14, r4)
            goto L1a
        L3a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L42:
            kotlin.ResultKt.throwOnFailure(r2)
            kotlinx.coroutines.sync.Mutex r4 = com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker.LIZIZ
            r3.L$0 = r15
            r3.L$1 = r4
            r3.label = r9
            java.lang.Object r0 = r4.lock(r5, r3)
            if (r0 != r1) goto L54
            return r1
        L54:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            X.0ThI r0 = r0.LIZ()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            X.0zS2 r0 = r0.getFileProvider()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            java.lang.String r0 = r0.LIZJ(r5)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            r1.append(r0)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            java.lang.String r0 = "draft_db_journey.log"
            r1.append(r0)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            java.lang.String r13 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r13)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            if (r0 != 0) goto L7d
            com.ss.android.ugc.tools.utils.FileUtils.LJII(r13, r9)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
        L7d:
            r12 = 0
            java.io.File r3 = X.C1898770zOy.LIZ(r13, r12)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            long r10 = r3.length()     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            r1 = 8388608(0x800000, double:4.144523E-317)
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 < 0) goto L95
            java.io.File r1 = X.C1898770zOy.LIZ(r13, r12)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            r0 = 5
            com.ss.android.ugc.aweme.video.FileHelper.LJIJJLI(r0, r1)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
        L95:
            r0 = 2
            java.io.FileWriter r2 = X.C1898770zOy.LJI(r3, r9, r0)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            r2.append(r15)     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "\n"
            r2.append(r0)     // Catch: java.lang.Throwable -> La6
            kotlin.io.CloseableKt.closeFinally(r2, r5)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            goto Ld4
        La6:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)     // Catch: java.lang.Throwable -> Laf
            throw r1     // Catch: java.lang.Throwable -> Lad
        Lad:
            r0 = move-exception
            goto Lb1
        Laf:
            r0 = move-exception
            r1 = r5
        Lb1:
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
            throw r0     // Catch: java.io.IOException -> Lb5 java.lang.Throwable -> Lda
        Lb5:
            r3 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r6, r7, r0, r8)     // Catch: java.lang.Throwable -> Lda
            java.io.PrintStream r2 = java.lang.System.err     // Catch: java.lang.Throwable -> Lda
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "Error writing to file: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = r3.getMessage()     // Catch: java.lang.Throwable -> Lda
            r1.append(r0)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lda
            r2.println(r0)     // Catch: java.lang.Throwable -> Lda
        Ld4:
            r4.unlock(r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lda:
            r0 = move-exception
            r4.unlock(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftEventTracker.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
