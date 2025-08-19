package com.ss.android.ugc.aweme.video.simkit;

import X.C0IMW;
import X.C1024170ceK;
import X.C1024250ceS;
import X.C1093580eSH;
import X.C13NR;
import X.C13NV;
import X.C13NX;
import X.C13NY;
import X.C13NZ;
import X.C13O7;
import X.C13O8;
import X.C13OA;
import X.C20040813Mt;
import X.C20041013Mv;
import X.C20041913Ne;
import X.C20044613Of;
import X.C20048013Pn;
import X.C20048113Po;
import X.C20048313Pq;
import X.C20048513Ps;
import X.C20049013Px;
import X.InterfaceC20040613Mr;
import X.InterfaceC20041313My;
import X.InterfaceC20042113Ng;
import Y.AObjectS44S0000000_40;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.ab.abs.SuperResolutionStrategyExperimentV2;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.simkit.impl.sharpen.SharpenStrategy;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.experiment.PlayerBmfSrExp;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import com.ss.android.ugc.aweme.video.simcommon.bitrate.AdBitrateSetStrategy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class SimKitCommonConfig implements ICommonConfig {
    public static boolean isFirstGetHooks = true;
    public final C0IMW superResolutionMonitor = new C0IMW();

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public C13O7 getAutoBitrateSetStrategy() {
        return new C13O7() { // from class: X.13Q5
            public static final List<C13O7> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C13O7[]{new C13O7() { // from class: X.13Q9
            }, AdBitrateSetStrategy.LIZ, new C13O7() { // from class: X.13QA
            }});
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public C13O8 getCommonParamsProcessor() {
        return C20048013Pn.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public InterfaceC20041313My getForceSuperResolutionListener() {
        return C20048113Po.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public InterfaceC20040613Mr getSuperResolutionStrategy() {
        return C20040813Mt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public RateSettingsResponse getRateSettingsResponse() {
        return VideoBitRateABManager.f.a;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public C20041013Mv getSuperResolutionStrategyConfigV2() {
        return SuperResolutionStrategyExperimentV2.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public InterfaceC20042113Ng getVideoUrlHookHook() {
        return new InterfaceC20042113Ng() { // from class: X.13Nc
            @Override // X.InterfaceC20042113Ng
            public final String LIZ(SimVideoUrlModel simVideoUrlModel) {
                if (CacheHelper.LIZ) {
                    String strLIZ = CacheHelper.LIZ(simVideoUrlModel.getSourceId());
                    if (CacheHelper.LIZIZ(strLIZ)) {
                        return strLIZ;
                    }
                    return null;
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public int getBitrateBusinessType() {
        return ABManager.getInstance().getIntValue(true, "bitrate_modularization_experiment", 31744, 0);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public double getBitrateSwitchThreshold() {
        return ABManager.getInstance().getDoubleValue(true, "bitrate_switch_threshold", 31744, 0.75d);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public RateSettingsResponse getDefaultRateSettingsResponse() {
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        if (videoBitRateABManager.b == null) {
            videoBitRateABManager.LIZJ();
        }
        return videoBitRateABManager.b;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public C13NR getSharpenStrategy() {
        return SharpenStrategy.LJIIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public double getSpeedInBitPerSec() {
        return C20049013Px.LJ().getSpeed();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public Boolean isFirstColdBoot() {
        boolean z;
        if (SuperResolutionStrategyExperimentV2.LJ == SuperResolutionStrategyExperimentV2.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public boolean isUseLastNetworkSpeed() {
        return ABManager.getInstance().getBooleanValue(true, "is_record_last_network_speed_enabled", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public int getDefaultCDNTimeoutTime() {
        return (int) ABManager.getInstance().getLongValue(true, "cdn_url_timeout_time", 31744, 3600000L);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public int getLastNetworkSpeed() {
        return SharePrefCache.inst().getLastUsableNetworkSpeed().getCache().intValue();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public int getPreloaderType() {
        if (ABManager.getInstance().getIntValue(true, "preloader_type", 31744, 2) != 0) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public float getSrTimeParam() {
        int intValue = ABManager.getInstance().getIntValue(true, "player_super_resolution_algorithm_type", 31744, 1);
        Lazy lazy = PlayerBmfSrExp.LIZ;
        if (PlayerBmfSrExp.LJ()) {
            intValue = ABManager.getInstance().getIntValue(true, "player_super_resolution_bmf_type", 31744, 17);
        }
        C0IMW c0imw = this.superResolutionMonitor;
        c0imw.LIZ = intValue;
        c0imw.LJ = PlayerSettingCenter.INSTANCE.getBmfSrScaleType();
        return this.superResolutionMonitor.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public List<VideoUrlHook> getVideoUrlHooks() {
        VideoUrlHook videoUrlHookPreCacheVideoHook;
        ArrayList arrayList = new ArrayList();
        if (PlayerSettingCenter.getUrlProtocolHook().booleanValue()) {
            arrayList.add(C13NZ.a);
        }
        arrayList.add(new C20048313Pq());
        arrayList.add(new C20048513Ps());
        C1024170ceK.LIZ.getClass();
        Collection<C1024250ceS> collectionValues = C1024170ceK.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        arrayList.addAll(collectionValues);
        arrayList.add(C13NV.a);
        if (PlayerSettingCenter.isEnableMdlCacheHookOpt()) {
            arrayList.add(MdlCacheHook.a);
        }
        Hive.INSTANCE.getClass();
        ITeenHomepageService iTeenHomepageService = (ITeenHomepageService) Hive.LIZIZ(ITeenHomepageService.class);
        if (iTeenHomepageService != null && (videoUrlHookPreCacheVideoHook = iTeenHomepageService.preCacheVideoHook()) != null) {
            arrayList.add(videoUrlHookPreCacheVideoHook);
        }
        if (PlayerSettingCenter.getDefaultVideoUrlHooksOpt().booleanValue()) {
            arrayList.add(C13NY.a);
            arrayList.add(C20044613Of.a);
        }
        arrayList.add(new C20041913Ne());
        isFirstGetHooks = false;
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public void setInitialSpeed(double d) {
        C20049013Px.LJ().LIZIZ(d);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public boolean enableSurfaceView(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ((!EnableSurfaceViewExp.LIZ(str) && !EnableOneSurfaceViewPhase1PagesExp.LIZ(str)) || !VideoSurfaceHolderImpl.LJIILIIL()) {
            return false;
        }
        return true;
    }

    private boolean isMyAweme(Aweme aweme) {
        try {
            String authorUid = aweme.getAuthorUid();
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (TextUtils.equals(authorUid, curUserId)) {
                if (!TextUtils.isEmpty(curUserId)) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim2.sim49", "ismyaw", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public boolean onPreGetProperBitrate(SimVideoUrlModel simVideoUrlModel) {
        if (!TextUtils.isEmpty(SplashAdServices.getSplashAdService().getPreloadManager().LJFF(Boolean.valueOf(!TextUtils.isEmpty(simVideoUrlModel.getaK())), simVideoUrlModel.getSourceId(), simVideoUrlModel.getUri(), simVideoUrlModel.getOriginUri()))) {
            return true;
        }
        return false;
    }

    private Aweme getAweme(SimVideoUrlModel simVideoUrlModel, C13OA c13oa) {
        IAwemeService iAwemeServiceLJIJI;
        Object obj = c13oa.LJFF;
        if ((obj instanceof Aweme) && PlayerSettingCenter.isGetAwemeOpt().booleanValue()) {
            return (Aweme) obj;
        }
        String sourceId = simVideoUrlModel.getSourceId();
        if (TextUtils.isEmpty(sourceId) || (iAwemeServiceLJIJI = AwemeService.LJIJI()) == null) {
            return null;
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(sourceId);
        if (awemeById == null && PlayerSettingCenter.isEnableFixLaunchCacheHookAwemeNull()) {
            return CacheHelper.LIZJ(sourceId);
        }
        return awemeById;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.ICommonConfig
    public List<VideoUrlHook> getVideoUrlHooks(SimVideoUrlModel simVideoUrlModel, C13OA c13oa) {
        List<VideoUrlHook> videoUrlHooks;
        boolean zBooleanValue = PlayerSettingCenter.isEnableHookInitOpt().booleanValue();
        if (!zBooleanValue) {
            videoUrlHooks = getVideoUrlHooks();
        } else {
            videoUrlHooks = null;
        }
        if (simVideoUrlModel == null) {
            if (videoUrlHooks == null) {
                return getVideoUrlHooks();
            }
            return videoUrlHooks;
        }
        Aweme aweme = getAweme(simVideoUrlModel, c13oa);
        if (aweme == null) {
            if (videoUrlHooks == null) {
                return getVideoUrlHooks();
            }
            return videoUrlHooks;
        }
        boolean zEquals = TextUtils.equals(simVideoUrlModel.getSubTag(), "homepage_hot");
        boolean zIsAd = aweme.isAd();
        boolean zIsMyAweme = isMyAweme(aweme);
        boolean z = true;
        if ((!simVideoUrlModel.isColdBoot() && !isFirstGetHooks) || !zBooleanValue) {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            if (PlayerSettingCenter.getUrlProtocolHook().booleanValue()) {
                arrayList.add(C13NZ.a);
            }
            if (PlayerSettingCenter.getEnableOutputCacheHookOpt().booleanValue()) {
                arrayList.add(new VideoUrlHook() { // from class: X.13NW
                    public static final LimitSizeLinkedHashMap<SimVideoUrlModel, Output> b = new LimitSizeLinkedHashMap<>(100);

                    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                    public final /* synthetic */ boolean LIZIZ() {
                        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
                    }

                    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                    public final String getName() {
                        return "OutputCacheHook";
                    }

                    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                    public final /* synthetic */ boolean hookBeforeSelect() {
                        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
                    }

                    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                    public final boolean isValid() {
                        Boolean enableOutputCacheHookOpt = PlayerSettingCenter.getEnableOutputCacheHookOpt();
                        Intrinsics.checkNotNullExpressionValue(enableOutputCacheHookOpt, "<get-enableOutputCacheHookOpt>(...)");
                        return enableOutputCacheHookOpt.booleanValue();
                    }

                    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                    public final Output process(VideoUrlHook.Chain chain) {
                        SimVideoUrlModel urlModel;
                        if (chain == null) {
                            return null;
                        }
                        Input input = chain.input();
                        if (input != null && (urlModel = input.getUrlModel()) != null) {
                            LimitSizeLinkedHashMap<SimVideoUrlModel, Output> limitSizeLinkedHashMap = b;
                            Output outputProceed = limitSizeLinkedHashMap.get(urlModel);
                            if (outputProceed == null) {
                                outputProceed = chain.proceed(input);
                                limitSizeLinkedHashMap.put(urlModel, outputProceed);
                            }
                            return outputProceed;
                        }
                        if (chain == null) {
                            return null;
                        }
                        return chain.proceed(input);
                    }
                });
            }
        }
        arrayList.add(new VideoUrlHook() { // from class: X.13Nb
            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final /* synthetic */ boolean LIZIZ() {
                return VideoUrlHook.CC.$default$isEnableOnRetry(this);
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final String getName() {
                return "LaunchCacheHook";
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final /* synthetic */ boolean hookBeforeSelect() {
                return VideoUrlHook.CC.$default$hookBeforeSelect(this);
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final boolean isValid() {
                Boolean enableLaunchCacheHookOpt = PlayerSettingCenter.getEnableLaunchCacheHookOpt();
                Intrinsics.checkNotNullExpressionValue(enableLaunchCacheHookOpt, "<get-enableLaunchCacheHookOpt>(...)");
                return enableLaunchCacheHookOpt.booleanValue();
            }

            @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
            public final Output process(VideoUrlHook.Chain chain) {
                String sourceId;
                Input input;
                SimVideoUrlModel urlModel;
                if (chain == null || (input = chain.input()) == null || (urlModel = input.getUrlModel()) == null || (sourceId = urlModel.getSourceId()) == null) {
                    sourceId = "";
                }
                Input input2 = null;
                if (CacheHelper.LIZ) {
                    String strLIZ = CacheHelper.LIZ(sourceId);
                    if (CacheHelper.LIZIZ(strLIZ)) {
                        if (chain != null) {
                            input2 = chain.input();
                        }
                        return new Output(strLIZ, this, input2);
                    }
                }
                if (chain == null) {
                    return null;
                }
                return chain.proceed(chain.input());
            }
        });
        if (!zBooleanValue) {
            arrayList.add(LaunchMdlCacheHook.a);
        } else {
            final AObjectS44S0000000_40 aObjectS44S0000000_40 = new AObjectS44S0000000_40(5);
            arrayList.add(new VideoUrlHook(aObjectS44S0000000_40) { // from class: X.13Nh
                public final boolean a;
                public final Function0<VideoUrlHook> b;
                public VideoUrlHook c;

                @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                public final boolean hookBeforeSelect() {
                    return this.a;
                }

                public final VideoUrlHook LIZ() {
                    VideoUrlHook videoUrlHook = this.c;
                    if (videoUrlHook == null) {
                        VideoUrlHook videoUrlHookInvoke = this.b.invoke();
                        this.c = videoUrlHookInvoke;
                        return videoUrlHookInvoke;
                    }
                    return videoUrlHook;
                }

                @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                public final boolean LIZIZ() {
                    return LIZ().LIZIZ();
                }

                @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                public final String getName() {
                    String name = LIZ().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return name;
                }

                @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                public final boolean isValid() {
                    return LIZ().isValid();
                }

                {
                    Intrinsics.checkNotNullParameter(aObjectS44S0000000_40, "hookInit");
                    this.a = true;
                    this.b = aObjectS44S0000000_40;
                }

                @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
                public final Output process(VideoUrlHook.Chain chain) {
                    Output outputProcess = LIZ().process(chain);
                    Intrinsics.checkNotNullExpressionValue(outputProcess, "process(...)");
                    return outputProcess;
                }
            });
        }
        if (zIsAd || !PlayerSettingCenter.getEnableAdCacheHookOpt().booleanValue()) {
            arrayList.add(new C20048313Pq());
        }
        if (PlayerSettingCenter.isEnableMdlCacheHookOpt()) {
            arrayList.add(MdlCacheHook.a);
        }
        if (!z) {
            if (zIsAd || zIsMyAweme || !PlayerSettingCenter.isPersonalVideoHookOpt().booleanValue()) {
                arrayList.add(new C20048513Ps());
            }
            if (!zEquals || !PlayerSettingCenter.isFamiliarVideoHookOpt().booleanValue()) {
                C1024170ceK.LIZ.getClass();
                Collection<C1024250ceS> collectionValues = C1024170ceK.LIZIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                arrayList.addAll(collectionValues);
            }
            if (C1093580eSH.LIZIZ.LIZIZ().LIZLLL(aweme, simVideoUrlModel.getSubTag())) {
                C1024170ceK.LIZ.getClass();
                Collection<C1024250ceS> collectionValues2 = C1024170ceK.LIZIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                arrayList.removeAll(collectionValues2);
            }
        }
        arrayList.add(C13NV.a);
        arrayList.add(C13NY.a);
        arrayList.add(C20044613Of.a);
        if (zIsMyAweme) {
            arrayList.add(C13NX.a);
        }
        arrayList.add(new C20041913Ne());
        isFirstGetHooks = false;
        return arrayList;
    }
}
