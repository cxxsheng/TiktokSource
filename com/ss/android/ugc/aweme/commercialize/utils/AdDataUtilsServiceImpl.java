package com.ss.android.ugc.aweme.commercialize.utils;

import O.O;
import X.C01Z8;
import X.C1532150pre;
import X.C1550160qKh;
import X.C1556550qV0;
import X.C1564560qhv;
import X.C1565710qjm;
import X.C1975207hj;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AdDataUtilsServiceImpl implements IAdDataUtilsService {
    public static volatile AdDataUtilsServiceImpl LIZ;

    public static AdDataUtilsServiceImpl LJJI() {
        if (LIZ == null) {
            synchronized (AdDataUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdDataUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdDataUtilsService LJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDataUtilsService.class, false);
        if (serviceFromMap != null) {
            return (IAdDataUtilsService) serviceFromMap;
        }
        return LJJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LIZ(Aweme aweme) {
        return C1975207hj.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final String LIZIZ(Aweme aweme) {
        return C1564560qhv.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LJFF(Aweme aweme) {
        return C1564560qhv.LJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return C1564560qhv.LJIJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIILLIIL(Aweme aweme) {
        return C1564560qhv.LJIIJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final CardStruct LJIL(Aweme aweme) {
        return C1564560qhv.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LJ(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return false;
        }
        return awemeSplashInfoLJIILLIIL.adCardShownOnce;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final void LJIIJJI(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL != null) {
            awemeSplashInfoLJIILLIIL.adCardShownOnce = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LJIIZILJ(Aweme aweme) {
        CardStruct cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme);
        if (cardStructLJIJJ != null && cardStructLJIJJ.getCardType() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final String LJIILJJIL(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getPackageName();
            }
            return null;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final String LIZLLL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 7) {
                                return "";
                            }
                            return "advertiser_schedule";
                        }
                        return "advertiser_ready";
                    }
                    return "advertiser_reject";
                }
                return "advertiser_confirming";
            }
            return "review_reject";
        }
        return "reviewing";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJI(Aweme aweme) {
        Bundle bundleLJIIJJI = C1564560qhv.LJIIJJI(aweme);
        CardStruct cardStructLJFF = C1564560qhv.LJFF(aweme);
        if (cardStructLJFF != null && !TextUtils.isEmpty(cardStructLJFF.getCardUrl())) {
            bundleLJIIJJI.putString("url", cardStructLJFF.getCardUrl());
            bundleLJIIJJI.putBoolean("use_css_injection", false);
        }
        if (C1565710qjm.LIZIZ(aweme)) {
            bundleLJIIJJI.putBoolean("show_load_dialog", true);
        }
        return bundleLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final long LJIILIIL(Aweme aweme) {
        User author;
        User author2;
        if (aweme != null) {
            if (aweme.getLiveRoom() != null) {
                IRoom liveRoom = aweme.getLiveRoom();
                if (liveRoom != null) {
                    return liveRoom.getId();
                }
                return 0L;
            }
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive() && (author2 = aweme.getAuthor()) != null) {
                return author2.roomId;
            }
            return 0L;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final String LIZJ(Aweme aweme) {
        User author;
        String uid;
        com.bytedance.android.live.base.model.user.User owner;
        if (aweme == null) {
            EnsureManager.ensureNotReachHere("AdDataUtils: aweme is null");
        } else if (aweme != null) {
            Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
            if (room != null && (owner = room.getOwner()) != null && owner.getIdString() != null) {
                com.bytedance.android.live.base.model.user.User owner2 = room.getOwner();
                if (owner2 == null) {
                    return null;
                }
                return owner2.getIdString();
            }
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.isEmpty(uid)) {
                    User author3 = aweme.getAuthor();
                    if (author3 == null) {
                        return null;
                    }
                    return author3.getUid();
                }
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIIL(Aweme aweme) {
        Bundle bundleLJIIJJI = C1564560qhv.LJIIJJI(aweme);
        CardStruct cardStructLJIIZILJ = CommonAdDataBaseUtils.LJIIZILJ(aweme);
        CardStruct cardStructLJIJ = CommonAdDataBaseUtils.LJIJ(aweme);
        if (cardStructLJIIZILJ != null) {
            if (!TextUtils.isEmpty(cardStructLJIIZILJ.getCardUrl()) && C1564560qhv.LJIILJJIL(cardStructLJIIZILJ)) {
                bundleLJIIJJI.putString("url", Uri.parse(cardStructLJIIZILJ.getCardUrl()).buildUpon().appendQueryParameter("type", "4").toString());
                bundleLJIIJJI.putBoolean("use_css_injection", false);
            } else if (!TextUtils.isEmpty(cardStructLJIIZILJ.getCardUrl()) && cardStructLJIIZILJ.getCardType() == 1001) {
                bundleLJIIJJI.putString("url", cardStructLJIIZILJ.getCardUrl());
            }
        } else if (cardStructLJIJ != null && !TextUtils.isEmpty(cardStructLJIJ.getCardUrl()) && cardStructLJIJ.getCardType() == 16) {
            bundleLJIIJJI.putString("url", cardStructLJIJ.getCardUrl());
        }
        bundleLJIIJJI.putBoolean("show_load_dialog", true);
        return bundleLJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        CardStruct cardStructLJIJJ;
        String cardUrl;
        List<String> adCardPreloadCommonChannel;
        List<String> adCardPreloadCommonPrefix;
        if (!C1975207hj.LIZ(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getCardInfos() == null || (cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme)) == null || !cardStructLJIJJ.isEnablePreload() || (cardUrl = cardStructLJIJJ.getCardUrl()) == null) {
            return false;
        }
        try {
            C01Z8 c01z8 = C01Z8.LIZIZ;
            adCardPreloadCommonChannel = c01z8.LIZ.getAdLandingPageConfig().getAdCardPreloadCommonChannel();
            try {
                adCardPreloadCommonPrefix = c01z8.LIZ.getAdLandingPageConfig().getAdCardPreloadCommonPrefix();
            } catch (NullValueException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.add30", "isCardPreload", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                adCardPreloadCommonPrefix = null;
                return !CollectionUtils.isEmpty(adCardPreloadCommonChannel) ? false : false;
            }
        } catch (NullValueException e2) {
            e = e2;
            adCardPreloadCommonChannel = null;
        }
        if (!CollectionUtils.isEmpty(adCardPreloadCommonChannel) || CollectionUtils.isEmpty(adCardPreloadCommonPrefix) || adCardPreloadCommonPrefix == null) {
            return false;
        }
        for (String str : adCardPreloadCommonPrefix) {
            if (adCardPreloadCommonChannel != null) {
                for (String str2 : adCardPreloadCommonChannel) {
                    new StringBuilder();
                    if (StringsKt__StringsKt.contains$default((CharSequence) cardUrl, (CharSequence) O.C(str, str2), false, 2, (Object) null)) {
                        return GeckoUtils.checkExist(C1532150pre.LJ.LIZ(), str2);
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIJ(C1556550qV0 c1556550qV0) {
        boolean z;
        if (c1556550qV0 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("ad_id", c1556550qV0.LIZ);
        bundle.putString("aweme_creative_id", String.valueOf(c1556550qV0.LIZ));
        bundle.putString("bundle_download_app_log_extra", c1556550qV0.LIZIZ);
        bundle.putString("group_id", String.valueOf(c1556550qV0.LIZJ));
        bundle.putString("ad_type", c1556550qV0.LJIIIZ);
        bundle.putInt("ad_system_origin", c1556550qV0.LJIIJ);
        if (!TextUtils.isEmpty(c1556550qV0.LJI)) {
            bundle.putString("bundle_download_url", c1556550qV0.LJI);
            bundle.putString("bundle_web_url", c1556550qV0.LJ);
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("aweme_package_name", c1556550qV0.LJII);
            bundle.putString("bundle_download_app_name", c1556550qV0.LJIIIIZZ);
        }
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        Aweme aweme = c1556550qV0.LJIIL;
        if (aweme != null) {
            bundle.putString("aweme_id", aweme.getAid());
            if (AwemeRawAdExtensions.LIZIZ(c1556550qV0.LJIIL) != null) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c1556550qV0.LJIIL);
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHideWebButton()) {
                    z = true;
                } else {
                    z = false;
                }
                bundle.putBoolean("hide_web_button", z);
            }
        }
        bundle.putBoolean("prevent_auto_jump", true);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0258  */
    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):android.os.Bundle");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIJI(Context context, Bundle bundle, Aweme aweme) {
        C1564560qhv.LIZJ(context, bundle, aweme);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIJJ(Context context, Bundle bundle, Aweme aweme) {
        C1564560qhv.LIZIZ(context, bundle, aweme);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIJJLI(Context context, Bundle bundle, Aweme aweme) {
        C1564560qhv.LIZ(context, bundle, aweme);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJIIJ(Context context, Bundle bundle, Aweme aweme) {
        bundle.putInt("bundle_app_ad_from", 1);
        bundle.putBoolean("bundle_is_ad_fake", true);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService
    public final Bundle LJII(Context context, Bundle bundle, AwemeRawAd awemeRawAd) {
        List<String> geckoChannel;
        String str;
        NativeSiteConfig nativeSiteConfig;
        NativeSiteConfig nativeSiteConfig2;
        if (AdContainerServiceProvider.LIZIZ() != null) {
            IAdLandPageService.Companion.getClass();
            if (C1550160qKh.LIZ().getAdLynxLandPageUtils().LIZIZ(awemeRawAd)) {
                bundle.putBoolean("is_lynx_landing_page", true);
                bundle.putBoolean("hide_nav_bar", true);
                bundle.putBoolean("hide_status_bar", false);
                bundle.putBoolean("should_full_screen", false);
                String lynxScheme = null;
                if (awemeRawAd != null && (nativeSiteConfig2 = awemeRawAd.getNativeSiteConfig()) != null) {
                    geckoChannel = nativeSiteConfig2.getGeckoChannel();
                } else {
                    geckoChannel = null;
                }
                if (CollectionUtils.isEmpty(geckoChannel) || geckoChannel == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) geckoChannel)) == null) {
                    str = "";
                }
                bundle.putString("lynx_channel_name", str);
                if (awemeRawAd != null && (nativeSiteConfig = awemeRawAd.getNativeSiteConfig()) != null) {
                    lynxScheme = nativeSiteConfig.getLynxScheme();
                }
                Uri uri = Uri.parse(lynxScheme);
                if (uri.isHierarchical()) {
                    bundle.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
                    if (TextUtils.equals(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                        bundle.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                        bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - StatusBarUtil.getStatusBarHeight(), 1073741824));
                        bundle.putBoolean("preset_safe_point", true);
                        bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                    }
                }
            }
        }
        return bundle;
    }
}
