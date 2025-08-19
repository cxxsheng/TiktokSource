package com.ss.android.ugc.aweme.commercialize;

import X.C1672940tWj;
import X.C1975207hj;
import X.C21629519e6;
import X.C727302lw;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.setting.AdLiveDetailEnableVerticalSlideSetting;
import com.ss.android.ugc.aweme.commercialize.setting.SlideJumpOptSchemeExp;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.feed.model.landpage.AwemeRawAdUserExtensions;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class AdDataBaseUtilsImpl implements IAdDataBaseUtils {
    public static volatile AdDataBaseUtilsImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(47));

    public static AdDataBaseUtilsImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (AdDataBaseUtilsImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdDataBaseUtilsImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IAdDataBaseUtils LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDataBaseUtils.class, false);
        if (serviceFromMap != null) {
            return (IAdDataBaseUtils) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LIZJ(Aweme aweme) {
        return CommonAdDataBaseUtils.LJJJJL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final int LJIIJ(Aweme aweme) {
        return CommonAdDataBaseUtils.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LIZLLL(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 34) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJ(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            if (awemeRawAdLIZIZ.getAnimationType() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJFF(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdAvatarLinkTagStyle() == 0) {
            return false;
        }
        if (!CommonAdDataBaseUtils.LJJJLIIL(aweme) && AwemeRawAdUserExtensions.LIZIZ(awemeRawAdLIZIZ) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJI(String str) {
        if (!TextUtils.equals(str, "others_homepage") && !TextUtils.equals(str, "compilation_play")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJIILJJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        return Intrinsics.areEqual("homepage_video_hotsoon", awemeRawAdLIZIZ.getPageFrom());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJIIIIZZ(String str) {
        if (!TextUtils.equals(str, "general_search") && !TextUtils.equals(str, "search_result") && !TextUtils.equals(str, "search_ecommerce") && !TextUtils.equals(str, "search_order_center") && !TextUtils.equals(str, "search_product_detail") && !TextUtils.equals(str, "search_order_list") && !TextUtils.equals(str, "search_order_search")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJIIIZ(Aweme aweme) {
        if (!aweme.isAd() || TextUtils.isEmpty(SharePrefCache.inst().getAdIntroUrlItem().getCache())) {
            return false;
        }
        Boolean cache = SharePrefCache.inst().getShowAdIntroItem().getCache();
        Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
        return cache.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJIIL(Aweme aweme) {
        User curUser;
        Boolean boolShowDouEntryIfNeed = C727302lw.LIZIZ.showDouEntryIfNeed();
        if (boolShowDouEntryIfNeed != null) {
            return boolShowDouEntryIfNeed.booleanValue();
        }
        if (C21629519e6.LJJIJIIJIL(aweme) || (curUser = AccountProxyService.userService().getCurUser()) == null || !curUser.isWithDouplusEntry()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final boolean LJII(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        if ((TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl()) && !Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType()) && !Intrinsics.areEqual("dial", awemeRawAdLIZIZ.getType())) || (awemeRawAdLIZIZ.getAnimationType() != 1 && awemeRawAdLIZIZ.getAnimationType() != 2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final Boolean LJIILIIL(Aweme aweme) {
        String openUrl;
        if (aweme == null) {
            return Boolean.FALSE;
        }
        if (!aweme.isAd()) {
            return Boolean.FALSE;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (WechatOpenUtilsImpl.LJI().LIZJ(aweme)) {
            return Boolean.TRUE;
        }
        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
        if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getAuthorUrl())) {
            return Boolean.FALSE;
        }
        ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, aweme);
        if (imageProductDataLJJ == null || (openUrl = imageProductDataLJJ.LIZJ()) == null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        }
        if (TextUtils.isEmpty(openUrl)) {
            return Boolean.FALSE;
        }
        Uri uri = Uri.parse(openUrl);
        if (uri.getScheme() == null) {
            return Boolean.FALSE;
        }
        String scheme = uri.getScheme();
        Intrinsics.checkNotNull(scheme);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = scheme.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean z = true;
        if (!Intrinsics.areEqual("sslocal", lowerCase) && !Intrinsics.areEqual("localsdk", lowerCase) && !Intrinsics.areEqual("aweme", lowerCase)) {
            String[] strArr = SlideJumpOptSchemeExp.LIZ;
            if (openUrl != null && openUrl.length() != 0) {
                for (String str : (String[]) SlideJumpOptSchemeExp.LIZIZ.getValue()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(openUrl, str, false, 2, null)) {
                        if (BdpApiUtils.isAppBrandSchema(uri.toString())) {
                        }
                    }
                }
            }
            z = false;
        } else if (BdpApiUtils.isAppBrandSchema(uri.toString())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils
    public final String LJIIJJI(Aweme aweme, String str) {
        if ((CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) || !C1975207hj.LIZ(aweme)) {
            return str;
        }
        if (TextUtils.equals(str, "homepage_follow")) {
            return "homepage_follow";
        }
        if (TextUtils.equals(str, "homepage_hot")) {
            return "homepage_hot";
        }
        if (TextUtils.equals(str, "homepage_tablive")) {
            return "homepage_tablive";
        }
        if (TextUtils.equals(str, "homepage_fresh")) {
            return "homepage_fresh";
        }
        String[] strArr = AdLiveDetailEnableVerticalSlideSetting.LIZ;
        if (str != null && str.length() != 0) {
            for (String str2 : (String[]) AdLiveDetailEnableVerticalSlideSetting.LIZIZ.getValue()) {
                if (Intrinsics.areEqual(str, str2)) {
                    return str;
                }
            }
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return str;
        }
        String enterFromMerge = awemeRawAdLIZIZ.getEnterFromMerge();
        if (TextUtils.isEmpty(enterFromMerge)) {
            return "ad_other";
        }
        return enterFromMerge;
    }
}
