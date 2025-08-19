package com.ss.android.ugc.aweme.feed.search_article;

import X.C1226560hul;
import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.search_article.FeedLongArticleViewModel$preloadLynxModel$1", f = "FeedLongArticleViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedLongArticleViewModel$preloadLynxModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ C1226560hul this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLongArticleViewModel$preloadLynxModel$1(Context context, VideoItemParams videoItemParams, C1226560hul c1226560hul, Continuation<? super FeedLongArticleViewModel$preloadLynxModel$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$videoItemParams = videoItemParams;
        this.this$0 = c1226560hul;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedLongArticleViewModel$preloadLynxModel$1(this.$context, this.$videoItemParams, this.this$0, continuation);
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
                AnnieX.INSTANCE.ensureLynxInitialized(this.$context);
                if (this.$videoItemParams.getAweme() != null) {
                    this.this$0.a.put(Boxing.boxInt(this.$videoItemParams.hashCode()), this.this$0.Zk1(this.$videoItemParams));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.search_article.FeedLongArticleViewModel$preloadLynxModel$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                FeedCommonLogger.LIZ.LJ("preloadLynxModel", th);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
