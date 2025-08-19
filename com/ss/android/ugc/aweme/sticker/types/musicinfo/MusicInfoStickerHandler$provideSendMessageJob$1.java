package com.ss.android.ugc.aweme.sticker.types.musicinfo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler$provideSendMessageJob$1", f = "MusicInfoStickerHandler.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MusicInfoStickerHandler$provideSendMessageJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ double $fps;
    public int label;
    public final /* synthetic */ MusicInfoStickerHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInfoStickerHandler$provideSendMessageJob$1(MusicInfoStickerHandler musicInfoStickerHandler, double d, Continuation<? super MusicInfoStickerHandler$provideSendMessageJob$1> continuation) {
        super(2, continuation);
        this.this$0 = musicInfoStickerHandler;
        this.$fps = d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicInfoStickerHandler$provideSendMessageJob$1(this.this$0, this.$fps, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MusicInfoStickerHandler musicInfoStickerHandler = this.this$0;
            Flow flowSample = FlowKt.sample(FlowKt__MergeKt.flattenMerge$default(FlowKt.flowOf((Object[]) new Flow[]{musicInfoStickerHandler.q, musicInfoStickerHandler.r}), 0, 1, null), (long) (1000 / this.$fps));
            final MusicInfoStickerHandler musicInfoStickerHandler2 = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0LWk
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objCreateFailure;
                    Pair pair = (Pair) obj2;
                    MusicInfoStickerHandler musicInfoStickerHandler3 = musicInfoStickerHandler2;
                    Deferred<C1DW8> deferred = musicInfoStickerHandler3.k;
                    if (deferred != null) {
                        try {
                            C1DW8 completed = deferred.getCompleted();
                            long jM3396unboximpl = ((Duration) pair.getFirst()).m3396unboximpl();
                            DurationUnit durationUnit = DurationUnit.SECONDS;
                            completed.LIZ(Boxing.boxDouble(Duration.m3384toDoubleimpl(jM3396unboximpl, durationUnit)));
                            completed.LIZLLL(Boxing.boxDouble(Duration.m3384toDoubleimpl(((Duration) pair.getSecond()).m3396unboximpl(), durationUnit)));
                            musicInfoStickerHandler3.LJIIJJI(completed);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.mus116.MusicInfoStickerHandler$provideSendMessageJob$1$1", "emit", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowSample.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
