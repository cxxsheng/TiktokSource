package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.lynx.api;

import X.C0G0B;
import X.C1031170cpc;
import Y.AConsumerS120S0100000_33;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public interface LynxCardApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/feed/card/click/event/")
    Observable<BaseResponse> commitClickEvent(@Query("click_event") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/card/")
    Observable<BaseResponse> commitDislikeCard(@Field("card_id") String str, @Field("business_id") String str2, @Field("business_extra") String str3, @Field("main_fall_feed_card_scene") String str4);

    @FormUrlEncoded
    @POST("/aweme/v2/content/consume/fall/card/stats/v2/")
    Observable<BaseResponse> commitStatsEvent(@Field("card_id") String str, @Field("business_id") String str2, @Field("business_extra") String str3, @Field("action_time") Long l, @Field("main_fall_feed_card_scene") String str4, @Field("aweme_type") int i, @Field("is_feed_card_template") boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static LynxCardApi LIZLLL() {
            String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
            Object objCreate = RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(LynxCardApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (LynxCardApi) objCreate;
        }

        public static void LIZIZ(JSONObject jSONObject, Aweme aweme) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String str;
            if (aweme == null) {
                return;
            }
            String str2 = null;
            JSONObject jSONObjectLIZ = C1031170cpc.LIZ(aweme, null, jSONObject, "dislikeCard");
            if (jSONObjectLIZ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            LynxCardApi lynxCardApiLIZLLL = LIZLLL();
            String aid = aweme.getAid();
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.businessId;
                str2 = feedEventCardInfo.mainFallFeedCardScene;
            } else {
                str = null;
            }
            C0G0B.LIZ(lynxCardApiLIZLLL.commitDislikeCard(aid, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2)).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(52), 29), new AConsumerS120S0100000_33((Function1) new ALambdaS908S0100000_24(aweme, 112), 29), new Action() { // from class: X.0tdl
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(53), 29));
        }

        public static void LIZJ(JSONObject jSONObject, Aweme aweme) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String str;
            if (aweme == null) {
                return;
            }
            String str2 = null;
            JSONObject jSONObjectLIZ = C1031170cpc.LIZ(aweme, null, jSONObject, "statsChangeCard");
            if (jSONObjectLIZ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            LynxCardApi lynxCardApiLIZLLL = LIZLLL();
            String aid = aweme.getAid();
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.businessId;
            } else {
                str = null;
            }
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null) {
                str2 = feedEventCardInfo2.mainFallFeedCardScene;
            }
            C0G0B.LIZ(lynxCardApiLIZLLL.commitStatsEvent(aid, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, lValueOf, str2, aweme.getAwemeType(), true)).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(54), 29), new AConsumerS120S0100000_33((Function1) new ALambdaS908S0100000_24(aweme, 113), 29), new Action() { // from class: X.0tdm
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(55), 29));
        }

        public static void LIZ(Aweme aweme, JSONObject jSONObject, JSONObject jSONObject2) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            if (aweme == null) {
                return;
            }
            JSONObject jSONObjectLIZ = C1031170cpc.LIZ(aweme, jSONObject, jSONObject2, "clickCard");
            LynxCardApi lynxCardApiLIZLLL = LIZLLL();
            if (jSONObjectLIZ != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            C0G0B.LIZ(lynxCardApiLIZLLL.commitClickEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(aweme, 159), 29), new AConsumerS120S0100000_33((Function1) new ALambdaS908S0100000_24(aweme, 111), 29), new Action() { // from class: X.0tdk
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(51), 29));
        }
    }
}
