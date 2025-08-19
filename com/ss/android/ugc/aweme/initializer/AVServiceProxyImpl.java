package com.ss.android.ugc.aweme.initializer;

import X.C0QNW;
import X.C0RIK;
import X.C0S9E;
import X.C0SIU;
import X.C0TLO;
import X.C0U4O;
import X.C0U4V;
import X.C1008460cEz;
import X.C1279710jIU;
import X.C1339650krA;
import X.C1340590ksg;
import X.C1347210l3M;
import X.C19512111Fk;
import X.C1DR2;
import X.C20786516Fo;
import X.C20844016ah;
import X.C2227561C0h;
import X.C2317681Fh5;
import X.C2319361Fjn;
import X.C756100TeX;
import X.C756630TfO;
import X.InterfaceC2318091Fhk;
import X.InterfaceC2318101Fhl;
import X.InterfaceC23585095w;
import X.InterfaceC410930FxA;
import X.InterfaceC433220Gs1;
import X.InterfaceC497690JWy;
import X.InterfaceC497700JWz;
import X.InterfaceC524570Kay;
import X.InterfaceC527140Kf7;
import X.InterfaceC533430KpG;
import X.InterfaceC688470Qsk;
import X.InterfaceC693430R1u;
import X.InterfaceC694970R7s;
import X.InterfaceC695210R8q;
import X.InterfaceC699510RPe;
import X.InterfaceC699520RPf;
import X.InterfaceC702090RZc;
import X.InterfaceC702730Rae;
import X.InterfaceC751640TTr;
import X.InterfaceC758920Tj5;
import X.InterfaceC763110Tpq;
import X.InterfaceC765030Tsw;
import X.InterfaceC765040Tsx;
import X.InterfaceC765050Tsy;
import X.InterfaceC765180TtB;
import X.InterfaceC765190TtC;
import X.InterfaceC765220TtF;
import X.InterfaceC765230TtG;
import X.InterfaceC769990U2g;
import Y.ACListenerS65S0100000_28;
import Y.AContinuationS272S0000000_50;
import Y.AObjectS121S0000000_28;
import Y.AObjectS196S0200000_28;
import Y.AObserverS125S1100000_42;
import Y.AObserverS248S0100000_18;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.gson.JsonSyntaxException;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.challenge.api.IChallengeDetailService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.ui.dialog.NationalTaskDialog;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.service.CommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfig;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfigSetting;
import com.ss.android.ugc.aweme.familiar.experiment.FamiliarMomentAndroidSettings;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.RecommendAnchorViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.nationaltask.api.CommerceShoppingCartDetailApi;
import com.ss.android.ugc.aweme.nationaltask.api.NationalTaskApi;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.port.in.IABTestService;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.ILocationService;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.port.in.ISchedulerService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy;
import com.ss.android.ugc.aweme.services.appcontext.IAVAppContextManager;
import com.ss.android.ugc.aweme.services.boe.IBOEService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntrancePrivacyService;
import com.ss.android.ugc.aweme.setting.model.MigrateABTestModel;
import com.ss.android.ugc.aweme.settings.AnchorPermitListInImageSceneSettings;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVAweme;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.sticker.ChallengeModule;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropServiceImpl;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class AVServiceProxyImpl implements IAVServiceProxy {
    public static volatile AVServiceProxyImpl singletonServiceImplInstanceOfSPI;
    public IABTestService abTestService;
    public InterfaceC497690JWy accountService;
    public InterfaceC23585095w appUpdateService;
    public InterfaceC765180TtB applicationService;
    public IAVAppContextManager avAppContextManager;
    public C0TLO avConverter;
    public IBOEService boeService;
    public InterfaceC765190TtC bridgeService;
    public InterfaceC751640TTr businessGoodsService;
    public InterfaceC769990U2g challengeService;
    public InterfaceC693430R1u chooseFileService;
    public InterfaceC497700JWz commerceService;
    public InterfaceC533430KpG cookieService;
    public InterfaceC527140Kf7 decompressService;
    public C2317681Fh5 enterRecordService;
    public IHashTagService hashTagService;
    public InterfaceC688470Qsk liveService;
    public InterfaceC765030Tsw localHashTagService;
    public ILocationService locationService;
    public C0SIU mainAwemeService;
    public InterfaceC433220Gs1 miniAppService;
    public InterfaceC2318091Fhk momentPublishService;
    public C1DR2 musicService;
    public InterfaceC763110Tpq nationalTaskService;
    public InterfaceC2318101Fhl openSDKService;
    public InterfaceC702730Rae performanceService;
    public C0QNW pluginService;
    public IPoiService poiService;
    public IPublishService publishService;
    public ISchedulerService schedulerService;
    public InterfaceC765040Tsx settingService;
    public IMainComposerService shareDependService;
    public C0S9E sharePrefService;
    public IAVShootMobService shootMobService;
    public InterfaceC695210R8q smartHarService;
    public InterfaceC765230TtG springDowngradeService;
    public InterfaceC410930FxA stickerPropService;
    public InterfaceC699520RPf stickerToFeedService;
    public InterfaceC524570Kay storyPublishService;
    public InterfaceC758920Tj5 summonFriendService;
    public ISuperEntrancePrivacyService superEntrancePrivacyService;
    public InterfaceC765050Tsy toolsComponentService;
    public InterfaceC699510RPe uiService;
    public InterfaceC765220TtF wikiService;
    public InterfaceC694970R7s xrRtcSdkAbilityService;

    public static AVServiceProxyImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (AVServiceProxyImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new AVServiceProxyImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static /* synthetic */ boolean lambda$getSpringDowngradeService$0(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC702090RZc getChallengeService() {
        return getChallengeServiceInternal();
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC769990U2g getDmtChallengeService() {
        return getChallengeServiceInternal();
    }

    public static class AppUpdateServiceImpl implements InterfaceC23585095w {
        public final AppUpdateService LIZ = new AppUpdateService();

        /* renamed from: com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl$AppUpdateServiceImpl$2, reason: invalid class name */
        /* loaded from: classes12.dex */
        public class AnonymousClass2 extends BDNetworkTagContextProviderAdapter {
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }

        @Override // X.InterfaceC23585095w
        public final boolean checkForUpdate() {
            return this.LIZ.checkForUpdate(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl.AppUpdateServiceImpl.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }

    private InterfaceC769990U2g getChallengeServiceInternal() {
        if (this.challengeService == null) {
            this.challengeService = new InterfaceC769990U2g() { // from class: X.0U4Q
                @Override // X.InterfaceC769990U2g
                public final C0U36 LIZ(Fragment fragment) {
                    C0U4V c0u4v = C0U4V.LIZIZ;
                    c0u4v.LJFF();
                    C0U39 c0u39LIZ = c0u4v.LIZ(fragment);
                    c0u39LIZ.Qh().observe(fragment, new AObserverS248S0100000_18(fragment, 0));
                    return new C0U36(c0u39LIZ);
                }

                @Override // X.InterfaceC769990U2g
                public final InterfaceC770130U2u LIZIZ(final InterfaceC1333920khv interfaceC1333920khv) {
                    final C2244551CmQ<?, ?> c2244551CmQLIZIZ = C0U4V.LIZIZ.LIZIZ();
                    if (c2244551CmQLIZIZ == null) {
                        return new InterfaceC770130U2u() { // from class: X.0U4T
                            @Override // X.InterfaceC770130U2u
                            public final boolean LIZ(Object[] objArr) {
                                return false;
                            }
                        };
                    }
                    c2244551CmQLIZIZ.LJJ(new InterfaceC21612719bO() { // from class: X.0khu
                        @Override // X.InterfaceC21612719bO
                        public final void LLIIIILZ() {
                            interfaceC1333920khv.LLIIIILZ();
                        }

                        @Override // X.InterfaceC21612719bO
                        public final void Ab(Exception exc) {
                            interfaceC1333920khv.Ab(exc);
                        }

                        @Override // X.InterfaceC21612719bO
                        public final void jx(SearchSugChallengeList searchSugChallengeList) {
                            interfaceC1333920khv.Bb(C1333900kht.LIZ(searchSugChallengeList));
                        }
                    });
                    return new InterfaceC770130U2u() { // from class: X.0U4S
                        @Override // X.InterfaceC770130U2u
                        public final boolean LIZ(Object[] objArr) {
                            return c2244551CmQLIZIZ.sendRequest(objArr);
                        }
                    };
                }

                @Override // X.InterfaceC702090RZc
                public final AVChallenge LJ(String str) {
                    return new C1346830l2k().LIZ(IChallengeDetailService.CC.getInstance().LJIILL(str).getChallenge());
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0U4R] */
                @Override // X.InterfaceC702090RZc
                public final void LJFF(String str, final Consumer consumer) {
                    new ChallengeModule().LIZ(str, new ConsumerC() { // from class: X.0U4R
                        @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                        public final void accept(Object obj) {
                            Consumer consumer2 = consumer;
                            ChallengeDetail challengeDetail = (ChallengeDetail) obj;
                            if (challengeDetail != null && challengeDetail.getChallenge() != null) {
                                consumer2.accept(new C1346830l2k().LIZ(challengeDetail.getChallenge()));
                            }
                        }
                    });
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [X.0U37] */
                @Override // X.InterfaceC769990U2g
                public final C0U37 LIZLLL(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
                    final C0U39 c0u39LJ = C0U4V.LIZIZ.LJ(fragmentActivity);
                    c0u39LJ.Qh().observe(lifecycleOwner, new AObserverS248S0100000_18(fragmentActivity, 1));
                    return new InterfaceC770090U2q() { // from class: X.0U37
                        @Override // X.InterfaceC770090U2q
                        public final AVRecommendHashTagResponse Qh() {
                            return C770110U2s.LIZ(c0u39LJ.Qh().getValue());
                        }

                        @Override // X.InterfaceC770090U2q
                        public final void bb(C738400Sr5 c738400Sr5) {
                            c0u39LJ.bb(c738400Sr5);
                        }
                    };
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [X.0U38] */
                @Override // X.InterfaceC769990U2g
                public final C0U38 LIZJ(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, C770080U2p c770080U2p) {
                    final C0U39 c0u39LJ = C0U4V.LIZIZ.LJ(fragmentActivity);
                    c0u39LJ.Qh().observe(lifecycleOwner, new AObserverS248S0100000_18(c770080U2p, 2));
                    return new InterfaceC770090U2q() { // from class: X.0U38
                        @Override // X.InterfaceC770090U2q
                        public final AVRecommendHashTagResponse Qh() {
                            return C770110U2s.LIZ(c0u39LJ.Qh().getValue());
                        }

                        @Override // X.InterfaceC770090U2q
                        public final void bb(C738400Sr5 c738400Sr5) {
                            c0u39LJ.bb(c738400Sr5);
                        }
                    };
                }
            };
        }
        return this.challengeService;
    }

    public static /* synthetic */ boolean lambda$getBOEService$3() {
        return BoeUtils.inst().isEnableBoe();
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy, com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public IABTestService getABService() {
        if (this.abTestService == null) {
            this.abTestService = new IABTestService() { // from class: X.19XV
                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final void LIZLLL() {
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final boolean enableCommentStickerNative() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final boolean enableImageFilterAnchor() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final boolean LIZ() {
                    return FamiliarTabService.INSTANCE.cornerExtensionsService().LJ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final String LIZJ() {
                    FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                    if (familiarStoryConfig == null) {
                        return null;
                    }
                    return familiarStoryConfig.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final String LJFF() {
                    FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                    if (familiarStoryConfig == null) {
                        return null;
                    }
                    return familiarStoryConfig.LJFF();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final String LJI() {
                    FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                    if (familiarStoryConfig == null) {
                        return null;
                    }
                    return familiarStoryConfig.LIZLLL();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final int abCutsameNameText() {
                    return AvOutsideServiceImpl.LIZ().abTestService().abCutsameNameText();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final boolean abMvThemeRecordMode() {
                    return AvOutsideServiceImpl.LIZ().abTestService().abMvThemeRecordMode();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final boolean disableMsgPullFrame() {
                    return ((C1299090jnk) FamiliarMomentAndroidSettings.LIZ.getValue()).LIZ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final String getQuickShootTabName() {
                    FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                    if (familiarStoryConfig == null) {
                        return null;
                    }
                    return familiarStoryConfig.LIZJ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final long newDuetMaxDefaultDuration() {
                    return AvOutsideServiceImpl.LIZ().settingsService().maxDuetVideoTime();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final String LIZIZ() {
                    String strLIZIZ;
                    FamiliarStoryConfig familiarStoryConfig = FamiliarStoryConfigSetting.getFamiliarStoryConfig();
                    if (familiarStoryConfig == null || (strLIZIZ = familiarStoryConfig.LIZIZ()) == null || strLIZIZ.length() == 0) {
                        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1120ac);
                    }
                    return strLIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.port.in.IABTestService
                public final int LJ() {
                    MigrateABTestModel.LIZ().getClass();
                    return ABManager.getInstance().getIntValue(true, "ins_share_type", 31744, 0);
                }
            };
        }
        return this.abTestService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public IAVAppContextManager getAVAppContextManager() {
        if (this.avAppContextManager == null) {
            this.avAppContextManager = new IAVAppContextManager() { // from class: X.18Gc
                @Override // com.ss.android.ugc.aweme.services.appcontext.IAVAppContextManager
                public final int getAppId() {
                    return AppContextManager.INSTANCE.getAppId();
                }

                @Override // com.ss.android.ugc.aweme.services.appcontext.IAVAppContextManager
                public final long getUpdateVersionCode() {
                    return AppContextManager.INSTANCE.getUpdateVersionCode();
                }

                @Override // com.ss.android.ugc.aweme.services.appcontext.IAVAppContextManager
                public final long getVersionCode() {
                    return AppContextManager.INSTANCE.getVersionCode();
                }
            };
        }
        return this.avAppContextManager;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public C0TLO getAVConverter() {
        if (this.avConverter == null) {
            this.avConverter = new C0TLO() { // from class: X.1FhL
            };
        }
        return this.avConverter;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public C0QNW getAVPluginService() {
        if (this.pluginService == null) {
            this.pluginService = new C0QNW() { // from class: X.0QNV
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0QNW
                public final Intent LIZ() {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = null;
                    }
                    return (Intent) callScope.getCallResult().value;
                }
            };
        }
        return this.pluginService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC497690JWy getAccountService() {
        if (this.accountService == null) {
            this.accountService = new InterfaceC497690JWy() { // from class: X.0VWf
                public final ConcurrentHashMap<InterfaceC500130Jce, IAccountService.ILoginOrLogoutListener> LIZ = new ConcurrentHashMap<>();

                @Override // X.InterfaceC497690JWy
                public final int getAccountLogoutConstant() {
                    return 3;
                }

                @Override // X.InterfaceC497690JWy
                public final String getXTTToken() {
                    return TTTokenManager.LJFF();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isChildrenMode() {
                    return C10W6.LJIIIZ();
                }

                @Override // X.InterfaceC497690JWy
                public final void setAuthorzieBindResultNull() {
                    AccountProxyService.bindService().getClass();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean bindServiceIsisToutiaoBind() {
                    return ((C0VMG) AccountProxyService.bindService()).LJIIIIZZ();
                }

                @Override // X.InterfaceC497690JWy
                public final User getCurUser() {
                    return AccountProxyService.userService().getCurUser();
                }

                @Override // X.InterfaceC497690JWy
                public final String getCurrentSecUserID() {
                    return AccountProxyService.userService().getCurSecUserId();
                }

                @Override // X.InterfaceC497690JWy
                public final C0TIK getCurrentUser() {
                    return new C1918400zud(AccountProxyService.userService().getCurUser());
                }

                @Override // X.InterfaceC497690JWy
                public final String getCurrentUserID() {
                    return AccountProxyService.userService().getCurUserId();
                }

                @Override // X.InterfaceC497690JWy
                public final String getSDKVersion() {
                    return AccountProxyService.get().getSDKVersion();
                }

                @Override // X.InterfaceC497690JWy
                public final String getSessionKey() {
                    return AccountProxyService.userService().getSessionKey();
                }

                @Override // X.InterfaceC497690JWy
                public final String getUserTTToken() {
                    return AccountProxyService.get().getUserTTToken();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isBindToutiao() {
                    return ((C0VMG) AccountProxyService.bindService()).LJIIIIZZ();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isLogin() {
                    return AccountProxyService.userService().isLogin();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isNewUser() {
                    return AccountProxyService.userService().isNewUser();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isSecret() {
                    return AccountProxyService.userService().getCurUser().isSecret();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isTeenModeOn() {
                    return ComplianceServiceProvider.teenModeService().isTeenModeON();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean needBindPhone() {
                    return LegacyBindServiceImpl.LJIIJ().needBindMobile();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean shouldSyncToToutiao() {
                    return AccountProxyService.userService().shouldSyncToToutiao();
                }

                @Override // X.InterfaceC497690JWy
                public final void userServiceQueryUser() {
                    AccountProxyService.userService().queryUser("AVAccountServiceImpl_userServiceQueryUser");
                }

                @Override // X.InterfaceC497690JWy
                public final boolean canSetGeoFencing() {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null && curUser.isCanSetGeoFencing()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC497690JWy
                public final boolean getIsPublishSyncToToutiaoCache() {
                    return SharePrefCache.inst().isPublishSyncToToutiao().getCache().booleanValue();
                }

                @Override // X.InterfaceC497690JWy
                public final int getSyncTTCache() {
                    return SharePrefCache.inst().getSyncTT().getCache().intValue();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean getVideoSyncOpenSyncCache() {
                    return SharePrefCache.inst().setVideoSyncOpenSync().getCache().booleanValue();
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isEActivityUser() {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null && curUser.getVxeTag() > 0) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC497690JWy
                public final boolean isOverSeaUser() {
                    if (AccountProxyService.userService().getHMRegion().LIZ == 2) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC497690JWy
                public final void openSyncToutiaoSwitchNotToast(Context context) {
                    outOpenSyncToutiaoSwitchNotToast(context);
                }

                @Override // X.InterfaceC497690JWy
                public final void getCrossPlatformActivity(AppCompatActivity appCompatActivity) {
                    C799350VHe.LIZIZ(appCompatActivity, "https://m-doc.toutiao.com/article?Id=254&status_bar_height=44#tt_daymode=1&tt_font=s", false);
                }

                @Override // X.InterfaceC497690JWy
                public final void setIsOldUser(boolean z) {
                    AccountProxyService.userService().setIsOldUser(z);
                }

                @Override // X.InterfaceC497690JWy
                public final Intent getAuthorizeActivityStartIntent(AppCompatActivity appCompatActivity) {
                    return ((C0VMG) AccountProxyService.bindService()).LJI(appCompatActivity);
                }

                @Override // X.InterfaceC497690JWy
                public final void openSyncToutiaoSwitch(final AppCompatActivity appCompatActivity) {
                    C748060TFx c748060TFx = new C748060TFx("toutiao", true);
                    ((C0VMG) AccountProxyService.bindService()).LIZ(appCompatActivity, c748060TFx, new InterfaceC802200VSd() { // from class: X.0VT8
                        @Override // X.InterfaceC802200VSd
                        public final void onFailure(C802210VSe c802210VSe) {
                            DmtToast.makeNegativeToast(appCompatActivity, R.string.__res_0x7f1106fa).show();
                            IExternalService.Companion.getOrDefault().publishService();
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_sync_cancel", new HashMap(), "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl", "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl$3", "onFailure", "(Lcom/ss/android/ugc/aweme/account/bean/AppBindResult;)V", "0");
                        }

                        @Override // X.InterfaceC802200VSd
                        public final void onSuccess(C802210VSe c802210VSe) {
                            DmtToast.makePositiveToast(appCompatActivity, R.string.__res_0x7f1106fb).show();
                            IExternalService.Companion.getOrDefault().publishService();
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_sync_confirm", new HashMap(), "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl", "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl$3", "onSuccess", "(Lcom/ss/android/ugc/aweme/account/bean/AppBindResult;)V", "0");
                        }
                    });
                }

                @Override // X.InterfaceC497690JWy
                public final void registerLoginOrLogoutListener(final InterfaceC500130Jce interfaceC500130Jce) {
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = new IAccountService.ILoginOrLogoutListener() { // from class: X.0mIC
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final /* synthetic */ AccountListenerParam getListenerParam() {
                            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                        }

                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final String getListenerTag() {
                            return "AVAccountServiceImpl";
                        }

                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                        public final void onAccountResult(int i, boolean z, int i2, User user) {
                            if (user != null) {
                                ShareDependService.LIZ.getClass();
                                C1081320e8V.LIZ().LJJJZ(user);
                            }
                            interfaceC500130Jce.LIZ(i, z, i2);
                        }
                    };
                    this.LIZ.put(interfaceC500130Jce, iLoginOrLogoutListener);
                    iAccountServiceLIZLLL.addLoginOrLogoutListener(iLoginOrLogoutListener);
                }

                @Override // X.InterfaceC497690JWy
                public final void setIsPublishSyncToToutiaoCache(boolean z) {
                    SharePrefCache.inst().isPublishSyncToToutiao().LIZLLL(Boolean.valueOf(z), false);
                }

                @Override // X.InterfaceC497690JWy
                public final void setVideoSyncOpenSyncCache(boolean z) {
                    SharePrefCache.inst().setVideoSyncOpenSync().LIZLLL(Boolean.valueOf(z), false);
                }

                @Override // X.InterfaceC497690JWy
                public final void unregisterLoginOrLogoutListener(InterfaceC500130Jce interfaceC500130Jce) {
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    IAccountService.ILoginOrLogoutListener iLoginOrLogoutListener = this.LIZ.get(interfaceC500130Jce);
                    if (iLoginOrLogoutListener != null) {
                        this.LIZ.remove(interfaceC500130Jce);
                        iAccountServiceLIZLLL.removeLoginOrLogoutListener(iLoginOrLogoutListener);
                    }
                }

                @Override // X.InterfaceC497690JWy
                public final void updateCurHideSearch(boolean z) {
                    User curUser = AccountProxyService.userService().getCurUser();
                    curUser.setHideSearch(z);
                    AccountProxyService.userService().updateCurUser(curUser, "AVAccountServiceImpl_updateCurHideSearch");
                }

                @Override // X.InterfaceC497690JWy
                public final void outOpenSyncToutiaoSwitchNotToast(Context context) {
                    Activity activity = (Activity) context;
                    if (SharePrefCache.inst().getSyncTT().getCache().intValue() == 1) {
                        return;
                    }
                    C748060TFx c748060TFx = new C748060TFx("toutiao", true);
                    ((C0VMG) AccountProxyService.bindService()).LIZ(activity, c748060TFx, new InterfaceC802200VSd() { // from class: X.0VT9
                        @Override // X.InterfaceC802200VSd
                        public final void onFailure(C802210VSe c802210VSe) {
                            IExternalService.Companion.getOrDefault().publishService();
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_sync_cancel", new HashMap(), "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl", "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl$4", "onFailure", "(Lcom/ss/android/ugc/aweme/account/bean/AppBindResult;)V", "0");
                        }

                        @Override // X.InterfaceC802200VSd
                        public final void onSuccess(C802210VSe c802210VSe) {
                            IExternalService.Companion.getOrDefault().publishService();
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_sync_cancel", new HashMap(), "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl", "com.ss.android.ugc.aweme.initializer.AVAccountServiceImpl$4", "onSuccess", "(Lcom/ss/android/ugc/aweme/account/bean/AppBindResult;)V", "0");
                        }
                    });
                }

                @Override // X.InterfaceC497690JWy
                public final void getOriginalStandardActivity(AppCompatActivity appCompatActivity, String str) {
                    if (!C1020003s3.LIZIZ(str)) {
                        C799350VHe.LIZIZ(appCompatActivity, str, false);
                    }
                }

                @Override // X.InterfaceC497690JWy
                public final C0TIK queryUser(String str, String str2) {
                    User userQueryUser;
                    if (C164000dH.LIZ) {
                        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                        userQueryUser = c19512111Fk.getProfileApi().queryUserWithScene(c19512111Fk.getProfileApi().LJII(str2, str));
                    } else {
                        C19512111Fk c19512111Fk2 = C19512111Fk.LIZIZ;
                        userQueryUser = c19512111Fk2.getProfileApi().queryUser(c19512111Fk2.getProfileApi().LJ(str2, str));
                    }
                    return new C1918400zud(userQueryUser);
                }

                @Override // X.InterfaceC497690JWy
                public final void bindMobile(Activity activity, String str, Bundle bundle, C0JXP c0jxp) {
                    ((C0VMG) AccountProxyService.bindService()).LIZIZ(activity, str, bundle, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VWh
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i, int i2, Object obj) {
                        }
                    });
                }

                @Override // X.InterfaceC497690JWy
                public final void login(Context context, String str, String str2, Bundle bundle, final InterfaceC497820JXl interfaceC497820JXl) {
                    AccountProxyService.showLogin(context, str, str2, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0JXm
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            InterfaceC497820JXl interfaceC497820JXl2 = interfaceC497820JXl;
                            if (interfaceC497820JXl2 != null) {
                                interfaceC497820JXl2.onSuccess();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultCancelled(Bundle bundle2) {
                            InterfaceC497820JXl interfaceC497820JXl2 = interfaceC497820JXl;
                            if (interfaceC497820JXl2 != null) {
                                interfaceC497820JXl2.onCancel();
                            }
                        }
                    });
                }
            };
        }
        return this.accountService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC23585095w getAppUpdateService() {
        if (this.appUpdateService == null) {
            this.appUpdateService = new AppUpdateServiceImpl();
        }
        return this.appUpdateService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy, com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC765180TtB getApplicationService() {
        if (this.applicationService == null) {
            this.applicationService = new C20786516Fo();
        }
        return this.applicationService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public IBOEService getBOEService() {
        if (this.boeService == null) {
            this.boeService = new IBOEService() { // from class: X.1Fh1
                @Override // com.ss.android.ugc.aweme.services.boe.IBOEService
                public final boolean isBOEEnable() {
                    return AVServiceProxyImpl.lambda$getBOEService$3();
                }
            };
        }
        return this.boeService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy, com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC765190TtC getBridgeService() {
        if (this.bridgeService == null) {
            this.bridgeService = new C756630TfO();
        }
        return this.bridgeService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC751640TTr getBusinessGoodsService() {
        if (this.businessGoodsService == null) {
            this.businessGoodsService = new InterfaceC751640TTr() { // from class: X.1FhI
            };
        }
        return this.businessGoodsService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC693430R1u getChooseFileService() {
        if (this.chooseFileService == null) {
            this.chooseFileService = new InterfaceC693430R1u() { // from class: X.1FhJ
            };
        }
        return this.chooseFileService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC497700JWz getCommerceService() {
        if (this.commerceService == null) {
            this.commerceService = new InterfaceC497700JWz() { // from class: X.16Yw
                public final C20836816Yx LIZ = new C20836816Yx();

                @Override // X.InterfaceC497700JWz
                public final boolean isCommerceUser() {
                    CommerceMediaServiceImpl.LIZJ().isCommerceUser();
                    return false;
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [X.0l2t] */
                @Override // X.InterfaceC497700JWz
                public final InterfaceC1346980l2z legacyCommerceService() {
                    C20836816Yx c20836816Yx = this.LIZ;
                    if (c20836816Yx.LIZ == null) {
                        c20836816Yx.LIZ = new InterfaceC1346980l2z() { // from class: X.0l2t
                            @Override // X.InterfaceC1346980l2z
                            public final void LIZ(String str, final AObjectS121S0000000_28 onFail, AObjectS196S0200000_28 onSuccess) {
                                Intrinsics.checkNotNullParameter(onFail, "onFail");
                                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                                Futures.addCallback(NationalTaskApi.LIZ().getNationalTask(str), new FutureCallback<NationalTask>() { // from class: X.0l2b
                                    @Override // com.google.common.util.concurrent.FutureCallback
                                    public final void onFailure(Throwable t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        onFail.invoke(t2);
                                    }

                                    @Override // com.google.common.util.concurrent.FutureCallback
                                    public final void onSuccess(NationalTask nationalTask) {
                                        String str2;
                                        AVMusic aVMusic;
                                        NationalTask nationalTask2 = nationalTask;
                                        if (nationalTask2 != null) {
                                            C1346810l2i.LIZIZ(nationalTask2);
                                            C1346920l2t c1346920l2t = this.LIZ;
                                            AVNationalTask aVNationalTaskLIZIZ = C1346810l2i.LIZIZ(nationalTask2);
                                            c1346920l2t.getClass();
                                            if (aVNationalTaskLIZIZ != null) {
                                                String id = aVNationalTaskLIZIZ.getId();
                                                List<String> stickerIds = aVNationalTaskLIZIZ.getStickerIds();
                                                String str3 = null;
                                                if (stickerIds != null) {
                                                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
                                                } else {
                                                    str2 = null;
                                                }
                                                List<AVMusic> connectMusic = aVNationalTaskLIZIZ.getConnectMusic();
                                                if (connectMusic != null) {
                                                    aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
                                                } else {
                                                    aVMusic = null;
                                                }
                                                List<String> mvIds = aVNationalTaskLIZIZ.getMvIds();
                                                if (mvIds != null) {
                                                    str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
                                                }
                                                new C701360RWh(id, str2, null, aVMusic, str3, aVNationalTaskLIZIZ.getStickerText(), aVNationalTaskLIZIZ.getChallengeNames(), aVNationalTaskLIZIZ.getMentionedUsers(), aVNationalTaskLIZIZ.getOptionalMaterials());
                                            }
                                        }
                                    }
                                }, MainThreadExecutor.INSTANCE);
                            }
                        };
                    }
                    return c20836816Yx.LIZ;
                }

                @Override // X.InterfaceC497700JWz
                public final void removeStarAtlasInfo() {
                    if (CommercializeGlueService.LJJIFFI() != null) {
                        CommercializeGlueService.LJJIFFI().LJIJJLI();
                    }
                }

                @Override // X.InterfaceC497700JWz
                public final boolean shouldUseCommerceMusic() {
                    CommerceMediaServiceImpl.LIZJ().shouldUseCommerceMusic();
                    return false;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel getCommerceModelFromSchema(String str) {
                    return GameAnchorUtils.LIZJ(str);
                }

                @Override // X.InterfaceC497700JWz
                public final HashMap<String, String> getMissionParams(Intent intent) {
                    return getMissionParams(intent.getExtras());
                }

                @Override // X.InterfaceC497700JWz
                public final boolean isNotCommerceMusic(Music music) {
                    CommerceMediaServiceImpl.LIZJ().LIZ();
                    return false;
                }

                @Override // X.InterfaceC497700JWz
                public final boolean getShouldExcludeCustomStickerEntrance(CommerceModel commerceModel) {
                    if (commerceModel != null && commerceModel.getMission() != null) {
                        return commerceModel.getMission().getExcludeCustomStickerEntrance();
                    }
                    return false;
                }

                public static boolean LIZIZ(CommerceModel commerceModel) {
                    if (commerceModel != null && commerceModel.getAnchor() != null && commerceModel.getAnchor().getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
                        C20845416av c20845416av = C20845416av.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("anchor exist type is");
                        sb.append(commerceModel.getAnchor().getType());
                        ToolsLogUtil.i(c20845416av, StringBuilderCache.release(sb));
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC497700JWz
                public final HashMap<String, String> getMissionParams(Bundle bundle) {
                    HashMap<String, String> map = new HashMap<>();
                    if (bundle != null) {
                        String string = bundle.getString("mission_id");
                        String string2 = bundle.getString("mission_type");
                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                            map.put("mission_id", string);
                            map.put("mission_type", string2);
                        }
                    }
                    return map;
                }

                @Override // X.InterfaceC497700JWz
                public final boolean checkNotSupportCommerceDataForImage(CommerceModel commerceModel) {
                    if (commerceModel == null) {
                        return true;
                    }
                    if (commerceModel.getAnchor() != null && commerceModel.getAnchor().getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
                        AnchorPermitListInImageSceneSettings.LIZ.getClass();
                        if (!((List) AnchorPermitListInImageSceneSettings.LIZJ.getValue()).contains(Integer.valueOf(commerceModel.getAnchor().getType()))) {
                            return true;
                        }
                    }
                    if (!TextUtils.isEmpty(commerceModel.getTaskId())) {
                        return true;
                    }
                    return !TextUtils.isEmpty(commerceModel.getEnterpriseMarketingToolsData());
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
                @Override // X.InterfaceC497700JWz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean checkNoCommerceData(com.ss.ugc.aweme.commerce.CommerceModel r6) {
                    /*
                        r5 = this;
                        if (r6 == 0) goto L2e
                        com.ss.ugc.aweme.commerce.Anchor r0 = r6.getAnchor()
                        if (r0 == 0) goto L60
                        com.ss.ugc.aweme.commerce.Anchor r0 = r6.getAnchor()
                        int r1 = r0.getType()
                        com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.NO_TYPE
                        int r0 = r0.getTYPE()
                        if (r1 == r0) goto L60
                        java.util.ArrayList<java.lang.String> r0 = X.C01A0.LIZ
                        com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L30
                        java.lang.String r1 = "composer_anchor_quick_publish_allow_list"
                        java.lang.Class<java.util.ArrayList> r0 = java.util.ArrayList.class
                        java.util.ArrayList<java.lang.String> r2 = X.C01A0.LIZ     // Catch: java.lang.Throwable -> L30
                        java.lang.Object r0 = r3.getValueSafely(r1, r0, r2)     // Catch: java.lang.Throwable -> L30
                        java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L30
                        if (r0 == 0) goto L3e
                        r2 = r0
                        goto L3e
                    L2e:
                        r0 = 0
                        goto L5d
                    L30:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.set1.com234"
                        java.lang.String r2 = "g"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.util.ArrayList<java.lang.String> r2 = X.C01A0.LIZ
                    L3e:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = ""
                        r1.append(r0)
                        com.ss.ugc.aweme.commerce.Anchor r0 = r6.getAnchor()
                        int r0 = r0.getType()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        boolean r0 = r2.contains(r0)
                        if (r0 != 0) goto L60
                    L5c:
                        r0 = 1
                    L5d:
                        r0 = r0 ^ 1
                        return r0
                    L60:
                        com.ss.ugc.aweme.commerce.Mission r0 = r6.getMission()
                        if (r0 == 0) goto L75
                        com.ss.ugc.aweme.commerce.Mission r0 = r6.getMission()
                        java.lang.String r0 = r0.getId()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto L75
                        goto L5c
                    L75:
                        java.lang.String r0 = r6.getTaskId()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 == 0) goto L5c
                        java.lang.String r0 = r6.getOuterStarAtlas()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 == 0) goto L5c
                        java.lang.String r0 = r6.getEnterpriseMarketingToolsData()
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto L2e
                        goto L5c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20836716Yw.checkNoCommerceData(com.ss.ugc.aweme.commerce.CommerceModel):boolean");
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel microAppModelConvert2CommerceData(String str) throws JSONException {
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    try {
                        MicroAppModel microAppModel = (MicroAppModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str, MicroAppModel.class);
                        if (microAppModel != null) {
                            JSONObject jSONObject = new JSONObject();
                            String extra = microAppModel.getExtra();
                            if (extra != null) {
                                try {
                                    jSONObject = new JSONObject(extra);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs", "micappmodcon14com7d", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                            try {
                                jSONObject.put("mp_shoot_way", "open_sdk_client");
                                jSONObject.put("mp_bind_channel", "open_sdk_client");
                                microAppModel.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ini2.avs", "micappmodcon14com7d", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            String json = GsonUtil.toJson(microAppModel);
                            Anchor anchor = new Anchor();
                            CommerceModel commerceModel = new CommerceModel();
                            commerceModel.setAnchor(anchor);
                            anchor.setType(AnchorBusinessType.MICRO_APP.getTYPE());
                            anchor.setTitle(microAppModel.getAnchorTitle());
                            anchor.setContent(json);
                            anchor.setSource(4);
                            anchor.setFrom("outer_add");
                            return commerceModel;
                        }
                    } catch (JsonSyntaxException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ini2.avs", "micappmodcon14com7d", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                    return null;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel updateNationalTaskIdFromChallenge(CommerceModel commerceModel, String str) {
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel();
                    }
                    commerceModel.setTaskId(str);
                    commerceModel.setCommerceChallengeWithNationalTask(IExternalService.Companion.getOrDefault().legacyService().isFromCommerceChallengeWithNationalTask());
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel imageTemplateConvert2CommerceData(CommerceModel commerceModel, String str) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    if (TextUtils.isEmpty(str) || LIZIZ(commerceModel)) {
                        return commerceModel;
                    }
                    ToolsLogUtil.i(C20845416av.LIZIZ, "anchor imageTemplate is add");
                    try {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("image_template_id", str));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs", "imtemcon14com7d", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    LIZ(commerceModel, AnchorBusinessType.IMAGE_TEMPLATE.getTYPE(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel appendNationalTaskInfoForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask) {
                    if (aVNationalTask == null) {
                        return commerceModel;
                    }
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel();
                    }
                    if (commerceModel.getMission() == null) {
                        commerceModel.setMission(new Mission());
                    }
                    commerceModel.getMission().setId(aVNationalTask.getId());
                    commerceModel.getMission().setName(aVNationalTask.getMissionName());
                    commerceModel.getMission().setType("3");
                    TaskAnchorInfo anchor = aVNationalTask.getAnchor();
                    if (anchor != null) {
                        commerceModel.setAnchor(C1346890l2q.LIZ(anchor));
                    }
                    commerceModel.setStarAtlasExtra(aVNationalTask.getStarAtlasExtra());
                    commerceModel.setTaskId(aVNationalTask.getId());
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel infiniFilterConvert2CommerceData(CommerceModel commerceModel, List<Pair<String, String>> list) throws JSONException {
                    if (LIZIZ(commerceModel)) {
                        return commerceModel;
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    for (int i = 0; i < list.size(); i++) {
                        try {
                            Pair<String, String> pair = list.get(i);
                            String first = pair.getFirst();
                            String second = pair.getSecond();
                            if (!TextUtils.isEmpty(first)) {
                                jSONObject3.put(String.valueOf(i), first);
                                jSONObject4.put(String.valueOf(i), second);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs", "inf4filcon14com7d", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    jSONObject2.put(MiPushMessage.KEY_TITLE, jSONObject4);
                    jSONObject2.put("filter_id", jSONObject3);
                    jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObject2);
                    LIZ(commerceModel, AnchorBusinessType.IMAGE_FILTER.getTYPE(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel setCommerceDataSource(String str, int i) {
                    IExternalService iExternalService;
                    InterfaceC497700JWz interfaceC497700JWzCommerceService;
                    GameAnchorUtils.LIZ.getClass();
                    CommerceModel commerceModelBuildCommerceModel = null;
                    if (str != null && str.length() > 0 && (iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class)) != null && (interfaceC497700JWzCommerceService = iExternalService.commerceService()) != null) {
                        commerceModelBuildCommerceModel = interfaceC497700JWzCommerceService.buildCommerceModel(str, null);
                        Anchor anchor = commerceModelBuildCommerceModel.getAnchor();
                        if (anchor == null) {
                            anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                        }
                        commerceModelBuildCommerceModel.setAnchor(anchor);
                        Anchor anchor2 = commerceModelBuildCommerceModel.getAnchor();
                        Intrinsics.checkNotNull(anchor2);
                        anchor2.setSource(i);
                    }
                    return commerceModelBuildCommerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel imageFilterConvert2CommerceData(CommerceModel commerceModel, List<ImageEditBean> list) throws JSONException {
                    if (LIZIZ(commerceModel)) {
                        return commerceModel;
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    for (int i = 0; i < list.size(); i++) {
                        try {
                            String filterId = list.get(i).getFilterInfo().getFilterId();
                            String filterName = list.get(i).getFilterInfo().getFilterName();
                            if (!TextUtils.isEmpty(filterId)) {
                                jSONObject3.put(String.valueOf(i), filterId);
                                jSONObject4.put(String.valueOf(i), filterName);
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs", "imfilcon14com7d", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    jSONObject2.put(MiPushMessage.KEY_TITLE, jSONObject4);
                    jSONObject2.put("filter_id", jSONObject3);
                    jSONObject.put(MiPushMessage.KEY_CONTENT, jSONObject2);
                    LIZ(commerceModel, AnchorBusinessType.IMAGE_FILTER.getTYPE(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return commerceModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0057 A[PHI: r7
                  0x0057: PHI (r7v5 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String), (r7v6 java.lang.String) binds: [B:10:0x0032, B:12:0x003c, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:52:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:56:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // X.InterfaceC497700JWz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.ss.ugc.aweme.commerce.CommerceModel buildCommerceModel(java.lang.String r10, com.ss.ugc.aweme.live.LiveModel r11) {
                    /*
                        Method dump skipped, instructions count: 440
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20836716Yw.buildCommerceModel(java.lang.String, com.ss.ugc.aweme.live.LiveModel):com.ss.ugc.aweme.commerce.CommerceModel");
                }

                @Override // X.InterfaceC497700JWz
                public final boolean openAdOpenUrl(Context context, String str, boolean z) {
                    return AbstractC1566370qkq.LJIILLIIL(context, str, z, null);
                }

                public static void LIZ(CommerceModel commerceModel, int i, String str) {
                    Anchor anchor = new Anchor();
                    commerceModel.setAnchor(anchor);
                    anchor.setType(i);
                    anchor.setContent(str);
                    anchor.setSource(10);
                    anchor.setFrom("inner_auto_add");
                }

                @Override // X.InterfaceC497700JWz
                public final boolean openAdWebUrl(Context context, String str, String str2) {
                    IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                    C1554290qRM c1554290qRM = new C1554290qRM();
                    c1554290qRM.LIZ = context;
                    c1554290qRM.LJIIIZ = str;
                    c1554290qRM.LIZIZ = str2;
                    return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel updateExcludeCustomStickerEntrance(CommerceModel commerceModel, boolean z, AVNationalTask aVNationalTask) {
                    if (aVNationalTask.getTaskType() != null && aVNationalTask.getTaskType().intValue() == 5 && aVNationalTask.getStickerIds() != null && aVNationalTask.getStickerIds().size() > 0 && !TextUtils.isEmpty(aVNationalTask.getStickerIds().get(0))) {
                        if (commerceModel == null) {
                            commerceModel = new CommerceModel();
                        }
                        if (commerceModel.getMission() == null) {
                            commerceModel.setMission(new Mission());
                        }
                        commerceModel.getMission().setExcludeCustomStickerEntrance(z);
                    }
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel updateStarAtlasOuter(CommerceModel commerceModel, String str, HashMap<String, String> map) {
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel();
                    }
                    commerceModel.setOuterStarAtlas(str);
                    if (TextUtils.isEmpty(commerceModel.getStarAtlasExtra())) {
                        try {
                            commerceModel.setStarAtlasExtra(new JSONObject(str).optString("star_atlas_extra", ""));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ini2.avs", "usta11atlout1", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    if (map != null) {
                        String str2 = map.get("mission_id");
                        String str3 = map.get("mission_type");
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            if (commerceModel.getMission() == null) {
                                commerceModel.setMission(new Mission());
                            }
                            commerceModel.getMission().setId(str2);
                            commerceModel.getMission().setType(str3);
                        }
                    }
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final C0JXA createRecommendAnchorViewModel(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, String str, InterfaceC497740JXd interfaceC497740JXd) {
                    RecommendAnchorViewModel recommendAnchorViewModel = (RecommendAnchorViewModel) IExternalService.Companion.getOrDefault().singleCreationService().getViewModelProviderCompat(fragmentActivity).get(RecommendAnchorViewModel.class);
                    if (recommendAnchorViewModel.a == null) {
                        recommendAnchorViewModel.a = new MutableLiveData<>();
                    }
                    recommendAnchorViewModel.a.observe(lifecycleOwner, new AObserverS125S1100000_42(interfaceC497740JXd, str, 2));
                    return new C192339106k(recommendAnchorViewModel, str);
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel fillNationalTaskOrChallengeForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask, String str, TaskAnchorInfo taskAnchorInfo) {
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel();
                    }
                    if (aVNationalTask != null) {
                        if (commerceModel.getMission() == null) {
                            commerceModel.setMission(new Mission());
                        }
                        commerceModel.getMission().setId(aVNationalTask.getId());
                        commerceModel.getMission().setName(aVNationalTask.getMissionName());
                        commerceModel.getMission().setType(aVNationalTask.getMissionType());
                        if (TextUtils.isEmpty(commerceModel.getStarAtlasExtra()) && !TextUtils.isEmpty(aVNationalTask.getStarAtlasExtra())) {
                            commerceModel.setStarAtlasExtra(aVNationalTask.getStarAtlasExtra());
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        commerceModel.setTaskId(str);
                    }
                    Anchor anchorLIZ = C1346890l2q.LIZ(taskAnchorInfo);
                    if (taskAnchorInfo != null) {
                        commerceModel.setAnchor(anchorLIZ);
                    }
                    commerceModel.setCommerceChallengeWithNationalTask(IExternalService.Companion.getOrDefault().legacyService().isFromCommerceChallengeWithNationalTask());
                    return commerceModel;
                }

                @Override // X.InterfaceC497700JWz
                public final CommerceModel updateMissionInfo(CommerceModel commerceModel, String str, String str2, String str3, String str4) {
                    if (commerceModel == null) {
                        commerceModel = new CommerceModel();
                    }
                    if (commerceModel.getMission() == null) {
                        commerceModel.setMission(new Mission());
                    }
                    commerceModel.getMission().setId(str);
                    commerceModel.getMission().setName(str2);
                    commerceModel.getMission().setType(str3);
                    if (!TextUtils.isEmpty(str4) && TextUtils.isEmpty(commerceModel.getStarAtlasExtra())) {
                        commerceModel.setStarAtlasExtra(str4);
                    }
                    return commerceModel;
                }
            };
        }
        return this.commerceService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC533430KpG getCookieService() {
        if (this.cookieService == null) {
            this.cookieService = new InterfaceC533430KpG() { // from class: X.0KpF
            };
        }
        return this.cookieService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC527140Kf7 getDecompressService() {
        if (this.decompressService == null) {
            this.decompressService = new InterfaceC527140Kf7() { // from class: X.1FSH
            };
        }
        return this.decompressService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public IHashTagService getHashTagService() {
        if (this.hashTagService == null) {
            this.hashTagService = C2227561C0h.LIZIZ;
        }
        return this.hashTagService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC410930FxA getIStickerPropService() {
        if (this.stickerPropService == null) {
            this.stickerPropService = new StickerPropServiceImpl();
        }
        return this.stickerPropService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC688470Qsk getLiveService() {
        if (this.liveService == null) {
            this.liveService = new InterfaceC688470Qsk() { // from class: X.1FoQ
                public final Map<Class, Object> LIZ;
                public final Map<InterfaceC694550R6c, InterfaceC639540Ow1> LIZIZ;

                @Override // X.InterfaceC688470Qsk
                public final void LIZIZ() {
                    LiveOuterService.LLLLLLIL().LJJI().getClass();
                }

                @Override // X.InterfaceC688470Qsk
                public final InterfaceC694690R6q LJI() {
                    return LiveOuterService.LLLLLLIL().LLLF();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean hasPluginInstalled() {
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    return C2329561G0p.LIZ.hasPluginInstalled();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean supportLive() {
                    return LiveOuterService.LLLLLLIL().LJJI().LIZIZ();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean LIZ() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return false;
                    }
                    return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_preview_pre_create_info_api_enable", Boolean.FALSE)).booleanValue();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean LJFF() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return false;
                    }
                    return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_takepage_load_time_opt", Boolean.FALSE)).booleanValue();
                }

                @Override // X.InterfaceC688470Qsk
                public final Class<? extends FragmentActivity> LJIIIIZZ() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return null;
                    }
                    return LiveOuterService.LLLLLLIL().LLLFZ();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean LJIIIZ() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return false;
                    }
                    return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_guide_check_live_permission_enable", Boolean.FALSE)).booleanValue();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean LJIIJ() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return false;
                    }
                    return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE)).booleanValue();
                }

                @Override // X.InterfaceC688470Qsk
                public final Task<Boolean> LJIILIIL() {
                    LiveOuterService.LLLLLLIL().LJJI().getClass();
                    return C2322291FoW.LIZJ.getLivePodCastByTask().continueWithTask(new AContinuationS272S0000000_50(0), Task.UI_THREAD_EXECUTOR);
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean LJIILJJIL() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return false;
                    }
                    return ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_preview_fragment_recreate_enable", Boolean.TRUE)).booleanValue();
                }

                @Override // X.InterfaceC688470Qsk
                public final boolean disableLivePodcastApi() {
                    if (LiveOuterService.LLLLLLIL() == null) {
                        return true;
                    }
                    return LiveOuterService.LLLLLLIL().LJJI().LIZ();
                }

                {
                    HashMap map = new HashMap();
                    this.LIZ = map;
                    this.LIZIZ = new HashMap();
                    map.put(C0UE0.class, new C0UE0() { // from class: X.1FoO
                    });
                    map.put(C0UE1.class, new C0UE1() { // from class: X.1Fi0
                        {
                            new HashMap();
                        }
                    });
                }

                @Override // X.InterfaceC688470Qsk
                public final void LJII(boolean z) {
                    LiveOuterService.LLLLLLIL().LJJI().getClass();
                    C2322291FoW.LIZIZ = z;
                }

                @Override // X.InterfaceC688470Qsk
                public final void restoreVideoRecordActivity(Context context) {
                    if (LiveOuterService.LLLLLLIL() != null) {
                        LiveOuterService.LLLLLLIL().restoreVideoRecordActivity(context);
                    }
                }

                @Override // X.InterfaceC688470Qsk
                public final void LIZJ(boolean z) {
                    LiveOuterService.LLLLLLIL().LJJI().getClass();
                    EventBusWrapper.post(new C2322281FoV(z));
                }

                @Override // X.InterfaceC688470Qsk
                public final void LIZLLL(final InterfaceC2322251FoS interfaceC2322251FoS) {
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.1FoR
                        @Override // X.InterfaceC2270331Dmu
                        public final void onSuccess() {
                            interfaceC2322251FoS.LIZIZ();
                        }

                        @Override // X.InterfaceC2270331Dmu
                        public final void onFail(int i) {
                            interfaceC2322251FoS.LIZ();
                        }
                    }, null);
                }

                @Override // X.InterfaceC688470Qsk
                public final void LJIIJJI(final InterfaceC694550R6c interfaceC694550R6c) {
                    InterfaceC639540Ow1 interfaceC639540Ow1 = (InterfaceC639540Ow1) ((HashMap) this.LIZIZ).get(interfaceC694550R6c);
                    if (interfaceC639540Ow1 == null) {
                        Objects.requireNonNull(interfaceC694550R6c);
                        interfaceC639540Ow1 = new InterfaceC639540Ow1() { // from class: X.1FoT
                            @Override // X.InterfaceC639540Ow1
                            public final void LJZI() {
                                interfaceC694550R6c.LJZI();
                            }
                        };
                        ((HashMap) this.LIZIZ).put(interfaceC694550R6c, interfaceC639540Ow1);
                    }
                    if (LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().startLiveManager() != null) {
                        ((C639520Ovz) LiveOuterService.LLLLLLIL().startLiveManager()).LIZLLL(interfaceC639540Ow1);
                    }
                }

                @Override // X.InterfaceC688470Qsk
                public final void LJIIL(InterfaceC694550R6c interfaceC694550R6c) {
                    InterfaceC639540Ow1 interfaceC639540Ow1 = (InterfaceC639540Ow1) ((HashMap) this.LIZIZ).get(interfaceC694550R6c);
                    if (interfaceC639540Ow1 != null) {
                        ((HashMap) this.LIZIZ).remove(interfaceC694550R6c);
                        if (LiveOuterService.LLLLLLIL() != null && LiveOuterService.LLLLLLIL().startLiveManager() != null) {
                            ((C639520Ovz) LiveOuterService.LLLLLLIL().startLiveManager()).LJ(interfaceC639540Ow1);
                        }
                    }
                }

                @Override // X.InterfaceC688470Qsk
                public final void LJ(FilterBean filterBean, int i) {
                    EventBusWrapper.post(new Object() { // from class: X.1FoU
                    });
                }
            };
        }
        return this.liveService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy, com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public ILocationService getLocationService() {
        if (this.locationService == null) {
            this.locationService = new ILocationService() { // from class: X.1A0S
                @Override // com.ss.android.ugc.aweme.port.in.ILocationService, X.C1A0W
                public final boolean checkLocationPermission() {
                    return SimpleLocationHelper.isLocationPermissionsGranted();
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final boolean checkLocationSystemPermission() {
                    return SimpleLocationHelper.isLocationServiceEnabled();
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final String getCurrentCityCode() {
                    return C1006140cBF.LIZJ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final String getRegion() {
                    int i = C11J7.LIZ;
                    if (i <= 0) {
                        String strLIZIZ = RegionHelper.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getRegion(...)");
                        return strLIZIZ;
                    }
                    if (System.currentTimeMillis() - C11J7.LIZIZ > i) {
                        String strLIZIZ2 = RegionHelper.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        if (!C01A5.LIZIZ) {
                            return strLIZIZ2;
                        }
                        C11J7.LIZIZ = System.currentTimeMillis();
                        C11J7.LIZJ = strLIZIZ2;
                        return strLIZIZ2;
                    }
                    return C11J7.LIZJ;
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final void tryRefreshLocation(Cert cert) {
                    SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(cert, new LocationCallback() { // from class: X.0KOr
                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationError(LocationException locationException) {
                        }

                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationSuccess(LocationResult locationResult) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_user_location", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl", "com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl$LocationServiceImpl$1", "onLocationSuccess", "(Lcom/ss/android/ugc/aweme/location/LocationResult;)V", "0");
                        }
                    });
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final String getLocationString(Cert cert) {
                    String[] strArrLIZ = C160L.LIZ(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(cert));
                    if (strArrLIZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strArrLIZ[1]);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(strArrLIZ[0]);
                        return StringBuilderCache.release(sb);
                    }
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final AVLocationBundle getLocation(Context context, Cert cert) {
                    return C1A0P.LIZ(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(cert));
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final void getLocationAsynchronously(Context context, final C1A0U c1a0u, Cert cert) {
                    if (context == null) {
                        return;
                    }
                    SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(cert, new LocationCallback() { // from class: X.1A0T
                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationError(LocationException locationException) {
                            C1A0U c1a0u2 = c1a0u;
                            if (c1a0u2 != null) {
                                c1a0u2.LIZIZ();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.location.LocationCallback
                        public final void onLocationSuccess(LocationResult locationResult) {
                            if (locationResult != null && locationResult.isValid()) {
                                C1A0U c1a0u2 = c1a0u;
                                if (c1a0u2 != null) {
                                    c1a0u2.LIZ(C1A0P.LIZ(locationResult));
                                    return;
                                }
                                return;
                            }
                            C1A0U c1a0u3 = c1a0u;
                            if (c1a0u3 == null) {
                                return;
                            }
                            c1a0u3.LIZIZ();
                        }
                    });
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final void requestLocationPermission(Context context, final C1A0X c1a0x, Cert cert) {
                    if (!SimpleLocationHelper.isLocationPermissionsGranted()) {
                        SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) context, cert, new C0L2B() { // from class: X.1A0V
                            @Override // X.C0L2B
                            public final void onPermissionDenied() {
                                C1A0X c1a0x2 = c1a0x;
                                if (c1a0x2 != null) {
                                    c1a0x2.LIZ();
                                }
                            }

                            @Override // X.C0L2B
                            public final void onPermissionGranted() {
                                C1A0X c1a0x2 = c1a0x;
                                if (c1a0x2 != null) {
                                    c1a0x2.LIZIZ();
                                }
                            }
                        });
                    } else {
                        if (c1a0x == null) {
                            return;
                        }
                        c1a0x.LIZIZ();
                    }
                }

                @Override // com.ss.android.ugc.aweme.port.in.ILocationService
                public final void reverseLocationToPoiInfo(double d, double d2, Cert cert, C1A0Q c1a0q) {
                    SimpleLocationHelper.Companion.getINSTANCE().getGeoLatLng(d, d2, 1, new C1A0K(c1a0q), cert);
                }
            };
        }
        return this.locationService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public C0SIU getMainAwemeService() {
        if (this.mainAwemeService == null) {
            this.mainAwemeService = new C1340590ksg();
        }
        return this.mainAwemeService;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Fh5] */
    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public C0RIK getMainEnterRecordService() {
        if (this.enterRecordService == null) {
            this.enterRecordService = new C0RIK() { // from class: X.1Fh5
            };
        }
        return this.enterRecordService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC433220Gs1 getMiniAppService() {
        if (this.miniAppService == null) {
            this.miniAppService = new C2319361Fjn();
        }
        return this.miniAppService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public C1DR2 getMusicService() {
        if (this.musicService == null) {
            this.musicService = new C1347210l3M();
        }
        return this.musicService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC763110Tpq getNationalTaskService() {
        if (this.nationalTaskService == null) {
            this.nationalTaskService = new InterfaceC763110Tpq() { // from class: X.0l2p
                @Override // X.InterfaceC763110Tpq
                public final CommerceShoppingCartDetail LIZJ() {
                    Object value = CommerceShoppingCartDetailApi.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    return ((CommerceShoppingCartDetailApi.ICommerceShoppingCartDetailApi) value).getCommerceShoppingCartDetail().get();
                }

                @Override // X.InterfaceC763110Tpq
                public final AVNationalTask LIZ(String str) throws ExecutionException, InterruptedException {
                    NationalTask nationalTask = NationalTaskApi.LIZ().getNationalTask(str).get();
                    AVNationalTask aVNationalTaskLIZ = C1346810l2i.LIZ(nationalTask);
                    if (nationalTask.getName() != null) {
                        aVNationalTaskLIZ.setMissionName(nationalTask.getName());
                    }
                    aVNationalTaskLIZ.setRewardType(nationalTask.getRewardType());
                    return aVNationalTaskLIZ;
                }

                @Override // X.InterfaceC763110Tpq
                public final void LIZIZ(C1346910l2s c1346910l2s) {
                    NationalTaskDialog nationalTaskDialog = new NationalTaskDialog(c1346910l2s.LIZ, c1346910l2s.LIZIZ, c1346910l2s.LIZJ, c1346910l2s.LIZLLL, c1346910l2s.LJ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(nationalTaskDialog);
                    nationalTaskDialog.setCancelable(false);
                    nationalTaskDialog.setButtonListener(new ACListenerS65S0100000_28(nationalTaskDialog, 47));
                }

                @Override // X.InterfaceC763110Tpq
                public final ARunnableS364S0100000_28 LIZLLL(C1346910l2s c1346910l2s) {
                    NationalTaskDialog nationalTaskDialog = new NationalTaskDialog(c1346910l2s.LIZ, c1346910l2s.LIZIZ, c1346910l2s.LIZJ, c1346910l2s.LIZLLL, c1346910l2s.LJ);
                    Runnable runnable = c1346910l2s.LJFF;
                    Runnable runnable2 = c1346910l2s.LJI;
                    if (!nationalTaskDialog.shouldShowDialog()) {
                        if (runnable != null) {
                            runnable.run();
                            return null;
                        }
                        return null;
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    return new ARunnableS364S0100000_28(nationalTaskDialog, 16);
                }
            };
        }
        return this.nationalTaskService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC702730Rae getPerformanceService() {
        if (this.performanceService == null) {
            this.performanceService = new InterfaceC702730Rae() { // from class: X.1Fh6
            };
        }
        return this.performanceService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public IPoiService getPoiService() {
        if (this.poiService == null) {
            this.poiService = new IPoiService() { // from class: X.16Es
                public final HashMap<IPoiService.CameraScreenShotListener, InterfaceC1490310omA> LIZ = new HashMap<>();

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJI() {
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final Boolean LJIILIIL() {
                    return Boolean.FALSE;
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LIZ() {
                    PoiMobServiceImpl.LJJIJIL().LIZ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LIZIZ() {
                    PoiMobServiceImpl.LJJIJIL().LIZIZ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LIZJ() {
                    PoiMobServiceImpl.LJJIJIL().LIZJ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJII(C2301961Ewp c2301961Ewp) {
                    if (this.LIZ.get(c2301961Ewp) != null) {
                        PoiServiceImpl.LLJJJJLIIL().LJJIJ(this.LIZ.get(c2301961Ewp));
                    }
                    this.LIZ.remove(c2301961Ewp);
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJIIJ(final C2301961Ewp c2301961Ewp) {
                    InterfaceC1490310omA interfaceC1490310omA = this.LIZ.get(c2301961Ewp);
                    if (interfaceC1490310omA == null) {
                        interfaceC1490310omA = new InterfaceC1490310omA() { // from class: X.16F1
                            @Override // X.InterfaceC1490310omA
                            public final void LIZIZ(int i, long j, String str) {
                            }

                            @Override // X.InterfaceC1490310omA
                            public final void LIZ(int i, long j, String str, String str2) {
                                if ((i & 2) == 0) {
                                    c2301961Ewp.onScreenShotMob();
                                }
                            }
                        };
                        this.LIZ.put(c2301961Ewp, interfaceC1490310omA);
                    }
                    PoiServiceImpl.LLJJJJLIIL().LJJJI(interfaceC1490310omA);
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final String LJIIJJI(Address address) {
                    return PoiCreateInstanceImpl.LJJJJIZL().LJFF().LIZ(new C1003660c7F(address.getProvince(), address.getCity(), address.getCityCode(), address.getDistrict(), address.adCodeV2));
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJ(String str, C20832616Xh c20832616Xh) {
                    PoiRequestApiServiceImpl.LJIIL().LIZJ(str, new C20784216Er(c20832616Xh));
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final POIModel LJIIL(POIModel pOIModel, String str) {
                    if (TextUtils.isEmpty(str)) {
                        return pOIModel;
                    }
                    if (pOIModel == null) {
                        POIModel pOIModel2 = new POIModel();
                        C20832416Xf.LJI(pOIModel2, str);
                        return pOIModel2;
                    }
                    C20832416Xf.LJI(pOIModel, str);
                    return pOIModel;
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJIIIZ(final C737860SqD c737860SqD, FragmentActivity fragmentActivity, Bundle bundle) {
                    C20784416Et c20784416EtLIZ = C20784416Et.LIZ();
                    c20784416EtLIZ.LIZ = new InterfaceC20784616Ev() { // from class: X.16Ex
                        @Override // X.InterfaceC20784616Ev
                        public final void onDismiss() {
                            InterfaceC20784916Ey interfaceC20784916Ey = c737860SqD;
                            if (interfaceC20784916Ey != null) {
                                interfaceC20784916Ey.onDismiss();
                            }
                        }

                        @Override // X.InterfaceC20784616Ev
                        public final void onShow() {
                            InterfaceC20784916Ey interfaceC20784916Ey = c737860SqD;
                            if (interfaceC20784916Ey != null) {
                                interfaceC20784916Ey.onShow();
                            }
                        }

                        @Override // X.InterfaceC20784616Ev
                        public final void LIZ(PoiStruct poiStruct, String str) {
                            InterfaceC20784916Ey interfaceC20784916Ey = c737860SqD;
                            if (interfaceC20784916Ey != null) {
                                interfaceC20784916Ey.LIZ(str, poiStruct);
                            }
                        }
                    };
                    c20784416EtLIZ.LIZIZ(fragmentActivity, bundle);
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LIZLLL(String str, String str2, String str3, C1GAF c1gaf) {
                    PoiRequestApiServiceImpl.LJIIL().LJ(str, str2, str3, new C1101620efF(c1gaf));
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJIIIIZZ(final InterfaceC730540SeP interfaceC730540SeP, FragmentActivity fragmentActivity, boolean z, String str) {
                    if (z) {
                        C20784416Et.LIZ().LIZ = null;
                        return;
                    }
                    if (interfaceC730540SeP == null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("creation_id", str);
                        C20784416Et.LIZ().LIZJ(fragmentActivity, bundle);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("creation_id", str);
                        C20784416Et c20784416EtLIZ = C20784416Et.LIZ();
                        c20784416EtLIZ.LIZ = new InterfaceC20784616Ev() { // from class: X.16Ew
                            @Override // X.InterfaceC20784616Ev
                            public final void onDismiss() {
                            }

                            @Override // X.InterfaceC20784616Ev
                            public final void onShow() {
                            }

                            @Override // X.InterfaceC20784616Ev
                            public final void LIZ(PoiStruct poiStruct, String str2) {
                                InterfaceC730540SeP interfaceC730540SeP2 = interfaceC730540SeP;
                                if (interfaceC730540SeP2 != null) {
                                    interfaceC730540SeP2.LIZ(poiStruct);
                                }
                            }
                        };
                        c20784416EtLIZ.LIZIZ(fragmentActivity, bundle2);
                    }
                }

                @Override // com.ss.android.ugc.aweme.port.in.IPoiService
                public final void LJFF(String str, String str2, String str3, String str4, C16F2 c16f2) {
                    PoiRequestApiServiceImpl.LJIIL().LJFF(str, str2, str3, str4, new C16F0(c16f2));
                }
            };
        }
        return this.poiService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public IPublishService getPublishService() {
        if (this.publishService == null) {
            this.publishService = new C20844016ah();
        }
        return this.publishService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public ISchedulerService getSchedulerService() {
        if (this.schedulerService == null) {
            this.schedulerService = new ISchedulerService() { // from class: X.1Fgz
                @Override // com.ss.android.ugc.aweme.port.in.ISchedulerService
                public final void schedule(Handler handler, Callable callable, int i) {
                    AVServiceProxyImpl.lambda$getSchedulerService$2(handler, callable, i);
                }
            };
        }
        return this.schedulerService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC765040Tsx getSettingService() {
        if (this.settingService == null) {
            this.settingService = new InterfaceC765040Tsx() { // from class: X.1Fh7
            };
        }
        return this.settingService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public IMainComposerService getShareDependService() {
        if (this.shareDependService == null) {
            this.shareDependService = new IMainComposerService() { // from class: X.0l5I
                @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService
                public final void downloadVideo(Activity activity, String str, IMainComposerService.IMainComposerDownloadCallback iMainComposerDownloadCallback) {
                    ToolsExternalBusinessServiceImpl.LJJJJZI().LJIILJJIL(activity, str, iMainComposerDownloadCallback);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.IMainComposerService
                public final void goComposerDuetWithMovie(DuetRecordShortcutConfig duetRecordShortcutConfig, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, Callback callback) {
                    ShareDependServiceImpl.LJJLIIIJ().LJJJLL(duetRecordShortcutConfig, cameraComposer, editComposerCompat, publishComposer, bizData, featureConfig, callback);
                }
            };
        }
        return this.shareDependService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public IAVShootMobService getShootMobService() {
        if (this.shootMobService == null) {
            this.shootMobService = new IAVShootMobService() { // from class: X.03VN
                @Override // com.ss.android.ugc.aweme.port.in.IAVShootMobService
                public final String getShootPreviousTab() {
                    return C03VM.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.port.in.IAVShootMobService
                public final Map<String, String> getShootCommonParams() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("shoot_previous_tab", C03VM.LIZ());
                    return linkedHashMap;
                }
            };
        }
        return this.shootMobService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC695210R8q getSmartHarService() {
        if (this.smartHarService == null) {
            this.smartHarService = new C756100TeX();
        }
        return this.smartHarService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public C0S9E getSpService() {
        if (this.sharePrefService == null) {
            this.sharePrefService = new C0S9E() { // from class: X.1FUm
            };
        }
        return this.sharePrefService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC765230TtG getSpringDowngradeService() {
        if (this.springDowngradeService == null) {
            this.springDowngradeService = new InterfaceC765230TtG() { // from class: X.1FhK
            };
        }
        return this.springDowngradeService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC699520RPf getStickerToFeedService() {
        if (this.stickerToFeedService == null) {
            this.stickerToFeedService = new InterfaceC699520RPf() { // from class: X.1Fh8
            };
        }
        return this.stickerToFeedService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC524570Kay getStoryPublishService() {
        if (this.storyPublishService == null) {
            this.storyPublishService = new InterfaceC524570Kay() { // from class: X.0yu8
            };
        }
        return this.storyPublishService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC758920Tj5 getSummonFriendService() {
        if (this.summonFriendService == null) {
            this.summonFriendService = new C1279710jIU();
        }
        return this.summonFriendService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC765050Tsy getToolsComponentService() {
        if (this.toolsComponentService == null) {
            this.toolsComponentService = new InterfaceC765050Tsy() { // from class: X.1FhM
            };
        }
        return this.toolsComponentService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC699510RPe getUiService() {
        if (this.uiService == null) {
            this.uiService = new InterfaceC699510RPe() { // from class: X.1Fh9
            };
        }
        return this.uiService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC765220TtF getWikiService() {
        if (this.wikiService == null) {
            this.wikiService = new InterfaceC765220TtF() { // from class: X.1FhA
            };
        }
        return this.wikiService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public ISuperEntrancePrivacyService superEntrancePrivacyService() {
        if (this.superEntrancePrivacyService == null) {
            this.superEntrancePrivacyService = new ISuperEntrancePrivacyService() { // from class: X.1D8b
                @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntrancePrivacyService
                public final boolean hasPrivacyPermission(Context context) {
                    return !((MainTabPreferences) HomeSpManager.getSP(context, MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true);
                }
            };
        }
        return this.superEntrancePrivacyService;
    }

    @Override // com.ss.android.ugc.aweme.services.IAVServiceProxy
    public InterfaceC694970R7s xRtcSDKAbilityService() {
        if (this.xrRtcSdkAbilityService == null) {
            this.xrRtcSdkAbilityService = new C1339650krA();
        }
        return this.xrRtcSdkAbilityService;
    }

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    public InterfaceC765030Tsw getLocalHashTagService() {
        if (this.localHashTagService == null) {
            this.localHashTagService = new C0U4O(C0U4V.LIZIZ.LIZJ());
        }
        return this.localHashTagService;
    }

    public static IAVServiceProxy createIAVServiceProxybyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAVServiceProxy.class, z);
        if (serviceFromMap != null) {
            return (IAVServiceProxy) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static IFoundationAVServiceProxy createIFoundationAVServiceProxybyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFoundationAVServiceProxy.class, z);
        if (serviceFromMap != null) {
            return (IFoundationAVServiceProxy) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static /* synthetic */ AVAweme lambda$getAVConverter$4(CreateBaseAwemeResponse createBaseAwemeResponse) {
        if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
            CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse;
            if (createAwemeResponse.aweme != null) {
                AVAweme aVAweme = new AVAweme();
                aVAweme.aid = createAwemeResponse.aweme.getAid();
                return aVAweme;
            }
            return null;
        }
        return null;
    }

    public static /* synthetic */ Observable lambda$getChooseFileService$1(FragmentActivity fragmentActivity, String str) {
        return C19512111Fk.LIZIZ.startChooseAvatar(fragmentActivity, str);
    }

    public static /* synthetic */ void lambda$getSchedulerService$2(Handler handler, Callable callable, int i) {
        C1008460cEz.LIZIZ().LIZ(handler, callable, i);
    }
}
