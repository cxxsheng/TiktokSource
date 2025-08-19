package com.ss.android.ugc.aweme.longvideo.presenter;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1", f = "LongVideoFeedSubmitHistoryPresenter.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $albumId;
    public final /* synthetic */ String $episodeId;
    public final /* synthetic */ Aweme $it;
    public final /* synthetic */ int $seq;
    public int label;
    public final /* synthetic */ LongVideoFeedSubmitHistoryPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1(String str, String str2, int i, LongVideoFeedSubmitHistoryPresenter longVideoFeedSubmitHistoryPresenter, Aweme aweme, Continuation<? super LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1> continuation) {
        super(2, continuation);
        this.$albumId = str;
        this.$episodeId = str2;
        this.$seq = i;
        this.this$0 = longVideoFeedSubmitHistoryPresenter;
        this.$it = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1(this.$albumId, this.$episodeId, this.$seq, this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                LongVideoApi longVideoApi = LongVideoApi.LIZ;
                LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
                String str = this.$albumId;
                String str2 = this.$episodeId;
                int i2 = this.$seq;
                LongVideoFeedSubmitHistoryPresenter longVideoFeedSubmitHistoryPresenter = this.this$0;
                int i3 = (int) longVideoFeedSubmitHistoryPresenter.e;
                int i4 = ((int) longVideoFeedSubmitHistoryPresenter.f) * 1000;
                this.label = 1;
                if (apiLIZ.submitHistoryCoroutine(str, str2, i2, i3, i4, 0, "", "", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submit history success.");
            sb.append(this.$it);
            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoFeedSubmitHistoryPresenter$submitWatchedHistory$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("submit history success.");
            sb2.append(this.$it);
            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
