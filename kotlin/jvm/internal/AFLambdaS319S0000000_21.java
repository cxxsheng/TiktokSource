package kotlin.jvm.internal;

import X.C01Z8;
import X.C0LN6;
import X.C0Y4M;
import X.C0Y5K;
import X.C0Y9M;
import X.C0YR7;
import X.C0YRO;
import X.C0YSU;
import X.C0YW7;
import X.C0Z9W;
import X.C0ZAH;
import X.C1073260dvV;
import X.C1074350dxG;
import X.C1074360dxH;
import X.C10838045p;
import X.C1181120gjT;
import X.C1181130gjU;
import X.C1211300hW9;
import X.C1690690tzM;
import X.C1IUN;
import X.C2060307vS;
import X.C21620319cc;
import X.C2171808Wb;
import X.C230000nv;
import X.C3270018n;
import X.C860140Xhx;
import X.C860710Xis;
import X.C863560XnT;
import X.C866110Xra;
import X.C866560XsJ;
import X.C866570XsK;
import X.C866580XsL;
import X.C866590XsM;
import X.C868720Xvn;
import X.C869560Xx9;
import X.C869770XxU;
import X.C870730Xz2;
import X.C873200Y7f;
import X.C875850YHk;
import X.C875950YHu;
import X.C877980YPp;
import X.C879670YWc;
import X.C880600YZr;
import X.C881170Yam;
import X.C882270YcY;
import X.C882540Ycz;
import X.C883030Ydm;
import X.C883120Ydv;
import X.C885060Yh3;
import X.C885510Yhm;
import X.C885820YiH;
import X.C885850YiK;
import X.C885860YiL;
import X.C885940YiT;
import X.C886660Yjd;
import X.C886670Yje;
import X.C886890Yk0;
import X.C887910Yle;
import X.C889700YoX;
import X.C889940Yov;
import X.C891130Yqq;
import X.C892150YsU;
import X.C892790YtW;
import X.C893980YvR;
import X.C894610YwS;
import X.C895320Yxb;
import X.C899240Z9j;
import X.C900700ZEz;
import X.C901180ZGv;
import X.C930860aDp;
import X.C938603ev;
import X.InterfaceC1324110kS6;
import X.InterfaceC320050CZs;
import X.InterfaceC863310Xn4;
import X.InterfaceC877200YMp;
import X.InterfaceC885870YiM;
import android.app.Application;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.experiment.OppoCrossTalkOptimize;
import com.ss.android.ugc.aweme.base.experiment.OppoSlidesCrossTalkOptimize;
import com.ss.android.ugc.aweme.base.experiment.SearchAlbumLynxCardMuteFix;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesMusicLeakFix;
import com.ss.android.ugc.aweme.base.module.player.SearchSlidesNeedMute;
import com.ss.android.ugc.aweme.base.module.player.SearchSlidesNeedMuteV2;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.chapter.VideoChapterAutoOpenPanelExperiment;
import com.ss.android.ugc.aweme.chapter.VideoChapterDisableAllButtonExperiment;
import com.ss.android.ugc.aweme.chapter.VideoChapterMultipleClicksResetPlayExperiment;
import com.ss.android.ugc.aweme.chapter.VideoChapterResultPageUiOptimizeExperiment;
import com.ss.android.ugc.aweme.commercialize.experiment.SearchAdImgPreloadConfig;
import com.ss.android.ugc.aweme.commercialize.experiment.SearchAdImgPreloadExperiment;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.DetailFeedCommerceService;
import com.ss.android.ugc.aweme.detail.MixSearchReRankAnchorSettings;
import com.ss.android.ugc.aweme.discover.absettings.AmbientCalculateHeightOpt;
import com.ss.android.ugc.aweme.discover.absettings.AmbientSwitchTabResultFix;
import com.ss.android.ugc.aweme.discover.absettings.AwemeBriefCacheFix;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.discover.absettings.DualColumnAnchorMobFix;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendAnimationAB;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendConfigAutoExp;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendConfigOptExp;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendImageExp;
import com.ss.android.ugc.aweme.discover.absettings.QualityDescriptionHighlightColor;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchCommodityLynxViewAsyncCardListSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchCommodityLynxViewAsyncConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.discover.absettings.SearchExactlyHeightReportLocAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchGroupBuyWithoutLoggingLocationOptExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchImageCacheKeyExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixLightModeUiUpdateExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixVideoCardUiStyleFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchMuteExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchSyncDataProcess;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchVideoRepeatPlayFix;
import com.ss.android.ugc.aweme.discover.absettings.VideoCardEnterDetailEnterFrom;
import com.ss.android.ugc.aweme.discover.absettings.WebviewThreadCheckAb;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.api.SearchCityCardApi;
import com.ss.android.ugc.aweme.discover.commodity.experiment.SearchEcommerceLynxCardExperiment;
import com.ss.android.ugc.aweme.discover.commodity.settings.ECSearchLynxCardFixMarginSettings;
import com.ss.android.ugc.aweme.discover.discuss.shooting.VideoPostingHelper;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.lynx.PreloadViewPool;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxAndroidViewPreload;
import com.ss.android.ugc.aweme.discover.lynx.abtest.BulletPerformanceExperiment;
import com.ss.android.ugc.aweme.discover.lynx.abtest.DoubleColumnBridgeLazyLoad;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ExperimentBridgeLazyLoad;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ReloadTemplateEventCache;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchExperienceLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchExperienceLynxAsyncRenderCachalotTrigger;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchPoiLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.lynx.mob.LynxCardLoadDurationHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchStaggerCardRecomWordsExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerVideoTabOptExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutInflateOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoViewHolderOtherOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchRelatedCardFitPadExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication.DeleteItemDontUseSafeEventBusWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaAsyncConfigEpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.PoiWeakStyleAnchorMobFix;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.preload.PreloadDynamicComponentAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.ExperienceAddLongPressFeedBack;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchKeywordUseModuleContext;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.ext.PopularRecommendCardStyle;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.ChunkInterrupterBindExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.ForecastRequestIdOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.PatchRequestIdOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.PreBindConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchListLynxPreBindConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchPoiSmartLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SmartLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.StatusViewOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.UseSearchServerPreLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.LiveDeleteCardUseIndex;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.RequestLayoutAfterDeleteItem;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchIdFix;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.exp.TopOneExpandViewLayoutPreloadAB;
import com.ss.android.ugc.aweme.discover.ui.live.SearchMivLiveSearchIdFix;
import com.ss.android.ugc.aweme.discover.ui.poi.GroupBuySearchAutoPlayConfig;
import com.ss.android.ugc.aweme.discover.ui.poi.GroupBuySearchAutoPlayConfigModel;
import com.ss.android.ugc.aweme.discover.ui.poi.LifeServiceSearchVideoTabAutoplayConfig;
import com.ss.android.ugc.aweme.discover.ui.poi.LifeVideoSearchAutoPlayConfig;
import com.ss.android.ugc.aweme.discover.utils.RsItemHelper;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.experiment.SearchChunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.feed.experiment.SearchPoiPopularRecommendPenetrateFixExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.d0;
import com.ss.android.ugc.aweme.flowfeed.vh.ab.SearchVideoCardObserveEarPhoneFix;
import com.ss.android.ugc.aweme.helper.SearchLiveAutoPlayConfigExperiment;
import com.ss.android.ugc.aweme.helper.ab.SearchHostPreConnectOpt;
import com.ss.android.ugc.aweme.helper.ab.SearchImagePreConnectOpt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePlayerMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptConfig;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptExperiment;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.absettings.SimReporterExp;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultRefreshMonitorEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.DouleColumnCardRecomWordsExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchLoadmoreReRankExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiHeaderImageExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAnchorComponentNameList;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAnchorComponentPoiStrongAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarConfigs;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDoubleTapIntervalExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBoxCursorScopeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPhotoAlbumDisableAutoPlayAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPlayletRecommendAbtest;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRSStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRecomFeedbackExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.StyleConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractOuterIconExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionMobFix;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchInteractionStickersWhitelistSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchTriggerLineConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchTriggerLineConfigSettings;
import com.ss.android.ugc.aweme.search.ai.ab.TopOneChatClickActionExp;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAIGenerateHolderService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiCardPreloadEnableExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTextMarkdownPreInitExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAIGenerateHolderService;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfig;
import com.ss.android.ugc.aweme.search.components.absettings.SearchAutoPlayConfigExperiment;
import com.ss.android.ugc.aweme.search.components.monitor.DetailChannelLogHandler;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicCardCheckSwitch;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchDynamicMonitorSampleDrop;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchLynxCardTemplateDowngradeConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchChapterTitleClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchChapterTitleShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchChapterTitleSlideMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.mute.SearchMutePresenter;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchGeneralForceOnlyLynxTemplatePreloadExp;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxEnvReuseExp;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchLynxTemplatePreloadEnableExp;
import com.ss.android.ugc.aweme.search.optimize.ab.SearchTemplateBundleSceneExp;
import com.ss.android.ugc.aweme.search.optimize.preload.SearchPreloadLynxRawData;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.ECSearchPreloadMonitorExp;
import com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadMonitorExp;
import com.ss.android.ugc.aweme.search.performance.SearchImageLoadDelayAB;
import com.ss.android.ugc.aweme.search.performance.async.SearchLynxForbidModify;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.CloseInnerRerankInDeconstruct;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisualCardPreloadExperiment;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchBmpPreviewOpt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.settings.EcSearchResultCostOptV3;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import com.ss.android.ugc.aweme.settings.SearchCommodityLynxRenderConfig;
import com.ss.android.ugc.aweme.settings.SearchCommodityLynxRenderStrategy;
import com.ss.android.ugc.aweme.settings.SearchPrefetchBlackListSettings;
import com.ss.android.ugc.aweme.settings.SearchTabJumpKeywordFixConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.abtest.XSearchListClearPoolAb;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.cachalot.common.abtest.experiment.CachalotReplaceRefreshExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2RefreshWhenPatchExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2RemoveNotifyWhenDeleteExperimentV2;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ReorderScrollWhenPatchExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumePlayAfterAckExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumePlayAfterAckOptExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumePlayAfterPatchExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumePlayWhenNotBriefExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumeStatusWhenPatchUpdateExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ScrollWhenAckWithoutJudgeExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ScrollWhenCckExperiment;
import com.ss.ugc.android.cachalot.core.ab.StaggerFlattenLayoutInfoOptimize;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class AFLambdaS319S0000000_21 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(657);
    public final int $t;

    public static AFLambdaS319S0000000_21 get$arr$(int i) {
        AFLambdaS319S0000000_21 aFLambdaS319S0000000_21 = (AFLambdaS319S0000000_21) arr$.get(i);
        if (aFLambdaS319S0000000_21 != null) {
            return aFLambdaS319S0000000_21;
        }
        arr$.compareAndSet(i, null, new AFLambdaS319S0000000_21(i));
        return (AFLambdaS319S0000000_21) arr$.get(i);
    }

    public static final Object invoke$268(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return "single";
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SearchGeneralPitayaAsyncConfigEpt.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new int[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new InterfaceC320050CZs() { // from class: X.0ZFZ
            @Override // X.InterfaceC320050CZs
            public final void LIZ(String serviceName, Map<String, ? extends Object> category, Map<String, ? extends Object> metric, Map<String, ? extends Object> extraLog) throws JSONException {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metric, "metric");
                Intrinsics.checkNotNullParameter(extraLog, "extraLog");
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, ? extends Object> entry : category.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, ? extends Object> entry2 : metric.entrySet()) {
                    jSONObject2.put(entry2.getKey(), entry2.getValue());
                }
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, ? extends Object> entry3 : extraLog.entrySet()) {
                    jSONObject3.put(entry3.getKey(), entry3.getValue());
                }
                ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, ? extends Object> entry4 : category.entrySet()) {
                    jSONObject4.put(entry4.getKey(), entry4.getValue());
                }
                for (Map.Entry<String, ? extends Object> entry5 : metric.entrySet()) {
                    jSONObject4.put(entry5.getKey(), entry5.getValue());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(serviceName, jSONObject4, "com.ss.ugc.android.cachalot.common.monitor.utils.DefaultMonitorDelegate", "com.ss.ugc.android.cachalot.common.monitor.utils.DefaultMonitorDelegate", "monitorEvent", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "0");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.FALSE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS319S0000000_21(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new PlayStatusHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C868720Xvn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C880600YZr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new InterfaceC877200YMp() { // from class: X.0YNb
            @Override // X.InterfaceC877200YMp
            public final void LIZ(View view, SearchAggregateCommodity data, Function1<? super C877190YMo, Unit> withParams) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(withParams, "withParams");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875950YHu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1074350dxG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LynxCardLoadDurationHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C877980YPp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875950YHu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C891130Yqq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C860710Xis();
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new AtomicInteger(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new VideoPostingHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LynxCardLoadDurationHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C877980YPp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875950YHu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsJVMKt.setOf("url");
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0Y9M(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new RecyclerView.ItemDecoration() { // from class: X.05Uw
            public final int a = 8;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.left = DuxUnitExtensionKt.dp2px(this.a);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LynxCardLoadDurationHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C877980YPp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C868720Xvn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new RecyclerView.ItemDecoration() { // from class: X.0Ygx
            public final int a;

            {
                int cellRowSpace;
                SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
                if (config != null) {
                    cellRowSpace = config.getCellRowSpace();
                } else {
                    cellRowSpace = 12;
                }
                this.a = cellRowSpace;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.bottom = DuxUnitExtensionKt.dp2px(this.a);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C860710Xis();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C868720Xvn();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1074350dxG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return DetailFeedServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return C1IUN.LIZJ.LLLLZI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new MobForAmpleShowManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return ForestLoader.INSTANCE.getDefault();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return JXBrandExposeServiceImpl.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0ZAH();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SearchMutePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C930860aDp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C930860aDp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return C0Y5K.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return C0Y5K.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new InterfaceC1324110kS6() { // from class: X.0Xy8
            @Override // X.InterfaceC1324110kS6
            public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1324110kS6
            public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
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

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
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

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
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

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
                C783850UiC c783850UiC2 = ListenAwemePlayerMonitor.LIZ;
                if (c783850UiC2 != null && c783850UiC2.LIZIZ - System.currentTimeMillis() < PageSessionHandleDelay.DEFAULT) {
                    return;
                }
                EnsureManager.ensureNotReachHere(new Throwable("listen_aweme_pause_accidentally"));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0YSU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875950YHu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C891130Yqq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new PlayStatusHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C883120Ydv(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0Y4M(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new DetailChannelLogHandler(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1074350dxG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ContextProviderFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Keva.getRepo("ug_behavior_postback_helper");
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new InterfaceC863310Xn4() { // from class: X.0Xz8
            @Override // X.InterfaceC863310Xn4
            public final void LIZJ(C870730Xz2 data) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String str3;
                String aid;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleSlideMobEvent searchChapterTitleSlideMobEvent = new SearchChapterTitleSlideMobEvent();
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleSlideMobEvent.LJJIJIIJI(str);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleSlideMobEvent.LJJI("chapter_type", chapterType);
                searchChapterTitleSlideMobEvent.LJJLIIJ(Integer.valueOf(data.LJFF));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIILJJIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleSlideMobEvent.LJJLIIIJ(str2);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleSlideMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJIIL;
                } else {
                    str3 = null;
                }
                searchChapterTitleSlideMobEvent.LJJLL(str3);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleSlideMobEvent.LJLI(aid);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    str4 = itemMobParam4.LJFF;
                } else {
                    str4 = null;
                }
                searchChapterTitleSlideMobEvent.LJJZ(str4);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str5 = itemMobParam5.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleSlideMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleSlideMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleSlideMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleSlideMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleSlideMobEvent.post();
            }

            @Override // X.InterfaceC863310Xn4
            public final void LIZ(C870730Xz2 data, String buttonType) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String aid;
                String str3;
                Integer numValueOf;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleShowMobEvent searchChapterTitleShowMobEvent = new SearchChapterTitleShowMobEvent();
                if (StringsKt__StringsKt.isBlank(buttonType)) {
                    buttonType = "chapter_title";
                }
                searchChapterTitleShowMobEvent.LJJI("button_type", buttonType);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleShowMobEvent.LJJI("chapter_type", chapterType);
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleShowMobEvent.LJJIJIIJI(str);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleShowMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleShowMobEvent.LJJLL(str2);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleShowMobEvent.LJLI(aid);
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJFF;
                } else {
                    str3 = null;
                }
                searchChapterTitleShowMobEvent.LJJZ(str3);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    numValueOf = Integer.valueOf(itemMobParam4.LJIIZILJ);
                } else {
                    numValueOf = null;
                }
                searchChapterTitleShowMobEvent.LJJLIIJ(numValueOf);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str4 = itemMobParam5.LJIILJJIL;
                } else {
                    str4 = null;
                }
                searchChapterTitleShowMobEvent.LJJLIIIJ(str4);
                ItemMobParam itemMobParam6 = data.LIZJ;
                if (itemMobParam6 != null) {
                    str5 = itemMobParam6.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleShowMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleShowMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleShowMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleShowMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleShowMobEvent.post();
            }

            @Override // X.InterfaceC863310Xn4
            public final void LIZIZ(C870730Xz2 data, String buttonType) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String str3;
                String aid;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleClickMobEvent searchChapterTitleClickMobEvent = new SearchChapterTitleClickMobEvent();
                if (StringsKt__StringsKt.isBlank(buttonType)) {
                    buttonType = "chapter_title";
                }
                searchChapterTitleClickMobEvent.LJJI("button_type", buttonType);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleClickMobEvent.LJJI("chapter_type", chapterType);
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleClickMobEvent.LJJIJIIJI(str);
                searchChapterTitleClickMobEvent.LJJLIIJ(Integer.valueOf(data.LJFF));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIILJJIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleClickMobEvent.LJJLIIIJ(str2);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleClickMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJIIL;
                } else {
                    str3 = null;
                }
                searchChapterTitleClickMobEvent.LJJLL(str3);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleClickMobEvent.LJLI(aid);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    str4 = itemMobParam4.LJFF;
                } else {
                    str4 = null;
                }
                searchChapterTitleClickMobEvent.LJJZ(str4);
                String chapterIndex = String.valueOf(data.LJFF);
                Intrinsics.checkNotNullParameter(chapterIndex, "chapterIndex");
                searchChapterTitleClickMobEvent.LJJI("chapter_index", chapterIndex);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str5 = itemMobParam5.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleClickMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleClickMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleClickMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleClickMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleClickMobEvent.post();
                data.LJII = -1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new InterfaceC863310Xn4() { // from class: X.0Xz9
            @Override // X.InterfaceC863310Xn4
            public final void LIZJ(C870730Xz2 data) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String str3;
                String aid;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleSlideMobEvent searchChapterTitleSlideMobEvent = new SearchChapterTitleSlideMobEvent();
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleSlideMobEvent.LJJIJIIJI(str);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleSlideMobEvent.LJJI("chapter_type", chapterType);
                searchChapterTitleSlideMobEvent.LJJLIIJ(Integer.valueOf(data.LJFF));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIILJJIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleSlideMobEvent.LJJLIIIJ(str2);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleSlideMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJIIL;
                } else {
                    str3 = null;
                }
                searchChapterTitleSlideMobEvent.LJJLL(str3);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleSlideMobEvent.LJLI(aid);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    str4 = itemMobParam4.LJFF;
                } else {
                    str4 = null;
                }
                searchChapterTitleSlideMobEvent.LJJZ(str4);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str5 = itemMobParam5.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleSlideMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleSlideMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleSlideMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleSlideMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleSlideMobEvent.post();
            }

            @Override // X.InterfaceC863310Xn4
            public final void LIZ(C870730Xz2 data, String buttonType) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String aid;
                String str3;
                Integer numValueOf;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleShowMobEvent searchChapterTitleShowMobEvent = new SearchChapterTitleShowMobEvent();
                if (StringsKt__StringsKt.isBlank(buttonType)) {
                    buttonType = "note_chapter_title";
                }
                searchChapterTitleShowMobEvent.LJJI("button_type", buttonType);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleShowMobEvent.LJJI("chapter_type", chapterType);
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleShowMobEvent.LJJIJIIJI(str);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleShowMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleShowMobEvent.LJJLL(str2);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleShowMobEvent.LJLI(aid);
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJFF;
                } else {
                    str3 = null;
                }
                searchChapterTitleShowMobEvent.LJJZ(str3);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    numValueOf = Integer.valueOf(itemMobParam4.LJIIZILJ);
                } else {
                    numValueOf = null;
                }
                searchChapterTitleShowMobEvent.LJJLIIJ(numValueOf);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str4 = itemMobParam5.LJIILJJIL;
                } else {
                    str4 = null;
                }
                searchChapterTitleShowMobEvent.LJJLIIIJ(str4);
                ItemMobParam itemMobParam6 = data.LIZJ;
                if (itemMobParam6 != null) {
                    str5 = itemMobParam6.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleShowMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleShowMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleShowMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleShowMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleShowMobEvent.post();
            }

            @Override // X.InterfaceC863310Xn4
            public final void LIZIZ(C870730Xz2 data, String buttonType) {
                ShortAnswer shortAnswer;
                String str;
                String str2;
                String str3;
                String aid;
                String str4;
                String str5;
                int i;
                int i2;
                String contentText;
                VideoAbstract videoAbstract;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(buttonType, "buttonType");
                Aweme aweme = data.LIZLLL;
                String answerText = null;
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                SearchChapterTitleClickMobEvent searchChapterTitleClickMobEvent = new SearchChapterTitleClickMobEvent();
                if (StringsKt__StringsKt.isBlank(buttonType)) {
                    buttonType = "note_chapter_title";
                }
                searchChapterTitleClickMobEvent.LJJI("button_type", buttonType);
                String chapterType = C874000YAh.LIZ(data.LIZLLL);
                Intrinsics.checkNotNullParameter(chapterType, "chapterType");
                searchChapterTitleClickMobEvent.LJJI("chapter_type", chapterType);
                ItemMobParam itemMobParam = data.LIZJ;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                searchChapterTitleClickMobEvent.LJJIJIIJI(str);
                searchChapterTitleClickMobEvent.LJJLIIJ(Integer.valueOf(data.LJFF));
                ItemMobParam itemMobParam2 = data.LIZJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJIILJJIL;
                } else {
                    str2 = null;
                }
                searchChapterTitleClickMobEvent.LJJLIIIJ(str2);
                Lazy lazy = SearchCardMobHelper.LIZ;
                searchChapterTitleClickMobEvent.LJJIJIL(SearchCardMobHelper.LIZJ(data.LIZLLL));
                ItemMobParam itemMobParam3 = data.LIZJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJIIL;
                } else {
                    str3 = null;
                }
                searchChapterTitleClickMobEvent.LJJLL(str3);
                Aweme aweme2 = data.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                searchChapterTitleClickMobEvent.LJLI(aid);
                ItemMobParam itemMobParam4 = data.LIZJ;
                if (itemMobParam4 != null) {
                    str4 = itemMobParam4.LJFF;
                } else {
                    str4 = null;
                }
                searchChapterTitleClickMobEvent.LJJZ(str4);
                String chapterIndex = String.valueOf(data.LJFF);
                Intrinsics.checkNotNullParameter(chapterIndex, "chapterIndex");
                searchChapterTitleClickMobEvent.LJJI("chapter_index", chapterIndex);
                ItemMobParam itemMobParam5 = data.LIZJ;
                if (itemMobParam5 != null) {
                    str5 = itemMobParam5.LJIIL;
                } else {
                    str5 = null;
                }
                searchChapterTitleClickMobEvent.LJJJI(str5);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                }
                int i3 = 0;
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                String strValueOf = String.valueOf(i ^ 1);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                searchChapterTitleClickMobEvent.LJ("has_summary_answer", strValueOf, c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                searchChapterTitleClickMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer != null) {
                    i3 = 1;
                }
                searchChapterTitleClickMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                searchChapterTitleClickMobEvent.post();
                data.LJII = -1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C863560XnT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return DetailFeedServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1073260dvV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1073260dvV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeCollectEventDispatcherServiceImp.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return RouteMonitor.LJJJJLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new SparseIntArray();
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new PagerSnapAlignHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new PagerSnapAlignHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new PagerSnapAlignHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C885510Yhm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C900700ZEz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C900700ZEz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return false;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C881170Yam(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_quality_comment_desc_line", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_chapter_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SearchDulRecommendCardConfigExp.LIZIZ().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int i = SearchImageCacheKeyExp.LIZ;
        int i2 = SearchImageCacheKeyExp.LIZ;
        boolean z = true;
        if (i2 != 1 && i2 != 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_mix_video_card_ui_style_fix_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_search_stagger_recom_show_moment_bugfix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_search_video_sharp", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_search_client_tags_report", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchTools.LIZ;
        return Integer.valueOf(SearchTools.LJIILLIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            return searchEnterParamLLIIIILZ.getEnterSearchFrom();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C879670YWc((int) C938603ev.LIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C879670YWc((int) C938603ev.LIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf((int) C938603ev.LIZ(4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNull(application);
        return NativeProviderFactory.providerNativeStorage(application);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int i;
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            i = 4;
        } else {
            i = 12;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!DoubleColumnBridgeLazyLoad.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ExperimentBridgeLazyLoad.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ReloadTemplateEventCache.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return LiveOuterService.LLLLLLIL().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (DoubleColumnExperienceOptimize.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_video_continue_tag_settings", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C10838045p(UnitUtils.dp2px(2.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C869560Xx9(UnitUtils.dp2px(2.0d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        DetailFeedCommerceService.LIZIZ().LIZ();
        return C0LN6.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(AdSearchPitayaReRankClientAB.LIZ().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchTools.LIZ;
        return Integer.valueOf(SearchDensityTool.LIZ(40));
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        double d;
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            d = 4;
        } else {
            d = 8.0d;
        }
        return Double.valueOf(d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            return iCommercialFlowFeedServiceLIZ.LJIILLIIL();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        double d;
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            d = 4;
        } else {
            d = 8.0d;
        }
        return Double.valueOf(d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Gson gson = GsonHolder.LIZIZ().getGson();
        if (gson == null) {
            return new Gson();
        }
        return gson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C1074360dxH("search_image", 9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_experience_image_attr", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(!SearchIterationCodeSettings.LIZIZ("fix_search_inner_rerank_anchor_video_enable"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(!SearchIterationCodeSettings.LIZIZ("fix_search_inner_rerank_anchor_video_enable"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875850YHk((int) C938603ev.LIZ(8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C875850YHk((int) C938603ev.LIZ(6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return CommercializeGlueService.LJJIFFI().LJII();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (LifeVideoSearchAutoPlayConfig) LifeServiceSearchVideoTabAutoplayConfig.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (GroupBuySearchAutoPlayConfigModel) GroupBuySearchAutoPlayConfig.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_enter_mix_detail_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Float.valueOf(C938603ev.LIZ(15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Float.valueOf(C938603ev.LIZ(38));
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Float.valueOf(C938603ev.LIZ(56));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_search_reply_show_opt_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("story_waterfall_caption_fix_last_line", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new d0(0.0f, 1.0f, 150);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C870730Xz2(new ArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchTools.LIZ;
        return Float.valueOf(120 * SearchDensityTool.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(DimensUtilKt.LIZIZ(44));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(DimensUtilKt.LIZIZ(3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(DimensUtilKt.LIZIZ(5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(DimensUtilKt.LIZIZ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_search_at_click_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_dynamic_divider_fix_for_cdn_status", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_ratio_view_holder_bottom", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_inter_prefetch_timing_non_feed", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("enable_rank_from_server_first", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("search_player_core_resume_not_pause", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchAiApi.LIZ;
        return SearchApi.LIZJ("https://so-landing.douyin.com");
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            return searchEnterParamLLIIIILZ.getEnterSearchFrom();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_ad_debug_info_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_firstframe_cb", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (SearchAutoPlayConfig) SearchAutoPlayConfigExperiment.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_ad_opt_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(!SearchIterationCodeSettings.LIZIZ("fix_search_user_card_lynx_video_cannot_pause"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        if (C3270018n.LIZ) {
            return new CopyOnWriteArraySet();
        }
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        if (C3270018n.LIZ) {
            return new CopyOnWriteArraySet();
        }
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        if (C3270018n.LIZ) {
            return new CopyOnWriteArraySet();
        }
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if ((DynamicCardCheckSwitch.LIZ & 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if ((DynamicCardCheckSwitch.LIZ & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return LiveOuterService.LLLLLLIL().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        if (SearchDynamicMonitorSampleDrop.LIZ("search_element_performance")) {
            return null;
        }
        return new C877980YPp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("poi_lynx_layout_provider_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_mix_bottom_bar_config_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("lynx_data_size_report_exp", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("native_data_size_report_exp", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C873200Y7f c873200Y7f = new C873200Y7f();
        c873200Y7f.LJI = TeaAgent.getServerDeviceId();
        return c873200Y7f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = C230000nv.LIZ;
        return Boolean.valueOf(C230000nv.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_lynx_ug_route_out", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C0YW7 c0yw7 = new C0YW7();
        c0yw7.LIZLLL = 20L;
        return c0yw7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchTools.LIZ;
        return LayoutInflater.from(SearchTools.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fix_search_list_crash", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(MusicSettings.LIZIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!XSearchListClearPoolAb.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("cachalot_card_map_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"scroll", "scrolltoactive", "scrolltobounce"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("load_more_delay_frame_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Gson gson = CachalotEventServiceImpl.LJ().gson();
        if (gson == null) {
            return new Gson();
        }
        return gson;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_album_lynx_card_mute_fix", 31744, 1);
        Lazy lazy = SearchAlbumLynxCardMuteFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_shield_anchor", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_album_shield_anchor", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_album_grid_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_double_column_image_innerflow", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_outer_silence", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_style", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_album_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_style_v2_mob_bugfix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_album_title_action", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_dynamic_default", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_cachalot_list_model_leak_optimize", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchCardDelayConfig searchCardDelayConfig = SearchCardDelayExperiment.LIZ;
        SearchCardDelayConfig searchCardDelayConfig2 = (SearchCardDelayConfig) aBManager.getValueSafely(true, "search_video_card_delay", 31744, SearchCardDelayConfig.class, searchCardDelayConfig);
        if (searchCardDelayConfig2 != null) {
            return searchCardDelayConfig2;
        }
        return searchCardDelayConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C885940YiT c885940YiT = SearchClickRecomOptExp.LIZ;
        C885940YiT c885940YiT2 = (C885940YiT) aBManager.getValueSafely(true, "search_click_recom_opt", 31744, C885940YiT.class, c885940YiT);
        if (c885940YiT2 == null) {
            C885940YiT c885940YiT3 = SearchClickRecomOptExp.LIZ;
            return c885940YiT;
        }
        return c885940YiT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchCommodityLynxViewAsyncCardListSettings.LIZ;
        return (SearchCommodityLynxViewAsyncConfig) aBManager.getValueSafely(true, "ecom_search_list_lynx_async_card_list", 31744, SearchCommodityLynxViewAsyncConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_drawable_cache", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C886670Yje c886670Yje = SearchDulRecommendCardConfigExp.LIZ;
        C886670Yje c886670Yje2 = (C886670Yje) aBManager.getValueSafely(true, "search_dul_recom_card_config", 31744, C886670Yje.class, c886670Yje);
        if (c886670Yje2 == null) {
            C886670Yje c886670Yje3 = SearchDulRecommendCardConfigExp.LIZ;
            return c886670Yje;
        }
        return c886670Yje2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C886890Yk0 c886890Yk0 = SearchDulRecommendCardConfigExpTest.LIZ;
        C886890Yk0 c886890Yk02 = (C886890Yk0) aBManager.getValueSafely(true, "search_dul_recom_card_config_test", 31744, C886890Yk0.class, c886890Yk0);
        if (c886890Yk02 == null) {
            C886890Yk0 c886890Yk03 = SearchDulRecommendCardConfigExpTest.LIZ;
            return c886890Yk0;
        }
        return c886890Yk02;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bullet_guarantee_type", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_fix_auto_play", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_enable_preserve_data", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_exactly_height_mob", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_exactly_height_report_loc_ab", 31744, 0);
        Lazy lazy = SearchExactlyHeightReportLocAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_group_buy_without_logging_location_opt", 31744, false);
        Lazy lazy = SearchGroupBuyWithoutLoggingLocationOptExp.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hot_spot_three_tab_auto_play_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hot_spot_three_tab_ugc_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        int i = SearchImageCacheKeyExp.LIZ;
        int i2 = SearchImageCacheKeyExp.LIZ;
        if (i2 != 2 && i2 != 3) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_init_index_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_item_params_weak_map_remove_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_fix_auto_play_2", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_leak_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_trigger_load_more_fix_span_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_lynx_card_active_event_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_lynx_card_switch_tab_inactive_event_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Lazy lazy = SearchMixLightModeUiUpdateExperiment.LIZ;
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_feed_style", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SearchMixMultiSwitchBottomBarConfig searchMixMultiSwitchBottomBarConfig = SearchMixMultiSwitchBottomBarExperiment.LIZ;
        ABManager aBManager = ABManager.getInstance();
        SearchMixMultiSwitchBottomBarConfig searchMixMultiSwitchBottomBarConfig2 = SearchMixMultiSwitchBottomBarExperiment.LIZ;
        SearchMixMultiSwitchBottomBarConfig searchMixMultiSwitchBottomBarConfig3 = (SearchMixMultiSwitchBottomBarConfig) aBManager.getValueSafely(true, "double_column_bottom_button_ab", 31744, SearchMixMultiSwitchBottomBarConfig.class, searchMixMultiSwitchBottomBarConfig2);
        if (searchMixMultiSwitchBottomBarConfig3 != null) {
            return searchMixMultiSwitchBottomBarConfig3;
        }
        return searchMixMultiSwitchBottomBarConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if ((!MuteModeService.LIZIZ.LIZIZ() || !SearchMuteExperiment.LIZIZ()) && !SearchMuteExperiment.LIZJ()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_fix_resume_no_player", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (((Number) SearchMuteExperiment.LIZIZ.getValue()).intValue() != 1 || !SearchMuteExperiment.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (((Number) SearchMuteExperiment.LIZIZ.getValue()).intValue() == 2 && SearchMuteExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_mute_ability", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_optimize_bug_fix_2940", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_outer_long_press_add_playback_rate", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_padding_horizontal_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_search_param_extra", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_recom_word_show_delay", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_single_video_aweme_patch_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_fix_vm", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_waterfall_recom_card_animation_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_search_waterfall_recommend_words", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_waterfall_recom_card_trigger_delay_time", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_dynamic_sync", 31744, true);
        Lazy lazy = SearchSyncDataProcess.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_video_card_texttag_dismiss", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchTemplatePreloadConfig searchTemplatePreloadConfig = SearchTemplatePreloadConfigExperiment.LIZ;
        SearchTemplatePreloadConfig searchTemplatePreloadConfig2 = (SearchTemplatePreloadConfig) aBManager.getValueSafely(true, "search_preload_schema_config", 31744, SearchTemplatePreloadConfig.class, searchTemplatePreloadConfig);
        if (searchTemplatePreloadConfig2 == null) {
            SearchTemplatePreloadConfig searchTemplatePreloadConfig3 = SearchTemplatePreloadConfigExperiment.LIZ;
            return searchTemplatePreloadConfig;
        }
        return searchTemplatePreloadConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_preload", 31744, false);
        Lazy lazy = SearchTemplatePreloadSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_live_data_opt", 31744, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$160(kotlin.jvm.internal.AFLambdaS319S0000000_21 r3) {
        /*
            boolean r0 = X.C860140Xhx.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "search_ui_quality_native_card"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r3.getIntValue(r2, r1, r0, r2)
            if (r0 != r2) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L1a:
            r2 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS319S0000000_21.invoke$160(kotlin.jvm.internal.AFLambdaS319S0000000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_personal_search_btn", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_user_profile_enter_from_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_video_auto_play_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("search_video_repeat_play_fix", 1);
        SearchVideoRepeatPlayFix.INSTANCE.getClass();
        if (intValue != SearchVideoRepeatPlayFix.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("video_card_enter_detail_enter_from", 1);
        VideoCardEnterDetailEnterFrom.INSTANCE.getClass();
        if (intValue != VideoCardEnterDetailEnterFrom.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_search_show_tag", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "view_module_no_reflect_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_method_alignment", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_webview_thread_check", 31744, true);
        Lazy lazy = WebviewThreadCheckAb.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bullet_guarantee_commodity", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_qucik_video_comment_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_ecommerce_lynx_card", 31744, 0);
        Lazy lazy = SearchEcommerceLynxCardExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quick_view_cb_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0YR7((int) C938603ev.LIZ(8), (int) C938603ev.LIZ(10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C0YR7((int) C938603ev.LIZ(8), (int) C938603ev.LIZ(12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        PhotoVideoDetailFirstPerfAB.FirstPerfConfig firstPerfConfig = PhotoVideoDetailFirstPerfAB.LIZ;
        PhotoVideoDetailFirstPerfAB.FirstPerfConfig firstPerfConfig2 = (PhotoVideoDetailFirstPerfAB.FirstPerfConfig) aBManager.getValueSafely(true, "PhotoVideoDetailFirstPerfAB", 31744, PhotoVideoDetailFirstPerfAB.FirstPerfConfig.class, firstPerfConfig);
        if (firstPerfConfig2 == null) {
            PhotoVideoDetailFirstPerfAB.FirstPerfConfig firstPerfConfig3 = PhotoVideoDetailFirstPerfAB.LIZ;
            return firstPerfConfig;
        }
        return firstPerfConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_slides_music_leak_fix", 31744, 1);
        Lazy lazy = SearchSlidesMusicLeakFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_search_longpress_view_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        List list;
        SettingsManager settingsManager = SettingsManager.getInstance();
        List<String> list2 = ECSearchLynxCardFixMarginSettings.LIZ;
        Object[] objArr = (Object[]) settingsManager.getValueSafely("ec_search_lynx_card_fix_margin", String[].class, null);
        if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
            return list;
        }
        List<String> list3 = ECSearchLynxCardFixMarginSettings.LIZ;
        return ECSearchLynxCardFixMarginSettings.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ISearchAIGenerateHolderService.LIZ.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAIGenerateHolderService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAIGenerateHolderService) serviceFromMap;
        }
        return SearchAIGenerateHolderService.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        PreloadViewPool<View> preloadViewPool = SearchLynxAndroidViewPreload.LIZ;
        PreloadViewPool<View> preloadViewPool2 = SearchLynxAndroidViewPreload.LIZ;
        if (preloadViewPool2 != null) {
            synchronized (preloadViewPool2) {
                ((Map) preloadViewPool2.LIZ.getValue()).clear();
            }
        }
        SearchLynxAndroidViewPreload.LJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_search_video_continue_play_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = BulletPerformanceExperiment.LIZ;
        return (Map) aBManager.getValueSafely(true, "search_bullet_performance_core_trace", 31744, Map.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("change_theme_settings", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_lynx_preset_width_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_lynx_use_piper_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchExperienceLynxAsyncRender.Config config = SearchExperienceLynxAsyncRender.LIZ;
        SearchExperienceLynxAsyncRender.Config config2 = (SearchExperienceLynxAsyncRender.Config) aBManager.getValueSafely(true, "search_experience_lynx_async_render", 31744, SearchExperienceLynxAsyncRender.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("search_experience_lynx_async_cachalot", true);
        Lazy lazy = SearchExperienceLynxAsyncRenderCachalotTrigger.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_search_lynx_card_load_duration_v2", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_video_continue_play_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchPoiLynxAsyncRender.Config config = SearchPoiLynxAsyncRender.LIZ;
        SearchPoiLynxAsyncRender.Config config2 = (SearchPoiLynxAsyncRender.Config) aBManager.getValueSafely(true, "search_poi_lynx_async_render", 31744, SearchPoiLynxAsyncRender.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "single_video_async_create_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_lynx_thread_strategy", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_search_video_continue_play_check_ab", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "show_search_recom_words_when_stagger", 31744, 1);
        Lazy lazy = SearchStaggerCardRecomWordsExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "double_column_experience_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (DoubleColumnExperienceOptimize.LIZ() != 1 && !DoubleColumnExperienceOptimize.LIZIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_card_status_trigger_video_tab_opt", 31744, 0);
        Lazy lazy = SearchCardStatusTriggerVideoTabOptExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_general_search_dsl_simplify", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_card_layout_inflate_optimize", 31744, 0);
        Lazy lazy = SearchMixVideoCardLayoutInflateOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_mix_video_view_holder_other_optimize", 31744, 1);
        Lazy lazy = SearchMixVideoViewHolderOtherOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_pic_anim_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_related_card_fit_pad", 31744, 1);
        Lazy lazy = SearchRelatedCardFitPadExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_request_layout_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_stagger_recommend_quick", 31744, 0);
        Lazy lazy = SearchStaggerRecommendQuickExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "delete_item_dont_use_safe_event_bus_wrapper", 31744, 1);
        Lazy lazy = DeleteItemDontUseSafeEventBusWrapper.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        IKVStore iKVStore = SearchGeneralPitayaFeatureService.LIZIZ;
        if (GeneralSearchLoadmoreReRankExperiment.LIZIZ() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && !PrivacySearchManager.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Long.valueOf((long) (SearchMixMultiSwitchBottomBarExperiment.LIZ().getButtonReshowTime() * 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_poi_weak_style_anchor_mob_fix", 31744, 1);
        Lazy lazy = PoiWeakStyleAnchorMobFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("page_config_user_common", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (Map) ABManager.getInstance().getValueSafely(true, "search_dynamic_component_preload_config", 31744, Map.class, PreloadDynamicComponentAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C889940Yov c889940Yov = C889700YoX.LIZ;
        int iLIZ = (int) C938603ev.LIZ(C889700YoX.LIZ.LIZJ());
        return Integer.valueOf(((ScreenUtils.getScreenWidth() - (iLIZ * 2)) - ((iLIZ / 2) * 2)) / 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_slides_need_mute", 31744, 1);
        Lazy lazy = SearchSlidesNeedMute.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "experience_add_long_press_feedback", 31744, 1);
        Lazy lazy = ExperienceAddLongPressFeedBack.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_experience_vertical_show_create_time", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cachalot_mix_card_force_layout", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "cachalot_disable_recom_block", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_keyword_use_module_context", 31744, 1);
        Lazy lazy = SearchKeywordUseModuleContext.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_slides_need_mute_v2", 31744, 1);
        Lazy lazy = SearchSlidesNeedMuteV2.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        StyleConfig styleConfig = PopularRecommendCardStyle.LIZ;
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, PopularRecommendCardStyle.LIZ.getTitleWordsMargin(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "chunk_2_Interrupter_bind_receive_patch", 31744, 0);
        Lazy lazy = ChunkInterrupterBindExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_correct_view_appbar_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "forecast_requestId_opt", 31744, 0);
        Lazy lazy = ForecastRequestIdOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "ack_requestId_opt", 31744, 0);
        Lazy lazy = PatchRequestIdOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_tab_loading_config", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fusion_card_rank_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchListLynxPreBindConfig.LIZ;
        PreBindConfig preBindConfig = (PreBindConfig) aBManager.getValueSafely(true, "search_list_lynx_pre_render_settings", 31744, PreBindConfig.class, null);
        if (preBindConfig == null) {
            Lazy lazy2 = SearchListLynxPreBindConfig.LIZ;
            return null;
        }
        return preBindConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchPoiSmartLoadmoreConfig.LIZ;
        SmartLoadmoreConfig smartLoadmoreConfig = (SmartLoadmoreConfig) aBManager.getValueSafely(true, "search_poi_smart_loadmore_config", 31744, SmartLoadmoreConfig.class, null);
        if (smartLoadmoreConfig == null) {
            Lazy lazy2 = SearchPoiSmartLoadmoreConfig.LIZ;
            return null;
        }
        return smartLoadmoreConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "status_view_opt", 31744, 1);
        Lazy lazy = StatusViewOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "use_search_server_pre_loadmore_config", 31744, false);
        Lazy lazy = UseSearchServerPreLoadmoreConfig.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "mix_search_rerank_anchor_clear", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_detail_back_anchor_ab", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "live_delete_card_use_index", 31744, 0);
        Lazy lazy = LiveDeleteCardUseIndex.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "poi_optimize_async_bind", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "request_layout_after_delete_item", 31744, 1);
        Lazy lazy = RequestLayoutAfterDeleteItem.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "fix_search_event_search_id", 31744, 0);
        Lazy lazy = SearchIdFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_tacker_general_search_deepest_card_precent", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_result_screenshot_config", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_card_preload_interrupt_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_loading_status_fix_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "top_one_expand_layout_preload", 31744, 0);
        Lazy lazy = TopOneExpandViewLayoutPreloadAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_mix_live_search_id_fix", 31744, 1);
        Lazy lazy = SearchMivLiveSearchIdFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        GroupBuySearchAutoPlayConfigModel groupBuySearchAutoPlayConfigModel = GroupBuySearchAutoPlayConfig.LIZ;
        GroupBuySearchAutoPlayConfigModel groupBuySearchAutoPlayConfigModel2 = (GroupBuySearchAutoPlayConfigModel) aBManager.getValueSafely(true, "group_buy_search_autoplay_config", 31744, GroupBuySearchAutoPlayConfigModel.class, groupBuySearchAutoPlayConfigModel);
        if (groupBuySearchAutoPlayConfigModel2 == null) {
            GroupBuySearchAutoPlayConfigModel groupBuySearchAutoPlayConfigModel3 = GroupBuySearchAutoPlayConfig.LIZ;
            return groupBuySearchAutoPlayConfigModel;
        }
        return groupBuySearchAutoPlayConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        LifeVideoSearchAutoPlayConfig lifeVideoSearchAutoPlayConfig = LifeServiceSearchVideoTabAutoplayConfig.LIZ;
        LifeVideoSearchAutoPlayConfig lifeVideoSearchAutoPlayConfig2 = (LifeVideoSearchAutoPlayConfig) aBManager.getValueSafely(true, "life_service_search_video_tab_autoplay_config", 31744, LifeVideoSearchAutoPlayConfig.class, lifeVideoSearchAutoPlayConfig);
        if (lifeVideoSearchAutoPlayConfig2 == null) {
            LifeVideoSearchAutoPlayConfig lifeVideoSearchAutoPlayConfig3 = LifeServiceSearchVideoTabAutoplayConfig.LIZ;
            return lifeVideoSearchAutoPlayConfig;
        }
        return lifeVideoSearchAutoPlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int cellColumSpace;
        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
        if (config != null) {
            cellColumSpace = config.getCellColumSpace();
        } else {
            cellColumSpace = 12;
        }
        return Float.valueOf(C938603ev.LIZ(cellColumSpace));
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int left;
        DistanceConfig cardMargin;
        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
        if (config != null && (cardMargin = config.getCardMargin()) != null) {
            left = cardMargin.getLeft();
        } else {
            left = 16;
        }
        return Float.valueOf(C938603ev.LIZ(left));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Float.valueOf((ScreenUtils.getScreenWidth() / 2) - C938603ev.LIZ(40));
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("music_settings_search_result_show_duration", 61));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = 1;
        if (ABManager.getInstance().getIntValue(true, "music_ranklist_style", 31744, 1) != 0) {
            intValue = ABManager.getInstance().getIntValue(true, "music_ranklist_style", 31744, 1);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chunk_2_msg_record_config", 31744, 0);
        Lazy lazy = SearchChunk2MsgRecordExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_poi_popular_recommend_penetrateparam_fix", 31744, 0);
        Lazy lazy = SearchPoiPopularRecommendPenetrateFixExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_longpress_entrance_general_search", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "vision_search_longpress_entrance_video_search", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "open_collect_btn", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("search_video_card_observe_earphone_fix", 1);
        SearchVideoCardObserveEarPhoneFix.LIZ.getClass();
        if (intValue != SearchVideoCardObserveEarPhoneFix.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchAutoPlayConfig searchAutoPlayConfig = SearchLiveAutoPlayConfigExperiment.LIZ;
        SearchAutoPlayConfig searchAutoPlayConfig2 = (SearchAutoPlayConfig) aBManager.getValueSafely(true, "search_live_autoplay_config", 31744, SearchAutoPlayConfig.class, searchAutoPlayConfig);
        if (searchAutoPlayConfig2 == null) {
            SearchAutoPlayConfig searchAutoPlayConfig3 = SearchLiveAutoPlayConfigExperiment.LIZ;
            return searchAutoPlayConfig;
        }
        return searchAutoPlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C899240Z9j c899240Z9j = SearchHostPreConnectOpt.LIZ;
        C899240Z9j c899240Z9j2 = (C899240Z9j) aBManager.getValueSafely(true, "search_host_pre_connect_opt", 31744, C899240Z9j.class, c899240Z9j);
        if (c899240Z9j2 == null) {
            C899240Z9j c899240Z9j3 = SearchHostPreConnectOpt.LIZ;
            return c899240Z9j;
        }
        return c899240Z9j2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C899240Z9j c899240Z9j = SearchImagePreConnectOpt.LIZ;
        C899240Z9j c899240Z9j2 = (C899240Z9j) aBManager.getValueSafely(true, "search_image_pre_connect_opt", 31744, C899240Z9j.class, c899240Z9j);
        if (c899240Z9j2 == null) {
            C899240Z9j c899240Z9j3 = SearchImagePreConnectOpt.LIZ;
            return c899240Z9j;
        }
        return c899240Z9j2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flat_list_helper_transaction_v2", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_chapters_auto_open_panel", 31744, 0);
        Lazy lazy = VideoChapterAutoOpenPanelExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(DimensUtilKt.LIZIZ(16) * 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return CollectionsKt__CollectionsKt.mutableListOf(DPlayerState.STATE_PLAYING, DPlayerState.STATE_BUFFERING);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_chapters_disable_all_button", 31744, 0);
        Lazy lazy = VideoChapterDisableAllButtonExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchPlayletOptConfig searchPlayletOptConfig = SearchPlayletOptExperiment.LIZ;
        SearchPlayletOptConfig searchPlayletOptConfig2 = (SearchPlayletOptConfig) aBManager.getValueSafely(true, "search_playlet_opt_experiment", 31744, SearchPlayletOptConfig.class, searchPlayletOptConfig);
        if (searchPlayletOptConfig2 != null) {
            return searchPlayletOptConfig2;
        }
        return searchPlayletOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "component_callback_concurrent_fix", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (((Number) SearchPaymentSegmentDistribute.LIZJ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int iIntValue = ((Number) SearchPaymentSegmentDistribute.LIZJ.getValue()).intValue();
        boolean z = true;
        if (1 > iIntValue || iIntValue >= 3) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_payment_segment_distribute", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_sim_reporter_switch", 31744, 0);
        Lazy lazy = SimReporterExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_part_show_lazy_delay_time", 31744, 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_part_show_result_refresh_monitor_enable", 31744, 0);
        Lazy lazy = SearchPartShowResultRefreshMonitorEnable.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_chapter_multiple_clicks_reset_play", 31744, 0);
        Lazy lazy = VideoChapterMultipleClicksResetPlayExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "add_search_params_in_flow_page", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "click_recom_style_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int iIntValue;
        Integer numLIZIZ = DoubleColumnRSOptExperiment.LIZIZ().LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 6;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C882270YcY c882270YcY = DoubleColumnRSOptExperiment.LIZ;
        C882270YcY c882270YcY2 = (C882270YcY) aBManager.getValueSafely(true, "double_column_rs_opt", 31744, C882270YcY.class, c882270YcY);
        if (c882270YcY2 == null) {
            C882270YcY c882270YcY3 = DoubleColumnRSOptExperiment.LIZ;
            return c882270YcY;
        }
        return c882270YcY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "doule_column_card_recom_words", 31744, 1);
        Lazy lazy = DouleColumnCardRecomWordsExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "outer_control_bg_num", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int i = 2;
        int intValue = ABManager.getInstance().getIntValue(true, "pad_search_column_switch_type", 31744, 2);
        if (intValue != 0) {
            i = intValue;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "rs_style_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_ai_fold_container_style", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_chapters_item_ui_optimize", 31744, 0);
        Lazy lazy = VideoChapterResultPageUiOptimizeExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_search_ai_fold_refresh_data", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C0Z9W c0z9w = SearchAiHeaderImageExp.LIZ;
        C0Z9W c0z9w2 = (C0Z9W) aBManager.getValueSafely(true, "ai_original_brand_area_config", 31744, C0Z9W.class, c0z9w);
        if (c0z9w2 != null) {
            return c0z9w2;
        }
        return c0z9w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_album_bind_cover", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (List) ABManager.getInstance().getValueSafely(true, "search_anchor_component_normal_list", 31744, List.class, SearchAnchorComponentNameList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_anchor_component_poi_strong", 31744, 0);
        Lazy lazy = SearchAnchorComponentPoiStrongAB.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_bottom_bar_style", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_bottom_bar_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "deprecate_autoplay_whitelist", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_dislike_inner_empty_", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        SearchDoubleTapIntervalExperiment searchDoubleTapIntervalExperiment = SearchDoubleTapIntervalExperiment.INSTANCE;
        if (searchDoubleTapIntervalExperiment.getValue() != 200 && searchDoubleTapIntervalExperiment.getValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_double_tap_interval", 31744, 300));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fold_use_pad_logic", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_fold_use_pad_logic", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "general_search_text_info_govern", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_enter_hotspot_anim_opt_new", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_enter_hotspot_anim_opt_new", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "iaa_iap_music_time_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = SearchInputBoxCursorScopeExp.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "search_input_box_cursor_strategy_scope", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = SearchInputBoxCursorScopeExp.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchAdImgPreloadConfig searchAdImgPreloadConfig = SearchAdImgPreloadExperiment.LIZ;
        SearchAdImgPreloadConfig searchAdImgPreloadConfig2 = (SearchAdImgPreloadConfig) aBManager.getValueSafely(true, "search_ad_image_preload_android", 31744, SearchAdImgPreloadConfig.class, searchAdImgPreloadConfig);
        if (searchAdImgPreloadConfig2 != null) {
            return searchAdImgPreloadConfig2;
        }
        return searchAdImgPreloadConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_big_font_refined", 31744, false)) {
            z = false;
        }
        C1181130gjU.LIZJ("搜索大字适配", String.valueOf(z));
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_long_video_play_setting", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_related_search_native", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_result_medical_title_tag_new_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        SearchPhotoAlbumDisableAutoPlayAB.LIZ.getClass();
        if (((Number) SearchPhotoAlbumDisableAutoPlayAB.LIZJ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_photo_album_disable_autoplay", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C892150YsU c892150YsU = SearchPlayletRecommendAbtest.LIZ;
        C892150YsU c892150YsU2 = (C892150YsU) aBManager.getValueSafely(true, "search_mix_feed_playlet_recommend_opt", 31744, C892150YsU.class, c892150YsU);
        if (c892150YsU2 != null) {
            return c892150YsU2;
        }
        return c892150YsU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_quality_background_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C885060Yh3 c885060Yh3 = SearchRecomFeedbackExperiment.LIZ;
        C885060Yh3 c885060Yh32 = (C885060Yh3) aBManager.getValueSafely(true, "search_recom_feedback", 31744, C885060Yh3.class, c885060Yh3);
        if (c885060Yh32 == null) {
            C885060Yh3 c885060Yh33 = SearchRecomFeedbackExperiment.LIZ;
            return c885060Yh3;
        }
        return c885060Yh32;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_tab_network_search_mob_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_cachalot_fix_con_search_id_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_card_performance_optimize", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_abstract_auto_open_panel", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_abstract_outer_ai_icon", 31744, 0);
        Lazy lazy = VideoAbstractOuterIconExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_search_card_revision_mobfix", 31744, 0);
        Lazy lazy = VideoSearchCardRevisionMobFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_summary_auto_open_panel", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("click_recom_avoid_rs_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("related_search_enable_style_opt", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = SearchInteractionStickersWhitelistSettings.LIZ;
        ?? r0 = (Object[]) settingsManager.getValueSafely("search_interaction_stickers_whitelist_v3_settings", String[].class, strArr);
        if (r0 == 0) {
            String[] strArr2 = SearchInteractionStickersWhitelistSettings.LIZ;
        } else {
            strArr = r0;
        }
        return ArraysKt___ArraysKt.toList(strArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = false;
        if (MixMultiColumnExperiment.LIZJ && ABManager.getInstance().getIntValue(true, "align_multi_column_sub_type", 31744, 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dual_column_autoplay_max_scroll_speed", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disable_general_inner_stream_backup", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_single_column_inner_rerank_n", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_inner_search_source_adjustment", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_cancel_prefetch_image_when_on_window", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dual_column_autoplay_enable_album", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "video_search_column_play_performance_opt_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_video_play_time_event_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchTriggerLineConfig searchTriggerLineConfig = SearchTriggerLineConfigSettings.LIZ;
        SearchTriggerLineConfig searchTriggerLineConfig2 = (SearchTriggerLineConfig) aBManager.getValueSafely(true, "search_trigger_line_config", 31744, SearchTriggerLineConfig.class, searchTriggerLineConfig);
        if (searchTriggerLineConfig2 != null) {
            return searchTriggerLineConfig2;
        }
        return searchTriggerLineConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_ai_general_scene_enable", 31744, 1) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C901180ZGv c901180ZGv = TopOneChatClickActionExp.LIZ;
        C901180ZGv c901180ZGv2 = (C901180ZGv) aBManager.getValueSafely(true, "top_one_chat_node_click_action", 31744, C901180ZGv.class, c901180ZGv);
        if (c901180ZGv2 == null) {
            C901180ZGv c901180ZGv3 = TopOneChatClickActionExp.LIZ;
            return c901180ZGv;
        }
        return c901180ZGv2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_ai_card_preload_enable", 31744, false);
        Lazy lazy = AiCardPreloadEnableExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_ai_markdown_pre_init", 31744, false);
        Lazy lazy = AiTextMarkdownPreInitExperiment.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ai_request_loacition_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_local_test_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "json_to_map_with_map_writer", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_autoplay_style", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchAutoPlayConfig searchAutoPlayConfig = SearchAutoPlayConfigExperiment.LIZ;
        SearchAutoPlayConfig searchAutoPlayConfig2 = (SearchAutoPlayConfig) aBManager.getValueSafely(true, "search_autoplay_config", 31744, SearchAutoPlayConfig.class, searchAutoPlayConfig);
        if (searchAutoPlayConfig2 == null) {
            SearchAutoPlayConfig searchAutoPlayConfig3 = SearchAutoPlayConfigExperiment.LIZ;
            return searchAutoPlayConfig;
        }
        return searchAutoPlayConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_video_mob_event_fix_search_params", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_fix_own_stream_back_anchor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dynamic_ability_memory_leak_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_lynx_recycled_log_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_dynamic_enable_alog", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("mix_search_rerank_anchor_settings", true);
        Lazy lazy = MixSearchReRankAnchorSettings.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_dynamic_enable_inject_init_time", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_dynamic_monitor_sample_drop", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = false;
        if (C892790YtW.LIZ() && ABManager.getInstance().getIntValue(true, "search_dynamic_monitor_sample_drop", 31744, 0) == 99) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_feedback_common_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SearchCityCardApi.LIZ.getClass();
        return (SearchCityCardApi) SearchApi.LIZJ(C0YRO.LIZIZ).create(SearchCityCardApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_general_search_force_only_lynx_template_preload", 31744, 1);
        Lazy lazy = SearchGeneralForceOnlyLynxTemplatePreloadExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_lynx_env_reuse_enable", 31744, 0);
        Lazy lazy = SearchLynxEnvReuseExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (List) ABManager.getInstance().getValueSafely(true, "search_lynx_template_preload_scene", 31744, List.class, SearchLynxTemplatePreloadEnableExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (List) ABManager.getInstance().getValueSafely(true, "search_template_bundle_scene", 31744, List.class, SearchTemplateBundleSceneExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_preload_keva_key_opt", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SearchPreloadLynxRawData.LIZ;
        return (HashMap) aBManager.getValueSafely(true, "search_preload_lynx_raw_data", 31744, HashMap.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "ec_search_preload_monitor_enable", 31744, 0);
        Lazy lazy = ECSearchPreloadMonitorExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_preload_monitor_enable", 31744, 1);
        Lazy lazy = SearchPreloadMonitorExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_general_cachalot_lynx_async", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_lynx_async_load_mode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "search_lynx_forbid_modify", 31744, List.class, SearchLynxForbidModify.LIZIZ);
        if (valueSafely instanceof List) {
            return (List) valueSafely;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_photo_search_match_width", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_search_host_data_provider", 31744, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$551(kotlin.jvm.internal.AFLambdaS319S0000000_21 r1) {
        /*
            X.0YvR r0 = com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost r0 = X.C893980YvR.LIZIZ()
            if (r0 == 0) goto L17
            boolean r1 = r0.isLocalTest()
            r0 = 1
            if (r1 != r0) goto L17
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L17:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS319S0000000_21.invoke$551(kotlin.jvm.internal.AFLambdaS319S0000000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && !iLargeFontModeServiceLIZ.isLargeFontMode()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"//aweme/detail", "//tuwen/detail", "//aweme/detaillist", "//detail", "//user/video", "//hotspot"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) C938603ev.LIZ(4);
        return C869770XxU.LIZ(layoutParams, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_result_page_change", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "解构关闭内外双流", 31744, 1);
        Lazy lazy = CloseInnerRerankInDeconstruct.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchVisualCardPreloadExperiment.Config config = SearchVisualCardPreloadExperiment.LIZ;
        SearchVisualCardPreloadExperiment.Config config2 = (SearchVisualCardPreloadExperiment.Config) aBManager.getValueSafely(true, "search_visual_search_preload", 31744, SearchVisualCardPreloadExperiment.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "android_v_search_bmp_preview_opt", 31744, 0);
        Lazy lazy = VSearchBmpPreviewOpt.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "search_widget_obtain_words_timeout", 31744, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_calculate_height_opt", 1);
        AmbientCalculateHeightOpt.INSTANCE.getClass();
        if (intValue != AmbientCalculateHeightOpt.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C895320Yxb c895320Yxb = EcSearchResultCostOptV3.LIZ;
        C895320Yxb c895320Yxb2 = (C895320Yxb) aBManager.getValueSafely(true, "ec_search_result_cost_opt_v3", 31744, C895320Yxb.class, c895320Yxb);
        if (c895320Yxb2 == null) {
            C895320Yxb c895320Yxb3 = EcSearchResultCostOptV3.LIZ;
            return c895320Yxb;
        }
        return c895320Yxb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("search_commodity_lynx_gson_settings", 0) == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        SearchCommodityLynxRenderConfig searchCommodityLynxRenderConfig = SearchCommodityLynxRenderStrategy.LIZIZ;
        SearchCommodityLynxRenderConfig searchCommodityLynxRenderConfig2 = (SearchCommodityLynxRenderConfig) aBManager.getValueSafely(true, "search_commodity_lynx_render_strategy", 31744, SearchCommodityLynxRenderConfig.class, searchCommodityLynxRenderConfig);
        if (searchCommodityLynxRenderConfig2 == null) {
            SearchCommodityLynxRenderStrategy.LIZ.getClass();
            return searchCommodityLynxRenderConfig;
        }
        return searchCommodityLynxRenderConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_digg_accessibility_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_fix_column_type", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_mix_video_play_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_mixfeed_card_height_mob", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (String[]) SettingsManager.getInstance().getValueSafely("search_prefetch_black_list", String[].class, SearchPrefetchBlackListSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_result_id_fix", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = SearchTabJumpKeywordFixConfig.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("search_tab_jump_keyword_fix", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("ambient_switch_tab_result_fix", 1);
        AmbientSwitchTabResultFix.INSTANCE.getClass();
        if (intValue != AmbientSwitchTabResultFix.LIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_video_recommend_word_vh_find", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ec_search_jump_video_detail_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isScanIconNewStyleOpen());
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        try {
            return C01Z8.LIZIZ.LIZ.getFeConfigCollection().getMusicFaq().getSchema();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.MusicExternalServiceImpl$settingConfig$2$11", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "auto_play_fling_reduce", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_dynamic_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "auto_play_fling_strategy", 31744, UserPublishActiveness.INVALID_VALUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        RelatedVideoEnterPlayerParams.Companion companion = RelatedVideoEnterPlayerParams.Companion;
        companion.getClass();
        IPlayerManager iPlayerManager = RelatedVideoEnterPlayerParams.sharedPlayer;
        if (iPlayerManager != null) {
            companion.setSharedPlayer(null);
            return iPlayerManager;
        }
        return iPlayerManagerLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_fix_horizontal_video_cover_bug", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_fix_lynx_video_cover_multi_bind", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "clear_search_lynx_auto_play_status", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_horizontal_bind_sync", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "aweme_brief_cache_fix", 31744, 1);
        Lazy lazy = AwemeBriefCacheFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"scroll", "scrolltoactive", "scrolltobounce", "bounceViewStatus"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"scroll", "scrolltoactive", "scrolltobounce", "bounceViewStatus", "finishupdate"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C887910Yle c887910Yle = new C887910Yle();
        c887910Yle.c = 0;
        c887910Yle.a = 0.0f;
        c887910Yle.b.setColor(0);
        return c887910Yle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "ended", "error", "loading", "timeupdate", "recallvideo", "paid", "previewend"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "ended", "error", "loading", "change", "timeupdate", "albumtimeupdate", "recallvideo", "albumended"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"scroll", "scrolltoactive", "scrolltobounce", "bounceViewStatus"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "allow_cachalot_card_reuse", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_msg_record_config", 31744, 0);
        Lazy lazy = Chunk2MsgRecordExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_async_fix", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_auto_recycled_view_pool", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return (List) ABManager.getInstance().getValueSafely(true, "cachalot_replace_refresh_experiment", 31744, ArrayList.class, CachalotReplaceRefreshExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_refresh_when_patch", 31744, 0);
        Lazy lazy = Chunk2RefreshWhenPatchExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_remove_notify_when_delete_v2", 31744, 0);
        Lazy lazy = Chunk2RemoveNotifyWhenDeleteExperimentV2.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_reorder_scroll_when_patch", 31744, 0);
        Lazy lazy = Chunk2ReorderScrollWhenPatchExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_resume_play_after_ack", 31744, 0);
        Lazy lazy = Chunk2ResumePlayAfterAckExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_resume_play_after_ack_opt", 31744, 0);
        Lazy lazy = Chunk2ResumePlayAfterAckOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_resume_play_after_patch", 31744, 0);
        Lazy lazy = Chunk2ResumePlayAfterPatchExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_resume_play_when_not_brief", 31744, 0);
        Lazy lazy = Chunk2ResumePlayWhenNotBriefExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_aweme_speed_up_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_resume_status_when_patch_update", 31744, 0);
        Lazy lazy = Chunk2ResumeStatusWhenPatchUpdateExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_scroll_when_ack_without_judge", 31744, 0);
        Lazy lazy = Chunk2ScrollWhenAckWithoutJudgeExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_scroll_when_ack", 31744, 0);
        Lazy lazy = Chunk2ScrollWhenCckExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_vh_preload_size", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "cachalot_event_post_concurrent", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ignore_exist_layout_helper", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_aweme_speed_up_style_v2", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "layout_info_upgrade_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "redefined_leaf_node_criteria_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "separate_layouthelper_from_flatlist_optimize", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "stagger_flatten_layout_info_optimize", 31744, 0);
        Lazy lazy = StaggerFlattenLayoutInfoOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_flat_remove_skip_delete_data_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "dual_column_anchor_mob_fix", 31744, 0);
        Lazy lazy = DualColumnAnchorMobFix.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "general_search_video_player_native_layout_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (GeneralSearchVideoPreloadAB.LIZ().LJIIIIZZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (GeneralSearchVideoPreloadAB.LIZ().LJIIIIZZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z;
        if (GeneralSearchVideoPreloadAB.LIZ().LJIIIIZZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (GeneralSearchVideoPreloadAB.LIZ().LJIIIIZZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_search_video_preload_thread_opt", 31744, 0) != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "oppo_crosstalk_optimize", 31744, 1);
        Lazy lazy = OppoCrossTalkOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "general_search_video_preload_thread_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "general_search_video_ratio_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "memory_leak_legacy_repair", 31744, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.AFLambdaS319S0000000_21 r2) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIIZ()
            if (r0 == 0) goto L1e
            boolean r0 = X.C1211300hW9.LIZLLL()
            if (r0 != 0) goto L1e
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "fix_dylite_mix_video_size"
            r1 = 1
            boolean r0 = r2.getBooleanValue(r0, r1)
            if (r0 == 0) goto L1e
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1e:
            r1 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS319S0000000_21.invoke$83(kotlin.jvm.internal.AFLambdaS319S0000000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_column_layout_type_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "photo_search_forbid_enter_anim", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ear_phone_memory_leak_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "recommend_card_show_v2_animation", 31744, true);
        Lazy lazy = PopularRecommendAnimationAB.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "popular_recommend_config_auto_exp", 31744, 1);
        Lazy lazy = PopularRecommendConfigAutoExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C886660Yjd c886660Yjd = PopularRecommendConfigOptExp.LIZ;
        C886660Yjd c886660Yjd2 = (C886660Yjd) aBManager.getValueSafely(true, "popular_recommend_config_opt_exp", 31744, C886660Yjd.class, c886660Yjd);
        if (c886660Yjd2 == null) {
            C886660Yjd c886660Yjd3 = PopularRecommendConfigOptExp.LIZ;
            return c886660Yjd;
        }
        return c886660Yjd2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "oppo_slides_crosstalk_optimize", 31744, 1);
        Lazy lazy = OppoSlidesCrossTalkOptimize.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C885850YiK c885850YiK = PopularRecommendImageExp.LIZ;
        C885850YiK c885850YiK2 = (C885850YiK) aBManager.getValueSafely(true, "single_recom_wind_vane_config", 31744, C885850YiK.class, c885850YiK);
        if (c885850YiK2 == null) {
            C885850YiK c885850YiK3 = PopularRecommendImageExp.LIZ;
            return c885850YiK;
        }
        return c885850YiK2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ABManager aBManager = ABManager.getInstance();
        C883030Ydm c883030Ydm = QualityDescriptionHighlightColor.LIZ;
        C883030Ydm c883030Ydm2 = (C883030Ydm) aBManager.getValueSafely(true, "quality_description_highlight_color", 31744, C883030Ydm.class, c883030Ydm);
        if (c883030Ydm2 == null) {
            C883030Ydm c883030Ydm3 = QualityDescriptionHighlightColor.LIZ;
            return c883030Ydm;
        }
        return c883030Ydm2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "quality_description_highlight_need_click", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recycler_view_animation_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recycler_view_animation_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recycler_view_prefetch_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "re_search_clear_data_without_post_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recommend_words_optimize_enabled", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_result_dual_duration_mob", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "search_mute_ability", 31744, 0) != 1 && ABManager.getInstance().getIntValue(true, "search_mute_ability", 31744, 0) != 2) || !MuteModeService.LIZIZ.isMuteExperimentOpen()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_so_design_video_player", 31744, 0);
        C1181120gjT.LIZ("SoDesignVideoPlayerExp", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_video_player_ratio", 31744, 0);
        C1181120gjT.LIZ("SDVideoPlayerRatioExp", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int iRoundToInt;
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            iRoundToInt = 0;
        } else if (DoubleColumnExperienceOptimize.LIZJ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_so_album", 31744, 0);
        C1181120gjT.LIZ("GeneralSearchSoAlbumExp", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return new C885860YiL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, PopularRecommendCardStyle.LIZ.getCellSpace(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), PopularRecommendCardStyle.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        DistanceConfig wordMargin;
        float fLIZ = C938603ev.LIZ(20);
        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
        if (config != null && (wordMargin = config.getWordMargin()) != null) {
            fLIZ = C938603ev.LIZ(wordMargin.getLeft()) + C938603ev.LIZ(wordMargin.getRight());
        }
        return Float.valueOf(fLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        List<SearchBottomBarConfigs.BottomBarConfig.Config> configList;
        SearchBottomBarConfigs.BottomBarConfig bottomBarConfig = (SearchBottomBarConfigs.BottomBarConfig) SearchBottomBarConfigs.LIZIZ.getValue();
        Object obj = null;
        if (bottomBarConfig == null || (configList = bottomBarConfig.getConfigList()) == null) {
            return null;
        }
        Iterator<T> it = configList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((SearchBottomBarConfigs.BottomBarConfig.Config) next).getConfigName(), "hot_tips")) {
                obj = next;
                break;
            }
        }
        return (SearchBottomBarConfigs.BottomBarConfig.Config) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            SearchBottomBarConfigs.BottomBarConfig bottomBarConfig = SearchBottomBarConfigs.LIZ;
            SearchBottomBarConfigs.BottomBarConfig bottomBarConfig2 = (SearchBottomBarConfigs.BottomBarConfig) settingsManager.getValueSafely("search_bottom_bar_config", SearchBottomBarConfigs.BottomBarConfig.class, bottomBarConfig);
            if (bottomBarConfig2 == null) {
                SearchBottomBarConfigs.BottomBarConfig bottomBarConfig3 = SearchBottomBarConfigs.LIZ;
                return bottomBarConfig;
            }
            return bottomBarConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.SearchBottomBarConfigs$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SearchBottomBarConfigs.BottomBarConfig bottomBarConfig4 = SearchBottomBarConfigs.LIZ;
            return SearchBottomBarConfigs.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("share");
        arrayList.add("like");
        arrayList.add("like_cancel");
        arrayList.add("comment_click");
        arrayList.add("collect");
        arrayList.add("collect_cancel");
        arrayList.add("click");
        arrayList.add("realtime_click");
        arrayList.add("othershow");
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C866110Xra c866110Xra = SearchImageLoadDelayAB.LIZ;
            C866110Xra c866110Xra2 = (C866110Xra) aBManager.getValueSafely(true, "search_image_performance_degradation", 31744, C866110Xra.class, c866110Xra);
            if (c866110Xra2 == null) {
                C866110Xra c866110Xra3 = SearchImageLoadDelayAB.LIZ;
                return c866110Xra;
            }
            return c866110Xra2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.SearchImageLoadDelayAB$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C866110Xra c866110Xra4 = SearchImageLoadDelayAB.LIZ;
            return SearchImageLoadDelayAB.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = C894610YwS.LIZ;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = C894610YwS.LIZ;
        if (!copyOnWriteArrayList2.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Lynx错误数量：");
            sb.append(copyOnWriteArrayList2.size());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "section_display_type", 31744, 0);
        C1181120gjT.LIZ("SectionDisplayTypeExp", "intValue:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C887910Yle c887910Yle = new C887910Yle();
        c887910Yle.c = 1;
        c887910Yle.a = 0.0f;
        c887910Yle.b.setColor(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mDivider: ");
        sb.append(c887910Yle);
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        return c887910Yle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        C887910Yle c887910Yle = new C887910Yle();
        c887910Yle.c = 0;
        c887910Yle.a = 0.0f;
        c887910Yle.b.setColor(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy init mDivider: ");
        sb.append(c887910Yle);
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        return c887910Yle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "ended", "error", "loading", "timeupdate", "recallvideo", "seekend", "previewend", "previewendIaa", "paid", "paidIaa"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"play", "pause", "ended", "error", "loading", "timeupdate", "recallvideo", "seekend", "previewend", "previewendIaa", "paid", "paidIaa", "tap", "togglectrlvisible", "triplespeedstart", "triplespeedend"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_ai_abstract", 31744, 0);
        C1181120gjT.LIZ("GeneralSearchAiRefineEx", "intValue:" + intValue);
        if (intValue != 1 && intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_ai_abstract", 31744, 0);
        C1181120gjT.LIZ("GeneralSearchAiRefineEx", "intValue:" + intValue);
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_ai_abstract", 31744, 0);
        C1181120gjT.LIZ("GeneralSearchAiRefineEx", "intValue:" + intValue);
        if (intValue != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        if (GeneralSearchAiRefineExp.LIZ()) {
            if (((Boolean) GeneralSearchAiRefineExp.LIZJ.getValue()).booleanValue()) {
                return "panel_ai";
            }
            if (((Boolean) GeneralSearchAiRefineExp.LIZLLL.getValue()).booleanValue()) {
                return "panel_search";
            }
            return "";
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_video_player_native", 31744, 1);
        C1181120gjT.LIZ("SoDesignVideoPlayerNativeExp", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_player_component_stacked_shadows_disable", 31744, 0);
        C1181120gjT.LIZ("SDVideoPlayerRatioExp", "bool:" + intValue);
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Object objCreateFailure;
        try {
            ABManager aBManager = ABManager.getInstance();
            objCreateFailure = GeneralSearchVideoPreloadAB.LIZ;
            C882540Ycz c882540Ycz = (C882540Ycz) aBManager.getValueSafely(true, "general_search_video_preload", 31744, C882540Ycz.class, objCreateFailure);
            if (c882540Ycz == null) {
                C882540Ycz c882540Ycz2 = GeneralSearchVideoPreloadAB.LIZ;
            } else {
                objCreateFailure = c882540Ycz;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.GeneralSearchVideoPreloadAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C882540Ycz c882540Ycz3 = GeneralSearchVideoPreloadAB.LIZ;
        C882540Ycz c882540Ycz4 = GeneralSearchVideoPreloadAB.LIZ;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = c882540Ycz4;
        }
        return (C882540Ycz) objCreateFailure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        CallScope callScope = new CallScope();
        Lazy lazy = SearchMixVideoCardUiStyleFixSettings.LIZ;
        if (SearchMixVideoCardUiStyleFixSettings.LIZIZ) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = 2;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_single_card_layout_adjust_style", 31744, 2));
        }
        return (Integer) callScope.getCallResult().value;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$213(kotlin.jvm.internal.AFLambdaS319S0000000_21 r4) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LIZJ     // Catch: java.lang.Exception -> L13
            java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Exception -> L13
            com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage r3 = (com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage) r3     // Catch: java.lang.Exception -> L13
            java.lang.String r2 = "search_video_speedy_hint_show"
            java.lang.String r1 = "x.getStorageItem"
            java.lang.String r0 = ""
            java.lang.Object r1 = r3.getStorageItem(r2, r1, r0)     // Catch: java.lang.Exception -> L13
            goto L29
        L13:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.h.DoubleSpeedPlaybackHelper$getAndInitHintCreated$2"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "DoubleSpeedPlaybackHelp"
            java.lang.String r0 = r4.toString()
            X.C1181120gjT.LIZLLL(r1, r0)
            r1 = 0
        L29:
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L43
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            r1 = 1
            if (r1 != r0) goto L43
        L36:
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LIZ = r0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L43:
            r1 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS319S0000000_21.invoke$213(kotlin.jvm.internal.AFLambdaS319S0000000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        FontMode fontMode;
        Float fValueOf;
        if (!FtStaggerDualColumnLargeFont.LIZ()) {
            return C866590XsM.LIZIZ;
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null && (fValueOf = Float.valueOf(fontMode.getFontScale())) != null) {
            if (fValueOf.floatValue() <= 1.0f) {
                return C866560XsJ.LIZIZ;
            }
            if (fValueOf.floatValue() > 1.0f && fValueOf.floatValue() <= 1.15d) {
                return C866570XsK.LIZIZ;
            }
            if (fValueOf.floatValue() > 1.15d) {
                return C866580XsL.LIZIZ;
            }
            return C866560XsJ.LIZIZ;
        }
        return C866560XsJ.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        float screenWidth = ScreenUtils.getScreenWidth() - RsItemHelper.LIZIZ.getValue().floatValue();
        if (C860140Xhx.LIZ()) {
            screenWidth -= SearchUiQualityUpgradeHelper.LIZ() * 2;
        }
        return Float.valueOf(((screenWidth / 2) - RsItemHelper.LIZ.getValue().floatValue()) - RsItemHelper.LIZJ.getValue().floatValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Integer numLIZIZ;
        Boolean boolLIZ;
        Integer numLIZLLL = DoubleColumnRSOptExperiment.LIZIZ().LIZLLL();
        boolean z = true;
        if (numLIZLLL == null || Intrinsics.areEqual((Object) numLIZLLL, (Object) 1)) {
            Boolean boolLIZJ = DoubleColumnRSOptExperiment.LIZIZ().LIZJ();
            Boolean bool = Boolean.FALSE;
            if ((boolLIZJ == null || Intrinsics.areEqual(boolLIZJ, bool)) && (((numLIZIZ = DoubleColumnRSOptExperiment.LIZIZ().LIZIZ()) == null || Intrinsics.areEqual((Object) numLIZIZ, (Object) 6)) && ((boolLIZ = DoubleColumnRSOptExperiment.LIZIZ().LIZ()) == null || Intrinsics.areEqual(boolLIZ, bool)))) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$458(kotlin.jvm.internal.AFLambdaS319S0000000_21 r7) {
        /*
            com.ss.aweme.paas.CallScope r5 = new com.ss.aweme.paas.CallScope
            r5.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.CallResult r2 = r5.getCallResult()
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            r7 = 1
            java.lang.String r6 = "general_search_single_column_inner_rerank"
            r4 = 31744(0x7c00, float:4.4483E-41)
            r3 = -1
            int r1 = r0.getIntValue(r7, r6, r4, r3)
            if (r1 != r3) goto L66
            r1 = 1
        L1d:
            X.0Yaw r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ
            X.0Yaf r0 = X.C881100Yaf.LIZ
            com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ = r0
        L23:
            X.0Yaw r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ
            X.0Yaw r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ
            java.util.Objects.toString(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.value = r0
            r5.setHasMatched(r7)
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r5.getHasMatched()
            if (r0 != 0) goto L56
            com.ss.aweme.paas.CallResult r2 = r5.getCallResult()
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            int r1 = r0.getIntValue(r7, r6, r4, r3)
            if (r1 != r3) goto L5f
            r1 = 0
        L4b:
            X.0Yaw r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ
            java.util.Objects.toString(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r2.value = r0
        L56:
            com.ss.aweme.paas.CallResult r0 = r5.getCallResult()
            T r0 = r0.value
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
        L5f:
            if (r1 != r7) goto L4b
            X.0Yaf r0 = X.C881100Yaf.LIZ
            com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ = r0
            goto L4b
        L66:
            if (r1 != r7) goto L23
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS319S0000000_21.invoke$458(kotlin.jvm.internal.AFLambdaS319S0000000_21):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        Map map = (Map) ABManager.getInstance().getValueSafely(true, "search_lynx_card_template_downgrade_conf", 31744, Map.class, SearchLynxCardTemplateDowngradeConfig.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ISearchDynamicHost.LIZ.getClass();
                linkedHashMap.put(key, GsonProtectorUtils.fromJson(C893980YvR.LIZ().getGson(), GsonUtil.toJson(entry.getValue()), C2060307vS.class));
            }
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int iRoundToInt;
        int iRoundToInt2;
        if (PopularRecommendImageExp.LIZ().LIZ() != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        if (PopularRecommendImageExp.LIZ().LIZ() != null) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt2 = 0;
        }
        return new DistanceConfig(0, iRoundToInt, 0, iRoundToInt2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        FontMode fontMode;
        Float fValueOf;
        if (!FtStaggerDualColumnLargeFont.LIZ()) {
            return C866590XsM.LIZIZ;
        }
        if (!SearchIterationCodeSettings.LIZIZ("fix_font_model")) {
            int i = C2171808Wb.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return C866560XsJ.LIZIZ;
                    }
                    return C866580XsL.LIZIZ;
                }
                return C866570XsK.LIZIZ;
            }
            return C866560XsJ.LIZIZ;
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null && (fValueOf = Float.valueOf(fontMode.getFontScale())) != null) {
            if (fValueOf.floatValue() <= 1.0f) {
                return C866560XsJ.LIZIZ;
            }
            if (fValueOf.floatValue() > 1.0f && fValueOf.floatValue() <= 1.15d) {
                return C866570XsK.LIZIZ;
            }
            if (fValueOf.floatValue() > 1.15d) {
                return C866580XsL.LIZIZ;
            }
            return C866560XsJ.LIZIZ;
        }
        return C866560XsJ.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS319S0000000_21 aFLambdaS319S0000000_21) {
        int top;
        int top2;
        int bottom = 20;
        if (C885820YiH.LIZJ()) {
            DistanceConfig cardMargin = PopularRecommendCardStyle.LIZ.getCardMargin();
            if (cardMargin != null) {
                top2 = cardMargin.getTop();
                bottom = cardMargin.getBottom();
            } else {
                top2 = 20;
            }
            return new DistanceConfig(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, top2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, bottom, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        StyleConfig styleConfig = PopularRecommendCardStyle.LIZ;
        DistanceConfig cardMargin2 = styleConfig.getCardMargin();
        if (cardMargin2 != null) {
            top = cardMargin2.getTop();
        } else {
            top = 20;
        }
        float f = top - InterfaceC885870YiM.LIZ;
        DistanceConfig cardMargin3 = styleConfig.getCardMargin();
        if (cardMargin3 != null) {
            bottom = cardMargin3.getBottom();
        }
        return new DistanceConfig(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, bottom, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
