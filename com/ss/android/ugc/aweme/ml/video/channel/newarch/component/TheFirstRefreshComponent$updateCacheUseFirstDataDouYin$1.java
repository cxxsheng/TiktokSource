package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C21331418Td;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1", f = "TheFirstRefreshComponent.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $data2;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1(List<? extends Aweme> list, Continuation<? super TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1> continuation) {
        super(2, continuation);
        this.$data2 = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1(this.$data2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<Aweme> cards;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    cards = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                cards = this.$data2;
                C21331418Td.LIZIZ("进来缓存type==4, updateCacheUseFirstData");
                long jLJIJJLI = MLChannelCacheCategoryOpt.LIZ().LJIJJLI();
                this.L$0 = cards;
                this.label = 1;
                if (DelayKt.delay(jLJIJJLI, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Lazy lazy = CacheRepository.LIZ;
            CacheFromType fromType = CacheFromType.FIRST_DATA;
            Intrinsics.checkNotNullParameter(cards, "cards");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            CacheRepository.LIZ().LJIIL(cards, fromType, "");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.TheFirstRefreshComponent$updateCacheUseFirstDataDouYin$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
