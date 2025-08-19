package com.ss.android.ugc.aweme.commercialize.service;

import X.AnonymousClass0195;
import X.AnonymousClass1938;
import X.C0LN9;
import X.C0LNA;
import X.C146D;
import X.C1564560qhv;
import X.C193E;
import X.C193I;
import X.C419801dR;
import X.C490801ot;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.ab.AdNativeButtonLoadOpt;
import com.ss.android.ugc.aweme.ad.ab.LightFeedbackRenderAb;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.MixCardToLokiExp;
import com.ss.android.ugc.aweme.commercialize.ab.V1CardFormToLokiExp;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Ads4AdsData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeRiskModel;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.VibrationMaterial;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdComponentShouldLoadService implements IAdComponentShouldLoadService {
    public static volatile AdComponentShouldLoadService LIZ;

    public static AdComponentShouldLoadService LJJJLIIL() {
        if (LIZ == null) {
            synchronized (AdComponentShouldLoadService.class) {
                if (LIZ == null) {
                    LIZ = new AdComponentShouldLoadService();
                }
            }
        }
        return LIZ;
    }

    public static IAdComponentShouldLoadService LJJJJZI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdComponentShouldLoadService.class, false);
        if (serviceFromMap != null) {
            return (IAdComponentShouldLoadService) serviceFromMap;
        }
        return LJJJLIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return C193I.LJIIJJI(provider.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return CommonAdDataBaseUtils.LJJJ(provider.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJLIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return C1564560qhv.LJIJ(provider.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return CommonAdDataBaseUtils.LIZIZ(provider.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final void LJJJJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        provider.getAweme();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "bonus_tag", new ALambdaS908S0100000_24(provider, 369));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LIZIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "lynx_prefetch", new ALambdaS915S0100000_31(provider, 153));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LIZJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "search_bottom_bar", new ALambdaS908S0100000_24(provider, 374));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LIZLLL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "land_page_prerender", new ALambdaS908S0100000_24(provider, 372));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "mannor", new ALambdaS928S0100000_44(provider, 79));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJII(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "feed_mask", new ALambdaS908S0100000_24(provider, 371));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIIIZZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "mix_card", new ALambdaS928S0100000_44(provider, 73));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        IAdFeed3dVideoService.LIZ.getClass();
        IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
        if (iAdFeed3dVideoServiceLIZ != null && iAdFeed3dVideoServiceLIZ.LJ(provider.getAweme())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "lynx_button", new ALambdaS915S0100000_31(provider, 156));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "lynx_light_feedback", new ALambdaS915S0100000_31(provider, 155));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIILJJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "feed_egg", new ALambdaS928S0100000_44(provider, 77));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIILLIIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "cloud_game", new ALambdaS908S0100000_24(provider, 370));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "sheo_light_feedback", new ALambdaS915S0100000_31(provider, 157));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "cny_pendant", new ALambdaS928S0100000_44(provider, 72));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "search_lynx_button", new ALambdaS915S0100000_31(provider, 161));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "cny_turn_around", new ALambdaS915S0100000_31(provider, 150));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIFFI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "hybrid_interaction", new ALambdaS915S0100000_31(provider, 151));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIII(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "phone_half_page", new ALambdaS915S0100000_31(provider, 159));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "activity_bottom_bar", new ALambdaS915S0100000_31(provider, 149));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIIJZLJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "play_fun", new ALambdaS915S0100000_31(provider, BalanceExecutionNormalLow.ID));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "summer_charge", new ALambdaS928S0100000_44(provider, 74));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return CommonAdDataBaseUtils.LJLIIL(provider.getAweme(), provider.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJIIJI(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
        Aweme aweme = provider.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return iAdLynxServiceLJIIJJI.LJIIIZ(awemeRawAdLIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "loki", new ALambdaS928S0100000_44(provider, 78));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "pendant", new ALambdaS915S0100000_31(provider, 158));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIZ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "micro_app_card", new ALambdaS908S0100000_24(provider, 373));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "landing_page_preload", new ALambdaS915S0100000_31(provider, 152));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (Intrinsics.areEqual(provider.getEventType(), "homepage_hot")) {
            return AnonymousClass0195.LIZ().LIZJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJIZL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "reward", new ALambdaS928S0100000_44(provider, 76));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJJ(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "v1_card", new ALambdaS928S0100000_44(provider, 75));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJLI(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "light_web_page", AFLambdaS382S0000000_24.get$arr$(72));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean shouldLoadAnchorLightWebPageComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return LJJJLL(provider, "anchor_light_web_page", new ALambdaS915S0100000_31(provider, 154));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJFF(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getGetAdStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIILIIL(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get(GeckoXAdapter.DEFAULT_BUCKET_ID)) != null && V1CardFormToLokiExp.LIZIZ() && V1CardFormToLokiExp.LIZ(Integer.valueOf(cardStruct.getCardType()))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIILL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Ads4AdsData.Companion companion = Ads4AdsData.Companion;
        Aweme aweme = provider.getAweme();
        companion.getClass();
        if (Ads4AdsData.Companion.LIZ(aweme)) {
            List<Integer> list = C419801dR.LIZ;
            if (!C419801dR.LIZ(56, provider.getEventType())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIIZILJ(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (awemeRawAdLIZIZ.getButtonStyle() == 4 || awemeRawAdLIZIZ.getButtonStyle() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIJJLI(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getShowType() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJII(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getShowType() == 4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJIIJIL(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!MixCardToLokiExp.LIZ().LIZIZ()) {
            IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
            Aweme aweme = provider.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            if (iAdLynxServiceLJIIJJI.LJII(awemeRawAdLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJIJIL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!AwemeRawAdExtensions.LJIIL(provider.getAweme())) {
            return false;
        }
        if (!C193E.LIZIZ(provider.getAweme()) && !AwemeRawAdExtensions.LJIILLIIL(provider.getAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJ(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getShowType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJJL(C146D provider) {
        String openUrl;
        Intrinsics.checkNotNullParameter(provider, "provider");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
        if (awemeRawAdLIZIZ != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null) {
            String host = Uri.parse(openUrl).getHost();
            if (Intrinsics.areEqual(host, "ec_goods_detail") || Intrinsics.areEqual(host, "ec_goods_pdp")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJLL(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (AwemeRawAdExtensions.LJIIL(provider.getAweme())) {
            return false;
        }
        if (!C193E.LIZIZ(provider.getAweme()) && !AwemeRawAdExtensions.LJIILLIIL(provider.getAweme())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJIL(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        String hintText;
        AwemeRiskModel riskInfos;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if (awemeRawAdLIZIZ.isAigc() > 0 && !TextUtils.isEmpty(awemeRawAdLIZIZ.getAigcTag())) {
            return true;
        }
        AwemeRawAd awemeRawAd = CommonAdDataBaseUtils.getAwemeRawAd(aweme);
        if (awemeRawAd != null && (riskInfos = awemeRawAd.getRiskInfos()) != null && riskInfos.isWarn()) {
            return true;
        }
        AwemeRiskModel awemeRiskModel = aweme.getAwemeRiskModel();
        if (awemeRiskModel != null && awemeRiskModel.isWarn()) {
            return true;
        }
        if (!TextUtils.isEmpty(FeedDetailAdSetting.LIZ().LIZIZ())) {
            C0LNA c0lna = C0LN9.LIZ;
            String eventType = provider.getEventType();
            c0lna.getClass();
            if (C0LNA.LIZ(eventType)) {
                return true;
            }
        }
        if (awemeRawAdLIZIZ.getAdHintData() != null) {
            AdHintData adHintData = awemeRawAdLIZIZ.getAdHintData();
            if (adHintData != null) {
                hintText = adHintData.getHintText();
            } else {
                hintText = null;
            }
            if (!TextUtils.isEmpty(hintText)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJ(C146D provider) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (CommonAdDataBaseUtils.LJLIL(provider.getAweme()) || (aweme = provider.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) == null) {
            return false;
        }
        for (Object obj : adLynxContainerModel) {
            if (((AdLynxContainerModel) obj).getLynxType() == 1) {
                if (obj == null || ((Number) LightFeedbackRenderAb.LIZ.getValue()).intValue() != 1) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJIL(C146D provider) {
        List<CommerceConfigData> commerceConfigDataList;
        Object next;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        if (aweme != null && (commerceConfigDataList = aweme.getCommerceConfigDataList()) != null) {
            Iterator<T> it = commerceConfigDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((CommerceConfigData) next).getType() == 14) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            CommerceConfigData commerceConfigData = (CommerceConfigData) next;
            if (commerceConfigData != null && commerceConfigData.getData(VibrationMaterial.class) != null && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b5  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZI(X.C146D r11) {
        /*
            r10 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r11.getAweme()
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L1f
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.value = r0
        L1f:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r9 = 0
            if (r0 == 0) goto Lb4
            if (r3 == 0) goto Lb4
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r1 == 0) goto Lb4
            com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel r0 = r1.getAdDislikeModel()
            if (r0 == 0) goto Lb4
            int r5 = r0.getStyleType()
            java.lang.String r8 = r0.getBannerUrl()
            if (r8 == 0) goto Lb4
            java.util.List r0 = r1.getAdLynxContainerModel()
            r6 = 1
            if (r0 == 0) goto L6d
            java.util.Iterator r2 = r0.iterator()
            r7 = 0
        L52:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r1 = (com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel) r1
            int r0 = r1.getLynxType()
            if (r0 == r6) goto L6b
            int r1 = r1.getLynxType()
            r0 = 3
            if (r1 != r0) goto L52
        L6b:
            r7 = 1
            goto L52
        L6d:
            r7 = 0
        L6e:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r4 == 0) goto Lb5
            com.ss.ugc.aweme.SuggestWords r0 = r3.getSuggestWords()
            if (r0 == 0) goto Lb5
            java.util.List<com.ss.ugc.aweme.SuggestWord> r0 = r0.suggestWords
            if (r0 == 0) goto Lb5
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L83:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.next()
            com.ss.ugc.aweme.SuggestWord r0 = (com.ss.ugc.aweme.SuggestWord) r0
            java.lang.String r1 = r0.scene
            java.lang.String r0 = "feed_bottom_rec"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L83
            r2 = 1
            goto L83
        L9b:
            if (r2 == 0) goto Lb5
            boolean r0 = r4.isShowRelatedSearchArea()
            if (r0 == 0) goto Lb5
            r1 = 1
        La4:
            if (r5 == r6) goto La9
            r0 = 2
            if (r5 != r0) goto Lb4
        La9:
            int r0 = r8.length()
            if (r0 <= 0) goto Lb4
            if (r7 != 0) goto Lb4
            if (r1 != 0) goto Lb4
            r9 = 1
        Lb4:
            return r9
        Lb5:
            r1 = 0
            goto La4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.AdComponentShouldLoadService.LJJIIZI(X.146D):boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdComponentShouldLoadService
    public final boolean LJJJJZ(C146D provider) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchData searchAdData;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (AwemeRawAdExtensions.LJIIL(provider.getAweme())) {
            return false;
        }
        Aweme aweme = provider.getAweme();
        if ((aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdFeedLynxCard() != null || ((TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl()) && ((!((Boolean) AdNativeButtonLoadOpt.LIZ.getValue()).booleanValue() || TextUtils.isEmpty(awemeRawAdLIZIZ.getOpenUrl())) && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial") && ((searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || !Intrinsics.areEqual(searchAdData.getEnableRevealButton(), Boolean.TRUE)))) || !Intrinsics.areEqual(awemeRawAdLIZIZ.getDisableRevealButton(), Boolean.FALSE) || Intrinsics.areEqual("profile", awemeRawAdLIZIZ.getType()))) && !AwemeRawAdExtensions.LJIILLIIL(provider.getAweme())) {
            return false;
        }
        return true;
    }

    public static boolean LJJJLL(C146D c146d, String component, Function1 function1) {
        Long creativeId;
        Long creativeId2;
        CopyOnWriteArrayList<String> copyOnWriteArrayListPutIfAbsent;
        CopyOnWriteArrayList<String> copyOnWriteArrayListPutIfAbsent2;
        boolean zBooleanValue = ((Boolean) function1.invoke(c146d)).booleanValue();
        if (zBooleanValue) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c146d.getAweme());
            CopyOnWriteArrayList<String> copyOnWriteArrayList = null;
            if (awemeRawAdLIZIZ != null) {
                creativeId = awemeRawAdLIZIZ.getCreativeId();
            } else {
                creativeId = null;
            }
            C490801ot c490801ot = FeedAdComponentPowerDowngradeOpt.LIZ;
            Intrinsics.checkNotNullParameter(component, "component");
            if (FeedAdComponentPowerDowngradeOpt.LIZ() && creativeId != null) {
                creativeId.longValue();
                ConcurrentHashMap<Long, CopyOnWriteArrayList<String>> concurrentHashMap = FeedAdComponentPowerDowngradeOpt.LJII;
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = concurrentHashMap.get(creativeId);
                if (copyOnWriteArrayList2 == null && (copyOnWriteArrayListPutIfAbsent2 = concurrentHashMap.putIfAbsent(creativeId, (copyOnWriteArrayList2 = new CopyOnWriteArrayList<>()))) != null) {
                    copyOnWriteArrayList2 = copyOnWriteArrayListPutIfAbsent2;
                }
                if (!(!copyOnWriteArrayList2.contains(component))) {
                    copyOnWriteArrayList2 = null;
                }
                CopyOnWriteArrayList<String> copyOnWriteArrayList3 = copyOnWriteArrayList2;
                if (copyOnWriteArrayList3 != null) {
                    copyOnWriteArrayList3.add(component);
                }
            }
            Aweme aweme = c146d.getAweme();
            boolean z = false;
            if (aweme != null && aweme.isAd() && FeedAdComponentPowerDowngradeOpt.LIZIZ(c146d.getAweme(), component)) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(c146d.getAweme());
                if (awemeRawAdLIZIZ2 != null) {
                    creativeId2 = awemeRawAdLIZIZ2.getCreativeId();
                } else {
                    creativeId2 = null;
                }
                if (FeedAdComponentPowerDowngradeOpt.LIZ() && creativeId2 != null) {
                    creativeId2.longValue();
                    ConcurrentHashMap<Long, CopyOnWriteArrayList<String>> concurrentHashMap2 = FeedAdComponentPowerDowngradeOpt.LJI;
                    CopyOnWriteArrayList<String> copyOnWriteArrayList4 = concurrentHashMap2.get(creativeId2);
                    if (copyOnWriteArrayList4 == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap2.putIfAbsent(creativeId2, (copyOnWriteArrayList4 = new CopyOnWriteArrayList<>()))) != null) {
                        copyOnWriteArrayList4 = copyOnWriteArrayListPutIfAbsent;
                    }
                    if (!copyOnWriteArrayList4.contains(component)) {
                        copyOnWriteArrayList = copyOnWriteArrayList4;
                    }
                    CopyOnWriteArrayList<String> copyOnWriteArrayList5 = copyOnWriteArrayList;
                    if (copyOnWriteArrayList5 != null) {
                        copyOnWriteArrayList5.add(component);
                    }
                }
                z = true;
            }
            return !z;
        }
        return zBooleanValue;
    }
}
