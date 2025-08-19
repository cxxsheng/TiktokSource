package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1545700qDV;
import X.C1549230qJC;
import X.InterfaceC1545710qDW;
import X.InterfaceC1549070qIw;
import Y.ACallableS406S0100000_19;
import Y.ACallableS418S0100000_31;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPageDependConfig;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.PopupBlackList;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdLandPageDependConfigImpl implements IAdLandPageDependConfig {
    public static AdLandPageDependConfigImpl LIZJ() {
        return new AdLandPageDependConfigImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qJC] */
    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPageDependConfig
    public final C1549230qJC LIZ() {
        return new InterfaceC1549070qIw() { // from class: X.0qJC
            @Override // X.InterfaceC1549070qIw
            public final void isLocalTest() {
            }

            @Override // X.InterfaceC1549070qIw
            public final Integer LIZ() {
                return SharePrefCache.inst().getRefreshZhima().getCache();
            }

            @Override // X.InterfaceC1549070qIw
            public final List<String> LJIIJ() {
                return C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdCardPreloadCommonPrefix();
            }

            @Override // X.InterfaceC1549070qIw
            public final String LJIILIIL() {
                return SharePrefCache.inst().getJsActlogUrl().getCache();
            }

            @Override // X.InterfaceC1549070qIw
            public final Integer LIZIZ() {
                Integer dimensional = null;
                try {
                    PopupBlackList popupBlackList = C01Z8.LIZIZ.LIZ.getPopupBlackList();
                    if (popupBlackList == null) {
                        return null;
                    }
                    dimensional = popupBlackList.getDimensional();
                    return dimensional;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gpopblalidim2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return dimensional;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final List<String> LJ() {
                List<String> keywordList = null;
                try {
                    PopupBlackList popupBlackList = C01Z8.LIZIZ.LIZ.getPopupBlackList();
                    if (popupBlackList == null) {
                        return null;
                    }
                    keywordList = popupBlackList.getKeywordList();
                    return keywordList;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gpopblalikey2li", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return keywordList;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final boolean LJFF() {
                try {
                    return SettingsManager.getInstance().getBooleanValue("enable_audio_auto_play", false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "isenaauautpl", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return false;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final boolean LJII() {
                try {
                    if (C01Z8.LIZIZ.LIZ.getPopupBlackList() == null) {
                        return false;
                    }
                    return true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "hapopblali", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return false;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final String LJIIJJI() {
                try {
                    return C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageReportUrl();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gadlanpagrur", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final String LJIIL() {
                SharePrefCacheItem<String> adLandingPageConfig = SharePrefCache.inst().getAdLandingPageConfig();
                if (adLandingPageConfig != null) {
                    return adLandingPageConfig.getCache();
                }
                return null;
            }

            @Override // X.InterfaceC1549070qIw
            public final String LJIILLIIL() {
                try {
                    return C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAnalytics();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gana4", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final boolean LIZJ() {
                try {
                    Boolean enableDynamicNavbar = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getEnableDynamicNavbar();
                    Intrinsics.checkNotNullExpressionValue(enableDynamicNavbar, "getEnableDynamicNavbar(...)");
                    return enableDynamicNavbar.booleanValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "isenadynav4", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return false;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final int LIZLLL() {
                int iIntValue = 20;
                try {
                    Integer adLynxPagePreloadCacheCount = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLynxPagePreloadCacheCount();
                    if (adLynxPagePreloadCacheCount != null) {
                        iIntValue = adLynxPagePreloadCacheCount.intValue();
                        return iIntValue;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "lylan1pagcacha10", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return iIntValue;
            }

            @Override // X.InterfaceC1549070qIw
            public final int LJI() {
                int iIntValue = 10;
                try {
                    Integer adLandingPagePreloadCacheCount = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPagePreloadCacheCount();
                    if (adLandingPagePreloadCacheCount != null) {
                        iIntValue = adLandingPagePreloadCacheCount.intValue();
                        return iIntValue;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "adlan1pagcacha10", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return iIntValue;
            }

            @Override // X.InterfaceC1549070qIw
            public final int LJIIIIZZ() {
                try {
                    Integer adLandingPageReportLimitTimes = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageReportLimitTimes();
                    Intrinsics.checkNotNullExpressionValue(adLandingPageReportLimitTimes, "getAdLandingPageReportLimitTimes(...)");
                    return adLandingPageReportLimitTimes.intValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gadlanpagrlimtim1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return 0;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final boolean LJIIIZ() {
                try {
                    Boolean adLandingPageReportWifiOnlyEnable = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageReportWifiOnlyEnable();
                    Intrinsics.checkNotNullExpressionValue(adLandingPageReportWifiOnlyEnable, "getAdLandingPageReportWifiOnlyEnable(...)");
                    return adLandingPageReportWifiOnlyEnable.booleanValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "isadlanpagrwifonlena", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return false;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final int LJIILJJIL() {
                try {
                    Integer adLandingPageReportPageCount = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPageReportPageCount();
                    Intrinsics.checkNotNullExpressionValue(adLandingPageReportPageCount, "getAdLandingPageReportPageCount(...)");
                    return adLandingPageReportPageCount.intValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gadlanpagrpagcou", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return 0;
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final List<String> LJIILL() {
                try {
                    List<String> adCardPreloadCommonChannel = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdCardPreloadCommonChannel();
                    if (adCardPreloadCommonChannel == null) {
                        return new ArrayList();
                    }
                    return adCardPreloadCommonChannel;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "gadcarprecomcha2", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return new ArrayList();
                }
            }

            @Override // X.InterfaceC1549070qIw
            public final boolean LJIIZILJ() {
                try {
                    Boolean adLandPageEnableCachePolicy = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandPageEnableCachePolicy();
                    Intrinsics.checkNotNull(adLandPageEnableCachePolicy);
                    return adLandPageEnableCachePolicy.booleanValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.adl", "enacapol", "java/lang/Throwable", ProfileManager.VERSION);
                    return true;
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qDV] */
    @Override // com.ss.android.ugc.aweme.ad.preload.IAdLandPageDependConfig
    public final C1545700qDV LIZIZ() {
        return new InterfaceC1545710qDW() { // from class: X.0qDV
            @Override // X.InterfaceC1545710qDW
            public final void LIZ() {
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0q8Q] */
            @Override // X.InterfaceC1545710qDW
            public final C1542550q8Q LJ() {
                return new IResourceLoadDepend() { // from class: X.0q8Q
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoLocalInfo() {
                        return "live_gecko";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final IResourceLoadStrategy getResourceLoadStrategy() {
                        return new GeckoXResourceLoadStrategy();
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoAccessKey() {
                        String strLIZ = C1532150pre.LJ.LIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
                        return strLIZ;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getGeckoHost() {
                        C1532150pre.LJ.getClass();
                        String str = C1532120prb.LIZ;
                        return "gecko.zijieapi.com";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final String getOfflineRootDir() {
                        String strLJFF = C1532150pre.LJ.LJFF();
                        Intrinsics.checkNotNullExpressionValue(strLJFF, "offlineRootDirWithoutAccessKey(...)");
                        return strLJFF;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
                    public final List<String> getOfflineHostPrefix() {
                        C1532150pre.LJ.getClass();
                        List listLIZJ = C1532150pre.LIZJ();
                        Intrinsics.checkNotNullExpressionValue(listLIZJ, "offlineHostPrefix(...)");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                        Iterator it = listLIZJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Pattern) it.next()).toString());
                        }
                        return arrayList;
                    }
                };
            }

            @Override // X.InterfaceC1545710qDW
            public final void LIZJ(List<? extends Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                C0UGI.LIZ.getClass();
                if (!list.isEmpty()) {
                    Task.call(new ACallableS418S0100000_31(list, (List<C1569400qpj>) 21), Task.BACKGROUND_EXECUTOR);
                }
                Lazy lazy = FollowModelHelper.LIZ;
                if (!list.isEmpty()) {
                    Task.call(new ACallableS406S0100000_19(list, 26), Task.BACKGROUND_EXECUTOR);
                }
            }

            @Override // X.InterfaceC1545710qDW
            public final C1531620pqn LJFF(String str) {
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL;
                if (str == null || (iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL()) == null) {
                    return null;
                }
                String strLJIIIIZZ = iAdLandPagePreloadServiceLJIILL.LJIIIIZZ(str);
                String strLJ = C1532150pre.LJ.LJ(iAdLandPagePreloadServiceLJIILL.LJIILJJIL(strLJIIIIZZ));
                Intrinsics.checkNotNull(strLJ);
                return new C1531620pqn(new C1555350qT4(strLJ, str, strLJIIIIZZ));
            }

            @Override // X.InterfaceC1545710qDW
            public final boolean LIZIZ(String str, String str2) {
                return GeckoUtils.checkExist(str, str2);
            }

            @Override // X.InterfaceC1545710qDW
            public final void LJI(String str, String str2, String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
                targetChannel.channelName = str;
                arrayList.add(targetChannel);
                if (str2 != null) {
                    map.put(str2, arrayList);
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setListener(new C1551020qM5());
                    optionCheckUpdateParams.setChannelUpdatePriority(3);
                    GeckoClient geckoClientInitAdGeckoXMultiClient = GeckoUtils.initAdGeckoXMultiClient(str2);
                    if (geckoClientInitAdGeckoXMultiClient != null) {
                        geckoClientInitAdGeckoXMultiClient.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
                    }
                }
            }

            @Override // X.InterfaceC1545710qDW
            public final void LIZLLL(String str, String scene, List list) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (list == null) {
                    return;
                }
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    CheckRequestBodyModel.TargetChannel targetChannel = new CheckRequestBodyModel.TargetChannel();
                    targetChannel.channelName = str2;
                    arrayList.add(targetChannel);
                }
                if (str != null) {
                    map.put(str, arrayList);
                    GeckoClient geckoClientInitAdGeckoXMultiClient = GeckoUtils.initAdGeckoXMultiClient(str);
                    if (geckoClientInitAdGeckoXMultiClient != null) {
                        geckoClientInitAdGeckoXMultiClient.checkUpdateMulti(map, new C1551020qM5());
                    }
                }
            }
        };
    }
}
