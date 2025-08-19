package kotlin.jvm.internal;

import O.O;
import X.AbstractC1310120k5X;
import X.AbstractC1338960kq3;
import X.AnonymousClass0171;
import X.C01K7;
import X.C01VX;
import X.C01W1;
import X.C020P;
import X.C03VZ;
import X.C08SH;
import X.C0G0D;
import X.C0JX7;
import X.C0MPK;
import X.C0MPW;
import X.C0OD7;
import X.C0V36;
import X.C10K4;
import X.C1230420i0z;
import X.C1237820iCv;
import X.C1292890jdk;
import X.C1298540jmr;
import X.C1299090jnk;
import X.C1299350joA;
import X.C1299430joI;
import X.C1299450joK;
import X.C1302020jsT;
import X.C1305380jxt;
import X.C1305580jyD;
import X.C1305700jyP;
import X.C1305870jyg;
import X.C1307700k1d;
import X.C1308640k39;
import X.C1308930k3c;
import X.C1308950k3e;
import X.C1308960k3f;
import X.C1309160k3z;
import X.C1309340k4H;
import X.C1309950k5G;
import X.C1309970k5I;
import X.C1310310k5q;
import X.C1310510k6A;
import X.C1310760k6Z;
import X.C1311700k85;
import X.C1311730k88;
import X.C1314690kCu;
import X.C1314940kDJ;
import X.C1314950kDK;
import X.C1315200kDj;
import X.C1315250kDo;
import X.C1315260kDp;
import X.C1316370kFc;
import X.C1316590kFy;
import X.C1317620kHd;
import X.C1321080kND;
import X.C1324690kT2;
import X.C1324710kT4;
import X.C1324750kT8;
import X.C1325080kTf;
import X.C1327670kXq;
import X.C1328330kYu;
import X.C1328510kZC;
import X.C1329530kaq;
import X.C1329640kb1;
import X.C1329660kb3;
import X.C1329670kb4;
import X.C1330340kc9;
import X.C1333500khF;
import X.C1334740kjF;
import X.C1335070kjm;
import X.C1335190kjy;
import X.C1335440kkN;
import X.C1335670kkk;
import X.C1337930koO;
import X.C1339810krQ;
import X.C1340460ksT;
import X.C1341280ktn;
import X.C1344010kyC;
import X.C1344980kzl;
import X.C1346510l2E;
import X.C1349450l6y;
import X.C13ZT;
import X.C14HE;
import X.C1532060prV;
import X.C1621630sBy;
import X.C1692760u2h;
import X.C16KL;
import X.C1864470yVe;
import X.C1892540zEv;
import X.C2029607qV;
import X.C2062107vk;
import X.C305420BrN;
import X.C780370Uca;
import X.C782770UgS;
import X.C853520XTn;
import X.C858660XfZ;
import X.C920003bv;
import X.C961710b1a;
import X.InterfaceC1241430iIk;
import X.InterfaceC1243530iM8;
import X.InterfaceC1277160jEN;
import X.InterfaceC1297080jkV;
import X.InterfaceC1310500k69;
import X.InterfaceC1314730kCy;
import X.InterfaceC1328530kZE;
import X.InterfaceC1727610uwu;
import X.InterfaceC1732250v4O;
import X.InterfaceC1732460v4j;
import X.InterfaceC1745120vP9;
import X.InterfaceC1754230vdq;
import X.InterfaceC1845690y1M;
import X.InterfaceC1848900y6X;
import X.InterfaceC1850890y9k;
import X.InterfaceC1859970yOO;
import X.InterfaceC1860580yPN;
import X.InterfaceC1865800yXn;
import X.InterfaceC536340Ktx;
import X.InterfaceC579540MhR;
import X.InterfaceC579990MiA;
import X.ViewOnLayoutChangeListenerC1310270k5m;
import Y.ACallableS415S0100000_28;
import Y.AComparatorS81S0000000_28;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.app.blob.BlobHandle;
import android.app.blob.BlobStoreManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.widget.LinearLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Pair;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.performance.wrapper.RequestTypeStub;
import com.aweme.im.platform.host.business.duoshan.IDuoshanBizAbility;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.aweme.im.platform.host.business.security.IMRouteSqrSettings;
import com.aweme.im.platform.host.performance.LegoTaskProxyKt$unwrap$1;
import com.bd.im.model.IIMContact;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.android.live.broadcastgame.channel.ContinuousTimeTicker;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrReviceCallDisabled;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.express.util.ThreadTimeUtil;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.im.core.exp.ImCopyShareMergeABManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.im.platform.aweme.ug.UgAbilityImpl;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.EventBusBusinessLogicAB;
import com.ss.android.ugc.aweme.ab.FollowShotAutoPlayMusicExperiment;
import com.ss.android.ugc.aweme.ab.TrendsDetailToCapcutExperiment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.hybrid.impl.AdHybridService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailProvicer;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailFirstFetchSuccessEvent;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BackgroundImageWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.BasicInfoWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescDelegateWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.MediaDelegateWidget;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.SimilarChallengeExposedWidget;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorLogger;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorLogger;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.PandaScrollViewUtil;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.experiments.TimingCloseAwemeWhiteSettings;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.common.api.ComplianceApi;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AddictionHighRiskManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictionHighRiskExemptSettings;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.AddictionAvoidConfigKt;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.AntiAddictionNoticeSettingHolder;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.TimeManagementSchemaSetting;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew$listener$1;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogInAnimationExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.task.ComplianceSettingNetworkObserveManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.config.TeenComplianceFEConfigSettings;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownDispatcher;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.CountDownState;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownTaskState;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.event.TimingCloseActionKt;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.TimingClosePlayController;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.ui.TimingCloseDialogConfig;
import com.ss.android.ugc.aweme.compliance.protection.viewmodel.api.TeenNewUserOutApi;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSetting;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSettingNew;
import com.ss.android.ugc.aweme.creator.config.CreatorClassSettings;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ui.SearchPhotoAlbumStateContainsSlides;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discovery.service.DuoshanViewBgSize;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ChallengeServiceImpl;
import com.ss.android.ugc.aweme.external.ui.AVMonitorServiceImpl;
import com.ss.android.ugc.aweme.external.ui.UIServiceImpl;
import com.ss.android.ugc.aweme.familiar.experiment.FamiliarMomentAndroidSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.sticker.api.FamiliarPromotePostApi;
import com.ss.android.ugc.aweme.familiar.sticker.api.FamiliarPromotePostReportApi;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFriendsFeedCardCommonExperiment;
import com.ss.android.ugc.aweme.feed.experiment.InteractionIconOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.persistence.PreferenceTagShowPersistence;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi;
import com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForDuration;
import com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForUsage;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionSettingStruct;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionSettings;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApi;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceNitaView;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabBarSkinPaddingDeviceTypeExp;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectManager;
import com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeFragment;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWorkBenchSettingMoreSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.dspmusic.MusicDetailInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.list.BaseSessionListPreloadTask;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.product.ProductListContent;
import com.ss.android.ugc.aweme.im.sdk.core.init.FetchIMFollowListRequest;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeMsgSendSlice;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareFromThirdPartModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longervideo.landscape.api.LVLandscapeCastApi;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesPlaceHolderView;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.ab.MusicApiCacheOpt;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.api.MusicInterestApi;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.nationaltask.api.CommerceShoppingCartDetailApi;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.out.ExternalAsyncServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.utils.backtopage.PageStackLifecycle;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.clonex.ICloneXApi;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig;
import com.ss.android.ugc.aweme.profile.guide.flow.FeedGuideFillProfileFlow;
import com.ss.android.ugc.aweme.profile.guide.flow.FeedGuideFillProfileFlowShowTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.LiveUrgeGiftConfigSetting;
import com.ss.android.ugc.aweme.profile.settings.SpecialAccountStatusNewStyleTextSetting;
import com.ss.android.ugc.aweme.profile.settings.SpecialAccountStatusTextStruct;
import com.ss.android.ugc.aweme.projectscreen_impl.net.CastApi;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppBannerClientFrequencyExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.ProfileTemplateManagerImpl;
import com.ss.android.ugc.aweme.services.AVCommerceMediaServiceImplDiff;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sidebar.component.collect.api.SideBarCollectDataApi;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserTaskHorizonCardSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.ab.StickerDetailHeaderOptExp;
import com.ss.android.ugc.aweme.sticker.ab.StickerDetailQingyanBtnExp;
import com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType;
import com.ss.android.ugc.aweme.swipe.HpMainStructSwipeBackConfigExp;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumApi;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenIPAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserLargeCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard;
import com.ss.android.ugc.aweme.teen.base.utils.RecommendTopSpaceUtils;
import com.ss.android.ugc.aweme.teen.base.utils.TeenShareCacheManager;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchDelayExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.api.AlbumFeedApi;
import com.ss.android.ugc.aweme.teen.discovery.api.ChannelListApi;
import com.ss.android.ugc.aweme.teen.discovery.api.RecentWatchApi;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import com.ss.android.ugc.aweme.teen.host.settings.TeenViewModelCreateFixExp;
import com.ss.android.ugc.aweme.teen.notice.api.TeenNoticeApi;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.TeenRecommendPreCacheManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenFeedApi;
import com.ss.android.ugc.aweme.teen.recommendfeed.utils.HomeFeedSearchLottieGuideHelper;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.general.card.album.AlbumItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.card.author.AuthorItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.card.ip_album.IPAlbumBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.card.large_author.LargeAuthorItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.SingleVideoItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.ToolPublishBtnWithTemplateIconBlockList;
import com.ss.android.ugc.aweme.tools.external.hometab.config.PublishIconEnlargeExp;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.topic.ab.UGCHashtagAlbumSearchAB;
import com.ss.android.ugc.aweme.trends.ab.ShootPlayInteractionUIStyle;
import com.ss.android.ugc.aweme.trends.ab.UgId2Experiment;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceApi;
import com.ss.android.ugc.aweme.trends.network.TeenMusicInterceptor;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeReqParam;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailApiRx;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailApiRxKt;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailAwemeApiRx;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.visitor.impl.VisitorModeManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.subjects.PublishSubject;
import java.io.BufferedInputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS8S0410000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AFLambdaS326S0000000_28 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(717);
    public final int $t;

    public static AFLambdaS326S0000000_28 get$arr$(int i) {
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = (AFLambdaS326S0000000_28) arr$.get(i);
        if (aFLambdaS326S0000000_28 != null) {
            return aFLambdaS326S0000000_28;
        }
        arr$.compareAndSet(i, null, new AFLambdaS326S0000000_28(i));
        return (AFLambdaS326S0000000_28) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR /* 510 */:
                return invoke$510(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME /* 511 */:
                return invoke$511(this);
            case 512:
                return invoke$512(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                return invoke$513(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                return invoke$514(this);
            case 515:
                return invoke$515(this);
            case 516:
                return invoke$516(this);
            case 517:
                return invoke$517(this);
            case 518:
                return invoke$518(this);
            case 519:
                return invoke$519(this);
            case 520:
                return invoke$520(this);
            case 521:
                return invoke$521(this);
            case 522:
                return invoke$522(this);
            case 523:
                return invoke$523(this);
            case 524:
                return invoke$524(this);
            case 525:
                return invoke$525(this);
            case 526:
                return invoke$526(this);
            case 527:
                return invoke$527(this);
            case 528:
                return invoke$528(this);
            case 529:
                return invoke$529(this);
            case 530:
                return invoke$530(this);
            case 531:
                return invoke$531(this);
            case 532:
                return invoke$532(this);
            case 533:
                return invoke$533(this);
            case 534:
                return invoke$534(this);
            case 535:
                return invoke$535(this);
            case 536:
                return invoke$536(this);
            case 537:
                return invoke$537(this);
            case 538:
                return invoke$538(this);
            case 539:
                return invoke$539(this);
            case 540:
                return invoke$540(this);
            case 541:
                return invoke$541(this);
            case 542:
                return invoke$542(this);
            case 543:
                return invoke$543(this);
            case 544:
                return invoke$544(this);
            case 545:
                return invoke$545(this);
            case 546:
                return invoke$546(this);
            case 547:
                return invoke$547(this);
            case 548:
                return invoke$548(this);
            case 549:
                return invoke$549(this);
            case 550:
                return invoke$550(this);
            case 551:
                return invoke$551(this);
            case 552:
                return invoke$552(this);
            case 553:
                return invoke$553(this);
            case 554:
                return invoke$554(this);
            case 555:
                return invoke$555(this);
            case 556:
                return invoke$556(this);
            case 557:
                return invoke$557(this);
            case 558:
                return invoke$558(this);
            case 559:
                return invoke$559(this);
            case 560:
                return invoke$560(this);
            case 561:
                return invoke$561(this);
            case 562:
                return invoke$562(this);
            case 563:
                return invoke$563(this);
            case 564:
                return invoke$564(this);
            case 565:
                return invoke$565(this);
            case 566:
                return invoke$566(this);
            case 567:
                return invoke$567(this);
            case 568:
                return invoke$568(this);
            case 569:
                return invoke$569(this);
            case 570:
                return invoke$570(this);
            case 571:
                return invoke$571(this);
            case 572:
                return invoke$572(this);
            case 573:
                return invoke$573(this);
            case 574:
                return invoke$574(this);
            case 575:
                return invoke$575(this);
            case 576:
                return invoke$576(this);
            case 577:
                return invoke$577(this);
            case 578:
                return invoke$578(this);
            case 579:
                return invoke$579(this);
            case 580:
                return invoke$580(this);
            case 581:
                return invoke$581(this);
            case 582:
                return invoke$582(this);
            case 583:
                return invoke$583(this);
            case 584:
                return invoke$584(this);
            case 585:
                return invoke$585(this);
            case 586:
                return invoke$586(this);
            case 587:
                return invoke$587(this);
            case 588:
                return invoke$588(this);
            case 589:
                return invoke$589(this);
            case 590:
                return invoke$590(this);
            case 591:
                return invoke$591(this);
            case 592:
                return invoke$592(this);
            case 593:
                return invoke$593(this);
            case 594:
                return invoke$594(this);
            case 595:
                return invoke$595(this);
            case 596:
                return invoke$596(this);
            case 597:
                return invoke$597(this);
            case 598:
                return invoke$598(this);
            case 599:
                return invoke$599(this);
            case 600:
                return invoke$600(this);
            case 601:
                return invoke$601(this);
            case 602:
                return invoke$602(this);
            case 603:
                return invoke$603(this);
            case 604:
                return invoke$604(this);
            case 605:
                return invoke$605(this);
            case 606:
                return invoke$606(this);
            case 607:
                return invoke$607(this);
            case 608:
                return invoke$608(this);
            case 609:
                return invoke$609(this);
            case 610:
                return invoke$610(this);
            case 611:
                return invoke$611(this);
            case 612:
                return invoke$612(this);
            case 613:
                return invoke$613(this);
            case 614:
                return invoke$614(this);
            case 615:
                return invoke$615(this);
            case 616:
                return invoke$616(this);
            case 617:
                return invoke$617(this);
            case 618:
                return invoke$618(this);
            case 619:
                return invoke$619(this);
            case 620:
                return invoke$620(this);
            case 621:
                return invoke$621(this);
            case 622:
                return invoke$622(this);
            case 623:
                return invoke$623(this);
            case 624:
                return invoke$624(this);
            case 625:
                return invoke$625(this);
            case 626:
                return invoke$626(this);
            case 627:
                return invoke$627(this);
            case 628:
                return invoke$628(this);
            case 629:
                return invoke$629(this);
            case 630:
                return invoke$630(this);
            case 631:
                return invoke$631(this);
            case 632:
                return invoke$632(this);
            case 633:
                return invoke$633(this);
            case 634:
                return invoke$634(this);
            case 635:
                return invoke$635(this);
            case 636:
                return invoke$636(this);
            case 637:
                return invoke$637(this);
            case 638:
                return invoke$638(this);
            case 639:
                return invoke$639(this);
            case 640:
                return invoke$640(this);
            case 641:
                return invoke$641(this);
            case 642:
                return invoke$642(this);
            case 643:
                return invoke$643(this);
            case 644:
                return invoke$644(this);
            case 645:
                return invoke$645(this);
            case 646:
                return invoke$646(this);
            case 647:
                return invoke$647(this);
            case 648:
                return invoke$648(this);
            case 649:
                return invoke$649(this);
            case 650:
                return invoke$650(this);
            case 651:
                return invoke$651(this);
            case 652:
                return invoke$652(this);
            case 653:
                return invoke$653(this);
            case 654:
                return invoke$654(this);
            case 655:
                return invoke$655(this);
            case 656:
                return invoke$656(this);
            case 657:
                return invoke$657(this);
            case 658:
                return invoke$658(this);
            case 659:
                return invoke$659(this);
            case 660:
                return invoke$660(this);
            case 661:
                return invoke$661(this);
            case 662:
                return invoke$662(this);
            case 663:
                return invoke$663(this);
            case 664:
                return invoke$664(this);
            case 665:
                return invoke$665(this);
            case 666:
                return invoke$666(this);
            case 667:
                return invoke$667(this);
            case 668:
                return invoke$668(this);
            case 669:
                return invoke$669(this);
            case 670:
                return invoke$670(this);
            case 671:
                return invoke$671(this);
            case 672:
                return invoke$672(this);
            case 673:
                return invoke$673(this);
            case 674:
                return invoke$674(this);
            case 675:
                return invoke$675(this);
            case 676:
                return invoke$676(this);
            case 677:
                return invoke$677(this);
            case 678:
                return invoke$678(this);
            case 679:
                return invoke$679(this);
            case 680:
                return invoke$680(this);
            case 681:
                return invoke$681(this);
            case 682:
                return invoke$682(this);
            case 683:
                return invoke$683(this);
            case 684:
                return invoke$684(this);
            case 685:
                return invoke$685(this);
            case 686:
                return invoke$686(this);
            case 687:
                return invoke$687(this);
            case 688:
                return invoke$688(this);
            case 689:
                return invoke$689(this);
            case 690:
                return invoke$690(this);
            case 691:
                return invoke$691(this);
            case 692:
                return invoke$692(this);
            case 693:
                return invoke$693(this);
            case 694:
                return invoke$694(this);
            case 695:
                return invoke$695(this);
            case 696:
                return invoke$696(this);
            case 697:
                return invoke$697(this);
            case 698:
                return invoke$698(this);
            case 699:
                return invoke$699(this);
            case 700:
                return invoke$700(this);
            case 701:
                return invoke$701(this);
            case 702:
                return invoke$702(this);
            case 703:
                return invoke$703(this);
            case 704:
                return invoke$704(this);
            case 705:
                return invoke$705(this);
            case 706:
                return invoke$706(this);
            case 707:
                return invoke$707(this);
            case 708:
                return invoke$708(this);
            case 709:
                return invoke$709(this);
            case 710:
                return invoke$710(this);
            case 711:
                return invoke$711(this);
            case 712:
                return invoke$712(this);
            case 713:
                return invoke$713(this);
            case 714:
                return invoke$714(this);
            case 715:
                return invoke$715(this);
            case 716:
                return invoke$716(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "【时间锁变更感知】未发生变更";
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "【阻断蒙层管控】 参数变更，最新配置存在阻断蒙层参数";
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "【阻断蒙层管控】 参数变更，最新配置不存在阻断蒙层参数";
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "【阻断蒙层管控】 参数变更，参数长度发生变化";
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "【阻断蒙层管控】 参数未发生变更";
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return "TeenageModeManager";
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0kF2
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                if (NetworkStateManager.getInstance().LIZ()) {
                    Lazy lazy = ComplianceSettingNetworkObserveManager.LIZ;
                    NetworkStateManager.getInstance().unRegisterChangeListener((NetworkStateManager.NetworkStateChangeListener) ComplianceSettingNetworkObserveManager.LIZ.getValue());
                    C020P.LIZ("无网切换到有网时，主动请求 Compliance/Settings 接口同步青模状态");
                    ComplianceServiceProvider.settingsService().LIZIZ(new C858660XfZ(TokenEnum.COLD_START_TFE_NO_NET_WORK_FAIL_AND_RETRY).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.task.ComplianceSettingNetworkObserveManager$fetchComplianceSetting$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    }, null);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CacheChoice.DEFAULT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Observer() { // from class: X.0kJW
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                long jLIZJ;
                AbstractC1318360kIp abstractC1318360kIp = (AbstractC1318360kIp) obj;
                if (abstractC1318360kIp != null) {
                    if (abstractC1318360kIp instanceof C1318340kIn) {
                        CountDownDispatcher countDownDispatcher = TimingCloseManager.LIZIZ;
                        if (countDownDispatcher != null) {
                            int i = C1318820kJZ.LIZ[countDownDispatcher.LJIILIIL.ordinal()];
                            if (i != 2) {
                                if (i != 6) {
                                    if (i == 7) {
                                        C1318800kJX c1318800kJX = countDownDispatcher.LJIILJJIL;
                                        if (c1318800kJX != null) {
                                            c1318800kJX.LIZLLL();
                                        }
                                        countDownDispatcher.LJIILIIL = CountDownState.POLLING_PAUSED;
                                    }
                                } else {
                                    C1318800kJX c1318800kJX2 = countDownDispatcher.LJIILJJIL;
                                    if (c1318800kJX2 != null) {
                                        c1318800kJX2.LIZLLL();
                                    }
                                    countDownDispatcher.LJIILIIL = CountDownState.AVOID_PAUSED;
                                }
                            } else {
                                C1318800kJX c1318800kJX3 = countDownDispatcher.LJIILJJIL;
                                if (c1318800kJX3 != null) {
                                    c1318800kJX3.LIZLLL();
                                }
                                countDownDispatcher.LJIILIIL = CountDownState.COUNTDOWN_PAUSED;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("暂停计时 from：");
                        sb.append(abstractC1318360kIp.LIZ);
                        C1318880kJf.LIZ(StringBuilderCache.release(sb));
                        return;
                    }
                    if (abstractC1318360kIp instanceof C1318350kIo) {
                        CountDownDispatcher countDownDispatcher2 = TimingCloseManager.LIZIZ;
                        if (countDownDispatcher2 != null) {
                            int i2 = C1318820kJZ.LIZ[countDownDispatcher2.LJIILIIL.ordinal()];
                            if (i2 != 3) {
                                if (i2 != 8) {
                                    if (i2 == 9) {
                                        C1318800kJX c1318800kJX4 = countDownDispatcher2.LJIILJJIL;
                                        if (c1318800kJX4 != null) {
                                            c1318800kJX4.LJ();
                                        }
                                        countDownDispatcher2.LJIILIIL = CountDownState.POLLING;
                                    }
                                } else {
                                    C1318800kJX c1318800kJX5 = countDownDispatcher2.LJIILJJIL;
                                    long jCoerceAtLeast = 0;
                                    if (c1318800kJX5 != null) {
                                        jLIZJ = c1318800kJX5.LIZJ();
                                    } else {
                                        jLIZJ = 0;
                                    }
                                    C1318800kJX c1318800kJX6 = countDownDispatcher2.LJIILJJIL;
                                    if (c1318800kJX6 != null && c1318800kJX6.LJ == CountDownTaskState.PAUSED) {
                                        jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C1106210eme.LIZ() - c1318800kJX6.LJII, 0L);
                                    }
                                    if (jCoerceAtLeast >= jLIZJ) {
                                        countDownDispatcher2.LIZIZ();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("尝试恢复计时，暂停总时间 ");
                                        sb2.append(jCoerceAtLeast);
                                        sb2.append("，需要避让时间 ");
                                        sb2.append(jLIZJ);
                                        C1318880kJf.LIZ(StringBuilderCache.release(sb2));
                                    } else {
                                        countDownDispatcher2.LIZLLL(jLIZJ - jCoerceAtLeast);
                                    }
                                }
                            } else {
                                C1318800kJX c1318800kJX7 = countDownDispatcher2.LJIILJJIL;
                                if (c1318800kJX7 != null) {
                                    c1318800kJX7.LJ();
                                }
                                countDownDispatcher2.LJIILIIL = CountDownState.COUNTDOWN;
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("恢复计时 from：");
                        sb3.append(abstractC1318360kIp.LIZ);
                        C1318880kJf.LIZ(StringBuilderCache.release(sb3));
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return C1305870jyg.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return C1305870jyg.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS326S0000000_28(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("commerce_fly_box");
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1317620kHd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Application.ActivityLifecycleCallbacks() { // from class: X.0kGh
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("addiction_debug_switcher");
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AccountProxyService.userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return TeenModeServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return TeenageModeManager.LJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return TeenageModeManagerNew.LJIIIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1321080kND();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return FunctoolsKt.LIZIZ(TeenageModeManagerNew.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new TeenagerModePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new TeenagerModePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return TeenageModeManager.LJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return TeenageModeManagerNew.LJIIIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return TeenageModeManager.LJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return TeenageModeManagerNew.LJIIJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIIJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommercializeGlueService.LJJIFFI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new InterfaceC1277160jEN() { // from class: X.0kJV
            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                CountDownDispatcher countDownDispatcher = TimingCloseManager.LIZIZ;
                if (countDownDispatcher != null) {
                    countDownDispatcher.LJIIL = C1106210eme.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("应用退后台，当前状态 ");
                    sb.append(countDownDispatcher.LJIILIIL);
                    C1318880kJf.LIZ(StringBuilderCache.release(sb));
                    int i = C1318820kJZ.LIZ[countDownDispatcher.LJIILIIL.ordinal()];
                    if (i != 2) {
                        if (i != 6) {
                            if (i == 7 && !((TimingClosePlayController) countDownDispatcher.LJIIIZ.getValue()).LIZ()) {
                                C1318800kJX c1318800kJX = countDownDispatcher.LJIILJJIL;
                                if (c1318800kJX != null) {
                                    c1318800kJX.LIZLLL();
                                }
                                countDownDispatcher.LJIILIIL = CountDownState.POLLING_PAUSED;
                                return;
                            }
                            return;
                        }
                        if (((TimingClosePlayController) countDownDispatcher.LJIIIZ.getValue()).LIZ()) {
                            return;
                        }
                        C1318800kJX c1318800kJX2 = countDownDispatcher.LJIILJJIL;
                        if (c1318800kJX2 != null) {
                            c1318800kJX2.LIZLLL();
                        }
                        countDownDispatcher.LJIILIIL = CountDownState.AVOID_PAUSED;
                        return;
                    }
                    if (((TimingClosePlayController) countDownDispatcher.LJIIIZ.getValue()).LIZ()) {
                        return;
                    }
                    C1318800kJX c1318800kJX3 = countDownDispatcher.LJIILJJIL;
                    if (c1318800kJX3 != null) {
                        c1318800kJX3.LIZLLL();
                    }
                    countDownDispatcher.LJIILIIL = CountDownState.COUNTDOWN_PAUSED;
                }
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                long jLIZJ;
                CountDownDispatcher countDownDispatcher = TimingCloseManager.LIZIZ;
                if (countDownDispatcher != null) {
                    if (PortraitSupportTimingCloseExp.LIZ() && countDownDispatcher.LJIJI) {
                        C20092213cj.b.LJI(countDownDispatcher.LJIJ);
                        TimingCloseActivity.p = true;
                        countDownDispatcher.LJIIIIZZ.post(new RunnableC1318860kJd(countDownDispatcher));
                        countDownDispatcher.LIZJ(CountDownCancelToken.COUNT_DOWN_END);
                        return;
                    }
                    long jLIZ = C1106210eme.LIZ() - countDownDispatcher.LJIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("应用回前台，当前状态 ");
                    sb.append(countDownDispatcher.LJIILIIL);
                    sb.append(" 退后台时长 ");
                    sb.append(jLIZ);
                    sb.append(" ms，限制 ");
                    sb.append(countDownDispatcher.LIZLLL);
                    sb.append(" ms");
                    C1318880kJf.LIZ(StringBuilderCache.release(sb));
                    if (jLIZ >= countDownDispatcher.LIZLLL) {
                        countDownDispatcher.LIZJ(CountDownCancelToken.OVER_BACKGROUND_DURATION_LIMIT);
                        return;
                    }
                    int i = C1318820kJZ.LIZ[countDownDispatcher.LJIILIIL.ordinal()];
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 9) {
                                return;
                            }
                            C1318800kJX c1318800kJX = countDownDispatcher.LJIILJJIL;
                            if (c1318800kJX != null) {
                                c1318800kJX.LJ();
                            }
                            countDownDispatcher.LJIILIIL = CountDownState.POLLING;
                            return;
                        }
                        C1318800kJX c1318800kJX2 = countDownDispatcher.LJIILJJIL;
                        if (c1318800kJX2 != null) {
                            jLIZJ = c1318800kJX2.LIZJ();
                        } else {
                            jLIZJ = 0;
                        }
                        if (jLIZ >= jLIZJ) {
                            Task.callInBackground(new ACallableS415S0100000_28(countDownDispatcher, 27));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("后台停留时间 ");
                            sb2.append(jLIZ);
                            sb2.append("，需要避让时间 ");
                            sb2.append(jLIZJ);
                            C1318880kJf.LIZ(StringBuilderCache.release(sb2));
                            return;
                        }
                        countDownDispatcher.LIZLLL(jLIZJ - jLIZ);
                        return;
                    }
                    C1318800kJX c1318800kJX3 = countDownDispatcher.LJIILJJIL;
                    if (c1318800kJX3 != null) {
                        c1318800kJX3.LJ();
                    }
                    countDownDispatcher.LJIILIIL = CountDownState.COUNTDOWN;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new InterfaceC1243530iM8() { // from class: X.0kJe
            @Override // X.InterfaceC1243530iM8
            public final void LIZ(boolean z) {
                if (z) {
                    TimingCloseManager.LIZ.LIZ(CountDownCancelToken.ELDER_MODE_STATE_CHANGED);
                    C1318880kJf.LIZ("打开长辈模式，定时任务取消");
                } else {
                    if (!z) {
                        TimingCloseManager.LIZ.LIZ(CountDownCancelToken.ELDER_MODE_STATE_CHANGED);
                        C1318880kJf.LIZ("关闭长辈模式，定时任务取消");
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LifecycleEventObserver() { // from class: com.bytedance.ies.ugc.aweme.novelapi.AudioPlayMgr$observer$2$a
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_STOP) {
                    source.getLifecycle().removeObserver(this);
                    AudioPlayMgr.LIZJ(AudioPlayMgr.LJ);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.0kJ2
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "TimingCloseManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                TimingCloseManager timingCloseManager = TimingCloseManager.LIZ;
                timingCloseManager.getClass();
                timingCloseManager.LIZ(CountDownCancelToken.USER_CHANGED);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                TimingCloseManager timingCloseManager = TimingCloseManager.LIZ;
                timingCloseManager.getClass();
                timingCloseManager.LIZ(CountDownCancelToken.USER_CHANGED);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                TimingCloseManager timingCloseManager = TimingCloseManager.LIZ;
                timingCloseManager.getClass();
                timingCloseManager.LIZ(CountDownCancelToken.USER_CHANGED);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Object() { // from class: X.0kJi
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new TimingClosePlayController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new QArchLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(R.drawable.__res_0x7f08172f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1298540jmr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommercializeGlueService.LJJIFFI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ChallengeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return FeedPinchService.INSTANCE.getSpeedService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C13ZT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("change_music_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("profile_collect_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CollectEventManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MoreOptionManager.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1344010kyC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new RecyclerView.RecycledViewPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new RecyclerView.RecycledViewPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return LiveHostOuterService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("video_cut_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return C01K7.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1324690kT2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new BaseListPresenter<C1325080kTf>() { // from class: X.0kT6
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1324710kT4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1324750kT8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new OnUIPlayListener() { // from class: X.0kAl
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                if (str != null) {
                    C19948512ue c19948512ue = new C19948512ue();
                    c19948512ue.LJIIJJI(str, "source_id");
                    MLCommonService.Companion.getClass();
                    C03W1.LIZ.onNotifyCommonEvent("play_completed", c19948512ue);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("air_compress_finish_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1344010kyC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1344010kyC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ExternalAsyncServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new AVMonitorServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new UIServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new PageStackLifecycle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_card_entry_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return NationalTaskServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommerceChallengeServiceImpl.LJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ProfileTemplateManagerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AVCommerceMediaServiceImplDiff.INSTANCE.getICommerceMediaServiceInstance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ContinuousTimeTicker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ToolsDetailRouteServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flash_mob_cache_view", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("flash_mob_cache_view", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommonFeedServiceImpl.LJJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1344010kyC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1344010kyC();
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommerceChallengeServiceImpl.LJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommerceChallengeServiceImpl.LJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1324750kT8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1311700k85();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ViewModelStore();
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1309160k3z();
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1309340k4H(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1309970k5I();
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("teen_home_page");
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1305380jxt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("teen_home_tab_guide_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("TeenCreationCacheManager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1310760k6Z();
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenTimeManager.LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenTimeManager.LJIILLIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("teen_feed_pre_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenRecommendPreCacheManager.LIZJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new HomeFeedSearchLottieGuideHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new GeneralFeedRecyclerViewHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return TeenModeBusinessServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1309950k5G(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1310310k5q(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ViewOnLayoutChangeListenerC1310270k5m("ScrollToPositionOnScrollHandler");
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ViewOnLayoutChangeListenerC1310270k5m("ScrollToPositionSubListScrollHandler");
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ViewOnLayoutChangeListenerC1310270k5m("ScrollToTopHandler");
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new AnimationSet(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new AnimationSet(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new Object() { // from class: X.0krD
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return MusicServiceV2Impl.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("tools_detail");
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AvOutsideServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommerceChallengeServiceImpl.LJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return NationalTaskServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CommercializeGlueService.LJJIFFI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return FeedComponentServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return LiveOuterService.LLLLLLIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new TrendsAwemeReqParam(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CollectEventManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new InterfaceC1328530kZE() { // from class: com.ss.ugc.aweme.visitor.impl.VisitorFeedDiggExtensionPresenter$diggExtendEvent$2$1
            public static final Map LIZ = new HashMap();
            public static final Map LIZIZ;

            static {
                HashMap map = new HashMap();
                LIZIZ = map;
                map.put("sendCustomDiggRequest", "visitor");
            }

            @Override // X.InterfaceC1328530kZE
            public boolean disableSendDiggUpdateFailedEvent() {
                return false;
            }

            @Override // X.InterfaceC1328530kZE
            public boolean disableSendDiggViewClickEvent() {
                return false;
            }

            @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
            public Map<String, Integer> providePriorityInfo() {
                return LIZ;
            }

            @Override // X.InterfaceC1328530kZE, X.InterfaceC547400LSd
            public Map<String, String> providePrioritySceneInfo() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1328530kZE
            public void onDiggClick(Aweme aweme, String eventType) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
            }

            @Override // X.InterfaceC1328530kZE
            public void onUnDiggClick(Aweme aweme, String eventType) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
            }

            @Override // X.InterfaceC1328530kZE
            public void onDiggFailed(QContext qContext, QModel qModel, Aweme aweme, String str) {
                C1328510kZC.LIZIZ(qContext, qModel, aweme, str);
            }

            @Override // X.InterfaceC1328530kZE
            public void onDiggSuccess(QContext qContext, QModel qModel, Aweme aweme, String str, Pair<String, Integer> pair) {
                C1328510kZC.LIZJ(qContext, qModel, aweme, str, pair);
            }

            @Override // X.InterfaceC1328530kZE
            public boolean interceptDiggClick(QContext qContext, QModel qModel, Aweme aweme, boolean z, String str) {
                C1328510kZC.LIZ(qContext, qModel, aweme, str);
                return false;
            }

            @Override // X.InterfaceC1328530kZE
            public void onDiggRequest(int i, QContext qContext, QModel qModel, Aweme aweme, String str) {
                Intrinsics.checkNotNullParameter(qContext, "qContext");
            }

            @Override // X.InterfaceC1328530kZE
            public boolean sendCustomDiggRequest(QContext qContext, QModel qModel, Aweme aweme, boolean z, Function1<? super Throwable, Unit> result) {
                Intrinsics.checkNotNullParameter(qContext, "qContext");
                Intrinsics.checkNotNullParameter(result, "result");
                C1328330kYu c1328330kYu = C1328330kYu.LIZIZ;
                if (c1328330kYu.LJ()) {
                    try {
                        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
                        c1328330kYu.LIZJ(qContext.lifecycleOwner(), new C780370Uca(((VideoItemParams) qModel).getEventType(), aweme, z), new ALambdaS886S0100000_2(result, (Function1<? super Bitmap, Unit>) 434));
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.aw.vis5.im.VisitorFeedDiggExtensionPresenter$diggExtendEvent$2$1", "sendCustomDiggRequest", "java/lang/Exception", ProfileManager.VERSION);
                        result.invoke(e);
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.0kYs
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "VisitorModeManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLogout:$");
                sb.append(user.getSecUid());
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                User author;
                VisitorModeManager.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetStatusAfterLogin, diggList:");
                sb.append(VisitorModeManager.LIZ().size());
                sb.append(", followList:");
                sb.append(VisitorModeManager.LIZIZ().size());
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (!VisitorModeManager.LIZ().isEmpty()) {
                    Iterator it = VisitorModeManager.LIZ().iterator();
                    while (it.hasNext()) {
                        iAwemeServiceLJIJI.LIZJ(0, (String) it.next());
                    }
                }
                if (!VisitorModeManager.LIZIZ().isEmpty()) {
                    List listLIZIZ = VisitorModeManager.LIZIZ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                    Iterator it2 = listLIZIZ.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((kotlin.Pair) it2.next()).getSecond());
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById((String) it3.next());
                        if (awemeById != null && (author = awemeById.getAuthor()) != null) {
                            author.setFollowStatus(0);
                            author.setFollowerCount(RangesKt___RangesKt.coerceAtLeast(author.getFollowerCount() - 1, 0));
                            author.setFansCount(RangesKt___RangesKt.coerceAtLeast(author.getFansCount() - 1, 0));
                        }
                    }
                }
                VisitorModeManager.LIZ.getClass();
                C1328320kYt c1328320kYt = new C1328320kYt();
                if (!VisitorModeManager.LIZ().isEmpty()) {
                    ArrayList<String> arrayList2 = c1328320kYt.LIZ;
                    Iterator it4 = VisitorModeManager.LIZ().iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(it4.next());
                    }
                }
                if (!VisitorModeManager.LIZIZ().isEmpty()) {
                    ArrayList<String> arrayList3 = c1328320kYt.LIZIZ;
                    VisitorModeManager.LIZ.getClass();
                    Iterator it5 = VisitorModeManager.LIZIZ().iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(((kotlin.Pair) it5.next()).getFirst());
                    }
                }
                C1328290kYq c1328290kYq = new C1328290kYq(5, "");
                c1328290kYq.LIZIZ = c1328320kYt;
                EventBusWrapper.post(c1328290kYq);
                VisitorModeManager.LIZ.getClass();
                VisitorModeManager.LIZ().clear();
                VisitorModeManager.LIZIZ().clear();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                VisitorModeManager visitorModeManager = VisitorModeManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserSwitched, old:$");
                sb.append(oldUser.getSecUid());
                sb.append(", new:");
                sb.append(newUser.getSecUid());
                ALog.i("VisitorModeManager", StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Keva.getRepo("VisitorMode");
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1330340kc9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1329530kaq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new BackgroundImageWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new BasicInfoWidget(true, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1329640kb1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new DescDelegateWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1329660kb3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new MediaDelegateWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new SimilarChallengeExposedWidget();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1329670kb4();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new BasicInfoWidget(false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CommonWidget() { // from class: X.0kb0
            @Override // X.AbstractC1330370kcC
            public final int LJIILLIIL() {
                return R.layout.__res_0x7f0d0661;
            }

            @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
            public final void LJIJJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk_);
                GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                hierarchy.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080f41);
                lightenImageRequestBuilderLoad.callerId(this.j);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new BasicInfoWidget(false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ChallengeDetailProvicer.instance.createLiveChallengeDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ChallengeDetailProvicer.instance.createLiveChallengeDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1330340kc9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1333500khF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return FamiliarFeedService.INSTANCE.getFamiliar24StoryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f06232a));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_feed_fragment_swipe_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ScreenUtils.getNavigationBarHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061f5e));
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C853520XTn.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d5c));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d5c));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(!AntiAddictionNoticeExperimentHolder.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("chime_video_delay_prefetch_maximum_sec", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d51));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        synchronized (C1692760u2h.LIZ()) {
        }
        return Typeface.create((Typeface) null, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.white));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (C14HE.LJIIJJI() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f061d82));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIILL();
        TeenageModeManagerNew.LJIILLIIL(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Integer.valueOf(TeenageModeManager.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIIIIZZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Integer.valueOf(TeenageModeManager.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Integer.valueOf(TeenageModeManagerNew.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        C1314690kCu c1314690kCu = C1314690kCu.LIZ;
        return Boolean.valueOf(C1314690kCu.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        boolean z = TerminalTeenageManagerNew.LIZ;
        return Boolean.valueOf(TerminalTeenageManagerNew.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        TeenageModeManager.LJIILL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314690kCu.LIZ.LIZIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Integer.valueOf(TeenageModeManager.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeApi.LIZ.getClass();
        return C1314950kDK.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        TeenageModeManager.LJIIL = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Integer.valueOf(TeenageModeManager.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Integer.valueOf(TeenageModeManagerNew.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        C1315200kDj.LIZIZ(TeenageModeManager.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        C1315200kDj.LIZIZ(TeenageModeManagerNew.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        C1315200kDj.LIZJ(TeenageModeManager.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        C1315200kDj.LIZJ(TeenageModeManagerNew.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        TeenageModeManager.LJIIJJI = "fast_entrance";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIIIZ = "fast_entrance";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "TeenageModeSetting", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ISimPlayerService.Companion.get().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.getClass();
        return Boolean.valueOf(TeenageModeManager.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        return Boolean.valueOf(TeenageModeManagerNew.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ISimPlayerService.Companion.get().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("detail_enable_drag_down", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return C01VX.LIZ().createPlayer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if (poiSettingLIZ != null) {
            return poiSettingLIZ.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        if (CreationFriendsFeedCardCommonExperiment.LIZ.LIZ()) {
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ff();
        return new C0MPW() { // from class: X.0dhF
            @Override // X.C0MPW
            public final void LIZ() {
            }

            @Override // X.C0MPW
            public final void LIZIZ() {
            }

            @Override // X.C0MPW
            public final void LIZJ() {
            }

            @Override // X.C0MPW
            public final void LJ() {
            }

            @Override // X.C0MPW
            public final void LJFF() {
            }

            @Override // X.C0MPW
            public final void LJI() {
            }

            @Override // X.C0MPW
            public final void LJII() {
            }

            @Override // X.C0MPW
            public final void LJIIIIZZ() {
            }

            @Override // X.C0MPW
            public final void LJIIIZ() {
            }

            @Override // X.C0MPW
            public final void LJIIJJI() {
            }

            @Override // X.C0MPW
            public final void LJIIL() {
            }

            @Override // X.C0MPW
            public final void LJIILIIL() {
            }

            @Override // X.C0MPW
            public final void LJIILJJIL() {
            }

            @Override // X.C0MPW
            public final void LJIILL() {
            }

            @Override // X.C0MPW
            public final void LJIILLIIL() {
            }

            @Override // X.C0MPW
            public final void LJIJ() {
            }

            @Override // X.C0MPW
            public final void LJIJI() {
            }

            @Override // X.C0MPW
            public final void LJIJJ() {
            }

            @Override // X.C0MPW
            public final void LJIJJLI() {
            }

            @Override // X.C0MPW
            public final void LJIL() {
            }

            @Override // X.C0MPW
            public final void LJJ() {
            }

            @Override // X.C0MPW
            public final void LJJI() {
            }

            @Override // X.C0MPW
            public final void LJJIFFI() {
            }

            @Override // X.C0MPW
            public final void LJJIIJ() {
            }

            @Override // X.C0MPW
            public final void LJJIIJZLJL() {
            }

            @Override // X.C0MPW
            public final void LJJIIZ() {
            }

            @Override // X.C0MPW
            public final void LJJIJ() {
            }

            @Override // X.C0MPW
            public final void LJJIJIIJIL() {
            }

            @Override // X.C0MPW
            public final boolean LJJIIZI(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return fragment instanceof C0LML;
            }

            @Override // X.C0MPW
            public final int LIZLLL(boolean z) {
                return CommentServiceImpl.LLLL().LIZLLL(z);
            }

            @Override // X.C0MPW
            public final String LJIIZILJ(SharePackage sharePackage) {
                Aweme awemeLIZIZ;
                if (sharePackage == null || !(sharePackage instanceof CommentSharePackage) || (awemeLIZIZ = C1064410dhE.LIZIZ(sharePackage)) == null) {
                    return null;
                }
                return awemeLIZIZ.getAid();
            }

            @Override // X.C0MPW
            public final Map LJJII(String str) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLD(str, linkedHashMap);
                return linkedHashMap;
            }

            @Override // X.C0MPW
            public final Bundle LJJIII(SharePackage sharePackage) {
                CommentSharePackage commentSharePackage;
                String str;
                String uid;
                String str2;
                String str3;
                String str4;
                User userLIZIZ;
                String string = null;
                if (sharePackage == null || !(sharePackage instanceof CommentSharePackage) || (commentSharePackage = (CommentSharePackage) sharePackage) == null) {
                    return null;
                }
                Bundle bundle = new Bundle();
                CommentRoot<?> commentRoot = commentSharePackage.b;
                if (commentRoot != null) {
                    str = commentRoot.LIZ;
                } else {
                    str = null;
                }
                bundle.putString("group_id", str);
                CommentRoot<?> commentRoot2 = commentSharePackage.b;
                if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
                    uid = userLIZIZ.getUid();
                } else {
                    uid = null;
                }
                bundle.putString("author_id", uid);
                String str5 = "0";
                if (commentSharePackage.a.getEmoji() == null) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                bundle.putString("contain_gif", str2);
                if (C1044620dBJ.LJJIJIIJI(commentSharePackage.a) || C1044620dBJ.LJIJJ(commentSharePackage.a) == null) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                bundle.putString("contain_video", str3);
                if (!C1044620dBJ.LJJIJIIJI(commentSharePackage.a)) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                bundle.putString("contain_image", str4);
                if (commentSharePackage.a.getCommentAudio() != null) {
                    str5 = ProfileManager.VERSION;
                }
                bundle.putString("contain_audio", str5);
                Object cid = commentSharePackage.a.getCid();
                if (cid == null) {
                    cid = 0;
                }
                bundle.putString("comment_id", cid.toString());
                Emoji emoji = commentSharePackage.a.getEmoji();
                if (emoji != null) {
                    string = Long.valueOf(emoji.getId()).toString();
                }
                bundle.putString("emoji_id", string);
                return bundle;
            }

            @Override // X.C0MPW
            public final void LJIIJ(SharePackage sharePackage, IIMContact contact) {
                CommentSharePackage commentSharePackage;
                String uid;
                String str;
                String str2;
                String str3;
                String string;
                Serializable linkedHashMap;
                Intrinsics.checkNotNullParameter(contact, "contact");
                IMContact iMContact = (IMContact) contact;
                String string2 = null;
                if (sharePackage != null && (sharePackage instanceof CommentSharePackage) && (commentSharePackage = (CommentSharePackage) sharePackage) != null) {
                    CommentRoot<?> commentRoot = commentSharePackage.b;
                    Comment comment = commentSharePackage.a;
                    Bundle extras = commentSharePackage.getExtras();
                    if (commentRoot != null && iMContact != null && comment != null) {
                        Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(commentSharePackage);
                        if (extras != null) {
                            extras.putString("parent_enter_from", comment.getEnterFrom());
                            extras.putString("sort_tags", comment.getSortTags());
                            extras.putString("parent_sort_tags", comment.getParentSortTags());
                            extras.putInt("is_ai_comment", comment.getAiCloneComment());
                            extras.putInt("is_reply_ai_comment", comment.getReplyAiCloneComment());
                            Bundle extras2 = commentSharePackage.getExtras();
                            if (extras2 != null) {
                                string = extras2.getString("enter_method");
                            } else {
                                string = null;
                            }
                            extras.putString("enter_method", string);
                            Bundle extras3 = commentSharePackage.getExtras();
                            if (extras3 != null) {
                                linkedHashMap = extras3.getSerializable("comment_mob_params");
                            } else {
                                linkedHashMap = null;
                            }
                            if (!(linkedHashMap instanceof HashMap) || linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap();
                            }
                            FragmentBundleDataDelegateKt.put(extras, "comment_mob_params", linkedHashMap);
                            extras.putString("clue_is_biz_account", AdAppendLogUtils.LJIIIIZZ().LJFF(awemeExtractAwemeFromSharePackage));
                        }
                        String str4 = commentRoot.LIZ;
                        Object cid = comment.getCid();
                        if (cid == null) {
                            cid = 0;
                        }
                        String string3 = cid.toString();
                        User userLIZIZ = commentRoot.LIZIZ();
                        if (userLIZIZ != null) {
                            uid = userLIZIZ.getUid();
                        } else {
                            uid = null;
                        }
                        Emoji emoji = comment.getEmoji();
                        String str5 = ProfileManager.VERSION;
                        if (emoji == null) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        if (!C1044620dBJ.LJJIJIIJI(comment)) {
                            str2 = "0";
                        } else {
                            str2 = ProfileManager.VERSION;
                        }
                        if (C1044620dBJ.LJJIJIIJI(comment) || C1044620dBJ.LJIJJ(comment) == null) {
                            str3 = "0";
                        } else {
                            str3 = ProfileManager.VERSION;
                        }
                        if (comment.getCommentAudio() == null) {
                            str5 = "0";
                        }
                        Emoji emoji2 = comment.getEmoji();
                        if (emoji2 != null) {
                            string2 = Long.valueOf(emoji2.getId()).toString();
                        }
                        LegacyLoggerKt.LJIILIIL(str4, string3, uid, str, str2, str3, str5, string2, iMContact, extras);
                    }
                }
            }

            @Override // X.C0MPW
            public final void LJJIJIIJI(View view, int i, float f) {
                Intrinsics.checkNotNullParameter(view, "view");
                C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
                c1317904z0LIZ.LIZJ.setColor(i);
                c1317904z0LIZ.LIZJ.setShape(0);
                c1317904z0LIZ.LIZJ.setCornerRadius(f);
                c1317904z0LIZ.LIZJ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new PreferenceTagShowPersistence(ComplianceServiceProvider.antiAddictionService().LJJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return PendantFactoryImpl.LJII().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().tf();
        return new InterfaceC1745120vP9() { // from class: X.0LYL
            @Override // X.InterfaceC1745120vP9
            public final void LIZ(int i, Context context, String str) {
                if (context != null && str != null && str.length() != 0) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, str, null, null, i, false, null, false, 236, null);
                }
            }

            @Override // X.InterfaceC1745120vP9
            public final void LIZIZ(Context context, int i, int i2, int i3) throws Resources.NotFoundException {
                String string;
                Resources resources;
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(i);
                } else {
                    string = null;
                }
                LIZ(i2, context, string);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Af();
        return new InterfaceC1850890y9k() { // from class: X.0Gs3
            @Override // X.InterfaceC1850890y9k
            public final void LIZ() {
            }

            @Override // X.InterfaceC1850890y9k
            public final void unregister() {
                EventBusWrapper.unregister(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onChallengeClickEvent(ChallengeDetailFirstFetchSuccessEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                EventBusWrapper.post(new C433250Gs4(event.LIZ(), event.LIZIZ()));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        FlashMobDetailApi.LIZ.getClass();
        return C1302020jsT.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(LiveOuterService.LLLLLLIL().isLiveAvailable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().We();
        return new InterfaceC1727610uwu() { // from class: X.0eJx
            @Override // X.InterfaceC1727610uwu
            public final void LJFF() {
            }

            @Override // X.InterfaceC1727610uwu
            public final void LJII() {
            }

            @Override // X.InterfaceC1727610uwu
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1727610uwu
            public final boolean LJ() {
                return C1746010vQa.LIZJ;
            }

            @Override // X.InterfaceC1727610uwu
            public final Class<?> getDetailActivityClass() {
                return DetailActivity.class;
            }

            @Override // X.InterfaceC1727610uwu
            public final boolean LIZ(Activity activity) {
                return activity instanceof DetailActivity;
            }

            @Override // X.InterfaceC1727610uwu
            public final boolean LJI(Activity activity) {
                return activity instanceof AnonymousClass1463;
            }

            @Override // X.InterfaceC1727610uwu
            public final List<IMContact> LIZIZ(String str) {
                return C1088190eJa.LIZIZ.LIZIZ(str);
            }

            @Override // X.InterfaceC1727610uwu
            public final List<IMContact> LIZLLL(String str) {
                return C1088190eJa.LIZIZ.LIZLLL(str);
            }

            @Override // X.InterfaceC1727610uwu
            public final View LIZJ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return C1088190eJa.LIZIZ.LIZJ(context);
            }

            @Override // X.InterfaceC1727610uwu
            public final boolean LJIIIIZZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return DetailFeedManager.LIZJ(activity);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().sg();
        return new InterfaceC579990MiA() { // from class: X.0Mhu
            @Override // X.InterfaceC579990MiA
            public final DspMusicStateManager LIZ() {
                return new DspMusicStateManager();
            }

            @Override // X.InterfaceC579990MiA
            public final DspMusicCardHandler LIZIZ() {
                return new DspMusicCardHandler();
            }

            @Override // X.InterfaceC579990MiA
            public final boolean LIZLLL(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Lazy<Boolean> lazy = DspMusicStateManager.LJ;
                return C579910Mi2.LJFF(activity);
            }

            @Override // X.InterfaceC579990MiA
            public final void LIZJ(Message currentMessage, BaseContent baseContent, Context context) {
                Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (baseContent instanceof DspMusicContent) {
                    MusicDetailInfoCellLogic.Companion.getClass();
                    C579820Mht.LIZ(currentMessage, (DspMusicContent) baseContent, context);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int i = C14HE.LJIIL;
        return Boolean.valueOf(C920003bv.LIZ.LJJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().sf();
        return new IDuoshanBizAbility() { // from class: X.0UPm
            @Override // com.aweme.im.platform.host.business.duoshan.IDuoshanBizAbility
            public final void LIZIZ(int i, View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                C046B.LIZ(i, itemView);
            }

            @Override // com.aweme.im.platform.host.business.duoshan.IDuoshanBizAbility
            public final void LIZ(DuxTextView view, IDuoshanBizAbility.DuoshanViewBgSizeProxy size) {
                DuoshanViewBgSize duoshanViewBgSize;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(size, "size");
                C816960VuV c816960VuV = C816960VuV.LIZIZ;
                if (C0UIB.LIZ[size.ordinal()] == 1) {
                    duoshanViewBgSize = DuoshanViewBgSize.SMALL;
                } else {
                    duoshanViewBgSize = DuoshanViewBgSize.DEFAULT;
                }
                c816960VuV.LIZIZ(view, duoshanViewBgSize);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().mg();
        return new InterfaceC579540MhR() { // from class: X.0MhQ
            @Override // X.InterfaceC579540MhR
            public final boolean LIZIZ(Object obj) {
                return obj instanceof EnterpriseCustomizedCardWithFixedHeightContent;
            }

            @Override // X.InterfaceC579540MhR
            public final boolean LIZJ(Object obj) {
                return obj instanceof EnterpriseCustomizedCardContent;
            }

            @Override // X.InterfaceC579540MhR
            public final boolean LIZLLL(Object obj) {
                return obj instanceof ProductListContent;
            }

            @Override // X.InterfaceC579540MhR
            public final EnterpriseCustomizedCardWithFixedHeightContent LIZ(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                return EnterpriseCustomizedCardWithFixedHeightContent.Companion.fromSharePackage(sharePackage);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().af();
        return new C03VZ() { // from class: X.03VY
            @Override // X.C03VZ
            public final void LIZ(String str, JSONObject jsonObject, Bundle bundle) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                if (MobExp.LIZ()) {
                    Map<String, String> mapLJII = C1697090u9g.LJII(str, "share_video", null, AwemeService.LJIJI().getAwemeById(bundle.getString("aweme_id")), null, Boolean.FALSE);
                    if (mapLJII != null) {
                        for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                            if (StringExtKt.isNotNullOrEmpty(entry.getValue())) {
                                jsonObject.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_use_alien_prop_special_button", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().hf();
        return new InterfaceC1860580yPN() { // from class: X.0iCw
            @Override // X.InterfaceC1860580yPN
            public final void LIZ() {
            }

            @Override // X.InterfaceC1860580yPN
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1860580yPN
            public final boolean LJFF(int i) {
                return ProcessRuntime.INSTANCE.checkProcessMulti(i);
            }

            @Override // X.InterfaceC1860580yPN
            public final void LJI(InterfaceC1237800iCt task) {
                Intrinsics.checkNotNullParameter(task, "task");
                Lego.INSTANCE.commit(new LegoTaskProxyKt$unwrap$1(task));
            }

            @Override // X.InterfaceC1860580yPN
            public final void LIZIZ(final AbstractC20457614uZ task) {
                Intrinsics.checkNotNullParameter(task, "task");
                Lego lego = Lego.INSTANCE;
                if (!task.LIZIZ()) {
                    lego.commit(new LegoTask() { // from class: com.aweme.im.platform.host.performance.LegoTaskProxyKt$unwrap$3
                        public final /* synthetic */ int b = 4;

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoTask.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoTask.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoTask.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return LegoTask.CC.$default$getResourceType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoTask.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ int getState() {
                            return LegoTask.CC.$default$getState(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ String key() {
                            return getClass().getSimpleName();
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ ProcessType process() {
                            return ProcessType.MAIN;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ boolean serialExecute() {
                            return LegoTask.CC.$default$serialExecute(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final int targetProcess() {
                            return task.targetProcess();
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final WorkType type() {
                            if (this.b == 4) {
                                return WorkType.BOOT_FINISH;
                            }
                            return WorkType.BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            task.run();
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("base IMTask can't be unwrap to LegoTask");
            }

            @Override // X.InterfaceC1860580yPN
            public final void LIZLLL(final FetchIMFollowListRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                requestTransaction.addRequest(new LegoRequest() { // from class: com.aweme.im.platform.host.performance.LegoTaskProxyKt$unwrap$2
                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
                    public final /* synthetic */ Worker.Result doWork() {
                        return LegoRequest.CC.$default$doWork(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ Condition getCondition() {
                        return LegoRequest.CC.$default$getCondition(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ int getPriority() {
                        return LegoRequest.CC.$default$getPriority(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ ResourceType getResourceType() {
                        return ResourceType.REMOTE_IO;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ ScheduleType getScheduleType() {
                        return LegoRequest.CC.$default$getScheduleType(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ Worker getWorker() {
                        LegoComponent.CC.$default$getWorker(this);
                        return this;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                    public final /* synthetic */ String key() {
                        return getClass().getSimpleName();
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ void run(Context context) {
                        LegoRequest.CC.$default$run(this, context);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ int targetProcess() {
                        return LegoComponent.CC.$default$targetProcess(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
                    public final RequestType type() {
                        RequestTypeStub requestTypeStubType = request.type();
                        Intrinsics.checkNotNullParameter(requestTypeStubType, "<this>");
                        int i = C1237820iCv.LIZJ[requestTypeStubType.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        return RequestType.IDLE;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                return RequestType.SPARSE;
                            }
                            return RequestType.NORMAL;
                        }
                        return RequestType.P0;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
                    public final void request(Context context, boolean z) {
                        request.request();
                    }
                });
                requestTransaction.commit();
            }

            @Override // X.InterfaceC1860580yPN
            public final void LJ(InterfaceC1237800iCt task) {
                Intrinsics.checkNotNullParameter(task, "task");
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new LegoTaskProxyKt$unwrap$1(task));
                transaction.commit();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MixDetailApi.LIZ.getClass();
        return MixDetailApi.Companion.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().we();
        return new InterfaceC1297080jkV() { // from class: X.0jkR
            @Override // X.InterfaceC1297080jkV
            public void onDispatchTouchEvent(LifecycleObserver lifecycleObserver, MotionEvent motionEvent) {
                C19X2 c19x2;
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
                if ((lifecycleObserver instanceof C19X2) && (c19x2 = (C19X2) lifecycleObserver) != null && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null) {
                    iCommerceNationalTaskServiceLJJIIJZLJL.onDispatchTouchEvent(c19x2, motionEvent);
                }
            }

            @Override // X.InterfaceC1297080jkV
            public final LifecycleObserver LIZ(String str, String str2) {
                kotlin.Pair<String, String> pairLIZLLL;
                ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                if (iCommerceNationalTaskServiceLJJIIJZLJL != null && Intrinsics.areEqual(str, "others_homepage") && iCommerceNationalTaskServiceLJJIIJZLJL.LJIIJ(str2) && (pairLIZLLL = iCommerceNationalTaskServiceLJJIIJZLJL.LIZLLL()) != null) {
                    return iCommerceNationalTaskServiceLJJIIJZLJL.LJIIIIZZ(pairLIZLLL.getFirst(), pairLIZLLL.getSecond());
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().uf();
        return new InterfaceC1845690y1M() { // from class: X.0LJk
            @Override // X.InterfaceC1845690y1M
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LJII() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LJIIJJI() {
            }

            @Override // X.InterfaceC1845690y1M
            public final void LJFF(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                EventBus.getDefault().post(new C0LHU(-1));
            }

            @Override // X.InterfaceC1845690y1M
            public final ThirdShareParamsStub LJIIIIZZ(Bundle bundle) {
                Serializable serializable;
                ThirdShareParams thirdShareParams;
                if (bundle != null) {
                    serializable = bundle.getSerializable("third_share_param");
                } else {
                    serializable = null;
                }
                if (!(serializable instanceof ThirdShareParams) || (thirdShareParams = (ThirdShareParams) serializable) == null) {
                    return null;
                }
                return C544930LIq.LIZ(thirdShareParams);
            }

            @Override // X.InterfaceC1845690y1M
            public final ThirdShareParamsStub LIZ(String str) {
                ThirdShareParamsStub thirdShareParamsStubLIZ = null;
                if (str == null) {
                    return null;
                }
                try {
                    ThirdShareParams thirdShareParams = (ThirdShareParams) GsonUtil.LJ(ThirdShareParams.class, str);
                    if (thirdShareParams != null) {
                        thirdShareParamsStubLIZ = C544930LIq.LIZ(thirdShareParams);
                        return thirdShareParamsStubLIZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.o.ope132", "pathishp", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e(e);
                }
                return thirdShareParamsStubLIZ;
            }

            @Override // X.InterfaceC1845690y1M
            public final ThirdShareParamsStub LJIIL(ShareFromThirdPartModel shareFromThirdPartModel) {
                C544910LIo c544910LIo = new C544910LIo();
                c544910LIo.LIZ.setAppName(shareFromThirdPartModel.getAppName());
                c544910LIo.LIZ.setPackageName(shareFromThirdPartModel.getThirdPackage());
                c544910LIo.LIZ.setClientKey(shareFromThirdPartModel.getThirdClientKey());
                c544910LIo.LIZ.setLinkId(shareFromThirdPartModel.getThirdLinkId());
                c544910LIo.LIZ.setShareType(shareFromThirdPartModel.getThirdShareType());
                c544910LIo.LIZ.setInviteAppId(Integer.valueOf(shareFromThirdPartModel.getThirdInviteAppId()));
                c544910LIo.LIZ.setAppIcon(shareFromThirdPartModel.getAppIcon());
                c544910LIo.LIZ(shareFromThirdPartModel.getColdStart());
                c544910LIo.LIZIZ(shareFromThirdPartModel.getSdkVersion());
                c544910LIo.LIZ.setImSelectNumber(shareFromThirdPartModel.getImSelectNumber());
                c544910LIo.LIZ.setSdkLaunchTime(shareFromThirdPartModel.getSdkLaunchTime());
                c544910LIo.LIZ.setShareLaunchTime(shareFromThirdPartModel.getShareLaunchTime());
                c544910LIo.LIZ.setExtraMsg(shareFromThirdPartModel.getExtraMsg());
                return C544930LIq.LIZ(c544910LIo.LIZ);
            }

            @Override // X.InterfaceC1845690y1M
            public final Dialog LJ(Activity activity, ThirdShareParamsStub thirdShareParams) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(thirdShareParams, "thirdShareParams");
                IOpenplatformService companion = IOpenplatformService.LIZ.getInstance();
                ThirdShareParams thirdShareParams2 = new ThirdShareParams();
                thirdShareParams2.setShareType(thirdShareParams.getShareType());
                thirdShareParams2.setAppName(thirdShareParams.getAppName());
                thirdShareParams2.setPackageName(thirdShareParams.getPackageName());
                thirdShareParams2.setClientKey(thirdShareParams.getClientKey());
                thirdShareParams2.setLinkId(thirdShareParams.getLinkId());
                thirdShareParams2.setInviteAppId(thirdShareParams.getInviteAppId());
                thirdShareParams2.setSdkVersion(thirdShareParams.getSdkVersion());
                thirdShareParams2.setColdStart(thirdShareParams.getColdStart());
                thirdShareParams2.setAppIcon(thirdShareParams.getAppIcon());
                thirdShareParams2.setSdkLaunchTime(thirdShareParams.getSdkLaunchTime());
                thirdShareParams2.setShareLaunchTime(thirdShareParams.getShareLaunchTime());
                thirdShareParams2.setImSelectNumber(thirdShareParams.getImSelectNumber());
                thirdShareParams2.setExtraMsg(thirdShareParams.getExtraMsg());
                return companion.LJIIZILJ(activity, thirdShareParams2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0LIZ] */
            @Override // X.InterfaceC1845690y1M
            public final void LJI(String secUserId, String roomId, int i, final Function4<? super String, ? super Integer, ? super String, ? super Integer, Unit> onSuccess, final Function2<? super Integer, ? super String, Unit> onError) {
                Intrinsics.checkNotNullParameter(secUserId, "secUserId");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onError, "onError");
                IOpenplatformService.LIZ.getInstance().LJ(secUserId, roomId, i, new InterfaceC544880LIl() { // from class: X.0LIZ
                    @Override // X.InterfaceC544880LIl
                    public final void onError(String errMsg) {
                        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                        onError.invoke(-1, errMsg);
                    }

                    @Override // X.InterfaceC544880LIl
                    public final void LIZ(Integer num, Integer num2, String str, String str2) {
                        onSuccess.invoke(str, num, str2, num2);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return DspBaseHelper.LJIIJ().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return IMusicExternalServiceKt.LIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().permission();
        return new InterfaceC536340Ktx() { // from class: X.0KwH
            @Override // X.InterfaceC536340Ktx
            public final Intent LIZIZ() {
                return PermissionKeeperBusinessService.LIZ().LIZIZ();
            }

            @Override // X.InterfaceC536340Ktx
            public final boolean LJ(Context context, String permission) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permission, "permission");
                return EzPermission.isGranted(context, permission);
            }

            @Override // X.InterfaceC536340Ktx
            public final boolean LIZJ(Context context, String... permissions) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(permissions, permissions.length));
            }

            @Override // X.InterfaceC536340Ktx
            public final void LIZLLL(Activity activity, final Function2 onPermanentDenied, final Function3 onResult) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(onPermanentDenied, "onPermanentDenied");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-fe_method_ImDownloadFileMethod"));
                ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0JYQ
                    @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                    public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        Intrinsics.checkNotNullParameter(continuation, "continuation");
                        onPermanentDenied.invoke(deniedList, continuation);
                    }
                });
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.08wn
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        onResult.invoke(Boolean.valueOf(z), grantedList, deniedList);
                    }
                });
            }

            @Override // X.InterfaceC536340Ktx
            public final void LJFF(Activity activity, String certToken, final C19777512Jm onResult) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(certToken, "certToken");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with(certToken));
                ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Je0
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        onResult.invoke(Boolean.valueOf(z), grantedList, deniedList);
                    }
                });
            }

            @Override // X.InterfaceC536340Ktx
            public final void LJI(final Activity activity, final Function2 onDeniedAlways, final Function3 onResult, Function0 onAllow) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(onDeniedAlways, "onDeniedAlways");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                Intrinsics.checkNotNullParameter(onAllow, "onAllow");
                TimonMedia.ExtraInfo extraInfo = new TimonMedia.ExtraInfo("bpea-fe_method_ImDownloadFileMethod", true, false, null, false);
                extraInfo.LIZIZ = new Function3<Boolean, String[], String[], Unit>() { // from class: com.aweme.im.platform.host.basic.permission.PermissionAbilityImpl$requestWritePermission$extraInfo$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String[] strArr, String[] strArr2) {
                        boolean zBooleanValue = bool.booleanValue();
                        String[] grantedList = strArr;
                        String[] deniedList = strArr2;
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        ArrayList arrayList = new ArrayList();
                        for (String str : deniedList) {
                            if (!ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                                arrayList.add(str);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            onDeniedAlways.invoke(arrayList.toArray(new String[0]), new ALambdaS8S0410000_10(activity, (Activity) onResult, (Function3<? super Boolean, ? super String[], ? super String[], Unit>) zBooleanValue, (boolean) grantedList, deniedList, (String[]) 0));
                        } else {
                            onResult.invoke(Boolean.valueOf(zBooleanValue), grantedList, deniedList);
                        }
                        return Unit.INSTANCE;
                    }
                };
                TimonMedia.withWritePermission(activity, extraInfo, TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS843S0100000_12(onAllow, (Function0<Unit>) 0));
            }

            @Override // X.InterfaceC536340Ktx
            public final void LJII(Activity activity, String certToken, List<String> permissionGroup, final Function3<? super Boolean, ? super List<String>, ? super List<String>, Unit> onResult) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(certToken, "certToken");
                Intrinsics.checkNotNullParameter(permissionGroup, "permissionGroup");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with(certToken));
                ezPermissionRequestBuilderWith.permissions(permissionGroup);
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.08wo
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                        onResult.invoke(Boolean.valueOf(z), grantedList, deniedList);
                    }
                });
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ReuseMobParamModel(-1L, false, 0, 0, 0L, 0L, 0L, 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().preload();
        return new InterfaceC1754230vdq() { // from class: X.0jhs
            @Override // X.InterfaceC1754230vdq
            public final String getPreloadStatus() {
                return BaseSessionListPreloadTask.b;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (MusicDetailPageStyleOptimized.LJFF() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (MusicDetailPageStyleOptimized.LJFF() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (MusicDetailPageStyleOptimized.LJFF() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (MusicDetailPageStyleOptimized.LJFF() == 5) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return ABManager.getInstance().getStringValue(true, "hit_music_one_key_entrance_bottom_text", 31744, "一键成片");
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ge();
        return new InterfaceC1732460v4j() { // from class: X.0MiR
            @Override // X.InterfaceC1732460v4j
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1732460v4j
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1732460v4j
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1732460v4j
            public final void LIZ(Object shareLongVideoContent) {
                Intrinsics.checkNotNullParameter(shareLongVideoContent, "shareLongVideoContent");
                C16ET c16etLIZ = C1726060uuP.LIZ("aweme://aweme/related_video_detail", "share_long_video");
                c16etLIZ.LIZJ.putExtra(Scene.SCENE_SERVICE, "long_video");
                c16etLIZ.LIZJ.putExtra("aweme_id", ((ShareLongVideoContent) shareLongVideoContent).getAwemeId());
                c16etLIZ.LIZJ.putExtra("from_page", "chat");
                c16etLIZ.LIZJ.putExtra("enter_from", "chat");
                c16etLIZ.LIZJ.putExtra("previous_page", "chat");
                c16etLIZ.LIZIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ee();
        return new InterfaceC1848900y6X() { // from class: X.0e7T
            @Override // X.InterfaceC1848900y6X
            public final boolean LIZ() {
                return SchoolService.INSTANCE.LIZ();
            }

            @Override // X.InterfaceC1848900y6X
            public final int LIZIZ() {
                return SchoolService.INSTANCE.LIZIZ();
            }

            @Override // X.InterfaceC1848900y6X
            public final boolean LIZLLL() {
                InterfaceC1080690e7U interfaceC1080690e7ULJIIZILJ = SchoolService.INSTANCE.LJIIZILJ();
                if (interfaceC1080690e7ULJIIZILJ == null || !interfaceC1080690e7ULJIIZILJ.LIZ(Boolean.TRUE, "im_online_user_list")) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1848900y6X
            public final void LIZJ(Aweme aweme, String str, Function2<? super String, ? super String, Unit> builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                SchoolService schoolService = SchoolService.INSTANCE;
                C2025607pr c2025607pr = new C2025607pr();
                c2025607pr.LIZ = str;
                schoolService.LJ(aweme, new C2025707ps(c2025607pr), builder);
            }

            @Override // X.InterfaceC1848900y6X
            public final void LJ(final Activity activity, String schoolId, final Function1 showLoading) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schoolId, "schoolId");
                Intrinsics.checkNotNullParameter(showLoading, "showLoading");
                SchoolService.INSTANCE.LIZJ(new InterfaceC296260Bcb() { // from class: X.0e6P
                    public final /* synthetic */ String LIZJ = "message";

                    @Override // X.InterfaceC296260Bcb
                    public final void LIZIZ() {
                        showLoading.invoke(Boolean.FALSE);
                    }

                    @Override // X.InterfaceC296260Bcb
                    public final void LIZJ() {
                        showLoading.invoke(Boolean.TRUE);
                    }

                    @Override // X.InterfaceC296260Bcb
                    public final void LIZ(String schoolName, String schoolId2) {
                        Intrinsics.checkNotNullParameter(schoolName, "schoolName");
                        Intrinsics.checkNotNullParameter(schoolId2, "schoolId");
                        SchoolService.INSTANCE.LJIJI(activity, this.LIZJ, schoolId2, null, null, null);
                    }
                }, "message", activity, schoolId);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "已开启自动解锁本剧");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null) {
            return poiSettingLIZ.LIZIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().If();
        return new InterfaceC1241430iIk() { // from class: X.0iIi
            @Override // X.InterfaceC1241430iIk
            public final boolean LIZ(String str, String str2) {
                Object objCreateFailure;
                boolean zLJIIL;
                try {
                    objCreateFailure = Boolean.valueOf(Uri.parse(str).isHierarchical());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.aw.i.pla.hos.bu.sec.sec29", "chwaksaf2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (str != null && str.length() != 0 && Intrinsics.areEqual(objCreateFailure, Boolean.TRUE)) {
                    SecurityServiceImpl.LJIIIIZZ().LIZLLL();
                    C1236000i9z c1236000i9z = C1236000i9z.LIZ;
                    if (str2 == null) {
                        str2 = "unknown_source_type";
                    }
                    zLJIIL = c1236000i9z.LJIIL(str, "im_".concat(str2));
                } else {
                    zLJIIL = true;
                }
                if (!((Boolean) IMRouteSqrSettings.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return zLJIIL;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_edit_flow_is_simple", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_flow_showNow_isAdded_switch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_edit_flow_simple_avatar_type", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ne();
        return new C0MPK() { // from class: X.0Mic
            @Override // X.C0MPK
            public final boolean LIZJ() {
                return NewMergeMsgSendSlice.LIZLLL;
            }

            @Override // X.C0MPK
            public final boolean LIZ() {
                ImCopyShareMergeABManager.ShareMergeRefactorConfig shareMergeRefactorConfig = C580520Mj1.LIZ;
                return C580520Mj1.LIZIZ;
            }

            @Override // X.C0MPK
            public final boolean LIZIZ(Message message) {
                ShareMergeContent shareMergeContent;
                Intrinsics.checkNotNullParameter(message, "message");
                if (!C580520Mj1.LIZIZ) {
                    return false;
                }
                Object contentObj = message.getContentObj();
                if (!(contentObj instanceof ShareMergeContent) || (shareMergeContent = (ShareMergeContent) contentObj) == null) {
                    return false;
                }
                return shareMergeContent.isCopy();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_edit_flow_is_avatar_first", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_edit_flow_max_show_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_edit_flow_show_interval", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_edit_flow_only_avatar_nickname", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("location_flow_pager_adapter_fix_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return C1341280ktn.LIZ("ProfileFeedBottomCollectPresenter", AFLambdaS386S0000000_28.get$arr$(132));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ae();
        return new InterfaceC1865800yXn() { // from class: X.07hh
            @Override // X.InterfaceC1865800yXn
            public final boolean LIZIZ() {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
                if (value != null && value.LIZ) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Xf();
        return new InterfaceC1859970yOO() { // from class: X.0jEI
            @Override // X.InterfaceC1859970yOO
            public final boolean LIZ() {
                return TeenQualityServiceProxy.INSTANCE.LIZ();
            }

            @Override // X.InterfaceC1859970yOO
            public final boolean isChildrenMode() {
                return C10W6.LJIIIZ();
            }

            @Override // X.InterfaceC1859970yOO
            public final boolean LJFF(Activity activity) {
                return activity instanceof InterfaceC1314980kDN;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("cf_feed_forbid_click_music_cover", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().Ke();
        return UgAbilityImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        FlashMobDetailApi.LIZ.getClass();
        return C1302020jsT.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PlatformAbility.LIZIZ.LIZ().wf();
        return new InterfaceC1732250v4O() { // from class: X.0LqB
            @Override // X.InterfaceC1732250v4O
            public final boolean LIZIZ(Aweme aweme) {
                return C0M0Q.LIZ(aweme);
            }

            @Override // X.InterfaceC1732250v4O
            public final void LIZ(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                C1848800y6N.LJJJLZIJ(conversationId, "chat", "publish");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://im/shoot_group_sticker?cid=");
                sb.append(conversationId);
                C1726060uuP.LIZJ(StringBuilderCache.release(sb), "group_sticker_publish", "smart_router");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(FlashMobCollectStatus.DEFAULT);
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(C1335670kkk.LIZ);
        return mutableLiveData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ReuseMobParamModel(-1L, false, 0, 0, 0L, 0L, 0L, 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ReuseMobParamModel(-1L, false, 0, 0, 0L, 0L, 0L, 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(!TeenLaunchMobOpt.INSTANCE.isEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenAmeBaseFragment_fitsStatusBarOverlap"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedPanel_doAdaptation"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedPanel_fpsMonitor"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedViewHolder_bind"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedViewHolder_initView"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenFeedViewHolder_init"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenFeedViewHolder_bind"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenFeedViewHolder_onViewHolderSelected_seekbar"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenFeedViewHolder_onViewHolderSelected_landscapePlayEntrance"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenFeedViewHolder_onViewHolderSelected_feedDescModule"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a9e));
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchPreloadExp.LIZIZ("TeenBaseFeedFragment_createPreloadScene"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedFragment_initQUIManager"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenPlayerImpl_startLoadProgressThumbRx"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenBaseFeedVideoMobComponent_initMobPresenter"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Lazy<int[]> lazy = TeenAlbumViewHolder.q;
        return C10K4.LIZ(201);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("MainBottomTabView_init"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("MainBottomTabView_setActivity_observeTopTabChangedIfNeeded"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("MainBottomTabView_setTabs_TeenC2RecommendExp"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainActivity_onResume"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainActivity_setStatusBarColor"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainFragment_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomePageUmbrellaComponent_initActions"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomePageFragment_fitsStatusBarOverlap"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomePageFragment_initViewModel"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomePageFragment_onTeenModeSettingsResponse"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomePageFragment_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_initViewModel_recommendC2SelectedEvent"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_initViewModel_noticeTabRedDot"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_initViewModel_recommendTabSelectedEvent"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_onTabSwitched"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_onViewCreated_accountTeenChangeListener"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_onViewCreated_discoverPopoverManager"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragment_onViewCreated_publishGuideHelper"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainFragmentProxy_initViewModel_updateEnterAweme"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainFragmentProxy_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMainPageFragmentUIInit_initViewAndTabs"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("HomeTopColorHelper_changeColor"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenHomeTabPopoverGuideComponent_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenMineTabPopoverGuideComponent_tryShowPopover"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenProfileAuthorFragment_initViews"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenAwemeListFragment_initStatus"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchPreloadExp.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("teen_record_subscribe_switch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("teen_feed_pre_cache_poll_time", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("teen_feed_pre_cache_use_cache_num", 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenRecommendContainerFragment_initVisibilityChangeListener"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenRecommendContainerFragment_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenRecommendFeedFragment_initVoiceSearch"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenSubscribeFeedFragment_initStatusView"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1340460ksT(true, true, 3000, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(TeenColdLaunchDelayExp.LIZ("TeenSubscribeFeedFragment_onViewCreated"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1310510k6A c1310510k6A = new C1310510k6A();
        c1310510k6A.LIZ = new InterfaceC1310500k69() { // from class: X.0k66
            @Override // X.InterfaceC1310500k69
            public final InterfaceC1310030k5O LIZ(final GeneralCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return new InterfaceC1310030k5O() { // from class: X.0k67
                    @Override // X.InterfaceC1310030k5O
                    public final GeneralCard getData() {
                        return card;
                    }

                    @Override // X.InterfaceC1310030k5O
                    public final int getViewType() {
                        int cardType = card.getCardType();
                        if (cardType == 1) {
                            return 3;
                        }
                        if (cardType != 2) {
                            if (cardType != 3) {
                                if (cardType != 4) {
                                    if (cardType == 5) {
                                        return 5;
                                    }
                                    if (cardType == 7) {
                                        return 7;
                                    }
                                    return 0;
                                }
                                return 2;
                            }
                            return 1;
                        }
                        return 4;
                    }
                };
            }
        };
        return c1310510k6A;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new C1340460ksT(true, true, 3000, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new LinearLayout.LayoutParams(UnitUtils.dp2px(90), -2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C1311730k88());
        return qGroupPresenter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = HomePageStartRecordHelper.LIZIZ;
        HomePageStartRecordHelper.LIZ = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new ReuseMobParamModel(-1L, false, 0, 0, 0L, 0L, 0L, 0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f062327));
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.monitorService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Long.valueOf(TimeUnit.DAYS.toMillis(1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f062328));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(-C08SH.LIZ(100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f062329));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return IMusicExternalServiceKt.LIZ().LJIIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_collection_bottom_toast_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Double.valueOf(ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) * 0.73d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "music_card_icon_simplify", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Float.valueOf(ApplicationUtil.INSTANCE.getApplication().getResources().getDimension(R.dimen.__res_0x7f070960));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Float.valueOf(ApplicationUtil.INSTANCE.getApplication().getResources().getDimension(R.dimen.uikit_default_title_bar_height));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        int[] iArr = TimingCloseAwemeWhiteSettings.LIZ;
        int[] iArr2 = (int[]) settingsManager.getValueSafely("timing_close_support_aweme_type", int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = TimingCloseAwemeWhiteSettings.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "share_aweme_report_url_replace", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ComplianceApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ComplianceApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ComplianceApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Integer numValueOf;
        String str = AddictionHighRiskManager.LJFF;
        TeenageModeManager.LIZ.getClass();
        TeenageModeSetting teenageModeSetting = TeenageModeManager.LIZLLL;
        if (teenageModeSetting != null) {
            numValueOf = Integer.valueOf(teenageModeSetting.getScreenTime());
        } else {
            numValueOf = null;
        }
        AddictionHighRiskManager.Companion.LIZ(numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Integer numValueOf;
        String str = AddictionHighRiskManager.LJFF;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZJ;
        if (teenageModeSettingNew != null) {
            numValueOf = Integer.valueOf(teenageModeSettingNew.screenTime());
        } else {
            numValueOf = null;
        }
        AddictionHighRiskManager.Companion.LIZ(numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【时间锁变更感知】初始值, curUserId:");
        sb.append(AddictionHighRiskManager.LJFF);
        sb.append(", lastTimeLockValue:");
        sb.append(AddictionHighRiskManager.LJI);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "anti_addict_use_pizza_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1316370kFc c1316370kFc = AddictionHighRiskExemptSettings.LIZ;
        C1316370kFc c1316370kFc2 = (C1316370kFc) settingsManager.getValueSafely("anti_addiction_high_risk_exempt", C1316370kFc.class, c1316370kFc);
        if (c1316370kFc2 != null) {
            return c1316370kFc2;
        }
        return c1316370kFc;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "user_mask_default_title_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "user_rest_mask_trigger_way", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = false;
        if (AntiAddictionNoticeExperimentHolder.LIZ() && ABManager.getInstance().getBooleanValue(true, "anti_addict_on_time_video_switch", 31744, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "chime_video_pre_cache_time", 31744, 150));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "anti_addict_relieve_video_revoke_interval", 31744, 120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("addiction_on_time_video_insert_check_interval", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = AntiAddictionNoticeSettingHolder.LIZ;
        return (C01W1) aBManager.getValueSafely(true, "awe_anti_addict_notice", 31744, C01W1.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (C961710b1a) ABManager.getInstance().getValueSafely(true, "anti_addict_time_management_schema", 31744, C961710b1a.class, TimeManagementSchemaSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"每隔30分钟", "每隔1小时", "每隔2小时", "每隔3小时", "每隔4小时", "每隔5小时", "每隔6小时", "每隔7小时", "每隔8小时"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"30分钟", "", "2小时", "", "4小时", "", "6小时", "", "8小时"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"每晚21:00", "每晚21:30", "每晚22:00", "每晚22:30", "每晚23:00", "每晚23:30", "每晚00:00", "每晚00:30", "每晚01:00"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"21:00", "", "22:00", "", "23:00", "", "00:00", "", "01:00"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"每隔0.5小时", "每隔1小时", "每隔2小时", "每隔3小时", "每隔4小时", "每隔5小时", "每隔6小时", "每隔7小时", "每隔8小时"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0.5小时", "", "2小时", "", "4小时", "", "6小时", "", "8小时"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"21:00", "", "22:00", "", "23:00", "", "00:00", "", "01:00"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"每晚21:00", "每晚21:30", "每晚22:00", "每晚22:30", "每晚23:00", "每晚23:30", "每晚00:00", "每晚00:30", "每晚01:00"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "user_mask_style_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        TeenageModeManager.LIZ.getClass();
        if (TeenageModeManager.LIZLLL() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
        if (teenageModeSettingNew != null && teenageModeSettingNew.minorModeType() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int iMinorModeType;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
        if (teenageModeSettingNew != null) {
            iMinorModeType = teenageModeSettingNew.minorModeType();
        } else {
            iMinorModeType = -1;
        }
        return Integer.valueOf(iMinorModeType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Boolean boolValueOf = TeenageModeManagerNew.LJII;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(TeenModeSpHelper.LIZ().getBoolean("server_teen_mode_has_processed", false));
            TeenageModeManagerNew.LJII = boolValueOf;
        }
        return Boolean.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Lazy lazy = TeenageEERefactorExp.LIZ;
        return (String) TeenageEERefactorExp.LIZ(get$arr$(186), get$arr$(187));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int iMinorModeType;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
        if (teenageModeSettingNew != null) {
            iMinorModeType = teenageModeSettingNew.minorModeType();
        } else {
            iMinorModeType = -1;
        }
        return Integer.valueOf(iMinorModeType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        try {
            ThreadTimeUtil threadTimeUtil = ThreadTimeUtil.LIZJ;
            return ThreadTimeUtil.LIZ.getMethod("currentThreadTimeMicro", new Class[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.express.uti.ThreadTimeUtil$method$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        TeenageModeManager.LIZ.getClass();
        String str = TeenageModeManager.LJIIL;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        String str = TeenageModeManagerNew.LJIIJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (((Number) TeenDialogInAnimationExp.LIZ.getValue()).intValue() > 0 && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "teen_mode_dialog_show_anim_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "teen_dialog_show_case_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        try {
            com.bytedance.expressecom.util.ThreadTimeUtil threadTimeUtil = com.bytedance.expressecom.util.ThreadTimeUtil.LIZJ;
            return com.bytedance.expressecom.util.ThreadTimeUtil.LIZ.getMethod("currentThreadTimeMicro", new Class[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.expressecom.uti.ThreadTimeUtil$method$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeSettingNew teenageModeSettingNewCopy;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
        if (teenageModeSettingNew != null) {
            teenageModeSettingNewCopy = teenageModeSettingNew.copy(false, teenageModeSettingNew.innerType, teenageModeSettingNew.minorModeType, teenageModeSettingNew.screenTime);
        } else {
            teenageModeSettingNewCopy = null;
        }
        TeenageModeManagerNew.LJIJ(teenageModeSettingNewCopy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManager.LIZ.LJIILIIL(new C858660XfZ(TokenEnum.TEEN_MODE_INTRO_PAGE).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LJIILIIL(new C858660XfZ(TokenEnum.TEEN_MODE_INTRO_PAGE).LIZJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (C1315260kDp) SettingsManager.getInstance().getValueSafely("teen_compliance_fe_config", C1315260kDp.class, TeenComplianceFEConfigSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int screenTime;
        TeenageModeManager.LIZ.getClass();
        TeenageModeSetting teenageModeSetting = TeenageModeManager.LIZJ;
        if (teenageModeSetting != null) {
            screenTime = teenageModeSetting.getScreenTime();
        } else {
            screenTime = 0;
        }
        return Integer.valueOf(screenTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int iScreenTime;
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
        if (teenageModeSettingNew != null) {
            iScreenTime = teenageModeSettingNew.screenTime();
        } else {
            iScreenTime = 0;
        }
        return Integer.valueOf(iScreenTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        LiveData liveData = (LiveData) TimingCloseActionKt.LIZ.getValue();
        TimingCloseManager.LIZ.getClass();
        liveData.observeForever((androidx.lifecycle.Observer) TimingCloseManager.LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        LiveData liveData = (LiveData) TimingCloseActionKt.LIZ.getValue();
        TimingCloseManager.LIZ.getClass();
        liveData.removeObserver((androidx.lifecycle.Observer) TimingCloseManager.LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "time_close_access_force_alert_control", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new TimingCloseDialogConfig(false, 15, 30, 1800, "定时时间已到", "你已使用", "重复", "关闭定时", "修改设置", "aweme://webview/?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Ftime_shutdown_page%2Findex.html&hide_nav_bar=1&should_full_screen=1&enter_from=timing_close&hybrid_sdk_version=bullet", false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (C1349450l6y) SettingsManager.getInstance().getValueSafely("creator_class_config", C1349450l6y.class, CreatorClassSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "music_detail_aweme_list_count_per_time", 31744, 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1299350joA c1299350joA = DetailDragExitAB.LIZ;
        C1299350joA c1299350joA2 = (C1299350joA) aBManager.getValueSafely(true, "detail_drag_exit", 31744, C1299350joA.class, c1299350joA);
        if (c1299350joA2 == null) {
            C1299350joA c1299350joA3 = DetailDragExitAB.LIZ;
            return c1299350joA;
        }
        return c1299350joA2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C0OD7 c0od7 = (C0OD7) ABManager.getInstance().getValueSafely(true, "detail_drag_exit_ml_video", 31744, C0OD7.class, DetailDragExitABV2.LIZIZ);
        if (c0od7 == null) {
            C0OD7 c0od72 = DetailDragExitABV2.LIZ;
            return DetailDragExitABV2.LIZ;
        }
        return c0od7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_drag_clear_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_photo_album_state_contains_slides", 31744, 1);
        Lazy lazy = SearchPhotoAlbumStateContainsSlides.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "AWEAlbumNewVideoPlayFinishActive", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "show_challenge_dialog_in_search", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hsa_hotspot_post_opt", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enterprise_lynx_load_strategy", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "entertain_mob_ab_key", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_h5_opt_no_preload", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "addict_aweme_fetch_pack_optimization", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "common_stack_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_page_add_aigc_warning", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_seekbar_enable_drag_judge", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_slide_back_fix_leak", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dismiss_bad_chapter_bar_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_detail_page_show_custom_entrance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "first_frame_animation_delay_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fl_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_bar_disable_manual_release_bitmap", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_tab_bar_supports_transparent_skin", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_use_swipe_back_when_detail_rebuild_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "first_frame_animation_delay_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "measure_once_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "split_quick_drag_exit_style_duration", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "quick_flow_other_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_support_share_from_detail_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "touch_event_business_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWETrendDetailTitleTagEnable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "view_layout_block_check_all", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = FamiliarMomentAndroidSettings.LIZ;
        C1299090jnk c1299090jnk = (C1299090jnk) settingsManager.getValueSafely("familiar_moment_android_settings", C1299090jnk.class, null);
        if (c1299090jnk == null) {
            return new C1299090jnk();
        }
        return c1299090jnk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "awe_feed_sticker_card_frequency_day", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (FamiliarPromotePostApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FamiliarPromotePostApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (FamiliarPromotePostReportApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FamiliarPromotePostReportApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        if (CreationFeedCardCommonExperiment.LIZ.LIZ() || CreationFriendsFeedCardCommonExperiment.LIZ.LIZ()) {
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        if (CreationFeedCardCommonExperiment.LIZ.LIZ() || CreationFriendsFeedCardCommonExperiment.LIZ.LIZ()) {
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creation_feed_card_debug_toast_experiment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creation_feed_card_local_debug_tool", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "disable_feed_card_frequency_control_strategy", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_bottom_bar_mob_optimize", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        HashSet hashSet;
        Set<String> stringSet = Keva.getRepo("offline_mode").getStringSet("played_offline_video", SetsKt__SetsKt.emptySet());
        if (!(stringSet instanceof HashSet) || (hashSet = (HashSet) stringSet) == null) {
            return new HashSet();
        }
        return hashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_music_unavailable_mob_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_ad_right_action_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_search_bar_pure_dismiss", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C2062107vk c2062107vk = InteractionIconOptExperiment.LIZIZ;
        C2062107vk c2062107vk2 = (C2062107vk) aBManager.getValueSafely(true, "interaction_icon_opt", 31744, C2062107vk.class, c2062107vk);
        if (c2062107vk2 == null) {
            InteractionIconOptExperiment.LIZ.getClass();
            return c2062107vk;
        }
        return c2062107vk2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "music_cover_anr_degrade_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "music_cover_render_node_animation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "music_cover_stop_by_mute_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "music_marquee_stop_by_mute_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_feed_collect_guide", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_icon_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        CircleOptions.Builder builder = new CircleOptions.Builder();
        float f = C1230420i0z.f3094t;
        float f2 = C1230420i0z.u;
        builder.LJFF = new C1892540zEv(f2, f2, 0.0f, 0.0f);
        return builder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_music_cover_invisible_anim_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_music_hide_for_duration", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_music_hide_for_duration", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_music_hide_for_usage", 31744, 0) < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_music_hide_for_usage", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "music_cover_leak_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "related_live_bar_large_font_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MusicPromotionSettingStruct musicPromotionSettingStruct = MusicPromotionSettings.LIZ;
        MusicPromotionSettingStruct musicPromotionSettingStruct2 = (MusicPromotionSettingStruct) settingsManager.getValueSafely("music_promotion_anchor_config", MusicPromotionSettingStruct.class, musicPromotionSettingStruct);
        if (musicPromotionSettingStruct2 == null) {
            MusicPromotionSettingStruct musicPromotionSettingStruct3 = MusicPromotionSettings.LIZ;
            return musicPromotionSettingStruct;
        }
        return musicPromotionSettingStruct2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "annual_flash_mob_reverse", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "flash_mob_search_left_margin", 31744, 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "flash_mob_search_top_margin", 31744, 36.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flux_presenter_snap_shot", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        FragmentActivity fragmentActivity;
        VideoItemParams videoItemParams;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
            return null;
        }
        Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
        if (!(objTryGetCurVideoItemParams instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) == null) {
            return null;
        }
        return videoItemParams.mFeedContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_inner_black_screen", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "trends_materials_load_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        do {
            HotSearchItem hotSearchItem = new HotSearchItem();
            hotSearchItem.isPlaceHolder = true;
            arrayList.add(hotSearchItem);
            i++;
        } while (i < 11);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Typeface font = ResourcesCompat.getFont(AppContextManager.INSTANCE.getApplicationContext(), R.font.__res_0x7f090023);
        if (font == null) {
            return Typeface.DEFAULT;
        }
        return font;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ImWorkBenchSettingMoreSetting.LIZ;
        return (C1864470yVe[]) settingsManager.getValueSafely("im_task_platform_more_button_settings", C1864470yVe[].class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_image_album_note_use_template_anchor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_feed_optimize_base", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "listen_aweme_channel_cover_opt", 31744, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$374(kotlin.jvm.internal.AFLambdaS326S0000000_28 r1) {
        /*
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L12
            boolean r1 = r0.LLJLIL()
            r0 = 1
            if (r1 != r0) goto L12
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L12:
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS326S0000000_28.invoke$374(kotlin.jvm.internal.AFLambdaS326S0000000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (LVLandscapeCastApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LVLandscapeCastApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (LVLandscapeCastApi.XSGApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://api.xsj.wasu.tv").build().create(LVLandscapeCastApi.XSGApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_use_new_prop_special_button", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return new MutableStateContainer(new C1346510l2E(new kotlin.Pair(MemoriesPlaceHolderView.StatusType.DEFAULT, null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 2, null, 10));
        return c1292890jdk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "long_video_api_preload_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_detail_page_support_creator_entrance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "music_api_cache_opt", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_access_camera_no_net", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_has_music_and_effect_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_no_material_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_only_has_effect_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_only_has_music_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEPadMusicDetailAdapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_pre_load_beauty", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEMusicMultiCardSlideOpt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEMusicMultiCardStyle", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(0, 8, 0, null, 13));
        return c1292890jdk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_luna_in_other_ap", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJ() && iPadMultiScreenDelegate.LJIJJ(null)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_bottom_btn_delay_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_common_entrance_cell", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_common_entrance_cell_priority_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_entrance_cell_change_scroll", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (MusicDetailPageStyleOptimized.LJFF() != 1 && MusicDetailPageStyleOptimized.LJFF() != 3 && MusicDetailPageStyleOptimized.LJFF() != 4) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (MusicDetailPageStyleOptimized.LJFF() != 2 && MusicDetailPageStyleOptimized.LJFF() != 5) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hit_music_one_key_entrance_bottom", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hit_music_one_key_entrance_cell", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJ() && iPadMultiScreenDelegate.LJIJJ(null)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (CommerceShoppingCartDetailApi.ICommerceShoppingCartDetailApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(CommerceShoppingCartDetailApi.ICommerceShoppingCartDetailApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "leak_live_widget_detail_remove_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "leak_object_detail_remove_ab", 31744, -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_media_region_adaption_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "playlet_inner_request_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null && Intrinsics.areEqual(poiSettingLIZ.LIZJ(), Boolean.FALSE)) {
            return 1;
        }
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (ICloneXApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ICloneXApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (ProfilePostTabTaskCardConfig) ABManager.getInstance().getValueSafely(true, "profile_postwork_task_card_config", 31744, ProfilePostTabTaskCardConfig.class, ProfilePostTabEmptyTaskGuideExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = FeedGuideFillProfileFlow.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "feed_guide_fill_profile_flow", 31744, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "feed_guide_fill_profile_flow_never_show_again_after_not_filling_any_item_for_y_times", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = FeedGuideFillProfileFlowShowTag.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "feed_guide_fill_profile_flow_show_path", 31744, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("profile_edit_flow_z", 7.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Lazy lazy = PandaScrollViewUtil.LIZ;
        return Integer.valueOf(((Number) PandaScrollViewUtil.LIZLLL.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1299450joK c1299450joK = LiveUrgeGiftConfigSetting.LIZ;
        C1299450joK c1299450joK2 = (C1299450joK) settingsManager.getValueSafely("live_urge_gift_config", C1299450joK.class, c1299450joK);
        if (c1299450joK2 == null) {
            C1299450joK c1299450joK3 = LiveUrgeGiftConfigSetting.LIZ;
            return c1299450joK;
        }
        return c1299450joK2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (CastApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CastApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (CastApi.XSGApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://api.xsj.wasu.tv").build().create(CastApi.XSGApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_sticker_plus_record_enter_main_or_album_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "teen_state_change_in_tfe_request_fix", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("client_frequency_enabled", true);
        Lazy lazy = SearchAppBannerClientFrequencyExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        SearchFeedbackDislikeData searchFeedbackDislikeData = SearchFeedbackDislikeV2.LIZ;
        SearchFeedbackDislikeData searchFeedbackDislikeData2 = (SearchFeedbackDislikeData) aBManager.getValueSafely(true, "search_dislike_opt_v2", 31744, SearchFeedbackDislikeData.class, searchFeedbackDislikeData);
        if (searchFeedbackDislikeData2 == null) {
            SearchFeedbackDislikeV2.INSTANCE.getClass();
            return searchFeedbackDislikeData;
        }
        return searchFeedbackDislikeData2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fresco_color_mode_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_challenge_vertical_search_show_shoot_btn", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_user_task_horizontal_card_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ProfileUserTaskHorizonCardSettings.LIZ;
        C1327670kXq c1327670kXq = (C1327670kXq) settingsManager.getValueSafely("profile_user_task_horizontal_card_config", C1327670kXq.class, null);
        if (c1327670kXq == null) {
            return new C1327670kXq();
        }
        return c1327670kXq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_opti_cache_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "prop_detail_opti_feed_page_size", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_opti_head_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_opti_item_simplify", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_opti_more_effective_decoration", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_page_record_btn_show_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_page_request_parallel_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "prop_detail_opti_request_cache_age", 31744, 15000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "prop_detail_opti_shimmer_loading", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sticker_detail_header_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_sticker_detail_page_refresh_creation_id", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "sticker_detail_qingyan_btn", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(((Boolean) StickerDetailHeaderOptExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IMusicServiceV2) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicServiceV2.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_detail_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_trends_detail_pre_download_effect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "social_new_feed_style_icon_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_dev_launch_mob_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (TeenAlbumApi.ITeenAlbumApi) c1314940kDJ.create(API_URL_PREFIX).create(TeenAlbumApi.ITeenAlbumApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Lazy lazy = EventBusBusinessLogicAB.LIZ;
        boolean z = true;
        if ((((Number) EventBusBusinessLogicAB.LIZ.getValue()).intValue() & 1) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        RecommendTopSpaceUtils.INSTANCE.getClass();
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        if (statusBarHeight == 0) {
            statusBarHeight = UnitUtils.dp2px(25);
        }
        return Integer.valueOf(statusBarHeight);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1305580jyD c1305580jyD = TeenColdLaunchDelayExp.LIZ;
        C1305580jyD c1305580jyD2 = (C1305580jyD) aBManager.getValueSafely(true, "teen_cold_launch_delay", 31744, C1305580jyD.class, c1305580jyD);
        if (c1305580jyD2 == null) {
            C1305580jyD c1305580jyD3 = TeenColdLaunchDelayExp.LIZ;
            return c1305580jyD;
        }
        return c1305580jyD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = false;
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON() && ABManager.getInstance().getIntValue(true, "teen_launch_opt_v2", 31744, 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1305700jyP c1305700jyP = TeenColdLaunchPreloadExp.LIZ;
        C1305700jyP c1305700jyP2 = (C1305700jyP) aBManager.getValueSafely(true, "teen_cold_launch_preload", 31744, C1305700jyP.class, c1305700jyP);
        if (c1305700jyP2 == null) {
            C1305700jyP c1305700jyP3 = TeenColdLaunchPreloadExp.LIZ;
            return c1305700jyP;
        }
        return c1305700jyP2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1308930k3c c1308930k3c = TeenEnableAutoPlayExperiment.LIZ;
        C1308930k3c c1308930k3c2 = (C1308930k3c) aBManager.getValueSafely(true, "teen_enable_auto_play", 31744, C1308930k3c.class, c1308930k3c);
        if (c1308930k3c2 != null) {
            return c1308930k3c2;
        }
        return c1308930k3c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_is_panel_new_style_phone", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "event_bus_business_logic_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1337930koO c1337930koO = FollowShotAutoPlayMusicExperiment.LIZ;
        C1337930koO c1337930koO2 = (C1337930koO) aBManager.getValueSafely(true, "AWEFollowShotAutoPlayMusic", 31744, C1337930koO.class, c1337930koO);
        if (c1337930koO2 != null) {
            return c1337930koO2;
        }
        return c1337930koO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SubscribeGuideHelper.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_subscribe_guide_repo", 1).getBoolean("teen_subscribe_guide_key", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "miui_anti_burn_invalidate_opt_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (AlbumFeedApi.IAlbumFeedApi) c1314940kDJ.create(API_URL_PREFIX).create(AlbumFeedApi.IAlbumFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (ChannelListApi.IChannelListApi) c1314940kDJ.create(API_URL_PREFIX).create(ChannelListApi.IChannelListApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (RecentWatchApi.IRecentWatchApi) c1314940kDJ.create(API_URL_PREFIX).create(RecentWatchApi.IRecentWatchApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_home_back_to_recommend", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEMusicDetailMaterialIdEnable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Lazy lazy = TeenViewModelCreateFixExp.LIZ;
        return Boolean.valueOf(((Boolean) TeenViewModelCreateFixExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1335190kjy c1335190kjy = TrendsDetailToCapcutExperiment.LIZ;
        C1335190kjy c1335190kjy2 = (C1335190kjy) aBManager.getValueSafely(true, "trends_detail_capcut_config", 31744, C1335190kjy.class, c1335190kjy);
        if (c1335190kjy2 != null) {
            return c1335190kjy2;
        }
        return c1335190kjy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "dsp_offline_evaluation", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "teen_view_model_create_fix_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IRetrofit iRetrofitCreate = c1314940kDJ.create(API_URL_PREFIX);
        Intrinsics.checkNotNullExpressionValue(iRetrofitCreate, "create(...)");
        return (TeenNoticeApi) iRetrofitCreate.create(TeenNoticeApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IRetrofit iRetrofitCreate = c1314940kDJ.create(API_URL_PREFIX);
        Intrinsics.checkNotNullExpressionValue(iRetrofitCreate, "create(...)");
        return (TeenProfileApi) iRetrofitCreate.create(TeenProfileApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHybridService.class, false);
        if (serviceFromMap != null) {
            return (IAdHybridService) serviceFromMap;
        }
        return AdHybridService.LJIIIIZZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (TeenFeedApi.RetrofitApi) c1314940kDJ.create(API_URL_PREFIX).create(TeenFeedApi.RetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (NewStoryNewStyleIconType.LIZ() != 2 && NewStoryNewStyleIconType.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("teen_feed_pre_cache_expiration_time", 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("teen_feed_pre_cache_use_cache_c2_num", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        return (TeenSearchApi.ITeenSearchApi) c1314940kDJ.create(API_URL_PREFIX).create(TeenSearchApi.ITeenSearchApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "aweme_memory_weak_write_disk_off", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "tooLpublish_btn_with_template_block_list", 31744, ToolPublishBtnWithTemplateIconBlockList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_fix_publish_home_tab_anr", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PublishIconEnlargeExp.LIZ;
        return (C1339810krQ) aBManager.getValueSafely(true, "publish_icon_enlarge", 31744, C1339810krQ.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(C0G0D.LJI(Integer.valueOf(ABManager.getInstance().getIntValue(true, "aweme_memory_weak_write_disk_off", 31744, 0))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IAnchorLogger iAnchorLoggerLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorLogger.class, false);
        if (serviceFromMap != null) {
            iAnchorLoggerLIZLLL = (IAnchorLogger) serviceFromMap;
        } else {
            iAnchorLoggerLIZLLL = AnchorLogger.LIZLLL();
        }
        iAnchorLoggerLIZLLL.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEChallengeSearchJumpSchema", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWEHashTagRequestParamCheckMaterial", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1344980kzl c1344980kzl = UGCHashtagAlbumSearchAB.LIZ;
        C1344980kzl c1344980kzl2 = (C1344980kzl) aBManager.getValueSafely(true, "AWEUGCHashTagAlbumSearch", 31744, C1344980kzl.class, c1344980kzl);
        if (c1344980kzl2 != null) {
            return c1344980kzl2;
        }
        return c1344980kzl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ug_share_command_activity_clip_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_page_activity_resource_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_shoot_page_button_ui_opt_status", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "flash_mob_detail_bottom_sheet_pad_ui_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1335070kjm c1335070kjm = ShootPlayInteractionUIStyle.LIZ;
        C1335070kjm c1335070kjm2 = (C1335070kjm) aBManager.getValueSafely(true, "shoot_play_interaction_ui_style", 31744, C1335070kjm.class, c1335070kjm);
        if (c1335070kjm2 != null) {
            return c1335070kjm2;
        }
        return c1335070kjm;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWETrendsCollectMaterialSave", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_and_inflater_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_show_pixel_plastic_anchor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_collect_music_btn_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_has_music_and_effect_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "AWETrendsDetailMaterialShootClickWholeCell", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_no_material_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_only_has_effect_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_only_has_music_shoot_same_with_native", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_show_collect_trends_btn", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWETrendsLargeFontAdapt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWETrendsLargeFontAdaptMusicDetail", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_or_music_inner_exit_scroll", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_card_anim_covered_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trend_and_music_detailpage_digg_show_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        C1335440kkN c1335440kkN = UgId2Experiment.LIZ;
        C1335440kkN c1335440kkN2 = (C1335440kkN) aBManager.getValueSafely(true, "AWESwitchToUgid2", 31744, C1335440kkN.class, c1335440kkN);
        if (c1335440kkN2 != null) {
            return c1335440kkN2;
        }
        return c1335440kkN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (IMusicServiceV2) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicServiceV2.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "challenge_fallback_to_static_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJ() && iPadMultiScreenDelegate.LJIJJ(null)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "toast_style_opt_background_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "collection_toast_style_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_page_finish_clean_player_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(3000, 0, 1, null, 10));
        return c1292890jdk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "challenge_video_cover_shrink", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_vq_compile_image_heif_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        AVExternalServiceImpl.LIZ().initService().init(11, "long_press");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_guest_like_and_follow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "challenge_rm_mac", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_challenge_shoot_button_style", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        try {
            return LynxDevtool.class.getMethod("onPerfMetricsEvent", String.class, JSONObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.MonitorManager$devtoolReportFunction$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        int iMin;
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        Context context = (Context) ArraysKt___ArraysKt.firstOrNull(activityStack);
        if (context != null) {
            iMin = Math.min(ScreenUtils.getNavigationBarHeight(context), Math.min(DeviceUtils.getNavigationBarHeight(context), C305420BrN.LIZ(context)));
        } else {
            iMin = 0;
        }
        return Integer.valueOf(iMin);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return AddictionAvoidConfigKt.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"time_lock", "timing_close_dialog", "sleep_mask_remind_later", "block_mask", "sleep_mask", "rest_mask", "system_cancelable_mask", "half_alert", "on_time_video", "notice_video", "threshold_toast", "dynamic_toast", "midnight_toast", "weak_notice_video"}));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c A[PHI: r0
      0x001c: PHI (r0v2 java.lang.Boolean) = (r0v1 java.lang.Boolean), (r0v6 java.lang.Boolean) binds: [B:3:0x0008, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$177(kotlin.jvm.internal.AFLambdaS326S0000000_28 r2) {
        /*
            com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LIZ
            r0.getClass()
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIIIZZ
            r2 = 0
            if (r0 != 0) goto L1c
            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper.LIZ()
            java.lang.String r0 = "server_teen_mode_has_processed"
            boolean r0 = r1.getBoolean(r0, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager.LJIIIIZZ = r0
            if (r0 == 0) goto L20
        L1c:
            boolean r2 = r0.booleanValue()
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS326S0000000_28.invoke$177(kotlin.jvm.internal.AFLambdaS326S0000000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean booleanValue;
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            booleanValue = true;
        } else {
            booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("xrtc_disable_receive_call", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.xrs1.ba.set.XrReviceCallDisabled$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = XrReviceCallDisabled.LIZ;
            }
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        if (TeenageModeManagerNew.LJIIJJI == null) {
            C0V36.LIZ("TeenageModeManagerNew", "onHighPriorityDialogEvent");
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZ(new C858660XfZ(TokenEnum.HIGH_PRIORITY_DIALOG_STATE_CHANGED).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew$onHighPriorityDialogEvent$1$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = false;
        try {
            if (Settings.Secure.getInt(((Context) TerminalTeenageManagerNew.LJII.getValue()).getContentResolver(), "minors_mode", 0) == 1) {
                z = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew$isDeviceSupport$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "DeviceTeenageManagerNew: isDeviceSupport error");
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        return (TeenNewUserOutApi.Api) c1314940kDJ.create(StringBuilderCache.release(sb)).create(TeenNewUserOutApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return SequencesKt__SequencesKt.sequenceOf(TuplesKt.to("通用", Integer.valueOf(R.id.u6z)), TuplesKt.to("共创", Integer.valueOf(R.id.d1t)), TuplesKt.to("章节", Integer.valueOf(R.id.dd__res_0x7f0a1a81)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_music_hide_mute", 31744, 1) != 1 || (!((Boolean) FeedMusicHideForDuration.LIZ.getValue()).booleanValue() && !((Boolean) FeedMusicHideForUsage.LIZ.getValue()).booleanValue())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        Object objCreateFailure;
        try {
            objCreateFailure = (TopCornerEntranceNitaView) Nita.INSTANCE.getNitaView("TopCornerEntranceNitaView");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.cta.ui.TopCornerEntranceViewCreator$nitaView$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (TopCornerEntranceNitaView) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType next;
        int intValue = ABManager.getInstance().getIntValue(true, "hp_tab_bar_skin_padding_device_type", 31744, 1);
        Iterator<HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType> it = HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getType() == intValue) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType paddingDeviceType = next;
        if (paddingDeviceType == null) {
            return HpTabBarSkinPaddingDeviceTypeExp.PaddingDeviceType.PAD;
        }
        return paddingDeviceType;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        try {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                return null;
            }
            Intrinsics.checkNotNull(mainActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return new HomePageTabsOnSelectManager((FragmentActivity) mainActivity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.lan2.lis1.HomePageTabsOnSelectDelegte$implInstance$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(O.C("Try exception occur ", e.getMessage()));
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(10000, 0, 1, null, 10));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (CommonFeedApi) iBuilderCreateBuilder.build().create(CommonFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        List<String> list = MyFavoriteAwemeFragment.g;
        AwemeListCategoryStub type = AwemeListCategoryStub.FavoriteMy;
        Intrinsics.checkNotNullParameter(type, "type");
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_type", type);
        MyFavoriteAwemeFragment myFavoriteAwemeFragment = new MyFavoriteAwemeFragment();
        myFavoriteAwemeFragment.setArguments(bundle);
        AwemeListCategoryStub type2 = AwemeListCategoryStub.PublishMine;
        Intrinsics.checkNotNullParameter(type2, "type");
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("key_type", type2);
        MyFavoriteAwemeFragment myFavoriteAwemeFragment2 = new MyFavoriteAwemeFragment();
        myFavoriteAwemeFragment2.setArguments(bundle2);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new MyFavoriteAwemeFragment[]{myFavoriteAwemeFragment, myFavoriteAwemeFragment2});
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        String str = null;
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int iLIZ = MusicApiCacheOpt.LIZ();
        if (((Number) MusicApiCacheOpt.LIZ.getValue()).intValue() > -1) {
            str = "network_music_detail_api_group";
        }
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(15000, 1, iLIZ, str));
        return c1292890jdk;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return MusicServicePlayerControllerProvider.LIZLLL().LIZIZ(((Boolean) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(get$arr$(442), get$arr$(443))).booleanValue(), false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SpecialAccountStatusTextStruct specialAccountStatusTextStruct = SpecialAccountStatusNewStyleTextSetting.LIZ;
            SpecialAccountStatusTextStruct specialAccountStatusTextStruct2 = (SpecialAccountStatusTextStruct) settingsManager.getValueSafely("special_account_status_new_style_text", SpecialAccountStatusTextStruct.class, specialAccountStatusTextStruct);
            if (specialAccountStatusTextStruct2 != null) {
                return specialAccountStatusTextStruct2;
            }
            return specialAccountStatusTextStruct;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.SpecialAccountStatusNewStyleTextSetting$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return SpecialAccountStatusNewStyleTextSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        SideBarCollectDataApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SideBarCollectDataApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SideBarCollectDataApi) objCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$517(kotlin.jvm.internal.AFLambdaS326S0000000_28 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.sticker.ab.StickerDetailHeaderOptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L22
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.sticker.ab.StickerDetailQingyanBtnExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L22
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L22:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS326S0000000_28.invoke$517(kotlin.jvm.internal.AFLambdaS326S0000000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z;
        if (((Boolean) StickerDetailHeaderOptExp.LIZ.getValue()).booleanValue() && ((Number) StickerDetailQingyanBtnExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = HpMainStructSwipeBackConfigExp.LIZ;
        C1299430joI c1299430joI = (C1299430joI) aBManager.getValueSafely(true, "hp_main_struct_swipe_back_page_exp", 31744, C1299430joI.class, null);
        if (c1299430joI != null && c1299430joI.LIZ()) {
            return c1299430joI;
        }
        Lazy lazy2 = HpMainStructSwipeBackConfigExp.LIZ;
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(3000, 0, 1, null, 10));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (TeenAlbumApi.ITeenAlbumApi) iBuilderCreateBuilder.build().create(TeenAlbumApi.ITeenAlbumApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        if (AnonymousClass0171.LIZ) {
            C1292890jdk c1292890jdk = new C1292890jdk(null);
            c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 1, null, 10));
            iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        }
        return (AlbumFeedApi.IAlbumFeedApi) iBuilderCreateBuilder.build().create(AlbumFeedApi.IAlbumFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        if (AnonymousClass0171.LIZ) {
            C1292890jdk c1292890jdk = new C1292890jdk(null);
            c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 1, null, 10));
            iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        }
        return (ChannelListApi.IChannelListApi) iBuilderCreateBuilder.build().create(ChannelListApi.IChannelListApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        if (AnonymousClass0171.LIZ) {
            C1292890jdk c1292890jdk = new C1292890jdk(null);
            c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 1, null, 10));
            iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        }
        return (RecentWatchApi.IRecentWatchApi) iBuilderCreateBuilder.build().create(RecentWatchApi.IRecentWatchApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 1, null, 10));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (TeenFeedApi.RetrofitApi) iBuilderCreateBuilder.build().create(TeenFeedApi.RetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        IBuilder iBuilderCreateBuilder = c1314940kDJ.createBuilder(API_URL_PREFIX);
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 1, null, 10));
        iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
        return (TeenSearchApi.ITeenSearchApi) iBuilderCreateBuilder.build().create(TeenSearchApi.ITeenSearchApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1310120k5X[]{new AbstractC1310120k5X<TeenUserCard>() { // from class: X.0k5x
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 1;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenUserCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getUserCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenUserCard> LIZIZ(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AuthorItemDelegate(itemView);
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36d5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }, new AbstractC1310120k5X<TeenUserLargeCard>() { // from class: X.0k5l
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 2;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenUserLargeCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getUserLargeCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenUserLargeCard> LIZIZ(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new LargeAuthorItemDelegate(itemView);
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36f0, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }, new AbstractC1310120k5X<TeenVideoCard>() { // from class: X.0k54
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 3;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenVideoCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getVideoCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenVideoCard> LIZIZ(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new SingleVideoItemDelegate(itemView);
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e1, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }, new AbstractC1310120k5X<TeenWikiCard>() { // from class: X.0k5w
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 5;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenWikiCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getWikiCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenWikiCard> LIZIZ(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new WikiItemDelegate(itemView);
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36f5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }, new AbstractC1310120k5X<TeenAlbumCard>() { // from class: X.0k50
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 4;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenAlbumCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getAlbumCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenAlbumCard> LIZIZ(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AlbumItemDelegate(itemView);
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36d4, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }, new AbstractC1310120k5X<TeenIPAlbumCard>() { // from class: X.0k5v
            @Override // X.AbstractC1310120k5X
            public final int LIZLLL() {
                return 7;
            }

            @Override // X.AbstractC1310120k5X
            public final TeenIPAlbumCard LIZ(InterfaceC1310030k5O data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return data.getData().getIpAlbumCard();
            }

            @Override // X.AbstractC1310120k5X
            public final AbstractC1309930k5E<TeenIPAlbumCard> LIZIZ(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AbstractC1309930k5E<TeenIPAlbumCard>(itemView) { // from class: X.0k6H
                    public IPAlbumBulletItemHelper c;

                    @Override // X.AbstractC1309930k5E
                    public final void LIZ() {
                        IPAlbumBulletItemHelper iPAlbumBulletItemHelper = this.c;
                        if (iPAlbumBulletItemHelper != null) {
                            iPAlbumBulletItemHelper.k = true;
                            EventBusWrapper.register(iPAlbumBulletItemHelper);
                            iPAlbumBulletItemHelper.LJIIIZ();
                        }
                    }

                    @Override // X.AbstractC1309930k5E
                    public final void LIZJ() {
                        IPAlbumBulletItemHelper iPAlbumBulletItemHelper = this.c;
                        if (iPAlbumBulletItemHelper != null) {
                            iPAlbumBulletItemHelper.k = false;
                            EventBusWrapper.unregister(iPAlbumBulletItemHelper);
                        }
                    }

                    @Override // X.AbstractC1309930k5E
                    public final void LIZLLL() {
                        IPAlbumBulletItemHelper iPAlbumBulletItemHelper = new IPAlbumBulletItemHelper(this.b);
                        TeenBulletItemContainerView teenBulletItemContainerView = (TeenBulletItemContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.l8r);
                        if (teenBulletItemContainerView != null) {
                            iPAlbumBulletItemHelper.c = teenBulletItemContainerView;
                            iPAlbumBulletItemHelper.b = CollectionsKt__CollectionsJVMKt.listOf(teenBulletItemContainerView);
                            teenBulletItemContainerView.b = iPAlbumBulletItemHelper;
                        }
                        iPAlbumBulletItemHelper.LJI();
                        this.c = iPAlbumBulletItemHelper;
                        C1489330oka.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ky_fe_album_list_lynx", "ky_fe_album_item_list_lynx"}));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.AbstractC1309930k5E
                    public final void LIZIZ(int i, Object obj) {
                        IPAlbumBulletItemHelper iPAlbumBulletItemHelper;
                        if (obj != null && (iPAlbumBulletItemHelper = this.c) != null) {
                            iPAlbumBulletItemHelper.LIZIZ(obj);
                        }
                    }
                };
            }

            @Override // X.AbstractC1310120k5X
            public final View LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e6, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TrendsCollectEnhanceApi.LIZ.getClass();
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        Intrinsics.checkNotNull(iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin);
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://aweme.snssdk.com").addInterceptors(CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor())).build().create(TrendsCollectEnhanceApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TrendsCollectEnhanceApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TrendsAwemeReqParam.LJIJJ.getClass();
        Collection collection = TrendsAwemeReqParam.LJIL.getValue().LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator it = ((ArrayList) collection).iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1338960kq3) it.next()).LIZ);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean zBooleanValue = ((Boolean) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(get$arr$(702), get$arr$(703))).booleanValue();
        com.ss.android.ugc.aweme.framework.services.ServiceManager serviceManager = com.ss.android.ugc.aweme.framework.services.ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IMusicListPlayerControllerProvider iMusicListPlayerControllerProvider = (IMusicListPlayerControllerProvider) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicListPlayerControllerProvider.class));
        if (iMusicListPlayerControllerProvider != null) {
            return iMusicListPlayerControllerProvider.LIZIZ(zBooleanValue, false, true);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$104(kotlin.jvm.internal.AFLambdaS326S0000000_28 r5) {
        /*
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliar24StoryService r0 = r0.getFamiliar24StoryService()
            boolean r0 = r0.LJIL()
            r5 = 0
            if (r0 != 0) goto L5d
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity()
            if (r0 == 0) goto L62
            java.lang.Class r0 = r0.getClass()
            java.lang.String r4 = r0.getName()
            if (r4 == 0) goto L63
            int r0 = r4.length()
            if (r0 == 0) goto L63
            java.lang.Class<com.ss.android.ugc.aweme.closefriends.CloseFriendsSplashActivity> r0 = com.ss.android.ugc.aweme.closefriends.CloseFriendsSplashActivity.class
            java.lang.String r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L63
            r3 = 1
        L30:
            android.app.Activity[] r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            int r2 = r0.length
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "check pullEnable, prePage "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", actCount = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "moment_pull_exit"
            X.C939510aRm.LIZ(r0, r1)
            if (r3 != 0) goto L5c
            android.app.Activity[] r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            int r1 = r0.length
            r0 = 3
            if (r1 < r0) goto L5d
        L5c:
            r5 = 1
        L5d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        L62:
            r4 = 0
        L63:
            r3 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS326S0000000_28.invoke$104(kotlin.jvm.internal.AFLambdaS326S0000000_28):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        AntiAddictionNoticeComponent.a.getClass();
        UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
        List<C1316590kFy> listReversed = CollectionsKt___CollectionsKt.reversed(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.sortedWith(usageStatistic.LIZIZ.LIZ(usageStatistic.LIZ, null), new AComparatorS81S0000000_28(3))));
        ArrayList arrayList = new ArrayList();
        for (C1316590kFy c1316590kFy : listReversed) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("起始时间: ");
            sb.append(new Date(c1316590kFy.LIZLLL()));
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("持续时间: ");
            sb2.append(TimeUnit.MINUTES.convert(c1316590kFy.LJ(), TimeUnit.MILLISECONDS));
            sb2.append(" mins");
            arrayList.add(new kotlin.Pair(strRelease, StringBuilderCache.release(sb2)));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(3, "duet"), TuplesKt.to(5, "flash"), TuplesKt.to(4, "mv"), TuplesKt.to(7, "mv"), TuplesKt.to(2, "sticker"), TuplesKt.to(1, "sticker"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        String API_URL_PREFIX_SI = Api.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(API_URL_PREFIX_SI);
        String str = null;
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int iLIZ = MusicApiCacheOpt.LIZ();
        if (((Number) MusicApiCacheOpt.LIZ.getValue()).intValue() > -1) {
            str = "network_music_detail_api_group";
        }
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(15000, 1, iLIZ, str));
        return (MusicDetailApi.DetailApi) iBuilderCreateRetrofitBuilder.setCommonExtraInfo(c1292890jdk).addInterceptor(new com.ss.android.ugc.aweme.music.network.TeenMusicInterceptor()).build().create(MusicDetailApi.DetailApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        MusicInterestApi.LIZ.getClass();
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com");
        String str = null;
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        int iLIZ = MusicApiCacheOpt.LIZ();
        if (((Number) MusicApiCacheOpt.LIZ.getValue()).intValue() > -1) {
            str = "network_music_detail_api_group";
        }
        c1292890jdk.LIZ.put(CachePolicy.class, new CachePolicy(15000, 1, iLIZ, str));
        Object objCreate = iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk).build().create(MusicInterestApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MusicInterestApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        HashMap map = new HashMap();
        C1308960k3f c1308960k3f = new C1308960k3f();
        if (C1308640k39.LIZ() && Keva.getRepo(c1308960k3f.LIZ).getBoolean(c1308960k3f.LIZIZ, true)) {
            map.put(4, c1308960k3f);
        }
        C1308950k3e c1308950k3e = new C1308950k3e();
        if (C1308640k39.LIZ() && Keva.getRepo(c1308950k3e.LIZ).getBoolean(c1308950k3e.LIZIZ, true)) {
            map.put(8, c1308950k3e);
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        String str = C1307700k1d.LIZJ;
        String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        C1307700k1d.LIZJ = str2;
        C1532060prV.LIZIZ("on_demand", CollectionsKt__CollectionsKt.listOf((Object[]) new CheckRequestBodyModel.TargetChannel[]{new CheckRequestBodyModel.TargetChannel("teen_mode_lottie_asset"), new CheckRequestBodyModel.TargetChannel("teen_mode_image_asset")}), true);
        C1532060prV.LIZ("ky_fe_discovery_lynx");
        C1532060prV.LIZ("ky_fe_species_baike_lynx");
        C1532060prV.LIZ("teen_mode_audio_asset");
        Integer numLIZ = C2029607qV.LIZ().LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1 && Build.VERSION.SDK_INT >= 30) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.18pX
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r1v13 */
                /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Throwable] */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    BufferedInputStream bufferedInputStream;
                    String queryParameter;
                    String host;
                    String path;
                    SsResponse<TypedInput> ssResponseExecute;
                    BufferedInputStream bufferedInputStream2 = null;
                    Throwable th = null;
                    try {
                        try {
                            Uri uri = Uri.parse(C2029607qV.LIZ().LIZIZ());
                            if (uri != null && (queryParameter = uri.getQueryParameter("sha256")) != null) {
                                String strLIZIZ = C2029607qV.LIZIZ();
                                if (strLIZIZ == null) {
                                    CloseableUtils.close(null);
                                    return;
                                }
                                Uri uri2 = Uri.parse(C2029607qV.LIZ().LIZIZ());
                                if (uri2 != null && (host = uri2.getHost()) != null) {
                                    if (Build.VERSION.SDK_INT >= 30) {
                                        BlobHandle blobHandleLIZIZ = C21445718pY.LIZIZ(strLIZIZ, C21445718pY.LIZJ(queryParameter));
                                        if (blobHandleLIZIZ == null) {
                                            CloseableUtils.close(null);
                                            return;
                                        }
                                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        Object systemService = applicationContext.getSystemService("blob_store");
                                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.blob.BlobStoreManager");
                                        BlobStoreManager blobStoreManager = (BlobStoreManager) systemService;
                                        if (C21445718pY.LIZ(blobHandleLIZIZ)) {
                                            CloseableUtils.close(null);
                                            return;
                                        }
                                        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("https://");
                                        sb.append(host);
                                        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).needCommonParams(true).build().create(TeenShareCacheManager.DownloadNetApi.class);
                                        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                        TeenShareCacheManager.DownloadNetApi downloadNetApi = (TeenShareCacheManager.DownloadNetApi) objCreate;
                                        Uri uri3 = Uri.parse(C2029607qV.LIZ().LIZIZ());
                                        if (uri3 != null) {
                                            path = uri3.getPath();
                                        } else {
                                            path = null;
                                        }
                                        Intrinsics.checkNotNull(path);
                                        Call<TypedInput> callDownloadFile = downloadNetApi.downloadFile(path, new HashMap());
                                        if (callDownloadFile != null && (ssResponseExecute = callDownloadFile.execute()) != null) {
                                            TypedInput typedInputBody = ssResponseExecute.body();
                                            if (typedInputBody == null) {
                                                CloseableUtils.close(null);
                                                return;
                                            }
                                            ssResponseExecute.code();
                                            bufferedInputStream = new BufferedInputStream(typedInputBody.in());
                                            try {
                                                BlobStoreManager.Session sessionOpenSession = blobStoreManager.openSession(blobStoreManager.createSession(blobHandleLIZIZ));
                                                try {
                                                    ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(sessionOpenSession.openWrite(0L, bufferedInputStream.available()));
                                                    try {
                                                        byte[] bArr = new byte[2048];
                                                        while (true) {
                                                            int i = bufferedInputStream.read(bArr, 0, 2048);
                                                            if (i != -1) {
                                                                autoCloseOutputStream.write(bArr, 0, i);
                                                            } else {
                                                                autoCloseOutputStream.flush();
                                                                sessionOpenSession.allowSameSignatureAccess();
                                                                sessionOpenSession.commit(applicationContext.getMainExecutor(), new Consumer() { // from class: X.0eOv
                                                                    @Override // java.util.function.Consumer
                                                                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                                                                    }
                                                                });
                                                                CloseableKt.closeFinally(autoCloseOutputStream, null);
                                                                CloseableKt.closeFinally(sessionOpenSession, null);
                                                                CloseableUtils.close(bufferedInputStream);
                                                                return;
                                                            }
                                                        }
                                                    } finally {
                                                        th = th;
                                                    }
                                                } finally {
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                bufferedInputStream2 = bufferedInputStream;
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.TeenShareCacheManager$downloadFile$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                CloseableUtils.close(bufferedInputStream2);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                CloseableUtils.close(bufferedInputStream);
                                                throw th;
                                            }
                                        } else {
                                            CloseableUtils.close(null);
                                        }
                                    } else {
                                        CloseableUtils.close(null);
                                    }
                                } else {
                                    CloseableUtils.close(null);
                                }
                            } else {
                                CloseableUtils.close(null);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedInputStream = null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TrendsDetailApiRx.LIZ.getClass();
        C0JX7 c0jx7 = (C0JX7) TrendsDetailApiRxKt.LIZ.getValue();
        if (c0jx7 == null) {
            return null;
        }
        List<? extends Interceptor> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor());
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ.put(CachePolicy.class, new CachePolicy((int) (C1334740kjF.LIZ.LJFF() * 1000), 1, 16, null, 8));
        return (TrendsDetailApiRx) c0jx7.creativeNetworkApi("https://aweme.snssdk.com", TrendsDetailApiRx.class, 1801, true, listListOf, c1292890jdk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        TrendsDetailAwemeApiRx.LIZ.getClass();
        C0JX7 c0jx7 = (C0JX7) TrendsDetailApiRxKt.LIZ.getValue();
        if (c0jx7 == null) {
            return null;
        }
        List<? extends Interceptor> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new TeenMusicInterceptor());
        C1292890jdk c1292890jdk = new C1292890jdk(null);
        c1292890jdk.LIZ.put(CachePolicy.class, new CachePolicy((int) (C1334740kjF.LIZ.LIZIZ() * 1000), 1, 16, null, 8));
        return (TrendsDetailAwemeApiRx) c0jx7.creativeNetworkApi("https://aweme.snssdk.com", TrendsDetailAwemeApiRx.class, 1801, true, listListOf, c1292890jdk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        String str;
        String str2;
        C020P.LIZ("ComplianceManager tryMobComplianceSetting");
        String str3 = "off";
        if (!ComplianceServiceProvider.teenModeService().isTimeLockOn()) {
            str = "off";
        } else {
            str = "on";
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            str2 = "off";
        } else {
            str2 = "on";
        }
        if (ComplianceServiceProvider.parentalService().getRole() == IParentalPlatformService.Role.CHILD || ComplianceServiceProvider.parentalService().getRole() == IParentalPlatformService.Role.PARENT) {
            str3 = "on";
        }
        String minorModeTypeStr = ComplianceServiceProvider.teenModeService().getMinorModeTypeStr();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("time_lock_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.common.ComplianceManager", "com.ss.android.ugc.aweme.compliance.common.ComplianceManager$tryMobComplianceSetting$callback$1", "invoke", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("status", str2);
        eventMapBuilderNewBuilder2.appendParam("minor_mode_type", minorModeTypeStr);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_status", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.common.ComplianceManager", "com.ss.android.ugc.aweme.compliance.common.ComplianceManager$tryMobComplianceSetting$callback$1", "invoke", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kid_platform_status", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.compliance.common.ComplianceManager", "com.ss.android.ugc.aweme.compliance.common.ComplianceManager$tryMobComplianceSetting$callback$1", "invoke", "()V", "0");
        if (TextUtils.equals(str2, "on")) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_mode_time_repo", 1).storeLong("teen_mode_start_time", System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        String str;
        CrashlyticsWrapper.log("ParentalPlatformManager", "close teen mode");
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        teenageModeManager.getClass();
        TeenageModeSetting teenageModeSetting = TeenageModeManager.LIZJ;
        if (teenageModeSetting != null) {
            teenageModeSetting.setMinorMode(false);
        }
        TeenageModeManager.LIZ(TeenageModeManager.LIZJ);
        teenageModeManager.LJIILLIIL(0);
        C1315250kDo.LJIILIIL();
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str = "android_fallback";
        } else {
            str = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - Keva.getRepo("teen_mode_time_repo").getLong("teen_mode_start_time", 0L);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("close_method", "close_teen_mode");
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager", "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$onSettingChanged$closeTeenMode$1$1", "invoke", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "close_teen_mode");
        eventMapBuilderNewBuilder2.appendParam("teen_special_version", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_exit", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager", "com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$onSettingChanged$closeTeenMode$1$1", "invoke", "()V", "0");
        Bundle bundle = new Bundle();
        bundle.putInt("filter_warn", TimeLockRuler.getContentFilterFlag());
        AppLog.setCustomerHeader(bundle);
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116272).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS326S0000000_28 aFLambdaS326S0000000_28) {
        boolean z = TerminalTeenageManagerNew.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable: isDeviceSupport=");
        Lazy lazy = TerminalTeenageManagerNew.LJIIIIZZ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        sb.append(", isPrivacyAgreed=");
        if (!TerminalTeenageManagerNew.LJIIIZ) {
            TerminalTeenageManagerNew.LJIIIZ = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        }
        sb.append(TerminalTeenageManagerNew.LJIIIZ);
        C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb));
        if (!TerminalTeenageManagerNew.LJIIIZ) {
            TerminalTeenageManagerNew.LJIIIZ = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        }
        if (TerminalTeenageManagerNew.LJIIIZ && ((Boolean) lazy.getValue()).booleanValue()) {
            if (!TerminalTeenageManagerNew.LJFF) {
                try {
                    final Uri uriFor = Settings.Secure.getUriFor("minors_mode_enabled");
                    ContentResolver contentResolver = ((Context) TerminalTeenageManagerNew.LJII.getValue()).getContentResolver();
                    final Handler handler = (Handler) TerminalTeenageManagerNew.LJI.getValue();
                    TerminalTeenageManagerNew.LIZ(contentResolver, uriFor, new ContentObserver(handler) { // from class: X.0kCx
                        public AsyncContext _async_context;

                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z2, Uri uri) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                if (Intrinsics.areEqual(uriFor, uri)) {
                                    boolean z3 = TerminalTeenageManagerNew.LIZ;
                                    if (!ActivityStack.isAppBackGround()) {
                                        TerminalTeenageManagerNew.LIZ = TerminalTeenageManagerNew.LIZJ();
                                        TerminalTeenageManagerNew.LJFF();
                                    }
                                }
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew", "registerObservers", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "DeviceTeenageManagerNew: registerObserver: minors_mode_enabled error");
                }
                try {
                    final Uri uriFor2 = Settings.Secure.getUriFor("minors_mode_age_range");
                    ContentResolver contentResolver2 = ((Context) TerminalTeenageManagerNew.LJII.getValue()).getContentResolver();
                    final Handler handler2 = (Handler) TerminalTeenageManagerNew.LJI.getValue();
                    TerminalTeenageManagerNew.LIZ(contentResolver2, uriFor2, new ContentObserver(handler2) { // from class: X.0kCw
                        public AsyncContext _async_context;

                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z2, Uri uri) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                if (Intrinsics.areEqual(uriFor2, uri)) {
                                    boolean z3 = TerminalTeenageManagerNew.LIZ;
                                    if (!ActivityStack.isAppBackGround()) {
                                        TerminalTeenageManagerNew.LIZJ = TerminalTeenageManagerNew.LIZIZ();
                                        TerminalTeenageManagerNew.LJ();
                                    }
                                }
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    });
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew", "registerObservers", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "DeviceTeenageManagerNew: registerObserver: minors_mode_age_range error");
                }
                TerminalTeenageManagerNew$listener$1 listener = TerminalTeenageManagerNew.LJIIJJI;
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArrayList<InterfaceC1314730kCy> copyOnWriteArrayList = TerminalTeenageManagerNew.LJ;
                if (!copyOnWriteArrayList.contains(listener)) {
                    copyOnWriteArrayList.add(listener);
                }
                TerminalTeenageManagerNew.LJFF = true;
            }
            TerminalTeenageManagerNew.LIZ = TerminalTeenageManagerNew.LIZJ();
            TerminalTeenageManagerNew.LIZJ = TerminalTeenageManagerNew.LIZIZ();
            TerminalTeenageManagerNew.LJFF();
            TerminalTeenageManagerNew.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkStatus: minorModeState=");
            sb2.append(TerminalTeenageManagerNew.LIZ);
            sb2.append(", minorModeAge=");
            sb2.append(TerminalTeenageManagerNew.LIZJ);
            C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }
}
