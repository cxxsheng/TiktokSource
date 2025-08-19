package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.FeedCardActionButtonInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MglFeedCardResultKt {
    public static final int getCardId(MglFeedCardResult mglFeedCardResult) {
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        return getCardInfo(mglFeedCardResult).optInt("card_id");
    }

    public static final String getCardType(MglFeedCardResult mglFeedCardResult) {
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        int iOptInt = getCardInfo(mglFeedCardResult).optInt("card_type");
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                return null;
            }
            return "cp_card";
        }
        return "user_card";
    }

    public static final String getGameId(MglFeedCardResult mglFeedCardResult) {
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        String strOptString = getGameInfo(mglFeedCardResult).optString("mp_id", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public static final MglFeedCardResult createMglFeedCardResult(Aweme aweme) {
        JSONObject jSONObject;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardActionButtonInfo feedCardActionButtonInfo;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        String str;
        String imprId = null;
        MglFeedCardResult mglFeedCardResult = new MglFeedCardResult(0, 0, "", null, null, 0, 0);
        mglFeedCardResult.setCode(0);
        String str2 = null;
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null && (str = feedCardTemplateInfo2.serverData) != null) {
            jSONObject = new JSONObject(str);
        } else {
            jSONObject = null;
        }
        mglFeedCardResult.setOriginData(jSONObject);
        if (mglFeedCardResult.getOriginData() != null) {
            if (aweme != null && (logPbBean = aweme.logPb) != null) {
                imprId = logPbBean.getImprId();
            }
            buildFeedInfo(mglFeedCardResult, aweme, imprId);
        }
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardActionButtonInfo = feedCardTemplateInfo.actionButton) != null) {
            str2 = feedCardActionButtonInfo.schema;
        }
        mglFeedCardResult.setSchema(str2);
        mglFeedCardResult.setErrMsg("success");
        return mglFeedCardResult;
    }

    public static final JSONObject getCardInfo(MglFeedCardResult mglFeedCardResult) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        try {
            JSONObject originData = mglFeedCardResult.getOriginData();
            if (originData != null) {
                objCreateFailure = originData.optJSONObject("card_info");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min14.me.f.mgl", "gcari", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        if (jSONObject2 == null) {
            return new JSONObject();
        }
        return jSONObject2;
    }

    public static final JSONObject getFeedInfo(MglFeedCardResult mglFeedCardResult) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        try {
            JSONObject originData = mglFeedCardResult.getOriginData();
            if (originData != null) {
                objCreateFailure = originData.optJSONObject("feed_info");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min14.me.f.mgl", "gfei", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        if (jSONObject2 == null) {
            return new JSONObject();
        }
        return jSONObject2;
    }

    public static final JSONObject getGameInfo(MglFeedCardResult mglFeedCardResult) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        try {
            JSONObject originData = mglFeedCardResult.getOriginData();
            if (originData != null) {
                objCreateFailure = originData.optJSONObject("game_info");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min14.me.f.mgl", "ggai", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        if (jSONObject2 == null) {
            return new JSONObject();
        }
        return jSONObject2;
    }

    public static final void buildFeedInfo(MglFeedCardResult mglFeedCardResult, Aweme aweme, String str) {
        String str2;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(mglFeedCardResult, "<this>");
        try {
            JSONObject originData = mglFeedCardResult.getOriginData();
            if (originData == null) {
                originData = new JSONObject();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("request_id", str);
            jSONObject.putOpt("impr_id", str);
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            int i = 1;
            if (iLJIIIZ != 1) {
                if (iLJIIIZ == 2) {
                    str2 = "effective_ad";
                } else {
                    str2 = "natural";
                }
            } else {
                str2 = "dou_plus";
            }
            jSONObject.putOpt("is_ad_channel", str2);
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getSystemOrigin() != 1) {
                i = 0;
            }
            jSONObject.putOpt("if_dou", Integer.valueOf(i));
            Result.m1866constructorimpl(originData.putOpt("feed_info", jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min14.me.f.mgl", "bufei", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
