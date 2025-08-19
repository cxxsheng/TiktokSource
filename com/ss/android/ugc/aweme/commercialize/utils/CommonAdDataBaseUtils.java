package com.ss.android.ugc.aweme.commercialize.utils;

import X.C1561400qcp;
import X.C1569890qqW;
import X.C193G;
import X.C1975207hj;
import X.C817760Vvn;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.mannor_data.model.AdActivityInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.ab.EnableAwesomeSplashAdCacheAB;
import com.ss.android.ugc.aweme.commercialize.ab.LokiAnchorJsonOpt;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.feed.model.AdAlphaVideoResource;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CommonAdDataBaseUtils {
    public static final CommonAdDataBaseUtils LIZ = new CommonAdDataBaseUtils();
    public static final Map<String, Boolean> LIZIZ = new HashMap();

    @JvmStatic
    public static final Map LJIILL() {
        HashMap map = new HashMap();
        map.put("track_scene", "multi_image_native_card");
        map.put("track_type", "auto");
        return map;
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final boolean LJJIJLIJ(Aweme aweme) {
        return C1975207hj.LIZ(aweme);
    }

    @JvmStatic
    public static final boolean LJ(Aweme aweme) {
        return Intrinsics.areEqual(AdDataBaseUtilsImpl.LIZ().LJIILIIL(aweme), Boolean.TRUE);
    }

    @JvmStatic
    public static final AwemeSplashInfo LJIILLIIL(Aweme aweme) {
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        if (awemeRawAd == null) {
            return null;
        }
        return awemeRawAd.getSplashInfo();
    }

    @JvmStatic
    public static final int LJJIIZI(Aweme aweme) {
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        if (awemeRawAd == null) {
            return -1;
        }
        return awemeRawAd.getTopAdsInspireType();
    }

    @JvmStatic
    public static final boolean LJJIL(Aweme aweme) {
        return AdDataBaseUtilsImpl.LIZ().LIZLLL(aweme);
    }

    @JvmStatic
    public static final boolean LJJJI(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return false;
        }
        return awemeSplashInfoLJIILLIIL.isShown();
    }

    @JvmStatic
    public static final boolean LJJJJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return LJJJJI(awemeRawAdLIZIZ);
    }

    @JvmStatic
    public static final boolean LJJJJIZL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || awemeSplashInfoLJIILLIIL.getTopviewType() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJJL(String str) {
        return AdDataBaseUtilsImpl.LIZ().LJIIIIZZ(str);
    }

    @JvmStatic
    public static final boolean LJL(Aweme aweme) {
        if (aweme == null || !AwemeRawAdExtensions.LJIJ(aweme)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJLJI(Aweme aweme) {
        return AdDataBaseUtilsImpl.LIZ().LJFF(aweme);
    }

    @JvmStatic
    public static final boolean LJLJJI(Aweme aweme) {
        return AdDataBaseUtilsImpl.LIZ().LJIIL(aweme);
    }

    @JvmStatic
    public static final boolean LJLJJL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return false;
        }
        return awemeSplashInfoLJIILLIIL.isDisableSplashLaunchPeriod();
    }

    @JvmStatic
    public static final AwemeRawAd getAwemeRawAd(Aweme aweme) {
        if (aweme == null || !aweme.isAd()) {
            return null;
        }
        return AwemeRawAdExtensions.LIZIZ(aweme);
    }

    @JvmStatic
    public static final boolean LJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        return awemeRawAdLIZIZ.isAdBroadcastingControl();
    }

    @JvmStatic
    public static final int LJIIIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (awemeRawAdLIZIZ.getDouPlusType() != 2) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @JvmStatic
    public static final String LJIIJJI(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getOpenUrl();
            }
            return null;
        }
        return "";
    }

    @JvmStatic
    public static final String LJIILIIL(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getDownloadUrl();
            }
            return null;
        }
        return "";
    }

    @JvmStatic
    public static final CardStruct LJIIZILJ(Aweme aweme) {
        Map<String, CardStruct> cardInfos;
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        if (awemeRawAd == null || (cardInfos = awemeRawAd.getCardInfos()) == null) {
            return null;
        }
        return cardInfos.get("4");
    }

    @JvmStatic
    public static final CardStruct LJIJ(Aweme aweme) {
        Map<String, CardStruct> cardInfos;
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        if (awemeRawAd == null || (cardInfos = awemeRawAd.getCardInfos()) == null) {
            return null;
        }
        return cardInfos.get(GeckoXAdapter.DEFAULT_BUCKET_ID);
    }

    @JvmStatic
    public static final int LJIJI(Aweme aweme) {
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
            return -1;
        }
        return newStyleInfo.getStyle();
    }

    @JvmStatic
    public static final CardStruct LJIJJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getDefaultCardInfo() == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return null;
        }
        return awemeRawAdLIZIZ2.getDefaultCardInfo();
    }

    @JvmStatic
    public static final int LJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return 0;
        }
        return awemeRawAdLIZIZ.getInteractionSeconds();
    }

    @JvmStatic
    public static final String LJJIIZ(Aweme aweme) {
        if (LJJJJL(aweme) && !LJJJJLI(aweme)) {
            return "dou_plus";
        }
        if (C1975207hj.LIZ(aweme)) {
            return "effective_ad";
        }
        return "";
    }

    @JvmStatic
    public static final boolean LJJIJIL(Aweme aweme) {
        ImageAdData imageAdData;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (imageAdData = awemeRawAdLIZIZ.getImageAdData()) == null || imageAdData.getShowButtonPosition() <= 0 || imageAdData.getAdType() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LJJIJL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        ImageAdData imageAdData;
        if (!AwemeRawAdExtensions.LJIIJ(aweme)) {
            return -1;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null) {
            return imageAdData.getAdType();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LJJIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAllowTitleClick() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJIL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || awemeSplashInfoLJIILLIIL.getTopviewType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJJ(Aweme aweme) {
        AwemeSplashInfo.MaterialArea materialArea;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getBackgroundArea()) || (materialArea = awemeSplashInfoLJIILLIIL.getMaterialArea()) == null) {
            return false;
        }
        return materialArea.isCardStyle();
    }

    @JvmStatic
    public static final boolean LJJJJL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getSystemOrigin() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJLI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getDouPlusType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJZI(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        if (aweme == null || (awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme)) == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
            return false;
        }
        return newStyleInfo.isEcommerceCircleStyle();
    }

    @JvmStatic
    public static final boolean LJJJLIIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        User author = aweme.getAuthor();
        if (author == null) {
            return true;
        }
        return author.isAdFake();
    }

    @JvmStatic
    public static final boolean LJJJLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getSystemOrigin() != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJLZIJ(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getBackgroundArea())) {
            return false;
        }
        AwemeSplashInfo.MaterialArea materialArea = awemeSplashInfoLJIILLIIL.getMaterialArea();
        if (materialArea == null) {
            return true;
        }
        return materialArea.isFrameStyle();
    }

    @JvmStatic
    public static final boolean LJJL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.liveRoom != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getSystemOrigin() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIJ(Aweme aweme) {
        User author;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            return !author.isAdFake();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJJLIIIJILLIZJL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || !LJJLJ(aweme) || awemeSplashInfoLJIILLIIL.getTopLiveStyleType() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        return awemeRawAdLIZIZ.isShowAdAfterInteraction();
    }

    @JvmStatic
    public static final boolean LJJLIIIJJIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJIJJ(aweme) == null) {
            if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLiveStrongStyleCardInfo() != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIJLJLI(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 101 || !LJJLIIJ(aweme) || aweme.getRoomFeedCellStruct() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || splashInfo.getSplashFeedType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getAwesomeSplashId()) || !awemeSplashInfoLJIILLIIL.isAllowDisplayRoomIcon()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLJ(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getAwesomeSplashId()) || awemeSplashInfoLJIILLIIL.getSplashFeedType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLJLI(AwemeRawAd awemeRawAd) {
        AwemeSplashInfo splashInfo;
        if (awemeRawAd == null || (splashInfo = awemeRawAd.getSplashInfo()) == null || TextUtils.isEmpty(splashInfo.getAwesomeSplashId()) || splashInfo.getSplashFeedType() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        if (!LJJLJ(aweme) || (awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme)) == null) {
            return false;
        }
        return !awemeSplashInfoLJIILLIIL.hasUpdateLiving;
    }

    @JvmStatic
    public static final boolean LJJZZI(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getAwesomeSplashId()) || awemeSplashInfoLJIILLIIL.getSplashFeedType() != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJZZIII(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        AwemeSplashInfo.SkipInfo skipInfo;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (skipInfo = splashInfo.getSkipInfo()) != null && skipInfo.getSlideSkipInfo() != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJLI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (awemeAdData = awemeRawAdLIZIZ.adData) == null || !awemeAdData.getCloseTrafficClickEvent()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJLIIIL(Aweme aweme) {
        String lightWebUrl;
        if (aweme == null || !AwemeRawAdExtensions.LJII(aweme)) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            lightWebUrl = awemeRawAdLIZIZ.getLightWebUrl();
        } else {
            lightWebUrl = null;
        }
        return !TextUtils.isEmpty(lightWebUrl);
    }

    @JvmStatic
    public static final boolean LJLJJLL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null || awemeSplashInfoLJIILLIIL.getClickArea() == null || awemeSplashInfoLJIILLIIL.getClickArea().getStyleEdition() != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJLJL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        return awemeRawAdLIZIZ.isUseVisibleTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(LJJJ(aweme));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if (awemeRawAdLIZIZ.getTwistInfo() != null) {
            return true;
        }
        AwemeSplashInfo splashInfo = awemeRawAdLIZIZ.getSplashInfo();
        if (splashInfo == null || (newStyleInfo = splashInfo.getNewStyleInfo()) == null || newStyleInfo.getStyle() != 13) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(Aweme aweme) {
        int topAdsInspireType;
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        boolean z = false;
        if (awemeRawAd == null || (topAdsInspireType = awemeRawAd.getTopAdsInspireType()) < 0 || topAdsInspireType >= 5) {
            return false;
        }
        long topadsInspireInterval = awemeRawAd.getTopadsInspireInterval();
        Keva repo = Keva.getRepo("REPO_NAME");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - repo.getLong("LAST_INSPIRE_TIME", 0L) >= topadsInspireInterval * 60 * 1000) {
            repo.storeLong("LAST_INSPIRE_TIME", jCurrentTimeMillis);
            z = true;
        }
        awemeRawAd.canInspire = z;
        return z;
    }

    @JvmStatic
    public static final boolean LJII(Aweme aweme) {
        if (LJJJJZ(aweme)) {
            try {
                if (SettingsManager.getInstance().getBooleanValue("enable_adjust_draw_reward_ad_live_guide_container", true)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ab.adj6", "isena", "java/lang/Throwable", ProfileManager.VERSION);
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final AdAlphaVideoResource LJIIIIZZ(Aweme aweme) {
        if (aweme != null) {
            try {
                List<CommerceConfigData> commerceConfigDataList = aweme.getCommerceConfigDataList();
                if (commerceConfigDataList != null) {
                    for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                        if (commerceConfigData != null && commerceConfigData.getType() == 16) {
                            return (AdAlphaVideoResource) commerceConfigData.getData(AdAlphaVideoResource.class);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "gadalpvires2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LJIIJ(Aweme aweme) {
        String learnMoreBgColor;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                learnMoreBgColor = awemeRawAdLIZIZ.getLearnMoreBgColor();
            } else {
                learnMoreBgColor = null;
            }
            if (TextUtils.isEmpty(learnMoreBgColor)) {
                return C817760Vvn.LJ().getString(R.color.__res_0x7f0611a5);
            }
            return learnMoreBgColor;
        }
        return C817760Vvn.LJ().getString(R.color.__res_0x7f0611a5);
    }

    @JvmStatic
    public static final int LJIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("rit")) {
                return jSONObject.optInt("rit");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "gadrit", "org/json/JSONException", ProfileManager.VERSION);
        }
        return 0;
    }

    @JvmStatic
    public static final String LJIL(Aweme aweme) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C1975207hj.LIZ(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("logExtra", awemeRawAdLIZIZ.getLogExtra());
            jSONObject.put("creativeID", awemeRawAdLIZIZ.getCreativeId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "giek", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final boolean LJJIJIIJI(Aweme aweme) {
        ImageProductData imageProductDataLJJ;
        List<ImageUrlStruct> list;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return false;
        }
        if (aweme != null && (list = aweme.images) != null) {
            imageProductDataLJJ = LJJ(list.size() - 1, aweme);
        } else {
            imageProductDataLJJ = null;
        }
        boolean z = !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl());
        if (imageProductDataLJJ != null) {
            return !TextUtils.isEmpty(imageProductDataLJJ.LIZLLL());
        }
        return z;
    }

    @JvmStatic
    public static final boolean LJJJJI(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return false;
        }
        if (awemeRawAd.pricingType == 2 && awemeRawAd.getOriginalSystemOrigin() == 19 && awemeRawAd.convertContentType == 1) {
            return true;
        }
        if (awemeRawAd.pricingType != 2 || awemeRawAd.getOriginalSystemOrigin() != 0 || awemeRawAd.convertContentType != 2 || awemeRawAd.getGdSendType() != 40) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJJZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if (!Intrinsics.areEqual(awemeRawAdLIZIZ.adSceneMark, "DRAW_REWARD_AD") && !Intrinsics.areEqual(awemeRawAdLIZIZ.adSceneMark, "DRAW_REWARD_AD_V2") && !Intrinsics.areEqual(awemeRawAdLIZIZ.adSceneMark, "DRAW_REWARD_AD_V2_FULL")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJJZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        List<String> lokiComponents;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || !splashInfo.isForbidNativeView() || awemeRawAdLIZIZ.getLokiComponents() == null || (lokiComponents = awemeRawAdLIZIZ.getLokiComponents()) == null || lokiComponents.isEmpty()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIIJ(Aweme aweme) {
        int createChannel;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return false;
        }
        int systemOrigin = awemeRawAdLIZIZ.getSystemOrigin();
        AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
        if (adEventData != null) {
            createChannel = adEventData.getCreateChannel();
        } else {
            createChannel = 0;
        }
        if (systemOrigin != 12 || createChannel != 53) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIJL(Aweme aweme) {
        if ((aweme == null || (!AdDataBaseUtilsImpl.LIZ().LJ(aweme) && !LJJLIIIJJIZ(aweme) && !CommerceService.LJIILLIIL().LJFF(aweme) && LJIIZILJ(aweme) == null)) && LJIJ(aweme) == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJJLIIIJLLLLLLLZ(Aweme aweme) {
        boolean z;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        AwemeRawAd awemeRawAd = getAwemeRawAd(aweme);
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL != null && (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) != null && newStyleInfo.isAnimationNew()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (awemeRawAd != null && awemeRawAd.getLynxButtonUrl() != null && awemeRawAd.getLynxRawData() != null) {
                return true;
            }
            return false;
        }
        if (awemeRawAd != null && awemeRawAd.getLynxRawData() != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJJZ(Aweme aweme) {
        if (aweme == null || !LJJLJ(aweme)) {
            return false;
        }
        if (LJJLL(aweme)) {
            return true;
        }
        User author = aweme.getAuthor();
        if (author == null || !author.isLive()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJLIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        AdActivityInfo adActivityInfo;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        AdActivityInfo adActivityInfo2 = awemeRawAdLIZIZ.adActivityInfo;
        if (adActivityInfo2 != null && adActivityInfo2.getBottomBar() != null) {
            return true;
        }
        if (awemeRawAdLIZIZ.adActivityInfo != null || (awemeAdData = awemeRawAdLIZIZ.adData) == null || (adActivityInfo = awemeAdData.getAdActivityInfo()) == null || adActivityInfo.getBottomBar() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJLILLLLZI(Aweme aweme) {
        CommerceActivityStruct activityPendant;
        UrlModel image;
        if (aweme == null || (activityPendant = aweme.getActivityPendant()) == null || (image = activityPendant.getImage()) == null || CollectionUtils.isEmpty(image.getUrlList())) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis < activityPendant.getStartTime() || jCurrentTimeMillis > activityPendant.getEndTime()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final double LJIILJJIL(Aweme aweme) {
        JsonElement jsonElement;
        if (aweme != null) {
            try {
                JSONObject jSONObject = aweme.itemPitayaParamJson;
                if (jSONObject != null) {
                    return JSONObjectProtectorUtils.getDouble(jSONObject, "audio_loudness");
                }
                JsonParser jsonParser = new JsonParser();
                String str = aweme.itemPitayaParam;
                if (str == null) {
                    str = "";
                }
                JsonElement jsonElement2 = jsonParser.parse(str);
                if (jsonElement2 == null) {
                    return 0.0d;
                }
                if (!jsonElement2.isJsonObject() && !jsonElement2.isJsonNull()) {
                    jsonElement2 = jsonParser.parse(jsonElement2.getAsString());
                    Intrinsics.checkNotNullExpressionValue(jsonElement2, "parse(...)");
                }
                JsonObject asJsonObject = jsonElement2.getAsJsonObject();
                if (asJsonObject != null && (jsonElement = asJsonObject.get("audio_loudness")) != null) {
                    return jsonElement.getAsDouble();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "gaulou", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0.0d;
    }

    @JvmStatic
    public static final double LJIJJLI(Aweme aweme) {
        JsonElement jsonElement;
        if (aweme == null) {
            return -2.0d;
        }
        try {
            JSONObject jSONObject = aweme.itemPitayaParamJson;
            if (jSONObject == null) {
                JsonParser jsonParser = new JsonParser();
                String str = aweme.itemPitayaParam;
                if (str == null) {
                    str = "";
                }
                JsonElement jsonElement2 = jsonParser.parse(str);
                if (jsonElement2 == null) {
                    return -1.0d;
                }
                if (!jsonElement2.isJsonObject() && !jsonElement2.isJsonNull()) {
                    jsonElement2 = jsonParser.parse(jsonElement2.getAsString());
                    Intrinsics.checkNotNullExpressionValue(jsonElement2, "parse(...)");
                }
                JsonObject asJsonObject = jsonElement2.getAsJsonObject();
                if (asJsonObject == null || (jsonElement = asJsonObject.get("ctr")) == null) {
                    return -1.0d;
                }
                return jsonElement.getAsDouble();
            }
            return JSONObjectProtectorUtils.getDouble(jSONObject, "ctr");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "gectr", "java/lang/Exception", ProfileManager.VERSION);
            HashMap map = new HashMap();
            String str2 = aweme.itemPitayaParam;
            if (str2 == null) {
                map.put("item_pitaya_param", "null");
            } else {
                map.put("item_pitaya_param", str2);
            }
            EnsureManager.ensureNotReachHere(e, "getAdEctrError", map);
            return -1.0d;
        }
    }

    @JvmStatic
    public static final C1569890qqW LJJIFFI(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return new C1569890qqW(null, null, null, 0, 0, null, false, null);
        }
        try {
            if (!TextUtils.isEmpty(awemeRawAd.getLandingPagePreloadConfig())) {
                C1569890qqW c1569890qqW = (C1569890qqW) GsonUtil.fromJson(awemeRawAd.getLandingPagePreloadConfig(), C1569890qqW.class);
                if (c1569890qqW != null) {
                    c1569890qqW.LJIIIIZZ = awemeRawAd.getWebUrl();
                    return c1569890qqW;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "glanpagprecon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (awemeRawAd.getPreloadWeb() == 12 && !TextUtils.isEmpty(awemeRawAd.getChannelName())) {
            C1569890qqW c1569890qqW2 = new C1569890qqW(awemeRawAd.getChannelName(), null, null, 0, 0, null, false, null);
            c1569890qqW2.LJIIIIZZ = awemeRawAd.getWebUrl();
            return c1569890qqW2;
        }
        return new C1569890qqW(null, null, null, 0, 0, null, false, null);
    }

    @JvmStatic
    public static final C1569890qqW LJJII(Aweme aweme) {
        AnchorInfo anchorInfo;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return null;
        }
        try {
            Gson gson = GsonUtil.getGson();
            Object objFromJson = gson.fromJson((JsonElement) ((JsonElement) gson.fromJson(((JsonElement) gson.fromJson(anchorInfo.getExtra(), JsonElement.class)).getAsJsonObject().get("extra_info").getAsString(), JsonElement.class)).getAsJsonObject().getAsJsonArray("preload_items"), (Class<Object>) C1561400qcp[].class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            C1561400qcp[] c1561400qcpArr = (C1561400qcp[]) objFromJson;
            if (c1561400qcpArr.length != 0) {
                return new C1569890qqW(null, null, null, 0, 0, null, false, CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(c1561400qcpArr, c1561400qcpArr.length)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "glanpagpreconfanci", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    @JvmStatic
    public static final Map<String, Object> LJJIIJZLJL(Aweme aweme) {
        User author;
        HashMap map = new HashMap();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            map.put("author_id", author.getUid());
            map.put("anchor_id", author.getUid());
            long id = author.roomId;
            if (id == 0 && aweme.getLiveRoom() != null) {
                IRoom liveRoom = aweme.getLiveRoom();
                id = liveRoom != null ? liveRoom.getId() : 0L;
            }
            map.put("room_id", String.valueOf(id));
        }
        return map;
    }

    @JvmStatic
    public static final boolean LJJJ(Aweme aweme) {
        boolean z;
        LIZ.getClass();
        if (EnableAwesomeSplashAdCacheAB.LIZ() && aweme != null) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        if (z) {
            Map<String, Boolean> map = LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            Boolean bool = (Boolean) ((HashMap) map).get(aid);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            if (EnableAwesomeSplashAdCacheAB.LIZ() && aweme != null) {
                Map<String, Boolean> map2 = LIZIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                ((HashMap) map2).put(aid, Boolean.FALSE);
            }
            return false;
        }
        boolean z2 = !TextUtils.isEmpty(awemeSplashInfoLJIILLIIL.getAwesomeSplashId());
        if (EnableAwesomeSplashAdCacheAB.LIZ() && aweme != null) {
            Boolean boolValueOf = Boolean.valueOf(z2);
            Map<String, Boolean> map3 = LIZIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            ((HashMap) map3).put(aid, boolValueOf);
        }
        return z2;
    }

    @JvmStatic
    public static final boolean LJJIJIIJIL(Aweme aweme) {
        AnchorInfo anchorInfo;
        String extra;
        boolean z;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null && !TextUtils.isEmpty(extra)) {
            try {
                Lazy lazy = LokiAnchorJsonOpt.LIZ;
                if (((Number) lazy.getValue()).intValue() != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "\"is_new_style\":true", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "loki_component", false, 2, (Object) null)) {
                        return true;
                    }
                } else if (((Number) lazy.getValue()).intValue() == 2) {
                    try {
                        C193G c193g = (C193G) GsonUtil.fromJson(extra, C193G.class);
                        if (c193g.LIZIZ()) {
                            if (c193g.LIZ() != null) {
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.com18", "halokdinanc", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                } else {
                    JSONObject jSONObject = new JSONObject(extra);
                    if (jSONObject.optBoolean("is_new_style") && jSONObject.has("loki_component")) {
                        return true;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "halokdinanc", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @JvmStatic
    public static final String LJJIIJ(Aweme aweme, String str) {
        String strLJIIJJI = AdDataBaseUtilsImpl.LIZ().LJIIJJI(aweme, str);
        if (strLJIIJJI == null) {
            return "";
        }
        return strLJIIJJI;
    }

    @JvmStatic
    public static final CardStruct LJJIJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null) {
            return cardInfos.get(str);
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJLIIL(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !AwemeRawAdExtensions.LJIIJ(aweme)) {
            return false;
        }
        if (!Intrinsics.areEqual("homepage_hot", str) && awemeRawAdLIZIZ.getImageAdData() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LJJIII(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if ((LJJJJL(aweme) && !LJJJJLI(aweme)) || !C1975207hj.LIZ(aweme)) {
            if (str == null) {
                return "";
            }
            return str;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String enterFromMerge = awemeRawAdLIZIZ.getEnterFromMerge();
            if (TextUtils.isEmpty(enterFromMerge) || enterFromMerge == null) {
                return "";
            }
            return enterFromMerge;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final void LIZJ(Aweme aweme, Map param) {
        String extra;
        Intrinsics.checkNotNullParameter(param, "param");
        if (aweme == null) {
            return;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        String spuId = null;
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
                if (poiTradeGoodsLifeComment != null) {
                    spuId = poiTradeGoodsLifeComment.getSpuId();
                }
                ((HashMap) param).put("groupon_id", spuId);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "aploclifexd", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null && poiStruct.getPoiId() != null) {
            ((HashMap) param).put("poi_id", aweme.getPoiStruct().getPoiId());
        }
    }

    @JvmStatic
    public static final ImageProductData LJJ(int i, Aweme aweme) {
        List<ImageUrlStruct> list;
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        ImageAdData imageAdData;
        Map<String, ImageProductData> productDataMap;
        if (aweme == null || LJJIJL(aweme) != 3 || i < 0 || (list = aweme.images) == null || list.size() <= i || (str = list.get(i).uri) == null || str.length() == 0 || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (imageAdData = awemeRawAdLIZIZ.getImageAdData()) == null || (productDataMap = imageAdData.getProductDataMap()) == null) {
            return null;
        }
        return productDataMap.get(str);
    }

    @JvmStatic
    public static final String LIZLLL(String str, Map<String, String> map) {
        if (str != null && map != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri.isOpaque()) {
                    return str;
                }
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str2 : uri.getQueryParameterNames()) {
                    if (!map.containsKey(str2)) {
                        builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                    }
                }
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                return builderClearQuery.build().toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com18", "apurp", "java/lang/Exception", ProfileManager.VERSION);
                AdALogHelper.LIZIZ("AD_DATA_BASE_UTIL", e.getStackTrace().toString());
                return str;
            }
        }
        return null;
    }
}
