package com.ss.android.ugc.aweme.backflow.command.utils;

import X.C1128270fME;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.utils.ShareTimingTracker$reportEvent$1", f = "ShareTimingTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShareTimingTracker$reportEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ RecordStage $stage;
    public final /* synthetic */ long $timingInMs;
    public final /* synthetic */ String $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareTimingTracker$reportEvent$1(String str, long j, RecordStage recordStage, String str2, Continuation<? super ShareTimingTracker$reportEvent$1> continuation) {
        super(2, continuation);
        this.$eventName = str;
        this.$timingInMs = j;
        this.$stage = recordStage;
        this.$type = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareTimingTracker$reportEvent$1(this.$eventName, this.$timingInMs, this.$stage, this.$type, continuation);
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
            try {
                C1128270fME c1128270fME = C1128270fME.a;
                String str = this.$eventName;
                long j = this.$timingInMs;
                RecordStage recordStage = this.$stage;
                String str2 = this.$type;
                c1128270fME.getClass();
                C1128270fME.LJIJ(str, j, recordStage, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ut.ShareTimingTracker$reportEvent$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C1128270fME c1128270fME2 = C1128270fME.a;
                RecordStage recordStage2 = this.$stage;
                c1128270fME2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msg = ");
                sb.append(e.getMessage());
                sb.append(", stage = ");
                sb.append(recordStage2);
                CrashlyticsWrapper.log(6, "ShareTimingTracker", StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
