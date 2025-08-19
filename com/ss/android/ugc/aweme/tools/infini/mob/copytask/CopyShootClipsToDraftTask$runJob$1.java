package com.ss.android.ugc.aweme.tools.infini.mob.copytask;

import X.C0TWS;
import X.C1G59;
import X.C748780TIr;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask.GeneralInfiniClipsCopyTask;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.mob.copytask.CopyShootClipsToDraftTask$runJob$1", f = "CopyShootClipsToDraft.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class CopyShootClipsToDraftTask$runJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CopyShootClipsToDraftTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyShootClipsToDraftTask$runJob$1(CopyShootClipsToDraftTask copyShootClipsToDraftTask, Continuation<? super CopyShootClipsToDraftTask$runJob$1> continuation) {
        super(2, continuation);
        this.this$0 = copyShootClipsToDraftTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CopyShootClipsToDraftTask$runJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.mob.copytask.CopyShootClipsToDraftTask$runJob$1$1", f = "CopyShootClipsToDraft.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.mob.copytask.CopyShootClipsToDraftTask$runJob$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $start;
        public int label;
        public final /* synthetic */ CopyShootClipsToDraftTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CopyShootClipsToDraftTask copyShootClipsToDraftTask, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = copyShootClipsToDraftTask;
            this.$start = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$start, continuation);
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
                CopyShootClipsToDraftTask copyShootClipsToDraftTask = this.this$0;
                GeneralInfiniClipsCopyTask generalInfiniClipsCopyTask = copyShootClipsToDraftTask.LJFF;
                Intrinsics.checkNotNull(generalInfiniClipsCopyTask);
                C0TWS c0tws = generalInfiniClipsCopyTask.LJ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ToolsExtKt.runInUIThread(new ALambdaS542S0200000_17(copyShootClipsToDraftTask, c0tws, 73));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateInfiniAndNLEData spend: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "[CopyShootClipsToDraftTask] copyOriginalToDraft post result success");
                copyShootClipsToDraftTask.LIZLLL.setValue(C748780TIr.LIZIZ);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0165 A[Catch: Exception -> 0x01bf, TryCatch #1 {Exception -> 0x01bf, blocks: (B:41:0x012e, B:43:0x0141, B:52:0x0159, B:53:0x015f, B:55:0x0165, B:57:0x016d, B:58:0x0171, B:60:0x0193, B:61:0x0197, B:44:0x0147, B:49:0x014f), top: B:100:0x012e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.mob.copytask.CopyShootClipsToDraftTask$runJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
