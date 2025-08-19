package com.ss.android.ugc.aweme.feed.model;

import X.C09E0;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeExtensionsKt {
    public static final String LIZIZ(Aweme aweme) {
        User user;
        String uid;
        String anchorId;
        boolean z = false;
        if (aweme != null && aweme.isLive()) {
            z = true;
        }
        if (z) {
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom == null || (anchorId = liveRoom.getAnchorId()) == null) {
                return "";
            }
            return anchorId;
        }
        if (aweme == null || (user = aweme.author) == null || (uid = user.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static final String LIZJ(Aweme aweme) {
        User user;
        String string;
        String idStr;
        boolean z = false;
        if (aweme != null && aweme.isLive()) {
            z = true;
        }
        if (z) {
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom == null || (idStr = liveRoom.getIdStr()) == null) {
                return "";
            }
            return idStr;
        }
        if (aweme == null || (user = aweme.author) == null || (string = Long.valueOf(user.roomId).toString()) == null) {
            return "";
        }
        return string;
    }

    public static final AdConvertCommentModel LIZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String str;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdConvertCommentModel() != null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 == null) {
                return null;
            }
            return awemeRawAdLIZIZ2.getAdConvertCommentModel();
        }
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (((commonAnchorStruct == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (str = commonAnchorBasicInfoStruct.extra) == null) && ((anchorInfo = aweme.anchorInfo) == null || (str = anchorInfo.extra) == null)) || str.length() == 0) {
            return null;
        }
        try {
            return (AdConvertCommentModel) C09E0.LIZ().fromJson(new JSONObject(new JSONObject(str).optString("extra_info")).optString("ad_convert_comment_data"), AdConvertCommentModel.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.AwemeExtensionsKt", "getAdConvertCommentModel", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1872isFailureimpl(objCreateFailure);
            return null;
        }
    }

    public static final StrategyType LIZLLL(Aweme aweme) {
        SimilarAdInfo similarAdInfo;
        SimilarAdGapType similarAdGapType;
        SimilarAdInfo similarAdInfo2;
        if (aweme == null) {
            return StrategyType.NORMAL;
        }
        ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
        if (extraInfoModel != null && !TextUtils.isEmpty(extraInfoModel.getBindAwemeId())) {
            return StrategyType.CONTEXT_TARGET;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getEnableSimilarAd()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (similarAdInfo2 = awemeRawAdLIZIZ2.getSimilarAdInfo()) != null) {
                similarAdGapType = similarAdInfo2.getSimilarAdGapType();
            } else {
                similarAdGapType = null;
            }
            if (similarAdGapType == SimilarAdGapType.GAP_0) {
                return StrategyType.SIMILAR_AD_GAP_O;
            }
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (similarAdInfo = awemeRawAdLIZIZ3.getSimilarAdInfo()) != null && similarAdInfo.isGapN()) {
            return StrategyType.SIMILAR_AD_GAP_N;
        }
        if (extraInfoModel != null && extraInfoModel.isRerankAddAd()) {
            if (extraInfoModel.isRerankAddSimilarAd()) {
                return StrategyType.SIMILAR_AD;
            }
            return StrategyType.ASYNC_AD;
        }
        return StrategyType.NORMAL;
    }
}
