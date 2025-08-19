package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B48;
import X.C1B4M;
import X.C21331418Td;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerCoverPreloadExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVBannerListExp;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestResult;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.BannerRequestStatus;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelBannerCardsBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLListBannerUtils;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent$realTimeRequestBanner$2", f = "BannerComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BannerComponent$realTimeRequestBanner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ BannerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerComponent$realTimeRequestBanner$2(BannerComponent bannerComponent, Continuation<? super BannerComponent$realTimeRequestBanner$2> continuation) {
        super(2, continuation);
        this.this$0 = bannerComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BannerComponent$realTimeRequestBanner$2 bannerComponent$realTimeRequestBanner$2 = new BannerComponent$realTimeRequestBanner$2(this.this$0, continuation);
        bannerComponent$realTimeRequestBanner$2.L$0 = obj;
        return bannerComponent$realTimeRequestBanner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        long jCurrentTimeMillis;
        List<C1B4M> cardBeanList;
        List<C1B4M> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            try {
                C21331418Td.LIZIZ("开始请求 banner 数据");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (PageMonitor.LJJLIIIIJ == 0) {
                    PageMonitor.LJJLIIIIJ = System.currentTimeMillis();
                }
                if (MLVBannerListExp.LIZJ()) {
                    numBoxInt = Boxing.boxInt(1);
                } else {
                    numBoxInt = null;
                }
                MLVideoChannelApi.LIZ.getClass();
                SsResponse<MLChannelBannerCardsBean> ssResponseExecute = MLVideoChannelApi.Companion.LIZJ.getMediumBannerData(numBoxInt).execute();
                if (PageMonitor.LJJLIIIJ == 0) {
                    PageMonitor.LJJLIIIJ = System.currentTimeMillis();
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                cardBeanList = ssResponseExecute.body().getCardBeanList();
                if (MLBannerCoverPreloadExp.LIZ()) {
                    BannerComponent bannerComponent = this.this$0;
                    bannerComponent.getClass();
                    C21331418Td.LIZIZ("开始预加载封面");
                    bannerComponent.LJJIIJZLJL(cardBeanList);
                    MLListBannerUtils mLListBannerUtils = MLListBannerUtils.LIZ;
                    if (cardBeanList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        listEmptyList = cardBeanList;
                    }
                    MLListBannerUtils.LJI(mLListBannerUtils, listEmptyList);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.BannerComponent$realTimeRequestBanner$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("解除缓存/首刷上屏pending----by error ");
                sb.append(th);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                this.this$0.LJJIJ();
                C1B48.LIZJ(BannerRequestStatus.REQUEST, null, BannerRequestResult.FAIL, 0L, 10);
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                C21331418Td.LIZIZ("解除缓存/首刷上屏pending----by banner");
                BannerComponent.d = this.this$0.LJJIIJZLJL(cardBeanList);
                this.this$0.LJJIJ();
                C1B48.LIZJ(BannerRequestStatus.REQUEST, null, BannerRequestResult.SUCCESS, jCurrentTimeMillis, 2);
                return Unit.INSTANCE;
            }
            C21331418Td.LIZIZ("banner请求任务notActive");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
