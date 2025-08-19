package com.ss.android.ugc.aweme.commercialize.utils;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public final class ReportFeedAdAction {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(RetrofitApi.class);

    public interface RetrofitApi {
        @FormUrlEncoded
        @POST("/api/ad/v1/ack_action/")
        Task<Object> reportAction(@Field("item_id") String str, @Field("ad_id") long j, @Field("creative_id") long j2, @Field("log_extra") String str2, @Field("action_extra") String str3, @Field("action_type") int i);
    }

    public static boolean LIZ(Aweme aweme, String enterFrom) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!Intrinsics.areEqual("homepage_hot", enterFrom) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.isAckAction() != 1) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String str, Aweme aweme, final int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        long jLongValue;
        if (str == null) {
            str = "";
        }
        if (LIZ(aweme, str) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            RetrofitApi retrofitApi = LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            Long adId = awemeRawAdLIZIZ.getAdId();
            long jLongValue2 = -1;
            if (adId != null) {
                jLongValue = adId.longValue();
            } else {
                jLongValue = -1;
            }
            Long creativeId = awemeRawAdLIZIZ.getCreativeId();
            if (creativeId != null) {
                jLongValue2 = creativeId.longValue();
            }
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra == null) {
                logExtra = "";
            }
            String actionExtra = awemeRawAdLIZIZ.getActionExtra();
            if (actionExtra == null) {
                actionExtra = "";
            }
            retrofitApi.reportAction(aid, jLongValue, jLongValue2, logExtra, actionExtra, i).continueWith(new Continuation() { // from class: X.0e4L
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (task.isFaulted()) {
                        ExceptionMonitor.ensureNotReachHere(task.getError(), "report feed ad action failed.");
                    } else {
                        EventBusWrapper.post(new C1078750e4M(i));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
