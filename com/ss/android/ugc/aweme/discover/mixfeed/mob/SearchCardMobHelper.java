package com.ss.android.ugc.aweme.discover.mixfeed.mob;

import X.C0W41;
import X.C21629519e6;
import X.C228300ne;
import X.C860300XiD;
import X.C870840XzD;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractOuterIconExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchCardMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(257));

    public static String LIZJ(Aweme aweme) {
        if (C228300ne.LIZ) {
            if (aweme != null) {
                if (aweme.isLive()) {
                    return aweme.getGroupId();
                }
                return aweme.getAid();
            }
            return null;
        }
        if (aweme != null) {
            return aweme.getGroupId();
        }
        return null;
    }

    @JvmStatic
    public static final String LIZLLL(Aweme aweme) {
        if (!C21629519e6.LJJJIL(aweme)) {
            if (C21629519e6.LJJLIIJ(aweme) && VideoSearchCardRevisionVideo.LIZ()) {
                return "aweme_video";
            }
            return null;
        }
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return "image_slides";
        }
        return "aweme_image";
    }

    public static String LJFF(Aweme aweme) {
        VideoAbstract videoAbstract;
        Integer position;
        ShortAnswer shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme);
        if (shortAnswerLIZLLL != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            return "0";
        }
        if ((!C0W41.LIZ(aweme) || (((videoAbstract = aweme.videoAbstract) != null && (position = videoAbstract.getPosition()) != null && position.intValue() == 2) || !VideoAbstractOuterIconExperiment.LIZ())) && !C870840XzD.LIZ(aweme) && !C860300XiD.LIZ(aweme)) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    @JvmStatic
    public static final Map LIZ(View view, Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm;
        String btm;
        Intrinsics.checkNotNullParameter(view, "view");
        HashMap map = new HashMap();
        if (EcomSearchCardBcmSupport.LIZ() && aweme != null) {
            boolean z = true;
            if (!aweme.isAd()) {
                z = false;
            }
            if (z) {
                SearchBtmProvider.INSTANCE.getClass();
                btm = SearchBtmProvider.LIZ(aweme, null);
            } else if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (cardBtm = searchExtraStruct.getCardBtm()) != null) {
                btm = cardBtm.getBtm();
            }
            if (btm != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                if (mapCreateReportParams != null) {
                    for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
        }
        return map;
    }

    @JvmStatic
    public static final Map<String, String> LIZIZ(Aweme aweme, String btmPageId) {
        SearchExtraStruct searchExtraStruct;
        CardBtm cardBtm;
        String btm;
        Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
        HashMap map = new HashMap();
        if (EcomSearchCardBcmSupport.LIZ() && aweme != null) {
            boolean z = true;
            if (!aweme.isAd()) {
                z = false;
            }
            if (z) {
                SearchBtmProvider.INSTANCE.getClass();
                btm = SearchBtmProvider.LIZ(aweme, null);
            } else if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (cardBtm = searchExtraStruct.getCardBtm()) != null) {
                btm = cardBtm.getBtm();
            }
            if (btm != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(btmPageId);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                if (mapCreateReportParams != null) {
                    for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
        }
        return map;
    }

    @JvmStatic
    public static final String LJ(View view, Aweme aweme, String btm) throws JSONException {
        JSONObject jSONObject;
        SearchExtraStruct searchExtraStruct;
        Object objOpt;
        JSONObject logExtraJSONObject;
        CardBtm cardBtm;
        Map<String, String> bcm;
        SearchExtraStruct searchExtraStruct2;
        CardBtm cardBtm2;
        Map<String, String> bcm2;
        Intrinsics.checkNotNullParameter(btm, "btm");
        Long creativeId = null;
        if (!EcomSearchCardBcmSupport.LIZ()) {
            return null;
        }
        if (aweme == null || (searchExtraStruct2 = aweme.getSearchExtraStruct()) == null || (cardBtm2 = searchExtraStruct2.getCardBtm()) == null || (bcm2 = cardBtm2.getBcm()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(bcm2)) == null) {
            jSONObject = new JSONObject();
        }
        if (aweme != null && aweme.isAd() && ((searchExtraStruct = aweme.getSearchExtraStruct()) == null || (cardBtm = searchExtraStruct.getCardBtm()) == null || (bcm = cardBtm.getBcm()) == null || bcm.isEmpty())) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject()) != null) {
                objOpt = logExtraJSONObject.opt("search_id");
            } else {
                objOpt = null;
            }
            jSONObject.put("search_id", String.valueOf(objOpt));
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            }
            jSONObject.put("search_result_id", String.valueOf(creativeId));
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
        }
        return btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, bcmParams);
    }
}
