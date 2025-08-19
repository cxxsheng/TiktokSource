package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import X.C0LTQ;
import X.C21331418Td;
import X.C3251017u;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.ab.MLChannelSkeletonBackgroundOpt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository$getLastResponsePreload$1$1$1", f = "BaseCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseCacheRepository$getLastResponsePreload$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LTQ>, Object> {
    public final /* synthetic */ CacheReadFromTypeV2 $cacheReadFromTypeV2;
    public int label;
    public final /* synthetic */ BaseCacheRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCacheRepository$getLastResponsePreload$1$1$1(BaseCacheRepository baseCacheRepository, CacheReadFromTypeV2 cacheReadFromTypeV2, Continuation<? super BaseCacheRepository$getLastResponsePreload$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = baseCacheRepository;
        this.$cacheReadFromTypeV2 = cacheReadFromTypeV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseCacheRepository$getLastResponsePreload$1$1$1(this.this$0, this.$cacheReadFromTypeV2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LTQ> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                if (((C3251017u) MLChannelSkeletonBackgroundOpt.LIZIZ.getValue()).LIZ()) {
                    return this.this$0.LJII(this.$cacheReadFromTypeV2);
                }
                return this.this$0.LJI(this.$cacheReadFromTypeV2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository$getLastResponsePreload$1$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C21331418Td.LIZIZ("loadCache,cache is error " + e);
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
