package com.ss.android.ugc.aweme.payment.request;

import X.C1695450u72;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public final class CustomizedFreeStrategyRequest {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(359));

    /* loaded from: classes28.dex */
    public interface Api {
        @FormUrlEncoded
        @POST("/webcast/paid/send_award/")
        Object requestSendAward(@Field("send_award_configs") String str, @Field(MiPushMessage.KEY_EXTRA) String str2, @Field("content_id") String str3, @Field("current_episode_rank") int i, @Field("parent_content_id") String str4, @Field("biz_type") int i2, @Field("from_entry") String str5, @Field("strategy_type") int i3, @Field("grant_strategy_type") String str6, Continuation<? super SendAwardResponse> continuation);
    }

    public static Flow LIZ(Aweme aweme, String str) {
        GrantByStrategyConfig grantByStrategyConfig;
        EntertainmentProductStruct entertainmentProductStruct;
        if (aweme == null || (grantByStrategyConfig = aweme.grantByStrategyConfig) == null || (entertainmentProductStruct = aweme.entertainmentProductInfo) == null) {
            return null;
        }
        long seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
        return FlowKt.m3542catch(FlowKt.flow(new CustomizedFreeStrategyRequest$requestSendAward$2(CollectionsKt__CollectionsJVMKt.listOf(new C1695450u72(grantByStrategyConfig.sendUniqId, entertainmentProductStruct.productIdStr, entertainmentProductStruct.skuIdStr, aweme.getAid(), Boxing.boxLong(grantByStrategyConfig.timestamp), grantByStrategyConfig.sign, Boxing.boxLong(seriesCurrentEpisode), Boxing.boxInt(entertainmentProductStruct.biz))), aweme, seriesCurrentEpisode, aweme.getSeriesId(), entertainmentProductStruct, str, grantByStrategyConfig, null)), new CustomizedFreeStrategyRequest$requestSendAward$3(null));
    }
}
