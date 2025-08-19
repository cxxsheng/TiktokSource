package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.formatlvideo.presenter.FormatHighLightPresenter$submitWatchedHistory$1$1", f = "FormatHighLightPresenter.kt", i = {}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FormatHighLightPresenter$submitWatchedHistory$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $albumId;
    public final /* synthetic */ String $episodeId;
    public final /* synthetic */ Ref.ObjectRef<String> $highlightId;
    public final /* synthetic */ Aweme $it;
    public final /* synthetic */ Ref.LongRef $reportMS;
    public final /* synthetic */ int $seq;
    public final /* synthetic */ Ref.IntRef $startMsec;
    public int label;
    public final /* synthetic */ FormatHighLightPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatHighLightPresenter$submitWatchedHistory$1$1(String str, String str2, int i, Ref.LongRef longRef, FormatHighLightPresenter formatHighLightPresenter, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, Aweme aweme, Continuation<? super FormatHighLightPresenter$submitWatchedHistory$1$1> continuation) {
        super(2, continuation);
        this.$albumId = str;
        this.$episodeId = str2;
        this.$seq = i;
        this.$reportMS = longRef;
        this.this$0 = formatHighLightPresenter;
        this.$startMsec = intRef;
        this.$highlightId = objectRef;
        this.$it = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatHighLightPresenter$submitWatchedHistory$1$1(this.$albumId, this.$episodeId, this.$seq, this.$reportMS, this.this$0, this.$startMsec, this.$highlightId, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int duration;
        Video video;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IRelatedVideoService.Companion.get().LJJIIJZLJL();
                LongVideoApi longVideoApi = LongVideoApi.LIZ;
                String str = this.$albumId;
                String str2 = this.$episodeId;
                int i2 = this.$seq;
                int i3 = (int) this.$reportMS.element;
                Aweme aweme = this.this$0.h;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                int i4 = this.$startMsec.element;
                String str3 = this.$highlightId.element;
                String eventType = this.this$0.g.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                this.label = 1;
                if (longVideoApi.LIZIZ(str, str2, i2, i3, duration, i4, str3, eventType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.for21.pre.FormatHighLightPresenter$submitWatchedHistory$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
