package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.C13DP;
import X.C1542080q7f;
import X.C1551980qNd;
import X.C1567550qmk;
import X.C191S;
import X.C193E;
import X.C196Y;
import X.C20016913Do;
import X.C2287141EXl;
import X.C929200aB9;
import X.C951380akv;
import X.CallableC20016713Dm;
import X.InterfaceC2401131IsO;
import X.InterfaceC944310aZW;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.AdSlideDegreeOpt;
import com.ss.android.ugc.aweme.ab.EnableFeedAdSlideExpOpt;
import com.ss.android.ugc.aweme.ab.FeedAdSlideExpOpt;
import com.ss.android.ugc.aweme.ad.ab.AdComponentFontScaleExp;
import com.ss.android.ugc.aweme.ad.base.component.AdBindDelay2SelectedAB;
import com.ss.android.ugc.aweme.ad.base.component.AdFirstFrameDelayAB;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2FirstFrame;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2FirstFrameNew;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2FirstFramePythiaOpt;
import com.ss.android.ugc.aweme.ad.base.log.EnableAdALogQueueOpt;
import com.ss.android.ugc.aweme.ad.base.settings.CoroutineComponentOptAB;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.PendantBugfixAB;
import com.ss.android.ugc.aweme.commercialize.ab.AdViewPreloadMonitorSample;
import com.ss.android.ugc.aweme.commercialize.ab.EnableAdViewTagServiceOpt;
import com.ss.android.ugc.aweme.commercialize.ab.EnableAwesomeSplashAdCacheAB;
import com.ss.android.ugc.aweme.commercialize.ab.V1CardFormToLokiExp;
import com.ss.android.ugc.aweme.commercialize.experiment.AsyncLokiComponentExp;
import com.ss.android.ugc.aweme.commercialize.feed.FeedTypeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.LokiControllersRegister;
import com.ss.android.ugc.aweme.commercialize.feed.mask.DisableAdLayoutHideInNoneAd;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.ComponentShowSecondsAB;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.OpenAdQuickSlideAbModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.preload.EnableDownloadHandlerPreloadAB;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.EnableAdViewsPreloadABV2;
import com.ss.android.ugc.aweme.experiment.EnableFeedAdComponentDataPreloadV2;
import com.ss.android.ugc.aweme.experiment.FeedAdComponentPreloadVersion;
import com.ss.android.ugc.aweme.experiment.KeepPreloadViewOnUnbindAB;
import com.ss.android.ugc.aweme.feed.experiment.FpsMonitorManagerConfigExp;
import com.ss.android.ugc.aweme.feed.experiment.LokiIncrementRenderConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAdHybridDataPreloadServiceImpl implements IFeedAdHybridDataPreloadService {
    public static volatile FeedAdHybridDataPreloadServiceImpl LJIIIZ;
    public final Map<Aweme, Bundle> LIZ = new LinkedHashMap();
    public final Map<Aweme, Bundle> LIZIZ = new LinkedHashMap();
    public final Map<Aweme, Bundle> LIZJ = new LinkedHashMap();
    public final Map<Aweme, InterfaceC2401131IsO> LIZLLL = new LinkedHashMap();
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final Map<String, String> LJFF = new LinkedHashMap();
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(426));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(427));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(718));

    public static FeedAdHybridDataPreloadServiceImpl LJIILJJIL() {
        if (LJIIIZ == null) {
            synchronized (FeedAdHybridDataPreloadServiceImpl.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new FeedAdHybridDataPreloadServiceImpl();
                }
            }
        }
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final Map<String, String> LJII() {
        return this.LJFF;
    }

    public final boolean LJIILL() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final String getRegion() {
        String strLIZIZ = RegionHelper.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getRegion(...)");
        return strLIZIZ;
    }

    public static IFeedAdHybridDataPreloadService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdHybridDataPreloadService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdHybridDataPreloadService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void release() {
        ((LinkedHashMap) this.LIZ).clear();
        ((LinkedHashMap) this.LIZIZ).clear();
        ((LinkedHashMap) this.LIZJ).clear();
        ((LinkedHashMap) this.LIZLLL).clear();
        ((LinkedHashMap) this.LJFF).clear();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final Bundle LIZIZ(Aweme aweme) {
        if (LJIILL() && aweme != null) {
            return this.LIZJ.remove(aweme);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LIZJ(Aweme aweme) {
        CardStruct defaultCardInfo;
        String cardUrl;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (defaultCardInfo = awemeRawAdLIZIZ.getDefaultCardInfo()) != null && (cardUrl = defaultCardInfo.getCardUrl()) != null) {
            AdContainerServiceProvider.LIZ().LJIIJ(cardUrl);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final Bundle LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILL()) {
            return this.LIZ.remove(aweme);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final Object LJIIJJI(Aweme aweme) {
        if (((Boolean) this.LJII.getValue()).booleanValue() && aweme != null) {
            return ((LinkedHashMap) this.LIZLLL).get(aweme);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final Bundle LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILL()) {
            return this.LIZIZ.remove(aweme);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LJFF(Aweme aweme) {
        if (((Boolean) this.LJII.getValue()).booleanValue() && aweme != null) {
            InterfaceC2401131IsO interfaceC2401131IsOValueOf = FeedTypeServiceImpl.createIFeedTypeServicebyMonsterPlugin(false).valueOf(aweme);
            Map<Aweme, InterfaceC2401131IsO> map = this.LIZLLL;
            Intrinsics.checkNotNull(interfaceC2401131IsOValueOf);
            map.put(aweme, interfaceC2401131IsOValueOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LJIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILL() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && C1567550qmk.LIZIZ(awemeRawAdLIZIZ)) {
            AdLynxCardManager.LIZ.getClass();
            Bundle bundleLIZ = AdLynxCardManager.LIZ(aweme);
            if (!bundleLIZ.isEmpty()) {
                this.LIZ.put(aweme, bundleLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C929200aB9 c929200aB9 = new C929200aB9(aweme);
        Set<InterfaceC944310aZW> setKeySet = CommercializeGlueService.LJJIFFI().LJIL().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (InterfaceC944310aZW interfaceC944310aZW : setKeySet) {
            if (((Boolean) this.LJIIIIZZ.getValue()).booleanValue()) {
                try {
                    this.LJ.set(interfaceC944310aZW.shouldLoad(c929200aB9));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lyn19.fee334", "inadfecom26reg", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LIZ(Context context, Aweme aweme) {
        Bundle bundleLJIJI;
        if (LJIILL() && aweme != null && (bundleLJIJI = C196Y.LIZIZ.LJIJI(context, aweme, true)) != null) {
            this.LIZJ.put(aweme, bundleLJIJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LJ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILL() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && C1567550qmk.LIZIZ(awemeRawAdLIZIZ)) {
            AdLynxCardManager.LIZ.getClass();
            IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
            String webUrl = null;
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                webUrl = awemeRawAdLIZIZ2.getWebUrl();
            }
            Bundle bundleLJIIIIZZ = iAdContainerServiceLIZ.LJIIIIZZ(context, aweme, webUrl);
            if (!bundleLJIIIIZZ.isEmpty()) {
                this.LIZIZ.put(aweme, bundleLJIIIIZZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LJIIIIZZ(Context context, Aweme aweme) {
        if (((Number) EnableDownloadHandlerPreloadAB.LIZ.getValue()).intValue() == 1 && context != null && aweme != null && AwemeRawAdExtensions.LJII(aweme)) {
            if ((C193E.LIZIZ(aweme) || AwemeRawAdExtensions.LJIILLIIL(aweme)) && !CommonAdDataBaseUtils.LJLIIIL(aweme)) {
                AdDownloadModel adDownloadModel = null;
                if (1 != 0) {
                    AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(context, AwemeRawAdExtensions.LIZIZ(aweme));
                    if (adDownloadModelCreateDownloadModel != null) {
                        adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_button");
                        adDownloadModel = adDownloadModelCreateDownloadModel;
                    }
                    int iHashCode = hashCode();
                    ITTDownloader downloader = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader();
                    downloader.bind(context, iHashCode, new AbsDownloadStatusChangeListener(), adDownloadModel);
                    downloader.unbind(CommonAdDataBaseUtils.LJIILIIL(aweme), iHashCode);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdHybridDataPreloadService
    public final void LJIIIZ(Context context, Aweme aweme) {
        if (((Number) EnableFeedAdComponentDataPreloadV2.LIZ.getValue()).intValue() == 1) {
            ((Boolean) AdSelectDelay2FirstFrame.LIZ.getValue()).booleanValue();
            ((Number) EnableAdViewsPreloadABV2.LIZ.getValue()).intValue();
            PendantBugfixAB.LIZ();
            ((Number) DisableAdLayoutHideInNoneAd.LIZ.getValue()).intValue();
            if (aweme != null) {
                ComponentShowSecondsAB.LIZ(aweme);
            }
            AdBindDelay2SelectedAB.LIZIZ.getValue();
            AdFirstFrameDelayAB.LIZ();
            if (CoroutineComponentOptAB.LIZIZ()) {
                CoroutineComponentOptAB.LIZJ().LJIIIIZZ();
            }
            LokiIncrementRenderConfig.LIZIZ.getValue();
            AdSelectDelay2FirstFrameNew.LIZIZ.getValue();
            AdSelectDelay2FirstFramePythiaOpt.LIZIZ.getValue();
            EnableAwesomeSplashAdCacheAB.LIZ();
            C20016913Do.LIZ.getClass();
            if (!C20016913Do.LIZIZ) {
                C20016913Do.LIZIZ = true;
                Task.callInBackground(CallableC20016713Dm.a);
            }
            ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) LokiControllersRegister.LIZ.getValue();
            if (concurrentHashSet != null) {
                String.valueOf(concurrentHashSet.size());
            }
            String.valueOf(((HashMap) C1551980qNd.LIZ(null)).size());
        }
        Lazy lazy = FeedAdComponentPreloadVersion.LIZ;
        if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
            ((Number) AdComponentFontScaleExp.LIZ.getValue()).floatValue();
            AdViewPreloadMonitorSample.LIZ();
            C191S.LJFF(aweme);
            if (OpenAdQuickSlideAbModel.LIZIZ.getValue() == null) {
                C13DP c13dp = OpenAdQuickSlideAbModel.LIZ;
            }
            if (context != null) {
                C1542080q7f.LIZLLL(context);
            }
        }
        if ((((Number) lazy.getValue()).intValue() & 2) == 2) {
            ((Boolean) EnableFeedAdSlideExpOpt.LIZ.getValue()).booleanValue();
            ((Boolean) EnableAdViewTagServiceOpt.LIZ.getValue()).booleanValue();
            V1CardFormToLokiExp.LIZIZ();
            ((Boolean) AsyncLokiComponentExp.LIZ.getValue()).booleanValue();
            ((Boolean) KeepPreloadViewOnUnbindAB.LIZ.getValue()).booleanValue();
            EnableAdALogQueueOpt.LIZ();
            AdSlideDegreeOpt.LIZIZ.getValue();
            ((C2287141EXl) FeedAdSlideExpOpt.LIZIZ.getValue()).LIZJ();
            FpsMonitorManagerConfigExp.LIZIZ.getValue();
            C951380akv.LIZIZ();
        }
    }
}
