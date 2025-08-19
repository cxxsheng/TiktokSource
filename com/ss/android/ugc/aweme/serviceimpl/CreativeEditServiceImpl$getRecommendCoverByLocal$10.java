package com.ss.android.ugc.aweme.serviceimpl;

import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverLocalMobBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public /* synthetic */ class CreativeEditServiceImpl$getRecommendCoverByLocal$10 extends FunctionReferenceImpl implements Function3<Boolean, RecommendCoverBean, RecommendCoverLocalMobBean, Unit> {
    public final /* synthetic */ Function2<Boolean, RecommendCoverBean, Unit> $callback;
    public final /* synthetic */ String $createId;
    public final /* synthetic */ Ref.IntRef $realDuration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreativeEditServiceImpl$getRecommendCoverByLocal$10(Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2, String str, Ref.IntRef intRef) {
        super(3, Intrinsics.Kotlin.class, "handleRecommendCallback", "getRecommendCoverByLocal$handleRecommendCallback$18(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/jvm/internal/Ref$IntRef;ZLcom/ss/android/ugc/aweme/port/in/recommend/RecommendCoverBean;Lcom/ss/android/ugc/aweme/port/in/recommend/RecommendCoverLocalMobBean;)V", 0);
        this.$callback = function2;
        this.$createId = str;
        this.$realDuration = intRef;
    }

    public final void invoke(boolean z, RecommendCoverBean recommendCoverBean, RecommendCoverLocalMobBean recommendCoverLocalMobBean) {
        CreativeEditServiceImpl.LJJLIIIJ(this.$callback, this.$createId, this.$realDuration, z, recommendCoverBean, recommendCoverLocalMobBean);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, RecommendCoverBean recommendCoverBean, RecommendCoverLocalMobBean recommendCoverLocalMobBean) {
        invoke(bool.booleanValue(), recommendCoverBean, recommendCoverLocalMobBean);
        return Unit.INSTANCE;
    }
}
