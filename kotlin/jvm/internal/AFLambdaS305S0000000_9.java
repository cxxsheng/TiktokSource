package kotlin.jvm.internal;

import X.AbstractC753930Tb2;
import X.C09B7;
import X.C0G0D;
import X.C0G2P;
import X.C0G54;
import X.C0G7I;
import X.C0G7X;
import X.C0GB2;
import X.C0GC3;
import X.C0GC6;
import X.C0GC7;
import X.C0GC8;
import X.C0GE0;
import X.C0GEJ;
import X.C0GF0;
import X.C0GFD;
import X.C0GH8;
import X.C0GH9;
import X.C0GLU;
import X.C0GND;
import X.C0GO3;
import X.C0GP8;
import X.C0GPE;
import X.C0GQ1;
import X.C0GQ5;
import X.C0GSS;
import X.C0GTL;
import X.C0GTR;
import X.C0GTX;
import X.C0GU1;
import X.C0GWO;
import X.C0GYV;
import X.C0M64;
import X.C0TIK;
import X.C1020003s3;
import X.C1039903vG;
import X.C11LO;
import X.C1750190vXK;
import X.C1776250wDM;
import X.C1826830xWw;
import X.C1868270ybm;
import X.C19343610fH;
import X.C19533711Ns;
import X.C19533811Nt;
import X.C1G59;
import X.C1GAI;
import X.C1I4U;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2325851FuG;
import X.C23618097d;
import X.C403860Fll;
import X.C403910Flq;
import X.C404100Fm9;
import X.C404410Fme;
import X.C404510Fmo;
import X.C404530Fmq;
import X.C404570Fmu;
import X.C405860Foz;
import X.C405920Fp5;
import X.C406330Fpk;
import X.C406340Fpl;
import X.C406360Fpn;
import X.C406600FqB;
import X.C407000Fqp;
import X.C407380FrR;
import X.C407450FrY;
import X.C407750Fs2;
import X.C408480FtD;
import X.C409200FuN;
import X.C409210FuO;
import X.C409300FuX;
import X.C409390Fug;
import X.C409750FvG;
import X.C411650FyK;
import X.C411780FyX;
import X.C412100Fz3;
import X.C412660Fzx;
import X.C415260G9x;
import X.C416790GFu;
import X.C416810GFw;
import X.C417650GJc;
import X.C418230GLi;
import X.C418640GMx;
import X.C418670GNa;
import X.C418870GNu;
import X.C419000GOh;
import X.C419500GQf;
import X.C420180GSv;
import X.C421000GVz;
import X.C421070GWg;
import X.C421120GWl;
import X.C422880GbL;
import X.C423810Gcq;
import X.C423870Gcw;
import X.C424260GdZ;
import X.C424380Gdl;
import X.C424760GeN;
import X.C424780GeP;
import X.C426100GgX;
import X.C426570GhI;
import X.C428480GkN;
import X.C428590GkY;
import X.C429640GmF;
import X.C431840Gpn;
import X.C431850Gpo;
import X.C500380Jd3;
import X.C530450KkS;
import X.C706770RhA;
import X.C765500Tth;
import X.C958630awc;
import X.InterfaceC415660GBl;
import X.InterfaceC420470GTy;
import X.InterfaceC426400Gh1;
import X.InterfaceC426420Gh3;
import X.InterfaceC427040Gi3;
import X.InterfaceC703280RbX;
import X.InterfaceC730080Sdf;
import X.InterfaceC765170TtA;
import Y.AComparatorS63S0000000_9;
import android.animation.LayoutTransition;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.animation.AnimationSet;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.multicdn.GDownloadMultiCDNConfig;
import com.bytedance.android.gamecp.business.orderdownload.multicdn.GameOrderMultiCDNDownloadOpt;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMsgView;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectModel;
import com.bytedance.android.xr.business.ab.XrSafeNotifyConfigSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.gamecenter.base.multicdn.GMultiCDNDownloadOpt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.security.settings.SeclinkRequestBizInjectConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.aweme.smartverify.UgcTiresiasSmartVerifyConfigAB;
import com.bytedance.ies.ugc.aweme.smartverify.VerifyConfig;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.live.impl.hybrid.lite.LiveHybridSchemaOpt;
import com.bytedance.locallife.aweme.groupon.guesslike.exp.LifeMallTempoEngineExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.wave.core.WaveNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.landpage.ISendDownloadFinishedApi;
import com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueQueryTaskInterval;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueQueryTaskSize;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi;
import com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl;
import com.ss.android.ugc.aweme.aigc.AigcServiceImpl;
import com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionRecommendKeywordExpr;
import com.ss.android.ugc.aweme.aigc.ab.AigcTemplateLoadingAlpha;
import com.ss.android.ugc.aweme.aigc.ab.ToolAigcTemplateMigrateEffectWorkFlow;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface;
import com.ss.android.ugc.aweme.aigc.net.base.AIGCCommonTimeOutInterceptor;
import com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi;
import com.ss.android.ugc.aweme.aigc.net.server.IAigcRecordApi;
import com.ss.android.ugc.aweme.aigc.net.server.IGenerationQueryRetrofitApi;
import com.ss.android.ugc.aweme.aigc.service.AigcRootServiceInImpl;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupSupportAlbumRecommend;
import com.ss.android.ugc.aweme.album.settings.TemplateFollowupSupportShoot;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.backflow.CommandReportActivity;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble.NearbyGuideApi;
import com.ss.android.ugc.aweme.bullet.business.PassBackApi;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedEntryDisableSmallFoldDeviceExp;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.api.CrossDiversionApi;
import com.ss.android.ugc.aweme.closefriends.aggregation.model.MomentFeedGroupApi;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentV2Settings;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.settings.AggrSettings;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ECAIGuideLibra;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectControllerKt$preConnectController$1;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.settings.AntiAddictionFastTimeManagerSettingHolder;
import com.ss.android.ugc.aweme.detail.ab.JxAppSelectUgDebarSettings;
import com.ss.android.ugc.aweme.draft.DraftFileChecker;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyResultCheckException;
import com.ss.android.ugc.aweme.draft.repository.DraftDatabaseSaveException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.DraftSaveException;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EnableEditSlideComponentRefactor;
import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingApi;
import com.ss.android.ugc.aweme.exifpermission.ExifPermissionSettingManager;
import com.ss.android.ugc.aweme.exp.AwemeUpdateImageInsCreationExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.external.prefetch.AIGCPrefetchWsQueryConfig;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.features.VideoFeaturesRequestApi;
import com.ss.android.ugc.aweme.feed.experiment.JXAppBannerExp;
import com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings;
import com.ss.android.ugc.aweme.feed.model.NonClosedEcomConfig;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeAutoSetting;
import com.ss.android.ugc.aweme.following.settings.FansToolPublishedDialogContentSettings;
import com.ss.android.ugc.aweme.following.special.SpecialFollowApi;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.abtest.PlogMobSettings;
import com.ss.android.ugc.aweme.im.format.rips.interactive.FormatMagicTextSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatCardHintSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABNewDiggAnimatorInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushDurationSettings;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireAIGCTestCategoryIds;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspirePreloadDetail;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecodeAutoShowApi;
import com.ss.android.ugc.aweme.interaction.mention.list.api.MentionListApi;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LongVideoCollectRequester;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.matrix.MatrixCloudApi;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.PastMemoryUploadMetaInfoApi;
import com.ss.android.ugc.aweme.pad_api.experiment.DuxActivityBlackListExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadVideoAppointmentApi;
import com.ss.android.ugc.aweme.payment.request.PlayletGoldTaskAPI;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.pixelplastic.config.ToolsAigcVideoTemplateI2tCompressResolution;
import com.ss.android.ugc.aweme.pixelplastic.config.VideoTemplateAigcCompress;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectRequester;
import com.ss.android.ugc.aweme.platform.collect.imp.music.MusicCardCollectRequester;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.MsgPullApi;
import com.ss.android.ugc.aweme.port.in.aigc.RecordListType;
import com.ss.android.ugc.aweme.port.in.common.RequestBackgroundState;
import com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi;
import com.ss.android.ugc.aweme.profile.experiment.OrderCenterSnackBarRequestTime;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.IMultiAccountNoticeApi;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.property.AICreationCardShowLoraIcon;
import com.ss.android.ugc.aweme.property.AICreationCustomKeywordSupportEnglishAndSymbols;
import com.ss.android.ugc.aweme.property.AICreationLoraQueryInQueuePage;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcCustomKeywordsConfig;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadConfig;
import com.ss.android.ugc.aweme.property.AICreationQueuePushText;
import com.ss.android.ugc.aweme.property.AICreationSingleCustomKeywordInputLengthLimit;
import com.ss.android.ugc.aweme.property.AICreationSingleCustomKeywordLengthLimitation;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraRecommendCustomBannerOS;
import com.ss.android.ugc.aweme.property.AigcLoraBannerSupportMsgEffect;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.AnnualActivityTemplateConfig;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.property.DisableRestoreEffectWithoutDraftBlackList;
import com.ss.android.ugc.aweme.property.LivePhotoBlockList;
import com.ss.android.ugc.aweme.property.LoraMultiPortraitConfig;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.property.PublishTitleTemplateTagMap;
import com.ss.android.ugc.aweme.property.ToolAIGCLoraSupportSyncEffectWhiteList;
import com.ss.android.ugc.aweme.property.ToolsAigcLoraP2PTimeOutTime;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfigModel;
import com.ss.android.ugc.aweme.publish.CoverPrefetchParams;
import com.ss.android.ugc.aweme.publish.PublishDataCoverPrefetchParamsSwitch;
import com.ss.android.ugc.aweme.publish.PublishFailOpt2;
import com.ss.android.ugc.aweme.publish.PublishProgressOpt;
import com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt;
import com.ss.android.ugc.aweme.search.abtest.experiment.VSearchRequestOptForImgStrategy;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.discount.MallDiscountsApi;
import com.ss.android.ugc.aweme.services.AIGCLoraServiceImpl;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.closefriends.IMomentDraftService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.services.share_story.services.IShareStoryMobService;
import com.ss.android.ugc.aweme.servicimpl.AIArchivesRecordListKeva;
import com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsImageUploader;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo.RecommendPromptsApi;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo.RemoteRecommendPromptsRepo;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.MultiLoraTaskDetailActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueDownloader;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueRequestApi;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AigcTemplateServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCDownloader;
import com.ss.android.ugc.aweme.servicimpl.aigc.AsyncLoadingActivityServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.inspire.EffectTemplateCollectServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.inspire.RecordInspireDetailServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.config.ToolsTemplateFetchErrorShowToast;
import com.ss.android.ugc.aweme.setting.AITemplateLoadingConfig;
import com.ss.android.ugc.aweme.setting.AiPortraitSettings;
import com.ss.android.ugc.aweme.setting.AiPortraitSettingsConfig;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardOperationalConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.setting.InspirationSearchConfig;
import com.ss.android.ugc.aweme.setting.InspirationTabSupportSearch;
import com.ss.android.ugc.aweme.setting.InspireCardOperationalConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.LoadingProgressingDraft;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingEffectBlackList;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingUGCLoraConsuming;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoDuration;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.setting.UGCLoraTimeConsuming;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishUrlConfig;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishUrlConfigSetting;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketDefaultSettings;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketApi;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsEffectLandingTabConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.tools.ComposerEffectChecker;
import com.ss.android.ugc.aweme.social.tools.EffectCheckerImpl;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.HalfDetailPageSchemaBlackList;
import com.ss.android.ugc.aweme.sticker.generic.search.GenericEffectCategoryPostProcessor;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tabs.effect.api.EffectApi;
import com.ss.android.ugc.aweme.tabs.template.api.TemplateApi;
import com.ss.android.ugc.aweme.template.ToolsAigcTemplateAiProcessCache;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl$api$2$intercept$1;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.BaseImuseResp;
import com.ss.android.ugc.aweme.tools.draft.clean.DraftClean4InfiniPreview;
import com.ss.android.ugc.aweme.tools.draft.clean.DraftClean4InfiniSaveLocal;
import com.ss.android.ugc.aweme.tools.draft.clean.OperationType;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftDeleteComponent;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftSaveComponent;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.NleTrackUpdateHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.task.RestoreDraftTask;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBService;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBWCDB2OpenHelper;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1;
import com.ss.android.ugc.aweme.tools.draft.security.database.XbizExprVersion;
import com.ss.android.ugc.aweme.tools.draft.service.DraftDataWatcher;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import com.ss.android.ugc.aweme.tools.draft.service2.ext.SaveDraftBizKt;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.IFeedbackRequest;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPrompt;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxPromptShowConfig;
import com.ss.android.ugc.aweme.tools.external.profile.model.TemplateCollectModel;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AITemplateQueuePushText;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateAIProcessCache;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateConsumeDurationLogic;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKTemplateDownload;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditKitModeChangeBizList;
import com.ss.android.ugc.aweme.tools.infini.core.transfer.EditKitOperationTransferOptimized;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoTemplateId;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoBottomLoadingPanelScene;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.AILivePhotoKeva;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.CreativeInfiniServiceImpl;
import com.ss.android.ugc.aweme.util.MiraCastMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.CompileHeifConfig;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifConfig;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelName;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.ImageTemplateApi;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AudioModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.DuetModel;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.GameModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.MusicModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.ReactionModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import com.ss.ugc.aweme.creative.ShareModel;
import com.ss.ugc.aweme.creative.StoryModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.global.GlobalModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AFLambdaS305S0000000_9 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(880);
    public final int $t;

    public static AFLambdaS305S0000000_9 get$arr$(int i) {
        AFLambdaS305S0000000_9 aFLambdaS305S0000000_9 = (AFLambdaS305S0000000_9) arr$.get(i);
        if (aFLambdaS305S0000000_9 != null) {
            return aFLambdaS305S0000000_9;
        }
        arr$.compareAndSet(i, null, new AFLambdaS305S0000000_9(i));
        return (AFLambdaS305S0000000_9) arr$.get(i);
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
                return invoke$857(this);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C416790GFu.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC420470GTy() { // from class: X.0GIy
            @Override // X.InterfaceC420470GTy
            public final boolean LIZ(CreationData creationData) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                return UnifyAIGCEffectConfig.LJFF(creationData);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AigcTemplateServiceImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C405920Fp5.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C405920Fp5.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AIGCMobUtils.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AigcRootServiceInImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AigcServiceImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return "start timer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AIGCUgcFusionToolsImageUploader.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return "{\n    \"name\": \"导入\",\n    \"sdk_version\": \"3.1.1\",\n    \"app_version\": \"12.1.0\",\n    \"file_url\": {\n        \"uri\": \"50e0930fd785834b9e3fcc006bcccb7a\",\n        \"url_list\": [],\n        \"md5\": null\n    },\n    \"icon_url\": {\n        \"uri\": \"8cd99b0d06269f5cc3280fd3f9755c58\",\n        \"url_list\": [],\n        \"md5\": null\n    },\n    \"id\": \"50e0930fd785834b9e3fcc006bcccb7a\",\n    \"effect_id\": \"59309918\",\n    \"device_platform\": \"all\",\n    \"types\": [\n        \"InfoSticker\"\n    ],\n    \"tags\": [\n        \"UploadImageSticker\"\n    ],\n    \"tags_updated_at\": \"1714488188000\",\n    \"effect_type\": 0,\n    \"source\": 0,\n    \"extra\": \"{\\\"web_extra\\\":\\\"{\\\\\\\"upload_image_max\\\\\\\":10,\\\\\\\"image_input_height\\\\\\\":1280,\\\\\\\"image_input_width\\\\\\\":720,\\\\\\\"upload_image_uncompressed_max\\\\\\\":10}\\\",\\\"sticker_type\\\":2}\",\n    \"is_busi\": false,\n    \"poi_id\": \"0\",\n    \"is_poi\": false,\n    \"resource_id\": \"6774234188288627207\",\n    \"ptime\": 0,\n    \"support_platforms\": [\n        \"ios\",\n        \"android\"\n    ],\n    \"keywords\": \"\",\n    \"created_at\": 1713969522000,\n    \"provider\": 18,\n    \"is_collected\": false,\n    \"video\": \"[]\"\n}";
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return EffectApi.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return TemplateApi.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C0G7I.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCLoadingSceneDisplay.TEMPLATE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCLoadingSceneDisplay.PROP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$791(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$841(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCEditLoadingState.LOADING_SHORT;
    }

    public static /* bridge */ /* synthetic */ Object invoke$842(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCLoadingSceneDisplay.PROP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$843(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return UnifyAIGCLoadingSceneType.AIGC_RECORD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$849(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$850(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$852(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$853(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$854(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$855(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$856(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$857(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$858(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$865(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$866(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$870(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$871(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS305S0000000_9(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return TEEffectUtils.getEffectVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("close_friends_onboarding");
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C2325851FuG(0L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new PreConnectControllerKt$preConnectController$1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new PreConnectControllerKt$preConnectController$1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new PreConnectControllerKt$preConnectController$1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC415660GBl() { // from class: X.0GBh
            @Override // X.InterfaceC415660GBl
            public final void LIZIZ(long j, IPreConnectModel.LaunchType launchType) {
                Intrinsics.checkNotNullParameter(launchType, "launchType");
            }

            @Override // X.InterfaceC415660GBl
            public final void LIZ(LifecycleOwner owner, IPreConnectModel.LaunchType launchType, InterfaceC415770GBw interfaceC415770GBw) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(launchType, "launchType");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new PreConnectHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestIdService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GP8() { // from class: X.0GPM
            @Override // X.C0GP8
            public final void LIZJ() {
                Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear_all_record_pools_tag-");
                sb.append(AIArchivesRecordListKeva.LJ());
                kevaLIZJ.storeBoolean(StringBuilderCache.release(sb), false);
            }

            @Override // X.C0GP8
            public final boolean LJFF() {
                Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close_max_count_prompt_label-");
                sb.append(AIArchivesRecordListKeva.LJ());
                return kevaLIZJ.getBoolean(StringBuilderCache.release(sb), false);
            }

            @Override // X.C0GP8
            public final void LJI() {
                Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("close_max_count_prompt_label-");
                sb.append(AIArchivesRecordListKeva.LJ());
                kevaLIZJ.storeBoolean(StringBuilderCache.release(sb), true);
            }

            @Override // X.C0GP8
            public final boolean LJIIIZ() {
                Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear_all_record_pools_tag-");
                sb.append(AIArchivesRecordListKeva.LJ());
                return kevaLIZJ.getBoolean(StringBuilderCache.release(sb), false);
            }

            @Override // X.C0GP8
            public final void LIZ() {
                try {
                    Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unread_record_info-");
                    sb.append(AIArchivesRecordListKeva.LJ());
                    kevaLIZJ.erase(StringBuilderCache.release(sb));
                    Keva kevaLIZJ2 = AIArchivesRecordListKeva.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unread_fail_record_info-");
                    sb2.append(AIArchivesRecordListKeva.LJ());
                    kevaLIZJ2.erase(StringBuilderCache.release(sb2));
                    Keva kevaLIZJ3 = AIArchivesRecordListKeva.LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unread_complete_record_info-");
                    sb3.append(AIArchivesRecordListKeva.LJ());
                    kevaLIZJ3.erase(StringBuilderCache.release(sb3));
                    Keva kevaLIZJ4 = AIArchivesRecordListKeva.LIZJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("clear_all_record_pools_tag-");
                    sb4.append(AIArchivesRecordListKeva.LJ());
                    kevaLIZJ4.storeBoolean(StringBuilderCache.release(sb4), true);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva", "clearAllPools", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("clearAllPools onFailure, msg: ");
                    sb5.append(e.getMessage());
                    C417920GKd.LJI("AIArchivesRecordListKeva", StringBuilderCache.release(sb5));
                }
            }

            @Override // X.C0GP8
            public final Map<String, C0GPL> LJII(RecordListType listType) {
                Intrinsics.checkNotNullParameter(listType, "listType");
                return AIArchivesRecordListKeva.LIZIZ(listType);
            }

            @Override // X.C0GP8
            public final void LJIIIIZZ(List<String> taskIdList) {
                Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
                Lazy lazy = AIArchivesRecordListKeva.LIZ;
                AIArchivesRecordListKeva.LIZ(taskIdList, RecordListType.UNREAD);
                AIArchivesRecordListKeva.LIZ(taskIdList, RecordListType.COMPLETE_UNREAD);
                AIArchivesRecordListKeva.LIZ(taskIdList, RecordListType.FAIL_UNREAD);
            }

            @Override // X.C0GP8
            public final void LIZIZ(List<String> taskIdList, RecordListType listType) {
                Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
                Intrinsics.checkNotNullParameter(listType, "listType");
                AIArchivesRecordListKeva.LIZ(taskIdList, listType);
            }

            @Override // X.C0GP8
            public final void LIZLLL(List needDeleteList, Map toCompleteList) {
                Map mapLIZIZ;
                Intrinsics.checkNotNullParameter(toCompleteList, "toCompleteList");
                Intrinsics.checkNotNullParameter(needDeleteList, "needDeleteList");
                Lazy lazy = AIArchivesRecordListKeva.LIZ;
                if (toCompleteList.isEmpty() && needDeleteList.isEmpty()) {
                    return;
                }
                Map mapLIZIZ2 = AIArchivesRecordListKeva.LIZIZ(RecordListType.UNREAD);
                if (!toCompleteList.isEmpty()) {
                    mapLIZIZ = AIArchivesRecordListKeva.LIZIZ(RecordListType.COMPLETE_UNREAD);
                } else {
                    mapLIZIZ = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    for (Map.Entry entry : toCompleteList.entrySet()) {
                        String str = (String) entry.getKey();
                        C0GPL c0gpl = (C0GPL) entry.getValue();
                        if (mapLIZIZ2.containsKey(str)) {
                            C0GPL c0gpl2 = (C0GPL) mapLIZIZ2.get(str);
                            if (c0gpl2 != null) {
                            }
                            mapLIZIZ2.remove(str);
                        }
                    }
                    if (mapLIZIZ != null) {
                        mapLIZIZ.putAll(linkedHashMap);
                        Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unread_complete_record_info-");
                        sb.append(AIArchivesRecordListKeva.LJ());
                        kevaLIZJ.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(mapLIZIZ));
                    }
                    if (!needDeleteList.isEmpty()) {
                        Iterator it = needDeleteList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (mapLIZIZ2.containsKey(str2)) {
                                mapLIZIZ2.remove(str2);
                            }
                        }
                    }
                    AIArchivesRecordListKeva.LIZJ().storeString("unread_record_info-" + AIArchivesRecordListKeva.LJ(), GsonUtil.toJson(mapLIZIZ2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva", "moveToOtherUnreadList", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("moveToOtherUnreadList onFailure msg: ");
                    sb2.append(e.getMessage());
                    C417920GKd.LJI("AIArchivesRecordListKeva", StringBuilderCache.release(sb2));
                }
            }

            @Override // X.C0GP8
            public final void LJ(String taskId, C0GPL recordInfo, RecordListType listType) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                Intrinsics.checkNotNullParameter(recordInfo, "recordInfo");
                Intrinsics.checkNotNullParameter(listType, "listType");
                Lazy lazy = AIArchivesRecordListKeva.LIZ;
                String strLIZLLL = AIArchivesRecordListKeva.LIZLLL(listType);
                Map mapLIZIZ = AIArchivesRecordListKeva.LIZIZ(listType);
                try {
                    mapLIZIZ.put(taskId, recordInfo);
                    Keva kevaLIZJ = AIArchivesRecordListKeva.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZLLL);
                    sb.append('-');
                    sb.append(AIArchivesRecordListKeva.LJ());
                    kevaLIZJ.storeString(StringBuilderCache.release(sb), GsonUtil.toJson(mapLIZIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.AIArchivesRecordListKeva", "addAIUnreadRecordInfo", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addAIUnreadRecordInfo onFailure taskId: ");
                    sb2.append(taskId);
                    sb2.append(" msg: ");
                    sb2.append(e.getMessage());
                    C417920GKd.LJI("AIArchivesRecordListKeva", StringBuilderCache.release(sb2));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new EffectTemplateCollectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC765170TtA() { // from class: X.0Gr7
            @Override // X.InterfaceC765170TtA
            public final void LIZ(String templateId, Function1 onError, Function2 onSuccess) {
                Intrinsics.checkNotNullParameter(templateId, "templateId");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onError, "onError");
                C432640Gr5.LIZIZ(templateId, onError, onSuccess);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CreativeInfiniServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC427040Gi3() { // from class: X.0Gi5
            @Override // X.InterfaceC427040Gi3
            public final RestoreDraftTask LIZIZ() {
                return new RestoreDraftTask();
            }

            @Override // X.InterfaceC427040Gi3
            public final C751620TTp LIZLLL() {
                return new C751620TTp();
            }

            @Override // X.InterfaceC427040Gi3
            public final DraftPathService LJ(String str) {
                return DraftPathService.Companion.LIZJ(str);
            }

            @Override // X.InterfaceC427040Gi3
            public final DraftPathService LIZ(VideoPublishEditModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return DraftPathService.Companion.LIZIZ(model);
            }

            @Override // X.InterfaceC427040Gi3
            public final SaveDraftTask LIZJ(C426320Ggt saveParams) {
                Intrinsics.checkNotNullParameter(saveParams, "saveParams");
                return new SaveDraftTask(saveParams);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new RecordInspireDetailServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC730080Sdf() { // from class: X.0Gi6
            @Override // X.InterfaceC730080Sdf
            public final String LIZIZ(String str, DraftResourceType draftResourceType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZ(str, draftResourceType).getAbsolutePath());
                sb.append(File.separator);
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC730080Sdf
            public final File LIZ(String str, DraftResourceType draftResourceType) {
                DraftResourceType draftResourceType2;
                if (str == null) {
                    str = C500380Jd3.LIZ();
                }
                File file = new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(str));
                DraftPathService draftPathService = new DraftPathService(file, str);
                if (draftResourceType == null) {
                    draftResourceType2 = DraftResourceType.ROOT;
                } else {
                    draftResourceType2 = draftResourceType;
                }
                File fileLIZLLL = draftPathService.LIZLLL(draftResourceType2);
                if (!FileUtils.LIZJ(fileLIZLLL.getAbsolutePath())) {
                    FileUtils.LJII(fileLIZLLL.getAbsolutePath(), false);
                }
                DraftPathService draftPathService2 = new DraftPathService(file, str);
                if (draftResourceType == null) {
                    draftResourceType = DraftResourceType.ROOT;
                }
                return draftPathService2.LIZLLL(draftResourceType);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("published_draft");
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap(256);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap(256);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap(256);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap(256);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0M64();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ToolsTemplateServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new RecordInspireBottomPresenterLogic();
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C421070GWg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MatrixCloudApi();
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AccountProxyService.userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AccountProxyService.userService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AIGCLoraServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestIdService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestIdService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C403860Fll();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestBackgroundState.LOADING_PAGE.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestIdService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 1073741824;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_show_count_record", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return RequestIdService.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_archives_info", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C421000GVz(false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("[,， ]");
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， 0-9A-Za-z\\uff0c\\u3010\\u3011\\uff3b\\uff3d\\u0020\\uff5b\\uff5d\\u2014\\uff5c\\uff5e\\u300a\\u300b\\u2022\\u2026\\u2018\\u2019\\u003a\\u003b\\u0028\\u0029\\u0024\\u0026\\u0040\\u0022\\u005b\\u005d\\u007b\\u007d\\u0023\\u0025\\u005e\\u002a\\u002b\\u003d\\u005f\\u005c\\u007c\\u007e\\u003c\\u003e\\u20ac\\u00a3\\u00b7\\u002c\\u003f\\u0021\\u0027\\u005e]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("[\\u4E00-\\u9FA5]+");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new RemoteRecommendPromptsRepo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C419500GQf(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， ]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， 0-9\\uff0c\\u3010\\u3011\\uff3b\\uff3d\\u0020\\uff5b\\uff5d\\u2014\\uff5c\\uff5e\\u300a\\u300b\\u2022\\u2026\\u2018\\u2019\\u003a\\u003b\\u0028\\u0029\\u0024\\u0026\\u0040\\u0022\\u005b\\u005d\\u007b\\u007d\\u0023\\u0025\\u005e\\u002a\\u002b\\u003d\\u005f\\u005c\\u007c\\u007e\\u003c\\u003e\\u20ac\\u00a3\\u00b7\\u002c\\u003f\\u0021\\u0027\\u005e]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， 0-9A-Za-z\\uff0c\\u3010\\u3011\\uff3b\\uff3d\\u0020\\uff5b\\uff5d\\u2014\\uff5c\\uff5e\\u300a\\u300b\\u2022\\u2026\\u2018\\u2019\\u003a\\u003b\\u0028\\u0029\\u0024\\u0026\\u0040\\u0022\\u005b\\u005d\\u007b\\u007d\\u0023\\u0025\\u005e\\u002a\\u002b\\u003d\\u005f\\u005c\\u007c\\u007e\\u003c\\u003e\\u20ac\\u00a3\\u00b7\\u002c\\u003f\\u0021\\u0027\\u005e]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[ -\u007fÀ-ÿ一-龥\u3000-〿\u2000-\u206f！-／：-＠［-｀｛-･∀-⋿■-◿₠-\u20cf]*$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("[,，]");
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， ]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， 0-9\\uff0c\\u3010\\u3011\\uff3b\\uff3d\\u0020\\uff5b\\uff5d\\u2014\\uff5c\\uff5e\\u300a\\u300b\\u2022\\u2026\\u2018\\u2019\\u003a\\u003b\\u0028\\u0029\\u0024\\u0026\\u0040\\u0022\\u005b\\u005d\\u007b\\u007d\\u0023\\u0025\\u005e\\u002a\\u002b\\u003d\\u005f\\u005c\\u007c\\u007e\\u003c\\u003e\\u20ac\\u00a3\\u00b7\\u002c\\u003f\\u0021\\u0027\\u005e]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("^[\\u4E00-\\u9FA5-/：；（）¥@“”。、？！.,， 0-9A-Za-z\\uff0c\\u3010\\u3011\\uff3b\\uff3d\\u0020\\uff5b\\uff5d\\u2014\\uff5c\\uff5e\\u300a\\u300b\\u2022\\u2026\\u2018\\u2019\\u003a\\u003b\\u0028\\u0029\\u0024\\u0026\\u0040\\u0022\\u005b\\u005d\\u007b\\u007d\\u0023\\u0025\\u005e\\u002a\\u002b\\u003d\\u005f\\u005c\\u007c\\u007e\\u003c\\u003e\\u20ac\\u00a3\\u00b7\\u002c\\u003f\\u0021\\u0027\\u005e]+$");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Regex("[,，]");
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ActivityCallbackRegisterLogicComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GWO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LoraRecordRepo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LoraRecordRepo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GPE(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return LoraMultiPortraitConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("ai_creation_queue");
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AICreationQueueDownloader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("ai_creation_retry_data");
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        AigcTemplateServiceImpl.LIZIZ("showAigcAsyncTemplatePopView popTopNotice onShow");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        AigcTemplateServiceImpl.LIZIZ("showAigcAsyncTemplatePopView popTopNotice onDismiss");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AIGCDownloader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AsyncLoadingActivityServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new IMomentDraftService() { // from class: X.0GYW
            @Override // com.ss.android.ugc.aweme.services.closefriends.IMomentDraftService
            public final List<String> getDraftKeyList() {
                return CollectionsKt___CollectionsKt.toMutableList((Collection) C756200Teh.LIZIZ());
            }

            @Override // com.ss.android.ugc.aweme.services.closefriends.IMomentDraftService
            public final void deleteDraftKey(String str) {
                C756200Teh.LIZJ(str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ToolsTemplateServiceImpl.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CKTemplateDownload();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LruCache(5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new IShareStoryMobService() { // from class: X.0Gms
            {
                C2330901G5t.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.services.IShareStoryMobService
            public final void logShareableInfo(String aid, boolean z, String info) throws UnsupportedEncodingException {
                Intrinsics.checkNotNullParameter(aid, "aid");
                Intrinsics.checkNotNullParameter(info, "info");
                int i = C1G59.LIZ;
                C1G5C c1g5cLIZ = C1G59.LIZ(Long.valueOf(System.currentTimeMillis()), "转发", "消费侧");
                if (c1g5cLIZ != null) {
                    c1g5cLIZ.setAttribute("creationId", aid);
                    C1G5C c1g5cLIZIZ = C1G59.LIZIZ("是否可转发", aid, c1g5cLIZ, System.currentTimeMillis());
                    if (c1g5cLIZIZ != null) {
                        c1g5cLIZIZ.setAttribute("creationId", aid);
                        if (!z) {
                            String strEncode = URLEncoder.encode(info, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                            C1G59.LJIIJJI(c1g5cLIZIZ, strEncode, Long.valueOf(System.currentTimeMillis()));
                        } else {
                            c1g5cLIZIZ.LIZIZ(URLEncoder.encode(info, "UTF-8"));
                            C1G59.LJIIJ(c1g5cLIZIZ, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                    C1G59.LJIIJ(c1g5cLIZ, Long.valueOf(System.currentTimeMillis()));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C765500Tth.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C09B7();
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("CreationDataTemporarySaver");
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("publish_records");
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_text_camera_related_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new EffectCheckerImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ComposerEffectChecker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ComposerEffectChecker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Pair(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0G7X();
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_photogragh", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C1GAI.LIZ(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AnimationSet(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AnimationSet(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 259200000L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 100;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 259200000L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 691200000L;
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("publish_draft_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("aweme-draft-db-log");
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return GsonUtil.getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC703280RbX() { // from class: X.0TNz
            @Override // X.InterfaceC703280RbX
            public final AwemeDraft LIZIZ(AwemeDraft draft) throws NumberFormatException {
                ArrayList<BeautyMetadata> arrayList;
                String strLJJJJIZL;
                List<AVChallenge> arrayList2;
                C750150TNy c750150TNyLJJJJI;
                String strLJIJI;
                CutSameModel cutSameModelLIZLLL;
                FilterModel filterModel;
                LiveModel liveModelLIZIZ;
                List arrayList3;
                List<String> arrayList4;
                List<String> listLLJJIII;
                String strLJJJ;
                List<User> listLJJJJLL;
                List listFilterNotNull;
                PublishExternalModel publishExternalModelLLFZ;
                AVUploadMiscInfoStruct aVUploadMiscInfoStructLJII;
                AVUploadMiscInfoStruct aVUploadMiscInfoStructLJII2;
                CommerceModel commerce;
                C750150TNy c750150TNyLJJJJI2;
                ContextModel context;
                ContextModel context2;
                AwemeDraftModel awemeDraftModelLJJIJ;
                ContextModel context3;
                Intrinsics.checkNotNullParameter(draft, "draft");
                AwemeDraftModel awemeDraftModelLJJIJ2 = draft.LJJIJ();
                if (awemeDraftModelLJJIJ2 != null && (context2 = awemeDraftModelLJJIJ2.getContext()) != null && context2.getCreationId() != null && (((awemeDraftModelLJJIJ = draft.LJJIJ()) == null || (context3 = awemeDraftModelLJJIJ.getContext()) == null || context3.getCreateAppVersion() == null) && draft.LJJJJI() != null)) {
                    C0TO2.LIZ(draft);
                }
                AwemeDraftModel awemeDraftModelLJJIJ3 = draft.LJJIJ();
                if (awemeDraftModelLJJIJ3 == null || (context = awemeDraftModelLJJIJ3.getContext()) == null || context.getCreationId() == null) {
                    AwemeDraftModel awemeDraftModelLJJIJ4 = draft.LJJIJ();
                    if (awemeDraftModelLJJIJ4 == null) {
                        awemeDraftModelLJJIJ4 = new AwemeDraftModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    DraftMonitorLog.LIZIZ("DraftContextBuilder [buildDraftModel]: ");
                    ContextModel contextModel = new ContextModel(null, null, 0, -1, 0.0d, 0, false, -1, false, false, 0, 0, 0, 0, null, null, null, null, false, null, null, null, null, -1, 0, false, 0, null, null, 0, null, false, null, null, 0, null, null, null, null, null, null, new LinkedHashMap(), true);
                    C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
                    String strLJJII = c750150TNyLJJJJI3 != null ? c750150TNyLJJJJI3.LJJII() : null;
                    if (TextUtils.isEmpty(strLJJII)) {
                        strLJJII = UUID.randomUUID().toString();
                    }
                    contextModel.setCreationId(strLJJII);
                    C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
                    int i = -1;
                    if ((c750150TNyLJJJJI4 != null ? Integer.valueOf(c750150TNyLJJJJI4.LJJIJIL()) : null) == null || ((c750150TNyLJJJJI2 = draft.LJJJJI()) != null && c750150TNyLJJJJI2.LJJIJIL() == -1)) {
                        contextModel.setDraftType(draft.LJIILIIL());
                    } else {
                        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
                        Integer numValueOf = c750150TNyLJJJJI5 != null ? Integer.valueOf(c750150TNyLJJJJI5.LJJIJIL()) : null;
                        Intrinsics.checkNotNull(numValueOf);
                        contextModel.setDraftType(numValueOf.intValue());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DraftContext buildData draftContext.draftType = ");
                    sb.append(contextModel.getDraftType());
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    contextModel.setOriginal((!C0TXF.LIZLLL(draft) || draft.LLJJ()) ? draft.LJLJJL() : 0);
                    C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
                    contextModel.setActivityVideoType(c750150TNyLJJJJI6 != null ? c750150TNyLJJJJI6.LIZ() : -1);
                    contextModel.setMaxDuration(draft.LJJLIL());
                    C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
                    contextModel.setShootMode(c750150TNyLJJJJI7 != null ? c750150TNyLJJJJI7.LLIILZL() : 0);
                    C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
                    contextModel.setClassicMvMode(c750150TNyLJJJJI8 != null ? c750150TNyLJJJJI8.LLL() : false);
                    C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
                    contextModel.setPhotoMvMode(c750150TNyLJJJJI9 != null ? c750150TNyLJJJJI9.LLLIILIL() : false);
                    C750150TNy c750150TNyLJJJJI10 = draft.LJJJJI();
                    contextModel.setVideoType(c750150TNyLJJJJI10 != null ? c750150TNyLJJJJI10.LLJZ() : 0);
                    C750150TNy c750150TNyLJJJJI11 = draft.LJJJJI();
                    contextModel.setRecordMode(c750150TNyLJJJJI11 != null ? c750150TNyLJJJJI11.LLIIIILZ() : 0);
                    C750150TNy c750150TNyLJJJJI12 = draft.LJJJJI();
                    contextModel.setContainbackgroundvideo(c750150TNyLJJJJI12 != null ? c750150TNyLJJJJI12.LJIJJLI() : false);
                    C750150TNy c750150TNyLJJJJI13 = draft.LJJJJI();
                    contextModel.setLastGidId(c750150TNyLJJJJI13 != null ? c750150TNyLJJJJI13.LJJZZI() : null);
                    C750150TNy c750150TNyLJJJJI14 = draft.LJJJJI();
                    contextModel.setLastGroupId(c750150TNyLJJJJI14 != null ? c750150TNyLJJJJI14.LJJZZIII() : null);
                    C750150TNy c750150TNyLJJJJI15 = draft.LJJJJI();
                    contextModel.setOriginalGroupId(c750150TNyLJJJJI15 != null ? c750150TNyLJJJJI15.LJLLLLLL() : null);
                    C750150TNy c750150TNyLJJJJI16 = draft.LJJJJI();
                    contextModel.setOriginalGidDistance(c750150TNyLJJJJI16 != null ? Integer.valueOf(c750150TNyLJJJJI16.LJLLLL()) : null);
                    C750150TNy c750150TNyLJJJJI17 = draft.LJJJJI();
                    contextModel.setOriginAvatarUri(c750150TNyLJJJJI17 != null ? c750150TNyLJJJJI17.LJLLL() : null);
                    C750150TNy c750150TNyLJJJJI18 = draft.LJJJJI();
                    contextModel.setCurrentZoomValue(c750150TNyLJJJJI18 != null ? Float.valueOf(c750150TNyLJJJJI18.LJJIII()) : null);
                    C750150TNy c750150TNyLJJJJI19 = draft.LJJJJI();
                    contextModel.setVideoRecordToEditframeOptimized(c750150TNyLJJJJI19 != null ? c750150TNyLJJJJI19.LLLJIL() : -1);
                    contextModel.setCreateAppVersion(String.valueOf(C765500Tth.LIZLLL()));
                    contextModel.setContinueEditScene(0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DraftContextBuilder [buildDraftModel]: creationId = ");
                    sb2.append(strLJJII);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    awemeDraftModelLJJIJ4.setContext(contextModel);
                    AudioModel audioModel = new AudioModel(null, null);
                    audioModel.setAudioTrack(draft.LJIILLIIL());
                    awemeDraftModelLJJIJ4.setAudio(audioModel);
                    BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
                    beautyModel.setFaceBeauty(draft.LJJJJJ());
                    beautyModel.setUseBeauty(draft.LLIIJI());
                    C750150TNy c750150TNyLJJJJI20 = draft.LJJJJI();
                    beautyModel.setBeautyType(c750150TNyLJJJJI20 != null ? c750150TNyLJJJJI20.LJIIJ() : -1);
                    C750150TNy c750150TNyLJJJJI21 = draft.LJJJJI();
                    if (c750150TNyLJJJJI21 == null || (arrayList = c750150TNyLJJJJI21.LJIIIZ()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    beautyModel.setBeautyMetaData(arrayList);
                    C750150TNy c750150TNyLJJJJI22 = draft.LJJJJI();
                    if (c750150TNyLJJJJI22 == null || (strLJJJJIZL = c750150TNyLJJJJI22.LJJJJIZL()) == null) {
                        strLJJJJIZL = "";
                    }
                    beautyModel.setEditPageBeautyInfo(strLJJJJIZL);
                    awemeDraftModelLJJIJ4.setBeauty(beautyModel);
                    ChallengeModel challengeModel = new ChallengeModel(null, null, null, new ArrayList(), new ArrayList());
                    C750060TNp c750060TNpLJIIZILJ = draft.LJIIZILJ();
                    challengeModel.setRecordChallenge(C1346870l2o.LIZ(c750060TNpLJIIZILJ != null ? c750060TNpLJIIZILJ.LIZLLL() : null));
                    C750060TNp c750060TNpLJIIZILJ2 = draft.LJIIZILJ();
                    challengeModel.setChallengeCenter(c750060TNpLJIIZILJ2 != null ? c750060TNpLJIIZILJ2.LIZ() : null);
                    C750150TNy c750150TNyLJJJJI23 = draft.LJJJJI();
                    challengeModel.setStickerChallenge(c750150TNyLJJJJI23 != null ? c750150TNyLJJJJI23.LLIZ() : null);
                    C750060TNp c750060TNpLJIIZILJ3 = draft.LJIIZILJ();
                    if (c750060TNpLJIIZILJ3 == null || (arrayList2 = c750060TNpLJIIZILJ3.LIZIZ()) == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    challengeModel.setChallengeList(arrayList2);
                    awemeDraftModelLJJIJ4.setChallenge(challengeModel);
                    AwemeDraftModel awemeDraftModelLJJIJ5 = draft.LJJIJ();
                    awemeDraftModelLJJIJ4.setCommerce((((awemeDraftModelLJJIJ5 == null || (commerce = awemeDraftModelLJJIJ5.getCommerce()) == null || (strLJIJI = commerce.getCommerceData()) == null) && ((c750150TNyLJJJJI = draft.LJJJJI()) == null || (strLJIJI = c750150TNyLJJJJI.LJIJI()) == null)) || strLJIJI.length() == 0) ? null : C2317371Fga.LJIIJJI.buildCommerceModel(strLJIJI, null));
                    C750150TNy c750150TNyLJJJJI24 = draft.LJJJJI();
                    if (c750150TNyLJJJJI24 == null || c750150TNyLJJJJI24.LJJIIJ() == null) {
                        cutSameModelLIZLLL = null;
                    } else {
                        C750150TNy c750150TNyLJJJJI25 = draft.LJJJJI();
                        CutSameEditData cutSameEditDataLJJIIJ = c750150TNyLJJJJI25 != null ? c750150TNyLJJJJI25.LJJIIJ() : null;
                        Intrinsics.checkNotNull(cutSameEditDataLJJIIJ);
                        cutSameModelLIZLLL = AwemeDraftExtension.LIZLLL(cutSameEditDataLJJIIJ);
                        C750150TNy c750150TNyLJJJJI26 = draft.LJJJJI();
                        cutSameModelLIZLLL.setCutsameResolutionFlag(c750150TNyLJJJJI26 != null ? c750150TNyLJJJJI26.LJJIIJZLJL() : 0);
                    }
                    awemeDraftModelLJJIJ4.setCutsame(cutSameModelLIZLLL);
                    DuetModel duetModel = new DuetModel(null, "", null, null, "", "", null, 0, 0, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    duetModel.setDuetItemId(draft.LJJIL());
                    C750150TNy c750150TNyLJJJJI27 = draft.LJJJJI();
                    duetModel.setDuetLayout(c750150TNyLJJJJI27 != null ? c750150TNyLJJJJI27.LJJIZ() : null);
                    C750060TNp c750060TNpLJIIZILJ4 = draft.LJIIZILJ();
                    duetModel.setFixedPartOfTitle(c750060TNpLJIIZILJ4 != null ? c750060TNpLJIIZILJ4.LJFF() : null);
                    C750150TNy c750150TNyLJJJJI28 = draft.LJJJJI();
                    if (c750150TNyLJJJJI28 != null && c750150TNyLJJJJI28.LJJIL() != null) {
                        C750150TNy c750150TNyLJJJJI29 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL = c750150TNyLJJJJI29 != null ? c750150TNyLJJJJI29.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL);
                        String strLIZLLL = c708660RkDLJJIL.LIZLLL();
                        duetModel.setDuetOrigin(strLIZLLL != null ? strLIZLLL : "");
                        C750150TNy c750150TNyLJJJJI30 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL2 = c750150TNyLJJJJI30 != null ? c750150TNyLJJJJI30.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL2);
                        duetModel.setDuetLayoutMode(c708660RkDLJJIL2.LIZJ());
                        C750150TNy c750150TNyLJJJJI31 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL3 = c750150TNyLJJJJI31 != null ? c750150TNyLJJJJI31.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL3);
                        duetModel.setDuetLayoutDirection(Integer.valueOf(c708660RkDLJJIL3.LIZIZ()));
                        C750150TNy c750150TNyLJJJJI32 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL4 = c750150TNyLJJJJI32 != null ? c750150TNyLJJJJI32.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL4);
                        duetModel.setDuetVideoWidth(c708660RkDLJJIL4.LJI());
                        C750150TNy c750150TNyLJJJJI33 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL5 = c750150TNyLJJJJI33 != null ? c750150TNyLJJJJI33.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL5);
                        duetModel.setDuetVideoHeight(c708660RkDLJJIL5.LJ());
                        C750150TNy c750150TNyLJJJJI34 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL6 = c750150TNyLJJJJI34 != null ? c750150TNyLJJJJI34.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL6);
                        duetModel.setDuetVideoPath(c708660RkDLJJIL6.LJFF());
                        C750150TNy c750150TNyLJJJJI35 = draft.LJJJJI();
                        C708660RkD c708660RkDLJJIL7 = c750150TNyLJJJJI35 != null ? c750150TNyLJJJJI35.LJJIL() : null;
                        Intrinsics.checkNotNull(c708660RkDLJJIL7);
                        duetModel.setDuetAudioPath(c708660RkDLJJIL7.LIZ());
                    }
                    awemeDraftModelLJJIJ4.setDuet(duetModel);
                    if (CreationModelRefactor.LIZ()) {
                        C750150TNy c750150TNyLJJJJI36 = draft.LJJJJI();
                        String strLLIIJLIL = c750150TNyLJJJJI36 != null ? c750150TNyLJJJJI36.LLIIJLIL() : null;
                        C750150TNy c750150TNyLJJJJI37 = draft.LJJJJI();
                        Boolean boolValueOf = Boolean.valueOf((c750150TNyLJJJJI37 == null || c750150TNyLJJJJI37.LLIIJLIL() == null) ? false : true);
                        C750150TNy c750150TNyLJJJJI38 = draft.LJJJJI();
                        Float fValueOf = c750150TNyLJJJJI38 != null ? Float.valueOf(c750150TNyLJJJJI38.LJJJLL()) : null;
                        C750150TNy c750150TNyLJJJJI39 = draft.LJJJJI();
                        String strLJJJLZIJ = c750150TNyLJJJJI39 != null ? c750150TNyLJJJJI39.LJJJLZIJ() : null;
                        int iLJJJJLL = draft.LJJJJLL();
                        C750150TNy c750150TNyLJJJJI40 = draft.LJJJJI();
                        filterModel = new FilterModel(strLLIIJLIL, boolValueOf, fValueOf, strLJJJLZIJ, iLJJJJLL, c750150TNyLJJJJI40 != null ? c750150TNyLJJJJI40.LLIIL() : null, null, null, null);
                    } else {
                        filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                        C750150TNy c750150TNyLJJJJI41 = draft.LJJJJI();
                        filterModel.setEditFilterId(c750150TNyLJJJJI41 != null ? c750150TNyLJJJJI41.LLIIJLIL() : null);
                        C750150TNy c750150TNyLJJJJI42 = draft.LJJJJI();
                        filterModel.setEditedWithLightingFilter(Boolean.valueOf((c750150TNyLJJJJI42 == null || c750150TNyLJJJJI42.LLIIJLIL() == null) ? false : true));
                        C750150TNy c750150TNyLJJJJI43 = draft.LJJJJI();
                        filterModel.setFilterIntensity(c750150TNyLJJJJI43 != null ? Float.valueOf(c750150TNyLJJJJI43.LJJJLL()) : null);
                        C750150TNy c750150TNyLJJJJI44 = draft.LJJJJI();
                        filterModel.setFilterLocalPath(c750150TNyLJJJJI44 != null ? c750150TNyLJJJJI44.LJJJLZIJ() : null);
                        filterModel.setFilter(draft.LJJJJLL());
                        C750150TNy c750150TNyLJJJJI45 = draft.LJJJJI();
                        filterModel.setSelectedFilterResId(c750150TNyLJJJJI45 != null ? c750150TNyLJJJJI45.LLIIL() : null);
                    }
                    awemeDraftModelLJJIJ4.setFilter(filterModel);
                    GameModel gameModel = new GameModel(false, 0, false);
                    if (draft.LJLLI() == 1) {
                        C750150TNy c750150TNyLJJJJI46 = draft.LJJJJI();
                        gameModel.setScore(c750150TNyLJJJJI46 != null ? c750150TNyLJJJJI46.LJJLIIIJJI() : 0);
                    }
                    C750150TNy c750150TNyLJJJJI47 = draft.LJJJJI();
                    gameModel.setGame(c750150TNyLJJJJI47 != null ? c750150TNyLJJJJI47.LLLIIII() : false);
                    awemeDraftModelLJJIJ4.setGame(gameModel);
                    GlobalModel globalModel = new GlobalModel(null);
                    C750150TNy c750150TNyLJJJJI48 = draft.LJJJJI();
                    globalModel.setGlobalData(c750150TNyLJJJJI48 != null ? c750150TNyLJJJJI48.LJJLIIIJJIZ() : null);
                    awemeDraftModelLJJIJ4.setGlobal(globalModel);
                    ImportModel importModel = new ImportModel(null, 0, 0, false, 0, false, null, new ArrayList(), false, false, null, null, false, null, null, -1, false, false, false, null);
                    C750150TNy c750150TNyLJJJJI49 = draft.LJJJJI();
                    importModel.setAiCutData(c750150TNyLJJJJI49 != null ? c750150TNyLJJJJI49.LLILZIL() : null);
                    C750150TNy c750150TNyLJJJJI50 = draft.LJJJJI();
                    importModel.setVideoCount(c750150TNyLJJJJI50 != null ? c750150TNyLJJJJI50.LLJL() : 0);
                    C750150TNy c750150TNyLJJJJI51 = draft.LJJJJI();
                    importModel.setPhotoCount(c750150TNyLJJJJI51 != null ? c750150TNyLJJJJI51.LJZI() : 0);
                    C750150TNy c750150TNyLJJJJI52 = draft.LJJJJI();
                    importModel.setMusicClipMode(c750150TNyLJJJJI52 != null ? c750150TNyLJJJJI52.LLLIZZ() : false);
                    C750150TNy c750150TNyLJJJJI53 = draft.LJJJJI();
                    importModel.setClipSourceType(c750150TNyLJJJJI53 != null ? c750150TNyLJJJJI53.LLILZLL() : 0);
                    C750150TNy c750150TNyLJJJJI54 = draft.LJJJJI();
                    importModel.setMultiVideoUpload(c750150TNyLJJJJI54 != null ? c750150TNyLJJJJI54.LLLIIIIL() : false);
                    C750150TNy c750150TNyLJJJJI55 = draft.LJJJJI();
                    importModel.setFastImportForLog(c750150TNyLJJJJI55 != null ? c750150TNyLJJJJI55.LLLI() : false);
                    C750150TNy c750150TNyLJJJJI56 = draft.LJJJJI();
                    importModel.setFastImportResolution(c750150TNyLJJJJI56 != null ? c750150TNyLJJJJI56.LJJJJZI() : null);
                    C750150TNy c750150TNyLJJJJI57 = draft.LJJJJI();
                    importModel.setVideoImageMixFastImportData(c750150TNyLJJJJI57 != null ? c750150TNyLJJJJI57.LLJLILLLLZIIL() : null);
                    C750150TNy c750150TNyLJJJJI58 = draft.LJJJJI();
                    importModel.setClipSupportCut(c750150TNyLJJJJI58 != null ? c750150TNyLJJJJI58.LJIILLIIL() : false);
                    C750150TNy c750150TNyLJJJJI59 = draft.LJJJJI();
                    importModel.setStaticImageVideoContext(c750150TNyLJJJJI59 != null ? c750150TNyLJJJJI59.LLILZ() : null);
                    C750150TNy c750150TNyLJJJJI60 = draft.LJJJJI();
                    importModel.setImageData(c750150TNyLJJJJI60 != null ? c750150TNyLJJJJI60.LJJLIIJ() : null);
                    C750150TNy c750150TNyLJJJJI61 = draft.LJJJJI();
                    importModel.setFrom(c750150TNyLJJJJI61 != null ? c750150TNyLJJJJI61.LJJL() : 3);
                    C750150TNy c750150TNyLJJJJI62 = draft.LJJJJI();
                    importModel.setStickPointMode(c750150TNyLJJJJI62 != null ? c750150TNyLJJJJI62.LLLIZZ() : false);
                    C750150TNy c750150TNyLJJJJI63 = draft.LJJJJI();
                    importModel.setMusicSyncMode(c750150TNyLJJJJI63 != null ? c750150TNyLJJJJI63.LJLJL() : false);
                    C750150TNy c750150TNyLJJJJI64 = draft.LJJJJI();
                    importModel.setEnableDraftReSync(c750150TNyLJJJJI64 != null ? c750150TNyLJJJJI64.LJJJJL() : false);
                    C750150TNy c750150TNyLJJJJI65 = draft.LJJJJI();
                    importModel.setFastImport(c750150TNyLJJJJI65 != null ? c750150TNyLJJJJI65.LLLFZ() : false);
                    awemeDraftModelLJJIJ4.setImport(importModel);
                    C750150TNy c750150TNyLJJJJI66 = draft.LJJJJI();
                    if (c750150TNyLJJJJI66 == null || c750150TNyLJJJJI66.LJL() == null) {
                        liveModelLIZIZ = null;
                    } else {
                        C750150TNy c750150TNyLJJJJI67 = draft.LJJJJI();
                        liveModelLIZIZ = DataTransferHelperKt.LIZIZ(c750150TNyLJJJJI67 != null ? c750150TNyLJJJJI67.LJL() : null);
                    }
                    awemeDraftModelLJJIJ4.setLive(liveModelLIZIZ);
                    MicroApp microApp = new MicroApp(null, null, null);
                    C750150TNy c750150TNyLJJJJI68 = draft.LJJJJI();
                    microApp.setMicroAppId(c750150TNyLJJJJI68 != null ? c750150TNyLJJJJI68.LJLIL() : null);
                    C750150TNy c750150TNyLJJJJI69 = draft.LJJJJI();
                    microApp.setMicroAppModel(c750150TNyLJJJJI69 != null ? c750150TNyLJJJJI69.LJLILLLLZI() : null);
                    awemeDraftModelLJJIJ4.setMicroApp(microApp);
                    MusicModel musicModel = new MusicModel(null, null, false, null, 1.0d, false, null, null, false, null, null, 0, new ArrayList(), false, null, 0, null, null, null, false, 0, false, null, 1.0d, false, false, null, null, false, false, false, false, null, null, null, null);
                    C750150TNy c750150TNyLJJJJI70 = draft.LJJJJI();
                    musicModel.setSelectedFrom(c750150TNyLJJJJI70 != null ? c750150TNyLJJJJI70.LJLJJLL() : null);
                    C750150TNy c750150TNyLJJJJI71 = draft.LJJJJI();
                    musicModel.setFirstStickerMusicIds(c750150TNyLJJJJI71 != null ? c750150TNyLJJJJI71.LJJJZ() : null);
                    C750150TNy c750150TNyLJJJJI72 = draft.LJJJJI();
                    musicModel.setUseMusicBeforeEdit(c750150TNyLJJJJI72 != null ? c750150TNyLJJJJI72.LLJJJJJIL() : false);
                    C750150TNy c750150TNyLJJJJI73 = draft.LJJJJI();
                    musicModel.setEnableMusicLoop(Intrinsics.areEqual(c750150TNyLJJJJI73 != null ? c750150TNyLJJJJI73.LLLILZLLLI() : null, "on"));
                    C750150TNy c750150TNyLJJJJI74 = draft.LJJJJI();
                    musicModel.setEditMusicFrom(c750150TNyLJJJJI74 != null ? c750150TNyLJJJJI74.LJLJJL() : null);
                    C750150TNy c750150TNyLJJJJI75 = draft.LJJJJI();
                    musicModel.setUploadPath(c750150TNyLJJJJI75 != null ? c750150TNyLJJJJI75.LLJJJIL() : null);
                    C750150TNy c750150TNyLJJJJI76 = draft.LJJJJI();
                    musicModel.setCommerceMusic(c750150TNyLJJJJI76 != null ? c750150TNyLJJJJI76.LJIJJ() : false);
                    C750150TNy c750150TNyLJJJJI77 = draft.LJJJJI();
                    musicModel.setRecommendClip(c750150TNyLJJJJI77 != null ? c750150TNyLJJJJI77.LLLILZJ() : false);
                    awemeDraftModelLJJIJ4.setMusic(musicModel);
                    MVModel mVModel = new MVModel(null, 0, null, new ArrayList(), new ArrayList(), new ArrayList(), 0, false, false, null, null, 0, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), null, null, null, null, null, null, false, null, false, null, 0, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null);
                    C750150TNy c750150TNyLJJJJI78 = draft.LJJJJI();
                    mVModel.setMiscInfo(c750150TNyLJJJJI78 != null ? c750150TNyLJJJJI78.LJII() : null);
                    C750150TNy c750150TNyLJJJJI79 = draft.LJJJJI();
                    mVModel.setMvId((c750150TNyLJJJJI79 == null || (aVUploadMiscInfoStructLJII2 = c750150TNyLJJJJI79.LJII()) == null) ? null : aVUploadMiscInfoStructLJII2.mvThemeId);
                    C750150TNy c750150TNyLJJJJI80 = draft.LJJJJI();
                    if (c750150TNyLJJJJI80 != null && c750150TNyLJJJJI80.LLLIILIL()) {
                        C750150TNy c750150TNyLJJJJI81 = draft.LJJJJI();
                        mVModel.setSlideshowMvId((c750150TNyLJJJJI81 == null || (aVUploadMiscInfoStructLJII = c750150TNyLJJJJI81.LJII()) == null) ? null : aVUploadMiscInfoStructLJII.mvThemeId);
                    }
                    C750150TNy c750150TNyLJJJJI82 = draft.LJJJJI();
                    mVModel.setPhotoMvMusic(c750150TNyLJJJJI82 != null ? c750150TNyLJJJJI82.LLLILZ() : false);
                    C750150TNy c750150TNyLJJJJI83 = draft.LJJJJI();
                    mVModel.setPhotoMvMode1080p(c750150TNyLJJJJI83 != null ? c750150TNyLJJJJI83.LLLIL() : false);
                    C750150TNy c750150TNyLJJJJI84 = draft.LJJJJI();
                    mVModel.setClassicsMvModeResolution(c750150TNyLJJJJI84 != null ? c750150TNyLJJJJI84.LJIILL() : 0);
                    C750150TNy c750150TNyLJJJJI85 = draft.LJJJJI();
                    mVModel.setMvCreateVideoData(c750150TNyLJJJJI85 != null ? c750150TNyLJJJJI85.LJLJLLL() : null);
                    awemeDraftModelLJJIJ4.setMv(mVModel);
                    NearbyModel nearbyModel = new NearbyModel(null, null, null, null, null, null, false, null, null, new LinkedHashMap(), null, null);
                    C750150TNy c750150TNyLJJJJI86 = draft.LJJJJI();
                    if (c750150TNyLJJJJI86 != null && (publishExternalModelLLFZ = c750150TNyLJJJJI86.LLFZ()) != null) {
                        nearbyModel.setDistributedInNearbyFeed(publishExternalModelLLFZ.isOpenNearbyRecommendSwitch());
                        nearbyModel.setDefaultCircleId(publishExternalModelLLFZ.getNearbyPublishDefaultChoseCircleId());
                        nearbyModel.setDouyinCircleId(publishExternalModelLLFZ.getNearbyPublishChoseCircleId());
                        nearbyModel.setDouyinCircleName(publishExternalModelLLFZ.getNearbyPublishChoseCircleName());
                        nearbyModel.setDouyinCirclePublishType(publishExternalModelLLFZ.getNearbyPublishType());
                        Map<String, String> nearbyPublishMocParams = publishExternalModelLLFZ.getNearbyPublishMocParams();
                        if (nearbyPublishMocParams == null) {
                            nearbyPublishMocParams = new LinkedHashMap<>();
                        }
                        nearbyModel.setDouyinCircleMocParams(nearbyPublishMocParams);
                        nearbyModel.setSyncToNearbyFeed(publishExternalModelLLFZ.isAllowNearbyPublish());
                        nearbyModel.setDouyinNearbyPublishMode(publishExternalModelLLFZ.getNearbyPublishMode());
                        nearbyModel.setNearbyPublishInputGuide(publishExternalModelLLFZ.getNearbyPublishInputGuide());
                        nearbyModel.setTc21VideoLandingNearby(publishExternalModelLLFZ.isTC21VideoLandingNearby());
                    }
                    awemeDraftModelLJJIJ4.setNearby(nearbyModel);
                    PermissionModel permissionModel = new PermissionModel(0, 0, -1, 0, false, 0, new ArrayList(), null, null, false, 0, new ArrayList(), 0, null, null, new ArrayList());
                    C750150TNy c750150TNyLJJJJI87 = draft.LJJJJI();
                    permissionModel.setItemComment(c750150TNyLJJJJI87 != null ? c750150TNyLJJJJI87.LJIIZILJ() : 0);
                    C750150TNy c750150TNyLJJJJI88 = draft.LJJJJI();
                    permissionModel.setItemDownload(c750150TNyLJJJJI88 != null ? c750150TNyLJJJJI88.LJJIIZI() : 0);
                    C747830TFa.LIZ(draft.LJLJL());
                    AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.DRAFT_TO_NEW_DRAFT_FOR_PASS;
                    String strLJJIII = draft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                    C748930TJg.LJIIJ(draft.LJLJL(), new C1FTD(awemePermissionModifierTag, strLJJIII, null), permissionModel);
                    String strLJJIII2 = draft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
                    C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, strLJJIII2, null);
                    C750150TNy c750150TNyLJJJJI89 = draft.LJJJJI();
                    if (c750150TNyLJJJJI89 == null || (listLJJJJLL = c750150TNyLJJJJI89.LJJJJLL()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJJJJLL)) == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
                        arrayList3 = new ArrayList();
                    }
                    C748930TJg.LJII(c1ftd, permissionModel, arrayList3);
                    C750150TNy c750150TNyLJJJJI90 = draft.LJJJJI();
                    permissionModel.setVideoHideSearch(c750150TNyLJJJJI90 != null ? c750150TNyLJJJJI90.LIZJ() : 0);
                    C750150TNy c750150TNyLJJJJI91 = draft.LJJJJI();
                    if (c750150TNyLJJJJI91 != null && (strLJJJ = c750150TNyLJJJJI91.LJJJ()) != null) {
                        i = Integer.parseInt(strLJJJ);
                    }
                    permissionModel.setItemDuet(i);
                    C750150TNy c750150TNyLJJJJI92 = draft.LJJJJI();
                    permissionModel.setDownloadType(c750150TNyLJJJJI92 != null ? c750150TNyLJJJJI92.LJJIJ() : null);
                    awemeDraftModelLJJIJ4.setPermission(permissionModel);
                    POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                    C750150TNy c750150TNyLJJJJI93 = draft.LJJJJI();
                    pOIModel.setPoiId(c750150TNyLJJJJI93 != null ? c750150TNyLJJJJI93.LLF() : null);
                    C750150TNy c750150TNyLJJJJI94 = draft.LJJJJI();
                    pOIModel.setPoiData(c750150TNyLJJJJI94 != null ? c750150TNyLJJJJI94.LLD() : null);
                    C750150TNy c750150TNyLJJJJI95 = draft.LJJJJI();
                    pOIModel.setSaveLocation(c750150TNyLJJJJI95 != null ? c750150TNyLJJJJI95.LLIIIZ() : null);
                    awemeDraftModelLJJIJ4.setPoi(C2268221DjV.LIZ().getPoiService().LJIIL(pOIModel, pOIModel.getPoiId()));
                    awemeDraftModelLJJIJ4.setProp(C0TMP.LIZ(draft));
                    awemeDraftModelLJJIJ4.setPublish(C749390TLa.LIZ(draft));
                    ReactionModel reactionModel = new ReactionModel(null);
                    C750150TNy c750150TNyLJJJJI96 = draft.LJJJJI();
                    reactionModel.setReactionparams(c750150TNyLJJJJI96 != null ? c750150TNyLJJJJI96.LLII() : null);
                    awemeDraftModelLJJIJ4.setReactionModel(reactionModel);
                    RedPacketModel redPacketModel = new RedPacketModel(null, null);
                    C750150TNy c750150TNyLJJJJI97 = draft.LJJJJI();
                    redPacketModel.setRedPacketInfo(c750150TNyLJJJJI97 != null ? c750150TNyLJJJJI97.LLIIIJ() : null);
                    awemeDraftModelLJJIJ4.setRedPacket(redPacketModel);
                    awemeDraftModelLJJIJ4.setReport(C0TOE.LIZ(draft));
                    SecurityModel securityModel = new SecurityModel(null, null, null, null, null, new ArrayList(), null, null, null, new ArrayList());
                    C750150TNy c750150TNyLJJJJI98 = draft.LJJJJI();
                    securityModel.setShootPhotoFramePath(c750150TNyLJJJJI98 != null ? c750150TNyLJJJJI98.LJZL() : null);
                    C750150TNy c750150TNyLJJJJI99 = draft.LJJJJI();
                    securityModel.setExtractFramesModel(c750150TNyLJJJJI99 != null ? c750150TNyLJJJJI99.LJJJJZ() : null);
                    awemeDraftModelLJJIJ4.setSecurity(securityModel);
                    ShareModel shareModel = new ShareModel(null, null, null, null, null, null, false, false, false);
                    C750150TNy c750150TNyLJJJJI100 = draft.LJJJJI();
                    shareModel.setSourceInfo(c750150TNyLJJJJI100 != null ? c750150TNyLJJJJI100.LLILLL() : null);
                    shareModel.setSyncPlatForms(draft.LLIFFJFJJ());
                    awemeDraftModelLJJIJ4.setShare(shareModel);
                    awemeDraftModelLJJIJ4.setSmartVideo(C0TOM.LIZ(draft));
                    awemeDraftModelLJJIJ4.setSocial(C0TGV.LIZ(draft));
                    StoryModel storyModel = new StoryModel(new ArrayList(), null);
                    C750150TNy c750150TNyLJJJJI101 = draft.LJJJJI();
                    if (c750150TNyLJJJJI101 == null || (listLLJJIII = c750150TNyLJJJJI101.LLJJIII()) == null || (arrayList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLLJJIII)) == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    storyModel.setTexts(arrayList4);
                    C750150TNy c750150TNyLJJJJI102 = draft.LJJJJI();
                    storyModel.setUsepaint(c750150TNyLJJJJI102 != null ? Boolean.valueOf(c750150TNyLJJJJI102.LLJJJJLIIL()) : null);
                    awemeDraftModelLJJIJ4.setStory(storyModel);
                    awemeDraftModelLJJIJ4.setTextmode(C750550TPm.LIZ(draft));
                    awemeDraftModelLJJIJ4.setTech(C750540TPl.LIZ(draft));
                    awemeDraftModelLJJIJ4.setTranscoding(C0T6M.LIZ(draft));
                    awemeDraftModelLJJIJ4.setUg(C750560TPn.LIZ(draft));
                    awemeDraftModelLJJIJ4.setVideo(C749960TNf.LIZ(draft));
                    awemeDraftModelLJJIJ4.setShoot(C0TO7.LIZ(draft));
                }
                return draft;
            }

            @Override // X.InterfaceC703280RbX
            public final VideoPublishEditModel LIZ(AwemeDraft draft, String str) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
                if (str == null) {
                    str = "DraftService";
                }
                return interfaceC744470T2cLJIIZILJ.LJJJI(draft, null, str);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new DraftDataWatcher();
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426420Gh3() { // from class: X.0GhE
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                AwemeDraft awemeDraft;
                C426540GhF c426540GhF = (C426540GhF) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426540GhF, "<this>");
                BriefAwemeDraft briefAwemeDraft = c426540GhF.LIZJ.LIZ;
                if (briefAwemeDraft instanceof AwemeDraft) {
                    awemeDraft = (AwemeDraft) briefAwemeDraft;
                } else {
                    AwemeDraft awemeDraftQueryDraft = DraftQueryComponent.LJFF.queryDraft(briefAwemeDraft.LIZIZ());
                    if (awemeDraftQueryDraft != null) {
                        awemeDraft = awemeDraftQueryDraft;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("no draft with key=");
                        sb.append(briefAwemeDraft.LIZIZ());
                        sb.append(" in db");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
                c426540GhF.LIZ(awemeDraft, "drift_value_draft_full_data");
                String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
                DraftDeleteComponent draftDeleteComponent = DraftDeleteComponent.LJFF;
                Intrinsics.checkNotNull(strLJJIJIIJI);
                if (draftDeleteComponent.delete(strLJJIJIIJI)) {
                } else {
                    throw new IllegalStateException("DatabaseDelete: delete failed");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426420Gh3() { // from class: X.0TTq
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                MultiEditVideoRecordData multiEditVideoRecordData;
                EditPreviewInfo editPreviewInfoLLFFF;
                List<EditVideoSegment> videoList;
                String audioPath;
                EditPreviewInfo editPreviewInfoLLFFF2;
                IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
                EditPreviewInfo editPreviewInfoLLFFF3;
                ImportModel importModel;
                Intrinsics.checkNotNullParameter(abstractC426390Gh0, "<this>");
                Object obj = ((LinkedHashMap) abstractC426390Gh0.LIZ).get("drift_value_draft_full_data");
                String coverPath = null;
                if (!(obj instanceof AwemeDraft)) {
                    obj = null;
                }
                AwemeDraft awemeDraft = (AwemeDraft) obj;
                if (awemeDraft != null) {
                    String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
                    DraftPathService draftPathServiceLIZJ = DraftPathService.Companion.LIZJ(strLJJIJIIJI);
                    String strLJIJJ = AwemeDraftExtension.LJIJJ(awemeDraft);
                    LIZIZ(draftPathServiceLIZJ, C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(strLJJIJIIJI), "new_draft");
                    StringBuilder sb = StringBuilderCache.get();
                    String str = C1FEY.LIZJ;
                    sb.append(str);
                    sb.append(new File(strLJIJJ).getName());
                    LIZIZ(draftPathServiceLIZJ, StringBuilderCache.release(sb), "old_draft");
                    MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
                    if (multiEditVideoStatusRecordDataLJJLJLI != null) {
                        multiEditVideoRecordData = multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData;
                    } else {
                        multiEditVideoRecordData = null;
                    }
                    if (multiEditVideoRecordData != null && (importModel = awemeDraft.LJJIJ().getImport()) != null && importModel.getFrom() == 0) {
                        LIZIZ(draftPathServiceLIZJ, strLJIJJ, "workdir");
                    } else if (awemeDraft.LLJILJIL()) {
                        LIZIZ(draftPathServiceLIZJ, strLJIJJ, "workdir");
                        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
                        if (c750150TNyLJJJJI != null && (editPreviewInfoLLFFF2 = c750150TNyLJJJJI.LLFFF()) != null) {
                            coverPath = editPreviewInfoLLFFF2.getDraftDir();
                        }
                        LIZIZ(draftPathServiceLIZJ, coverPath, "");
                    } else if (awemeDraft.LLJILJILJ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(VideoPublishEditModel.getImageEditRootDir());
                        sb2.append("synthetic_pic");
                        LIZIZ(draftPathServiceLIZJ, StringBuilderCache.release(sb2), "image_edit_synthetic_dir");
                    } else if (awemeDraft.LLJ()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("duet/");
                        sb3.append(strLJJIJIIJI);
                        LIZIZ(draftPathServiceLIZJ, StringBuilderCache.release(sb3), "duet");
                    } else if (awemeDraft.LLJJI()) {
                        LiveModel liveModelLJJLIIIJLLLLLLLZ = awemeDraft.LJJLIIIJLLLLLLLZ();
                        if (liveModelLJJLIIIJLLLLLLLZ != null) {
                            coverPath = liveModelLJJLIIIJLLLLLLLZ.getFilePath();
                        }
                        LIZIZ(draftPathServiceLIZJ, coverPath, "live");
                    } else if (awemeDraft.LLJJIJIIJIL()) {
                        LIZIZ(draftPathServiceLIZJ, awemeDraft.LJJLJ(), "");
                    } else if (awemeDraft.LLIILZL() != null) {
                        VideoImageMixFastImportData videoImageMixFastImportDataLLIILZL = awemeDraft.LLIILZL();
                        if (videoImageMixFastImportDataLLIILZL != null) {
                            coverPath = videoImageMixFastImportDataLLIILZL.getCoverPath();
                        }
                        LIZIZ(draftPathServiceLIZJ, coverPath, "");
                    } else {
                        C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
                        if (c750150TNyLJJJJI2 != null && (editPreviewInfoLLFFF = c750150TNyLJJJJI2.LLFFF()) != null && (videoList = editPreviewInfoLLFFF.getVideoList()) != null) {
                            for (EditVideoSegment editVideoSegment : videoList) {
                                if (!StringsKt__StringsKt.contains$default((CharSequence) editVideoSegment.getVideoPath(), (CharSequence) "files/tmp", false, 2, (Object) null)) {
                                    String videoPath = editVideoSegment.getVideoPath();
                                    Intrinsics.checkNotNull(strLJJIJIIJI);
                                    if (StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) strLJJIJIIJI, false, 2, (Object) null)) {
                                        LIZIZ(draftPathServiceLIZJ, editVideoSegment.getVideoPath(), "preview");
                                    }
                                }
                                String audioPath2 = editVideoSegment.getAudioPath();
                                if (audioPath2 != null && !StringsKt__StringsKt.contains$default((CharSequence) audioPath2, (CharSequence) "files/tmp", false, 2, (Object) null) && (audioPath = editVideoSegment.getAudioPath()) != null) {
                                    Intrinsics.checkNotNull(strLJJIJIIJI);
                                    if (StringsKt__StringsKt.contains$default((CharSequence) audioPath, (CharSequence) strLJJIJIIJI, false, 2, (Object) null)) {
                                        LIZIZ(draftPathServiceLIZJ, editVideoSegment.getAudioPath(), "preview");
                                    }
                                }
                            }
                        }
                        LIZIZ(draftPathServiceLIZJ, strLJIJJ, "workdir");
                    }
                    C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
                    if (c750150TNyLJJJJI3 != null && (editPreviewInfoLLFFF3 = c750150TNyLJJJJI3.LLFFF()) != null) {
                        String[] reverseVideoArray = editPreviewInfoLLFFF3.getReverseVideoArray();
                        if (reverseVideoArray != null) {
                            for (String str2 : reverseVideoArray) {
                                LIZIZ(draftPathServiceLIZJ, str2, "reverseVideoArray");
                            }
                        }
                        String[] reverseAudioArray = editPreviewInfoLLFFF3.getReverseAudioArray();
                        if (reverseAudioArray != null) {
                            for (String str3 : reverseAudioArray) {
                                LIZIZ(draftPathServiceLIZJ, str3, "reverseAudioArray");
                            }
                        }
                        String[] tempVideoArray = editPreviewInfoLLFFF3.getTempVideoArray();
                        if (tempVideoArray != null) {
                            for (String str4 : tempVideoArray) {
                                LIZIZ(draftPathServiceLIZJ, str4, "tempVideoArray");
                            }
                        }
                    }
                    List<EditVideoSegment> listLJIIJJI = AwemeDraftExtension.LJIIJJI(awemeDraft);
                    if (listLJIIJJI != null && (!listLJIIJJI.isEmpty())) {
                        for (EditVideoSegment editVideoSegment2 : listLJIIJJI) {
                            LIZIZ(draftPathServiceLIZJ, editVideoSegment2.getVideoPath(), "segment.video");
                            LIZIZ(draftPathServiceLIZJ, editVideoSegment2.getAudioPath(), "segment.audio");
                        }
                    }
                    InfoStickerModel infoStickerModelLJJLIIIJ = awemeDraft.LJJLIIIJ();
                    if (infoStickerModelLJJLIIIJ != null && !CollectionUtils.isEmpty(infoStickerModelLJJLIIIJ.stickers)) {
                        for (StickerItemModel stickerItemModel : infoStickerModelLJJLIIIJ.stickers) {
                            if (stickerItemModel.isPin) {
                                LIZIZ(draftPathServiceLIZJ, stickerItemModel.pinAlgorithmFile, "pin");
                            }
                        }
                    }
                    LIZIZ(draftPathServiceLIZJ, C0RUV.LIZ(strLJJIJIIJI), "");
                    C0RUV.LIZIZ(ShortVideoContext.LJLLL(awemeDraft.LLILII()));
                    C715310Ruw.LJ("", new ALambdaS543S0200000_18(awemeDraft, draftPathServiceLIZJ, 37));
                    C420520GUd.LIZJ(strLJJIJIIJI);
                    C2268221DjV.LIZ().LJLJL().LIZJ().LJIIIZ(awemeDraft);
                    LIZIZ(draftPathServiceLIZJ, StickerBitmapResizeHelperKt.LIZIZ, "");
                    InterfaceC751640TTr businessGoodsService = C2268221DjV.LIZ().getBusinessGoodsService();
                    Intrinsics.checkNotNull(strLJJIJIIJI);
                    businessGoodsService.getClass();
                    C1027220cjF.LIZIZ().businessGoodsDraftInfoRemoveUserSetting(strLJJIJIIJI);
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                        String strLJJIJIIJI2 = awemeDraft.LJJIJIIJI();
                        Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI2, "getDraftPrimaryKey(...)");
                        AICreationTaskInfo aICreationTaskInfoByDraftId = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfoByDraftId(strLJJIJIIJI2);
                        if (aICreationTaskInfoByDraftId != null) {
                            iAICreationQueueServiceAiCreationQueueService.clearTaskInfo(CollectionsKt__CollectionsJVMKt.listOf(aICreationTaskInfoByDraftId.getTaskId()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("Error with drift value: DRIFT_VALUE_DRAFT_FULL_DATA");
            }

            public static void LIZIZ(DraftPathService draftPathService, String str, String str2) {
                if (str != null && !Intrinsics.areEqual(str, C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null))) {
                    File file = new File(str);
                    if (!draftPathService.LJIIIIZZ(file)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[DeleteDraftTask] ");
                        sb.append(str2);
                        sb.append(" Cannot delete a user file: ");
                        sb.append(file.getPath());
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[DeleteDraftTask] ");
                    sb2.append(str2);
                    sb2.append(" delete file: ");
                    sb2.append(str);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                    if (file.isDirectory()) {
                        FileUtils.LJIIZILJ(file);
                    } else {
                        FileUtils.LJIJI(file.getAbsolutePath());
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<VideoPublishEditModel>() { // from class: X.0Ggp
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                AwemeDraft awemeDraft = c426350Ggw.LIZJ.LIZIZ;
                if (awemeDraft != null && ((Number) AwemeDraftExtension.LJFF(1, awemeDraft).getFirst()).intValue() != 0) {
                    throw new IllegalStateException();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<VideoPublishEditModel>() { // from class: X.0Gh6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) throws DraftCopyException {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    List<C426470Gh8<InterfaceC426440Gh5>> listLIZ = SaveDraftBizKt.LIZ(awemeDraft, (VideoPublishEditModel) c426320Ggt.LIZJ);
                    c426350Ggw.LIZ(listLIZ, "drift_value_handlers");
                    String path = DraftPathService.Companion.LIZ(awemeDraft).LIZ.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    if (DraftRepositoryUtilsKt.LIZLLL(listLIZ, path, new ALambdaS893S0100000_9(c426350Ggw, (C426350Ggw<VideoPublishEditModel>) 735))) {
                        HashMap map = new HashMap();
                        Iterator it = ((ArrayList) listLIZ).iterator();
                        while (it.hasNext()) {
                            C426470Gh8 c426470Gh8 = (C426470Gh8) it.next();
                            ((InterfaceC426440Gh5) c426470Gh8.LIZ).LJ(c426350Ggw.LIZJ);
                            ((InterfaceC426440Gh5) c426470Gh8.LIZ).LIZ(c426350Ggw.LIZJ);
                            map.putAll(((InterfaceC426440Gh5) c426470Gh8.LIZ).LIZJ());
                        }
                        NleTrackUpdateHandler.LIZ(c426350Ggw.LIZJ, map);
                        return;
                    }
                    throw new DraftCopyException("No space left on device");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<VideoPublishEditModel>() { // from class: X.0Gh7
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) throws DraftCopyResultCheckException {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    DraftSaveFrom draftSaveFrom = c426320Ggt.LIZ;
                    Object obj = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_handlers");
                    if (!(obj instanceof List)) {
                        obj = null;
                    }
                    List list = (List) obj;
                    if (list != null) {
                        if (awemeDraft.LLJ() || awemeDraft.LLJJI()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start generate checksum: creation id = ");
                            sb.append(awemeDraft.LJJIII());
                            C426430Gh4.LIZ(StringBuilderCache.release(sb));
                            C751120TRr.LIZIZ(awemeDraft);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("end generate checksum: creation id = ");
                            sb2.append(awemeDraft.LJJIII());
                            C426430Gh4.LIZ(StringBuilderCache.release(sb2));
                        }
                        C0TSD c0tsdLIZ = DraftFileChecker.LIZ(awemeDraft, draftSaveFrom, CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(459), 30, null));
                        if (c0tsdLIZ.LIZ != 0) {
                            throw new DraftCopyResultCheckException(c0tsdLIZ.toString());
                        }
                        return;
                    }
                    throw new IllegalStateException("cannot get saveHandlers");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<VideoPublishEditModel>() { // from class: X.0Ggu
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) throws DraftDatabaseSaveException {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    boolean zSaveDraft = DraftSaveComponent.LJFF.saveDraft(awemeDraft, c426320Ggt.LIZLLL);
                    EditPageModelExtension.LJI(awemeDraft);
                    if (!zSaveDraft) {
                        throw new DraftDatabaseSaveException(-1L, (String) null);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<VideoPublishEditModel>() { // from class: X.0Ggy
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                long jLongValue;
                boolean zBooleanValue;
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    DraftSaveFrom draftSaveFrom = c426320Ggt.LIZ;
                    VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) c426320Ggt.LIZJ;
                    Object obj = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_start_time");
                    Object obj2 = null;
                    if (!(obj instanceof Long)) {
                        obj = null;
                    }
                    Long l = (Long) obj;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = Long.MAX_VALUE;
                    }
                    Object obj3 = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_need_notify");
                    if (!(obj3 instanceof Boolean)) {
                        obj3 = null;
                    }
                    Boolean bool = (Boolean) obj3;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    Object obj4 = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_handlers");
                    if (obj4 instanceof List) {
                        obj2 = obj4;
                    }
                    List list = (List) obj2;
                    if (list != null) {
                        DraftMobService.LJIIIIZZ(0L, awemeDraft, "success", draftSaveFrom, jLongValue, videoPublishEditModel, null, BalanceExecutionNormalLow.ID);
                        InfiniDraftService.LIZ.getClass();
                        InfiniDraftService.LIZLLL(draftSaveFrom, awemeDraft);
                        if (zBooleanValue) {
                            C2268221DjV.LIZ().LJJIIZ();
                            IDraftDataWatcher dataWatcher = DraftServiceOld.LIZ.getDataWatcher();
                            dataWatcher.notifyDraftUpdate(awemeDraft);
                            dataWatcher.notifyDraftSave(awemeDraft);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC426440Gh5) ((C426470Gh8) it.next()).LIZ).LIZLLL(c426350Ggw.LIZJ);
                        }
                        if (draftSaveFrom != DraftSaveFrom.PRE_PUBLISH && draftSaveFrom != DraftSaveFrom.UPDATE_SYS) {
                            C0RXV.LIZLLL();
                        } else {
                            C0RXV.LJ();
                        }
                        String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
                        if (strLJJIJIIJI != null) {
                            Keva keva = C426110GgY.LIZIZ;
                            Set<String> stringSet = keva.getStringSet("key_draft_db_upgrade_part_damaged_drafts", new LinkedHashSet());
                            if (stringSet.remove(strLJJIJIIJI)) {
                                keva.storeStringSet("key_draft_db_upgrade_part_damaged_drafts", stringSet);
                                DraftMobUtils.LJIILJJIL(awemeDraft);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("cannot get saveHandlers");
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<CreationData>() { // from class: X.0Ggr
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                DraftSaveFrom draftSaveFrom = c426320Ggt.LIZ;
                CreationData creationData = (CreationData) c426320Ggt.LIZJ;
                InfiniDraftService.LIZ.getClass();
                C426340Ggv c426340GgvLIZJ = InfiniDraftService.LIZJ(creationData, draftSaveFrom);
                if (c426340GgvLIZJ.LIZ == 0) {
                    CreationDataDraftExtKt.LIZLLL(c426350Ggw.LIZJ.LIZIZ, creationData, "InfiniForemathDeal");
                    return;
                }
                throw new DraftSaveException(c426340GgvLIZJ);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<CreationData>() { // from class: X.0Ggq
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                DraftSaveFrom draftSaveFrom = c426320Ggt.LIZ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    C426380Ggz.LIZIZ(draftSaveFrom, awemeDraft);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<CreationData>() { // from class: X.0Ggs
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                c426350Ggw.LIZJ.getClass();
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                CreationData creationData = (CreationData) c426320Ggt.LIZJ;
                DraftVisibility draftVisibility = c426320Ggt.LIZLLL;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null && !DraftSaveComponent.LJFF.saveDraft(awemeDraft, draftVisibility)) {
                    throw new DraftSaveException(new C426340Ggv(creationData, 1, "save db failed"));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InterfaceC426400Gh1<CreationData>() { // from class: X.0Ggx
            @Override // X.InterfaceC426410Gh2
            public final void LIZ(AbstractC426390Gh0 abstractC426390Gh0) {
                boolean zBooleanValue;
                long jLongValue;
                C426350Ggw c426350Ggw = (C426350Ggw) abstractC426390Gh0;
                Intrinsics.checkNotNullParameter(c426350Ggw, "<this>");
                Object obj = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_need_notify");
                Object obj2 = null;
                if (!(obj instanceof Boolean)) {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                C426320Ggt<T> c426320Ggt = c426350Ggw.LIZJ;
                CreationData creationData = (CreationData) c426320Ggt.LIZJ;
                AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
                if (awemeDraft != null) {
                    DraftSaveFrom draftSaveFrom = c426320Ggt.LIZ;
                    Object obj3 = ((LinkedHashMap) c426350Ggw.LIZ).get("drift_value_start_time");
                    if (obj3 instanceof Long) {
                        obj2 = obj3;
                    }
                    Long l = (Long) obj2;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = Long.MAX_VALUE;
                    }
                    if (zBooleanValue) {
                        C2268221DjV.LIZ().LJJIIZ();
                        IDraftDataWatcher dataWatcher = DraftServiceOld.LIZ.getDataWatcher();
                        dataWatcher.notifyDraftSave(awemeDraft);
                        dataWatcher.notifyDraftUpdate(awemeDraft);
                    }
                    DraftMobService.LJIIL(draftSaveFrom);
                    InfiniDraftMobService.LIZJ(0, null, creationData, draftSaveFrom, jLongValue, "");
                    if (draftSaveFrom != DraftSaveFrom.PRE_PUBLISH && draftSaveFrom != DraftSaveFrom.UPDATE_SYS) {
                        C0RXV.LIZLLL();
                    } else {
                        C0RXV.LJ();
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Keva.getRepo("feedback_creation_id_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws TimeoutException {
        throw new TimeoutException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new TemplateCollectModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new GenericEffectCategoryPostProcessor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C418870GNu(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AigcAbilityServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AigcAsyncTemplateConsumeDurationLogic();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AigcTaskServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C428480GkN(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CKTemplateDownload();
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C429640GmF(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GLU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GLU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Object() { // from class: X.0GT0
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Object() { // from class: X.0GSz
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C500380Jd3.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C418640GMx();
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Object() { // from class: X.0GNB
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AbstractC753930Tb2() { // from class: X.0GGA
            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AbstractC753930Tb2() { // from class: X.0GEm
            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof AICreationTaskInfo) {
                        if (next != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[wave end]: taskInfo : ");
                            sb.append(next);
                            C417920GKd.LJII(StringBuilderCache.release(sb));
                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                            return;
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C416810GFw(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C1I4U(new Executor() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.executor.AigcTaskExecutor$mainExecutor$2$1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(runnable, 455));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$781(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$782(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$783(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$784(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$785(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$786(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$788(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$795(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new GenericEffectCategoryPostProcessor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$797(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new CKTemplateDownload();
    }

    public static /* bridge */ /* synthetic */ Object invoke$798(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new InfiniLivePhotoBottomLoadingPanelScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$800(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$801(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C405860Foz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$806(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Observer<Boolean>() { // from class: X.0GCB
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(Boolean bool) {
                Keva keva;
                if (bool.booleanValue()) {
                    if (MiraCastMonitor.LJ == MiraCastMonitor.MiraCastState.START && MiraCastMonitor.LIZ != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - MiraCastMonitor.LIZ;
                        Keva keva2 = MiraCastMonitor.LIZJ;
                        if (keva2 != null) {
                            keva2.storeLong("mirrorTime", jCurrentTimeMillis);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (MiraCastMonitor.LJ != MiraCastMonitor.MiraCastState.START || (keva = MiraCastMonitor.LIZJ) == null) {
                    return;
                }
                keva.storeLong("mirrorTime", 0L);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$807(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new DisplayManager.DisplayListener() { // from class: com.ss.android.ugc.aweme.util.MiraCastMonitor$displayListener$2$1
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i) {
                if (!MiraCastMonitor.LIZJ()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(MiraCastMonitor.LIZLLL, Dispatchers.getMain(), null, new MiraCastMonitor$displayListener$2$1$onDisplayAdded$1(i, null), 2, null);
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i) {
                if (!MiraCastMonitor.LIZJ()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(MiraCastMonitor.LIZLLL, Dispatchers.getMain(), null, new MiraCastMonitor$displayListener$2$1$onDisplayRemoved$1(i, null), 2, null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$808(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$809(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new RedPacketSendTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$810(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new RedPacketSendTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$811(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new AbstractC753930Tb2() { // from class: X.0GoA
            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                UploadSaveModel saveModel;
                InfiniPackData infiniPackData;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof C744950T3y) {
                        if (next != null) {
                            CreationData creationData = ((C744950T3y) next).LIZ;
                            try {
                                if (CreationReviewerExtKt.LLZZZIL(creationData) && (saveModel = creationData.getPublishModel().getSaveModel()) != null && saveModel.isSaveLocal() && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null) {
                                    String outputPath = infiniPackData.getSyntheticData().getImageUploadData().getOutputPath();
                                    if (!TextUtils.isEmpty(outputPath)) {
                                        try {
                                            String creationId = creationData.getEditContextModel().getCreationId();
                                            if (creationId == null) {
                                                creationId = UUID.randomUUID().toString();
                                                Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
                                            }
                                            String strLIZ = C0TZA.LIZ(creationId, outputPath);
                                            if (strLIZ != null) {
                                                File fileLIZ = C1898770zOy.LIZ(strLIZ, false);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(FilesKt__UtilsKt.getNameWithoutExtension(fileLIZ));
                                                sb.append(System.currentTimeMillis());
                                                sb.append(".jpg");
                                                String strRelease = StringBuilderCache.release(sb);
                                                C2268221DjV.LIZ().LJIIL().LIZIZ(creationData, strLIZ);
                                                C1893040zFj.LJFF(2, fileLIZ.getAbsolutePath(), strRelease, false, false, null);
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.com.sin34", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                            C1G59.LJIIIZ(C0GHI.LIZIZ, e);
                                        }
                                    }
                                }
                                return;
                            } finally {
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                            }
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$817(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$819(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$823(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return SlideEffectDowngradeCategory.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$826(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return SlideEffectDowngradeCategory.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$831(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$832(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$833(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$838(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LoraMultiPortraitManagerUIScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$839(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return LoraMultiPortraitConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$840(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LoraPortraitManagerUIScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$844(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$845(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GWO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$851(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C424260GdZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$859(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C1GAI.LIZ(6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$860(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return TEEffectUtils.getEffectVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$869(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return LoraMultiPortraitConfig.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$874(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new SettingKey<Integer>() { // from class: X.0Fpj
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C406600FqB.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (IAigcRecordApi) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", IAigcRecordApi.class, 1888, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C406600FqB.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C1868270ybm.LIZJ.LJIIJJI("AlbumLivePhotoApi", "fetchEffect fail.");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        RecyclerView.RecycledViewPool recycledViewPool = new RecyclerView.RecycledViewPool();
        recycledViewPool.setMaxRecycledViews(0, 30);
        return recycledViewPool;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new SettingKey<Boolean>() { // from class: X.0Fqa
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        return layoutTransition;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C406340Fpl.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new SettingKey<Boolean>() { // from class: X.0FqL
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ABManager.getInstance().getStringValue(true, "tool_record_inspire_ai_icon", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (curSecUserId == null) {
            return "";
        }
        return curSecUserId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        return new C1I4U(serialExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_order_center_subtitle_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_multiple_styles_extra_effect_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_multiple_styles_regenerate_count_limit", 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ABManager.getInstance().getStringValue(true, "tools_ai_creation_lora_ugc_support_msg_effect_id", 31744, "113943609");
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_image_publish_exclude_system_upload", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("publish_data_video_cover_load_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("debug_tools_save_local_bach_frames", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int i;
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            i = 1;
        } else {
            i = 2;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.ensureReady().cloudAlbumService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new EffectUGCDownloader("EffectFetchServiceImpl", "preload");
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (RecommendPromptsApi) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", RecommendPromptsApi.class, 1888, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity instanceof MultiLoraTaskDetailActivity) {
            ((MultiLoraTaskDetailActivity) validTopActivity).finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(AICreationLoraSupportLivePhoto.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(AICreationQueueQueryTaskInterval.INSTANCE.getValue() * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(AICreationQueueQueryTaskSize.INSTANCE.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C1G59.LJIILJJIL(C0GE0.LIZIZ, "ai_creation_async", "inner push onDismiss");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ToolsLogUtil.i(C0GE0.LIZIZ, "queryTaskWhenAppForeground onFailed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C2268221DjV.LIZ().LJJJI().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ABManager.getInstance().getStringValue(true, "tools_aigc_library_second_title", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ABManager.getInstance().getStringValue(true, "tools_aigc_library_title", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ALog.w("CoCreatorEditActivityLauncher", "login cancelled");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        return new C1I4U(serialExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (RedPacketApi) CreativeNetworkFactory.LIZ("https://minigame.zijieapi.com", RedPacketApi.class, 1004, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Map map = (Map) PublishTitleTemplateTagMap.LIZIZ.getValue();
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("social_text_save_transparent_file_count", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_request_callback_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_sync_task_crash_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_tip_past_memory_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C1826830xWw c1826830xWw = new C1826830xWw(new GenericTemplate(null));
        c1826830xWw.LIZ = "id_fake_header";
        return c1826830xWw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C2268221DjV.LIZ().LJJJJZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.firstFetchCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (String) SlideEffectDowngradeCategory.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Pair("photo_recommend", "拍照");
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Pair("photo_recommend", "拍照");
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(CategoryEffectFetchByPageExperiment.firstFetchCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (String) SlideEffectDowngradeCategory.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (MvApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), MvApi.class, 1205, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.aiCreationQueueService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C426570GhI.LIZ("draft_restore_task", "草稿服务（旧）", "恢复任务");
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C426570GhI.LIZ("draft_save_task", "草稿服务（旧）", "保存任务");
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0GEJ() { // from class: X.0GEH
            @Override // X.C0GEJ
            public final void LIZ(DraftSaveFrom saveFrom, AwemeDraft draft) {
                InfiniProjectData infiniProjectData;
                InfiniEditEffectData editPageEffectData;
                String nleString;
                Intrinsics.checkNotNullParameter(draft, "draft");
                Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
                if (saveFrom != DraftSaveFrom.AI_CREATION_QUEUE && saveFrom != DraftSaveFrom.AI_CREATION && saveFrom != DraftSaveFrom.AIGC) {
                    C0GEI c0gei = new ToolsLogBusiness() { // from class: X.0GEI
                    };
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[AIGCNLErrorSaveChecker] aigc_unify:");
                    sb.append("跳过 AIGCNLErrorSaveChecker 检查");
                    C1G59.LIZJ(c0gei, StringBuilderCache.release(sb));
                    return;
                }
                String stackTraceString = Log.getStackTraceString(new Exception());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                C0GEI c0gei2 = new ToolsLogBusiness() { // from class: X.0GEI
                };
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[AIGCNLErrorSaveChecker] aigc_unify:");
                sb2.append(stackTraceString);
                C1G59.LIZJ(c0gei2, StringBuilderCache.release(sb2));
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = draft.LJJLIIIIJ();
                EditPageSlideEffectMobModel editPageSlideEffectMobModel = null;
                if (!(infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) || (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) == null) {
                    return;
                }
                try {
                    InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData());
                    if (infiniPackData != null && (nleString = infiniPackData.getNleString()) != null && nleString.length() != 0) {
                        return;
                    }
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniProjectData.getPackData());
                    if (infiniPackData2 != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null) {
                        editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
                    }
                    CreativeMonitorExperiment.LJII("ai_draft_crash", new ALambdaS232S0300000_9(draft, editPageSlideEffectMobModel, infiniProjectData, 58));
                    String stackTraceString2 = Log.getStackTraceString(new Exception("aigc draft nleString empty"));
                    Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[AIGCNLErrorSaveChecker] aigc_unify:");
                    sb3.append(stackTraceString2);
                    C1G59.LJI(c0gei2, StringBuilderCache.release(sb3));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.mon.sav2.AIGCNLErrorSaveChecker", "odrsasu", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Error while processing draft: ");
                    sb4.append(e.getMessage());
                    String strRelease = StringBuilderCache.release(sb4);
                    C0GEI c0gei3 = new ToolsLogBusiness() { // from class: X.0GEI
                    };
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[AIGCNLErrorSaveChecker] aigc_unify:");
                    sb5.append(strRelease);
                    C1G59.LJI(c0gei3, StringBuilderCache.release(sb5));
                }
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (IFeedbackRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), IFeedbackRequest.class, 1501, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C2268221DjV.LIZ().LJJJI().LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_image_count_max", 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("tools_ai_creation_asyncqueue_create_empty_reI", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(EnableEditSlideComponentRefactor.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C1G59.LJII(C1776250wDM.LIZIZ, "AI_Creation_aigc_unify_old", "exportCustomizedProp success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C1G59.LJII(C1776250wDM.LIZIZ, "AI_Creation_aigc_unify_old", "exportCustomizedProp failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GO3(0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return ABManager.getInstance().getStringValue(true, "tools_aigc_ugc_fusion_common_effect_id", 31744, "116651344");
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(EnableEditSlideComponentRefactor.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(AICreationCancelInProgressTask.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ExecutorService serialExecutor = ThreadPoolHelper.getSerialExecutor();
        Intrinsics.checkNotNullExpressionValue(serialExecutor, "getSerialExecutor(...)");
        return new C1I4U(serialExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        return new C1I4U(iOExecutor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().LJJJLZIJ();
        return AppGenericTemplateService.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$787(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (String) EditGenericEffectPanelName.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$789(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$790(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$792(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$799(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = AILivePhotoKeva.LIZ;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_live_photo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$802(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$803(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$804(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$816(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$822(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$824(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$825(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$827(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = SlideEffectDowngradeCategory.LIZ;
        return Boolean.valueOf(SlideEffectDowngradeCategory.LJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$836(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(LoraPortraitSupportManage.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$863(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return FamiliarVideoCutServiceImpl.LJIJJ().LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$864(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return C2268221DjV.LIZ().LJLJL().cutSameSDKVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$868(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C406330Fpk.LIZ.getValue().getStrategy());
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "open_failed_lora_task_without_draft", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ1.LIZIZ, 30000L, 30000L, "DownloadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ1.LIZIZ, 30000L, 30000L, "UploadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ5.LIZIZ, 30000L, 30000L, "DownloadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ5.LIZIZ, 30000L, 30000L, "UploadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ5.LIZIZ, 30000L, 30000L, "UploadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new C0GFD(C0GQ5.LIZIZ, 30000L, 30000L, "UploadResourceNode", null, "", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(((Boolean) ToolAigcTemplateMigrateEffectWorkFlow.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (IGenerationQueryRetrofitApi) CreativeNetworkFactory.LIZ(strLIZIZ, IGenerationQueryRetrofitApi.class, 1503, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C0GH9 c0gh9 = new C0GH9();
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        c0gh9.LIZ = strLIZIZ;
        return CreativeNetworkFactory.LIZIZ(1503, c0gh9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (IAigcLoraRetrofitApi) CreativeNetworkFactory.LIZ(strLIZIZ, IAigcLoraRetrofitApi.class, 1503, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C0GH9 c0gh9 = new C0GH9();
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        c0gh9.LIZ = strLIZIZ;
        return CreativeNetworkFactory.LIZIZ(1503, c0gh9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (AigcCoreNetInterface) CreativeNetworkFactory.LIZ(strLIZIZ, AigcCoreNetInterface.class, 1888, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C0GH9 c0gh9 = new C0GH9();
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        c0gh9.LIZ = strLIZIZ;
        return CreativeNetworkFactory.LIZIZ(1888, c0gh9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(C406360Fpn.LIZ.getValue().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disable_aigc_image_min_size_check", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C424780GeP c424780GeP = MaterialFollowupSupportAlbumRecommend.LIZ;
        C424780GeP c424780GeP2 = (C424780GeP) aBManager.getValueSafely(true, "material_followup_support_album_recommend", 31744, C424780GeP.class, c424780GeP);
        if (c424780GeP2 != null) {
            return c424780GeP2;
        }
        return c424780GeP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C424760GeN c424760GeN = TemplateFollowupSupportShoot.LIZ;
        C424760GeN c424760GeN2 = (C424760GeN) aBManager.getValueSafely(true, "template_followup_support_shoot", 31744, C424760GeN.class, c424760GeN);
        if (c424760GeN2 != null) {
            return c424760GeN2;
        }
        return c424760GeN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CommandReportActivity.CommandReportApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CommandReportActivity.CommandReportApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "nearby_fmp_thread_switch_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (PassBackApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://i.snssdk.com").build().create(PassBackApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(C406360Fpn.LIZ.getValue().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C404570Fmu c404570Fmu = C2RecommendFeedEntryDisableSmallFoldDeviceExp.LIZ;
        C404570Fmu c404570Fmu2 = (C404570Fmu) aBManager.getValueSafely(true, "android_c2_recommend_feed_entry_disable_small_fold_device", 31744, C404570Fmu.class, c404570Fmu);
        if (c404570Fmu2 != null) {
            return c404570Fmu2;
        }
        return c404570Fmu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CrossDiversionApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(CrossDiversionApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "challenge_first_page_num", 31744, 12));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "challenge_preload_video_cover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C408480FtD c408480FtD = MomentV2Settings.LIZ;
        C408480FtD c408480FtD2 = (C408480FtD) settingsManager.getValueSafely("moment_v2_settings", C408480FtD.class, c408480FtD);
        if (c408480FtD2 != null) {
            return c408480FtD2;
        }
        return c408480FtD;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CollectTabCategorySortApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(CollectTabCategorySortApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CollectTabCategorySortApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(CollectTabCategorySortApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "comment_flow_optimization", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_loki_region_cache", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = AntiAddictionFastTimeManagerSettingHolder.LIZ;
        return (C404510Fmo) settingsManager.getValueSafely("anti_addict_fast_time_manager", C404510Fmo.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("check_request_contact_permission_showed_dialog_interval_threshold", 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0G2P c0g2p = JxAppSelectUgDebarSettings.LIZ;
        C0G2P c0g2p2 = (C0G2P) settingsManager.getValueSafely("select_ug_debar_setting", C0G2P.class, c0g2p);
        if (c0g2p2 == null) {
            C0G2P c0g2p3 = JxAppSelectUgDebarSettings.LIZ;
            return c0g2p;
        }
        return c0g2p2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2317371Fga.LIZLLL(true);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_material_sdk_migrate_aigc_detect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_enable_editor_sideslip_panel_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        String strLIZ = SlideEffectDowngradeCategory.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        String str = (String) SlideEffectDowngradeCategory.LIZIZ.getValue();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IRetrofitFactory iRetrofitFactory = C1039903vG.LIZ;
        return (ServiceRatingApi) C1039903vG.LIZ.createBuilder("https://api.amemv.com").build().create(ServiceRatingApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aweme_poi_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "aweme_update_image_ins_creation", 31744, 1);
        Lazy lazy = AwemeUpdateImageInsCreationExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_recommend_aweme_check_update", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_common_anchor_null_update_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_common_anchor_null_update_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_aweme_check_update", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_reply_aweme_with_photo_by_default", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_multi_effect_follow_shoot_insert_lora_ugc", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "insert_prop_rely_on_personalized_recommend_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_draft_and_private_mixed_entrance_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C417650GJc c417650GJc = AIGCPrefetchWsQueryConfig.LIZ;
        C417650GJc c417650GJc2 = (C417650GJc) settingsManager.getValueSafely("ai_creation_prefetch_ws_query_config", C417650GJc.class, c417650GJc);
        if (c417650GJc2 == null) {
            C417650GJc c417650GJc3 = AIGCPrefetchWsQueryConfig.LIZ;
            return c417650GJc;
        }
        return c417650GJc2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (FavoritesFolderApi.Protocol) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).addInterceptor(FavoritesFolderApi.VideoFavoritesInterceptor.a).build().create(FavoritesFolderApi.Protocol.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CollectTabCategorySortApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(CollectTabCategorySortApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (VideoFeaturesRequestApi) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, VideoFeaturesRequestApi.class, 2104, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return new Pair(Float.valueOf(20.0f), Float.valueOf(100.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("homepage_mediumvideo_ug_daily_rank_bottom_bar_enable", true);
        Lazy lazy = JXAppBannerExp.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_group_id_bug", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_group_id_bug", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            return MultiDeviceResumeAutoSetting.INSTANCE.getConfig();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceResumeAutoSetting$settingData$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C409390Fug c409390Fug = FansToolPublishedDialogContentSettings.LIZ;
        C409390Fug c409390Fug2 = (C409390Fug) settingsManager.getValueSafely("fans_tool_notice_view_content", C409390Fug.class, c409390Fug);
        if (c409390Fug2 == null) {
            C409390Fug c409390Fug3 = FansToolPublishedDialogContentSettings.LIZ;
            return c409390Fug;
        }
        return c409390Fug2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (SpecialFollowApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(SpecialFollowApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C403910Flq c403910Flq = PlogMobSettings.LIZ;
        C403910Flq c403910Flq2 = (C403910Flq) settingsManager.getValueSafely("im_plog_mob_rate_settings", C403910Flq.class, c403910Flq);
        if (c403910Flq2 != null) {
            return c403910Flq2;
        }
        return c403910Flq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C404100Fm9 c404100Fm9 = XrSafeNotifyConfigSettings.LIZ;
        C404100Fm9 c404100Fm92 = (C404100Fm9) settingsManager.getValueSafely("xr_voip_warning_strategy", C404100Fm9.class, c404100Fm9);
        if (c404100Fm92 != null) {
            return c404100Fm92;
        }
        return c404100Fm9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C409200FuN c409200FuN = FormatMagicTextSettings.LIZ;
        C409200FuN c409200FuN2 = (C409200FuN) settingsManager.getValueSafely("format_magic_text_settings", C409200FuN.class, c409200FuN);
        if (c409200FuN2 == null) {
            C409200FuN c409200FuN3 = FormatMagicTextSettings.LIZ;
            return c409200FuN;
        }
        return c409200FuN2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = IncentiveChatCardHintSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_incentive_msg_push_hint", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C409300FuX c409300FuX = ABNewDiggAnimatorInfoSetting.LIZIZ;
        C409300FuX c409300FuX2 = (C409300FuX) settingsManager.getValueSafely("im_digg_animator_config_settings", C409300FuX.class, c409300FuX);
        if (c409300FuX2 != null) {
            return c409300FuX2;
        }
        return c409300FuX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IMKevaConfig.Companion.getClass();
        return Integer.valueOf(C1750190vXK.LIZ().getKeyBoardHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_live_sync_add_type_and_id", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1115fa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f113e99);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1115fa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f113e99);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1115fa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f113e99);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1115fa);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) throws Resources.NotFoundException {
        String string = C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f113e99);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (String[]) ABManager.getInstance().getValueSafely(true, "tool_record_inspire_aigc_test_category_ids", 31744, RecordInspireAIGCTestCategoryIds.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (C424380Gdl) SettingsManager.getInstance().getValueSafely("tool_record_inspire_api_config", C424380Gdl.class, RecordInspireApiConfigSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (int[]) ABManager.getInstance().getValueSafely(true, "tool_record_inspire_preload_detail", 31744, int[].class, RecordInspirePreloadDetail.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_inspire_preload_detail_material", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C404530Fmq c404530Fmq = SeclinkRequestBizInjectConfig.LIZ;
        C404530Fmq c404530Fmq2 = (C404530Fmq) settingsManager.getValueSafely("web_security_seclink_request_inject", C404530Fmq.class, c404530Fmq);
        if (c404530Fmq2 == null) {
            C404530Fmq c404530Fmq3 = SeclinkRequestBizInjectConfig.LIZ;
            return c404530Fmq;
        }
        return c404530Fmq2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_record_inspire_vimo_template_use_preset", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (BrowseRecodeAutoShowApi.RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://creator.amemv.com").build().create(BrowseRecodeAutoShowApi.RealApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (MentionListApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder(CommonConstants.LIZ).build().create(MentionListApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = false;
        if (ExifPermissionSettingManager.LIZIZ().getInt("disable_post_item_location", 0) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (LongVideoCollectRequester.IApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(LongVideoCollectRequester.IApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (PastMemoryUploadMetaInfoApi) CreativeNetworkFactory.LIZ(strLIZIZ, PastMemoryUploadMetaInfoApi.class, 1408, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_multi_metarial_oc_film_dynamic_template_follow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C407380FrR c407380FrR = DuxActivityBlackListExperiment.LIZ;
        C407380FrR c407380FrR2 = (C407380FrR) aBManager.getValueSafely(true, "dux_activity_black_list", 31744, C407380FrR.class, c407380FrR);
        if (c407380FrR2 == null) {
            C407380FrR c407380FrR3 = DuxActivityBlackListExperiment.LIZ;
            return c407380FrR;
        }
        return c407380FrR2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (PadVideoAppointmentApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(PadVideoAppointmentApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (PlayletGoldTaskAPI) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PlayletGoldTaskAPI.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pitaya_pre_publish_infini", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        int[] iArr = ToolsAigcVideoTemplateI2tCompressResolution.LIZ;
        int[] iArr2 = (int[]) aBManager.getValueSafely(true, "tools_aigc_video_template_i2t_compress_resolution", 31744, int[].class, iArr);
        if (iArr2 == null) {
            int[] iArr3 = ToolsAigcVideoTemplateI2tCompressResolution.LIZ;
            return iArr;
        }
        return iArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_video_template_compress_resolution_non_2_power", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_template_aigc_parse_from_node", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_video_template_reuse_tos", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (AwemeCollectRequester.IApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AwemeCollectRequester.IApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (MusicCardCollectRequester.IApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(MusicCardCollectRequester.IApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C412100Fz3 c412100Fz3 = (C412100Fz3) SettingsManager.getInstance().getValueSafely("awe_zstd_dict_cfg", C412100Fz3.class, null);
        if (c412100Fz3 == null) {
            return null;
        }
        return c412100Fz3.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (MsgPullApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(MsgPullApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Float.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0GB2 c0gb2 = OrderCenterSnackBarRequestTime.LIZ;
        C0GB2 c0gb22 = (C0GB2) settingsManager.getValueSafely("order_center_snackbar_request_time", C0GB2.class, c0gb2);
        if (c0gb22 == null) {
            C0GB2 c0gb23 = OrderCenterSnackBarRequestTime.LIZ;
            return c0gb2;
        }
        return c0gb22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (IMultiAccountNoticeApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IMultiAccountNoticeApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (CollectTabCategorySortApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(CollectTabCategorySortApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_ai_process_for_old_path", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(AvOutsideServiceImpl.LIZ().abTestService().abAICreationAddEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_cover_show_lora_icon", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_control_i2v_full_process_timeout", 31744, 70));
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_control_i2v_timeout", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_loading_enable_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_optimize_straight_in_page", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_enable_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_enable_optimize_preload_image_check_effect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_custom_keyword_support_english_and_symbols", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_dance_cover_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_album_shoot_same", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C404410Fme c404410Fme = UgcTiresiasSmartVerifyConfigAB.LIZ;
        C404410Fme c404410Fme2 = (C404410Fme) aBManager.getValueSafely(true, "AWEUgcTiresiasSmartVerifyConfig", 31744, C404410Fme.class, c404410Fme);
        if (c404410Fme2 != null) {
            return c404410Fme2;
        }
        return c404410Fme;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_is_lora_ugc_sync", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_lora_post_process_image", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_gif_cover", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_after_process_optimize_first_frame", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_camera_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_aweme_type", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_fix_cover_for_notice", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_fix_lora_post_process_check_anr", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (C418230GLi) ABManager.getInstance().getValueSafely(true, "tools_ai_creation_lora_query_in_queue_page", 31744, C418230GLi.class, AICreationLoraQueryInQueuePage.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_show_recommend_keywords_by_gender", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        KProperty<Object>[] kPropertyArr = CoroutinesUtilsKt.LIZ;
        return CoroutineScopeKt.CoroutineScope(CoroutinesUtilsKt.LJIILL(CoroutinesUtilsKt.LIZ("UgcSmartVerify", coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (C421120GWl) SettingsManager.getInstance().getValueSafely("tools_ai_creation_lora_ugc_custom_keywords_config", C421120GWl.class, AICreationLoraUgcCustomKeywordsConfig.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(AvOutsideServiceImpl.LIZ().abTestService().abAICreationLoraUgcRefImageEnabled());
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C419000GOh c419000GOh = AICreationLoraUploadConfig.LIZ;
        C419000GOh c419000GOh2 = (C419000GOh) settingsManager.getValueSafely("tools_ai_creation_lora_upload_config", C419000GOh.class, c419000GOh);
        if (c419000GOh2 != null) {
            return c419000GOh2;
        }
        return c419000GOh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_creation_lora_use_tarot_image_processing", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_multiple_styles_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_multiple_styles_max_effect_count", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_new_monitor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_preLoad_requestcnt", 15));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.AFLambdaS305S0000000_9 r1) {
        /*
            X.0Fpz r0 = new com.bytedance.android.gamecp.common.setting.SettingKey<java.lang.Integer>() { // from class: X.0Fpz
                static {
                    /*
                        X.0Fpz r0 = new X.0Fpz
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Fpz) X.0Fpz.LIZ X.0Fpz
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406480Fpz.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 1
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_gamecp_download_local_info_remove_fix"
                        java.lang.String r0 = "修复下载记录移除不了的问题"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406480Fpz.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS305S0000000_9.invoke$4(kotlin.jvm.internal.AFLambdaS305S0000000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = VerifyConfig.LIZ;
        return Boolean.valueOf(C0G0D.LIZLLL(((C404410Fme) UgcTiresiasSmartVerifyConfigAB.LIZIZ.getValue()).LIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_preLoad_requestcnt_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_reduced_request_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_selected_keywords_limitation", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_single_custom_keyword_input_length_limit", 31744, 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_single_custom_keyword_length_limitation", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_aisuite_maxcount", 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_support_main_camera", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C407450FrY c407450FrY = LiveHybridSchemaOpt.LIZ;
        C407450FrY c407450FrY2 = (C407450FrY) aBManager.getValueSafely(true, "live_hybrid_use_anniex", 31744, C407450FrY.class, c407450FrY);
        if (c407450FrY2 == null) {
            C407450FrY c407450FrY3 = LiveHybridSchemaOpt.LIZ;
            return c407450FrY;
        }
        return c407450FrY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_support_main_camera_fix_frame_extract_for_upload", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_fix_music", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_sync_post_process", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_sync_post_process_fallback_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_deprecate_keys_aicreation_task_info", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_shoot_same_download_effect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_shoot_same_jumper_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_ugc_fusion_enable_creation_tools_memory", 31744, true) || !AigcUgcFusionMainConfig.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_ugc_fusion_enable_creation_tools_inspiration_recommend_count", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_live_photo_ws_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_aigc_fix_music_load_way", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_delete_unused_ai_creation_info_keva", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_fix_livephoto_duration_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_banner_support_msg_strategy", 31744, false) || !AigcRefactorMultiModeEnable.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_lora_ugc_child_effect_apply_unify_effect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_enable_effect_inheritance", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_fix_clear_effect_cache_bug", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_fix_clear_effect_cache_non_multi_mode", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_enable_aiprocess", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C409750FvG c409750FvG = (C409750FvG) SettingsManager.getInstance().getValueSafely("annual_activity_template_list", C409750FvG.class, AnnualActivityTemplateConfig.LIZ);
        if (c409750FvG == null) {
            return new C409750FvG(AnnualActivityTemplateConfig.LIZIZ);
        }
        return c409750FvG;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_mock_download_fail", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = DisableRestoreEffectWithoutDraftBlackList.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "disable_restore_effect_without_draft_black_list", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = DisableRestoreEffectWithoutDraftBlackList.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "draft_box_supports_ai_and_template_reshoot", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_record_live_photo", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fix_category_effect_list_aoobe", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_static_to_live_photo", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C409210FuO c409210FuO = LivePhotoBlockList.LIZ;
        C409210FuO c409210FuO2 = (C409210FuO) settingsManager.getValueSafely("tool_close_live_photo_config", C409210FuO.class, c409210FuO);
        if (c409210FuO2 != null) {
            return c409210FuO2;
        }
        return c409210FuO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_lora", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_lora_click_notice_jump_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_lora_portrait_manager_entrance_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (Map) SettingsManager.getInstance().getValueSafely("post_page_note_title_template_recommend_config", Map.class, PublishTitleTemplateTagMap.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = ToolAIGCLoraSupportSyncEffectWhiteList.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "tools_ai_creation_lora_use_sync_effectIds_whitelist", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = ToolAIGCLoraSupportSyncEffectWhiteList.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_single_creation_fix_aigc_jumper", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_ugc_lora_use_sync", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aigc_effect_msg_max_length", 31744, 10000000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_sync_timeout", 31744, 35));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_ugc_lora_sync_timeout", 31744, 40));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_image_template_prepare_timeout_time", 31744, 30L) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        WeakNetworkRecordEffectLoadConfigModel weakNetworkRecordEffectLoadConfigModel = WeakNetworkRecordEffectLoadConfig.LIZ;
        WeakNetworkRecordEffectLoadConfigModel weakNetworkRecordEffectLoadConfigModel2 = (WeakNetworkRecordEffectLoadConfigModel) aBManager.getValueSafely(true, "weak_network_record_effect_load_config", 31744, WeakNetworkRecordEffectLoadConfigModel.class, weakNetworkRecordEffectLoadConfigModel);
        if (weakNetworkRecordEffectLoadConfigModel2 == null) {
            WeakNetworkRecordEffectLoadConfigModel weakNetworkRecordEffectLoadConfigModel3 = WeakNetworkRecordEffectLoadConfig.LIZ;
            return weakNetworkRecordEffectLoadConfigModel;
        }
        return weakNetworkRecordEffectLoadConfigModel2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CoverPrefetchParams coverPrefetchParams = PublishDataCoverPrefetchParamsSwitch.LIZ;
        CoverPrefetchParams coverPrefetchParams2 = (CoverPrefetchParams) settingsManager.getValueSafely("publish_data_cover_prefetch_params_config", CoverPrefetchParams.class, coverPrefetchParams);
        if (coverPrefetchParams2 == null) {
            CoverPrefetchParams coverPrefetchParams3 = PublishDataCoverPrefetchParamsSwitch.LIZ;
            return coverPrefetchParams;
        }
        return coverPrefetchParams2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        PublishFailOpt2.Config config = PublishFailOpt2.LIZ;
        PublishFailOpt2.Config config2 = (PublishFailOpt2.Config) aBManager.getValueSafely(true, "publish_fail_opt_2_switch", 31744, PublishFailOpt2.Config.class, config);
        if (config2 == null) {
            PublishFailOpt2.Config config3 = PublishFailOpt2.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        PublishProgressOpt.Config config = PublishProgressOpt.LIZ;
        PublishProgressOpt.Config config2 = (PublishProgressOpt.Config) aBManager.getValueSafely(true, "publish_progress_opt_switch", 31744, PublishProgressOpt.Config.class, config);
        if (config2 == null) {
            PublishProgressOpt.Config config3 = PublishProgressOpt.LIZ;
            return config;
        }
        return config2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (MallDiscountsApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://tsearch.amemv.com").build().create(MallDiscountsApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (AICreationQueueRequestApi) CreativeNetworkFactory.LIZ(strLIZIZ, AICreationQueueRequestApi.class, 1503, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (ISendDownloadFinishedApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ISendDownloadFinishedApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0GTR c0gtr = AICreationCreateProcessOptSettings.LIZ;
        C0GTR c0gtr2 = (C0GTR) settingsManager.getValueSafely("tools_ai_creation_create_process_opt_settings", C0GTR.class, c0gtr);
        if (c0gtr2 != null) {
            return c0gtr2;
        }
        return c0gtr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C422880GbL c422880GbL = ToolsTemplateFetchErrorShowToast.LIZ;
        C422880GbL c422880GbL2 = (C422880GbL) settingsManager.getValueSafely("tools_template_fetch_null_show_toast_config", C422880GbL.class, c422880GbL);
        if (c422880GbL2 == null) {
            C422880GbL c422880GbL3 = ToolsTemplateFetchErrorShowToast.LIZ;
            return c422880GbL;
        }
        return c422880GbL2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_aigc_save_path_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = (UnifyLoadingTimeConsumingModel) ABManager.getInstance().getValueSafely(true, "tools_ai_template_loading_config", 31744, UnifyLoadingTimeConsumingModel.class, AITemplateLoadingConfig.DEFAULT);
        if (unifyLoadingTimeConsumingModel == null) {
            return AITemplateLoadingConfig.INSTANCE.getDEFAULT();
        }
        return unifyLoadingTimeConsumingModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AiPortraitSettingsConfig aiPortraitSettingsConfig = AiPortraitSettings.DEFAULT;
        AiPortraitSettingsConfig aiPortraitSettingsConfig2 = (AiPortraitSettingsConfig) settingsManager.getValueSafely("aigc_library_message", AiPortraitSettingsConfig.class, aiPortraitSettingsConfig);
        if (aiPortraitSettingsConfig2 != null) {
            return aiPortraitSettingsConfig2;
        }
        return aiPortraitSettingsConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aigc_ugc_fusion_inspire_card_ui_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_enable_ai_dance_sync_request", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_clear_effect_cache_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_dyeh_ai_real_camera_background_record_remove_beauty", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        InspirationSearchConfig inspirationSearchConfig = InspirationTabSupportSearch.DEFAULT_CONFIG;
        InspirationSearchConfig inspirationSearchConfig2 = (InspirationSearchConfig) aBManager.getValueSafely(true, "inspiration_tab_support_search", 31744, InspirationSearchConfig.class, inspirationSearchConfig);
        if (inspirationSearchConfig2 != null) {
            return inspirationSearchConfig2;
        }
        return inspirationSearchConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2317371Fga.LIZLLL(true);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, AFLambdaS410S0000000_50.get$arr$(50));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "inspire_detail_page_shootsame_btn_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "record_inspire_detail_support_share_material", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "inspire_tab_dynamic_cover_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "mob_aigc_file_delete_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_slides_use_new_cover_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tool_record_inspire_one_click_film_icon_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_enable_ai_dance_sync_request", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_face_drive_enable_async", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_creation_inner_push_kick_policy", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        List list = (List) ABManager.getInstance().getValueSafely(true, "support_unify_aigc_edit_loading_effect_black_list", 31744, List.class, SupportUnifyAIGCEditLoadingEffectBlackList.DEFAULT);
        if (list == null) {
            return SupportUnifyAIGCEditLoadingEffectBlackList.INSTANCE.getDEFAULT();
        }
        return list;
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "support_unify_aigc_edit_loading_notice_btn_to_title", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        UGCLoraTimeConsuming uGCLoraTimeConsuming = (UGCLoraTimeConsuming) SettingsManager.getInstance().getValueSafely("support_unify_aigc_edit_loading_ugc_lora_consuming", UGCLoraTimeConsuming.class, SupportUnifyAIGCEditLoadingUGCLoraConsuming.DEFAULT);
        if (uGCLoraTimeConsuming == null) {
            return SupportUnifyAIGCEditLoadingUGCLoraConsuming.INSTANCE.getDEFAULT();
        }
        return uGCLoraTimeConsuming;
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "support_unify_aigc_edit_loading_update_real_time", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        UGCLoraLivePhotoDuration uGCLoraLivePhotoDuration = (UGCLoraLivePhotoDuration) SettingsManager.getInstance().getValueSafely("ugc_lora_livephoto_image_duration", UGCLoraLivePhotoDuration.class, UGCLoraLivePhotoImageDuration.DEFAULT);
        if (uGCLoraLivePhotoDuration == null) {
            return UGCLoraLivePhotoImageDuration.INSTANCE.getDEFAULT();
        }
        return uGCLoraLivePhotoDuration;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_av_upload_misc_struct_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_fix_sticker_info_gson_anr", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_cold_start_query_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        DouPlusPublishUrlConfig douPlusPublishUrlConfig = DouPlusPublishUrlConfigSetting.LIZ;
        DouPlusPublishUrlConfig douPlusPublishUrlConfig2 = (DouPlusPublishUrlConfig) settingsManager.getValueSafely("dou_plus_publish_url_config", DouPlusPublishUrlConfig.class, douPlusPublishUrlConfig);
        if (douPlusPublishUrlConfig2 == null) {
            DouPlusPublishUrlConfig douPlusPublishUrlConfig3 = DouPlusPublishUrlConfigSetting.LIZ;
            return douPlusPublishUrlConfig;
        }
        return douPlusPublishUrlConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_enter_draft_query_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int followerCount;
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null) {
            followerCount = currentUser.getFollowerCount();
        } else {
            followerCount = 0;
        }
        return Integer.valueOf(followerCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int followingCount;
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null) {
            followingCount = currentUser.getFollowingCount();
        } else {
            followingCount = 0;
        }
        return Integer.valueOf(followingCount);
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int iLJI;
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null) {
            iLJI = currentUser.LJI();
        } else {
            iLJI = 0;
        }
        return Integer.valueOf(iLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_inner_push_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (RedPacketApi) CreativeNetworkFactory.LIZ(strLIZIZ, RedPacketApi.class, 1004, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2317371Fga.LIZLLL(true);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_inner_push_switch_for_failed_task", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("private_mix_request_delay_time", 1500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2317371Fga.LIZLLL(true);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String stringValue = ABManager.getInstance().getStringValue(true, "tools_half_detail_page_schema_black_list", 31744, "");
        if (stringValue == null) {
            Lazy lazy = HalfDetailPageSchemaBlackList.LIZ;
            return "";
        }
        return stringValue;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ai_creation_prefetch_in_non_multi_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = HalfDetailPageSchemaBlackList.LIZ;
        return CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) HalfDetailPageSchemaBlackList.LIZ.getValue(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (StickerPropApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(StickerPropApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC6(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC7(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_aigc_async_task_query_gap", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC3(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (StickerPropApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(StickerPropApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (StickerPropApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(StickerPropApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_aigc_async_task_query_limit", 31744, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_portrait_template_update_clip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_aigc_template_redundant_request_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_follow_block_ui", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_ai_video_notice_button_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_aigc_not_avatar_continue_apply_when_failed", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (AICreationLoraRequestApi) CreativeNetworkFactory.LIZ(strLIZIZ, AICreationLoraRequestApi.class, 1503, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ImuseTemplateRequestImpl$api$2$intercept$1 imuseTemplateRequestImpl$api$2$intercept$1 = new Interceptor() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl$api$2$intercept$1
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse intercept(Interceptor.Chain chain) {
                SsResponse ssResponseProceed = chain.proceed(chain.request());
                Object objBody = ssResponseProceed.body();
                if (objBody instanceof BaseImuseResp) {
                    Intrinsics.checkNotNull(ssResponseProceed, "null cannot be cast to non-null type com.bytedance.retrofit2.SsResponse<com.ss.android.ugc.aweme.tools.cutsamemv.model.BaseImuseResp>");
                    if (ssResponseProceed.raw().isSuccessful()) {
                        List<Header> listHeaders = ssResponseProceed.headers();
                        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                        ((BaseImuseResp) objBody).LIZ(RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-tt-logid"));
                    }
                }
                return ssResponseProceed;
            }
        };
        String strLIZJ = CreativeNetworkFactory.LIZJ();
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(imuseTemplateRequestImpl$api$2$intercept$1);
        return (ImuseTemplateRequestImpl.ImuseTemplateApi) CreativeNetworkFactory.LIZ(strLIZJ, ImuseTemplateRequestImpl.ImuseTemplateApi.class, 1206, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        if (((Number) DraftClean4InfiniPreview.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        if (((Number) DraftClean4InfiniSaveLocal.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "xbiz_expr_version", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GF0(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("delete_and_reedit_show_loading", 1000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "draft_box_chooseall_flash_and_manager_flash", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Float.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Float.valueOf(C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale());
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "opt_draft_box_save_local_restore_draft", 31744, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.AFLambdaS305S0000000_9 r1) {
        /*
            X.0Fpx r0 = new com.bytedance.android.gamecp.common.setting.SettingKey<java.lang.Integer>() { // from class: X.0Fpx
                static {
                    /*
                        X.0Fpx r0 = new X.0Fpx
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Fpx) X.0Fpx.LIZ X.0Fpx
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406460Fpx.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 0
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_gamecp_micro_game_abtest"
                        java.lang.String r0 = "微端二期实验"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406460Fpx.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS305S0000000_9.invoke$7(kotlin.jvm.internal.AFLambdaS305S0000000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_video_support_multi_slot", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C426100GgX c426100GgX = DraftBoxPromptShowConfig.LIZ;
        C426100GgX c426100GgX2 = (C426100GgX) aBManager.getValueSafely(true, "draft_box_prompt_show_config", 31744, C426100GgX.class, c426100GgX);
        if (c426100GgX2 == null) {
            C426100GgX c426100GgX3 = DraftBoxPromptShowConfig.LIZ;
            return c426100GgX;
        }
        return c426100GgX2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Lazy lazy = AigcTemplateLoadingAlpha.LIZ;
        return Integer.valueOf(((Number) AigcTemplateLoadingAlpha.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_loading_margin_config", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        if (((Boolean) ToolsAigcTemplateAiProcessCache.LIZ.getValue()).booleanValue()) {
            return new AigcAsyncTemplateAIProcessCache();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_optimize_error_can_apply", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_optimize_cache_long_connect", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_performance_mob", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_support_async_feature_ab", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_support_async_for_safe", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_support_async_optimize_query", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        if (EditKitOperationTransferOptimized.LIZ()) {
            ABManager aBManager = ABManager.getInstance();
            C407750Fs2 c407750Fs2 = EditKitModeChangeBizList.LIZ;
            C407750Fs2 c407750Fs22 = (C407750Fs2) aBManager.getValueSafely(true, "editkit_mode_change_biz_list", 31744, C407750Fs2.class, c407750Fs2);
            if (c407750Fs22 != null) {
                return c407750Fs22;
            }
            return c407750Fs2;
        }
        return EditKitModeChangeBizList.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_image_resolution_max", 832));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_creation_pic_refetch_slide_slip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_ugc_fusion_creation_tool_theme_style_color_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_creation_video_refetch_slide_slip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GC8(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int intValue = 0;
        if (AigcUgcFusionMainConfig.LIZ()) {
            intValue = ABManager.getInstance().getIntValue(true, "aigc_ugc_fusion_follow_record_type", 31744, 0);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$793(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "one_click_film_panel_category_id", 31744, 43764));
    }

    public static /* bridge */ /* synthetic */ Object invoke$794(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "one_click_film_panel_hot_category_id", 31744, 43765));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.AFLambdaS305S0000000_9 r1) {
        /*
            X.0Fpy r0 = new com.bytedance.android.gamecp.common.setting.SettingKey<java.lang.Integer>() { // from class: X.0Fpy
                static {
                    /*
                        X.0Fpy r0 = new X.0Fpy
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Fpy) X.0Fpy.LIZ X.0Fpy
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406470Fpy.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 0
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_gamecp_micro_game_new_abtest"
                        java.lang.String r0 = "微端二期新游实验"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406470Fpy.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS305S0000000_9.invoke$8(kotlin.jvm.internal.AFLambdaS305S0000000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_aigc_ugc_fusion_history_delete_max_count", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$805(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "music_detail_support_pixel_template", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_aigc_ugc_fusion_image_cost_time", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$812(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(((CompileHeifConfig) ToolsCompileImageHeifConfig.LIZIZ.getValue()).getCompileQuality());
    }

    public static /* bridge */ /* synthetic */ Object invoke$813(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        CompileHeifConfig compileHeifConfig = ToolsCompileImageHeifConfig.LIZ;
        CompileHeifConfig compileHeifConfig2 = (CompileHeifConfig) aBManager.getValueSafely(true, "tools_vq_compile_image_heif_config", 31744, CompileHeifConfig.class, compileHeifConfig);
        if (compileHeifConfig2 != null) {
            return compileHeifConfig2;
        }
        return compileHeifConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$814(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(((CompileHeifConfig) ToolsCompileImageHeifConfig.LIZIZ.getValue()).getResizeQuality());
    }

    public static /* bridge */ /* synthetic */ Object invoke$815(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mlv_big_file_pre_publish", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$818(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getIntValue(true, "edit_generic_effect_top_level_category_id", 31744, 43057));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_aigc_ugc_fusion_portrait_list_query_downgrade", 31744, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$828(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(C2317371Fga.LIZ.getResources().getDisplayMetrics().widthPixels);
    }

    public static /* bridge */ /* synthetic */ Object invoke$829(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        C2268221DjV.LIZ().LJJJJZ().initDownloadableModel();
        return c0gu1LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_optimize_transition", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$830(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        C2268221DjV.LIZ().LJJJJZ().initDownloadableModel();
        return c0gu1LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$834(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_inspiration_category_detail_downgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$835(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_ai_creation_portrait_record_list_query_downgrade", 31744, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$837(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(((Boolean) AICreationCardShowLoraIcon.LIZ.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_other_refetch_slide_slip", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$846(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        String str = (String) AigcLoraBannerSupportMsgEffect.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        aICreationEffectDownloader.LJII(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$847(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
        String strLIZ = AigcUgcFusionCommonEffectId.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "<get-value>(...)");
        aICreationEffectDownloader.LJII(strLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$848(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_prompt_bubble_downgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C420180GSv c420180GSv = AigcUgcFusionRecommendKeywordExpr.LIZ;
        C420180GSv c420180GSv2 = (C420180GSv) aBManager.getValueSafely(true, "aigc_ugc_fusion_recommend_words_ui_config", 31744, C420180GSv.class, c420180GSv);
        if (c420180GSv2 != null) {
            return c420180GSv2;
        }
        return c420180GSv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$861(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).pixelPlasticService().getFeatureBits();
    }

    public static /* bridge */ /* synthetic */ Object invoke$862(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (InspireRequestApi) CreativeNetworkFactory.LIZ(strLIZIZ, InspireRequestApi.class, 1504, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_tools_page_no_limit_for_input_words", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$872(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int iLJIIIZ;
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null) {
            iLJIIIZ = c424380GdlLIZ.LJIIIZ();
        } else {
            iLJIIIZ = 43335;
        }
        return new InspireCategory("搜索", iLJIIIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$873(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z;
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$875(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "repeat_watch_count_type", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$876(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_aigc_template_async_consume_duration", 31744, 20L) * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$877(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_normal_aigc_template_async_in_cloud_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$878(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getConfig().get("template");
        if (unifyLoadingTimeConsumingModel == null) {
            return new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        return unifyLoadingTimeConsumingModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$879(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (String[]) SetsKt__SetsKt.mutableSetOf("gif", LiveAudienceAvatarConfig.V2).toArray(new String[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "tools_aigc_ugc_fusion_unread_Record_list_query_downgrade", 31744, 30000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_use_server_mark_point", 31744, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.AFLambdaS305S0000000_9 r1) {
        /*
            X.0Fq0 r0 = new com.bytedance.android.gamecp.common.setting.SettingKey<java.lang.Integer>() { // from class: X.0Fq0
                static {
                    /*
                        X.0Fq0 r0 = new X.0Fq0
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Fq0) X.0Fq0.LIZ X.0Fq0
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406490Fq0.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 0
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_gamecp_micro_game_upgrade_abtest"
                        java.lang.String r0 = "微端沙盒游戏支持更新实验是否支持更新"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C406490Fq0.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS305S0000000_9.invoke$9(kotlin.jvm.internal.AFLambdaS305S0000000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_core_mob_optimize_for_cloud_edit", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_aigc_tos_pre_upload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_aigc_photo_resize_optim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_request_use_kmp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "template_support_unify_aigc_edit_loading_alpha", 31744, 60));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "template_support_unify_aigc_edit_loading_alpha_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_migrate_effect_work_flow", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aigc_bugfix_ugc_lora_hashtag", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        C0GTX c0gtx = AIGCRetryConfig.LIZ;
        C0GTX c0gtx2 = (C0GTX) aBManager.getValueSafely(true, "enable_aigc_task_failed_retry", 31744, C0GTX.class, c0gtx);
        if (c0gtx2 == null) {
            C0GTX c0gtx3 = AIGCRetryConfig.LIZ;
            return c0gtx;
        }
        return c0gtx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_aigc_failed_ui_show_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getGetConfig().get(UnifyAIGCLoadingSceneDisplay.PROP.getValue());
        if (unifyLoadingTimeConsumingModel == null) {
            return new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        return unifyLoadingTimeConsumingModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new AIGCCommonTimeOutInterceptor(null));
        return (AigcCoreNetInterface) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", AigcCoreNetInterface.class, 1888, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Lazy lazy = GameOrderMultiCDNDownloadOpt.LIZ;
        try {
            JSONObject jSONObjectLIZJ = C19533811Nt.LIZJ();
            if (jSONObjectLIZJ != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ)) != null) {
                C11LO.LIZ("GMultiCDNDownloadOpt", "cdnConfigStr ".concat(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                return (GDownloadMultiCDNConfig) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GDownloadMultiCDNConfig.class);
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.mul26.GameOrderMultiCDNDownloadOpt", "pacdcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new AIGCCommonTimeOutInterceptor(null));
        return (AigcCoreNetInterface) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", AigcCoreNetInterface.class, 1888, c0gh8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        long jLIZ = ToolsAigcLoraP2PTimeOutTime.LIZ() * 1000;
        C0GH9 c0gh9 = new C0GH9();
        c0gh9.LIZ = "https://aweme-aigc.zijieapi.com";
        c0gh9.LIZIZ = true;
        c0gh9.LIZJ = jLIZ;
        c0gh9.LJI = jLIZ;
        c0gh9.LJII = jLIZ;
        c0gh9.LJIIIIZZ = jLIZ;
        return CreativeNetworkFactory.LIZIZ(1888, c0gh9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("line-through", 16), TuplesKt.to("underline", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("medium", 0), TuplesKt.to("bold", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return (NearbyGuideApi.RetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(new ArrayList(C411650FyK.LIZ())).build().create(NearbyGuideApi.RetrofitApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("device_brand", Build.BRAND), TuplesKt.to("device_model", Build.MODEL), TuplesKt.to("device_os", "android"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        MomentFeedGroupApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(MomentFeedGroupApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (MomentFeedGroupApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            ActivityStack.getTopActivity().onBackPressed();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.onb.CFEnterPageOnboardingUILogic$initEnterPageOnboardingUI$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://main?com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB=NOTIFICATION");
            smartRouteBuildRoute.withParam("route_cid", "CFEnterPageOnboardingUILogic_initEnterPageOnboardingUI");
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Float.valueOf(Math.min(C706770RhA.LJIIIZ(CukaieManifest.LIZ()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 0.09f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return Integer.valueOf(Math.min(C706770RhA.LJIIIZ(CukaieManifest.LIZ()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 480, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        Lazy lazy = AggrSettings.LIZ;
        try {
            objCreateFailure = new JSONObject(String.valueOf(((C412660Fzx) AggrSettings.LIZ.getValue()).LIZJ()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.aggr.set1.AggrSettings$MIX_AGENT_INFO$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object c412660Fzx = new C412660Fzx(null, null, null);
        try {
            Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_mix_config", C412660Fzx.class, c412660Fzx, Setting.INSTANCE.isSticky());
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            c412660Fzx = obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.aggr.set1.AggrSettings$MIX_CONFIG$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (C412660Fzx) c412660Fzx;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object obj = 12L;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_ai_typewriter_interval", Long.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.mid.pri46.dat61", "get97spe7", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new C2325851FuG(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object obj = "";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_ai_guide_switch_center", String.class, "", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ECAIGuideLibra$COMMERCE_LLM_SHOPPING_GUIDE_AB_PARAMS$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object obj = "[]";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ecom_video_anchor_type", String.class, "[]", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.ECVideoAnchorTypeListSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            objCreateFailure = (NonClosedEcomConfig) SettingsManager.getInstance().getValueSafely("non_closed_ecom", NonClosedEcomConfig.class, EcomAdvertisementSettings.DEFAULT);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.EcomAdvertisementSettings$nonClosedEcomConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            EcomAdvertisementSettings.INSTANCE.getClass();
            objCreateFailure = EcomAdvertisementSettings.DEFAULT;
        }
        return (NonClosedEcomConfig) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        ArrayList<String> arrayList = C0G54.LIZ;
        try {
            objCreateFailure = (List) SettingsManager.getInstance().getValueSafely("recommend_to_friends_entrance_extra_scene", ArrayList.class, C0G54.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.rec2.ex.fam20", "li", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ArrayList<String> arrayList2 = C0G54.LIZ;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = arrayList2;
        }
        return (List) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            return (Map) SettingsManager.getInstance().getValueSafely("inner_push_duration_settings", Map.class, InnerPushDurationSettings.DefaultMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ab.InnerPushDurationSettings$durationMap$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return InnerPushDurationSettings.INSTANCE.getDefaultMap();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            Integer value = new SettingKey<Integer>() { // from class: X.0Fq4
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
        return (Integer) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            return (MatrixCloudApi.Api) CreativeNetworkFactory.LIZ("https://cloudapi.bytedance.net/", MatrixCloudApi.Api.class, 1312, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat18.MatrixCloudApi$agent$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C530450KkS.LIZIZ, "MatrixManager", e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        return (PadVideoAppointmentApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(PadVideoAppointmentApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C428590GkY c428590GkY = VideoTemplateAigcCompress.LIZ;
            C428590GkY c428590GkY2 = (C428590GkY) settingsManager.getValueSafely("tools_aigc_video_template_compress_resource", C428590GkY.class, c428590GkY);
            if (c428590GkY2 == null) {
                C428590GkY c428590GkY3 = VideoTemplateAigcCompress.LIZ;
                return c428590GkY;
            }
            return c428590GkY2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pix.con1.VideoTemplateAigcCompress$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C428590GkY c428590GkY4 = VideoTemplateAigcCompress.LIZ;
            return VideoTemplateAigcCompress.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        float byteBenchDeviceScore = -1.0f;
        try {
            IExternalService iExternalService = (IExternalService) com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService != null && (iBenchmarkServiceBenchmarkService = iExternalService.benchmarkService()) != null) {
                byteBenchDeviceScore = iBenchmarkServiceBenchmarkService.getByteBenchDeviceScore();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.PandaFpsUtil$deviceScore$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("ProfilePhoneInfoUtil", "Fail to getByteBenchDeviceScore", e);
        }
        return Float.valueOf(byteBenchDeviceScore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_preLoad_effectResource", 31744, true) || !AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C431840Gpn c431840Gpn = (C431840Gpn) ABManager.getInstance().getValueSafely(true, "tools_ai_creation_asyncqueue_inapp_push_text", 31744, C431840Gpn.class, AICreationQueuePushText.LIZ);
        if (c431840Gpn == null) {
            return new C431840Gpn("AI 制作中...", "已帮你存入草稿箱", "已制作完成", "已帮你存入草稿箱");
        }
        return c431840Gpn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_super_preload", 31744, false) || !AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean zBooleanValue;
        if (C2317371Fga.LJIJI.isOverSeaUser()) {
            zBooleanValue = ((Boolean) AICreationUgcLoraRecommendCustomBannerOS.LIZ.getValue()).booleanValue();
        } else if (ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_recommend_custom_banner", 31744, false) && AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_ai_creation_lora_ugc_recommend_custom_banner_os", 31744, true) || !AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = LifeMallTempoEngineExp.LIZ;
            objCreateFailure = (C958630awc) aBManager.getValueSafely(true, "life_mall_tempo_engine_opt_config", 31744, C958630awc.class, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.LifeMallTempoEngineExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C958630awc) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0GSS c0gss = LoraMultiPortraitConfig.LIZ;
            C0GSS c0gss2 = (C0GSS) settingsManager.getValueSafely("lora_multi_portrait_config", C0GSS.class, c0gss);
            if (c0gss2 != null) {
                return c0gss2;
            }
            return c0gss;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.LoraMultiPortraitConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return LoraMultiPortraitConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int iIntValue;
        if (((Boolean) AICreationCustomKeywordSupportEnglishAndSymbols.LIZ.getValue()).booleanValue()) {
            iIntValue = ((Number) AICreationSingleCustomKeywordInputLengthLimit.LIZ.getValue()).intValue();
        } else {
            iIntValue = ((Number) AICreationSingleCustomKeywordLengthLimitation.LIZ.getValue()).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Keva keva = C0GND.LIZ;
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva2 = C0GND.LIZ;
        boolean z = false;
        if (keva2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("confirmed_agreement_");
            sb.append(currentUserID);
            z = keva2.getBoolean(StringBuilderCache.release(sb), false);
        }
        return new C0GTL(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        List<String> value = new SettingKey<List<String>>() { // from class: X.0Fpp
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        if (value.isEmpty()) {
            value.add("image.url_list");
            value.add("avatar_uri");
            value.add("map_play_pgc.schema");
            value.add("common_download_info.download_extra");
            value.add("common_download_info.ios_package_info");
            value.add("common_download_info.open_game_url");
        }
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            ABManager aBManager = ABManager.getInstance();
            InspireCardOperationalConfig inspireCardOperationalConfig = AigcUgcFusionInspireCardOperationalConfig.Default;
            InspireCardOperationalConfig inspireCardOperationalConfig2 = (InspireCardOperationalConfig) aBManager.getValueSafely(true, "aigc_ugc_fusion_inspire_card_operational_config", 31744, InspireCardOperationalConfig.class, inspireCardOperationalConfig);
            if (inspireCardOperationalConfig2 != null) {
                return inspireCardOperationalConfig2;
            }
            return inspireCardOperationalConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.AigcUgcFusionInspireCardOperationalConfig$opreationalConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return AigcUgcFusionInspireCardOperationalConfig.Default;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Map<String, UnifyLoadingTimeConsumingModel> map = (Map) SettingsManager.getInstance().getValueSafely("support_unify_aigc_edit_loading_config", Map.class, SupportUnifyAIGCEditLoadingConfig.DEFAULT);
        if (map == null) {
            map = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getDEFAULT();
        }
        map.put("template", AITemplateLoadingConfig.INSTANCE.getValue());
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        SupportUnifyAIGCEditLoadingConfig supportUnifyAIGCEditLoadingConfig = SupportUnifyAIGCEditLoadingConfig.INSTANCE;
        try {
            Map map = (Map) GsonUtil.fromJson(GsonUtil.toJson(supportUnifyAIGCEditLoadingConfig.getConfig()), new TypeToken<Map<String, ? extends UnifyLoadingTimeConsumingModel>>() { // from class: com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig$getConfig$2$1
            }.getType());
            if (map == null) {
                return supportUnifyAIGCEditLoadingConfig.getDEFAULT();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.SupportUnifyAIGCEditLoadingConfig$getConfig$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return SupportUnifyAIGCEditLoadingConfig.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            LoadingProgressingDraft loadingProgressingDraft = (LoadingProgressingDraft) GsonUtil.fromJson(GsonUtil.toJson(SupportUnifyAIGCEditLoadingProgressingDraft.jsonConfig), new TypeToken<LoadingProgressingDraft>() { // from class: com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft$config$2$1
            }.getType());
            if (loadingProgressingDraft == null) {
                return SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getDEFAULT();
            }
            return loadingProgressingDraft;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.SupportUnifyAIGCEditLoadingProgressingDraft$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getDEFAULT();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            RedPacketDefaultSettings redPacketDefaultSettings = RedPacketSettings.LIZ;
            RedPacketDefaultSettings redPacketDefaultSettings2 = (RedPacketDefaultSettings) settingsManager.getValueSafely("tools_red_packet_settings", RedPacketDefaultSettings.class, redPacketDefaultSettings);
            if (redPacketDefaultSettings2 == null) {
                RedPacketDefaultSettings redPacketDefaultSettings3 = RedPacketSettings.LIZ;
                return redPacketDefaultSettings;
            }
            return redPacketDefaultSettings2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.red.RedPacketSettings$settings$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            RedPacketDefaultSettings redPacketDefaultSettings4 = RedPacketSettings.LIZ;
            return RedPacketSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            ABManager aBManager = ABManager.getInstance();
            ToolsEffectLandingTabConfig.EffectLandingTabConfig effectLandingTabConfig = ToolsEffectLandingTabConfig.LIZ;
            ToolsEffectLandingTabConfig.EffectLandingTabConfig effectLandingTabConfig2 = (ToolsEffectLandingTabConfig.EffectLandingTabConfig) aBManager.getValueSafely(true, "tools_record_effect_landing_strategy_config", 31744, ToolsEffectLandingTabConfig.EffectLandingTabConfig.class, effectLandingTabConfig);
            if (effectLandingTabConfig2 == null) {
                ToolsEffectLandingTabConfig.EffectLandingTabConfig effectLandingTabConfig3 = ToolsEffectLandingTabConfig.LIZ;
                return effectLandingTabConfig;
            }
            return effectLandingTabConfig2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.cam1.lan2.ToolsEffectLandingTabConfig$settings$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsEffectLandingTabConfig.EffectLandingTabConfig effectLandingTabConfig4 = ToolsEffectLandingTabConfig.LIZ;
            return ToolsEffectLandingTabConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Boolean boolCreateFailure;
        boolean zBooleanValue;
        try {
            boolCreateFailure = C407000Fqp.LIZ.getValue();
            Result.m1866constructorimpl(boolCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.GameDetailLynxConfigProvider$lynxUpdateSettingsEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            boolCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(boolCreateFailure);
        }
        if (Result.m1872isFailureimpl(boolCreateFailure)) {
            boolCreateFailure = null;
        }
        Boolean bool = (Boolean) boolCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int iIntValue = ((Number) DraftClean4InfiniPreview.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 100) {
                    return OperationType.NOTHING;
                }
                return OperationType.FILE_DELETE;
            }
            return OperationType.FILE_RECOVER;
        }
        return OperationType.FILE_SOFT_DELETE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        int iIntValue = ((Number) DraftClean4InfiniSaveLocal.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 100) {
                    return OperationType.NOTHING;
                }
                return OperationType.FILE_DELETE;
            }
            return OperationType.FILE_RECOVER;
        }
        return OperationType.FILE_SOFT_DELETE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(Process.myPid());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.DraftDBLog$pid$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        return (Integer) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(Process.myPid());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.DraftEventTracker$pid$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        return (Integer) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.DraftEventTracker$updateVersion$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Integer) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(Process.myPid());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.mon.tra8.EcgTraceSpans$pid$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        return (Integer) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C431850Gpo c431850Gpo = (C431850Gpo) ABManager.getInstance().getValueSafely(true, "tools_ai_template_in_app_push_text", 31744, C431850Gpo.class, AITemplateQueuePushText.LIZ);
        if (c431850Gpo == null) {
            return new C431850Gpo("AI 制作中...", "已帮你存入草稿箱", "已制作完成", "已帮你存入草稿箱", "去查看");
        }
        return c431850Gpo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$796(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        try {
            Map map = (Map) ABManager.getInstance().getValueSafely(true, "tool_theme_video_text_sticker", 31744, Map.class, ToolThemeVideoTemplateId.LIZ);
            if (map != null) {
                String str = (String) map.get("release_id");
                if (str != null) {
                    return str;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.gen13.con1.ToolThemeVideoTemplateId$effectId$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "122123842";
    }

    public static /* bridge */ /* synthetic */ Object invoke$821(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        if (C2268221DjV.LIZ().LJLI().isBOEEnable()) {
            return (ImageTemplateApi) CreativeNetworkFactory.LIZ("https://boe.aweme.snssdk.com", ImageTemplateApi.class, com.bytedance.sysoptimizer.fdleak.BuildConfig.VERSION_CODE, null);
        }
        return (ImageTemplateApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), ImageTemplateApi.class, com.bytedance.sysoptimizer.fdleak.BuildConfig.VERSION_CODE, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        String str = (String) ECAIGuideLibra.LIZ.getValue();
        if (C1020003s3.LIZIZ(str)) {
            return new JSONObject();
        }
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.uti.ECAIGuideLibra$abParamsJSON$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            return jSONObject;
        }
        return new JSONObject();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(0, new PSSelectedMsgView.UIParams(84.0f, 3.0f)), TuplesKt.to(1, new PSSelectedMsgView.UIParams(94.0f, 4.0f)), TuplesKt.to(2, new PSSelectedMsgView.UIParams(104.0f, 5.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFoundationAVServiceProxy hashcode: ");
        sb.append(IAVServiceProxy.class.hashCode());
        C1G59.LIZLLL(c530450KkS, "Tools-Client", StringBuilderCache.release(sb));
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get IFoundationAVServiceProxy service: ");
            sb2.append(iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getClass().getCanonicalName());
            C1G59.LIZLLL(c530450KkS, "Tools-Client", StringBuilderCache.release(sb2));
            return iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin;
        }
        throw new RuntimeException("IAVServiceProxy should be set, before use AVEnv.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        List list;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (list = (List) iLivePlayerHostServiceHostService.getSettingsValueForKey("live_sdk_vrtype_allow_list", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2}))) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\\\"vr_type\\\":");
                sb.append(iIntValue);
                arrayList.add(StringBuilderCache.release(sb));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"\\\"vr_type\\\":1", "\\\"vr_type\\\":2"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Map<String, String> mapLIZ;
        C404100Fm9 c404100Fm9 = (C404100Fm9) XrSafeNotifyConfigSettings.LIZIZ.getValue();
        if (c404100Fm9 != null && (mapLIZ = c404100Fm9.LIZ()) != null) {
            ArrayList arrayList = new ArrayList(mapLIZ.size());
            Iterator<Map.Entry<String, String>> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt(it.next().getKey())));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Lazy lazy = GMultiCDNDownloadOpt.LIZ;
        try {
            JSONObject jSONObjectLIZIZ = C19533711Ns.LIZIZ();
            if (jSONObjectLIZIZ != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cdnConfigStr ");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                StringBuilderCache.release(sb);
                return (com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNConfig) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, com.bytedance.gamecenter.base.multicdn.GDownloadMultiCDNConfig.class);
            }
            Result.m1866constructorimpl(null);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.mul26.gm", "pacdcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        Object obj = VSearchRequestOptForImgStrategy.LIZ;
        Object valueSafely = aBManager.getValueSafely(true, "vision_search_image_compression_strategy", 31744, List.class, obj);
        if (valueSafely == null) {
            List<C0GYV> list = VSearchRequestOptForImgStrategy.LIZ;
        } else {
            obj = valueSafely;
        }
        try {
            Object objFromJson = new Gson().fromJson(FormatExtensionKtKt.toJSONString(obj), new TypeToken<List<? extends C0GYV>>() { // from class: X.0FyU
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return CollectionsKt___CollectionsKt.sortedWith((List) objFromJson, new AComparatorS63S0000000_9(3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.VSearchRequestOptForImgStrategy$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            List<C0GYV> list2 = VSearchRequestOptForImgStrategy.LIZ;
            return VSearchRequestOptForImgStrategy.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("tools_aigc_core_ai_process_all", CollectionsKt__CollectionsJVMKt.listOf(new C418670GNa(AIGCPerfMonitor.LIZIZ("loading", true), AIGCPerfMonitor.LIZIZ("loading", false)))), TuplesKt.to("tools_aigc_core_ai_post_process_all", CollectionsKt__CollectionsJVMKt.listOf(new C418670GNa(AIGCPerfMonitor.LIZIZ("resource_fetch", true), AIGCPerfMonitor.LIZIZ("resource_fetch", false)))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ArrayList arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1 = NLETemplateJNI.NLETemplateModel_getSupportFeatureBits__SWIG_1();
        Intrinsics.checkNotNullExpressionValue(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1, "getSupportFeatureBits(...)");
        List list = CollectionsKt___CollectionsKt.toList(arrayListNLETemplateModel_getSupportFeatureBits__SWIG_1);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Long) it.next()).toString());
        }
        return GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        ABManager aBManager = ABManager.getInstance();
        Object obj = DraftBoxPrompt.LIZ;
        Object valueSafely = aBManager.getValueSafely(true, "draft_box_prompt", 31744, List.class, obj);
        if (valueSafely == null) {
            List<C411780FyX> list = DraftBoxPrompt.LIZ;
        } else {
            obj = valueSafely;
        }
        try {
            Object objFromJson = new Gson().fromJson(FormatExtensionKtKt.toJSONString(obj), new TypeToken<List<? extends C411780FyX>>() { // from class: X.0FyW
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.ut.DraftBoxPrompt$configs$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            List<C411780FyX> list2 = DraftBoxPrompt.LIZ;
            return DraftBoxPrompt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setId("id_fake_header");
        effect.setUnzipPath("");
        return effect;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().getApplicationService().getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("access_key", "fae2a2a24fb82f388aec1c50610d522e"), TuplesKt.to("aid", Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())), TuplesKt.to("region_key", C1GAI.LJ(6)), TuplesKt.to("device_id", TeaAgent.getServerDeviceId()), TuplesKt.to("device_platform", "android"), TuplesKt.to("device_type", Build.MODEL), TuplesKt.to("channel", C765500Tth.LIZJ()), TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ()), TuplesKt.to("sdk_version", TEEffectUtils.getEffectVersion()), TuplesKt.to("os_version", Build.VERSION.RELEASE), TuplesKt.to("panel_key", "video_template"), TuplesKt.to("show_filtered_templates", Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Object objCreateFailure;
        Object obj = null;
        try {
            Context contextLIZIZ = C765500Tth.LIZIZ();
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            long jLIZ = C415260G9x.LIZ();
            if (jLIZ < 0) {
                Lazy<XBizDBWCDB2OpenHelper> lazy = XBizDBWCDB2OpenHelper.LIZ;
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new XBizDBWCDB2OpenHelper$Companion$deleteOldDB$1(null), 2, null);
            } else {
                XBizDBService.LIZIZ.getClass();
                XBizDBService.LIZJ = jLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xb_");
            sb.append(currentUserID);
            sb.append(XbizExprVersion.LIZ());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dy");
            sb2.append(currentUserID);
            sb2.append("xbiz");
            objCreateFailure = new XBizDBWCDB2OpenHelper(contextLIZIZ, strRelease, StringBuilderCache.release(sb2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.sec.dat1.XBizDBWCDB2OpenHelper$Companion$instance$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (XBizDBWCDB2OpenHelper) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$820(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        C2268221DjV.LIZ().getApplicationService().getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("access_key", "fae2a2a24fb82f388aec1c50610d522e"), TuplesKt.to("aid", Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ())), TuplesKt.to("region_key", C1GAI.LJ(6)), TuplesKt.to("device_id", TeaAgent.getServerDeviceId()), TuplesKt.to("device_platform", "android"), TuplesKt.to("device_type", Build.MODEL), TuplesKt.to("channel", C765500Tth.LIZJ()), TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ()), TuplesKt.to("sdk_version", TEEffectUtils.getEffectVersion()), TuplesKt.to("os_version", Build.VERSION.RELEASE), TuplesKt.to("panel_key", "side_slid"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, int[]] */
    public static /* bridge */ /* synthetic */ Object invoke$867(AFLambdaS305S0000000_9 aFLambdaS305S0000000_9) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new int[]{Color.argb(26, 255, 255, 255), Color.argb(25, 255, 255, 255), Color.argb(24, 255, 255, 255), Color.argb(23, 255, 255, 255), Color.argb(22, 255, 255, 255), Color.argb(21, 255, 255, 255), Color.argb(20, 255, 255, 255), Color.argb(19, 255, 255, 255), Color.argb(18, 255, 255, 255), Color.argb(17, 255, 255, 255), Color.argb(16, 255, 255, 255), Color.argb(15, 255, 255, 255)};
        C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(objectRef, (Ref.ObjectRef<Dialog>) 562), get$arr$(865), false);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, (int[]) objectRef.element);
        gradientDrawable.setCornerRadius(C423810Gcq.LIZ(20.0d));
        C423870Gcw.LIZIZ(get$arr$(866), new ALambdaS154S0101000_9(gradientDrawable, C423810Gcq.LIZ(0.5d), 2), true);
        return gradientDrawable;
    }
}
