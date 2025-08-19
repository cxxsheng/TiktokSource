package kotlin.jvm.internal;

import X.AbstractC1071290dsK;
import X.AbstractC2204171B8i;
import X.AbstractC2327581Fx3;
import X.AbstractC2327651FxA;
import X.AnonymousClass0333;
import X.C0ZHR;
import X.C1163020gGH;
import X.C1163120gGR;
import X.C1163890gHg;
import X.C1164000gHr;
import X.C1164010gHs;
import X.C1164560gIl;
import X.C1165530gKK;
import X.C1166040gL9;
import X.C1166450gLo;
import X.C1167200gN1;
import X.C1167620gNh;
import X.C1168070gOQ;
import X.C1170430gSE;
import X.C1171990gUk;
import X.C1172810gW4;
import X.C1174170gYG;
import X.C1174230gYM;
import X.C1174300gYT;
import X.C1174520gYp;
import X.C1176010gbE;
import X.C1177030gcs;
import X.C1177310gdK;
import X.C1177650gds;
import X.C1179530ggu;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1182760gm7;
import X.C1183500gnJ;
import X.C1184760gpL;
import X.C1185420gqP;
import X.C1185500gqX;
import X.C1186130grY;
import X.C1186210grg;
import X.C1186340grt;
import X.C1189080gwJ;
import X.C1189380gwn;
import X.C1189560gx5;
import X.C1189590gx8;
import X.C1189600gx9;
import X.C1190450gyW;
import X.C1190470gyY;
import X.C1190880gzD;
import X.C1190950gzK;
import X.C1191840h0l;
import X.C1194450h4y;
import X.C1194740h5R;
import X.C1194850h5c;
import X.C1195190h6A;
import X.C1195890h7I;
import X.C1197400h9j;
import X.C1197430h9m;
import X.C1197450h9o;
import X.C1199190hCc;
import X.C1199200hCd;
import X.C1199630hDK;
import X.C1199720hDT;
import X.C1200820hFF;
import X.C1201900hGz;
import X.C1204020hKP;
import X.C1205590hMw;
import X.C1210540hUv;
import X.C1211300hW9;
import X.C1211440hWN;
import X.C1213920haN;
import X.C1214040haZ;
import X.C1214060hab;
import X.C1216110hdu;
import X.C1217360hfv;
import X.C1217680hgR;
import X.C1217780hgb;
import X.C1217810hge;
import X.C1218920hiR;
import X.C1220800hlT;
import X.C1220960hlj;
import X.C1221050hls;
import X.C1222540hoH;
import X.C1223350hpa;
import X.C1223360hpb;
import X.C1224500hrR;
import X.C1225560ht9;
import X.C1225960htn;
import X.C1226000htr;
import X.C1229240hz5;
import X.C1230210i0e;
import X.C1230870i1i;
import X.C1231120i27;
import X.C1231810i3E;
import X.C1290320jZb;
import X.C1532150pre;
import X.C1BBJ;
import X.C1IIL;
import X.C1IUN;
import X.C20524115Cq;
import X.C2069707wy;
import X.C2207261BKf;
import X.C2319031FjG;
import X.C2401111IsM;
import X.C319900CZd;
import X.C319910CZe;
import X.C779710UbW;
import X.C801302xs;
import X.C817760Vvn;
import X.C877210YMq;
import X.C892690YtM;
import X.C895310Yxa;
import X.C962120b2F;
import X.HandlerC1217720hgV;
import X.InterfaceC1190830gz8;
import X.InterfaceC1197880hAV;
import X.InterfaceC1200260hEL;
import X.InterfaceC1213290hZM;
import X.InterpolatorC836940Wld;
import Y.ACListenerS3S0400000_4;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.lotus.network.LotusApi;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.env.api.AccessKeyType;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.env.api.EnvManagerApi;
import com.bytedance.env.api.EnvType;
import com.bytedance.env.api.GeckoConfig;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hangout.utils.LimitedSizeQueue;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.AutoCheckUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdHAREnableExperiment;
import com.ss.android.ugc.aweme.ai.voice.ECSearchASRManager;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.datasource.ListenFeedApi;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewHorizontalScrollHelper;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewAnimOpt;
import com.ss.android.ugc.aweme.chapter.VideoChapterOpenPanelAnchoringVideoItemExperiment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.SearchTransEventWhiteListConfig;
import com.ss.android.ugc.aweme.discover.absettings.AmbientFirstLaunchFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.AmbientHeaderRemoveAnimOpt;
import com.ss.android.ugc.aweme.discover.absettings.AmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2LoadingOptExperiment;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgHandleOptExperiment;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgOptExperiment;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamAfterMissPriorityEnhanceExp;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamNetworkTaskScheduleRefactorExp;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamPriorityHandlerFlushDoubleCheckExp;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamSequentialDataPriorityLowerExp;
import com.ss.android.ugc.aweme.discover.absettings.FixSearchHistoryAnrExp;
import com.ss.android.ugc.aweme.discover.absettings.LifeForceLightModeSetting;
import com.ss.android.ugc.aweme.discover.absettings.PhotoDetailSearchRelatedSearchBarExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickMoreEnterMethodConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchDebugHostReplace;
import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchGeckoPreloadConfigAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotParamFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchJumpUpdateKeywordConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreForceCountAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchLogIdListenInterceptorConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadAndroidViewConfigList;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadBulletCoreExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadLynxAndroidViewSetting;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadWebXExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchRenderCompleteTrackAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchScreenshotBubbleMobSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SwitchAmbientSupportRevertColor;
import com.ss.android.ugc.aweme.discover.absettings.SwitchTabSearchSecondPredictEnableExperiment;
import com.ss.android.ugc.aweme.discover.absettings.press.SearchPoiLooseCompareParamsListSettings;
import com.ss.android.ugc.aweme.discover.api.PoiToastApi;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.discover.api.SearchFeelGoodApi;
import com.ss.android.ugc.aweme.discover.api.SearchHistoryApi;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.commodity.absettings.EcSearchResultCostOptV2;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SectionConfig;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxDecodeSchemaHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper;
import com.ss.android.ugc.aweme.discover.commodity.settings.CommodityIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchPreloadImageConfigSetting;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchUseEcomImageConfigSetting;
import com.ss.android.ugc.aweme.discover.helper.OpenSubPageHelper;
import com.ss.android.ugc.aweme.discover.lynx.abtest.MixPreloadConfigSettings;
import com.ss.android.ugc.aweme.discover.lynx.abtest.PreloadConfig;
import com.ss.android.ugc.aweme.discover.lynx.abtest.PreloadConfigSettings;
import com.ss.android.ugc.aweme.discover.lynx.abtest.TabPreloadConfig;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderContentOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardContentSqueezeExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardFirstChildFoldExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardRemoveCardBanAnimationExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardSecondFoldExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardUnfoldFixExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardWebCardExpandExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneFoldBtnHideAbnormalExp;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartPostFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.PreSearchIdListCountEpt;
import com.ss.android.ugc.aweme.discover.model.GoodsTabSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.LifeTabSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.discover.model.patch.PoiPatchDataCenter;
import com.ss.android.ugc.aweme.discover.net.SearchNetPriorityExperiment;
import com.ss.android.ugc.aweme.discover.preload.LifePagePreloadManager;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.PoiSearchSecondPredictEnableExperiment;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.hubble.SearchHubbleResultPredictSettings;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.hubble.TabHubbleSearchPredictConfig;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.PoiLifeMallIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.PopularRecommendClickBlockList;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsMain;
import com.ss.android.ugc.aweme.discover.settings.SearchTransferSetting;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.ExperienceUpgradeToImage;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.HintConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ScrollPageTextConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.FixAppbarLayoutThemeCrash;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.SearchAppbarLayoutReportCrash;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.utils.PreSearchIdList;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadMoreCheckRefresh;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkStatusFix;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchKeyDiffBlockKeySettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_ImageShrink;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.poi.SearchAddRealtimeUserActionsExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabDelayIdleExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneCardExpandBtnAb;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneDecorationRemoveFlag;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneExpandRepeatClearDataAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneInitOpt;
import com.ss.android.ugc.aweme.discover.ui.tab.header.AiTabStyleConfig;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.InflateLockAB;
import com.ss.android.ugc.aweme.feed.api.GetProviderAndCodeInterceptor;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DetailPagePanelApi;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedChapterExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedHeightConfigAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelEnablePageAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanAnchorExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanTagExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelTitleConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPrefExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.SCFpsDropFrameSettings;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedCoverExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedCoverPreRenderExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DPPC2FeedVideoCoverShrinkUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionInterpolatorKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.VideoMaskLayerConfigExp;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupItemKey;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigAlbumDetail;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigLongPressAlbum;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigLongPressVideo;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigPinchMode;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchTextConfigScreenShoot;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressTextStrategyForCommon;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchLongPressTextStrategyForScreenshot;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressBlockList;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisualSearchTextStrategyConfigPool;
import com.ss.android.ugc.aweme.framework.SearchTabLifeMallSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.SearchApiParamsReportHelper;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMASRViewMemoryOptSetting;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.datasource.CollectFeedApi;
import com.ss.android.ugc.aweme.listen.v2.datasource.CollectUnFinishFeedApi;
import com.ss.android.ugc.aweme.listen.v2.datasource.ListenListFeedApi;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.network.CastInnerSearchOpenApi;
import com.ss.android.ugc.aweme.network.RVSearchOpenApi;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityManagerFactoryDowngrade;
import com.ss.android.ugc.aweme.newhubble.sidebar.settings.HubbleSideBarHistoryConfSettings;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi;
import com.ss.android.ugc.aweme.qrcode.ab.ScanDispatchSettings;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.RouteMonitorDefault;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultClickOptEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.AiEntranceButtonConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.AvoidUserChapter;
import com.ss.android.ugc.aweme.search.abtest.experiment.CommentSearchTopHotExpandExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.DetailSearchBarAndBoxFixExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.EnableSearchAiLeftTab;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralAbstractUpgrade;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchLoadmoreReRankExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchRefreshReRankExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordCacheExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoKeyboardBlackListExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchColdLaunchOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedMiddlePagePoiToastOptimizationInfoExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGrouponSmartPredictConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateCommonOptimizeExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateContextFreePreloadExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardAnimSpeedBizScopeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardBackStrategyExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardInlineAbilityExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardStartupOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLifeLargeFontExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictEnableExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictRequestAckTimeoutExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchSugBackStrategyExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabHeaderConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabReorderBlackListExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferFeedPrefetchMap;
import com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionRelatedWords;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchClickAppkeyExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchEntranceAnimSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIntermediateAnnieXBasicAbilityBlockList;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchPoiPredictSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchRecomFeedbackSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.TabSearchCommonPredictConfig;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.spans.MarkBackgroundSpan;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.taghandlers.ReferenceInlineTagHandler;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiClickOnFoldNeedBtnVisibleExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiQueryKeepLiveExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiStopStreamOnDestroyExp;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTextCardAnimatedExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.JatoSearchAIExperimentConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiSchemaConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiConversationInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.AwemeTypeAdapter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.shortcut.SearchAiDesktopWidgetUtil;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SseBaseApiNetworkModule;
import com.ss.android.ugc.aweme.search.api.absettings.SearchAISceneVideoGenerationConfig;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.bytesync.ByteSyncConnectExperiment;
import com.ss.android.ugc.aweme.search.common.ab.ECSearchABConfigSetting;
import com.ss.android.ugc.aweme.search.common.absettings.ECAmbientResultBackgroundImageScale;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchMidPageEnableVoiceSearchAB;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchPreloadResourceConfig;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchPreloadResourceSettings;
import com.ss.android.ugc.aweme.search.common.impl.DownGradeECSearchService;
import com.ss.android.ugc.aweme.search.common.paycard.SearchCardApi;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchFeelGoodApi;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECGsonParseOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECSearchDoFrameOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECSearchPostOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init.EcomSearchSliceHelper;
import com.ss.android.ugc.aweme.search.common.tab.guide.ECTabGuideHelper;
import com.ss.android.ugc.aweme.search.component.keyboard.monitor.SearchKeyboardInfoMobEvent;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAIEnableImageExp;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiVoiceSearchSourceSettings;
import com.ss.android.ugc.aweme.search.components.absettings.FilterItemPreloadConfig;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterItemPreloadExperiment;
import com.ss.android.ugc.aweme.search.components.model.GeckoPreloadConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarSetting;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarPictureConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarScanConfigExp;
import com.ss.android.ugc.aweme.search.entrance.detailpage.VisualSearchDetailTopBarShootConfigExp;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.experiment.SearchDoubleColumnSar;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchBarGuessSseRefreshTypeWhiteList;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess.PoiSuggestWordsApi;
import com.ss.android.ugc.aweme.search.experiment.SearchLongBarExperienceOpt;
import com.ss.android.ugc.aweme.search.filter.SearchPublishTime;
import com.ss.android.ugc.aweme.search.generalabstract.SearchAbstractNotRestoreView;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.gson.SearchDynamicPatchTypeAdapterFactory;
import com.ss.android.ugc.aweme.search.guess.SearchGuessSseExp;
import com.ss.android.ugc.aweme.search.helper.SearchSpanLinkMovementMethod;
import com.ss.android.ugc.aweme.search.icon.DynamicImageSetting;
import com.ss.android.ugc.aweme.search.intermediate.PoiLifeSearchIntermediateLynxHelper;
import com.ss.android.ugc.aweme.search.model.PassThroughParamsHolder;
import com.ss.android.ugc.aweme.search.model.PreloadPage;
import com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.press.SearchPreloadForecastPressOpt;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceDegradationAB;
import com.ss.android.ugc.aweme.search.performance.doframe.impl.ECDefaultDoFrameMessageSendProxy;
import com.ss.android.ugc.aweme.search.smart.common.DefaultSearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.common.api.ISearchSmartService;
import com.ss.android.ugc.aweme.search.smart.common.experiment.EnableDownloadPitayaPackageOpt;
import com.ss.android.ugc.aweme.search.smart.event.DefaultSearchSmartMobService;
import com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService;
import com.ss.android.ugc.aweme.search.smart.paging.DefaultSearchSmartPagingService;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralPrerenderAbModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralRerankAbModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchCommonRerankClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchPrerenderClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchBaseFeatureClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchCommonBaseFeatureModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSmartEnableFeedViewDrawEndTriggerExp;
import com.ss.android.ugc.aweme.search.smart.task.DefaultSearchSmartTaskService;
import com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService;
import com.ss.android.ugc.aweme.search.sse.api.SseNetworkApi;
import com.ss.android.ugc.aweme.search.sse.common.SseBusinessDataTypeAdapterFactory;
import com.ss.android.ugc.aweme.search.sse.common.SseGson;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagPitayaConfig;
import com.ss.android.ugc.aweme.search.tag.network.api.SearchLongpressTagApi;
import com.ss.android.ugc.aweme.search.tag.network.api.SearchVTagApi;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.videoabstract.VideoAbstractBottomSupportLargeText;
import com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.aweme.search.vision.settings.ECSearchALogExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.HeaderLynxPreloadConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDisableDelayEntranceExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDynamicUrlModel;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchDynamicUrlSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHalfOptSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchHeaderLynxPreloadExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchImageUrlMatchConfig;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchImageUrlMatchSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchListConfigExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchLynxPreloadSingleSettings;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchPreloadSettings;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.QuestionIntentionDetectWhitelist;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.QuestionPercentage6;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchBorderConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchClickBordEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchClickDetectionMatchOpt;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchDrawCircleEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchEntranceDrawCircleWhiteList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchHideBorderAndPoint;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultBgGuide;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultDrawCircleWithDragAction;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultDrawCircleWithMoveAction;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchResultTextBlackList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchTextSearchBackOpt;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageGuideConfig;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageHintList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchAINeedAICard;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchAINeedDoubleColumn;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchAIStyleWhiteList;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchActivityRecreate;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchUpgrade;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultPanelFragment;
import com.ss.android.ugc.aweme.search.visualsearch.helper.SearchVisualPageRatioHelper;
import com.ss.android.ugc.aweme.search.visualsearch.helper.SearchVisualResultPanelDefaultStateExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchAdditionalImageGuide;
import com.ss.android.ugc.aweme.search.visualsearch.network.api.VisualSearchApi;
import com.ss.android.ugc.aweme.search.visualsearch.network.interceptor.VisualSearchTimeoutInterceptor;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleLoadingPresenter;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.ByteSyncInitServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.settings.CommodityPreloadConfig;
import com.ss.android.ugc.aweme.settings.GroupBuySearchResultPageBackToSugExp;
import com.ss.android.ugc.aweme.settings.LifeGoldTaskSettings;
import com.ss.android.ugc.aweme.settings.PhotoSearchEnterFromTransformSettings;
import com.ss.android.ugc.aweme.settings.PhotoSearchLynxCardAsyncRenderAB;
import com.ss.android.ugc.aweme.settings.SearchAdParamsSettings;
import com.ss.android.ugc.aweme.settings.SearchAdParamsSwitch;
import com.ss.android.ugc.aweme.settings.SearchApiParamsReportSettings;
import com.ss.android.ugc.aweme.settings.SearchBcmEnterFromSecondData;
import com.ss.android.ugc.aweme.settings.SearchBcmEnterFromSecondSettings;
import com.ss.android.ugc.aweme.settings.SearchCommodityPreloadConfigSettings;
import com.ss.android.ugc.aweme.settings.SearchLifeEnterFrom;
import com.ss.android.ugc.aweme.settings.SearchLifeHistoryConfig;
import com.ss.android.ugc.aweme.settings.SearchLifeHistoryWhiteListSettings;
import com.ss.android.ugc.aweme.settings.SearchQueryNeedRemovedCharactersSettings;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchConfig;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.thumb.ThumbnailChangeCountDownTimerManager;
import com.ss.android.ugc.aweme.tools.tools.SearchIntentParamCrashFix;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.api.CachalotInnerDefault;
import com.ss.ugc.android.cachalot.common.CachalotBusinessDataItemTypeAdapterFactory;
import com.ss.ugc.android.cachalot.common.abtest.experiment.ViewHolderPreBindDoubleCheckExperiment;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.visitor.impl.settings.VisitorProfileDefaultCoverSetting;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.VisionSearchSlidesDetailTextStrategy;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.MediaType;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class AFLambdaS324S0000000_26 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(1017);
    public final int $t;

    public static AFLambdaS324S0000000_26 get$arr$(int i) {
        AFLambdaS324S0000000_26 aFLambdaS324S0000000_26 = (AFLambdaS324S0000000_26) arr$.get(i);
        if (aFLambdaS324S0000000_26 != null) {
            return aFLambdaS324S0000000_26;
        }
        arr$.compareAndSet(i, null, new AFLambdaS324S0000000_26(i));
        return (AFLambdaS324S0000000_26) arr$.get(i);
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
            case 717:
                return invoke$717(this);
            case 718:
                return invoke$718(this);
            case 719:
                return invoke$719(this);
            case OpenOptimizeTakePhotoMaxW.OPTION_W /* 720 */:
                return invoke$720(this);
            case 721:
                return invoke$721(this);
            case 722:
                return invoke$722(this);
            case 723:
                return invoke$723(this);
            case 724:
                return invoke$724(this);
            case 725:
                return invoke$725(this);
            case 726:
                return invoke$726(this);
            case 727:
                return invoke$727(this);
            case 728:
                return invoke$728(this);
            case 729:
                return invoke$729(this);
            case 730:
                return invoke$730(this);
            case 731:
                return invoke$731(this);
            case 732:
                return invoke$732(this);
            case 733:
                return invoke$733(this);
            case 734:
                return invoke$734(this);
            case 735:
                return invoke$735(this);
            case 736:
                return invoke$736(this);
            case 737:
                return invoke$737(this);
            case 738:
                return invoke$738(this);
            case 739:
                return invoke$739(this);
            case 740:
                return invoke$740(this);
            case 741:
                return invoke$741(this);
            case 742:
                return invoke$742(this);
            case 743:
                return invoke$743(this);
            case 744:
                return invoke$744(this);
            case 745:
                return invoke$745(this);
            case 746:
                return invoke$746(this);
            case 747:
                return invoke$747(this);
            case 748:
                return invoke$748(this);
            case 749:
                return invoke$749(this);
            case 750:
                return invoke$750(this);
            case 751:
                return invoke$751(this);
            case 752:
                return invoke$752(this);
            case 753:
                return invoke$753(this);
            case 754:
                return invoke$754(this);
            case 755:
                return invoke$755(this);
            case 756:
                return invoke$756(this);
            case 757:
                return invoke$757(this);
            case 758:
                return invoke$758(this);
            case 759:
                return invoke$759(this);
            case 760:
                return invoke$760(this);
            case 761:
                return invoke$761(this);
            case 762:
                return invoke$762(this);
            case 763:
                return invoke$763(this);
            case 764:
                return invoke$764(this);
            case 765:
                return invoke$765(this);
            case 766:
                return invoke$766(this);
            case 767:
                return invoke$767(this);
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                return invoke$768(this);
            case 769:
                return invoke$769(this);
            case 770:
                return invoke$770(this);
            case 771:
                return invoke$771(this);
            case 772:
                return invoke$772(this);
            case 773:
                return invoke$773(this);
            case 774:
                return invoke$774(this);
            case 775:
                return invoke$775(this);
            case 776:
                return invoke$776(this);
            case 777:
                return invoke$777(this);
            case 778:
                return invoke$778(this);
            case 779:
                return invoke$779(this);
            case 780:
                return invoke$780(this);
            case 781:
                return invoke$781(this);
            case 782:
                return invoke$782(this);
            case 783:
                return invoke$783(this);
            case 784:
                return invoke$784(this);
            case 785:
                return invoke$785(this);
            case 786:
                return invoke$786(this);
            case 787:
                return invoke$787(this);
            case 788:
                return invoke$788(this);
            case 789:
                return invoke$789(this);
            case 790:
                return invoke$790(this);
            case 791:
                return invoke$791(this);
            case 792:
                return invoke$792(this);
            case 793:
                return invoke$793(this);
            case 794:
                return invoke$794(this);
            case 795:
                return invoke$795(this);
            case 796:
                return invoke$796(this);
            case 797:
                return invoke$797(this);
            case 798:
                return invoke$798(this);
            case 799:
                return invoke$799(this);
            case 800:
                return invoke$800(this);
            case 801:
                return invoke$801(this);
            case 802:
                return invoke$802(this);
            case 803:
                return invoke$803(this);
            case 804:
                return invoke$804(this);
            case 805:
                return invoke$805(this);
            case 806:
                return invoke$806(this);
            case 807:
                return invoke$807(this);
            case 808:
                return invoke$808(this);
            case 809:
                return invoke$809(this);
            case 810:
                return invoke$810(this);
            case 811:
                return invoke$811(this);
            case 812:
                return invoke$812(this);
            case 813:
                return invoke$813(this);
            case 814:
                return invoke$814(this);
            case 815:
                return invoke$815(this);
            case 816:
                return invoke$816(this);
            case 817:
                return invoke$817(this);
            case 818:
                return invoke$818(this);
            case 819:
                return invoke$819(this);
            case 820:
                return invoke$820(this);
            case 821:
                return invoke$821(this);
            case 822:
                return invoke$822(this);
            case 823:
                return invoke$823(this);
            case 824:
                return invoke$824(this);
            case 825:
                return invoke$825(this);
            case 826:
                return invoke$826(this);
            case 827:
                return invoke$827(this);
            case 828:
                return invoke$828(this);
            case 829:
                return invoke$829(this);
            case 830:
                return invoke$830(this);
            case 831:
                return invoke$831(this);
            case 832:
                return invoke$832(this);
            case 833:
                return invoke$833(this);
            case 834:
                return invoke$834(this);
            case 835:
                return invoke$835(this);
            case 836:
                return invoke$836(this);
            case 837:
                return invoke$837(this);
            case 838:
                return invoke$838(this);
            case 839:
                return invoke$839(this);
            case 840:
                return invoke$840(this);
            case 841:
                return invoke$841(this);
            case 842:
                return invoke$842(this);
            case 843:
                return invoke$843(this);
            case 844:
                return invoke$844(this);
            case 845:
                return invoke$845(this);
            case 846:
                return invoke$846(this);
            case 847:
                return invoke$847(this);
            case 848:
                return invoke$848(this);
            case 849:
                return invoke$849(this);
            case 850:
                return invoke$850(this);
            case 851:
                return invoke$851(this);
            case 852:
                return invoke$852(this);
            case 853:
                return invoke$853(this);
            case 854:
                return invoke$854(this);
            case 855:
                return invoke$855(this);
            case 856:
                return invoke$856(this);
            case 857:
                return UGCMonitor.TYPE_PHOTO;
            case 858:
                return invoke$858(this);
            case 859:
                return invoke$859(this);
            case 860:
                return invoke$860(this);
            case 861:
                return invoke$861(this);
            case 862:
                return invoke$862(this);
            case 863:
                return invoke$863(this);
            case 864:
                return invoke$864(this);
            case 865:
                return invoke$865(this);
            case 866:
                return invoke$866(this);
            case 867:
                return invoke$867(this);
            case 868:
                return invoke$868(this);
            case 869:
                return invoke$869(this);
            case 870:
                return invoke$870(this);
            case 871:
                return invoke$871(this);
            case 872:
                return invoke$872(this);
            case 873:
                return invoke$873(this);
            case 874:
                return invoke$874(this);
            case 875:
                return invoke$875(this);
            case 876:
                return invoke$876(this);
            case 877:
                return invoke$877(this);
            case 878:
                return invoke$878(this);
            case 879:
                return invoke$879(this);
            case 880:
                return invoke$880(this);
            case 881:
                return invoke$881(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE /* 882 */:
                return invoke$882(this);
            case 883:
                return invoke$883(this);
            case 884:
                return invoke$884(this);
            case 885:
                return invoke$885(this);
            case 886:
                return invoke$886(this);
            case 887:
                return invoke$887(this);
            case 888:
                return invoke$888(this);
            case 889:
                return invoke$889(this);
            case 890:
                return invoke$890(this);
            case 891:
                return invoke$891(this);
            case 892:
                return invoke$892(this);
            case 893:
                return invoke$893(this);
            case 894:
                return invoke$894(this);
            case 895:
                return invoke$895(this);
            case 896:
                return invoke$896(this);
            case 897:
                return invoke$897(this);
            case 898:
                return invoke$898(this);
            case 899:
                return invoke$899(this);
            case 900:
                return invoke$900(this);
            case 901:
                return invoke$901(this);
            case 902:
                return UGCMonitor.TYPE_PHOTO;
            case 903:
                return invoke$903(this);
            case 904:
                return invoke$904(this);
            case 905:
                return invoke$905(this);
            case 906:
                return invoke$906(this);
            case 907:
                return invoke$907(this);
            case 908:
                return invoke$908(this);
            case 909:
                return invoke$909(this);
            case 910:
                return invoke$910(this);
            case 911:
                return invoke$911(this);
            case 912:
                return invoke$912(this);
            case 913:
                return invoke$913(this);
            case 914:
                return invoke$914(this);
            case 915:
                return invoke$915(this);
            case 916:
                return invoke$916(this);
            case 917:
                return invoke$917(this);
            case 918:
                return invoke$918(this);
            case 919:
                return invoke$919(this);
            case 920:
                return invoke$920(this);
            case 921:
                return invoke$921(this);
            case 922:
                return invoke$922(this);
            case 923:
                return invoke$923(this);
            case 924:
                return invoke$924(this);
            case 925:
                return invoke$925(this);
            case 926:
                return invoke$926(this);
            case 927:
                return invoke$927(this);
            case 928:
                return invoke$928(this);
            case 929:
                return invoke$929(this);
            case 930:
                return invoke$930(this);
            case 931:
                return invoke$931(this);
            case 932:
                return invoke$932(this);
            case 933:
                return invoke$933(this);
            case 934:
                return invoke$934(this);
            case 935:
                return invoke$935(this);
            case 936:
                return invoke$936(this);
            case 937:
                return invoke$937(this);
            case 938:
                return invoke$938(this);
            case 939:
                return invoke$939(this);
            case 940:
                return invoke$940(this);
            case 941:
                return invoke$941(this);
            case 942:
                return invoke$942(this);
            case 943:
                return invoke$943(this);
            case 944:
                return invoke$944(this);
            case 945:
                return invoke$945(this);
            case 946:
                return invoke$946(this);
            case 947:
                return invoke$947(this);
            case 948:
                return invoke$948(this);
            case 949:
                return invoke$949(this);
            case 950:
                return invoke$950(this);
            case 951:
                return invoke$951(this);
            case 952:
                return invoke$952(this);
            case 953:
                return invoke$953(this);
            case 954:
                return invoke$954(this);
            case 955:
                return invoke$955(this);
            case 956:
                return invoke$956(this);
            case 957:
                return invoke$957(this);
            case 958:
                return invoke$958(this);
            case 959:
                return invoke$959(this);
            case 960:
                return invoke$960(this);
            case 961:
                return invoke$961(this);
            case 962:
                return invoke$962(this);
            case 963:
                return invoke$963(this);
            case 964:
                return invoke$964(this);
            case 965:
                return invoke$965(this);
            case 966:
                return invoke$966(this);
            case 967:
                return invoke$967(this);
            case 968:
                return invoke$968(this);
            case 969:
                return invoke$969(this);
            case 970:
                return invoke$970(this);
            case 971:
                return invoke$971(this);
            case 972:
                return invoke$972(this);
            case 973:
                return invoke$973(this);
            case 974:
                return invoke$974(this);
            case 975:
                return invoke$975(this);
            case 976:
                return invoke$976(this);
            case 977:
                return invoke$977(this);
            case 978:
                return invoke$978(this);
            case 979:
                return invoke$979(this);
            case 980:
                return invoke$980(this);
            case 981:
                return invoke$981(this);
            case 982:
                return invoke$982(this);
            case 983:
                return invoke$983(this);
            case 984:
                return invoke$984(this);
            case 985:
                return invoke$985(this);
            case 986:
                return invoke$986(this);
            case 987:
                return invoke$987(this);
            case 988:
                return invoke$988(this);
            case 989:
                return invoke$989(this);
            case 990:
                return invoke$990(this);
            case 991:
                return invoke$991(this);
            case 992:
                return invoke$992(this);
            case 993:
                return invoke$993(this);
            case 994:
                return invoke$994(this);
            case 995:
                return invoke$995(this);
            case 996:
                return invoke$996(this);
            case 997:
                return invoke$997(this);
            case 998:
                return invoke$998(this);
            case 999:
                return invoke$999(this);
            case 1000:
                return invoke$1000(this);
            case 1001:
                return invoke$1001(this);
            case 1002:
                return invoke$1002(this);
            case 1003:
                return invoke$1003(this);
            case 1004:
                return invoke$1004(this);
            case 1005:
                return invoke$1005(this);
            case 1006:
                return invoke$1006(this);
            case 1007:
                return invoke$1007(this);
            case 1008:
                return invoke$1008(this);
            case 1009:
                return invoke$1009(this);
            case 1010:
                return invoke$1010(this);
            case 1011:
                return invoke$1011(this);
            case 1012:
                return invoke$1012(this);
            case 1013:
                return invoke$1013(this);
            case 1014:
                return invoke$1014(this);
            case 1015:
                return invoke$1015(this);
            case 1016:
                return invoke$1016(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return "cross_platform_not_init";
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return "lynx";
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1164010gHs.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1164000gHr.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AutoCheckUtils.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: X.0hG8
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return EcomSearchSliceHelper.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$939(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$964(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: X.0gXC
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$966(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return VoiceSearchExperiment.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$967(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: X.0gY7
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS324S0000000_26(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1001(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_search_image_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1002(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1003(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1006(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CountDownTimer.CountDownTimerListener() { // from class: X.0hl8
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                ThumbnailChangeCountDownTimerManager.LIZIZ = true;
                CountDownTimer.CountDownTimerListener countDownTimerListener = ThumbnailChangeCountDownTimerManager.LIZJ;
                if (countDownTimerListener != null) {
                    countDownTimerListener.onFinish();
                }
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
                ThumbnailChangeCountDownTimerManager.LIZIZ = false;
                CountDownTimer.CountDownTimerListener countDownTimerListener = ThumbnailChangeCountDownTimerManager.LIZJ;
                if (countDownTimerListener != null) {
                    countDownTimerListener.onStart();
                }
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                CountDownTimer.CountDownTimerListener countDownTimerListener = ThumbnailChangeCountDownTimerManager.LIZJ;
                if (countDownTimerListener != null) {
                    countDownTimerListener.onTick(j);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1009(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1010(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Object() { // from class: X.0hcd
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$1012(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1013(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotInnerDefault();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1015(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchApi.LIZJ(SearchApi.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchApi.LIZJ(SearchApi.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LimitedSizeQueue(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchApi.LIZJ(SearchApi.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchApi.LIZJ(SearchApi.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1183500gnJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        PitayaHelper.LIZIZ("ecom_srp_scroll_predict.loadmore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LruCache(1024);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1182760gm7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1216110hdu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new OpenSubPageHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LruCache(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C2401111IsM.LIZIZ.LLLLLLLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PoiPatchDataCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1166450gLo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LifePagePreloadManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new InterfaceC1213290hZM() { // from class: X.0hZO
            public final Map<PreloadPage, InterfaceC1213300hZN> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC1213290hZM
            public final InterfaceC1213300hZN LIZ(PreloadPage preloadPage) {
                Intrinsics.checkNotNullParameter(preloadPage, "preloadPage");
                int i = C1213320hZP.LIZ[preloadPage.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        InterfaceC1213300hZN interfaceC1213300hZN = (InterfaceC1213300hZN) ((LinkedHashMap) this.LIZ).get(preloadPage);
                        if (interfaceC1213300hZN == null) {
                            InterfaceC1213300hZN interfaceC1213300hZN2 = new InterfaceC1213300hZN() { // from class: X.13If
                                /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
                                /* JADX WARN: Removed duplicated region for block: B:54:0x0150  */
                                /* JADX WARN: Removed duplicated region for block: B:62:0x01a5  */
                                @Override // X.InterfaceC1213300hZN
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LIZ(androidx.fragment.app.FragmentActivity r23, X.C20029113Ig r24) {
                                    /*
                                        Method dump skipped, instructions count: 430
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C20029013If.LIZ(androidx.fragment.app.FragmentActivity, X.13Ig):void");
                                }
                            };
                            this.LIZ.put(preloadPage, interfaceC1213300hZN2);
                            return interfaceC1213300hZN2;
                        }
                        return interfaceC1213300hZN;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC1213300hZN interfaceC1213300hZN3 = (InterfaceC1213300hZN) ((LinkedHashMap) this.LIZ).get(preloadPage);
                if (interfaceC1213300hZN3 != null) {
                    return interfaceC1213300hZN3;
                }
                InterfaceC1213300hZN interfaceC1213300hZN4 = new InterfaceC1213300hZN() { // from class: X.13Ie
                    @Override // X.InterfaceC1213300hZN
                    public final void LIZ(FragmentActivity activity, C20029113Ig preloadParams) {
                        C1213280hZL c1213280hZL;
                        String str;
                        long jLongValue;
                        Map map;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(preloadParams, "preloadParams");
                        if (preloadParams instanceof C1213280hZL) {
                            c1213280hZL = (C1213280hZL) preloadParams;
                        } else {
                            c1213280hZL = null;
                        }
                        if (c1213280hZL == null) {
                            C1181130gjU.LIZIZ("GoodsDetailPreloader", "preloadParams is not GoodsPreloadParamsModel", null);
                            return;
                        }
                        PoiBizCode poiBizCodeLIZ = C1511740pKj.LIZ(c1213280hZL.LIZ());
                        String strLJIIIZ = c1213280hZL.LJIIIZ();
                        if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                            String strLJIIIIZZ = c1213280hZL.LJIIIIZZ();
                            if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
                                DetailEnterPage detailEnterPage = DetailEnterPage.SEARCH;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Uri uri = Uri.parse(strLJIIIIZZ);
                                Set<String> queryParameterNames = uri.getQueryParameterNames();
                                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                                Iterator<T> it = queryParameterNames.iterator();
                                while (true) {
                                    str = "";
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    String str2 = (String) it.next();
                                    String queryParameter = uri.getQueryParameter(str2);
                                    if (queryParameter != null) {
                                        str = queryParameter;
                                    }
                                    linkedHashMap.put(str2, str);
                                }
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("from_scene", c1213280hZL.LIZJ());
                                linkedHashMap2.put("from_sub_scene", c1213280hZL.LIZLLL());
                                linkedHashMap2.put("target_page", c1213280hZL.LJII());
                                linkedHashMap2.put("pitaya_callback_duration", String.valueOf(c1213280hZL.LJI()));
                                linkedHashMap2.put("pitaya_business_name", c1213280hZL.LJFF());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Long lLJ = c1213280hZL.LJ();
                                if (lLJ != null) {
                                    jLongValue = lLJ.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                linkedHashMap2.put("prefetch_start_duration", String.valueOf(jCurrentTimeMillis - jLongValue));
                                linkedHashMap2.put("parse_param_start_time", String.valueOf(c1213280hZL.LJ()));
                                String strLJIIIIZZ2 = c1213280hZL.LJIIIIZZ();
                                if (strLJIIIIZZ2 != null) {
                                    str = strLJIIIIZZ2;
                                }
                                linkedHashMap2.put("biz_code", Uri.parse(str).getQueryParameter("biz_code"));
                                String strLIZIZ = c1213280hZL.LIZIZ();
                                if (strLIZIZ != null && (map = (Map) GsonUtil.fromJson(strLIZIZ, new TypeToken<Map<String, String>>() { // from class: X.08BQ
                                }.getType())) != null) {
                                    linkedHashMap2.putAll(map);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("startRequestPreload poiBizCode: ");
                                sb.append(poiBizCodeLIZ);
                                sb.append(", spuId: ");
                                sb.append(strLJIIIZ);
                                sb.append(", targetSchema: ");
                                sb.append(strLJIIIIZZ);
                                sb.append(", detailEnterPage: ");
                                sb.append(detailEnterPage);
                                sb.append(", params: ");
                                sb.append(linkedHashMap);
                                sb.append(", mobParams: ");
                                sb.append(linkedHashMap2);
                                C1181130gjU.LIZ("GoodsDetailPreloader", StringBuilderCache.release(sb));
                                GoodsDetailServiceImpl.LJFF().LIZJ(poiBizCodeLIZ, strLJIIIZ, detailEnterPage, linkedHashMap, false, linkedHashMap2);
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("targetSchema is empty, spuId: ");
                            sb2.append(strLJIIIZ);
                            C1181130gjU.LIZIZ("GoodsDetailPreloader", StringBuilderCache.release(sb2), null);
                            return;
                        }
                        C1181130gjU.LIZIZ("GoodsDetailPreloader", "spuId is empty", null);
                    }
                };
                this.LIZ.put(preloadPage, interfaceC1213300hZN4);
                return interfaceC1213300hZN4;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.h();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Lighten.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Lighten.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_multi_column_popover_guide", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_multi_column_popover_shown_config", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchCloudTabConfigSettings.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        List<String> list = PreSearchIdList.LIZ;
        return PreSearchIdList.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.LLLLZI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ECSearchASRManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("Hubble_Search", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("LongLinkClickRepo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("HubbleSearchLuckyImpl");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1221050hls();
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1229240hz5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AbstractC2204171B8i() { // from class: X.0i0d
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                TextView textView = (TextView) findViewById(R.id.cxk);
                if (textView != null) {
                    C1111104Gc.LIZJ(textView, 14.0f);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("click_desc_feed_layer_view_pager_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1217810hge.LIZIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return VelocityTracker.obtain();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231810i3E(C1BBJ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1170430gSE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1163120gGR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_coin_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchBoxHeaderAmbientHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchApiParamsReportHelper.SearchApiParamsReportInterceptor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1177650gds();
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231810i3E(C1BBJ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1177310gdK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchBoxHeaderAmbientHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1177030gcs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231810i3E(C1BBJ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AbstractC2204171B8i() { // from class: X.0i0c
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
                Context context = getCardContext().c.getContext();
                if (context == null) {
                    return;
                }
                View rootView = getRootView();
                if (rootView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS3S0400000_4(rootView, this, context, aweme, 7));
                }
                FragmentActivity activity = getPageContext().getFragment().getActivity();
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c788130Up6.getClass();
                InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, activity);
                if (interfaceC1163310gGk != null) {
                    interfaceC1163310gGk.E60("middle_c2_feed");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1230210i0e();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231810i3E(C1BBJ.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ByteSyncInitServiceImpl.createIByteSyncInitServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231120i27("/detail_flow");
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231120i27("/aweme/v1/aweme/listcollection/");
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1231120i27("/aweme/v1/listen_video/collect_unfinished");
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AbilityManagerFactoryDowngrade();
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return RouteMonitor.LJJJJLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchDynamicPatchTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("ad_mac_address");
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchDynamicPatchTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1205590hMw(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchAiStreamViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1210540hUv();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchAiDesktopWidgetUtil.LIZIZ = false;
        SearchAiDesktopWidgetUtil.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchAiDesktopWidgetUtil.LIZIZ = false;
        SearchAiDesktopWidgetUtil.LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new InterfaceC1200260hEL() { // from class: X.0hEN
            public static long LIZJ = -1;
            public final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search_v2", 1);
            public final String LIZIZ = AccountProxyService.userService().getCurUserId();

            @Override // X.InterfaceC1200260hEL
            public final long LJFF() {
                return LIZJ;
            }

            @Override // X.InterfaceC1200260hEL
            public final void clearAll() {
                this.LIZ.clear();
                LIZJ = -1L;
            }

            @Override // X.InterfaceC1200260hEL
            public final boolean LIZ() {
                Keva keva = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("__has_history");
                return keva.getBoolean(StringBuilderCache.release(sb), false);
            }

            @Override // X.InterfaceC1200260hEL
            public final void LIZLLL() {
                Keva keva = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("__has_history");
                keva.storeBoolean(StringBuilderCache.release(sb), true);
            }

            @Override // X.InterfaceC1200260hEL
            public final AiConversationInfo LJ() {
                Keva keva = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("__latest_conversation");
                return (AiConversationInfo) C1207600hQB.LIZIZ(keva.getString(StringBuilderCache.release(sb), ""), AiConversationInfo.class);
            }

            @Override // X.InterfaceC1200260hEL
            public final void LIZIZ(long j) {
                LIZJ = j;
            }

            @Override // X.InterfaceC1200260hEL
            public final void LIZJ(AiConversationInfo aiConversationInfo) {
                if (aiConversationInfo == null) {
                    Keva keva = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZIZ);
                    sb.append("__latest_conversation");
                    keva.erase(StringBuilderCache.release(sb));
                    return;
                }
                String json = GsonProtectorUtils.toJson(C898070Z4w.LIZ, aiConversationInfo);
                Keva keva2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append("__latest_conversation");
                keva2.storeString(StringBuilderCache.release(sb2), json);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SseBaseApiNetworkModule(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        PitayaHelper.LIZIZ("ecom_srp_scroll_predict.loadmore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new DownGradeECSearchService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("AISearchKeva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1190880gzD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1174520gYp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1182760gm7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1183500gnJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_search_recreate", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1174230gYM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1174170gYG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchKeyboardInfoMobEvent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new WeakHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1223350hpa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1223350hpa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("guess_search_switch_status", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchSpanLinkMovementMethod();
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("SearchHistoryWordTagManager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("SearchWordTypeManager");
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("search_frequent_hist_storage");
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PassThroughParamsHolder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SearchLogIdListenInterceptor(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.w();
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("search_device_score_cache", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ECDefaultDoFrameMessageSendProxy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1189380gwn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return C1IUN.LIZJ.getSearchSessionId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new DefaultSearchSmartPostService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new DefaultSearchSmartMobService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new DefaultSearchSmartPagingService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new DefaultSearchSmartTaskService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SseGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1167620gNh();
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199190hCc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199190hCc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199720hDT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PhotoSearchResultFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1197400h9j();
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1197450h9o();
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PhotoSearchRepo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1197430h9m();
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new FindSimilarSearchResultFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new FindSimilarSearchResultV1Fragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199200hCd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PhotoSearchRepoV1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new InterfaceC1197880hAV() { // from class: X.0h3s
            public Map<String, C1193790h3u> LIZ;
            public List<ResultSectionConfig> LIZIZ;

            @Override // X.InterfaceC1197880hAV
            public final boolean LIZ() {
                ResultSectionConfig resultSectionConfig;
                String sectionId;
                Map<String, C1193790h3u> map;
                C1193790h3u c1193790h3u;
                SectionConfig sectionConfig;
                LoadMoreConfig loadMoreConfig;
                List<ResultSectionConfig> list = this.LIZIZ;
                if (list == null || (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) == null || (sectionId = resultSectionConfig.getSectionId()) == null || (map = this.LIZ) == null || (c1193790h3u = (C1193790h3u) ((LinkedHashMap) map).get(sectionId)) == null || (sectionConfig = c1193790h3u.LIZLLL) == null || (loadMoreConfig = sectionConfig.getLoadMoreConfig()) == null || !loadMoreConfig.getHasMore()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1197880hAV
            public final int LIZJ() {
                ResultSectionConfig resultSectionConfig;
                String sectionId;
                Map<String, C1193790h3u> map;
                C1193790h3u c1193790h3u;
                int size;
                List<ResultSectionConfig> list = this.LIZIZ;
                if (list == null || (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (sectionId = resultSectionConfig.getSectionId()) == null || (map = this.LIZ) == null || (c1193790h3u = (C1193790h3u) ((LinkedHashMap) map).get(sectionId)) == null) {
                    return 0;
                }
                List<SearchAggregateCommodity> list2 = c1193790h3u.LIZJ;
                if (list2 == null || (size = list2.size()) <= 0) {
                    return -1;
                }
                return size - 1;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
            @Override // X.InterfaceC1197880hAV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> LJFF() {
                /*
                    r3 = this;
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.List<com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig> r0 = r3.LIZIZ
                    if (r0 == 0) goto L33
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                    com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig r0 = (com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig) r0
                    if (r0 == 0) goto L33
                    java.lang.String r1 = r0.getSectionId()
                    if (r1 == 0) goto L33
                    java.util.Map<java.lang.String, X.0h3u> r0 = r3.LIZ
                    if (r0 == 0) goto L34
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r1 = r0.get(r1)
                    X.0h3u r1 = (X.C1193790h3u) r1
                    if (r1 == 0) goto L34
                    boolean r0 = r1.LJI
                    if (r0 != 0) goto L2c
                    r1.LIZIZ()
                L2c:
                    java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> r0 = r1.LIZJ
                    if (r0 == 0) goto L34
                L30:
                    r2.addAll(r0)
                L33:
                    return r2
                L34:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    goto L30
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1193770h3s.LJFF():java.util.List");
            }

            @Override // X.InterfaceC1197880hAV
            public final void destroy() {
                Map<String, C1193790h3u> map = this.LIZ;
                if (map != null) {
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        ((C1193790h3u) ((Map.Entry) it.next()).getValue()).LIZ = null;
                    }
                }
            }

            @Override // X.InterfaceC1197880hAV
            public final void loadMore() {
                ResultSectionConfig resultSectionConfig;
                String sectionId;
                Map<String, C1193790h3u> map;
                C1193790h3u c1193790h3u;
                List<ResultSectionConfig> list = this.LIZIZ;
                if (list != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null && (sectionId = resultSectionConfig.getSectionId()) != null && (map = this.LIZ) != null && (c1193790h3u = (C1193790h3u) ((LinkedHashMap) map).get(sectionId)) != null) {
                    c1193790h3u.LIZIZ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
            @Override // X.InterfaceC1197880hAV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> LIZIZ() {
                /*
                    r5 = this;
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    java.util.List<com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig> r0 = r5.LIZIZ
                    if (r0 == 0) goto L4d
                    java.util.Iterator r3 = r0.iterator()
                    r1 = 0
                Le:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L4d
                    java.lang.Object r0 = r3.next()
                    int r2 = r1 + 1
                    if (r1 >= 0) goto L1f
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L1f:
                    com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig r0 = (com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig) r0
                    if (r1 == 0) goto L45
                    java.lang.String r1 = r0.getSectionId()
                    if (r1 == 0) goto L45
                    java.util.Map<java.lang.String, X.0h3u> r0 = r5.LIZ
                    if (r0 == 0) goto L47
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r1 = r0.get(r1)
                    X.0h3u r1 = (X.C1193790h3u) r1
                    if (r1 == 0) goto L47
                    boolean r0 = r1.LJI
                    if (r0 != 0) goto L3e
                    r1.LIZIZ()
                L3e:
                    java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> r0 = r1.LIZJ
                    if (r0 == 0) goto L47
                L42:
                    r4.addAll(r0)
                L45:
                    r1 = r2
                    goto Le
                L47:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    goto L42
                L4d:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1193770h3s.LIZIZ():java.util.List");
            }

            @Override // X.InterfaceC1197880hAV
            public final boolean LJ(String str) {
                String sectionId;
                ResultSectionConfig resultSectionConfig;
                List<ResultSectionConfig> list = this.LIZIZ;
                if (list != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
                    sectionId = resultSectionConfig.getSectionId();
                } else {
                    sectionId = null;
                }
                return Intrinsics.areEqual(sectionId, str);
            }

            @Override // X.InterfaceC1197880hAV
            public final void LIZLLL(PhotoSearchModelV1 photoSearchModelV1, ECSearchCommodityResponse result, List list) {
                FeedLayer feedLayer;
                List<FeedSection> feedSections;
                C1193790h3u c1193790h3u;
                SectionConfig sectionConfig;
                Map<String, SectionConfig> sectionConfig2;
                String sectionId;
                String searchId;
                String ecomSearchPassThrough;
                BasicInfo basicInfo;
                LoadMoreConfig loadMoreConfig;
                ResultSectionConfig resultSectionConfig;
                ResultSectionConfig resultSectionConfig2;
                LoadMoreConfig loadMoreConfig2;
                SectionConfig sectionConfig3;
                Map<String, SectionConfig> sectionConfig4;
                String sectionId2;
                String searchId2;
                String ecomSearchPassThrough2;
                BasicInfo basicInfo2;
                LoadMoreConfig loadMoreConfig3;
                ResultSectionConfig resultSectionConfig3;
                ResultSectionConfig resultSectionConfig4;
                LoadMoreConfig loadMoreConfig4;
                Map<String, C1193790h3u> map;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZIZ = list;
                if (this.LIZ == null) {
                    this.LIZ = new LinkedHashMap();
                }
                PageData pageDataLJJLIIIJLLLLLLLZ = result.LJJLIIIJLLLLLLLZ();
                if (pageDataLJJLIIIJLLLLLLLZ != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ.getFeedLayer()) != null && (feedSections = feedLayer.getFeedSections()) != null) {
                    for (FeedSection feedSection : feedSections) {
                        if (!Intrinsics.areEqual(feedSection.getSectionId(), "sort_and_filter_section")) {
                            String sectionId3 = feedSection.getSectionId();
                            String ecomSearchAllPassThrough = null;
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ResultSectionConfig resultSectionConfig5 = (ResultSectionConfig) it.next();
                                        if (Intrinsics.areEqual(resultSectionConfig5.getSectionId(), sectionId3)) {
                                            String sectionId4 = feedSection.getSectionId();
                                            if (sectionId4 != null && (map = this.LIZ) != null) {
                                                c1193790h3u = (C1193790h3u) ((LinkedHashMap) map).get(sectionId4);
                                            } else {
                                                c1193790h3u = null;
                                            }
                                            if (c1193790h3u != null) {
                                                String sectionId5 = feedSection.getSectionId();
                                                List<SearchAggregateCommodity> items = feedSection.getItems();
                                                if (Intrinsics.areEqual(feedSection.getSectionId(), "feed_section")) {
                                                    sectionConfig = new SectionConfig();
                                                    BizData bizDataLJJLIIIJLJLI = result.LJJLIIIJLJLI();
                                                    if (bizDataLJJLIIIJLJLI != null) {
                                                        loadMoreConfig2 = bizDataLJJLIIIJLJLI.getLoadMoreConfig();
                                                    } else {
                                                        loadMoreConfig2 = null;
                                                    }
                                                    sectionConfig.setLoadMoreConfig(loadMoreConfig2);
                                                    sectionConfig.setLogPb(result.getLogPb());
                                                } else {
                                                    BizData bizDataLJJLIIIJLJLI2 = result.LJJLIIIJLJLI();
                                                    if (bizDataLJJLIIIJLJLI2 != null && (sectionConfig2 = bizDataLJJLIIIJLJLI2.getSectionConfig()) != null) {
                                                        sectionConfig = sectionConfig2.get(feedSection.getSectionId());
                                                    } else {
                                                        sectionConfig = null;
                                                    }
                                                }
                                                String sectionId6 = feedSection.getSectionId();
                                                if (list != null && (resultSectionConfig2 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull(list)) != null) {
                                                    sectionId = resultSectionConfig2.getSectionId();
                                                } else {
                                                    sectionId = null;
                                                }
                                                boolean zAreEqual = Intrinsics.areEqual(sectionId6, sectionId);
                                                if (list != null && (resultSectionConfig = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                                                    searchId = resultSectionConfig.getSearchId();
                                                } else {
                                                    searchId = null;
                                                }
                                                BizData bizDataLJJLIIIJLJLI3 = result.LJJLIIIJLJLI();
                                                if (bizDataLJJLIIIJLJLI3 != null && (loadMoreConfig = bizDataLJJLIIIJLJLI3.getLoadMoreConfig()) != null) {
                                                    ecomSearchPassThrough = loadMoreConfig.getEcomSearchPassThrough();
                                                } else {
                                                    ecomSearchPassThrough = null;
                                                }
                                                BizData bizDataLJJLIIIJLJLI4 = result.LJJLIIIJLJLI();
                                                if (bizDataLJJLIIIJLJLI4 != null && (basicInfo = bizDataLJJLIIIJLJLI4.getBasicInfo()) != null) {
                                                    ecomSearchAllPassThrough = basicInfo.getEcomSearchAllPassThrough();
                                                }
                                                c1193790h3u.LIZ(photoSearchModelV1, sectionId5, resultSectionConfig5, items, sectionConfig, zAreEqual, searchId, ecomSearchPassThrough, ecomSearchAllPassThrough);
                                            } else {
                                                Map<String, C1193790h3u> map2 = this.LIZ;
                                                if (map2 != null) {
                                                    String sectionId7 = feedSection.getSectionId();
                                                    if (sectionId7 == null) {
                                                        sectionId7 = "";
                                                    }
                                                    C1193790h3u c1193790h3u2 = new C1193790h3u();
                                                    String sectionId8 = feedSection.getSectionId();
                                                    List<SearchAggregateCommodity> items2 = feedSection.getItems();
                                                    if (Intrinsics.areEqual(feedSection.getSectionId(), "feed_section")) {
                                                        sectionConfig3 = new SectionConfig();
                                                        BizData bizDataLJJLIIIJLJLI5 = result.LJJLIIIJLJLI();
                                                        if (bizDataLJJLIIIJLJLI5 != null) {
                                                            loadMoreConfig4 = bizDataLJJLIIIJLJLI5.getLoadMoreConfig();
                                                        } else {
                                                            loadMoreConfig4 = null;
                                                        }
                                                        sectionConfig3.setLoadMoreConfig(loadMoreConfig4);
                                                        sectionConfig3.setLogPb(result.getLogPb());
                                                    } else {
                                                        BizData bizDataLJJLIIIJLJLI6 = result.LJJLIIIJLJLI();
                                                        if (bizDataLJJLIIIJLJLI6 != null && (sectionConfig4 = bizDataLJJLIIIJLJLI6.getSectionConfig()) != null) {
                                                            sectionConfig3 = sectionConfig4.get(feedSection.getSectionId());
                                                        } else {
                                                            sectionConfig3 = null;
                                                        }
                                                    }
                                                    String sectionId9 = feedSection.getSectionId();
                                                    if (list != null && (resultSectionConfig4 = (ResultSectionConfig) CollectionsKt___CollectionsKt.lastOrNull(list)) != null) {
                                                        sectionId2 = resultSectionConfig4.getSectionId();
                                                    } else {
                                                        sectionId2 = null;
                                                    }
                                                    boolean zAreEqual2 = Intrinsics.areEqual(sectionId9, sectionId2);
                                                    if (list != null && (resultSectionConfig3 = (ResultSectionConfig) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
                                                        searchId2 = resultSectionConfig3.getSearchId();
                                                    } else {
                                                        searchId2 = null;
                                                    }
                                                    BizData bizDataLJJLIIIJLJLI7 = result.LJJLIIIJLJLI();
                                                    if (bizDataLJJLIIIJLJLI7 != null && (loadMoreConfig3 = bizDataLJJLIIIJLJLI7.getLoadMoreConfig()) != null) {
                                                        ecomSearchPassThrough2 = loadMoreConfig3.getEcomSearchPassThrough();
                                                    } else {
                                                        ecomSearchPassThrough2 = null;
                                                    }
                                                    BizData bizDataLJJLIIIJLJLI8 = result.LJJLIIIJLJLI();
                                                    if (bizDataLJJLIIIJLJLI8 != null && (basicInfo2 = bizDataLJJLIIIJLJLI8.getBasicInfo()) != null) {
                                                        ecomSearchAllPassThrough = basicInfo2.getEcomSearchAllPassThrough();
                                                    }
                                                    c1193790h3u2.LIZ(photoSearchModelV1, sectionId8, resultSectionConfig5, items2, sectionConfig3, zAreEqual2, searchId2, ecomSearchPassThrough2, ecomSearchAllPassThrough);
                                                    map2.put(sectionId7, c1193790h3u2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199200hCd();
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199720hDT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new PhotoSearchResultV1Fragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$901(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1199630hDK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$903(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$904(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_intermediate");
    }

    public static /* bridge */ /* synthetic */ Object invoke$905(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new CachalotBusinessDataItemTypeAdapterFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$937(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AnimatorSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$938(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1194740h5R();
    }

    public static /* bridge */ /* synthetic */ Object invoke$941(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new VisualSearchResultPanelFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$944(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_search_result_textarea_mark");
    }

    public static /* bridge */ /* synthetic */ Object invoke$949(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_search_image_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$951(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_search_image_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$956(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_search_result_textarea_mark");
    }

    public static /* bridge */ /* synthetic */ Object invoke$957(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Keva.getRepo("visual_circle_search_page_guide_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$958(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchSmartTaskService.Companion.instance();
    }

    public static /* bridge */ /* synthetic */ Object invoke$959(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$960(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1194850h5c();
    }

    public static /* bridge */ /* synthetic */ Object invoke$961(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$962(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$963(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new com.bytedance.ies.sdk.widgets.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$969(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$970(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new AbstractC1071290dsK() { // from class: X.0hd6
            @Override // X.AbstractC1071290dsK
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d2f33;
            }

            @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/searcharticle/detail/fragment/ArticleLoadingFragment";
            }

            @Override // X.AbstractC1071290dsK, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "ArticleLoadingFragment";
            }

            @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
            public final List<QUIModule> subModules() {
                return null;
            }

            @Override // X.AbstractC1071290dsK, X.InterfaceC1071550dsk
            public final QIPresenter uN() {
                return new ArticleLoadingPresenter();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1000(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_ecom_search_new_design", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "search_qishui_music_format", 31744, GeckoXAdapter.INVALID_BUCKET_ID);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (SearchUiQualityGsExperiment.INSTANCE.getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115053);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (PoiToastApi) SearchApi.LJFF().create(PoiToastApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchComponentApi searchComponentApi = SearchComponentApi.LIZ;
        return (IRetrofit) SearchComponentApi.LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String str = SearchComponentApi.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-SEARCH_HOST>(...)");
        return SearchComponentApi.LIZ(str, null, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SearchHistoryApi) SearchApi.LJFF().create(SearchHistoryApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SuggestWordsApi) SearchApi.LJFF().create(SuggestWordsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115053);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new String[]{"default_search_keyword", "normal_search", "search_sug", "recom_search", "related_search_anchor_live"};
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115053);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("disable_guess_search_anchor", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (IntermediateSettingsHistory) GsonProtectorUtils.fromJson(GsonUtil.getGson(), CommodityIntermediateContainerSettingsHistory.LIZ, IntermediateSettingsHistory.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ISearchService.Companion.LIZ(ISearchService.LIZ).legacyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115053);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return LynxEnv.inst().getSSRApiVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (CommodityPreloadConfig) SearchCommodityPreloadConfigSettings.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (TabPreloadConfig) MixPreloadConfigSettings.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (PreloadConfig) PreloadConfigSettings.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115053);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new TypeToken<List<? extends SearchHistoryPO>>() { // from class: com.ss.android.ugc.aweme.discover.model.AbsCrossDeviceSearchHistoryManager$typeToken$2$1
        }.getType();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        if (SearchMiddleSupportMultiTabsExp.LIZ()) {
            return new SearchMiddlePageInfo();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (IntermediateSettingsHistory) GsonProtectorUtils.fromJson(GsonUtil.getGson(), PoiLifeMallIntermediateContainerSettingsHistory.LIZ, IntermediateSettingsHistory.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (IntermediateSettingsHistory) GsonProtectorUtils.fromJson(GsonUtil.getGson(), SearchIntermediateContainerSettingsHistory.LIZ, IntermediateSettingsHistory.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AccountService.LIZLLL().userService().getCurUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C0ZHR[]) GsonProtectorUtils.fromJson(GsonUtil.getGson(), "\n        [{\"container_type\":1,\"identifier\":\"poi\",\"container_config\":{\"btm_id\":\"a1128.b5330.c0.d0\",\"enter_from\":\"search_result\",\"enter_from_dict\":{\"life_mall_channel\":\"life_mall_channel_search\"},\"search_type\":\"poi\",\"btm_id_dict\":{\"life_mall_channel\":\"a1128.b0737.c0.d0\"},\"search_channel_dict\":{\"life_mall_channel\":\"aweme_lifeservice_mall\"}},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"poi\",\"search_container_config\":{\"place_holder\":\"搜索地点\",\"tab_type\":\"poi\",\"tab_name\":\"地点\",\"tab_ui_config\":{}},\"feed_type\":7,\"register_module_configs\":[{\"module_type\":\"feed_view\",\"module_id\":\"poi\"},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"status_view\",\"module_id\":\"poi\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"dataFetchModule\",\"module_id\":\"poi\"},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v1/search/poi/vertical/\",\"stream_path\":\"/aweme/v1/search/poi/vertical/stream/\"}},{\"module_type\":\"dataHandleModule\",\"module_id\":\"poi\"},{\"module_type\":\"SearchOptimizeModule\",\"module_id\":\"\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"poi\"},{\"module_type\":\"PoiLocationModule\",\"module_id\":\"poi\"},{\"module_type\":\"type_filter\",\"module_id\":\"\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"HandleGlobalDoodle\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"PoiCouponModule\",\"module_id\":\"\"},{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"SearchLoginViewModule\",\"module_id\":\"\"},{\"module_type\":\"PreBindModule\",\"module_id\":\"\"},{\"module_type\":\"SearchLifeHistoryModule\",\"module_id\":\"\"},{\"module_type\":\"SearchBackGeneralModule\",\"module_id\":\"\"},{\"module_type\":\"OperateStructModule\",\"module_id\":\"\"},{\"module_type\":\"auto_play\",\"module_id\":\"life_service_video\"},{\"module_type\":\"passThroughParamsModule\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"container_type\":1,\"identifier\":\"experience\",\"container_config\":{\"btm_id\":\"a1128.b4038.c0.d0\",\"enter_from\":\"search_result\",\"enter_from_dict\":{},\"search_type\":\"experience\",\"btm_id_dict\":{},\"search_channel_dict\":{}},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"experience\",\"search_container_config\":{\"place_holder\":\"经验垂搜\",\"tab_type\":\"experience\",\"tab_name\":\"经验\",\"tab_ui_config\":{}},\"feed_type\":9,\"register_module_configs\":[{\"module_type\":\"feed_view\",\"module_id\":\"experience\"},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"status_view\",\"module_id\":\"experience\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"dataFetchModule\",\"module_id\":\"experience\"},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v1/search/experience/\",\"stream_path\":\"/aweme/v1/search/experience/stream/\"}},{\"module_type\":\"dataHandleModule\",\"module_id\":\"experience\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"experience\"},{\"module_type\":\"PoiLocationModule\",\"module_id\":\"experience\"},{\"module_type\":\"type_filter\",\"module_id\":\"\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"HandleGlobalDoodle\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"experience\"},{\"module_type\":\"PoiCouponModule\",\"module_id\":\"\"},{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"digg_module\",\"module_id\":\"experience\",\"module_config\":{}},{\"module_type\":\"jumpDetail\",\"module_id\":\"experience\",\"module_config\":{}},{\"module_type\":\"SearchBackGeneralModule\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"container_type\":1,\"container_config\":{\"btm_id\":\"a1128.b3509.c0.d0\",\"enter_from\":\"search_result\",\"search_type\":\"tag\"},\"search_container_config\":{\"place_holder\":\"搜索话题\",\"tab_type\":\"hashtag\",\"tab_name\":\"话题\",\"tab_ui_config\":{}},\"network_request_path\":\"/aweme/v2/search/challenge/\",\"feed_type\":5},{\"container_config\":{\"btm_id\":\"a1128.b0534.c0.d0\",\"btm_id_dict\":{},\"enter_from\":\"search_result\",\"enter_from_dict\":{},\"search_channel_dict\":{},\"search_type\":\"video\"},\"container_type\":1,\"feed_type\":2,\"identifier\":\"video\",\"register_module_configs\":[{\"module_id\":\"video\",\"module_type\":\"feed_view\",\"module_config\":{\"container_background_color\":{\"dark_color\":\"#FF0E0F1A\",\"light_color\":\"#FFF8F8F8\"}}},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_config\":{\"should_clear_data\":\"false\"},\"module_id\":\"video\",\"module_type\":\"status_view\"},{\"module_id\":\"\",\"module_type\":\"dataFetchModule\"},{\"module_config\":{\"path\":\"/aweme/v2/search/item/\"},\"module_id\":\"\",\"module_type\":\"network\"},{\"module_id\":\"video\",\"module_type\":\"dataHandleModule\"},{\"module_id\":\"video\",\"module_type\":\"RequestParamsModule\"},{\"module_id\":\"\",\"module_type\":\"filter_settings\"},{\"module_id\":\"\",\"module_type\":\"dataRepo\"},{\"module_id\":\"\",\"module_type\":\"AppbarLayoutModule\"},{\"module_id\":\"\",\"module_type\":\"TopBarLayoutModule\"},{\"module_id\":\"\",\"module_type\":\"gold_task\"},{\"module_id\":\"\",\"module_type\":\"SearchFeelGood\"},{\"module_id\":\"\",\"module_type\":\"HandleGlobalDoodle\"},{\"module_id\":\"\",\"module_type\":\"SearchMobEvent\"},{\"module_id\":\"\",\"module_type\":\"auto_play\"},{\"module_id\":\"video\",\"module_type\":\"CardInteract\"},{\"module_id\":\"\",\"module_type\":\"GuideSearchModule\"},{\"module_config\":{},\"module_id\":\"\",\"module_type\":\"PerformanceEvent\"},{\"module_type\":\"jumpDetail\",\"module_id\":\"\",\"module_config\":{}},{\"module_id\":\"\",\"module_type\":\"MixBusinessModule\"},{\"module_id\":\"\",\"module_type\":\"activity_monitor\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}],\"search_container_config\":{\"place_holder\":\"视频垂搜\",\"tab_name\":\"视频\",\"tab_type\":\"video\",\"tab_ui_config\":{}},\"search_label\":\"video\"},{\"build_page\":true,\"container_config\":{\"btm_id\":\"\",\"btm_id_dict\":{},\"enter_from\":\"search_result\",\"enter_from_dict\":{},\"search_channel_dict\":{},\"search_type\":\"ai\"},\"container_type\":1,\"feed_type\":20,\"identifier\":\"ai\",\"register_module_configs\":[{\"module_id\":\"\",\"module_type\":\"feed_view\",\"module_config\":{\"disable_footer\":true}},{\"module_config\":{\"should_clear_data\":\"false\"},\"module_id\":\"skeleton\",\"module_type\":\"status_view\"},{\"module_config\":{\"always_show_when_scroll\":true},\"module_id\":\"\",\"module_type\":\"ambient\"},{\"module_id\":\"\",\"module_type\":\"dataFetchModule\"},{\"module_config\":{\"path\":\"aweme/v2/search/ai/\",\"check_status_code\":true},\"module_id\":\"\",\"module_type\":\"network\"},{\"module_id\":\"\",\"module_type\":\"WebViewPrerenderModule\"},{\"module_id\":\"\",\"module_type\":\"dataHandleModule\"},{\"module_id\":\"default\",\"module_type\":\"RequestParamsModule\",\"module_config\":{\"block_list\":[\"debug\",\"hot_search\",\"is_refresh_request\",\"json\",\"need_filter_settings\",\"recent_items\",\"search_rerank_info\",\"is_pull_refresh\",\"is_filter_search\",\"multi_mod\",\"goods_info_count\",\"loadmore_rerank\",\"user_avatar_shrink\",\"disable_double_column\",\"disable_hotspot_new_card\",\"disable_server_forecast\",\"disable_synthesis\",\"double_column_switch\",\"dynamic_type\",\"epidemic_card_type\",\"filter_selected\",\"general_search_inner_rerank\",\"general_search_layout_type\",\"goods_info_count\",\"goods_info_version\",\"is_adapt_elder\",\"mode\",\"user_disable_double_column\",\"video_cover_shrink\",\"bcm_chain\"],\"replace_map\":{\"nice_search_type\":\"ai\"}}},{\"module_id\":\"\",\"module_type\":\"dataRepo\"},{\"module_id\":\"\",\"module_type\":\"SearchMobEvent\"},{\"module_config\":{},\"module_id\":\"\",\"module_type\":\"PerformanceEvent\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}],\"search_container_config\":{\"place_holder\":\"AI搜\",\"tab_name\":\"AI搜\",\"tab_type\":\"ai\"},\"search_label\":\"ai\"},{\"container_type\":1,\"identifier\":\"life_service_video\",\"container_config\":{\"btm_id\":\"a1128.b5330.c0.d0\",\"enter_from\":\"life_service_video\",\"enter_from_dict\":{\"life_mall_channel\":\"life_mall_channel_search\"},\"search_type\":\"life_service_video\",\"btm_id_dict\":{\"life_mall_channel\":\"a1128.b0737.c0.d0\"},\"search_channel_dict\":{\"life_mall_channel\":\"aweme_lifeservice_mall\"}},\"search_label\":\"aweme_lifeservice_video\",\"search_container_config\":{\"place_holder\":\"搜索视频\",\"tab_type\":\"life_service_video\",\"tab_name\":\"视频\",\"tab_ui_config\":{}},\"feed_type\":22,\"register_module_configs\":[{\"module_type\":\"feed_view\",\"module_id\":\"poi\"},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"status_view\",\"module_id\":\"poi\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"dataFetchModule\",\"module_id\":\"\"},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v2/search/item/\"}},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"dataHandleModule\",\"module_id\":\"poi\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"poi\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"auto_play\",\"module_id\":\"life_service_video\"},{\"module_type\":\"jumpDetail\",\"module_id\":\"\"},{\"module_type\":\"CardInteract\",\"module_id\":\"life_service_video\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"CorrectViewModule\",\"module_id\":\"\"},{\"module_type\":\"update_like\",\"module_id\":\"\"},{\"module_type\":\"LynxEnvModule\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"container_type\":1,\"identifier\":\"user\",\"container_config\":{\"btm_id\":\"a1128.b3541.c0.d0\",\"enter_from\":\"search_result\",\"enter_from_dict\":{\"life_mall_channel\":\"life_mall_channel_search\"},\"search_type\":\"user\",\"btm_id_dict\":{\"life_mall_channel\":\"a1128.b3541.c0.d0\"},\"search_channel_dict\":{\"life_mall_channel\":\"aweme_lifeservice_mall\"}},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"user\",\"search_container_config\":{\"place_holder\":\"搜索用户\",\"tab_type\":\"user\",\"tab_name\":\"用户\",\"tab_ui_config\":{}},\"feed_type\":3,\"register_module_configs\":[{\"module_type\":\"feed_view\",\"module_id\":\"user\",\"module_config\":{\"use_native_load_more_empty\":false,\"need_load_more_check\":true}},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"status_view\",\"module_id\":\"user\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"dataFetchModule\",\"module_id\":\"user\"},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v2/search/discover/\"}},{\"module_type\":\"dataHandleModule\",\"module_id\":\"user\"},{\"module_type\":\"SearchOptimizeModule\",\"module_id\":\"\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"user\"},{\"module_type\":\"filter_settings\",\"module_id\":\"\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"HandleGlobalDoodle\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"preload_template\",\"module_id\":\"\"},{\"module_type\":\"user_search_enter_room_opt\",\"module_id\":\"\"},{\"module_type\":\"DynamicDocumentConfig\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"container_type\":1,\"identifier\":\"live\",\"container_config\":{\"btm_id\":\"a1128.b6041.c0.d0\",\"enter_from\":\"search_result\",\"search_type\":\"live\"},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"live\",\"search_container_config\":{\"place_holder\":\"搜索直播\",\"tab_type\":\"live\",\"tab_name\":\"直播\",\"tab_ui_config\":{}},\"feed_type\":6,\"register_module_configs\":[{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"feed_view\",\"module_id\":\"live\"},{\"module_type\":\"status_view\",\"module_id\":\"poi\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v2/search/live/\"}},{\"module_type\":\"auto_play\",\"module_id\":\"live\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"dataFetchModule\",\"module_id\":\"\"},{\"module_type\":\"jumpDetail\",\"module_id\":\"live\"},{\"module_type\":\"dataHandleModule\",\"module_id\":\"default\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"build\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"CorrectViewModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"SearchLoginViewModule\",\"module_id\":\"\"},{\"module_type\":\"PreBindModule\",\"module_id\":\"\"},{\"module_type\":\"LynxEnvModule\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"build_page\":true,\"container_config\":{\"btm_id\":\"\",\"btm_id_dict\":{},\"enter_from\":\"lightapp_search\",\"enter_from_dict\":{},\"search_channel_dict\":{},\"search_type\":\"lightapp\",\"force_update_when_click_more\":true},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"container_type\":1,\"feed_type\":24,\"identifier\":\"lightapp\",\"register_module_configs\":[{\"module_id\":\"\",\"module_type\":\"feed_view\"},{\"module_config\":{\"should_clear_data\":\"false\"},\"module_id\":\"\",\"module_type\":\"status_view\"},{\"module_id\":\"\",\"module_type\":\"dataFetchModule\"},{\"module_config\":{\"path\":\"/aweme/v2/search/lightapp/\",\"check_status_code\":true},\"module_id\":\"\",\"module_type\":\"network\"},{\"module_id\":\"\",\"module_type\":\"WebViewPrerenderModule\"},{\"module_id\":\"\",\"module_type\":\"dataHandleModule\"},{\"module_id\":\"default\",\"module_type\":\"RequestParamsModule\",\"module_config\":{\"replace_map\":{\"nice_search_type\":\"lightapp\"}}},{\"module_id\":\"\",\"module_type\":\"dataRepo\"},{\"module_id\":\"\",\"module_type\":\"SearchMobEvent\"},{\"module_config\":{},\"module_id\":\"\",\"module_type\":\"PerformanceEvent\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}],\"search_container_config\":{\"place_holder\":\"小程序\",\"tab_name\":\"小程序\",\"tab_type\":\"lightapp\"},\"search_label\":\"lightapp\"},{\"build_page\":true,\"container_config\":{\"btm_id\":\"a1128.b366384\",\"search_type\":\"ecom_search_except_search_order_center_shop\",\"search_channel\":\"ecom_shop_hybrid\",\"enter_from\":\"ecom_search_except_search_order_center_shop\"},\"container_type\":1,\"feed_type\":25,\"identifier\":\"ecom_shop\",\"register_module_configs\":[{\"module_type\":\"shop_network\"},{\"module_type\":\"shop_status_view\"},{\"module_type\":\"shop_feed_view\"},{\"module_type\":\"shop_jump_module\"},{\"module_type\":\"shop_auto_play\"}],\"search_container_config\":{\"place_holder\":\"店铺\",\"tab_name\":\"店铺\",\"tab_type\":\"ecom_shop\",\"empty_title\":\"搜索结果为空\",\"empty_desc\":\"没有搜索到相关店铺\"},\"search_label\":\"ecom_shop\"},{\"container_type\":1,\"identifier\":\"life_service_live\",\"container_config\":{\"btm_id\":\"a1128.b0737.c0.d0\",\"enter_from\":\"search_result_lifeservice_live\",\"search_type\":\"life_service_live\"},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"aweme_lifeservice_live\",\"search_container_config\":{\"place_holder\":\"搜索直播\",\"tab_type\":\"life_service_live\",\"tab_name\":\"直播\",\"tab_ui_config\":{}},\"feed_type\":6,\"register_module_configs\":[{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"feed_view\",\"module_id\":\"live\"},{\"module_type\":\"status_view\",\"module_id\":\"poi\",\"module_config\":{\"should_clear_data\":\"false\"}},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v2/search/live/\"}},{\"module_type\":\"auto_play\",\"module_id\":\"live\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"dataFetchModule\",\"module_id\":\"\"},{\"module_type\":\"jumpDetail\",\"module_id\":\"live\"},{\"module_type\":\"dataHandleModule\",\"module_id\":\"poi\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"CorrectViewModule\",\"module_id\":\"\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"poi\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"LynxEnvModule\",\"module_id\":\"\"},{\"module_type\":\"SearchPitayaFeatureModule\",\"module_id\":\"\"},{\"module_type\":\"SearchLoginViewModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"}]},{\"build_page\":true,\"container_type\":1,\"identifier\":\"discuss\",\"container_config\":{\"btm_id\":\"a1128.b22337.c0.d0\",\"enter_from\":\"search_discussion\",\"search_type\":\"discuss\"},\"card_config\":{\"enable_bottom_divider\":false,\"enable_top_divider\":false,\"enable_popular_card\":false,\"enable_ambient\":false,\"ui_quality_upgrade\":false,\"update_card_padding\":false,\"show_schema_toast\":false,\"report_search_card_height\":false,\"enable_image_preload\":false},\"search_label\":\"discuss\",\"search_container_config\":{\"place_holder\":\"搜索讨论\",\"tab_type\":\"discuss\",\"tab_name\":\"讨论\",\"tab_ui_config\":{}},\"feed_type\":27,\"register_module_configs\":[{\"module_type\":\"PerformanceEvent\",\"module_id\":\"\",\"module_config\":{}},{\"module_type\":\"feed_view\",\"module_id\":\"discuss\"},{\"module_type\":\"ViewLayoutModule\",\"module_id\":\"\",\"module_config\":{\"background_color\":{\"light\":\"#FFF8F8F8\",\"dark\":\"#FF0E0F1A\"}}},{\"module_type\":\"auto_play\",\"module_id\":\"general\"},{\"module_type\":\"status_view\",\"module_id\":\"general\",\"module_config\":{\"should_clear_data\":\"true\",\"empty_title\":\"暂无相关讨论\",\"empty_desc\":\"试试换个搜索词\"}},{\"module_type\":\"dataFetchModule\",\"module_id\":\"\"},{\"module_type\":\"network\",\"module_id\":\"\",\"module_config\":{\"path\":\"/aweme/v2/search/discuss/\",\"stream_path\":\"/aweme/v2/search/discuss/stream/\",\"request_type\":\"common\"}},{\"module_type\":\"dataHandleModule\",\"module_id\":\"general\"},{\"module_type\":\"SearchOptimizeModule\",\"module_id\":\"\"},{\"module_type\":\"RequestParamsModule\",\"module_id\":\"default\",\"module_config\":{\"refresh_count\":10}},{\"module_type\":\"ambient\",\"module_id\":\"\"},{\"module_type\":\"dataRepo\",\"module_id\":\"\"},{\"module_type\":\"AppbarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"TopBarLayoutModule\",\"module_id\":\"\"},{\"module_type\":\"gold_task\",\"module_id\":\"\"},{\"module_type\":\"SearchFeelGood\",\"module_id\":\"\"},{\"module_type\":\"HandleGlobalDoodle\",\"module_id\":\"\"},{\"module_type\":\"SearchMobEvent\",\"module_id\":\"\"},{\"module_type\":\"SearchLoginViewModule\",\"module_id\":\"\"},{\"module_type\":\"PreBindModule\",\"module_id\":\"\"},{\"module_type\":\"SearchBackGeneralModule\",\"module_id\":\"\"},{\"module_type\":\"DynamicDocumentConfig\",\"module_id\":\"\"},{\"module_type\":\"DiscussPanel\",\"module_id\":\"discuss\"},{\"module_type\":\"PullRefreshModule\",\"module_id\":\"\"},{\"module_type\":\"searchResultParamModule\",\"module_id\":\"\"},{\"module_type\":\"DeleteItemModule\",\"module_id\":\"discuss\"},{\"module_type\":\"DiscussFilterModule\",\"module_id\":\"discuss\"},{\"module_type\":\"DiscussDynamicInsertModule\",\"module_id\":\"discuss\"}]}]\n    ", C0ZHR[].class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchComponentApi.LIZ("https://ecom5-normal-lf.ecombdapi.com", AFLambdaS413S0000000_53.get$arr$(250), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (ISearchSmartService) ServiceManagerExt.getOrNull(ISearchSmartService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "top_one_tips_prefix_divider", 31744, " ");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AndroidSchedulers.from(C1179530ggu.LIZ.getLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "general_search_fg_toast", 31744, "感谢反馈，我们将继续优化");
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("home_page_life_video_detail_tab_list_bugfix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("remove_long_press_right_arrow", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (Interpolator) AntiAddictionInterpolatorKt.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (Interpolator) AntiAddictionInterpolatorKt.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (Interpolator) AntiAddictionInterpolatorKt.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIJJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIJJLI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("vision_search_longpress_video_preview_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABIMASRViewMemoryOptSetting.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABIMASRViewMemoryOptSetting.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABIMASRViewMemoryOptSetting.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABIMASRViewMemoryOptSetting.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_asr_view_memory_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABIMASRViewMemoryOptSetting.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ScreenUtil.INSTANCE.getScreenHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AccountService.LIZLLL().userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        IPerfService iPerfServiceLIZ = PerfServiceImpl.LIZ();
        if (iPerfServiceLIZ != null) {
            return iPerfServiceLIZ.getBootInfo();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1167200gN1) GsonProtectorUtils.fromJson(GsonUtil.getGson(), HubbleSideBarHistoryConfSettings.LIZ, C1167200gN1.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(LargeFontModeService.LIZ().isLargeFontMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("scan_commodity_activity_pad_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("scan_check_login", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("DouyinNumberABC", new InterfaceC1190830gz8() { // from class: X.0gz5
            public final ConcurrentHashMap<String, C1190810gz6> LIZ = new ConcurrentHashMap<>();

            /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
            @Override // X.InterfaceC1190830gz8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.graphics.Typeface LIZ(int r7, android.content.Context r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    r3 = 401(0x191, float:5.62E-43)
                    r2 = 0
                    r0 = 1
                    if (r0 > r7) goto L39
                    if (r7 >= r3) goto L39
                    r0 = 1
                Le:
                    if (r0 != 0) goto L36
                    r1 = 501(0x1f5, float:7.02E-43)
                    if (r3 > r7) goto L34
                    if (r7 >= r1) goto L34
                    r0 = 1
                L17:
                    if (r0 == 0) goto L28
                    java.lang.String r5 = "fonts/douyin_number_abc_bold.otf"
                L1b:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gz6> r0 = r6.LIZ
                    java.lang.Object r0 = r0.get(r5)
                    X.0gz6 r0 = (X.C1190810gz6) r0
                    if (r0 == 0) goto L3b
                    android.graphics.Typeface r2 = r0.LIZ
                    return r2
                L28:
                    if (r1 > r7) goto L2f
                    r0 = 1001(0x3e9, float:1.403E-42)
                    if (r7 >= r0) goto L2f
                    r2 = 1
                L2f:
                    if (r2 == 0) goto L36
                    java.lang.String r5 = "fonts/douyin_number_abc_extra_bold.otf"
                    goto L1b
                L34:
                    r0 = 0
                    goto L17
                L36:
                    java.lang.String r5 = "fonts/douyin_number_abc_medium.otf"
                    goto L1b
                L39:
                    r0 = 0
                    goto Le
                L3b:
                    android.content.res.AssetManager r0 = r8.getAssets()     // Catch: java.lang.Throwable -> L44
                    android.graphics.Typeface r2 = android.graphics.Typeface.createFromAsset(r0, r5)     // Catch: java.lang.Throwable -> L44
                    goto L51
                L44:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.com2.sd.ma.uti.fon.dyn39"
                    java.lang.String r2 = "gfonsy"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    r2 = 0
                L51:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0gz6> r1 = r6.LIZ
                    X.0gz6 r0 = new X.0gz6
                    r0.<init>(r2)
                    r1.put(r5, r0)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1190800gz5.LIZ(int, android.content.Context):android.graphics.Typeface");
            }
        });
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (GeneralSearchLoadmoreReRankExperiment.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C1200820hFF(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_history_get_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_info_view_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (SearchKeyboardBackStrategyExp.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("after_feed_params_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("fix_scroll_to_top_header_ambient_not_show", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_check_refresh_tab", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_filter_extra_search_fixed", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_inter_prefetch_timing_feed", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_inter_prefetch_timing_passive_search", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_keyboard_size_change_adapt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_params_update_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_params_update_fix_switch_tab", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_topword_hotzone_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("v_search_result_page_behavior_bugfix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(JatoSearchAIExperimentConfig.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ISearchBusinessService.LIZ.getClass();
        return C877210YMq.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ec_search_adapter_enble_destroy", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ec_search_enable_landing_schema_tab", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchComponentApi.LIZ("https://ecom5-normal-lf.ecombdapi.com", AFLambdaS413S0000000_53.get$arr$(324), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return SearchComponentApi.LIZ("https://ecom.ecombdapi.com", AFLambdaS384S0000000_26.get$arr$(92), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("filter_gradient_bg_optimize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AccountService.LIZLLL().userService().getCurUserId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = com.ss.android.ugc.aweme.search.component.ui.api.SearchApi.LIZ;
        return SearchComponentApi.LIZ("https://tsearch.amemv.com", null, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(C1211300hW9.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(C1211300hW9.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "search_bar_default_word", 31744, "搜索");
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        HandlerC1217720hgV handlerC1217720hgV = new HandlerC1217720hgV();
        QmiHandler.setName2(handlerC1217720hgV, "SearchBarViewHolder$Companion$handler$2_invoke");
        return handlerC1217720hgV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return new C20524115Cq(R.drawable.__res_0x7f08245e, R.drawable.__res_0x7f082460, false, false, 28);
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ISearchService.LIZ.getClass();
        return ISearchService.Companion.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        AbstractSearchRequest.Companion.getClass();
        return Float.valueOf(AbstractSearchRequest.DEVICE_SCORE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(!SearchIterationCodeSettings.LIZIZ("report_search_session_end_mob_event"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_search_accessibility_state_listener", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(BtmSDK.INSTANCE.getService().useV2Api());
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return GsonHolder.LIZIZ().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "vision_comm_tab_text", 31744, "商品");
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "vision_general_tab_text", 31744, "综合");
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return LayoutInflater.from(SearchTool.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "search_debug_host_replace", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("photo_search_alog_config", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$881(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("photo_search_dialog_interceptor_enable", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$883(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_ecom_image_search_dynamic_url", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return ABManager.getInstance().getStringValue(true, "search_predownload_type", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_hide_url_privacy", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$942(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        EcommerceService.LIZ.getClass();
        return C895310Yxa.LIZ().LJLJI("scan_goods_tab");
    }

    public static /* bridge */ /* synthetic */ Object invoke$943(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AvOutsideServiceImpl.LIZ().abTestService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$950(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return AccountService.LIZLLL().userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_history_equals_logic_optimize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$965(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (AudioManager) ContextCompat.getSystemService(AppContextManager.INSTANCE.getApplicationContext(), AudioManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$968(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (AudioManager) ContextCompat.getSystemService(AppContextManager.INSTANCE.getApplicationContext(), AudioManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$975(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ecom_search_filter_optimize_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_hots_spot_param_fix", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$981(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("photo_search_screen_height_pad_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$982(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("photo_search_shop_tab_rebuild_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_feelgood_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_input_magnifier_show", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1004(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_reset_last_activity_anim_style_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1005(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_swipe_activity_stack_bugfix_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1007(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_intent_param_crash_fix", 31744, 1);
        Lazy lazy = SearchIntentParamCrashFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1008(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        if (((Boolean) SearchIntentParamCrashFix.LIZ.getValue()).booleanValue()) {
            return new ConcurrentHashMap();
        }
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecommerce_search_bar_ui_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1011(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new SearchPublishTime[]{SearchPublishTime.LIMIT_NO, SearchPublishTime.LIMIT_ONE, SearchPublishTime.LIMIT_SEVEN, SearchPublishTime.LIMIT_HALF_YEAR});
    }

    public static /* bridge */ /* synthetic */ Object invoke$1014(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_2_pre_bind_check", 31744, 0);
        Lazy lazy = ViewHolderPreBindDoubleCheckExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1016(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1190950gzK) SettingsManager.getInstance().getValueSafely("guest_profile_default_cover_setting", C1190950gzK.class, VisitorProfileDefaultCoverSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_item_params_surplus_weak_map_delete", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchJumpUpdateKeywordConfig.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("search_jump_update_keyword_config", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_jump_update_keyword_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = SearchLogIdListenInterceptorConfig.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("search_log_id_listen_interceptor_config", Map.class, map);
        if (map2 == null) {
            Map<String, String> map3 = SearchLogIdListenInterceptorConfig.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_middle_support_multi_tabs", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_middle_support_multi_tabs_history_sync", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_bullet_preload", 31744, false);
        Lazy lazy = SearchPreloadBulletCoreExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchPreloadAndroidViewConfigList searchPreloadAndroidViewConfigList = SearchPreloadLynxAndroidViewSetting.LIZ;
        SearchPreloadAndroidViewConfigList searchPreloadAndroidViewConfigList2 = (SearchPreloadAndroidViewConfigList) aBManager.getValueSafely(true, "search_preload_lynx_android_view_config", 31744, SearchPreloadAndroidViewConfigList.class, searchPreloadAndroidViewConfigList);
        if (searchPreloadAndroidViewConfigList2 == null) {
            SearchPreloadAndroidViewConfigList searchPreloadAndroidViewConfigList3 = SearchPreloadLynxAndroidViewSetting.LIZ;
            return searchPreloadAndroidViewConfigList;
        }
        return searchPreloadAndroidViewConfigList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_webx_preinit", 31744, false);
        Lazy lazy = SearchPreloadWebXExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_present_container_header_view_type", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_record_tab_created_status_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_render_complete_track_enable", 31744, 1);
        Lazy lazy = SearchRenderCompleteTrackAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_result_activity_limit", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_result_param_manager_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("search_screenshot_bubble_switch", 1);
        SearchScreenshotBubbleMobSettings.INSTANCE.getClass();
        if (intValue != SearchScreenshotBubbleMobSettings.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_tab_selected_listener_memory_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_target_15_compat", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_target_tab_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
        return (SearchUiQualityGsExperiment.Config) aBManager.getValueSafely(true, "search_ui_quality_upgrade_gs", 31744, SearchUiQualityGsExperiment.Config.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_cachalot_vh_preload_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("switch_ambient_support_revert_color", 1);
        Lazy lazy = SwitchAmbientSupportRevertColor.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "switch_tab_search_second_predict_enable", 31744, 0);
        Lazy lazy = SwitchTabSearchSecondPredictEnableExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchPoiLooseCompareParamsListSettings.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_poi_loose_compare_params_list_settings", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchPoiLooseCompareParamsListSettings.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_poi_params_compare_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_press_diff_ack_miss_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_switch_tab_press_predict_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Object value = SearchDebugHostReplace.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchApi.RealApi) SearchApi.LIZJ((String) value).create(SearchApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String str = SearchApi.LIZ;
        return (SearchFeelGoodApi) SearchComponentApi.LIZ("https://api.feelgood.cn", null, true).create(SearchFeelGoodApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_search_tab_filter_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1174300gYT c1174300gYT = EcSearchResultCostOptV2.LIZ;
        C1174300gYT c1174300gYT2 = (C1174300gYT) aBManager.getValueSafely(true, "ec_search_result_cost_opt_v2", 31744, C1174300gYT.class, c1174300gYT);
        if (c1174300gYT2 == null) {
            C1174300gYT c1174300gYT3 = EcSearchResultCostOptV2.LIZ;
            return c1174300gYT;
        }
        return c1174300gYT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchComponentApi searchComponentApi = SearchComponentApi.LIZ;
        String str = SearchComponentApi.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-SEARCH_HOST>(...)");
        return SearchComponentApi.LIZ(str, AFLambdaS384S0000000_26.get$arr$(16), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(((C1185500gqX) ECSearchPreloadImageConfigSetting.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(((C1185500gqX) ECSearchPreloadImageConfigSetting.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_lynx_card_decode_stand_alone", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "ecom_photo_search_image_opt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_photo_search_use_ecom_image", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1185500gqX c1185500gqX = ECSearchPreloadImageConfigSetting.LIZ;
        C1185500gqX c1185500gqX2 = (C1185500gqX) settingsManager.getValueSafely("ec_search_preload_image_config", C1185500gqX.class, c1185500gqX);
        if (c1185500gqX2 != null) {
            return c1185500gqX2;
        }
        return c1185500gqX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1185420gqP c1185420gqP = ECSearchUseEcomImageConfigSetting.LIZ;
        C1185420gqP c1185420gqP2 = (C1185420gqP) settingsManager.getValueSafely("ec_search_use_ecom_image_config", C1185420gqP.class, c1185420gqP);
        if (c1185420gqP2 != null) {
            return c1185420gqP2;
        }
        return c1185420gqP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "legou_search_commodity_new_framework", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_target34", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_lynx_thread_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = MixPreloadConfigSettings.LIZ;
        TabPreloadConfig tabPreloadConfig = (TabPreloadConfig) aBManager.getValueSafely(true, "search_mix_lynx_preload_config", 31744, TabPreloadConfig.class, null);
        if (tabPreloadConfig == null) {
            Lazy lazy2 = MixPreloadConfigSettings.LIZ;
            return null;
        }
        return tabPreloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = PreloadConfigSettings.LIZ;
        PreloadConfig preloadConfig = (PreloadConfig) aBManager.getValueSafely(true, "search_lynx_preload_config", 31744, PreloadConfig.class, null);
        if (preloadConfig == null) {
            Lazy lazy2 = PreloadConfigSettings.LIZ;
            return null;
        }
        return preloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_mix_video_view_holder_content_optimize", 31744, 1);
        Lazy lazy = SearchMixVideoViewHolderContentOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_content_squeeze_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardContentSqueezeExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_first_child_fold_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardFirstChildFoldExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_remove_card_ban_animation_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardRemoveCardBanAnimationExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_second_fold_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardSecondFoldExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.larus.business.markdown.impl.common.utils.MarkdownLogger").newInstance();
            if (objNewInstance instanceof IMarkdownLogger) {
                return (IMarkdownLogger) objNewInstance;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_unfold_fix", 31744, 1);
        Lazy lazy = SearchTopOneCardUnfoldFixExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_card_web_card_expand_exp", 31744, 1);
        Lazy lazy = SearchTopOneCardWebCardExpandExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top_one_fold_btn_hide_abnormal_exp", 31744, 1);
        Lazy lazy = SearchTopOneFoldBtnHideAbnormalExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "new_general_smart_feature", 31744, 0);
        Lazy lazy = NewGeneralSmartFeatureOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "new_general_smart_post_feature", 31744, 0);
        Lazy lazy = NewGeneralSmartPostFeatureOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pre_search_id_list_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_har_battery_opt_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new NormalSearchHistoryManager[]{LifeTabSearchHistoryManager.INSTANCE, LifeMallSearchHistoryManager.INSTANCE, GoodsTabSearchHistoryManager.INSTANCE, NormalSearchHistoryManager.LJIIZILJ()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_net_request_priority_exp", 31744, 0);
        Lazy lazy = SearchNetPriorityExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1186210grg c1186210grg = SearchAdHAREnableExperiment.LIZ;
        C1186210grg c1186210grg2 = (C1186210grg) aBManager.getValueSafely(true, "search_ad_har_service_control", 31744, C1186210grg.class, c1186210grg);
        if (c1186210grg2 == null) {
            C1186210grg c1186210grg3 = SearchAdHAREnableExperiment.LIZ;
            return c1186210grg;
        }
        return c1186210grg2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ISearchSmartMobService.LIZ.getClass();
        DefaultSearchSmartMobService defaultImpl = ISearchSmartMobService.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
        return (ISearchSmartMobService) ServiceManagerExt.getOrDefault((KClass<DefaultSearchSmartMobService>) Reflection.getOrCreateKotlinClass(ISearchSmartMobService.class), defaultImpl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "poi_search_second_predict_enable", 31744, 0);
        Lazy lazy = PoiSearchSecondPredictEnableExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        TabHubbleSearchPredictConfig tabHubbleSearchPredictConfig = SearchHubbleResultPredictSettings.LIZ;
        TabHubbleSearchPredictConfig tabHubbleSearchPredictConfig2 = (TabHubbleSearchPredictConfig) aBManager.getValueSafely(true, "search_hubble_result_predict_configs", 31744, TabHubbleSearchPredictConfig.class, tabHubbleSearchPredictConfig);
        if (tabHubbleSearchPredictConfig2 == null) {
            TabHubbleSearchPredictConfig tabHubbleSearchPredictConfig3 = SearchHubbleResultPredictSettings.LIZ;
            return tabHubbleSearchPredictConfig;
        }
        return tabHubbleSearchPredictConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1220800hlT[] c1220800hlTArr = PopularRecommendClickBlockList.LIZ;
        C1220800hlT[] c1220800hlTArr2 = (C1220800hlT[]) settingsManager.getValueSafely("recom_click_block_list", C1220800hlT[].class, c1220800hlTArr);
        if (c1220800hlTArr2 == null) {
            C1220800hlT[] c1220800hlTArr3 = PopularRecommendClickBlockList.LIZ;
            return c1220800hlTArr;
        }
        return c1220800hlTArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = SearchIntermediateContainerSettingsMain.LIZ;
        return (FeedModel) settingsManager.getValueSafely("dynamic_config_search_transfer_main", FeedModel.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Gson gson = GsonUtil.getGson();
        Lazy lazy = SearchTransferSetting.LIZ;
        return (C1189080gwJ) GsonProtectorUtils.fromJson(gson, "{\n    \"settings\": [\n      \"hotsearch_switchs\",\n      \"hot_tab_order\",\n      \"needReloadWithTheme\",\n      \"stc_suggest_word_disable_cache\"\n    ],\n    \"ab_params\": [\n      \"rn_search_transfer_preload_data\",\n      \"verify_search_worth\",\n      \"st_hide_suggest_word\",\n      \"is_aweme_clue_author\",\n      \"include_history_type_list\",\n      \"exclude_history_type_list\",\n      \"sale_billboard_group\",\n      \"hot_search_deep_spend\",\n      \"st_guess_search_number\",\n      \"search_transfer_new_history_type\",\n      \"search_transfer_has_commerce_tab\",\n      \"search_transfer_commerce_tab_order\",\n      \"ecom_center_show_search_suggest_word\",\n      \"product_detail_show_search_suggest_word\",\n      \"decrease_vertical_space\",\n      \"is_show_new_star_billboard\",\n      \"search_transfer_history_guess_search_type\",\n      \"new_history_gs_type\",\n      \"stc_history_word_count\",\n      \"is_hide_live_billboard\",\n      \"hotspot_flow_change_ab\",\n      \"search_transfer_size_and_spacing\",\n      \"search_transfer_size_and_spacing_single\",\n      \"new_gs_font_num_type\",\n      \"search_transfer_commodity_history_style_type\",\n      \"search_transfer_commodity_history_style_line_number\",\n      \"guess_search_location\",\n      \"is_gs_refresh_available\",\n      \"search_predownload_type\"\n    ]\n}", C1189080gwJ.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_ai_search_enable_recreate_page", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_search_tab_guide_");
        sb.append((String) TabGuideHelper.LIZIZ.getValue());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_tab_guide_");
        sb.append((String) TabGuideHelper.LIZIZ.getValue());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_ai_search_enable_activity_recycle_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (((Number) ExperienceUpgradeToImage.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "experience_upgrade_to_image", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "request_refactor_enter_method_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_loadmore_event_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_recyclerview_anim", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_recyclerview_anim", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        HintConfig hintConfig = ScrollPageTextConfig.LIZ;
        HintConfig hintConfig2 = (HintConfig) settingsManager.getValueSafely("scroll_page_hint_config", HintConfig.class, hintConfig);
        if (hintConfig2 == null) {
            HintConfig hintConfig3 = ScrollPageTextConfig.LIZ;
            return hintConfig;
        }
        return hintConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fix_appbar_layout_theme_crash", 31744, 0);
        Lazy lazy = FixAppbarLayoutThemeCrash.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_appbar_layout_report_crash", 31744, 1);
        Lazy lazy = SearchAppbarLayoutReportCrash.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(((Number) PreSearchIdListCountEpt.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "load_more_check_refresh", 31744, 1);
        Lazy lazy = LoadMoreCheckRefresh.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "搜索网络状态修复", 31744, 1);
        Lazy lazy = NetworkStatusFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchKeyDiffBlockKeySettings.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_key_diff_block_key_settings", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchKeyDiffBlockKeySettings.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        int i;
        SearchParamsProvider_ImageShrink searchParamsProvider_ImageShrink = SearchParamsProvider_ImageShrink.LIZIZ;
        int[] iArr = (int[]) SearchParamsProvider_ImageShrink.LIZJ.getValue();
        if (iArr.length < 2) {
            i = -1;
        } else {
            i = iArr[0];
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_add_realtime_user_actions", 31744, 0);
        Lazy lazy = SearchAddRealtimeUserActionsExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "awe_search_dynamic_tab_combine_request", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        DynamicTabDelayIdleExp.Config config = (DynamicTabDelayIdleExp.Config) ABManager.getInstance().getValueSafely(true, "search_dynamic_tab_delay_idle", 31744, DynamicTabDelayIdleExp.Config.class, DynamicTabDelayIdleExp.LIZ);
        if (config == null) {
            return new DynamicTabDelayIdleExp.Config();
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "top_one_expand_btn_click_ab", 31744, 1);
        Lazy lazy = TopOneCardExpandBtnAb.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "top_one_module_decoration_remove_flag", 31744, 0);
        Lazy lazy = TopOneDecorationRemoveFlag.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "top_one_expand_layout_repeat_clear_data", 31744, 1);
        Lazy lazy = TopOneExpandRepeatClearDataAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "top_one_module_lazy_init", 31744, 0);
        Lazy lazy = TopOneInitOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1186130grY c1186130grY = AiTabStyleConfig.LIZ;
        C1186130grY c1186130grY2 = (C1186130grY) settingsManager.getValueSafely("ai_tab_style_config", C1186130grY.class, c1186130grY);
        if (c1186130grY2 == null) {
            C1186130grY c1186130grY3 = AiTabStyleConfig.LIZ;
            return c1186130grY;
        }
        return c1186130grY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_bugfix_re_post_create_error_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_pin_top_adapt_pad_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_search_get_mall_fragment_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean booleanValue = true;
        if (!C1IIL.LJ()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "layout_inflate_lock2", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "clear_preload_view_on_unbind", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        int i = 0;
        if (ABManager.getInstance().getIntValue(true, "live_lock_opt_asset", 31744, 0) == 1) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("key_lock_opt_asset", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        int i = 0;
        if (ABManager.getInstance().getIntValue(true, "search_lock_opt_asset", 31744, 0) == 1) {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dpp_panel_open_velocity_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_c2feed_enable_chapter", 31744, 0);
        Lazy lazy = DetailPagePanelC2FeedChapterExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (!DetailPagePanelC2FeedFixedPanelAB.LIZ() && ((Number) DetailPagePanelC2FeedEnableFollowAB.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$287(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB.LIZ()
            if (r0 == 0) goto L1a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedEnableFollowAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$287(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (DetailPagePanelC2FeedEnableFollowAB.LIZ() && ((Number) DetailPagePanelC2FeedEnableFollowAB.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_c2feed_follow_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ListenFeedApi.LIZ.getClass();
        ListenFeedApi value = ListenFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dpp_c2feed_fixed_panel", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = DetailPagePanelC2FeedHeightConfigAB.LIZ;
        C801302xs c801302xs = (C801302xs) aBManager.getValueSafely(true, "dpp_c2feed_height", 31744, C801302xs.class, null);
        if (c801302xs == null) {
            Lazy lazy2 = DetailPagePanelC2FeedHeightConfigAB.LIZ;
            return null;
        }
        return c801302xs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf((int) (ABManager.getInstance().getDoubleValue(true, "dpp_panel_dismiss_velocity_duration", 31744, 0.2d) * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "dpp_disable_entrance_info_when_expand", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = DetailPagePanelEnablePageAB.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "dpp_enable_pages", 31744, strArr);
        if (strArr2 != null && strArr2.length != 0) {
            return strArr2;
        }
        String[] strArr3 = DetailPagePanelEnablePageAB.LIZ;
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_related_jingxuan_anchor_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (((Number) DetailPagePanelJingXuanAnchorExp.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_related_jingxuan_tag_enable", 31744, 0);
        Lazy lazy = DetailPagePanelJingXuanTagExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "detail_page_panel_long_title_judge_optimize", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf((int) (ABManager.getInstance().getDoubleValue(true, "dpp_panel_open_velocity_duration", 31744, 0.3d) * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (ListenFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ListenFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dpp_right_swipe_quit", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C779710UbW c779710UbW = DetailPagePanelTitleConfig.LIZ;
        C779710UbW c779710UbW2 = (C779710UbW) aBManager.getValueSafely(true, "detail_page_panel_title_config", 31744, C779710UbW.class, c779710UbW);
        if (c779710UbW2 != null) {
            return c779710UbW2;
        }
        return c779710UbW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        DppAIPanelExp.Config config2 = (DppAIPanelExp.Config) aBManager.getValueSafely(true, "dpp_ai_tabs_config", 31744, DppAIPanelExp.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dpp_enlarge_author_area", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "dpp_enlarge_desc_area", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        DppPrefExp.Config config = DppPrefExp.LIZ;
        DppPrefExp.Config config2 = (DppPrefExp.Config) aBManager.getValueSafely(true, "dpp_pref_optimize_config", 31744, DppPrefExp.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C962120b2F c962120b2F = SCFpsDropFrameSettings.LIZ;
        C962120b2F c962120b2F2 = (C962120b2F) settingsManager.getValueSafely("sc_fps_drop_frame_settings", C962120b2F.class, c962120b2F);
        if (c962120b2F2 == null) {
            C962120b2F c962120b2F3 = SCFpsDropFrameSettings.LIZ;
            return c962120b2F;
        }
        return c962120b2F2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "single_column_related_preload_toast_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2rec_cover_shrink_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_preload_cover_image_enable", 31744, 0);
        Lazy lazy = DPPC2FeedCoverExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dpp_cover_prerender", 31744, 0);
        Lazy lazy = DPPC2FeedCoverPreRenderExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dpp_cover_preload_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ddp_c2_cover_shrink_opt", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "lpp_jx_diff_config_enable", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf((0.02f - ((Number) C2PreviewHorizontalScrollHelper.LIZJ.getValue()).floatValue()) / (0.17f - C2PreviewHorizontalScrollHelper.LIZJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LIZJ().LIZIZ(), Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$326(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            X.0i1i r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp.LIZJ()
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$326(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$327(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            X.0i1i r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp.LIZJ()
            java.lang.Integer r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$327(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$328(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            X.0i1i r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp.LIZJ()
            java.lang.Integer r0 = r0.LJIIJJI()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$328(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$329(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            X.0i1i r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp.LIZJ()
            java.lang.Integer r0 = r0.LJIIL()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$329(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        float f;
        if (C2PreviewAnimOpt.LIZ()) {
            f = -0.04f;
        } else {
            f = -0.01f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        int iIntValue;
        Integer numLJIILL = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIILL();
        if (numLJIILL != null) {
            iIntValue = numLJIILL.intValue();
        } else {
            iIntValue = 44;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIILLIIL(), Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$336(kotlin.jvm.internal.AFLambdaS324S0000000_26 r1) {
        /*
            X.0i1i r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp.LIZJ()
            java.lang.Integer r0 = r0.LJIL()
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L16:
            r1 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$336(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        float f;
        if (C2PreviewAnimOpt.LIZ()) {
            f = 0.37f;
        } else {
            f = 0.18f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        C1230870i1i c1230870i1i = (C1230870i1i) ABManager.getInstance().getValueSafely(true, "video_mask_layer_config", 31744, C1230870i1i.class, VideoMaskLayerConfigExp.LIZ);
        if (c1230870i1i == null) {
            return new C1230870i1i();
        }
        return c1230870i1i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1230870i1i c1230870i1i = VideoMaskLayerConfigExp.LIZ;
        C1230870i1i c1230870i1i2 = (C1230870i1i) aBManager.getValueSafely(true, "video_mask_layer_config", 31744, C1230870i1i.class, c1230870i1i);
        if (c1230870i1i2 == null) {
            C1230870i1i c1230870i1i3 = VideoMaskLayerConfigExp.LIZ;
            return c1230870i1i;
        }
        return c1230870i1i2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            return (C2207261BKf) Nita.INSTANCE.getNitaView("SearchLongBarNitaView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.top37.TopSearchSuperellipseBarView$nitaView$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            return (C2207261BKf) Nita.INSTANCE.getNitaView("SearchLongBarNitaView");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.v.SuperellipseAlienationSearchBarView$nitaView$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_screen_shot_panel_show_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "screenshot_panel_highlight_search_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1213920haN c1213920haN = ScreenshotPanelConfig.LIZ;
        C1213920haN c1213920haN2 = (C1213920haN) aBManager.getValueSafely(true, "screenshot_panel_config", 31744, C1213920haN.class, c1213920haN);
        if (c1213920haN2 != null) {
            return c1213920haN2;
        }
        return c1213920haN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        float f;
        if (C2PreviewAnimOpt.LIZ()) {
            f = 0.01f;
        } else {
            f = 0.09f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "screenshot_panel_position_left", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "screenshot_panel_with_thumbnail", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "v_search_text_config_album_detail", 31744, VSearchTextConfigAlbumDetail.LIZIZ);
        if (strArr != null) {
            return VisualSearchTextStrategyConfigPool.LIZ(strArr);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "v_search_text_config_long_press_album", 31744, VSearchTextConfigLongPressAlbum.LIZIZ);
        if (strArr != null) {
            return VisualSearchTextStrategyConfigPool.LIZ(strArr);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "v_search_text_config_long_press_video", 31744, VSearchTextConfigLongPressVideo.LIZIZ);
        if (strArr != null) {
            return VisualSearchTextStrategyConfigPool.LIZ(strArr);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "v_search_text_config_pinch_mode", 31744, VSearchTextConfigPinchMode.LIZIZ);
        if (strArr != null) {
            return VisualSearchTextStrategyConfigPool.LIZ(strArr);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "v_search_text_config_screen_shoot", 31744, VSearchTextConfigScreenShoot.LIZIZ);
        if (strArr != null) {
            return VisualSearchTextStrategyConfigPool.LIZ(strArr);
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_album_longpress_snapshot_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        float f;
        if (C2PreviewAnimOpt.LIZ()) {
            f = 1.0f;
        } else {
            f = 0.81f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_album_longpress_snapshot_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_longpress_video_memory_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1214040haZ c1214040haZ = VisionSearchLongPressTextStrategyForCommon.LIZ;
        C1214040haZ c1214040haZ2 = (C1214040haZ) aBManager.getValueSafely(true, "vision_search_long_press_text_strategy", 31744, C1214040haZ.class, c1214040haZ);
        if (c1214040haZ2 == null) {
            C1214040haZ c1214040haZ3 = VisionSearchLongPressTextStrategyForCommon.LIZ;
            return c1214040haZ;
        }
        return c1214040haZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1214040haZ c1214040haZ = VisionSearchLongPressTextStrategyForScreenshot.LIZ;
        C1214040haZ c1214040haZ2 = (C1214040haZ) aBManager.getValueSafely(true, "vision_search_screenshot_text_strategy", 31744, C1214040haZ.class, c1214040haZ);
        if (c1214040haZ2 == null) {
            C1214040haZ c1214040haZ3 = VisionSearchLongPressTextStrategyForScreenshot.LIZ;
            return c1214040haZ;
        }
        return c1214040haZ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = VisionSearchVideoLongpressBlockList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "vision_search_video_longpress_block_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VisionSearchVideoLongpressBlockList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "vision_search_video_longpress_request_tag", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "vision_search_video_longpress_request_tag", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "visual_long_press_entrance_use_hard_ad_option", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, Object> map = VisualSearchTextStrategyConfigPool.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("visual_search_text_strategy_config_pool", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        List list;
        SettingsManager settingsManager = SettingsManager.getInstance();
        List<TabFeedModel> list2 = SearchTabLifeMallSettings.LIZ;
        Object[] objArr = (Object[]) settingsManager.getValueSafely("search_life_mall_tab_config", TabFeedModel[].class, null);
        if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
            return list;
        }
        List<TabFeedModel> list3 = SearchTabLifeMallSettings.LIZ;
        return SearchTabLifeMallSettings.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_activity_info_monitor", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_app_dual_lines_history_cnt", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_feed_router_use_v2", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_guess_tab_dbclick", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "middle_page_c2_feed_history_cnt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_slides_detail_guide_max_cnt", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "middle_page_card_background_color", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_baidu_keyboard_cover_input_ui", 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chapter_open_abstract_panel_anchor_video_item", 31744, 0);
        Lazy lazy = VideoChapterOpenPanelAnchoringVideoItemExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (ListenAwemeCommonExtKt.LIZJ() > FontMode.StandardFont100.getFontScale()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (CollectFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CollectFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (CollectUnFinishFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CollectUnFinishFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        CollectFeedApi.LIZ.getClass();
        CollectFeedApi value = CollectFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        CollectUnFinishFeedApi.LIZ.getClass();
        CollectUnFinishFeedApi value = CollectUnFinishFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ListenListFeedApi.LIZ.getClass();
        ListenListFeedApi value = ListenListFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi.LIZ.getClass();
        com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi value = ListenFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi.LIZ.getClass();
        com.ss.android.ugc.aweme.listen.datasource.ListenFeedApi value = ListenFeedApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (ListenListFeedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ListenListFeedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_feed_support_compilation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (CastInnerSearchOpenApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://tsearch.amemv.com").build().create(CastInnerSearchOpenApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (RVSearchOpenApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://tsearch.amemv.com").build().create(RVSearchOpenApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_part_show_alpha_anim_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        long j;
        AbstractSearchRequest.Companion.getClass();
        float f = AbstractSearchRequest.DEVICE_SCORE;
        if (f > 0.0f && f < 8.0f) {
            j = 2500;
        } else {
            j = 1500;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (CastInnerFeedApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CastInnerFeedApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = ScanDispatchSettings.LIZ;
        return (C1224500hrR) settingsManager.getValueSafely("scan_dispatch_settings", C1224500hrR.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_commodity_scan_update", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_allow_run_async_parallel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1218920hiR c1218920hiR = SearchBulletSurlConf.LIZ;
        C1218920hiR c1218920hiR2 = (C1218920hiR) aBManager.getValueSafely(true, "search_bullet_surl_conf", 31744, C1218920hiR.class, c1218920hiR);
        if (c1218920hiR2 == null) {
            C1218920hiR c1218920hiR3 = SearchBulletSurlConf.LIZ;
            return c1218920hiR;
        }
        return c1218920hiR2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_hubble_super_agent_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_part_show_result_click_opt_enable", 31744, 1);
        Lazy lazy = SearchPartShowResultClickOptEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (AiEntranceButtonConfigExp.Config) ABManager.getInstance().getValueSafely(true, "ai_entrance_button_config", 31744, AiEntranceButtonConfigExp.Config.class, AiEntranceButtonConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_sug_entrance_support_keyboard", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (((Number) AvoidUserChapter.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "avoid_user_chapter", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        CommentSearchTopHotExpandExp commentSearchTopHotExpandExp = CommentSearchTopHotExpandExp.INSTANCE;
        return (CommentSearchTopHotExpandExp.ExpandConfig) aBManager.getValueSafely(true, "comment_search_top_hot_expand", 31744, CommentSearchTopHotExpandExp.ExpandConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_more_history_page", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "history_default_display_num", 31744, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1217780hgb c1217780hgb = DetailSearchBarAndBoxFixExp.LIZ;
        C1217780hgb c1217780hgb2 = (C1217780hgb) aBManager.getValueSafely(true, "detail_search_bar_and_box_fix", 31744, C1217780hgb.class, c1217780hgb);
        if (c1217780hgb2 != null) {
            return c1217780hgb2;
        }
        return c1217780hgb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_search_address_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_tab_filter_real_time_update_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (((Number) EnableSearchAiLeftTab.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ai_head_tab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "ai_abstract_scroll_ui", 31744, 0);
        Lazy lazy = GeneralAbstractUpgrade.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_loadmore_rerank", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "ad_view_preload_monitor_sample", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_refresh_rerank", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        GeneralSearchRefreshReRankExperiment.INSTANCE.getClass();
        if (((Number) GeneralSearchRefreshReRankExperiment.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = GroupBuySearchInboxWordCacheExp.LIZ;
        return (C1189590gx8) aBManager.getValueSafely(true, "group_buy_search_inbox_word_cache", 31744, C1189590gx8.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_middle_recommend_search_switch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_search_bar_guess_use_sse", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_ai_fold_style", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_aigc_keyboard_input_modify_enabled", 31744, false);
        Lazy lazy = SearchAiInputHotZoneExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_attach_bottom_opt_exp", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_ai_pad_style", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_search_ai_entrance", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_skip_first_load_toast_opt_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (List) ABManager.getInstance().getValueSafely(true, "middle_page_keyboard_show_black_list", 31744, List.class, SearchAutoKeyboardBlackListExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "middle_page_keyboard_show_strategy", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig2 = (SearchBackGestureOptimizeConfig) aBManager.getValueSafely(true, "search_back_gesture_optimize", 31744, SearchBackGestureOptimizeConfig.class, searchBackGestureOptimizeConfig);
        if (searchBackGestureOptimizeConfig2 == null) {
            SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig3 = SearchBackGestureOptimize.LIZ;
            return searchBackGestureOptimizeConfig;
        }
        return searchBackGestureOptimizeConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_back_new_to_general", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchBarStyleExperiment.LIZ;
        return (Map) aBManager.getValueSafely(true, "inpage_search_bar_style_config", 31744, Map.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_cachalot_type_adapter", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_coin_task_tooltip_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1184760gpL c1184760gpL = SearchColdLaunchOptExperiment.LIZ;
        C1184760gpL c1184760gpL2 = (C1184760gpL) aBManager.getValueSafely(true, "search_cold_launch_opt", 31744, C1184760gpL.class, c1184760gpL);
        if (c1184760gpL2 == null) {
            C1184760gpL c1184760gpL3 = SearchColdLaunchOptExperiment.LIZ;
            return c1184760gpL;
        }
        return c1184760gpL2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_slides_detail_guide_show_duration", 31744, 6) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_rs_history_query_cnt", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_commodity_gs_image_preload", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feed_bar_change_word_polling", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_bar_history_query_cnt", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchFeedMiddlePagePoiToastOptimizationInfoExp.PoiToastExpConfig poiToastExpConfig = SearchFeedMiddlePagePoiToastOptimizationInfoExp.LIZ;
        SearchFeedMiddlePagePoiToastOptimizationInfoExp.PoiToastExpConfig poiToastExpConfig2 = (SearchFeedMiddlePagePoiToastOptimizationInfoExp.PoiToastExpConfig) aBManager.getValueSafely(true, "search_feed_middle_page_poi_toast_optimization_info", 31744, SearchFeedMiddlePagePoiToastOptimizationInfoExp.PoiToastExpConfig.class, poiToastExpConfig);
        if (poiToastExpConfig2 == null) {
            SearchFeedMiddlePagePoiToastOptimizationInfoExp.INSTANCE.getClass();
            return poiToastExpConfig;
        }
        return poiToastExpConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfig = SearchGrouponSmartPredictConfigExp.LIZ;
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfig2 = (SearchGrouponSmartPredictConfig) aBManager.getValueSafely(true, "search_groupon_smart_predict_config", 31744, SearchGrouponSmartPredictConfig.class, searchGrouponSmartPredictConfig);
        if (searchGrouponSmartPredictConfig2 == null) {
            SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfig3 = SearchGrouponSmartPredictConfigExp.LIZ;
            return searchGrouponSmartPredictConfig;
        }
        return searchGrouponSmartPredictConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_gs_smart_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_hp_new_user_video_guide_card_disable", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchInputBarAiConfig.Config config = SearchInputBarAiConfig.LIZ;
        SearchInputBarAiConfig.Config config2 = (SearchInputBarAiConfig.Config) aBManager.getValueSafely(true, "search_input_bar_ai_config", 31744, SearchInputBarAiConfig.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_input_box_cursor_strategy", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (SearchIntermediateCommonOptimizeExperiment.LIZ().LIZIZ() && SearchIntermediateCommonOptimizeExperiment.LIZ().LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (SearchIntermediateCommonOptimizeExperiment.LIZ().LIZIZ() && !SearchIntermediateCommonOptimizeExperiment.LIZ().LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1168070gOQ c1168070gOQ = SearchIntermediateCommonOptimizeExperiment.LIZ;
        C1168070gOQ c1168070gOQ2 = (C1168070gOQ) aBManager.getValueSafely(true, "search_intermediate_common_optimize", 31744, C1168070gOQ.class, c1168070gOQ);
        if (c1168070gOQ2 == null) {
            C1168070gOQ c1168070gOQ3 = SearchIntermediateCommonOptimizeExperiment.LIZ;
            return c1168070gOQ;
        }
        return c1168070gOQ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_context_free_preload", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_feed_data_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_poi_context_free_preload", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_poi_update_data_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_intermediate_poi_use_annie_x", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "jx_fe_listen_entrance", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_jsb_json_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (List) ABManager.getInstance().getValueSafely(true, "search_keyboard_anim_speed_biz_scope", 31744, List.class, SearchKeyboardAnimSpeedBizScopeExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_keyboard_anim_speed", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "search_keyboard_anim_speed_scale", 31744, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$525(kotlin.jvm.internal.AFLambdaS324S0000000_26 r3) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardComponentExp.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "search_keyboard_auto_hide"
            r0 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r3.getBooleanValue(r2, r1, r0, r2)
            if (r0 == 0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L1a:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$525(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_keyboard_back_scope", 31744, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$527(kotlin.jvm.internal.AFLambdaS324S0000000_26 r3) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardComponentExp.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "search_keyboard_back_strategy"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r3.getIntValue(r2, r1, r0, r2)
            if (r0 == 0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L1a:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$527(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SearchKeyboardBackStrategyExp.LIZ() != 2 && SearchKeyboardBackStrategyExp.LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchTransEventWhiteListConfig.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("search_keyword_change_trans_event_white_list", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_keyboard_back_strategy", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_keyboard_component_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_keyboard_delay_show", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1164560gIl c1164560gIl = SearchKeyboardInlineAbilityExp.LIZ;
        C1164560gIl c1164560gIl2 = (C1164560gIl) aBManager.getValueSafely(true, "search_keyboard_inline_ability", 31744, C1164560gIl.class, c1164560gIl);
        if (c1164560gIl2 == null) {
            C1164560gIl c1164560gIl3 = SearchKeyboardInlineAbilityExp.LIZ;
            return c1164560gIl;
        }
        return c1164560gIl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(StringExtKt.isNotNullOrEmpty(SearchKeyboardInlineAbilityExp.LIZ().LIZLLL()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_keyboard_inline_show", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_keyboard_opt3", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_key_board_result_back_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchKeyboardStartupOptExperiment searchKeyboardStartupOptExperiment = SearchKeyboardStartupOptExperiment.INSTANCE;
        return (SearchKeyboardStartupOptExperiment.Config) aBManager.getValueSafely(true, "search_keyboard_startup_optimize", 31744, SearchKeyboardStartupOptExperiment.Config.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_launch_interval_mob_trigger", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_life_intermediate_decode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_life_intermediate_mob_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_life_large_font", 31744, 0);
        Lazy lazy = SearchLifeLargeFontExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_live_status_touch_prefetch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_search_font_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_mix_rs_click_interval_exp", 31744, 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_android_fromgroupid_modify", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_nonet_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pad_and_fold_tab_width", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_pad_and_fold_tab_width", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("fix_ambient_first_launch_flash", 1);
        Lazy lazy = AmbientFirstLaunchFixSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_pass_params_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_permission_perf_opt_new", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_poi_idapt_predict_cache_expire", 31744, 5L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_predict_enable", 31744, 0);
        Lazy lazy = SearchPredictEnableExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_predict_prefetch_frequency_experiment", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Map<String, Map<String, Map<String, Integer>>> map = SearchPredictRequestAckTimeoutExperiment.LIZ;
        Map map2 = (Map) aBManager.getValueSafely(true, "search_predict_request_ack_timeout_config", 31744, Map.class, map);
        if (map2 == null) {
            Map<String, Map<String, Map<String, Integer>>> map3 = SearchPredictRequestAckTimeoutExperiment.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_related_smart_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_result_activity_deep_link_return", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_result_activity_deep_link_return", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_sug_back_scope", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_header_remove_anim", 1);
        Lazy lazy = AmbientHeaderRemoveAnimOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = SearchSugBackStrategyExp.LIZ;
        boolean z = true;
        if (((Number) SearchSugBackStrategyExp.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_sug_back_strategy", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1176010gbE c1176010gbE = SearchTabHeaderConfigExp.LIZ;
        C1176010gbE c1176010gbE2 = (C1176010gbE) aBManager.getValueSafely(true, "search_tab_header_config", 31744, C1176010gbE.class, c1176010gbE);
        if (c1176010gbE2 == null) {
            C1176010gbE c1176010gbE3 = SearchTabHeaderConfigExp.LIZ;
            return c1176010gbE;
        }
        return c1176010gbE2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = SearchTabReorderBlackListExperiment.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "search_reorder_tab_black_list", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = SearchTabReorderBlackListExperiment.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_reorder_tab_position", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (List) ABManager.getInstance().getValueSafely(true, "search_transfer_feed_prefetch_config", 31744, ArrayList.class, SearchTransferFeedPrefetchConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_v1_nearby_word_penetrate_param_to_inter", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_cachalot_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_result_background_image_scale", 1);
        Lazy lazy = AmbientResultBackgroundImageScale.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_voice_hotspot_minify", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        if (!TopOneCardFoldOptStyle.LIZIZ() && !TopOneCardFoldOptStyle.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top1_fold_opt_style", 31744, 1);
        Lazy lazy = TopOneCardFoldOptStyle.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_top1_fold_opt_style", 31744, 1);
        Lazy lazy = TopOneCardFoldOptStyle.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vision_search_image_compression_default_rate", 31744, 95));
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_search_card_revision_related_words", 31744, 0);
        Lazy lazy = VideoSearchCardRevisionRelatedWords.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_search_card_revision_video", 31744, 0);
        Lazy lazy = VideoSearchCardRevisionVideo.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (Map) ABManager.getInstance().getValueSafely(true, "voice_search_click_appkey_config", 31744, Map.class, VoiceSearchClickAppkeyExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ai_search_bar_bottom_margin_top", -14));
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("ai_search_bar_end_gradient_enable", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("ai_search_bar_height_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_comment_rs_anim", 31744, 400L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1217360hfv c1217360hfv = SearchEntranceAnimSettings.LIZ;
        C1217360hfv c1217360hfv2 = (C1217360hfv) settingsManager.getValueSafely("awe_search_caption_strategy", C1217360hfv.class, c1217360hfv);
        if (c1217360hfv2 == null) {
            C1217360hfv c1217360hfv3 = SearchEntranceAnimSettings.LIZ;
            return c1217360hfv;
        }
        return c1217360hfv2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchIntermediateAnnieXBasicAbilityBlockList.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_intermediate_annie_x_basic_ability_block_list", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchIntermediateAnnieXBasicAbilityBlockList.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toMutableSet(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "chunk_loading_opt", 31744, 0);
        Lazy lazy = Chunk2LoadingOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchIterationCodeSettings.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_iteration_code_settings", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchIterationCodeSettings.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_keyboard_inline_enable", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        TabSearchCommonPredictConfig tabSearchCommonPredictConfig = SearchPoiPredictSettings.LIZ;
        TabSearchCommonPredictConfig tabSearchCommonPredictConfig2 = (TabSearchCommonPredictConfig) aBManager.getValueSafely(true, "search_poi_predict_configs", 31744, TabSearchCommonPredictConfig.class, tabSearchCommonPredictConfig);
        if (tabSearchCommonPredictConfig2 == null) {
            SearchPoiPredictSettings.INSTANCE.getClass();
            return tabSearchCommonPredictConfig;
        }
        return tabSearchCommonPredictConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1165530gKK c1165530gKK = SearchRecomFeedbackSettings.LIZ;
        C1165530gKK c1165530gKK2 = (C1165530gKK) settingsManager.getValueSafely("search_recom_feedback_settings", C1165530gKK.class, c1165530gKK);
        if (c1165530gKK2 == null) {
            C1165530gKK c1165530gKK3 = SearchRecomFeedbackSettings.LIZ;
            return c1165530gKK;
        }
        return c1165530gKK2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("v_search_album_pause_tag_destroy", true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_slides_detail_show_guide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_chunk_msg_opt", 31744, 0);
        Lazy lazy = Chunk2MsgHandleOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("video_notes_auto_open_panel_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2327651FxA[]{new AbstractC2327581Fx3() { // from class: X.1FwN
            @Override // X.AbstractC2327651FxA
            public final Collection LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("mark");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                Intrinsics.checkNotNullParameter(tag, "tag");
                return new MarkBackgroundSpan(null, null, Boolean.FALSE);
            }
        }, new ReferenceInlineTagHandler()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = AiClickOnFoldNeedBtnVisibleExp.LIZ;
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_click_on_fold_need_btn_visible", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_computing_optimize", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_deep_mode_change_toast_on_seven_Split", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_seven_split_adapt_cutout_mode", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_handler_msg_config", 31744, 0);
        Lazy lazy = Chunk2MsgOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = AiStopStreamOnDestroyExp.LIZ;
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ai_stop_stream_on_destroy", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_ai_text_animated_enable", 31744, true);
        Lazy lazy = AiTextCardAnimatedExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ai_time_manager", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ai_tab_new_framework_conversation_timeout_duration", 31744, 1800));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_AIGC_update_history_time_interval", 31744, 1800));
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1204020hKP c1204020hKP = SearchAiSchemaConfig.LIZ;
        C1204020hKP c1204020hKP2 = (C1204020hKP) aBManager.getValueSafely(true, "ai_search_schema_config", 31744, C1204020hKP.class, c1204020hKP);
        if (c1204020hKP2 == null) {
            C1204020hKP c1204020hKP3 = SearchAiSchemaConfig.LIZ;
            return c1204020hKP;
        }
        return c1204020hKP2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_after_miss_priority_enhance", 31744, 0);
        Lazy lazy = ChunkStreamAfterMissPriorityEnhanceExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        GsonBuilder gsonBuilderLIZ = GsonHolder.LIZ();
        gsonBuilderLIZ.registerTypeAdapterFactory(BusinessTypeAdapterFactoryDelegate.INSTANCE);
        gsonBuilderLIZ.registerTypeAdapter(Aweme.class, new AwemeTypeAdapter());
        return gsonBuilderLIZ.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ai_original_interact_optimize", 31744, 0);
        if (intValue != 1 && intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ai_original_interact_optimize", 31744, 0);
        if (intValue != 1 && intValue != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_network_task_schedule_refactor", 31744, 0);
        Lazy lazy = ChunkStreamNetworkTaskScheduleRefactorExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "ai_search_publish_custom_cover_enabled", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1211440hWN c1211440hWN = SearchAISceneVideoGenerationConfig.LIZ;
        C1211440hWN c1211440hWN2 = (C1211440hWN) aBManager.getValueSafely(true, "aigc_long_image_video_generation_config", 31744, C1211440hWN.class, c1211440hWN);
        if (c1211440hWN2 != null) {
            return c1211440hWN2;
        }
        return c1211440hWN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_priority_handler_flush_double_check", 31744, 0);
        Lazy lazy = ChunkStreamPriorityHandlerFlushDoubleCheckExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_mid_page_ug_guide_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_middle_guess_word_count", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        ArrayList<String> arrayList = ByteSyncConnectExperiment.LIZ;
        ArrayList arrayList2 = (ArrayList) aBManager.getValueSafely(true, "search_bytesync_connect_opt", 31744, ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = ECSearchMidPageEnableVoiceSearchAB.LIZ;
        return Boolean.valueOf(((Boolean) ECSearchMidPageEnableVoiceSearchAB.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_sequential_data_priority_lower", 31744, 0);
        Lazy lazy = ChunkStreamSequentialDataPriorityLowerExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ec_search_ab_bubble_guide", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1194450h4y c1194450h4y = ECSearchABConfigSetting.LIZ;
        C1194450h4y c1194450h4y2 = (C1194450h4y) settingsManager.getValueSafely("ec_search_ab_config", C1194450h4y.class, c1194450h4y);
        if (c1194450h4y2 != null) {
            return c1194450h4y2;
        }
        return c1194450h4y;
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ec_ambient_result_background_image_scale", 1);
        Lazy lazy = ECAmbientResultBackgroundImageScale.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_mid_page_enable_voice_search", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = ECSearchPreloadResourceSettings.LIZ;
        ECSearchPreloadResourceConfig[] eCSearchPreloadResourceConfigArr = (ECSearchPreloadResourceConfig[]) aBManager.getValueSafely(true, "ec_search_preload_resource", 31744, ECSearchPreloadResourceConfig[].class, null);
        if (eCSearchPreloadResourceConfigArr == null) {
            return null;
        }
        return eCSearchPreloadResourceConfigArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ecom_search_video_query_prefetch_exp", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_rv_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_mid_page_bff_v1", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_mid_page_bff_boost_no_saas", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_middle_newer_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SearchCardApi) SearchComponentApi.LIZ("https://ecom.snssdk.com", null, true).create(SearchCardApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "show_search_recommend_card_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (ECSearchFeelGoodApi) SearchComponentApi.LIZ("https://api.feelgood.cn", null, true).create(ECSearchFeelGoodApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C319900CZd c319900CZd = ECGsonParseOptStrategy.LIZJ;
        C319900CZd c319900CZd2 = (C319900CZd) aBManager.getValueSafely(true, "ec_search_gson_opt_config", 31744, C319900CZd.class, c319900CZd);
        if (c319900CZd2 == null) {
            ECGsonParseOptStrategy.LIZ.getClass();
            return c319900CZd;
        }
        return c319900CZd2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C2069707wy c2069707wy = ECSearchDoFrameOptStrategy.LIZJ;
        C2069707wy c2069707wy2 = (C2069707wy) aBManager.getValueSafely(true, "ec_search_doframe_config", 31744, C2069707wy.class, c2069707wy);
        if (c2069707wy2 == null) {
            ECSearchDoFrameOptStrategy.LIZ.getClass();
            return c2069707wy;
        }
        return c2069707wy2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C319910CZe c319910CZe = ECSearchPostOptStrategy.LIZJ;
        C319910CZe c319910CZe2 = (C319910CZe) aBManager.getValueSafely(true, "ec_search_post_opt_config", 31744, C319910CZe.class, c319910CZe);
        if (c319910CZe2 == null) {
            ECSearchPostOptStrategy.LIZ.getClass();
            return c319910CZe;
        }
        return c319910CZe2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_search_slice_sug_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_bugfix_search_history_anr", 31744, false);
        Lazy lazy = FixSearchHistoryAnrExp.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_search_tab_guide_");
        Set<Integer> set = ECTabGuideHelper.LIZ;
        sb.append((String) ECTabGuideHelper.LIZIZ.getValue());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(((Boolean) SearchKeyboardBackStrategyExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = SearchKeyboardBackStrategyExp.LIZ;
        return Boolean.valueOf(((Boolean) SearchKeyboardBackStrategyExp.LIZIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(((Boolean) SearchKeyboardBackStrategyExp.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ISearchAiUiService iSearchAiUiServiceLIZIZ = C1191840h0l.LIZIZ();
        if (iSearchAiUiServiceLIZIZ != null) {
            return Boolean.valueOf(iSearchAiUiServiceLIZIZ.LIZLLL());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1214060hab c1214060hab = VisionSearchSlidesDetailTextStrategy.LIZ;
        C1214060hab c1214060hab2 = (C1214060hab) aBManager.getValueSafely(true, "vision_search_slides_detail_text_strategy", 31744, C1214060hab.class, c1214060hab);
        if (c1214060hab2 == null) {
            C1214060hab c1214060hab3 = VisionSearchSlidesDetailTextStrategy.LIZ;
            return c1214060hab;
        }
        return c1214060hab2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fold_fe_bug_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_keyboard_ani_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ai_enable_image", 31744, 0);
        Lazy lazy = SearchAIEnableImageExp.LIZ;
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ai_enable_image", 31744, 0);
        Lazy lazy = SearchAIEnableImageExp.LIZ;
        if (intValue <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1201900hGz c1201900hGz = SearchAiDeepThinkConfigSettings.LIZIZ;
        C1201900hGz c1201900hGz2 = (C1201900hGz) settingsManager.getValueSafely("search_ai_deepthink_config", C1201900hGz.class, c1201900hGz);
        if (c1201900hGz2 == null) {
            SearchAiDeepThinkConfigSettings.LIZ.getClass();
            return c1201900hGz;
        }
        return c1201900hGz2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchAiVoiceSearchSourceSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("search_ai_voice_search_source", String[].class, strArr);
        if (strArr2 == null) {
            String[] strArr3 = SearchAiVoiceSearchSourceSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("ecom_search_use_h5_fg_settings", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchFilterItemPreloadExperiment.LIZ;
        FilterItemPreloadConfig filterItemPreloadConfig = (FilterItemPreloadConfig) aBManager.getValueSafely(true, "search_filter_item_preload", 31744, FilterItemPreloadConfig.class, null);
        if (filterItemPreloadConfig == null) {
            Lazy lazy2 = SearchFilterItemPreloadExperiment.LIZ;
            return null;
        }
        return filterItemPreloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fold_p0_bug_fix_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AnonymousClass0333 anonymousClass0333 = FeedSearchBarSetting.LIZIZ;
        AnonymousClass0333 anonymousClass03332 = (AnonymousClass0333) settingsManager.getValueSafely("feed_search_bar_setting", AnonymousClass0333.class, anonymousClass0333);
        if (anonymousClass03332 == null) {
            List<String> list = FeedSearchBarSetting.LIZ;
            return anonymousClass0333;
        }
        return anonymousClass03332;
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "visual_search_detail_top_bar_clear_exit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "visual_search_detail_top_bar_guide_show_frequency", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1217680hgR) ABManager.getInstance().getValueSafely(true, "visual_search_detail_top_bar_picture_config", 31744, C1217680hgR.class, VisualSearchDetailTopBarPictureConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1217680hgR) ABManager.getInstance().getValueSafely(true, "visual_search_detail_top_bar_scan_config", 31744, C1217680hgR.class, VisualSearchDetailTopBarScanConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1217680hgR) ABManager.getInstance().getValueSafely(true, "visual_search_detail_top_bar_shoot_config", 31744, C1217680hgR.class, VisualSearchDetailTopBarShootConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        C1226000htr c1226000htr = SearchDoubleColumnSar.LIZ;
        return new C1225960htn(((Number) SearchDoubleColumnSar.LJ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fragment_holder_memory_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        C1226000htr c1226000htr = SearchDoubleColumnSar.LIZ;
        return new C1225960htn(((Number) SearchDoubleColumnSar.LIZLLL.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(((C1226000htr) SearchDoubleColumnSar.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(((C1226000htr) SearchDoubleColumnSar.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(((C1226000htr) SearchDoubleColumnSar.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1226000htr c1226000htr = SearchDoubleColumnSar.LIZ;
        C1226000htr c1226000htr2 = (C1226000htr) aBManager.getValueSafely(true, "search_double_column_sar", 31744, C1226000htr.class, c1226000htr);
        if (c1226000htr2 == null) {
            C1226000htr c1226000htr3 = SearchDoubleColumnSar.LIZ;
            return c1226000htr;
        }
        return c1226000htr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "hide_ambient_corner", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "groupbuy_search_poi_feed_consume_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "groupbuy_search_feed_scroll_load_more_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_group_buy_tab_box_word_bold", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_group_buy_tab_box_word_color", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "group_buy_suggest_word_prefetch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_group_buy_tab_box_word_accessibility_voice", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "groupbuy_search_refresh_search_bar_time_limit", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "grouponbuy_search_text_by_enter_foreground_refresh_close", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_life_prefetch_intermediate_gecko_resource", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = LifeForceLightModeSetting.LIZIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("life_search_force_display_light_mode_ui_enter_from_list", ArrayList.class, arrayList);
        if (arrayList2 == null) {
            ArrayList<String> arrayList3 = LifeForceLightModeSetting.LIZ;
            return arrayList;
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        C1189600gx9 c1189600gx9 = new C1189600gx9();
        c1189600gx9.LIZ = "90145";
        c1189600gx9.LIZIZ = "poi_service";
        c1189600gx9.LIZJ = null;
        return c1189600gx9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ISearchSmartMobService.LIZ.getClass();
        DefaultSearchSmartMobService defaultImpl = ISearchSmartMobService.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(defaultImpl, "defaultImpl");
        return (ISearchSmartMobService) ServiceManagerExt.getOrDefault((KClass<DefaultSearchSmartMobService>) Reflection.getOrCreateKotlinClass(ISearchSmartMobService.class), defaultImpl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = SearchBarGuessSseRefreshTypeWhiteList.LIZ;
        ArrayList arrayList = (ArrayList) aBManager.getValueSafely(true, "poi_search_bar_guess_sse_refresh_type_white_list", 31744, List.class, list);
        if (arrayList != null) {
            return arrayList;
        }
        List<String> list2 = SearchBarGuessSseRefreshTypeWhiteList.LIZ;
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (PoiSuggestWordsApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PoiSuggestWordsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1225560ht9 c1225560ht9 = SearchLongBarExperienceOpt.LIZ;
        C1225560ht9 c1225560ht92 = (C1225560ht9) aBManager.getValueSafely(true, "search_long_bar_experience_opt", 31744, C1225560ht9.class, c1225560ht9);
        if (c1225560ht92 == null) {
            C1225560ht9 c1225560ht93 = SearchLongBarExperienceOpt.LIZ;
            return c1225560ht9;
        }
        return c1225560ht92;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "life_search_7_page_restore_back_button_enabled", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_abstract_not_restore_view", 31744, 1);
        Lazy lazy = SearchAbstractNotRestoreView.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_abstract_panel_vlm_exp", 31744, 0);
        Lazy lazy = SearchAbstractPanelVlmExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1189560gx5 c1189560gx5 = SearchGuessSseExp.LIZ;
        C1189560gx5 c1189560gx52 = (C1189560gx5) aBManager.getValueSafely(true, "search_guess_sse_config", 31744, C1189560gx5.class, c1189560gx5);
        if (c1189560gx52 == null) {
            C1189560gx5 c1189560gx53 = SearchGuessSseExp.LIZ;
            return c1189560gx5;
        }
        return c1189560gx52;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "life_search_force_display_light_mode_ui_enabled", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "photo_detail_search_related_search_bar", 31744, 1);
        Lazy lazy = PhotoDetailSearchRelatedSearchBarExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fast_slow_slide", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_preload_forecast_press_opt", 31744, 0);
        Lazy lazy = SearchPreloadForecastPressOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_inflate_monitor", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_inflate_monitor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_middle_dual_lines_history_cnt", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_download_search_pitaya_package_opt", 31744, 1);
        Lazy lazy = EnableDownloadPitayaPackageOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("enable_rerank_candidate_check", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("enable_package_and_real_rank_check", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("enable_rerank_map_fixed", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("enable_trace_card_list", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal2 = (SearchAmbientOptimizeSettingsModal) settingsManager.getValueSafely("search_ambient_optimize", SearchAmbientOptimizeSettingsModal.class, searchAmbientOptimizeSettingsModal);
        if (searchAmbientOptimizeSettingsModal2 == null) {
            SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal3 = SearchAmbientOptimizeSettings.LIZ;
        } else {
            searchAmbientOptimizeSettingsModal = searchAmbientOptimizeSettingsModal2;
        }
        C1181130gjU.LIZJ("氛围色优化配置", String.valueOf(searchAmbientOptimizeSettingsModal));
        return searchAmbientOptimizeSettingsModal;
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        GeneralRerankAbModel generalRerankAbModel = GeneralSearchCommonRerankClientExp.LIZ;
        GeneralRerankAbModel generalRerankAbModel2 = (GeneralRerankAbModel) aBManager.getValueSafely(true, "general_search_common_rerank_client", 31744, GeneralRerankAbModel.class, generalRerankAbModel);
        if (generalRerankAbModel2 == null) {
            GeneralRerankAbModel generalRerankAbModel3 = GeneralSearchCommonRerankClientExp.LIZ;
            return generalRerankAbModel;
        }
        return generalRerankAbModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        GeneralPrerenderAbModel generalPrerenderAbModel = GeneralSearchPrerenderClientExp.LIZ;
        GeneralPrerenderAbModel generalPrerenderAbModel2 = (GeneralPrerenderAbModel) aBManager.getValueSafely(true, "general_search_prerender_client", 31744, GeneralPrerenderAbModel.class, generalPrerenderAbModel);
        if (generalPrerenderAbModel2 == null) {
            GeneralPrerenderAbModel generalPrerenderAbModel3 = GeneralSearchPrerenderClientExp.LIZ;
            return generalPrerenderAbModel;
        }
        return generalPrerenderAbModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchCommonBaseFeatureModel searchCommonBaseFeatureModel = SearchBaseFeatureClientExp.LIZ;
        SearchCommonBaseFeatureModel searchCommonBaseFeatureModel2 = (SearchCommonBaseFeatureModel) aBManager.getValueSafely(true, "search_common_base_feature_client", 31744, SearchCommonBaseFeatureModel.class, searchCommonBaseFeatureModel);
        if (searchCommonBaseFeatureModel2 == null) {
            SearchCommonBaseFeatureModel searchCommonBaseFeatureModel3 = SearchBaseFeatureClientExp.LIZ;
            return searchCommonBaseFeatureModel;
        }
        return searchCommonBaseFeatureModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        SearchSecondPagePreloadModel searchSecondPagePreloadModel = SearchSecondPagePreloadClientExp.LIZ;
        SearchSecondPagePreloadModel searchSecondPagePreloadModel2 = (SearchSecondPagePreloadModel) aBManager.getValueSafely(true, "search_second_page_preload_client_exp", 31744, SearchSecondPagePreloadModel.class, searchSecondPagePreloadModel);
        if (searchSecondPagePreloadModel2 == null) {
            SearchSecondPagePreloadModel searchSecondPagePreloadModel3 = SearchSecondPagePreloadClientExp.LIZ;
            return searchSecondPagePreloadModel;
        }
        return searchSecondPagePreloadModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = SearchSmartEnableFeedViewDrawEndTriggerExp.LIZ;
        boolean z = true;
        if (((Number) SearchSmartEnableFeedViewDrawEndTriggerExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_smart_enable_feed_view_draw_end_trigger", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ambient_refactor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SseNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(SseNetworkApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new SseBusinessDataTypeAdapterFactory());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tab_guide_high_cpu_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) throws InterruptedException {
        ExecutorService executorService = TabGuideMobHelper.LIZIZ;
        if (executorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("executor");
            executorService = null;
        }
        executorService.awaitTermination(10L, TimeUnit.SECONDS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_use_last_show_page_index_cache", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_tag_optimize_client_v2_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_vision_tag_default_tag_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "visual_pause_tag_filter_same_tag", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_tag_optimize_client_v2_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_tag_optimize_client_v3_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1223360hpb) ABManager.getInstance().getValueSafely(true, "visual_pause_tag_pitaya_config", 31744, C1223360hpb.class, SearchVisionTagPitayaConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_vision_tag_right_area_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SearchLongpressTagApi.RealApi) RetrofitFactoryExtKt.LIZ().createBuilder("https://tsearch.amemv.com").addConverterFactory(new Converter.Factory() { // from class: X.0jZX
            static {
                MediaType.parse("text/plain");
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                if (String.class.equals(type)) {
                    return new Converter<TypedInput, String>() { // from class: X.0jZM
                        @Override // com.bytedance.retrofit2.Converter
                        public final String convert(TypedInput typedInput) {
                            TypedInput typedInput2 = typedInput;
                            if (typedInput2 instanceof TypedByteArray) {
                                String charset = "UTF-8";
                                if (typedInput2.mimeType() != null) {
                                    charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                                }
                                return new String(((TypedByteArray) typedInput2).getBytes(), charset);
                            }
                            return null;
                        }
                    };
                }
                return null;
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                if (String.class.equals(type)) {
                    return new Converter<String, TypedOutput>() { // from class: X.0jZY
                        @Override // com.bytedance.retrofit2.Converter
                        public final TypedOutput convert(String str) {
                            return new TypedString(str);
                        }
                    };
                }
                return null;
            }
        }).build().create(SearchLongpressTagApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (SearchVTagApi.RealApi) RetrofitFactoryExtKt.LIZ().createBuilder("https://tsearch.amemv.com").build().create(SearchVTagApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchClickMoreEnterMethodConfig.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("search_card_jump_enter_method_config", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_abstract_bottom_support_large_text", 31744, 0);
        Lazy lazy = VideoAbstractBottomSupportLargeText.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.getIECHostPlayerService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_commodity_gs_bugfix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchComponentApi searchComponentApi = SearchComponentApi.LIZ;
        String str = SearchComponentApi.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-SEARCH_HOST>(...)");
        return SearchComponentApi.LIZ(str, AFLambdaS384S0000000_26.get$arr$(101), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_common_core_optimize", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_crop_card_pre_render", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_find_similar_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_7page_goods_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_photo_search_filter_v3", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_ui_refactor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "short_video_comment_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "v_search_behavior_adapt_m", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            return iEShoppingHostService.getIECHostPlayerService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_explore_new_lynx_middle_page", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SearchComponentApi searchComponentApi = SearchComponentApi.LIZ;
        String str = SearchComponentApi.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "<get-SEARCH_HOST>(...)");
        return SearchComponentApi.LIZ(str, AFLambdaS384S0000000_26.get$arr$(102), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        ECSearchALogExperiment eCSearchALogExperiment = ECSearchALogExperiment.LIZ;
        String[] strArr = (String[]) aBManager.getValueSafely(true, "ecom_search_alog_scene", 31744, null);
        if (strArr == null) {
            ECSearchALogExperiment.LIZ.getClass();
            return null;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_search_anniex_card", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_search_anniex_card_render", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_select_entity_cost", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "ecom_image_search_delay_time", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "enable_ecom_photo_search_delay", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_filter_use_view_model", 31744, 1);
        Lazy lazy = SearchFilterUseViewModelAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$880(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "ecom_image_search_dialog_delay_time", 31744, 1300L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$882(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = PhotoSearchDisableDelayEntranceExperiment.LIZIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "ecom_image_search_disabled_delay_show_entrance", 31744, strArr);
        if (strArr2 == null) {
            PhotoSearchDisableDelayEntranceExperiment.LIZ.getClass();
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$884(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PhotoSearchDynamicUrlSettings photoSearchDynamicUrlSettings = PhotoSearchDynamicUrlSettings.LIZ;
        PhotoSearchDynamicUrlModel[] photoSearchDynamicUrlModelArr = (PhotoSearchDynamicUrlModel[]) settingsManager.getValueSafely("ecom_image_search_dynamic_url", PhotoSearchDynamicUrlModel[].class, null);
        if (photoSearchDynamicUrlModelArr == null) {
            PhotoSearchDynamicUrlSettings.LIZ.getClass();
            return null;
        }
        return photoSearchDynamicUrlModelArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$885(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_search_force_frame", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$886(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Set<String> set = PhotoSearchHalfOptSettings.LIZ;
        Set set2 = (Set) settingsManager.getValueSafely("photo_search_7page_old_style_entrance", Set.class, set);
        if (set2 == null) {
            Set<String> set3 = PhotoSearchHalfOptSettings.LIZ;
            return set;
        }
        return set2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$887(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        HeaderLynxPreloadConfig headerLynxPreloadConfig = PhotoSearchHeaderLynxPreloadExperiment.LIZ;
        HeaderLynxPreloadConfig headerLynxPreloadConfig2 = (HeaderLynxPreloadConfig) aBManager.getValueSafely(true, "enable_ecom_photo_search_header_schema", 31744, HeaderLynxPreloadConfig.class, headerLynxPreloadConfig);
        if (headerLynxPreloadConfig2 == null) {
            HeaderLynxPreloadConfig headerLynxPreloadConfig3 = PhotoSearchHeaderLynxPreloadExperiment.LIZ;
            return headerLynxPreloadConfig;
        }
        return headerLynxPreloadConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$888(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ec_photo_search_history", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$889(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_image_search_schema_block_enable", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_gs_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$890(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PhotoSearchImageUrlMatchConfig photoSearchImageUrlMatchConfig = PhotoSearchImageUrlMatchSettings.LIZ;
        PhotoSearchImageUrlMatchConfig photoSearchImageUrlMatchConfig2 = (PhotoSearchImageUrlMatchConfig) settingsManager.getValueSafely("ecom_photo_search_image_url_match", PhotoSearchImageUrlMatchConfig.class, photoSearchImageUrlMatchConfig);
        if (photoSearchImageUrlMatchConfig2 == null) {
            PhotoSearchImageUrlMatchConfig photoSearchImageUrlMatchConfig3 = PhotoSearchImageUrlMatchSettings.LIZ;
            return photoSearchImageUrlMatchConfig;
        }
        return photoSearchImageUrlMatchConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$891(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_image_search_srp_card_async_bind_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$892(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = PhotoSearchListConfigExperiment.LIZIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "ec_image_search_srp_opt_config_android", 31744, strArr);
        if (strArr2 == null) {
            PhotoSearchListConfigExperiment.LIZ.getClass();
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$893(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_image_search_srp_opt_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$894(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = PhotoSearchLynxPreloadSingleSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("photo_search_lynx_preload_single_config", Map.class, map);
        if (map2 == null) {
            Map<String, String> map3 = PhotoSearchLynxPreloadSingleSettings.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$895(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_lynx_schema_decode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$896(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_preload_result_fragment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$897(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Set<String> set = PhotoSearchPreloadSettings.LIZ;
        Set set2 = (Set) settingsManager.getValueSafely("photo_search_preload_config", Set.class, set);
        if (set2 == null) {
            Set<String> set3 = PhotoSearchPreloadSettings.LIZ;
            return set;
        }
        return set2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$898(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_image_search_srp_recreate_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$899(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ecom_photo_update_list", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String str = LotusApi.LIZ;
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(LotusApi.LIZ);
        Intrinsics.checkNotNullExpressionValue(iBuilderCreateBuilder, "createBuilder(...)");
        return iBuilderCreateBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        GeckoPreloadConfig geckoPreloadConfig = SearchGeckoPreloadConfigAB.LIZ;
        GeckoPreloadConfig geckoPreloadConfig2 = (GeckoPreloadConfig) aBManager.getValueSafely(true, "search_predownload_config", 31744, GeckoPreloadConfig.class, geckoPreloadConfig);
        if (geckoPreloadConfig2 == null) {
            GeckoPreloadConfig geckoPreloadConfig3 = SearchGeckoPreloadConfigAB.LIZ;
        } else {
            geckoPreloadConfig = geckoPreloadConfig2;
        }
        return geckoPreloadConfig.toPreloadConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$900(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("photo_search_video_play_control", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$906(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("visual_search_offscreen_page_limit", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$907(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = QuestionIntentionDetectWhitelist.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "question_intention_detect_whitelist", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = QuestionIntentionDetectWhitelist.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$908(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_vision_six_percentage_screen_enable", 31744, false);
        Lazy lazy = QuestionPercentage6.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$909(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_bg_anim_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$910(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String stringValue = ABManager.getInstance().getStringValue(true, "search_vision_dynamic_text_search_box_placeholder", 31744, "追加图片问题");
        if (stringValue == null) {
            return "追加图片问题";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$911(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_vision_eventbus_leak2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$912(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1195890h7I c1195890h7I = VSearchBorderConfig.LIZ;
        C1195890h7I c1195890h7I2 = (C1195890h7I) aBManager.getValueSafely(true, "v_search_circle_search_border", 31744, C1195890h7I.class, c1195890h7I);
        if (c1195890h7I2 == null) {
            C1195890h7I c1195890h7I3 = VSearchBorderConfig.LIZ;
            return c1195890h7I;
        }
        return c1195890h7I2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$913(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "v_search_circle_search_request_delay", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$914(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_click_border_enable", 31744, 0);
        Lazy lazy = VSearchClickBordEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$915(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_click_border_enable", 31744, 0);
        Lazy lazy = VSearchClickDetectionMatchOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$916(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_draw_circle_enable", 31744, 0);
        Lazy lazy = VSearchDrawCircleEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$917(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = VSearchEntranceDrawCircleWhiteList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "v_search_entrance_draw_circle_whitelist", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VSearchEntranceDrawCircleWhiteList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$918(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_border_and_point_disable", 31744, 0);
        Lazy lazy = VSearchHideBorderAndPoint.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$919(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "v_search_ai_result_ratio_opt_init", 31744, 6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_guide_search_show", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$920(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "v_search_ai_result_ratio_opt", 31744, 2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$921(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1190470gyY c1190470gyY = VSearchResultBgGuide.LIZ;
        C1190470gyY c1190470gyY2 = (C1190470gyY) aBManager.getValueSafely(true, "v_search_circle_search_result_bg_guide", 31744, C1190470gyY.class, c1190470gyY);
        if (c1190470gyY2 == null) {
            C1190470gyY c1190470gyY3 = VSearchResultBgGuide.LIZ;
            return c1190470gyY;
        }
        return c1190470gyY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$922(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_draw_circle_enable_drag", 31744, 0);
        Lazy lazy = VSearchResultDrawCircleWithDragAction.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$923(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_result_draw_circle_enable_whole_drag", 31744, 0);
        Lazy lazy = VSearchResultDrawCircleWithMoveAction.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$924(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "v_search_result_ratio_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$925(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "v_search_result_text_area_threshold", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$926(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = VSearchResultTextBlackList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "v_search_result_text_blacklist", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VSearchResultTextBlackList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$927(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "v_search_result_text_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$928(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "v_search_text_search_back_opt", 31744, 0);
        Lazy lazy = VSearchTextSearchBackOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$929(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        C1190450gyW c1190450gyW = VisionCircleSearchPageGuideConfig.LIZ;
        C1190450gyW c1190450gyW2 = (C1190450gyW) aBManager.getValueSafely(true, "vision_circle_search_page_guide_config", 31744, C1190450gyW.class, c1190450gyW);
        if (c1190450gyW2 == null) {
            C1190450gyW c1190450gyW3 = VisionCircleSearchPageGuideConfig.LIZ;
            return c1190450gyW;
        }
        return c1190450gyW2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_guide_search_show", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$930(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = VisionCircleSearchPageHintList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "vision_circle_search_page_hint_list", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VisionCircleSearchPageHintList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$931(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "first_search_need_ai_card", 31744, false);
        Lazy lazy = VisualSearchAINeedAICard.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$932(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "ai_need_double_column", 31744, true);
        Lazy lazy = VisualSearchAINeedDoubleColumn.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$933(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = VisualSearchAIStyleWhiteList.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "search_vision_ai_style_whitelist", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = VisualSearchAIStyleWhiteList.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$934(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_activity_recreate", 31744, 1);
        Lazy lazy = VisualSearchActivityRecreate.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$935(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "visual_search_scroll_panel_height", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$936(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_vision_ai_style_enable", 31744, false);
        Lazy lazy = VisualSearchUpgrade.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$940(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = QuestionPercentage6.LIZ;
        return Boolean.valueOf(((Boolean) QuestionPercentage6.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$945(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = SearchVisualPageRatioHelper.LIZ;
        return Integer.valueOf(C1195190h6A.LIZ(((Number) SearchVisualResultPanelDefaultStateExperiment.LIZ.getValue()).floatValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$946(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "search_visual_result_panel_default_state", 31744, 0.6f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$947(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Lazy lazy = VisualSearchAdditionalImageGuide.LIZ;
        boolean z = true;
        if (((Number) VisualSearchAdditionalImageGuide.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$948(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "visual_search_additional_image_guide_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_history_complete_isolation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$952(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "visual_search_image_guide_in_search_intermediate", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$953(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "visual_search_route_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = false;
        int intValue = SettingsManager.getInstance().getIntValue("search_hots_spot_param_fix", 0);
        Lazy lazy = SearchHotSpotParamFixSettings.LIZ;
        if (intValue == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$971(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("reset_app_theme_key", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$972(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_vision_scan_new_page_enable", 31744, 0);
        SearchVisionScanNewPageEnable.INSTANCE.getClass();
        if (intValue != SearchVisionScanNewPageEnable.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$973(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "predict_sug_number", 31744, UserPublishActiveness.INVALID_VALUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$974(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("ec_search_result_bg_offset", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$976(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (C1163020gGH) ABManager.getInstance().getValueSafely(true, "group_buy_search_result_back_to_sug_config", 31744, C1163020gGH.class, GroupBuySearchResultPageBackToSugExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$977(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchLifeEnterFrom searchLifeEnterFrom = LifeGoldTaskSettings.LIZ;
        SearchLifeEnterFrom searchLifeEnterFrom2 = (SearchLifeEnterFrom) settingsManager.getValueSafely("life_gold_task_settings", SearchLifeEnterFrom.class, searchLifeEnterFrom);
        if (searchLifeEnterFrom2 != null) {
            return searchLifeEnterFrom2;
        }
        return searchLifeEnterFrom;
    }

    public static /* bridge */ /* synthetic */ Object invoke$978(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("ordercenter_control_by_tabsource", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$979(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Set<String> set = PhotoSearchEnterFromTransformSettings.LIZ;
        Set set2 = (Set) settingsManager.getValueSafely("photo_search_enter_from_transform_white", Set.class, set);
        if (set2 == null) {
            Set<String> set3 = PhotoSearchEnterFromTransformSettings.LIZ;
            return set;
        }
        return set2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$980(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        PhotoSearchLynxCardAsyncRenderAB.Config config = PhotoSearchLynxCardAsyncRenderAB.LIZ;
        PhotoSearchLynxCardAsyncRenderAB.Config config2 = (PhotoSearchLynxCardAsyncRenderAB.Config) aBManager.getValueSafely(true, "enable_ecom_search_goods_image_lynx_async_render_android", 31744, PhotoSearchLynxCardAsyncRenderAB.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$983(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchAdParamsSettings searchAdParamsSettings = SearchAdParamsSettings.INSTANCE;
        SearchAdParamsSwitch searchAdParamsSwitch = (SearchAdParamsSwitch) settingsManager.getValueSafely("search_ad_params_switch", SearchAdParamsSwitch.class, null);
        if (searchAdParamsSwitch == null) {
            SearchAdParamsSettings.INSTANCE.getClass();
            return null;
        }
        return searchAdParamsSwitch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$984(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchApiParamsReportSettings.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_video_ab_net_path", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchApiParamsReportSettings.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$985(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_bcm_chain_rollback_switch", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$986(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchBcmEnterFromSecondSettings searchBcmEnterFromSecondSettings = SearchBcmEnterFromSecondSettings.LIZ;
        SearchBcmEnterFromSecondData searchBcmEnterFromSecondData = (SearchBcmEnterFromSecondData) settingsManager.getValueSafely("search_bcm_enter_from_second", SearchBcmEnterFromSecondData.class, null);
        if (searchBcmEnterFromSecondData == null) {
            SearchBcmEnterFromSecondSettings.LIZ.getClass();
            return null;
        }
        return searchBcmEnterFromSecondData;
    }

    public static /* bridge */ /* synthetic */ Object invoke$988(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_custom_crash_info", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$989(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_middle_back_show_keyboard", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hot_spot_three_tab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$990(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("aweme_search_life_history", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$991(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchLifeHistoryConfig searchLifeHistoryConfig = SearchLifeHistoryWhiteListSettings.LIZ;
        SearchLifeHistoryConfig searchLifeHistoryConfig2 = (SearchLifeHistoryConfig) settingsManager.getValueSafely("aweme_search_life_history_config", SearchLifeHistoryConfig.class, searchLifeHistoryConfig);
        if (searchLifeHistoryConfig2 != null) {
            return searchLifeHistoryConfig2;
        }
        return searchLifeHistoryConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$992(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_mix_multi_column_scroll_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$993(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("search_mix_rs_click_interval", 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$994(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("new_page_index_user_tab_feed", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$995(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (String[]) SettingsManager.getInstance().getValueSafely("search_query_need_removed_characters", String[].class, SearchQueryNeedRemovedCharactersSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$996(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_activity_request_audio_focus", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$997(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        SearchTabIndexRollbackSwitchConfig searchTabIndexRollbackSwitchConfig = SearchTabIndexRollbackSwitchSettings.LIZIZ;
        SearchTabIndexRollbackSwitchConfig searchTabIndexRollbackSwitchConfig2 = (SearchTabIndexRollbackSwitchConfig) settingsManager.getValueSafely("search_tab_index_rollback_switch", SearchTabIndexRollbackSwitchConfig.class, searchTabIndexRollbackSwitchConfig);
        if (searchTabIndexRollbackSwitchConfig2 == null) {
            SearchTabIndexRollbackSwitchSettings.LIZ.getClass();
            return searchTabIndexRollbackSwitchConfig;
        }
        return searchTabIndexRollbackSwitchConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$998(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_transition_animation_type_switch", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$999(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("search_video_ab_settings", 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SearchBarBorder searchBarBorder = SearchInputStyleConfig.LIZ;
            SearchBarBorder searchBarBorder2 = (SearchBarBorder) settingsManager.getValueSafely("search_bar_style_config", SearchBarBorder.class, searchBarBorder);
            if (searchBarBorder2 == null) {
                SearchBarBorder searchBarBorder3 = SearchInputStyleConfig.LIZ;
                return searchBarBorder;
            }
            return searchBarBorder2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.SearchInputStyleConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SearchBarBorder searchBarBorder4 = SearchInputStyleConfig.LIZ;
            return SearchInputStyleConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.env.core.impl.EnvManagerApiImpl").newInstance();
            if (objNewInstance != null) {
                return (EnvManagerApi) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.env.api.EnvManagerApi");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.env.api.EnvManager$Companion$apiImpl$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return new EnvManagerApi() { // from class: X.0hpR
                @Override // com.bytedance.env.api.EnvManagerApi
                public final void addOnEnvConfigChangeListener(InterfaceC1223250hpQ interfaceC1223250hpQ) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void init(Context context) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void initEnvConfig(EnvConfig envConfig) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void initGeckoConfig(GeckoConfig geckoConfig) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final boolean isFloatingWindowVisible() {
                    return true;
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void reboot() {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void removeOnEnvConfigChangeListener(InterfaceC1223250hpQ interfaceC1223250hpQ) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setAutoRebootEnable(boolean z) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setEnvConfig(EnvConfig envConfig) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setEnvWindowEnable(boolean z) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setFloatingWindowRemovable(boolean z) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setFloatingWindowVisible(boolean z) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setGeckoConfig(GeckoConfig geckoConfig) {
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final EnvConfig getEnvConfig() {
                    return new EnvConfig(EnvType.PRODUCT, "prod", false, new HashMap());
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final String getEnvLane() {
                    return getEnvConfig().LIZIZ();
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final GeckoConfig getGeckoConfig() {
                    return new GeckoConfig(AccessKeyType.INHOUSE, "");
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final int getEnvType() {
                    EnvType env = getEnvConfig().getEnv();
                    for (Map.Entry<Integer, EnvType> entry : C1223270hpS.LIZ.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        if (entry.getValue() == env) {
                            return iIntValue;
                        }
                    }
                    return 0;
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void openDialog(Activity activity) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An operation is not implemented: ");
                    sb.append("Not yet implemented");
                    throw new NotImplementedError(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.env.api.EnvManagerApi
                public final void setEnvConfig(int i, String str) {
                    EnvType envType = C1223270hpS.LIZ.get(Integer.valueOf(i));
                    if (envType != null) {
                        new EnvConfig(envType, str, false, new HashMap());
                    }
                }
            };
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Behavior behavior : new C1222540hoH().getBehaviors(null)) {
            linkedHashMap.put(behavior.getName(), behavior);
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z;
        VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
        boolean z2 = true;
        if (config != null && config.getEnable()) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        if (!zIsGuestMode && config == null) {
            C1172810gW4.LIZ(4);
        }
        if (!z || zIsGuestMode) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ);
        if (DPPC2FeedChunkExp.LIZ()) {
            iBuilderCreateBuilder.addInterceptor(new GetProviderAndCodeInterceptor());
        }
        return (DetailPagePanelApi.API) iBuilderCreateBuilder.build().create(DetailPagePanelApi.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        DPPC2FeedVideoCoverShrinkUtil.LIZJ.getClass();
        Lazy lazy = DCPadHelper.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iMin = Math.min(UIUtils.getScreenWidth(appContextManager.getApplicationContext()) / DCPadHelper.LIZ(appContextManager.getApplicationContext()), 540);
        return new int[]{iMin, (iMin * 4) / 3};
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJJ = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJ();
        if (strLJJ != null && StringsKt__StringsJVMKt.startsWith$default(strLJJ, "#", false, 2, null)) {
            return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        String strLJJIFFI = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJIFFI();
        if (strLJJIFFI != null && StringsKt__StringsJVMKt.startsWith$default(strLJJIFFI, "#", false, 2, null)) {
            return ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJIFFI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(ClickDescLayerMaskRelatedCommendExp.LIZJ().LJJIFFI());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            if (iRouteMonitorApiLJJJJLL == null) {
                return new RouteMonitorDefault();
            }
            return iRouteMonitorApiLJJJJLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.im.RoutePageReportHelper$Companion$routeMonitor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th);
            return new RouteMonitorDefault();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        boolean z = false;
        if (((Boolean) SearchIntermediateContextFreePreloadExperiment.LIZ.getValue()).booleanValue() && ABManager.getInstance().getIntValue(true, "search_intermediate_press_preload", 31744, 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "search_transfer_feed_prefetch_map", 31744, Map.class, SearchTransferFeedPrefetchMap.LIZ);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                FormatExtensionKtKt.LIZ((LinkedTreeMap) ((Map.Entry) it.next()).getValue());
            }
            return map;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Map<String, VoiceSearchExperiment.AvailableSceneConfig> availableScene;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_keyboard", new VoiceSearchExperiment.AvailableSceneConfig(null, null)));
        VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
        if (config != null && (availableScene = config.getAvailableScene()) != null) {
            mapMutableMapOf.putAll(availableScene);
        }
        return mapMutableMapOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        AiQueryKeepLiveExperiment.Config config = (AiQueryKeepLiveExperiment.Config) ABManager.getInstance().getValueSafely(true, "search_ai_query_keep_live_manager", 31744, AiQueryKeepLiveExperiment.Config.class, AiQueryKeepLiveExperiment.LIZ);
        boolean z = false;
        if (config != null && config.getKeepLiveOpt() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
            if (iRouteMonitorApiLJJJJLL == null) {
                return new RouteMonitorDefault();
            }
            return iRouteMonitorApiLJJJJLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.mob.SearchSchemaMonitorEvent$routeMonitor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th);
            return new RouteMonitorDefault();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) throws Exception {
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = DynamicImageSetting.LIZ;
            return (Map) aBManager.getValueSafely(true, "search_dynamic_image", 31744, Map.class, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ic.DynamicImageSetting$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            if (!SearchTool.LJIIJJI()) {
                return null;
            }
            throw e;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        FeedModel feedModelLIZ = SearchIntermediateContainerSettingsMain.LIZ();
        if (feedModelLIZ != null && (renderInfo = feedModelLIZ.getRenderInfo()) != null && (renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        PoiLifeSearchIntermediateLynxHelper poiLifeSearchIntermediateLynxHelper = PoiLifeSearchIntermediateLynxHelper.LIZ;
        String str = (String) PoiLifeSearchIntermediateLynxHelper.LIZIZ.getValue();
        if (str != null) {
            Uri uri = Uri.parse(str);
            SchemaService companion = SchemaService.Companion.getInstance();
            Intrinsics.checkNotNull(uri);
            return companion.generateSchemaData("default_bid", uri).getQueryItems().get("bundle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        PoiLifeSearchIntermediateLynxHelper poiLifeSearchIntermediateLynxHelper = PoiLifeSearchIntermediateLynxHelper.LIZ;
        String str = (String) PoiLifeSearchIntermediateLynxHelper.LIZIZ.getValue();
        if (str != null) {
            Uri uri = Uri.parse(str);
            SchemaService companion = SchemaService.Companion.getInstance();
            Intrinsics.checkNotNull(uri);
            return companion.generateSchemaData("default_bid", uri).getQueryItems().get("channel");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        FeedModel feedModelLIZ = C1163890gHg.LIZ();
        if (feedModelLIZ != null && (renderInfo = feedModelLIZ.getRenderInfo()) != null && (renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        int intValue = ABManager.getInstance().getIntValue(true, "profile_two_column_adaptation_for_ai", 31744, 0);
        C1181120gjT.LIZ("ProfileTwoColumnAdaptat", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1166040gL9 c1166040gL9 = SearchPerformanceDegradationAB.LIZ;
            C1166040gL9 c1166040gL92 = (C1166040gL9) aBManager.getValueSafely(true, "search_performance_degradation", 31744, C1166040gL9.class, c1166040gL9);
            if (c1166040gL92 == null) {
                C1166040gL9 c1166040gL93 = SearchPerformanceDegradationAB.LIZ;
                return c1166040gL9;
            }
            return c1166040gL92;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchPerformanceDegradationAB$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1166040gL9 c1166040gL94 = SearchPerformanceDegradationAB.LIZ;
            return SearchPerformanceDegradationAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$954(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (VisualSearchApi.RealApi) RetrofitFactoryExtKt.LIZ().createBuilder(VisualSearchApi.LIZ).addConverterFactory(new C1290320jZb()).addInterceptor(new VisualSearchTimeoutInterceptor()).build().create(VisualSearchApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$955(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return (VisualSearchApi.RealApi) RetrofitFactoryExtKt.LIZ().createBuilder(VisualSearchApi.LIZIZ).addConverterFactory(new C1290320jZb()).addInterceptor(new VisualSearchTimeoutInterceptor()).build().create(VisualSearchApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$987(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        ABManager aBManager = ABManager.getInstance();
        CommodityPreloadConfig commodityPreloadConfig = SearchCommodityPreloadConfigSettings.LIZIZ;
        CommodityPreloadConfig commodityPreloadConfig2 = (CommodityPreloadConfig) aBManager.getValueSafely(true, "search_commodity_lynx_preload_config", 31744, CommodityPreloadConfig.class, commodityPreloadConfig);
        if (commodityPreloadConfig2 != null) {
            if (commodityPreloadConfig2.getContentDouble() == null) {
                commodityPreloadConfig2.setContentDouble(SearchCommodityPreloadConfigSettings.LIZ.getContentDouble());
            }
            return commodityPreloadConfig2;
        }
        CommodityPreloadConfig commodityPreloadConfig3 = SearchCommodityPreloadConfigSettings.LIZ;
        return commodityPreloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "search_load_more_force_count", 31744, Map.class, SearchLoadMoreForceCountAB.LIZIZ);
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            LinkedTreeMap linkedTreeMap = (LinkedTreeMap) entry.getValue();
            SearchLoadMoreForceCountAB searchLoadMoreForceCountAB = SearchLoadMoreForceCountAB.LIZ;
            Object obj = linkedTreeMap.get("enable");
            searchLoadMoreForceCountAB.getClass();
            linkedHashMap.put(key, new C1171990gUk(SearchLoadMoreForceCountAB.LIZIZ(0, obj), SearchLoadMoreForceCountAB.LIZIZ(8, linkedTreeMap.get("refresh_count")), SearchLoadMoreForceCountAB.LIZIZ(10, linkedTreeMap.get("loadmore_count"))));
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        try {
            if (C2319031FjG.LJ()) {
                C1220960hlj c1220960hlj = new C1220960hlj();
                c1220960hlj.LIZLLL(true);
                c1220960hlj.LJFF(new String[]{"LegoHandler", "AsyncInflateHandler", "NitaThreadForLive", "#/SummerWorker1"});
                c1220960hlj.LJ(new String[]{"app", "main", "detail"});
                return c1220960hlj;
            }
            ABManager aBManager = ABManager.getInstance();
            C1220960hlj c1220960hlj2 = InflateLockAB.LIZ;
            C1220960hlj c1220960hlj3 = (C1220960hlj) aBManager.getValueSafely(true, "layout_inflate_lock", 31744, C1220960hlj.class, c1220960hlj2);
            if (c1220960hlj3 == null) {
                C1220960hlj c1220960hlj4 = InflateLockAB.LIZ;
                return c1220960hlj2;
            }
            return c1220960hlj3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.InflateLockAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            C1220960hlj c1220960hlj5 = InflateLockAB.LIZ;
            return InflateLockAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ScreenshotPanelConfig.ItemConfig[]{new ScreenshotPanelConfig.ItemConfig("分享截图", ScreenshotPopupItemKey.SHARE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("分享截图", ScreenshotPopupItemKey.SHARE_INSIDE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("搜索图片", ScreenshotPopupItemKey.SEARCH.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("联系客服", ScreenshotPopupItemKey.CUSTOMER_SERVICE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("举报", ScreenshotPopupItemKey.REPORT.getKey(), 0, null)});
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$565(kotlin.jvm.internal.AFLambdaS324S0000000_26 r5) {
        /*
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r5 = 1
            java.lang.String r2 = "search_transfer_communication_v2"
            r1 = 31744(0x7c00, float:4.4483E-41)
            r0 = 0
            int r0 = r3.getIntValue(r5, r2, r1, r0)
            if (r0 != r5) goto L16
            r0 = 1
        L11:
            if (r0 == 0) goto L87
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferCommunicationExperiment.LIZ
            goto L18
        L16:
            r0 = 0
            goto L11
        L18:
            com.ss.ugc.android.cachalot.core.model.FeedModel r0 = com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsMain.LIZ()     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L85
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.getRenderInfo()     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L85
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L89
            com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = (com.ss.ugc.android.cachalot.core.model.RenderInfoItem) r0     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L85
            com.google.gson.JsonObject r1 = r0.LIZ()     // Catch: java.lang.Throwable -> L89
            if (r1 == 0) goto L85
            java.lang.String r0 = "schema"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L85
            java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> L89
        L3e:
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L89
            com.bytedance.ies.bullet.service.sdk.SchemaService$Companion r0 = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion     // Catch: java.lang.Throwable -> L89
            com.bytedance.ies.bullet.service.sdk.SchemaService r1 = r0.getInstance()     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "default_bid"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L89
            com.bytedance.ies.bullet.service.schema.ISchemaData r0 = r1.generateSchemaData(r0, r2)     // Catch: java.lang.Throwable -> L89
            java.util.Map r1 = r0.getQueryItems()     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "channel"
            java.lang.Object r3 = r1.get(r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L89
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = com.bytedance.ies.ugc.aha.util.component.ActivityUtil.INSTANCE     // Catch: java.lang.Throwable -> L89
            android.app.Activity r0 = r0.LIZJ()     // Catch: java.lang.Throwable -> L89
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L73
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r0)     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L73
            java.lang.String r1 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L89
            if (r1 != 0) goto L75
        L73:
            java.lang.String r1 = ""
        L75:
            java.lang.String r0 = "offlineX"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L89
            X.0pre r0 = X.C1532150pre.LJ     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L89
            boolean r0 = com.bytedance.geckox.utils.ResLoadUtils.checkExist(r2, r0, r3)     // Catch: java.lang.Throwable -> L89
            goto Laa
        L85:
            r0 = 0
            goto L3e
        L87:
            r5 = 0
            goto Lac
        L89:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ab.ex.sea236"
            java.lang.String r2 = "hagec"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto La9
            java.lang.String r1 = "SearchTransfer"
            java.lang.String r0 = "error in SearchTransferCommunicationExperiment.hasGecko"
            X.C1181130gjU.LIZIZ(r1, r0, r2)
        La9:
            r0 = 0
        Laa:
            if (r0 == 0) goto L87
        Lac:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS324S0000000_26.invoke$565(kotlin.jvm.internal.AFLambdaS324S0000000_26):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS324S0000000_26 aFLambdaS324S0000000_26) {
        Object objCreateFailure;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String absolutePath;
        ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap = EcomSearchLynxTemplateDecodeHelper.LIZ;
        C1186340grt.LIZJ("EcomSearchResultPage:decodeStandalone");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "EcomSearchResultPage:ensureLynxInitialized");
        }
        try {
            BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
            List<Triple<String, String, String>> list = EcomSearchLynxDecodeSchemaHelper.LIZIZ;
            if (list != null) {
                for (Triple<String, String, String> triple : list) {
                    String first = triple.getFirst();
                    String second = triple.getSecond();
                    String third = triple.getThird();
                    if (first != null && second != null && third != null) {
                        C1186340grt.LIZJ("EcomSearchResultPage:buildTemplateBundle");
                        try {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.h.eco53", "butembun", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath()) != null) {
                            String channelPath = ResLoadUtils.getChannelPath(new File(absolutePath, "offlineX"), C1532150pre.LJ.LIZ(), second);
                            ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap2 = EcomSearchLynxTemplateDecodeHelper.LIZ;
                            ArrayList arrayList = new ArrayList(concurrentHashMap2.size());
                            Iterator<Map.Entry<Triple<String, String, String>, C892690YtM>> it = concurrentHashMap2.entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.areEqual(it.next().getKey().getFirst(), first)) {
                                        break;
                                    }
                                    arrayList.add(Unit.INSTANCE);
                                } else {
                                    File file = new File(channelPath + '/' + third);
                                    if (file.exists() && !file.isDirectory()) {
                                        TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(FilesKt__FileReadWriteKt.readBytes(file));
                                        if (templateBundleFromTemplate.isValid()) {
                                            ConcurrentHashMap<Triple<String, String, String>, C892690YtM> concurrentHashMap3 = EcomSearchLynxTemplateDecodeHelper.LIZ;
                                            Triple<String, String, String> triple2 = new Triple<>(first, second, third);
                                            Intrinsics.checkNotNull(templateBundleFromTemplate);
                                            concurrentHashMap3.put(triple2, new C892690YtM(templateBundleFromTemplate));
                                        } else {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("action_type", "decode_error");
                                            jSONObject.put("error_msg", templateBundleFromTemplate.getErrorMessage());
                                            jSONObject.put("page_type", "ecom_search");
                                            jSONObject.put("fe_type", "android");
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_transfer", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper", "com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper", "buildTemplateBundle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                                        }
                                    }
                                }
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1181130gjU.LIZIZ("SearchTransfer", "buildTemplateBundle failed", thM1869exceptionOrNullimpl);
                            }
                            C1186340grt.LIZLLL("EcomSearchResultPage:buildTemplateBundle");
                        }
                    }
                }
            }
            C1186340grt.LIZLLL("EcomSearchResultPage:decodeStandalone");
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "EcomSearchResultPage:ensureLynxInitialized");
            }
        }
    }
}
