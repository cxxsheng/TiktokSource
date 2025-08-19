package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository$getLastResponsePreload$1", f = "BaseCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseCacheRepository$getLastResponsePreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CacheReadFromTypeV2 $cacheReadFromTypeV2;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BaseCacheRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCacheRepository$getLastResponsePreload$1(BaseCacheRepository baseCacheRepository, CacheReadFromTypeV2 cacheReadFromTypeV2, Continuation<? super BaseCacheRepository$getLastResponsePreload$1> continuation) {
        super(2, continuation);
        this.this$0 = baseCacheRepository;
        this.$cacheReadFromTypeV2 = cacheReadFromTypeV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseCacheRepository$getLastResponsePreload$1 baseCacheRepository$getLastResponsePreload$1 = new BaseCacheRepository$getLastResponsePreload$1(this.this$0, this.$cacheReadFromTypeV2, continuation);
        baseCacheRepository$getLastResponsePreload$1.L$0 = obj;
        return baseCacheRepository$getLastResponsePreload$1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BaseCacheRepository baseCacheRepository = this.this$0;
            try {
                baseCacheRepository.LJ = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new BaseCacheRepository$getLastResponsePreload$1$1$1(baseCacheRepository, this.$cacheReadFromTypeV2, null), 3, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.BaseCacheRepository$getLastResponsePreload$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
