package com.ss.android.ugc.aweme.feed.preload.refactor;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashBaseManager$putResponseTimestamp$1", f = "FamiliarFeedStashBaseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FamiliarFeedStashBaseManager$putResponseTimestamp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<FamiliarFeed> $items;
    public final /* synthetic */ long $localCacheTimestamp;
    public final /* synthetic */ LogPbBean $logPb;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarFeedStashBaseManager$putResponseTimestamp$1(LogPbBean logPbBean, List<FamiliarFeed> list, long j, Continuation<? super FamiliarFeedStashBaseManager$putResponseTimestamp$1> continuation) {
        super(2, continuation);
        this.$logPb = logPbBean;
        this.$items = list;
        this.$localCacheTimestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarFeedStashBaseManager$putResponseTimestamp$1(this.$logPb, this.$items, this.$localCacheTimestamp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LogPbBean logPbBean = this.$logPb;
            if (logPbBean != null) {
                List<FamiliarFeed> list = this.$items;
                long jCurrentTimeMillis = this.$localCacheTimestamp;
                String imprId = logPbBean.getImprId();
                if (imprId == null) {
                    imprId = "";
                }
                if (list != null) {
                    int i = 0;
                    for (Object obj2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        Aweme aweme = ((BaseFlowFeed) obj2).getAweme();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aid);
                        sb.append("22");
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), imprId);
                        i = i2;
                    }
                }
                SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                safetyControlManager.getClass();
                SafetyControlManager.LJIIIZ(jCurrentTimeMillis, "homepage_familiar", imprId);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
