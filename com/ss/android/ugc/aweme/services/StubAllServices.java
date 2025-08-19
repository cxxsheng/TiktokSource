package com.ss.android.ugc.aweme.services;

import X.AbstractC1023460cdB;
import X.AbstractC2274651Dts;
import X.C05WL;
import X.C097A;
import X.C0G9Z;
import X.C0GD1;
import X.C0GFA;
import X.C0GIE;
import X.C0GIS;
import X.C0GIT;
import X.C0GJ3;
import X.C0GK2;
import X.C0GNG;
import X.C0GNP;
import X.C0GNQ;
import X.C0GNS;
import X.C0GNX;
import X.C0GU1;
import X.C0JX0;
import X.C0JX1;
import X.C0JX2;
import X.C0JX3;
import X.C0JX4;
import X.C0JX5;
import X.C0JX6;
import X.C0JX7;
import X.C0JXA;
import X.C0JXB;
import X.C0JXD;
import X.C0JXE;
import X.C0JXF;
import X.C0JXG;
import X.C0JXH;
import X.C0JXK;
import X.C0JXP;
import X.C0RYG;
import X.C0SHE;
import X.C0TAY;
import X.C0TDA;
import X.C0TFA;
import X.C0TIK;
import X.C1BSO;
import X.C1DBC;
import X.C2226908hE;
import X.C2255641DAh;
import X.C423120Gbj;
import X.C515720K4h;
import X.C526200Kdb;
import X.C536020KtR;
import X.C567980M9h;
import X.C683740Ql7;
import X.C692300Qyv;
import X.C701360RWh;
import X.C731250SfY;
import X.C747690TEm;
import X.C748030TFu;
import X.C756090TeW;
import X.InterfaceC1346980l2z;
import X.InterfaceC1404360mXX;
import X.InterfaceC20723815wP;
import X.InterfaceC21600519Yq;
import X.InterfaceC2221041Bpb;
import X.InterfaceC2318801Fit;
import X.InterfaceC417670GJe;
import X.InterfaceC497690JWy;
import X.InterfaceC497700JWz;
import X.InterfaceC497740JXd;
import X.InterfaceC497750JXe;
import X.InterfaceC497820JXl;
import X.InterfaceC500110Jcc;
import X.InterfaceC500130Jce;
import X.InterfaceC535770Kt2;
import X.InterfaceC675480QUt;
import X.InterfaceC748680TIh;
import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.InputFilter;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import bolts.Task;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.inspire.model.CollectScene;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.port.in.IFestivalService;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.ui.CanShowPopupWindow;
import com.ss.android.ugc.aweme.services.StubServiceDelegate;
import com.ss.android.ugc.aweme.services.audio.IAudioModelService;
import com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback;
import com.ss.android.ugc.aweme.services.bean.FaceDetectResult;
import com.ss.android.ugc.aweme.services.clonex.ChosenUser;
import com.ss.android.ugc.aweme.services.clonex.FontEndInfo;
import com.ss.android.ugc.aweme.services.clonex.ICloneXService;
import com.ss.android.ugc.aweme.services.clonex.IFriendsFetcher;
import com.ss.android.ugc.aweme.services.clonex.IGeckoLoader;
import com.ss.android.ugc.aweme.services.clonex.IMusicFetcher;
import com.ss.android.ugc.aweme.services.clonex.IProfile;
import com.ss.android.ugc.aweme.services.clonex.IShare;
import com.ss.android.ugc.aweme.services.clonex.LogLevel;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.ResultData;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.closefriends.IMomentDraftService;
import com.ss.android.ugc.aweme.services.closefriends.IMomentPublishStateService;
import com.ss.android.ugc.aweme.services.comment.ICommentInfiniService;
import com.ss.android.ugc.aweme.services.comment.IProgressLoading;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.IComposerSafeCheckService;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.IOldSchemaCheckService;
import com.ss.android.ugc.aweme.services.composer.SchemaCallback;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.download.DownloadCustomConfig;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.services.download.DuetResourceDownloadListener;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.download.OnCancelListener;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.effect.BefViewParams;
import com.ss.android.ugc.aweme.services.effect.IEffectSdkService;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.services.external.ChooseMediaConfig;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.IAVInnerPushService;
import com.ss.android.ugc.aweme.services.external.IAVLocalMediaService;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.IAVTypeFaceService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.services.external.ICameraLayoutService;
import com.ss.android.ugc.aweme.services.external.ICaoService;
import com.ss.android.ugc.aweme.services.external.IChallengeService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.ICreativeLancetService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IDownloadCallback;
import com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.IFeedbackService;
import com.ss.android.ugc.aweme.services.external.IGrootService;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.services.external.IImageService;
import com.ss.android.ugc.aweme.services.external.IImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.external.IInitTaskService;
import com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService;
import com.ss.android.ugc.aweme.services.external.IKtvLyricViewAdapter;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.IMainEntranceService;
import com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketAction;
import com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService;
import com.ss.android.ugc.aweme.services.external.IPrivacyConfig;
import com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService;
import com.ss.android.ugc.aweme.services.external.IQrCodeService;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import com.ss.android.ugc.aweme.services.external.IStickPointVideoService;
import com.ss.android.ugc.aweme.services.external.ISyntheticService;
import com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp;
import com.ss.android.ugc.aweme.services.external.IVideoEditorListener;
import com.ss.android.ugc.aweme.services.external.ImageUploadOptions;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.SynthesisPhotoCallBack;
import com.ss.android.ugc.aweme.services.external.SynthesisTextConfig;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVLoaderService;
import com.ss.android.ugc.aweme.services.external.ability.IAVMusicService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.services.external.ability.IAVUtilsService;
import com.ss.android.ugc.aweme.services.external.ability.IAVVeSdkService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.ILargeTransactionService;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPlatformRecordEventService;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import com.ss.android.ugc.aweme.services.external.draft.IDraftDeleteService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftQueryService;
import com.ss.android.ugc.aweme.services.external.draft.IDraftSaveService;
import com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService;
import com.ss.android.ugc.aweme.services.external.generalpost.GeneralPostUIState;
import com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryShowEntrance;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType;
import com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyMainService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyPublishService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService;
import com.ss.android.ugc.aweme.services.external.miniapp.IExternalMiniAppService;
import com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult;
import com.ss.android.ugc.aweme.services.external.model.IAVModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvPublishManagerModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvPublishModelService;
import com.ss.android.ugc.aweme.services.external.model.IAvShortVideoService;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNAITrainer;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNHolder;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.services.external.poi.content.XBridgeBeanPoiGetPresetData;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.external.watermark.IAvWaterMarkService;
import com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService;
import com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateDataItem;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateEditConfig;
import com.ss.android.ugc.aweme.services.localtest.ILocalTestService;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.services.performance.ICrashReportService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.services.performance.ITraceReportService;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.GroupPublishModel;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.services.publish.anchor.VegaAnchorDeleteReason;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.recording.IStoryMaskCameraService;
import com.ss.android.ugc.aweme.services.recording.StoryMaskCameraBizData;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService;
import com.ss.android.ugc.aweme.services.share_story.services.IShareStoryMobService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.closefriends.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CloudAlbumServiceDefault;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumSettingsCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcMediaModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EnterFrom;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesMobService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPrivateService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesRepoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService;
import com.ss.android.ugc.aweme.services.template.IGenericTemplateService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.IActivityNameService;
import com.ss.android.ugc.aweme.services.video.IEffectCacheManager;
import com.ss.android.ugc.aweme.services.video.IPublishMaterialsCacheMockTool;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.sticker.IStickerViewService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class StubAllServices implements IAbilityService, ILargeTransactionService, IOpenPhotoNextService, IOpenPlatformRecordEventService, IAVDraftService, IABTestService, IQrCodeService, ICaoService, IImageService, IMainEntranceService, IRecordWatchService, IEffectFetchService, IRedPacketVideoService, IPitayaFlashMobRedPacketService, IKtvLyricViewAdapter, IAVTypeFaceService, IAVMonitorService, IInitTaskService, IConfigService, IInfoService, IAVFilterService, IAVExternalFamiliarService, IMomentsService, ISpecialPlusService, ISpecialPlusServiceV2, ISuperEntranceService, IActivityNameService, IAVPublishService, ISocialExpressService, ICloseFriendsExternalService, IVideoComposerService, IComposerService, IShareStoryService, IDuetAndDuetSingService, IAVModelService, ILocalTestService, IStoryService, IPublishPrivacyPermissionBizService, IVESdkServiceForMiniApp, ILegacyService, IAvWaterMarkService, IAvExternalJsBridgeService, IFeedbackService, IWaterMarkService, IFestivalService, IAVLocalMediaService, IStickerViewService, IStickPointVideoService, IShareCommodityService, IRecordPageFragmentService, C0JX0, ICommentService, IChallengeService, C0JX6, InterfaceC497700JWz, IECommerceIMService, IDownloadVideoService, IGrootService, ICloudAlbumService, ISmartVideoAnchorService, C0JX1, C0JX2, C0JX3, IAICreationQueueService, IAICreationService, ILocalLifeService, IEffectSdkService, IIMService, ILandingRecordService, IMemoriesService, C0JX4, IScanExtService, IExternalImageTemplateService, ISyntheticService, IStoryMaskCameraService, IInteractFloatWindowService, ICloneXService, ICameraLayoutService, IComposerSchemaService, IAVInnerPushService, IAudioModelService, IExternalMiniAppService, InterfaceC497690JWy, IPixelPlasticService, IVEPluginService, IPublishVideoToolsService, IEffectCacheManager, ISicilyCacheManager, C0JX7, IVegaCacheManager, C0G9Z, IAIGCLoraService, IGenericTemplateService, ICommentInfiniService, ISocialBrandService, IMultiMediaSDKService, C0JX5, IGeneralPostService, C0GNS {
    public final /* synthetic */ IAbilityService $$delegate_0;
    public final /* synthetic */ ILargeTransactionService $$delegate_1;
    public final /* synthetic */ IRecordWatchService $$delegate_10;
    public final /* synthetic */ IEffectFetchService $$delegate_11;
    public final /* synthetic */ IRedPacketVideoService $$delegate_12;
    public final /* synthetic */ IPitayaFlashMobRedPacketService $$delegate_13;
    public final /* synthetic */ IKtvLyricViewAdapter $$delegate_14;
    public final /* synthetic */ IAVTypeFaceService $$delegate_15;
    public final /* synthetic */ IAVMonitorService $$delegate_16;
    public final /* synthetic */ IInitTaskService $$delegate_17;
    public final /* synthetic */ IConfigService $$delegate_18;
    public final /* synthetic */ IInfoService $$delegate_19;
    public final /* synthetic */ IOpenPhotoNextService $$delegate_2;
    public final /* synthetic */ IAVFilterService $$delegate_20;
    public final /* synthetic */ IAVExternalFamiliarService $$delegate_21;
    public final /* synthetic */ IMomentsService $$delegate_22;
    public final /* synthetic */ ISpecialPlusService $$delegate_23;
    public final /* synthetic */ ISpecialPlusServiceV2 $$delegate_24;
    public final /* synthetic */ ISuperEntranceService $$delegate_25;
    public final /* synthetic */ IActivityNameService $$delegate_26;
    public final /* synthetic */ IAVPublishService $$delegate_27;
    public final /* synthetic */ ISocialExpressService $$delegate_28;
    public final /* synthetic */ ICloseFriendsExternalService $$delegate_29;
    public final /* synthetic */ IOpenPlatformRecordEventService $$delegate_3;
    public final /* synthetic */ IVideoComposerService $$delegate_30;
    public final /* synthetic */ IComposerService $$delegate_31;
    public final /* synthetic */ IShareStoryService $$delegate_32;
    public final /* synthetic */ IDuetAndDuetSingService $$delegate_33;
    public final /* synthetic */ IAVModelService $$delegate_34;
    public final /* synthetic */ ILocalTestService $$delegate_35;
    public final /* synthetic */ IStoryService $$delegate_36;
    public final /* synthetic */ IPublishPrivacyPermissionBizService $$delegate_37;
    public final /* synthetic */ IVESdkServiceForMiniApp $$delegate_38;
    public final /* synthetic */ ILegacyService $$delegate_39;
    public final /* synthetic */ IAVDraftService $$delegate_4;
    public final /* synthetic */ IAvWaterMarkService $$delegate_40;
    public final /* synthetic */ IAvExternalJsBridgeService $$delegate_41;
    public final /* synthetic */ IFeedbackService $$delegate_42;
    public final /* synthetic */ IWaterMarkService $$delegate_43;
    public final /* synthetic */ IFestivalService $$delegate_44;
    public final /* synthetic */ IAVLocalMediaService $$delegate_45;
    public final /* synthetic */ IStickerViewService $$delegate_46;
    public final /* synthetic */ IStickPointVideoService $$delegate_47;
    public final /* synthetic */ IShareCommodityService $$delegate_48;
    public final /* synthetic */ IRecordPageFragmentService $$delegate_49;
    public final /* synthetic */ IABTestService $$delegate_5;
    public final /* synthetic */ C0JX0 $$delegate_50;
    public final /* synthetic */ ICommentService $$delegate_51;
    public final /* synthetic */ IChallengeService $$delegate_52;
    public final /* synthetic */ C0JX6 $$delegate_53;
    public final /* synthetic */ InterfaceC497700JWz $$delegate_54;
    public final /* synthetic */ IECommerceIMService $$delegate_55;
    public final /* synthetic */ IDownloadVideoService $$delegate_56;
    public final /* synthetic */ IGrootService $$delegate_57;
    public final /* synthetic */ CloudAlbumServiceDefault $$delegate_58;
    public final /* synthetic */ ISmartVideoAnchorService $$delegate_59;
    public final /* synthetic */ IQrCodeService $$delegate_6;
    public final /* synthetic */ C0JX1 $$delegate_60;
    public final /* synthetic */ C0JX2 $$delegate_61;
    public final /* synthetic */ C0JX3 $$delegate_62;
    public final /* synthetic */ IAICreationQueueService $$delegate_63;
    public final /* synthetic */ IAICreationService $$delegate_64;
    public final /* synthetic */ ILocalLifeService $$delegate_65;
    public final /* synthetic */ IEffectSdkService $$delegate_66;
    public final /* synthetic */ IIMService $$delegate_67;
    public final /* synthetic */ ILandingRecordService $$delegate_68;
    public final /* synthetic */ IMemoriesService $$delegate_69;
    public final /* synthetic */ ICaoService $$delegate_7;
    public final /* synthetic */ C0JX4 $$delegate_70;
    public final /* synthetic */ IScanExtService $$delegate_71;
    public final /* synthetic */ IExternalImageTemplateService $$delegate_72;
    public final /* synthetic */ ISyntheticService $$delegate_73;
    public final /* synthetic */ IStoryMaskCameraService $$delegate_74;
    public final /* synthetic */ IInteractFloatWindowService $$delegate_75;
    public final /* synthetic */ ICloneXService $$delegate_76;
    public final /* synthetic */ ICameraLayoutService $$delegate_77;
    public final /* synthetic */ IComposerSchemaService $$delegate_78;
    public final /* synthetic */ IAVInnerPushService $$delegate_79;
    public final /* synthetic */ IImageService $$delegate_8;
    public final /* synthetic */ IAudioModelService $$delegate_80;
    public final /* synthetic */ IExternalMiniAppService $$delegate_81;
    public final /* synthetic */ InterfaceC497690JWy $$delegate_82;
    public final /* synthetic */ IPixelPlasticService $$delegate_83;
    public final /* synthetic */ IVEPluginService $$delegate_84;
    public final /* synthetic */ IPublishVideoToolsService $$delegate_85;
    public final /* synthetic */ IEffectCacheManager $$delegate_86;
    public final /* synthetic */ ISicilyCacheManager $$delegate_87;
    public final /* synthetic */ C0JX7 $$delegate_88;
    public final /* synthetic */ IVegaCacheManager $$delegate_89;
    public final /* synthetic */ IMainEntranceService $$delegate_9;
    public final /* synthetic */ C0G9Z $$delegate_90;
    public final /* synthetic */ IAIGCLoraService $$delegate_91;
    public final /* synthetic */ IGenericTemplateService $$delegate_92;
    public final /* synthetic */ ICommentInfiniService $$delegate_93;
    public final /* synthetic */ ISocialBrandService $$delegate_94;
    public final /* synthetic */ IMultiMediaSDKService $$delegate_95;
    public final /* synthetic */ C0JX5 $$delegate_96;
    public final /* synthetic */ IGeneralPostService $$delegate_97;
    public final /* synthetic */ C0GNS $$delegate_98;

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean AigcCreationFollowDirectToFusionPage() {
        return this.$$delegate_5.AigcCreationFollowDirectToFusionPage();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int AigcUgcFusionFollowRecordType() {
        return this.$$delegate_5.AigcUgcFusionFollowRecordType();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean AigcUgcFusionMainConfig() {
        return this.$$delegate_5.AigcUgcFusionMainConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean AigcUgcKeyWordsNewFormatExp() {
        return this.$$delegate_5.AigcUgcKeyWordsNewFormatExp();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    @Deprecated(message = "just for local_test using, will causing crash online env")
    public IVEExternalLibraryLoader IVEExternalLibraryLoader() {
        return this.$$delegate_84.IVEExternalLibraryLoader();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean abEnableAigcRefactorMultiMode() {
        return this.$$delegate_5.abEnableAigcRefactorMultiMode();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean abEnableSjbShareToStory(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.$$delegate_5.abEnableSjbShareToStory(scene);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean abImuseTemplateAB() {
        return this.$$delegate_5.abImuseTemplateAB();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean abUnifiedSmartVideoAnchor() {
        return this.$$delegate_5.abUnifiedSmartVideoAnchor();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean abUnifiedVideoCutAnchor() {
        return this.$$delegate_5.abUnifiedVideoCutAnchor();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addAVNationalTaskTips(C701360RWh c701360RWh) {
        this.$$delegate_27.addAVNationalTaskTips(c701360RWh);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public int addAudioTrack(String audioPath, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        return this.$$delegate_38.addAudioTrack(audioPath, i, i2, i3, i4);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addChallenge(Challenge challenge) {
        this.$$delegate_27.addChallenge(challenge);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public int addImageSticker(String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_38.addImageSticker(path, f, f2, f3, f4);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addMusic(MusicModel musicModel) {
        this.$$delegate_27.addMusic(musicModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addNationalTask(AVNationalTask aVNationalTask) {
        this.$$delegate_27.addNationalTask(aVNationalTask);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addPublishCallback(PublishCallback publishCallback, String str) {
        this.$$delegate_27.addPublishCallback(publishCallback, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void addStickersWithModel(AppCompatActivity appCompatActivity, FrameLayout p1, List<Effect> list, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.$$delegate_46.addStickersWithModel(appCompatActivity, p1, list, z, z2, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void addVEFileDownloadListener(String url, VEFileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_36.addVEFileDownloadListener(url, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void addVideoBindMaterial(VideoBindMaterial videoBindMaterial) {
        this.$$delegate_27.addVideoBindMaterial(videoBindMaterial);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void aggregateAndUploadResult() {
        this.$$delegate_7.aggregateAndUploadResult();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void agreePrivacyPolicy() {
        this.$$delegate_19.agreePrivacyPolicy();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean aiPortraitDisplayAdjust() {
        return this.$$delegate_5.aiPortraitDisplayAdjust();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String aigcInfoSourceToAigcType(String str) {
        return this.$$delegate_64.aigcInfoSourceToAigcType(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean aigcUgcFusionFollowDefault() {
        return this.$$delegate_5.aigcUgcFusionFollowDefault();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void anchorMonitoringMob(String str, String str2, String str3, CommerceModel commerceModel, MicroAppModel microAppModel, POIModel pOIModel, Anchor anchor, String str4) {
        this.$$delegate_27.anchorMonitoringMob(str, str2, str3, commerceModel, microAppModel, pOIModel, anchor, str4);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void anchorMonitoringMobForMicroApp(String str, String str2, String str3, MicroAppModel microAppModel, String str4) {
        this.$$delegate_27.anchorMonitoringMobForMicroApp(str, str2, str3, microAppModel, str4);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void anchorMonitoringTerminalMonitor(BaseShortVideoContext baseShortVideoContext) {
        this.$$delegate_27.anchorMonitoringTerminalMonitor(baseShortVideoContext);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel appendNationalTaskInfoForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask) {
        return this.$$delegate_54.appendNationalTaskInfoForCommerceModel(commerceModel, aVNationalTask);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public String appendUrlParamForMomentMemory(String str, String str2, String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return this.$$delegate_67.appendUrlParamForMomentMemory(str, str2, shootWay);
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public void applyTemplateToImageWithEditConfig(TemplateEditConfig config, IExternalImageTemplateService.TemplateTaskCallback callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_72.applyTemplateToImageWithEditConfig(config, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public void applyTemplateToImageWithOriginImagePath(TemplateDataItem templateItem, String originImagePath, IExternalImageTemplateService.TemplateTaskCallback callback) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_72.applyTemplateToImageWithOriginImagePath(templateItem, originImagePath, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void associateCondition(Class<? extends TrackParamsCondition> conditionType, List<String> eventNames) {
        Intrinsics.checkNotNullParameter(conditionType, "conditionType");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        this.$$delegate_31.associateCondition(conditionType, eventNames);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void attachXbizFragment(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_4.attachXbizFragment(activity);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void avCameraInitManagerInit(int i, boolean z, boolean z2) {
        this.$$delegate_17.avCameraInitManagerInit(i, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void avCameraInitManagerInit(boolean z, boolean z2, int i, boolean z3, boolean z4) {
        this.$$delegate_17.avCameraInitManagerInit(z, z2, i, z3, z4);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVMusicService avMusicService() {
        return this.$$delegate_0.avMusicService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void avPerformanceLog(int i, String type, String info) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(info, "info");
        this.$$delegate_36.avPerformanceLog(i, type, info);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVUtilsService avUtilsService() {
        return this.$$delegate_0.avUtilsService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public IAVSettingsService avsettingsConfig() {
        return this.$$delegate_18.avsettingsConfig();
    }

    @Override // X.InterfaceC497690JWy
    public void bindMobile(Activity activity, String str, Bundle bundle, C0JXP c0jxp) {
        this.$$delegate_82.bindMobile(activity, str, bundle, c0jxp);
    }

    @Override // X.InterfaceC497690JWy
    public boolean bindServiceIsisToutiaoBind() {
        return this.$$delegate_82.bindServiceIsisToutiaoBind();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String bubbleTipAfterCollecting() {
        return this.$$delegate_5.bubbleTipAfterCollecting();
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel buildCommerceModel(String str, LiveModel liveModel) {
        return this.$$delegate_54.buildCommerceModel(str, liveModel);
    }

    @Override // X.C0JX3
    public void buildDraft(Activity activity, AIGCStickerModel params, Intent intent, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        this.$$delegate_62.buildDraft(activity, params, intent, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public Observable<Intent> buildEnterEditPageIntent(FragmentActivity context, C0JXD params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.$$delegate_28.buildEnterEditPageIntent(context, params);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public ICacheService cacheConfig() {
        return this.$$delegate_18.cacheConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void calculateAdaptPlan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_19.calculateAdaptPlan(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Observable<Pair<Integer, Integer>> calculateBackgroundColor(String videoPath, int i, int i2, String coverUrl, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, C2226908hE c2226908hE) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        return this.$$delegate_36.calculateBackgroundColor(videoPath, i, i2, coverUrl, blackAreaDetectResultWrapper, c2226908hE);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void calculateItemCount(MusicWaveBean musicWaveBean, int i, long j) {
        this.$$delegate_39.calculateItemCount(musicWaveBean, i, j);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Pair<Integer, Integer> calculatePortraitModeScreenSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_36.calculatePortraitModeScreenSize(context);
    }

    @Override // X.C0JX2
    public Disposable calculateProgress(String taskId, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        return this.$$delegate_61.calculateProgress(taskId, progressCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Pair<Integer, Integer> calculateScreenSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_36.calculateScreenSize(context);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public ICallbackService callbackService() {
        return this.$$delegate_31.callbackService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public void cameraMarkPreOpenRoutineOver() {
        this.$$delegate_0.cameraMarkPreOpenRoutineOver();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVCameraService cameraService() {
        return this.$$delegate_0.cameraService();
    }

    @Override // X.C0JX0
    public boolean canEncodeToAlbumLive() {
        return this.$$delegate_50.canEncodeToAlbumLive();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean canRecreate() {
        return this.$$delegate_33.canRecreate();
    }

    @Override // X.InterfaceC497690JWy
    public boolean canSetGeoFencing() {
        return this.$$delegate_82.canSetGeoFencing();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean canUseHighQuality() {
        return this.$$delegate_36.canUseHighQuality();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public boolean cancel() {
        return this.$$delegate_38.cancel();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void cancelAndRemovePublish(String str, boolean z) {
        this.$$delegate_27.cancelAndRemovePublish(str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void cancelCloudCompileTask(String originResourceId) {
        Intrinsics.checkNotNullParameter(originResourceId, "originResourceId");
        this.$$delegate_36.cancelCloudCompileTask(originResourceId);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void cancelCreateUploadTask(int i) {
        this.$$delegate_58.cancelCreateUploadTask(i);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public void cancelDownload(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.$$delegate_56.cancelDownload(key);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void cancelPreLoad(String themeId, String schema) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.$$delegate_97.cancelPreLoad(themeId, schema);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public void cancelRecordFirstFrame(String cancelReason) {
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        this.$$delegate_16.cancelRecordFirstFrame(cancelReason);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void cancelRunningTasks(Map<String, Integer> taskMap, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(taskMap, "taskMap");
        this.$$delegate_63.cancelRunningTasks(taskMap, map);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void cancelToEdit() {
        this.$$delegate_97.cancelToEdit();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public void cancelWaterMark() {
        this.$$delegate_43.cancelWaterMark();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int canvasToImageAlbumDownloadMaxDuration() {
        return this.$$delegate_5.canvasToImageAlbumDownloadMaxDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public String changeSourceInfo(String str, String str2, CommerceModel commerceModel) {
        return this.$$delegate_89.changeSourceInfo(str, str2, commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void changeStoryTTL(String str, int i) {
        this.$$delegate_36.changeStoryTTL(str, i);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean changeToClientRenderAIGCDraftAndOpen(Activity activity, String draftId, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_63.changeToClientRenderAIGCDraftAndOpen(activity, draftId, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean changeToImagesDraftAndOpen(Activity activity, AICreationTaskInfo taskInfo, String draftId, List<String> imagePathList, String coverPath, String enterMethod, int i, Effect effect, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_63.changeToImagesDraftAndOpen(activity, taskInfo, draftId, imagePathList, coverPath, enterMethod, i, effect, str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean changeToMultiImagesDraftAndOpen(Activity activity, String draftId, List<String> imagePathList, String coverPath, String enterMethod, int i, Effect effect, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_63.changeToMultiImagesDraftAndOpen(activity, draftId, imagePathList, coverPath, enterMethod, i, effect, str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean changeToNormalLivePhotoDraftAndOpen(Activity activity, String draftId, List<AIGenerationLivePhotoInfo> pathList, String coverPath, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_63.changeToNormalLivePhotoDraftAndOpen(activity, draftId, pathList, coverPath, enterMethod, str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean changeToNormalVideoDraftAndOpen(Activity activity, String draftId, String videoPath, String coverPath, String enterMethod, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_63.changeToNormalVideoDraftAndOpen(activity, draftId, videoPath, coverPath, enterMethod, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
    public boolean checkActivityIsActive(Activity activity) {
        return this.$$delegate_41.checkActivityIsActive(activity);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void checkCategoryIsUpdate(String panel, String category, Map<String, String> map, ICheckChannelListener iCheckChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        this.$$delegate_11.checkCategoryIsUpdate(panel, category, map, iCheckChannelListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void checkDraftEntranceActuallyShow() {
        this.$$delegate_4.checkDraftEntranceActuallyShow();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void checkDraftEntranceNeedShow() {
        this.$$delegate_4.checkDraftEntranceNeedShow();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkIsAlreadyPublished(Context context) {
        return this.$$delegate_27.checkIsAlreadyPublished(context);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkIsAlreadyPublishedWithoutToast() {
        return this.$$delegate_27.checkIsAlreadyPublishedWithoutToast();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean checkMusicPanelAudioPermission(FragmentActivity fragmentActivity) {
        return this.$$delegate_27.checkMusicPanelAudioPermission(fragmentActivity);
    }

    @Override // X.InterfaceC497700JWz
    public boolean checkNoCommerceData(CommerceModel commerceModel) {
        return this.$$delegate_54.checkNoCommerceData(commerceModel);
    }

    @Override // X.InterfaceC497700JWz
    public boolean checkNotSupportCommerceDataForImage(CommerceModel commerceModel) {
        return this.$$delegate_54.checkNotSupportCommerceDataForImage(commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void checkSecurityDialogReadyStatus(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_19.checkSecurityDialogReadyStatus(activity);
    }

    @Override // X.C0JX0
    public boolean checkStartChooseMediaPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_50.checkStartChooseMediaPermission(context);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public int checkUploadStatus() {
        return this.$$delegate_58.checkUploadStatus();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void chooseMediaForCloudAlbum(Activity activity, EnterFrom enterFrom, Pair<Long, String> pair) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.$$delegate_58.chooseMediaForCloudAlbum(activity, enterFrom, pair);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String chooseModel(Context context, IAIGCLoraService.Business business, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob, AiPortraitModelListResponse aiPortraitModelListResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(mob, "mob");
        return this.$$delegate_91.chooseModel(context, business, iCreateModelCallback, str, mob, aiPortraitModelListResponse);
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void clean() {
        this.$$delegate_22.clean();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void cleanAllDraft() {
        this.$$delegate_7.cleanAllDraft();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void cleanAllResourceFile() {
        this.$$delegate_7.cleanAllResourceFile();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void cleanCommon() {
        this.$$delegate_7.cleanCommon();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void cleanData() {
        this.$$delegate_58.cleanData();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
    public void cleanEffectImmediatelyOnlyForTest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_9.cleanEffectImmediatelyOnlyForTest(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
    public void cleanPresetImmediatelyOnlyForTest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_9.cleanPresetImmediatelyOnlyForTest(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void cleanTempCache() {
        this.$$delegate_7.cleanTempCache();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void clear() {
        this.$$delegate_58.clear();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IChallengeService
    public void clearChallenges() {
        this.$$delegate_52.clearChallenges();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void clearCloudAlbumSetting() {
        this.$$delegate_58.clearCloudAlbumSetting();
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void clearCommentDirtyDraft() {
        this.$$delegate_65.clearCommentDirtyDraft();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void clearFirstFrameBitmap() {
        this.$$delegate_36.clearFirstFrameBitmap();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public void clearIncreaseNtClickCount() {
        this.$$delegate_24.clearIncreaseNtClickCount();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void clearListener() {
        this.$$delegate_11.clearListener();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.ILargeTransactionService
    public void clearPreviousDiskBundle() {
        this.$$delegate_1.clearPreviousDiskBundle();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void clearProfilePortraitCache() {
        this.$$delegate_64.clearProfilePortraitCache();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void clearRecommendCameraPositioCache(String str) {
        this.$$delegate_27.clearRecommendCameraPositioCache(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void clearSaveSettings() {
        this.$$delegate_37.clearSaveSettings();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void clearTaskInfo(List<String> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.$$delegate_63.clearTaskInfo(taskList);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void clearTaskInfoForDraft(List<String> draftList) {
        Intrinsics.checkNotNullParameter(draftList, "draftList");
        this.$$delegate_63.clearTaskInfoForDraft(draftList);
    }

    @Override // X.C0JX1
    public void clearUploadFrameResult() {
        this.$$delegate_60.clearUploadFrameResult();
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void clearUserConfigCache(Context context, String uid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.$$delegate_76.clearUserConfigCache(context, uid);
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void clickAnchor(Activity activity, Aweme aweme, String str, String entranceFrom, Function0<Unit> jumpCutSame) {
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(jumpCutSame, "jumpCutSame");
        this.$$delegate_59.clickAnchor(activity, aweme, str, entranceFrom, jumpCutSame);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean clipLocalVideoKeyOpt() {
        return this.$$delegate_5.clipLocalVideoKeyOpt();
    }

    @Override // X.C0G9Z
    public void collectEffect(C0GU1 effectPlatform, String panel, List<String> favoriteIds, boolean z, Function1<? super List<String>, Unit> onSuccess, Function1<? super ExceptionResult, Unit> onError) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(favoriteIds, "favoriteIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.$$delegate_90.collectEffect(effectPlatform, panel, favoriteIds, z, onSuccess, onError);
    }

    @Override // X.C0G9Z
    public void collectPixelPlasticTemplate(String templateId, int i, boolean z, Function1<? super C423120Gbj, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.$$delegate_90.collectPixelPlasticTemplate(templateId, i, z, onSuccess, onError);
    }

    @Override // X.C0G9Z
    public Disposable collectTemplate(long j, int i, boolean z, Function1<? super C423120Gbj, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return this.$$delegate_90.collectTemplate(j, i, z, onSuccess, onError);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public boolean compile(String outputPath, Size outSize, IVideoEditorListener iVideoEditorListener) {
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(outSize, "outSize");
        return this.$$delegate_38.compile(outputPath, outSize, iVideoEditorListener);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void composeIntent(Activity activity, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_31.composeIntent(activity, editor, publishComposer, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public Object composeVideoModel(Context context, VideoComposer videoComposer, Continuation<? super BaseShortVideoContext> continuation) {
        return this.$$delegate_30.composeVideoModel(context, videoComposer, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void composerInfiniEditIntent(Activity activity, Creation creation, String callbackId, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_31.composerInfiniEditIntent(activity, creation, callbackId, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int concatVideo(String[] strArr, String str) {
        return this.$$delegate_27.concatVideo(strArr, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
    public void configEnv(HashMap<String, String> env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.$$delegate_95.configEnv(env);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void consumeReShootGuideIfAny(String str) {
        this.$$delegate_4.consumeReShootGuideIfAny(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertImgListToMp4(Activity activity, LifecycleOwner lifecycleOwner, List<String> imgPath, String str, boolean z, boolean z2, String str2, boolean z3, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        this.$$delegate_36.convertImgListToMp4(activity, lifecycleOwner, imgPath, str, z, z2, str2, z3, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertImgListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, Music music, boolean z, boolean z2, String str, boolean z3, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.$$delegate_36.convertImgListToMp4UseMusicUrl(activity, lifecycleOwner, resPath, music, z, z2, str, z3, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertImgToMp4(Context context, LifecycleOwner lifecycleOwner, String imgPath, String str, long j, String mp4Path, IStoryService.OnMuxImgToMp4Callback onMuxImgToMp4Callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(mp4Path, "mp4Path");
        this.$$delegate_36.convertImgToMp4(context, lifecycleOwner, imgPath, str, j, mp4Path, onMuxImgToMp4Callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertSingleLivePhotoToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, Music music, boolean z, boolean z2, String str, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.$$delegate_36.convertSingleLivePhotoToMp4UseMusicUrl(activity, lifecycleOwner, resPath, music, z, z2, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertSlidesListToMp4(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, String str, boolean z, boolean z2, String str2, boolean z3, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.$$delegate_36.convertSlidesListToMp4(activity, lifecycleOwner, resPath, str, z, z2, str2, z3, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void convertSlidesListToMp4UseMusicUrl(Activity activity, LifecycleOwner lifecycleOwner, List<String> resPath, Music music, boolean z, boolean z2, String str, boolean z3, Function1<? super File, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.$$delegate_36.convertSlidesListToMp4UseMusicUrl(activity, lifecycleOwner, resPath, music, z, z2, str, z3, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public VideoExposureData convertToExposureData(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return this.$$delegate_19.convertToExposureData(any);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public Observable<String> copyDrafts(int i) {
        return this.$$delegate_4.copyDrafts(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public File copyLocalMusicToDraftSync(String str, String srcFile, String name) {
        Intrinsics.checkNotNullParameter(srcFile, "srcFile");
        Intrinsics.checkNotNullParameter(name, "name");
        return this.$$delegate_4.copyLocalMusicToDraftSync(str, srcFile, name);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public boolean correctRecordDefaultTab(int i, List<?> list) {
        return this.$$delegate_39.correctRecordDefaultTab(i, list);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public boolean couldShowSpecialPlus() {
        return this.$$delegate_23.couldShowSpecialPlus();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public IImagesAdvanceSettingsManager createAdvanceSettingsManager(Context context, FragmentManager fragmentManager, BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.$$delegate_8.createAdvanceSettingsManager(context, fragmentManager, model);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
    public View createBefView(BefViewParams befViewParams) {
        Intrinsics.checkNotNullParameter(befViewParams, "befViewParams");
        return this.$$delegate_66.createBefView(befViewParams);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public InterfaceC20723815wP createDownloadDialog(Context context, List<C756090TeW> data, C756090TeW c756090TeW, C05WL titleInfo, Function1<? super C756090TeW, Unit> onItemClickListener, Function0<Unit> onCancelClickListener, Function0<Unit> onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(titleInfo, "titleInfo");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onCancelClickListener, "onCancelClickListener");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        return this.$$delegate_36.createDownloadDialog(context, data, c756090TeW, titleInfo, onItemClickListener, onCancelClickListener, onDismissListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IFeedbackService
    public Task<String> createFeedbackUploadALogTask(String mockConfigFileNameToken) {
        Intrinsics.checkNotNullParameter(mockConfigFileNameToken, "mockConfigFileNameToken");
        return this.$$delegate_42.createFeedbackUploadALogTask(mockConfigFileNameToken);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean createFileDownloader(String url, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.$$delegate_36.createFileDownloader(url, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IGroupPublishExtension createGroupExtension(GroupPublishModel groupPublishModel) {
        return this.$$delegate_27.createGroupExtension(groupPublishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String createModel(Context context, IAIGCLoraService.Business business, boolean z, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(mob, "mob");
        return this.$$delegate_91.createModel(context, business, z, iCreateModelCallback, str, mob, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object createMultiPortraitTask(IAIGCLoraService.Business business, String str, int i, List<IAIGCLoraService.MultiPortraitModelInfo> list, String str2, String str3, String str4, Continuation<? super IAIGCLoraService.MultiPortraitTaskInfo> continuation) {
        return this.$$delegate_91.createMultiPortraitTask(business, str, i, list, str2, str3, str4, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void createNewDraft(Context context, List<String> list, String str, Function1<? super Boolean, Unit> function1) {
        this.$$delegate_65.createNewDraft(context, list, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IKtvLyricViewAdapter
    public IKtvLyricViewAdapter.IProgressAwareWrapper createProgressAwareWrapper(Context context, String lyricPath, KtvMusic ktvModel, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lyricPath, "lyricPath");
        Intrinsics.checkNotNullParameter(ktvModel, "ktvModel");
        return this.$$delegate_14.createProgressAwareWrapper(context, lyricPath, ktvModel, i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.services.comment.ICommentInfiniService
    public IProgressLoading createProgressLoading() {
        return this.$$delegate_93.createProgressLoading();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public CanShowPopupWindow createQuickSavePopWithDraft(Activity activity, AwemeDraft awemeDraft, int i, View.OnClickListener onClickListener) {
        return this.$$delegate_27.createQuickSavePopWithDraft(activity, awemeDraft, i, onClickListener);
    }

    @Override // X.InterfaceC497700JWz
    public C0JXA createRecommendAnchorViewModel(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, String str, InterfaceC497740JXd interfaceC497740JXd) {
        return this.$$delegate_54.createRecommendAnchorViewModel(fragmentActivity, lifecycleOwner, str, interfaceC497740JXd);
    }

    @Override // X.C0JX3
    public Dialog createRestoreDialog(Context ctx, String draftId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        return this.$$delegate_62.createRestoreDialog(ctx, draftId);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public UIGroupLogicComponent<InfiniBusinessRootApi> createRootComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return this.$$delegate_69.createRootComponent(parentGroupScene, diContainer);
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public String[] createWaterMarkImages(String text, String dir, String commonName, String str, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(commonName, "commonName");
        return this.$$delegate_43.createWaterMarkImages(text, dir, commonName, str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public Uri creationAppendToUri(Uri uri, Creation creation, CommonData commonData) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        return this.$$delegate_78.creationAppendToUri(uri, creation, commonData);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public ISyncToBeautyMeService creationSyncService() {
        return this.$$delegate_27.creationSyncService();
    }

    @Override // X.C0JX7
    public <T> T creativeNetworkApi(String baseUrl, Class<T> api, int i, boolean z, List<? extends Interceptor> list, Object obj) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(api, "api");
        return (T) this.$$delegate_88.creativeNetworkApi(baseUrl, api, i, z, list, obj);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public InterfaceC675480QUt creativeVBoostService() {
        return this.$$delegate_0.creativeVBoostService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public int currentItemOfDuetSingPage() {
        return this.$$delegate_33.currentItemOfDuetSingPage();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesDataService dataService() {
        return this.$$delegate_69.dataService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void debugXBizLocalCheckDialog(Context context, Function1<? super Function1<? super List<String>, Unit>, Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        this.$$delegate_4.debugXBizLocalCheckDialog(context, dataLoader);
    }

    @Override // X.C0JX0
    public LivePhotoExportModel decodeLivePhoto(String path, String videoPath, String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        return this.$$delegate_50.decodeLivePhoto(path, videoPath, imagePath, z);
    }

    @Override // X.C0JX0
    public LivePhotoExportModel decodeLivePhoto(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_50.decodeLivePhoto(path, z);
    }

    @Override // X.C0JX0
    public LivePhotoExportModel decodeMotionPhoto(String path, String videoPath, String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        return this.$$delegate_50.decodeMotionPhoto(path, videoPath, imagePath, z);
    }

    @Override // X.C0JX0
    public LivePhotoExportModel decodeMotionPhoto(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_50.decodeMotionPhoto(path, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void decryptVideo(String inputPath, String outputPath, String decryptKey, Function0<Unit> onComplete, Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.$$delegate_67.decryptVideo(inputPath, outputPath, decryptKey, onComplete, onError);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void deleteCacheExplicitly() {
        this.$$delegate_97.deleteCacheExplicitly();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void deleteDraft(int i, AwemeDraft draft, String source) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_4.deleteDraft(i, draft, source);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void deleteImage(String str, String imagePath, Function1<? super Integer, Unit> deleteResult) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(deleteResult, "deleteResult");
        this.$$delegate_4.deleteImage(str, imagePath, deleteResult);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean deleteImageAlbumData(BaseShortVideoContext videoModel, int i) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        return this.$$delegate_36.deleteImageAlbumData(videoModel, i);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void deleteLivePublishItem(String str) {
        this.$$delegate_27.deleteLivePublishItem(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<Unit> deleteScanHistory(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.$$delegate_71.deleteScanHistory(ids);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void destory() {
        this.$$delegate_67.destory();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public void destroy() {
        this.$$delegate_38.destroy();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void destroyCallback(String callbackKey) {
        Intrinsics.checkNotNullParameter(callbackKey, "callbackKey");
        this.$$delegate_91.destroyCallback(callbackKey);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void destroyCloneX() {
        this.$$delegate_76.destroyCloneX();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void destroyFileDownloader(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.$$delegate_36.destroyFileDownloader(url);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Observable<BlackAreaDetectResultWrapper> detectBlackArea(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_36.detectBlackArea(context, str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Observable<Integer> directPublish(FragmentActivity activity, StoryPublishInfo publishInfo, ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        return this.$$delegate_36.directPublish(activity, publishInfo, generator);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean disableHeicInLowDevice() {
        return this.$$delegate_27.disableHeicInLowDevice();
    }

    @Override // com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService
    public boolean disableLivePodcastApi() {
        return this.$$delegate_21.disableLivePodcastApi();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void dismissProgressLoading() {
        this.$$delegate_97.dismissProgressLoading();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.$$delegate_49.dispatchTouchEvent(event);
    }

    @Override // X.C0JX2
    public void dispose() {
        this.$$delegate_61.dispose();
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void doCloudCompilerAndSilentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        this.$$delegate_30.doCloudCompilerAndSilentPublish(activity, videoComposer, function2, function22);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public void downloadEffect(Context context, String stickerId, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(iFetchEffectListener, "iFetchEffectListener");
        this.$$delegate_23.downloadEffect(context, stickerId, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void downloadEffect(String effectId, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.$$delegate_64.downloadEffect(effectId, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void downloadEffect(List<? extends Effect> effect, IFetchEffectListListener listener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.downloadEffect(effect, listener);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    @Deprecated(message = "use aigc-core download please")
    public Object downloadImage(String str, int i, String str2, int i2, Long l, List<String> list, String str3, String str4, C0GNG c0gng, Continuation<? super Boolean> continuation) {
        return this.$$delegate_63.downloadImage(str, i, str2, i2, l, list, str3, str4, c0gng, continuation);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void downloadImageForDebug(String url, String creationId, Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.$$delegate_64.downloadImageForDebug(url, creationId, onSuccess, onError);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public void downloadLoadingResources() {
        this.$$delegate_56.downloadLoadingResources();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void downloadMvEffect(Context context, Effect effect, IEffectDownloadProgressListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.downloadMvEffect(context, effect, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
    public Object downloadTypefaceByEffectId(Context context, String str, Continuation<? super Boolean> continuation) {
        return this.$$delegate_15.downloadTypefaceByEffectId(context, str, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void downloadVideo(Activity activity, VideoComposer videoComposer, boolean z, String str, Function1<? super Intent, Unit> function1, Function1<? super File, Unit> function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        this.$$delegate_30.downloadVideo(activity, videoComposer, z, str, function1, function12);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Object downloadVideoWithDownloader(String str, String str2, int i, String str3, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super String, Unit> function2, DownloadCustomConfig downloadCustomConfig, Continuation<? super DownloadResultParams> continuation) {
        return this.$$delegate_36.downloadVideoWithDownloader(str, str2, i, str3, function1, function2, downloadCustomConfig, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public Pair<List<XBridgeBeanPoiGetPresetData>, BaseShortVideoContext> draftConvertPoiGetPresetDataModel(AwemeDraft draft, String str, boolean z) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        return this.$$delegate_65.draftConvertPoiGetPresetDataModel(draft, str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean draftEdit(String awemeId, Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return this.$$delegate_27.draftEdit(awemeId, activity, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean duetWithOriginImageProfile() {
        return this.$$delegate_27.duetWithOriginImageProfile();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean duetWithOriginVideoProfile() {
        return this.$$delegate_27.duetWithOriginVideoProfile();
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public IDynamicLayoutService dynamicLayoutService() {
        return this.$$delegate_32.dynamicLayoutService();
    }

    @Override // X.C0JX3
    public void editDraft(Context ctx, String draftId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        this.$$delegate_62.editDraft(ctx, draftId);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public void editFirstFrameRender() {
        this.$$delegate_78.editFirstFrameRender();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVEffectService effectService() {
        return this.$$delegate_0.effectService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableComposerMigration() {
        return this.$$delegate_5.enableComposerMigration();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableConvertImgListToVideo() {
        return this.$$delegate_5.enableConvertImgListToVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableEffectFollowupInheritMusic() {
        return this.$$delegate_5.enableEffectFollowupInheritMusic();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableFontScaleModeInCamera() {
        return this.$$delegate_5.enableFontScaleModeInCamera();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableFontScaleModeOutCamera() {
        return this.$$delegate_5.enableFontScaleModeOutCamera();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean enableHighQualityVideo() {
        return this.$$delegate_37.enableHighQualityVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public boolean enableImageTemplateAnchor() {
        return this.$$delegate_72.enableImageTemplateAnchor();
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public boolean enableImageTemplateAnchorInAllPlace() {
        return this.$$delegate_72.enableImageTemplateAnchorInAllPlace();
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public boolean enableImageTemplateV2() {
        return this.$$delegate_72.enableImageTemplateV2();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableImageToVideoImageCountLimit() {
        return this.$$delegate_5.enableImageToVideoImageCountLimit();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public boolean enableLinkToThirdAppTraffic(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        return this.$$delegate_19.enableLinkToThirdAppTraffic(schemaUrl);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableMaterialFollowupSupportAlbumRecommend() {
        return this.$$delegate_5.enableMaterialFollowupSupportAlbumRecommend();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableMusicChangeRecordDurationOpt() {
        return this.$$delegate_5.enableMusicChangeRecordDurationOpt();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean enablePartialDownload() {
        return this.$$delegate_33.enablePartialDownload();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean enablePreUpload() {
        return this.$$delegate_27.enablePreUpload();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableSaveImageToVideoLocalWaterMask() {
        return this.$$delegate_5.enableSaveImageToVideoLocalWaterMask();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public int enableSpecialPlusV2() {
        return this.$$delegate_24.enableSpecialPlusV2();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableStickerDetailIconDynamic() {
        return this.$$delegate_5.enableStickerDetailIconDynamic();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableStickerRefactor() {
        return this.$$delegate_5.enableStickerRefactor();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public boolean enableStyleRecommend() {
        return this.$$delegate_19.enableStyleRecommend();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableTemplateFollowupInheritMusic() {
        return this.$$delegate_5.enableTemplateFollowupInheritMusic();
    }

    @Override // X.C0JX1
    public boolean enableUploadFrame() {
        return this.$$delegate_60.enableUploadFrame();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableVEAddLiveVideoWaterMark() {
        return this.$$delegate_5.enableVEAddLiveVideoWaterMark();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableVideoComposerMigrateInfini(String str) {
        return this.$$delegate_5.enableVideoComposerMigrateInfini(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableVideoRecordFragment() {
        return this.$$delegate_5.enableVideoRecordFragment();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean enableXBizLocalCheck() {
        return this.$$delegate_5.enableXBizLocalCheck();
    }

    @Override // X.C0JX0
    @Deprecated(message = "对厂商的兼容请使用下面的方法代替", replaceWith = @ReplaceWith(expression = "encodeLivePhoto(imagePath: String, videoPath: String, coverPresentTimeStampUS: Long)", imports = {}))
    public int encodeLivePhoto(String imagePath, String videoPath, long j, String outPath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        return this.$$delegate_50.encodeLivePhoto(imagePath, videoPath, j, outPath);
    }

    @Override // X.C0JX0
    public C515720K4h encodeLivePhoto(String imagePath, String videoPath, long j) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return this.$$delegate_50.encodeLivePhoto(imagePath, videoPath, j);
    }

    @Override // X.C0JX0
    public int encodeMotionPhoto(String imagePath, String videoPath, long j, String outPath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        return this.$$delegate_50.encodeMotionPhoto(imagePath, videoPath, j, outPath);
    }

    @Override // X.C0GNS
    public void endConcurrentReportableProcedure(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.endConcurrentReportableProcedure(pathName, stepName, c0gng, l, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void endDownloadEffectAlog(Effect effect, long j, long j2, int i, ExceptionResult exceptionResult) {
        this.$$delegate_19.endDownloadEffectAlog(effect, j, j2, i, exceptionResult);
    }

    @Override // X.C0GNS
    public void endReportableProcedure(String pathName, String stepName, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.endReportableProcedure(pathName, stepName, l, function1);
    }

    @Override // X.C0JX3
    public void enqueueInnerPush(Context ctx, String draftId) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        this.$$delegate_62.enqueueInnerPush(ctx, draftId);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void ensureAuthorizedToUpload(Context context, String enterFrom, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.$$delegate_58.ensureAuthorizedToUpload(context, enterFrom, onResult);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void enterPublishPage(Context context, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        this.$$delegate_27.enterPublishPage(context, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public ExecutorService executor() {
        return this.$$delegate_4.executor();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void exitRecordFragment(boolean z, boolean z2) {
        this.$$delegate_49.exitRecordFragment(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public IFestivalService festivalService() {
        return this.$$delegate_39.festivalService();
    }

    @Override // X.C0JX4
    public void fetchActivityInfo(String dynamicRecordSchema) {
        Intrinsics.checkNotNullParameter(dynamicRecordSchema, "dynamicRecordSchema");
        this.$$delegate_70.fetchActivityInfo(dynamicRecordSchema);
    }

    @Override // X.C0JX4
    public void fetchActivityInfo(String activityID, String schemaModeID, Function1<? super Bundle, Unit> successCallback, Function0<Unit> failCallback) {
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        Intrinsics.checkNotNullParameter(schemaModeID, "schemaModeID");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        this.$$delegate_70.fetchActivityInfo(activityID, schemaModeID, successCallback, failCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchAndDownloadEffectById(String effectId, IEffectDownloadProgressListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchAndDownloadEffectById(effectId, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchAndDownloadEffects(List<String> effectIds, boolean z, IFetchEffectListListener listener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchAndDownloadEffects(effectIds, z, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchAndDownloadProfileEffect(Context context, String panel, String leftCategory, String rightCategory, Function2<? super Effect, ? super Effect, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(leftCategory, "leftCategory");
        Intrinsics.checkNotNullParameter(rightCategory, "rightCategory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_11.fetchAndDownloadProfileEffect(context, panel, leftCategory, rightCategory, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchCategoryEffect(String panel, String str, int i, int i2, int i3, String str2, Map<String, String> map, IFetchCategoryEffectListener listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchCategoryEffect(panel, str, i, i2, i3, str2, map, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchCategoryEffectFromCache(String panel, String str, int i, int i2, int i3, String str2, IFetchCategoryEffectListener listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchCategoryEffectFromCache(panel, str, i, i2, i3, str2, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchCategoryPagingEffect(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        this.$$delegate_11.fetchCategoryPagingEffect(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchCategoryPagingEffectFromCache(String str, String str2, int i, int i2, int i3, String str3, Map<String, String> map, IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        this.$$delegate_11.fetchCategoryPagingEffectFromCache(str, str2, i, i2, i3, str3, map, iFetchCategoryEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchEffect(Effect effect, IFetchEffectListener listener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchEffect(effect, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchEffectById(List<String> effectId, IFetchEffectListByIdsListener listener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchEffectById(effectId, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchEffectModelTask(ReuseMobParamModel reuseMobParamModel) {
        Intrinsics.checkNotNullParameter(reuseMobParamModel, "reuseMobParamModel");
        this.$$delegate_11.fetchEffectModelTask(reuseMobParamModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchHotEffect(Context context, IEffectFetchService.FetchHotEffectListener fetchHotEffectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_11.fetchHotEffect(context, fetchHotEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void fetchMvById(Context context, String effectId, IFetchEffectListByIdsListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_11.fetchMvById(context, effectId, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public void fetchPixelPlasticModel(List<String> ids, boolean z, HashMap<String, Object> map, IEffectPlatformBaseListener<Object> listener) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_83.fetchPixelPlasticModel(ids, z, map, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public void fetchPixelPlasticModelWithCache(List<String> ids, boolean z, HashMap<String, Object> map, IEffectPlatformBaseListener<Object> listener) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_83.fetchPixelPlasticModelWithCache(ids, z, map, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.audio.IAudioModelService
    public void fetchResourcesByRequirementsAndModelNames(String requirement, String modelName, IDownloadModelCallback callback) {
        Intrinsics.checkNotNullParameter(requirement, "requirement");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_80.fetchResourcesByRequirementsAndModelNames(requirement, modelName, callback);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel fillNationalTaskOrChallengeForCommerceModel(CommerceModel commerceModel, AVNationalTask aVNationalTask, String str, TaskAnchorInfo taskAnchorInfo) {
        return this.$$delegate_54.fillNationalTaskOrChallengeForCommerceModel(commerceModel, aVNationalTask, str, taskAnchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public void fillShareIdIfNeed(String str, String str2, LinkedHashMap<String, String> fieldmap, CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        this.$$delegate_89.fillShareIdIfNeed(str, str2, fieldmap, commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public <D extends IComposerDaftModel, C extends Serializable> Function1<D, C> findConfigBuilder(ComposerType<D, C> type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.$$delegate_31.findConfigBuilder(type, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean fixCameraPerformanceStatistic() {
        return this.$$delegate_5.fixCameraPerformanceStatistic();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean fixEffectContextLeak() {
        return this.$$delegate_5.fixEffectContextLeak();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean fixResourcePathIsNullOptimized() {
        return this.$$delegate_5.fixResourcePathIsNullOptimized();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean flashMobExperiment() {
        return this.$$delegate_5.flashMobExperiment();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public float fontScale() {
        return this.$$delegate_5.fontScale();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public boolean forbidActivityJudge() {
        return this.$$delegate_24.forbidActivityJudge();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public boolean forbidRandomSticker() {
        return this.$$delegate_24.forbidRandomSticker();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean forbidSaveLocalWaterMark() {
        return this.$$delegate_5.forbidSaveLocalWaterMark();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public C0GU1 genEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_39.genEffectPlatform(context);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void generateCover(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Boolean> function1, Function1<? super String, Unit> onGenerateDone) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(onGenerateDone, "onGenerateDone");
        this.$$delegate_30.generateCover(activity, videoComposer, function1, onGenerateDone);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public String generatePhotoPath(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.$$delegate_28.generatePhotoPath(creationId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public String generateRandomUploadFramePhotoPath(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.$$delegate_28.generateRandomUploadFramePhotoPath(creationId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Bitmap generateStaticBgBitmap(Bitmap origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return this.$$delegate_36.generateStaticBgBitmap(origin);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public Object generateVideoCover(String str, String str2, Bitmap.CompressFormat compressFormat, Bitmap.Config config, Continuation<? super Boolean> continuation) {
        return this.$$delegate_55.generateVideoCover(str, str2, compressFormat, config, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationCreateActivity() {
        return this.$$delegate_26.getAICreationCreateActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationCreateLoraActivity() {
        return this.$$delegate_26.getAICreationCreateLoraActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationLoraCameraActivity() {
        return this.$$delegate_26.getAICreationLoraCameraActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationLoraPortraitActivity() {
        return this.$$delegate_26.getAICreationLoraPortraitActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationLoraPortraitSwitchPanelActivity() {
        return this.$$delegate_26.getAICreationLoraPortraitSwitchPanelActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationLoraUploadResultActivity() {
        return this.$$delegate_26.getAICreationLoraUploadResultActivity();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public AICreationEditModel getAICreationModel(AwemeDraft awemeDraft) {
        return this.$$delegate_63.getAICreationModel(awemeDraft);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getAICreationMultiLoraChooseActivity() {
        return this.$$delegate_26.getAICreationMultiLoraChooseActivity();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public AwemeDraft getAICreationTaskDraft(String str) {
        return this.$$delegate_63.getAICreationTaskDraft(str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public List<AwemeDraft> getAICreationTaskDrafts(List<String> taskIdList) {
        Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
        return this.$$delegate_63.getAICreationTaskDrafts(taskIdList);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public AICreationTaskInfo getAICreationTaskInfo(String str) {
        return this.$$delegate_63.getAICreationTaskInfo(str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public AICreationTaskInfo getAICreationTaskInfoByDraftId(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        return this.$$delegate_63.getAICreationTaskInfoByDraftId(draftId);
    }

    @Override // X.C0JX2
    public String getAIGCDraftId(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.$$delegate_61.getAIGCDraftId(taskId);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public AigcInfoModel getAIGCModelInfo(AwemeDraft awemeDraft) {
        return this.$$delegate_63.getAIGCModelInfo(awemeDraft);
    }

    @Override // X.C0JX2
    public String getAIGCTaskIdBy(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        return this.$$delegate_61.getAIGCTaskIdBy(draftId);
    }

    @Override // X.C0JX2
    public int getAIGCTaskProgress(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.$$delegate_61.getAIGCTaskProgress(taskId);
    }

    @Override // X.C0JX2
    public int getAIGCTaskStatus(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.$$delegate_61.getAIGCTaskStatus(taskId);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVNationalTask getAVNationalTask() {
        return this.$$delegate_27.getAVNationalTask();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public C701360RWh getAVNationalTaskTips() {
        return this.$$delegate_27.getAVNationalTaskTips();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public List<InterfaceC2221041Bpb> getAVStorageList() {
        return this.$$delegate_17.getAVStorageList();
    }

    @Override // X.InterfaceC497690JWy
    public int getAccountLogoutConstant() {
        return this.$$delegate_82.getAccountLogoutConstant();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean getAiEnhanceUseC1500() {
        return this.$$delegate_5.getAiEnhanceUseC1500();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public AigcSceneMobEnum getAigcSceneForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.getAigcSceneForPerfMonitor(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public AigcSourceMobEnum getAigcSourceForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.getAigcSourceForPerfMonitor(effect);
    }

    @Override // X.C0JX2
    public InterfaceC21600519Yq getAigcStickerMobService() {
        return this.$$delegate_61.getAigcStickerMobService();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getAigcType(int i) {
        return this.$$delegate_64.getAigcType(i);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getAigcType(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.getAigcType(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public AigcTypeMobEnum getAigcTypeForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.getAigcTypeForPerfMonitor(effect);
    }

    @Override // X.C0JX0
    public AlbumImportConfig getAlbumImportConfig() {
        return this.$$delegate_50.getAlbumImportConfig();
    }

    @Override // X.C0JX0
    public void getAlbumPhotoMedia(int i, int i2, Function2<? super Boolean, ? super List<MediaModel>, Unit> onMediaModelLoaded) {
        Intrinsics.checkNotNullParameter(onMediaModelLoaded, "onMediaModelLoaded");
        this.$$delegate_50.getAlbumPhotoMedia(i, i2, onMediaModelLoaded);
    }

    @Override // X.C0JX0
    public void getAlbumPhotoMedia(int i, int i2, boolean z, Function2<? super Boolean, ? super List<MediaModel>, Unit> onMediaModelLoaded) {
        Intrinsics.checkNotNullParameter(onMediaModelLoaded, "onMediaModelLoaded");
        this.$$delegate_50.getAlbumPhotoMedia(i, i2, z, onMediaModelLoaded);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void getAlbumStatus(long j, Function2<? super String, ? super EcState, Unit> onChanged) {
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        this.$$delegate_58.getAlbumStatus(j, onChanged);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Object getAlbums(String str, int i, Continuation<? super EcAlbumData> continuation) {
        return this.$$delegate_58.getAlbums(str, i, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public String getAllDraftData() {
        return this.$$delegate_7.getAllDraftData();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Set<C1BSO> getAllLandingInfo() {
        return this.$$delegate_27.getAllLandingInfo();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishModel> getAllPublishModel() {
        return this.$$delegate_27.getAllPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishAweme> getAllPublishPreviewAweme() {
        return this.$$delegate_27.getAllPublishPreviewAweme();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVInnerPushService
    public BaseBannerView getAsyncEffectPushWidget() {
        return this.$$delegate_79.getAsyncEffectPushWidget();
    }

    @Override // X.InterfaceC497690JWy
    public Intent getAuthorizeActivityStartIntent(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return this.$$delegate_82.getAuthorizeActivityStartIntent(appCompatActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Pair<Integer, Integer> getBgColorGradient(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this.$$delegate_36.getBgColorGradient(it);
    }

    @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
    public HashMap<String, String> getBuildConfig() {
        return this.$$delegate_95.getBuildConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public String getCameraCacheDir(String str) {
        return this.$$delegate_55.getCameraCacheDir(str);
    }

    @Override // X.C0JX0
    public List<MediaModel> getCameraMediaData(int i, int i2, String str) {
        return this.$$delegate_50.getCameraMediaData(i, i2, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public String getCameraShootDir(String str) {
        return this.$$delegate_55.getCameraShootDir(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean getCanSaveLivePhotoAsVideo() {
        return this.$$delegate_5.getCanSaveLivePhotoAsVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean getCanSaveLivePhotoToLocal() {
        return this.$$delegate_5.getCanSaveLivePhotoToLocal();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Pair<Integer, Integer> getCanvasSize() {
        return this.$$delegate_36.getCanvasSize();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public Observable<List<Effect>> getCategoryStickerList(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.$$delegate_46.getCategoryStickerList(p0);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getCheckDraftEntranceActuallyShowUid() {
        return this.$$delegate_4.getCheckDraftEntranceActuallyShowUid();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getCheckDraftEntranceNeedShowUid() {
        return this.$$delegate_4.getCheckDraftEntranceNeedShowUid();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public EffectListResponse getChildrenEffectListResponse() {
        return this.$$delegate_11.getChildrenEffectListResponse();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public ICloseFriendsConvertor getCloseFriendsConvertor() {
        return this.$$delegate_29.getCloseFriendsConvertor();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Boolean getCloudAlbumSetting() {
        return this.$$delegate_58.getCloudAlbumSetting();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Boolean getCloudAlbumSetting(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return this.$$delegate_58.getCloudAlbumSetting(secUid);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public String getCloudAlbumVersion() {
        return this.$$delegate_69.getCloudAlbumVersion();
    }

    @Override // X.C0JX1
    public String getCloudFeatureResult() {
        return this.$$delegate_60.getCloudFeatureResult();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public long getColdStartShowTimeV2() {
        return this.$$delegate_24.getColdStartShowTimeV2();
    }

    @Override // X.C0G9Z
    public Object getCollectedList(long j, int i, CollectScene collectScene, String str, String str2, String str3, Continuation<? super InspireListResponse> continuation) {
        return this.$$delegate_90.getCollectedList(j, i, collectScene, str, str2, str3, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public Class<? extends FragmentActivity> getCommentActivityClass() {
        return this.$$delegate_51.getCommentActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public CommentVideoModel getCommentVideoModel(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return this.$$delegate_51.getCommentVideoModel(publishModel);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel getCommerceModelFromSchema(String str) {
        return this.$$delegate_54.getCommerceModelFromSchema(str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IComposerSafeCheckService getComposerSafeCheckService() {
        return this.$$delegate_31.getComposerSafeCheckService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public ArrayList<Task<String>> getCompressAndGetBase64Tasks(ArrayList<String> imagePaths, int i, int i2) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        return this.$$delegate_65.getCompressAndGetBase64Tasks(imagePaths, i, i2);
    }

    @Override // X.C0JX1
    public String getContentUnderstandingKey() {
        return this.$$delegate_60.getContentUnderstandingKey();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Bitmap getCover(PublishModel publishModel) {
        return this.$$delegate_27.getCover(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Bitmap getCover(PublishModel publishModel, int i, int i2) {
        return this.$$delegate_27.getCover(publishModel, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public Object getCover(AwemeDraft awemeDraft, Continuation<? super String> continuation) {
        return this.$$delegate_4.getCover(awemeDraft, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getCoverFilePath(PublishModel publishModel) {
        return this.$$delegate_27.getCoverFilePath(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public C0GIT getCoverOverlayManager() {
        return this.$$delegate_63.getCoverOverlayManager();
    }

    @Override // X.InterfaceC497690JWy
    public void getCrossPlatformActivity(AppCompatActivity appCompatActivity) {
        this.$$delegate_82.getCrossPlatformActivity(appCompatActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVChallenge getCurChallenge() {
        return this.$$delegate_27.getCurChallenge();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public AVMusic getCurMusic() {
        return this.$$delegate_27.getCurMusic();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public MusicModel getCurMusicModel() {
        return this.$$delegate_27.getCurMusicModel();
    }

    @Override // X.InterfaceC497690JWy
    public User getCurUser() {
        return this.$$delegate_82.getCurUser();
    }

    @Override // X.C0JX2
    public String getCurrentAIGCTaskId() {
        return this.$$delegate_61.getCurrentAIGCTaskId();
    }

    @Override // X.InterfaceC497690JWy
    public String getCurrentSecUserID() {
        return this.$$delegate_82.getCurrentSecUserID();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public int getCurrentStoryLegalTTL(String str) {
        return this.$$delegate_36.getCurrentStoryLegalTTL(str);
    }

    @Override // X.InterfaceC497690JWy
    public C0TIK getCurrentUser() {
        return this.$$delegate_82.getCurrentUser();
    }

    @Override // X.InterfaceC497690JWy
    public String getCurrentUserID() {
        return this.$$delegate_82.getCurrentUserID();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getDBCreationTime() {
        return this.$$delegate_4.getDBCreationTime();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getDBEventAsJSON() {
        return this.$$delegate_4.getDBEventAsJSON();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public Map<Object, Object> getDataMapForEditActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_19.getDataMapForEditActivity(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public IDraftDataWatcher getDataWatcher() {
        return this.$$delegate_4.getDataWatcher();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getDefaultLoraGenerationType(String aigcType) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        return this.$$delegate_64.getDefaultLoraGenerationType(aigcType);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getDefaultModel(IAIGCLoraService.Business business, Continuation<? super AiPortraitModelStruct> continuation) {
        return this.$$delegate_91.getDefaultModel(business, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public IDraftDeleteService getDeleteService() {
        return this.$$delegate_4.getDeleteService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public String getDemonstrationDir(String str) {
        return this.$$delegate_39.getDemonstrationDir(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public DownloadCustomConfig getDownloadConfig() {
        return this.$$delegate_97.getDownloadConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getDraftBoxActivity() {
        return this.$$delegate_26.getDraftBoxActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public Pair<Integer, Long> getDraftCountAndStorageSize() {
        return this.$$delegate_4.getDraftCountAndStorageSize();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getDraftLifeCycle() {
        return this.$$delegate_4.getDraftLifeCycle();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getDraftPublishContent() {
        return this.$$delegate_4.getDraftPublishContent();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public String getDuetWorkspaceDir(String str) {
        return this.$$delegate_39.getDuetWorkspaceDir(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public long getDurationSinceAppForeground(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.$$delegate_19.getDurationSinceAppForeground(creationId);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function1<Activity, Unit> getEditAction(AwemeDraft awemeDraft, boolean z, boolean z2) {
        return this.$$delegate_27.getEditAction(awemeDraft, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function1<Activity, Unit> getEditAction(String awemeId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return this.$$delegate_27.getEditAction(awemeId, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public String getEditBottomText(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_37.getEditBottomText(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public EditPageSlideEffectMobModel getEditEffectModel(AwemeDraft awemeDraft) {
        return this.$$delegate_63.getEditEffectModel(awemeDraft);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void getEditFlowConfig(FlowEditorDSL init) {
        Intrinsics.checkNotNullParameter(init, "init");
        this.$$delegate_36.getEditFlowConfig(init);
    }

    @Override // X.C0G9Z
    public String getEditGenericEffectPanelName() {
        return this.$$delegate_90.getEditGenericEffectPanelName();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public Effect getEffect(String str) {
        return this.$$delegate_11.getEffect(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public IEffectCacheManager.EffectInfo getEffectInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.$$delegate_86.getEffectInfo(id);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public EffectManager getEffectManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_76.getEffectManager(context);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getEffectProvider(Aweme aweme) {
        return this.$$delegate_64.getEffectProvider(aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
    public String getEffectSDKVersion() {
        return this.$$delegate_66.getEffectSDKVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public String getEffectSdkVersion() {
        return this.$$delegate_22.getEffectSdkVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public int getEverphotoAuthVersion() {
        return this.$$delegate_58.getEverphotoAuthVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public List<User> getExcludeUserListAndRelease() {
        return this.$$delegate_37.getExcludeUserListAndRelease();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public String getFaceTrackPath() {
        return this.$$delegate_46.getFaceTrackPath();
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public String getFeatureBits() {
        return this.$$delegate_83.getFeatureBits();
    }

    @Override // com.ss.android.ugc.aweme.services.IAVFilterService
    public String getFilterFolder(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        return this.$$delegate_20.getFilterFolder(filterBean);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Bitmap getFirstFrameBitmap() {
        return this.$$delegate_36.getFirstFrameBitmap();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public String getFlashMobJoinDesc() {
        return this.$$delegate_12.getFlashMobJoinDesc();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public String getFlashMobTitle() {
        return this.$$delegate_12.getFlashMobTitle();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getHideDraftCreationIdOnAutoRetry() {
        return this.$$delegate_27.getHideDraftCreationIdOnAutoRetry();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getImageBeatMinPhotoCount() {
        return this.$$delegate_5.getImageBeatMinPhotoCount();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getImageEditActivityClass() {
        return this.$$delegate_26.getImageEditActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getImagePublishActivityClass() {
        return this.$$delegate_26.getImagePublishActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String getImageTemplateGuideUrl() {
        return this.$$delegate_5.getImageTemplateGuideUrl();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IFestivalService
    public boolean getInFestivalValue() {
        return this.$$delegate_44.getInFestivalValue();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getInfiniEditActivity() {
        return this.$$delegate_26.getInfiniEditActivity();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> getInitAdvancedSettingsAction(FragmentActivity fragmentActivity, BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.getInitAdvancedSettingsAction(fragmentActivity, baseShortVideoContext);
    }

    @Override // X.InterfaceC497690JWy
    public boolean getIsPublishSyncToToutiaoCache() {
        return this.$$delegate_82.getIsPublishSyncToToutiaoCache();
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public LegoTask getJSEventSubscriberTask() {
        return this.$$delegate_56.getJSEventSubscriberTask();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean getKitManageRegister() {
        return this.$$delegate_27.getKitManageRegister();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public String getLastPagePlayGid() {
        return this.$$delegate_19.getLastPagePlayGid();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getLastTaskId() {
        return this.$$delegate_27.getLastTaskId();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getLiveNoticeSetting() {
        return this.$$delegate_27.getLiveNoticeSetting();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public long getLivePhotoAnimDuration() {
        return this.$$delegate_5.getLivePhotoAnimDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getLivePhotoImageShowDuration() {
        return this.$$delegate_5.getLivePhotoImageShowDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IAVPublishService.onLivePublishCallback getLivePublishCallback() {
        return this.$$delegate_27.getLivePublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IAVPublishService.LiveThumCallback getLiveThumCallback() {
        return this.$$delegate_27.getLiveThumCallback();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public C692300Qyv<GeneralPostUIState> getLoadUIState() {
        return this.$$delegate_97.getLoadUIState();
    }

    @Override // X.C0JX2
    public InterfaceC535770Kt2 getLoadingActivityService() {
        return this.$$delegate_61.getLoadingActivityService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public Map<String, String> getLoadingMobParams(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        return this.$$delegate_97.getLoadingMobParams(themeId);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getLocalImagePath(String scene, String str, ImageUrlStruct imageUrlStruct) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.$$delegate_27.getLocalImagePath(scene, str, imageUrlStruct);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public String getLocalPath(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_56.getLocalPath(key);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getLocalPortraitModelId(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.$$delegate_64.getLocalPortraitModelId(uid);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getLokiBizParam(Effect effect) {
        return this.$$delegate_64.getLokiBizParam(effect);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public List<String> getLoraMultiPortraitEffectBlockList() {
        return this.$$delegate_5.getLoraMultiPortraitEffectBlockList();
    }

    @Override // X.C0JX0
    public String getMediaCover(MediaModel mediaModel) {
        return this.$$delegate_50.getMediaCover(mediaModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public List<MediaModel> getMediaLoaderImages(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_19.getMediaLoaderImages(context, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public String getMediaPropList(String str) {
        return this.$$delegate_67.getMediaPropList(str);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public String getMemoryVersion(Integer num) {
        return this.$$delegate_69.getMemoryVersion(num);
    }

    @Override // X.InterfaceC497700JWz
    public HashMap<String, String> getMissionParams(Intent intent) {
        return this.$$delegate_54.getMissionParams(intent);
    }

    @Override // X.InterfaceC497700JWz
    public HashMap<String, String> getMissionParams(Bundle bundle) {
        return this.$$delegate_54.getMissionParams(bundle);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public Map<String, String> getMobParams(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return this.$$delegate_97.getMobParams(schema);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getModelList(IAIGCLoraService.Business business, Continuation<? super Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation) {
        return this.$$delegate_91.getModelList(business, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public InterfaceC1404360mXX getMomentComponentService() {
        return this.$$delegate_29.getMomentComponentService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String getMomentFilterPanel() {
        return this.$$delegate_5.getMomentFilterPanel();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public IMomentPublishStateService getMomentPublishStateService() {
        return this.$$delegate_29.getMomentPublishStateService();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public String getMomentStoryDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return this.$$delegate_29.getMomentStoryDisplayName(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object getMultiPortraitTask(IAIGCLoraService.Business business, String str, String str2, String str3, Continuation<? super IAIGCLoraService.MultiPortraitTaskDetail> continuation) {
        return this.$$delegate_91.getMultiPortraitTask(business, str, str2, str3, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public Music getMusic(String str) {
        return this.$$delegate_11.getMusic(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVLocalMediaService
    public List<MediaModel> getMusicList(Context context, int i, int i2, C0RYG c0ryg, String queryScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        return this.$$delegate_45.getMusicList(context, i, i2, c0ryg, queryScene);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getMvChoosePhotoActivityClass() {
        return this.$$delegate_26.getMvChoosePhotoActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getMvDetailActivityClass() {
        return this.$$delegate_26.getMvDetailActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public String getNLEModel() {
        return this.$$delegate_7.getNLEModel();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public IMomentDraftService getNewMomentDraftService() {
        return this.$$delegate_29.getNewMomentDraftService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public int getNewMultiTextureId(boolean z) {
        return this.$$delegate_36.getNewMultiTextureId(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Observable<CanvasNewStyleConfig> getNewStyleEffectPath(Context context, CanvasNewStyleInputParam input, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return this.$$delegate_36.getNewStyleEffectPath(context, input, i);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getNoClickPublishProgress(String str) {
        return this.$$delegate_27.getNoClickPublishProgress(str);
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public INowAbService getNowAbService() {
        return this.$$delegate_29.getNowAbService();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public INowCameraMobService getNowCameraMobService() {
        return this.$$delegate_29.getNowCameraMobService();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public INowCameraComponentService getNowComponentService() {
        return this.$$delegate_29.getNowComponentService();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public INowPerformanceService getNowPerformanceService() {
        return this.$$delegate_29.getNowPerformanceService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void getOfflineTemplateIds(int i) {
        this.$$delegate_7.getOfflineTemplateIds(i);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IOldSchemaCheckService getOldSchemaCheckService() {
        return this.$$delegate_31.getOldSchemaCheckService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public double getOriginalImageSizeToMB(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_55.getOriginalImageSizeToMB(path);
    }

    @Override // X.InterfaceC497690JWy
    public void getOriginalStandardActivity(AppCompatActivity appCompatActivity, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.$$delegate_82.getOriginalStandardActivity(appCompatActivity, link);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<PublishCallback> getOtherPublishCallback(PublishModel publishModel) {
        return this.$$delegate_27.getOtherPublishCallback(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public String getPastMemoryPromoteUrl() {
        return this.$$delegate_69.getPastMemoryPromoteUrl();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public List<String> getPreloadImageList(List<String> multiImageUrlList, String effectId, String taskId) {
        Intrinsics.checkNotNullParameter(multiImageUrlList, "multiImageUrlList");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.$$delegate_63.getPreloadImageList(multiImageUrlList, effectId, taskId);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public String getPreloadedPortraitImagePath(String str) {
        return this.$$delegate_64.getPreloadedPortraitImagePath(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public C0TDA getPrivacySettingUtilProxy() {
        return this.$$delegate_37.getPrivacySettingUtilProxy();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public C1DBC getPrivacySettingsKevaProxy() {
        return this.$$delegate_37.getPrivacySettingsKevaProxy();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getProductFromSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.getProductFromSourceInfo(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getPublishDialogProgressBg() {
        return this.$$delegate_27.getPublishDialogProgressBg();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public C748030TFu getPublishKevaProxy() {
        return this.$$delegate_37.getPublishKevaProxy();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public IPublishMaterialsCacheMockTool getPublishMaterialsCacheMockTool() {
        return this.$$delegate_27.getPublishMaterialsCacheMockTool();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public PublishModel getPublishModel(String str) {
        return this.$$delegate_27.getPublishModel(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean getPublishParallelAB() {
        return this.$$delegate_27.getPublishParallelAB();
    }

    @Override // com.ss.android.ugc.aweme.services.external.miniapp.IExternalMiniAppService
    public MiniAppVideoPublishResult getPublishResult(EndResult result, PublishModel model) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        return this.$$delegate_81.getPublishResult(result, model);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int getPublishTaskSize() {
        return this.$$delegate_27.getPublishTaskSize();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<InputFilter> getPublishTitleInputFilterList() {
        return this.$$delegate_27.getPublishTitleInputFilterList();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getPublishedDraftIdBy(String str) {
        return this.$$delegate_27.getPublishedDraftIdBy(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public List<String> getPublishingDraftKey() {
        return this.$$delegate_27.getPublishingDraftKey();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public InterfaceC417670GJe getPushManager() {
        return this.$$delegate_63.getPushManager();
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public IDraftQueryService getQueryService() {
        return this.$$delegate_4.getQueryService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String getQuickShootTabName() {
        return this.$$delegate_5.getQuickShootTabName();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public String getRandomStickerSchemaUrl() {
        return this.$$delegate_24.getRandomStickerSchemaUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getReadableDBPath() {
        return this.$$delegate_4.getReadableDBPath();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public Long getReadyResourceSize(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        return this.$$delegate_97.getReadyResourceSize(themeId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public LiveData<String> getReceivedRedPacketAction() {
        return this.$$delegate_13.getReceivedRedPacketAction();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public Map<String, String> getRecommendMobParams() {
        return this.$$delegate_19.getRecommendMobParams();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public Map<String, String> getRecommendMobParams(Aweme aweme, String str) {
        return this.$$delegate_19.getRecommendMobParams(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICameraLayoutService
    public int getRecordButtonBottomMargin() {
        return this.$$delegate_77.getRecordButtonBottomMargin();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public AVChallenge getRecordChallenge() {
        return this.$$delegate_39.getRecordChallenge();
    }

    @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
    public IToolExternalOpenMethod getRecordOpenMethod(WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        return this.$$delegate_41.getRecordOpenMethod(contextRef);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public Class<? extends CommonPageFragment> getRecordPageFragmentClass() {
        return this.$$delegate_49.getRecordPageFragmentClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void getRecoverDraftIfHave(Context context, IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback) {
        this.$$delegate_27.getRecoverDraftIfHave(context, onGetRecoverDraftCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public String getRegion(int i) {
        return this.$$delegate_19.getRegion(i);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public C0GIE getRetryController() {
        return this.$$delegate_63.getRetryController();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Integer getRunningPortraitResId(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_91.getRunningPortraitResId(context, i);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSDKShareClientKey(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.getSDKShareClientKey(baseShortVideoContext);
    }

    @Override // X.InterfaceC497690JWy
    public String getSDKVersion() {
        return this.$$delegate_82.getSDKVersion();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean getSaveLocalOptV2Ui() {
        return this.$$delegate_5.getSaveLocalOptV2Ui();
    }

    @Override // com.ss.android.ugc.aweme.services.external.draft.IDraftService
    public IDraftSaveService getSaveService() {
        return this.$$delegate_4.getSaveService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<List<ScanHistory>> getScanHistory() {
        return this.$$delegate_71.getScanHistory();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public Pair<Integer, Integer> getScreenSize() {
        return this.$$delegate_28.getScreenSize();
    }

    @Override // X.InterfaceC497690JWy
    public String getSessionKey() {
        return this.$$delegate_82.getSessionKey();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Dialog getShareCommentPublishDialog(Activity activity, Aweme aweme, Object obj) {
        return this.$$delegate_27.getShareCommentPublishDialog(activity, aweme, obj);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public void getShareIdFromSourceInfo(String str, String sourceInfo, String produceName) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(produceName, "produceName");
        this.$$delegate_89.getShareIdFromSourceInfo(str, sourceInfo, produceName);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public String getShootDir() {
        return this.$$delegate_28.getShootDir();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getShootWay() {
        return this.$$delegate_27.getShootWay();
    }

    @Override // X.InterfaceC497700JWz
    public boolean getShouldExcludeCustomStickerEntrance(CommerceModel commerceModel) {
        return this.$$delegate_54.getShouldExcludeCustomStickerEntrance(commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Integer getShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.getShowAnchorInSourceInfo(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public String getShowRecommendStickerScheme() {
        return this.$$delegate_24.getShowRecommendStickerScheme();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getSingleImageMaxBeatDuration() {
        return this.$$delegate_5.getSingleImageMaxBeatDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getSingleImageMinBeatDuration() {
        return this.$$delegate_5.getSingleImageMinBeatDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSourceInfo(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.getSourceInfo(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    @Deprecated(message = "不再维护,使用getVegaAnchorCacheInfo获取锚点信息")
    public Pair<String, String> getSourceInfoAnchorClientKeyInfo(String str, String str2) {
        return this.$$delegate_89.getSourceInfoAnchorClientKeyInfo(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public List<String> getSpecialPlusEffectList() {
        return this.$$delegate_23.getSpecialPlusEffectList();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public String getSpecialPlusOpenUrl() {
        return this.$$delegate_23.getSpecialPlusOpenUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public String getSpecialPlusTips() {
        return this.$$delegate_23.getSpecialPlusTips();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public long getStaticImageDuration() {
        return this.$$delegate_24.getStaticImageDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public String getStaticStickerId() {
        return this.$$delegate_24.getStaticStickerId();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public String getStaticStickerSchemaUrl() {
        return this.$$delegate_24.getStaticStickerSchemaUrl();
    }

    @Override // X.C0JX3
    public String getStatusTag(Context ctx, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.$$delegate_62.getStatusTag(ctx, num, z);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public Observable<List<String>> getStickerCategoryList() {
        return this.$$delegate_46.getStickerCategoryList();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public String getStickerFilePath(IStickerService.FaceSticker faceSticker) {
        return this.$$delegate_46.getStickerFilePath(faceSticker);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public String getStoryTTLDesc(int i) {
        return this.$$delegate_36.getStoryTTLDesc(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public List<Pair<Integer, String>> getStoryTTLList() {
        return this.$$delegate_36.getStoryTTLList();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public C0GIS getSubmitTaskManager() {
        return this.$$delegate_63.getSubmitTaskManager();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICameraLayoutService
    public ViewGroup.MarginLayoutParams getSurfaceSize(int i, int i2) {
        return this.$$delegate_77.getSurfaceSize(i, i2);
    }

    @Override // X.InterfaceC497690JWy
    public int getSyncTTCache() {
        return this.$$delegate_82.getSyncTTCache();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getSyncXiguaIncomeSetting() {
        return this.$$delegate_27.getSyncXiguaIncomeSetting();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public String getTcDowngradeErrorToast() {
        return this.$$delegate_39.getTcDowngradeErrorToast();
    }

    @Override // com.ss.android.ugc.aweme.services.template.IGenericTemplateService
    public String getTemplateTypeMobStr(int i, boolean z, Integer num) {
        return this.$$delegate_92.getTemplateTypeMobStr(i, z, num);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String getTextTabName() {
        return this.$$delegate_5.getTextTabName();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNAITrainer getToolsByteNNAITrainer() {
        return this.$$delegate_84.getToolsByteNNAITrainer();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNHolder getToolsByteNNHolder() {
        return this.$$delegate_84.getToolsByteNNHolder();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsByteNNVerifier getToolsByteNNVerifier(File modelFile) {
        Intrinsics.checkNotNullParameter(modelFile, "modelFile");
        return this.$$delegate_84.getToolsByteNNVerifier(modelFile);
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsECDowngradeStrategyDouyin getToolsECDowngradeStrategyDouyin() {
        return this.$$delegate_84.getToolsECDowngradeStrategyDouyin();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsFeedAudioMetricsDouyinHelper getToolsFeedAudioMetricsDouyinHelper(Function9<? super Aweme, ? super String, ? super Integer, ? super Integer, ? super Long, ? super Integer, ? super Integer, ? super Float, ? super String, Unit> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        return this.$$delegate_84.getToolsFeedAudioMetricsDouyinHelper(reporter);
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public IToolsSearchAsrCoreImpl getToolsSearchAsrCoreImpl(Function1<? super Integer, Unit> consumerOnSocketStateChange, Function2<? super String, ? super String, Unit> consumerOnRecognizing, Function0<Unit> consumerOnFinished, Function0<Unit> consumerOnFail, Function1<? super byte[], Unit> consumerOnProcess, Function0<String> providerGetToken, Function0<String> providerGetAppkey, Function0<String> providerGetExtra, Function0<IToolsSearchAsrCoreImpl.SearchAsrCoreParams> paramsProvider) {
        Intrinsics.checkNotNullParameter(consumerOnSocketStateChange, "consumerOnSocketStateChange");
        Intrinsics.checkNotNullParameter(consumerOnRecognizing, "consumerOnRecognizing");
        Intrinsics.checkNotNullParameter(consumerOnFinished, "consumerOnFinished");
        Intrinsics.checkNotNullParameter(consumerOnFail, "consumerOnFail");
        Intrinsics.checkNotNullParameter(consumerOnProcess, "consumerOnProcess");
        Intrinsics.checkNotNullParameter(providerGetToken, "providerGetToken");
        Intrinsics.checkNotNullParameter(providerGetAppkey, "providerGetAppkey");
        Intrinsics.checkNotNullParameter(providerGetExtra, "providerGetExtra");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        return this.$$delegate_84.getToolsSearchAsrCoreImpl(consumerOnSocketStateChange, consumerOnRecognizing, consumerOnFinished, consumerOnFail, consumerOnProcess, providerGetToken, providerGetAppkey, providerGetExtra, paramsProvider);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public List<TrackParamsCondition> getTrackConditions(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.$$delegate_31.getTrackConditions(eventName);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getTrimVideoMinDurationUs() {
        return this.$$delegate_5.getTrimVideoMinDurationUs();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
    public Typeface getTypefaceByFontName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.$$delegate_15.getTypefaceByFontName(name);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String getUploadDraftInfo() {
        return this.$$delegate_4.getUploadDraftInfo();
    }

    @Override // X.C0JX1
    public C731250SfY getUploadFrameResult(C0SHE c0she) {
        return this.$$delegate_60.getUploadFrameResult(c0she);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String getUploadRecoverPath() {
        return this.$$delegate_27.getUploadRecoverPath();
    }

    @Override // X.C0JX1
    public UploadSettingConfig getUploadSettingConfig() {
        return this.$$delegate_60.getUploadSettingConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int getUserPublishActiveness() {
        return this.$$delegate_5.getUserPublishActiveness();
    }

    @Override // X.InterfaceC497690JWy
    public String getUserTTToken() {
        return this.$$delegate_82.getUserTTToken();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public String getVENative() {
        return this.$$delegate_7.getVENative();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public String getVEPublicAPI() {
        return this.$$delegate_7.getVEPublicAPI();
    }

    @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
    public String getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_95.getValue(key);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public Pair<Integer, IVegaCacheManager.VegaAnchorInfo> getVegaAnchorCacheInfo(String str, String sourceInfo) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        return this.$$delegate_89.getVegaAnchorCacheInfo(str, sourceInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public Pair<Integer, List<String>> getVegaHashTagCacheInfo(String str, String sourceInfo) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        return this.$$delegate_89.getVegaHashTagCacheInfo(str, sourceInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public VideoBindMaterial getVideoBindMaterial() {
        return this.$$delegate_27.getVideoBindMaterial();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getVideoEditActivityClass() {
        return this.$$delegate_26.getVideoEditActivityClass();
    }

    @Override // X.C0JX5
    public Observable<C526200Kdb> getVideoFeatures(Long l, String str) {
        return this.$$delegate_96.getVideoFeatures(l, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public VideoFileInfo getVideoFileInfo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_19.getVideoFileInfo(path);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getVideoPublishActivityClass() {
        return this.$$delegate_26.getVideoPublishActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public HashMap<String, String> getVideoPublishExtraParams(Object obj) {
        return this.$$delegate_27.getVideoPublishExtraParams(obj);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService
    public void getVideoPublishModelByPreview(Activity context, Bundle editConfigParams, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        this.$$delegate_48.getVideoPublishModelByPreview(context, editConfigParams, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService
    public void getVideoPublishModelBySilent(Activity context, Bundle editConfigParams, Function1<Object, Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfigParams, "editConfigParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.$$delegate_48.getVideoPublishModelBySilent(context, editConfigParams, callBack);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getVideoPublishPreviewActivityClass() {
        return this.$$delegate_26.getVideoPublishPreviewActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getVideoRecordActivityClass() {
        return this.$$delegate_26.getVideoRecordActivityClass();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IActivityNameService
    public Class<? extends Activity> getVideoRecordPermissionActivityClass() {
        return this.$$delegate_26.getVideoRecordPermissionActivityClass();
    }

    @Override // X.InterfaceC497690JWy
    public boolean getVideoSyncOpenSyncCache() {
        return this.$$delegate_82.getVideoSyncOpenSyncCache();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IFestivalService
    public String getWaterPicDir() {
        return this.$$delegate_44.getWaterPicDir();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public Pair<String, String> getWenYueXinFontType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_28.getWenYueXinFontType(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public PublishCallback getXBizFragmentPublishMonitor() {
        return this.$$delegate_4.getXBizFragmentPublishMonitor();
    }

    @Override // X.InterfaceC497690JWy
    public String getXTTToken() {
        return this.$$delegate_82.getXTTToken();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void goToAICreationLoraUploadResultActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_64.goToAICreationLoraUploadResultActivity(context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void goToAICreationQueueActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_63.goToAICreationQueueActivity(context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void gotoAILoraUgcCustomKeywordsPage(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_63.gotoAILoraUgcCustomKeywordsPage(context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public void gotoMusicShare(FragmentActivity context, Bundle bundle, String musicId, boolean z, IPageToFinish listener, Function1<? super VideoComposer, Unit> dealVideoComposer, Function1<? super Creation, Unit> dealVideoComposer2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dealVideoComposer, "dealVideoComposer");
        Intrinsics.checkNotNullParameter(dealVideoComposer2, "dealVideoComposer2");
        this.$$delegate_2.gotoMusicShare(context, bundle, musicId, z, listener, dealVideoComposer, dealVideoComposer2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public void gotoNextPage(FragmentActivity context, boolean z, Bundle bundle, List<String> paths, boolean z2, IPageToFinish listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_2.gotoNextPage(context, z, bundle, paths, z2, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPhotoNextService
    public void gotoNextPage(FragmentActivity context, boolean z, Bundle bundle, List<String> paths, boolean z2, boolean z3, boolean z4, IPageToFinish listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_2.gotoNextPage(context, z, bundle, paths, z2, z3, z4, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IGrootService
    public JSONObject handle(JSONObject params, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_57.handle(params, context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void handleDeleteActionCallBack(String awemeId, int i, String scene) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_13.handleDeleteActionCallBack(awemeId, i, scene);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void handlePrivacyActionCallBack(String awemeId, int i, String scene) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_13.handlePrivacyActionCallBack(awemeId, i, scene);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void handleQRCode(FragmentActivity activity, Object result, boolean z, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.$$delegate_71.handleQRCode(activity, result, z, enterFrom, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public boolean hasEnterToday() {
        return this.$$delegate_69.hasEnterToday();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean hasPublishFinish(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        return this.$$delegate_63.hasPublishFinish(draft);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void hideStickerView() {
        this.$$delegate_46.hideStickerView();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public void hideTopOnLineMemory(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.$$delegate_69.hideTopOnLineMemory(version);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void hideUploadRecoverWindow(String str) {
        this.$$delegate_27.hideUploadRecoverWindow(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public boolean imageAlbumNoteEditUsePixelTemplate() {
        return this.$$delegate_83.imageAlbumNoteEditUsePixelTemplate();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public double imageAlbumStoryAutoPlayInterval() {
        return this.$$delegate_5.imageAlbumStoryAutoPlayInterval();
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel imageFilterConvert2CommerceData(CommerceModel commerceModel, List<ImageEditBean> list) {
        return this.$$delegate_54.imageFilterConvert2CommerceData(commerceModel, list);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel imageTemplateConvert2CommerceData(CommerceModel commerceModel, String str) {
        return this.$$delegate_54.imageTemplateConvert2CommerceData(commerceModel, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean imagesMvpSupportPublish() {
        return this.$$delegate_5.imagesMvpSupportPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public BaseShortVideoContext importMediaToCreationData(Activity activity, ObjectContainer objectContainer, String creationId, List<Pair<String, Integer>> medias, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(medias, "medias");
        return this.$$delegate_27.importMediaToCreationData(activity, objectContainer, creationId, medias, z);
    }

    @Override // X.C0JX0
    public boolean inMainShootWay() {
        return this.$$delegate_50.inMainShootWay();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void infiniCompile(Serializable creationData, Function1<? super String, Unit> compileCallBack) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(compileCallBack, "compileCallBack");
        this.$$delegate_36.infiniCompile(creationData, compileCallBack);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel infiniFilterConvert2CommerceData(CommerceModel commerceModel, List<Pair<String, String>> list) {
        return this.$$delegate_54.infiniFilterConvert2CommerceData(commerceModel, list);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void infiniQuickPublish(FragmentActivity fragmentActivity, Intent intent, IAVPublishService.QuickPublishFrom quickPublishFrom, String str) {
        this.$$delegate_27.infiniQuickPublish(fragmentActivity, intent, quickPublishFrom, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVInfoService infoService() {
        return this.$$delegate_0.infoService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public int init(String[] videoPaths, int[] trimIn, int[] trimOut, String[] strArr, float[] speeds) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        Intrinsics.checkNotNullParameter(trimIn, "trimIn");
        Intrinsics.checkNotNullParameter(trimOut, "trimOut");
        Intrinsics.checkNotNullParameter(speeds, "speeds");
        return this.$$delegate_38.init(videoPaths, trimIn, trimOut, strArr, speeds);
    }

    @Override // X.C0JX1
    public void init() {
        this.$$delegate_60.init();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public void init(int i, Object obj) {
        this.$$delegate_17.init(i, obj);
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void initAREffect() {
        this.$$delegate_84.initAREffect();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public Object initAlbumSdk(Continuation<? super Unit> continuation) {
        return this.$$delegate_58.initAlbumSdk(continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void initCheckPointService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_27.initCheckPointService(context);
    }

    @Override // X.C0JX2
    public void initConnection() {
        this.$$delegate_61.initConnection();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void initLiveModuleIfNeeded(AppCompatActivity p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.$$delegate_46.initLiveModuleIfNeeded(p0, p1);
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void initOneKeySDK() {
        this.$$delegate_22.initOneKeySDK();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public LegoTask initTask(int i) {
        return this.$$delegate_17.initTask(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public Runnable initTask(int i, Object obj) {
        return this.$$delegate_17.initTask(i, obj);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public void initVesdk(Context context, String workSpace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.$$delegate_38.initVesdk(context, workSpace);
    }

    @Override // com.ss.android.ugc.aweme.services.external.watermark.IAvWaterMarkService
    public void initWaterMark() {
        this.$$delegate_40.initWaterMark();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean interceptMainActivityFinishByVideoRecordFragment() {
        return this.$$delegate_49.interceptMainActivityFinishByVideoRecordFragment();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public boolean isAICreationAnchor(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.$$delegate_64.isAICreationAnchor(aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAICreationLoraUgcEnable() {
        return this.$$delegate_5.isAICreationLoraUgcEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAICreationProfileModelDowngrade() {
        return this.$$delegate_5.isAICreationProfileModelDowngrade();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public boolean isAICreationProp(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return this.$$delegate_64.isAICreationProp(sticker);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public boolean isAICreationProp(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.isAICreationProp(effect);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAIGCSupportLivePhoto() {
        return this.$$delegate_5.isAIGCSupportLivePhoto();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAILoraHistoryRecordListDowngrade() {
        return this.$$delegate_5.isAILoraHistoryRecordListDowngrade();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAnchorListSupportRealTimeUpdate() {
        return this.$$delegate_5.isAnchorListSupportRealTimeUpdate();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAnchorPanelForceShowExtraAnchor(AVPublishContentType aVPublishContentType) {
        return this.$$delegate_5.isAnchorPanelForceShowExtraAnchor(aVPublishContentType);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAnchorsPermissionCheckOpen() {
        return this.$$delegate_5.isAnchorsPermissionCheckOpen();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isAnchorsStandardizationUIOptOpen(AVPublishContentType aVPublishContentType) {
        return this.$$delegate_5.isAnchorsStandardizationUIOptOpen(aVPublishContentType);
    }

    @Override // X.InterfaceC497690JWy
    public boolean isBindToutiao() {
        return this.$$delegate_82.isBindToutiao();
    }

    @Override // X.InterfaceC497690JWy
    public boolean isChildrenMode() {
        return this.$$delegate_82.isChildrenMode();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public boolean isCommentListPageFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.$$delegate_51.isCommentListPageFragment(fragment);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public boolean isCommentListPageFragmentShowing(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.$$delegate_51.isCommentListPageFragmentShowing(fragment);
    }

    @Override // X.InterfaceC497700JWz
    public boolean isCommerceUser() {
        return this.$$delegate_54.isCommerceUser();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean isDataFriendsDailyPermissionIllegal(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_37.isDataFriendsDailyPermissionIllegal(baseShortVideoContext);
    }

    @Override // X.C0JX0
    public boolean isDeviceSupportLivePhoto(Boolean bool) {
        return this.$$delegate_50.isDeviceSupportLivePhoto(bool);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public boolean isDraftTransQRCode(Activity context, String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        return this.$$delegate_4.isDraftTransQRCode(context, content);
    }

    @Override // X.InterfaceC497690JWy
    public boolean isEActivityUser() {
        return this.$$delegate_82.isEActivityUser();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isEnableNLE() {
        return this.$$delegate_5.isEnableNLE();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isEnableOptiFacing() {
        return this.$$delegate_5.isEnableOptiFacing();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public boolean isExperimentOn() {
        return this.$$delegate_58.isExperimentOn();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public boolean isFamiliarRedEnvelopShowing() {
        return this.$$delegate_12.isFamiliarRedEnvelopShowing();
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public boolean isFileReady(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_56.isFileReady(key);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isFixAnchorMobParams() {
        return this.$$delegate_5.isFixAnchorMobParams();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isFixShareVideoUrl() {
        return this.$$delegate_5.isFixShareVideoUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isFixVideoDuetEntrance() {
        return this.$$delegate_5.isFixVideoDuetEntrance();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isFontScaleMode() {
        return this.$$delegate_5.isFontScaleMode();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public boolean isForDuet(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return this.$$delegate_39.isForDuet(shootWay);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public boolean isFromCommerceChallengeWithNationalTask() {
        return this.$$delegate_39.isFromCommerceChallengeWithNationalTask();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean isHasLandedToFamiliarAfterPublish() {
        return this.$$delegate_36.isHasLandedToFamiliarAfterPublish();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isHideDraftOnAutoRetry(String str) {
        return this.$$delegate_27.isHideDraftOnAutoRetry(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isHtsStrengthenShootSameEntrance() {
        return this.$$delegate_5.isHtsStrengthenShootSameEntrance();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean isImagesPublishFragment(Fragment fragment) {
        return this.$$delegate_37.isImagesPublishFragment(fragment);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService
    public boolean isLinkMicFloatWindowShowing() {
        return this.$$delegate_75.isLinkMicFloatWindowShowing();
    }

    @Override // com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService
    public Task<Boolean> isLiveEnable() {
        return this.$$delegate_21.isLiveEnable();
    }

    @Override // X.C0JX0
    public boolean isLivePhoto(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_50.isLivePhoto(path);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isLocationPermissionGranted() {
        return this.$$delegate_27.isLocationPermissionGranted();
    }

    @Override // X.InterfaceC497690JWy
    @Deprecated(message = "工具线内部收敛到CreativeLoginDSL")
    public boolean isLogin() {
        return this.$$delegate_82.isLogin();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean isMateEnable() {
        return this.$$delegate_36.isMateEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean isMateObdRunningOrToShow() {
        return this.$$delegate_36.isMateObdRunningOrToShow();
    }

    @Override // X.C0JX0
    public boolean isMotionPhoto(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_50.isMotionPhoto(path);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public boolean isNeedShowSpecialPlusDirect() {
        return this.$$delegate_23.isNeedShowSpecialPlusDirect();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public boolean isNeedShowSpecialPlusDirectV2() {
        return this.$$delegate_24.isNeedShowSpecialPlusDirectV2();
    }

    @Override // X.InterfaceC497690JWy
    public boolean isNewUser() {
        return this.$$delegate_82.isNewUser();
    }

    @Override // X.InterfaceC497700JWz
    public boolean isNotCommerceMusic(Music music) {
        return this.$$delegate_54.isNotCommerceMusic(music);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isNotesUseImageStyle() {
        return this.$$delegate_5.isNotesUseImageStyle();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean isObdRunningInFamiliarTab() {
        return this.$$delegate_36.isObdRunningInFamiliarTab();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean isOnlySaveToDouyin() {
        return this.$$delegate_37.isOnlySaveToDouyin();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isOptimizePropFrameParallelOneEnabled() {
        return this.$$delegate_5.isOptimizePropFrameParallelOneEnabled();
    }

    @Override // X.InterfaceC497690JWy
    public boolean isOverSeaUser() {
        return this.$$delegate_82.isOverSeaUser();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPlanBAllowAutoRetry(String str, boolean z) {
        return this.$$delegate_27.isPlanBAllowAutoRetry(str, z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPoiOrderRate(PublishModel publishModel) {
        return this.$$delegate_27.isPoiOrderRate(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean isPrePublishDraft(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        return this.$$delegate_63.isPrePublishDraft(draft);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishActivity(Activity activity) {
        return this.$$delegate_27.isPublishActivity(activity);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isPublishAnchorsPolymerizeV1Open(AVPublishContentType aVPublishContentType) {
        return this.$$delegate_5.isPublishAnchorsPolymerizeV1Open(aVPublishContentType);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishImageEditMode(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.isPublishImageEditMode(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public boolean isPublishInCommentPanel(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return this.$$delegate_51.isPublishInCommentPanel(publishModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public boolean isPublishInCommentPanel(Object args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.$$delegate_51.isPublishInCommentPanel(args);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishPreview(String str) {
        return this.$$delegate_27.isPublishPreview(str);
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService
    public boolean isPublishVideoExperOpen() {
        return this.$$delegate_85.isPublishVideoExperOpen();
    }

    @Override // com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService
    public boolean isPublishVideoExperOpenAll() {
        return this.$$delegate_85.isPublishVideoExperOpenAll();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishable() {
        return this.$$delegate_27.isPublishable();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishing() {
        return this.$$delegate_27.isPublishing();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishing(String str, Boolean bool) {
        return this.$$delegate_27.isPublishing(str, bool);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean isPublishingShowToast(Context context) {
        return this.$$delegate_27.isPublishingShowToast(context);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isRecordActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.$$delegate_49.isRecordActivity(activity);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isRecordLiveOptEnable() {
        return this.$$delegate_5.isRecordLiveOptEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isRecordMicrophoneOptEnable() {
        return this.$$delegate_5.isRecordMicrophoneOptEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isRecordNotLoginEnabled(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return this.$$delegate_5.isRecordNotLoginEnabled(shootWay);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isRecordTemplateVideoPreviewEnable() {
        return this.$$delegate_5.isRecordTemplateVideoPreviewEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public boolean isRecording() {
        return this.$$delegate_51.isRecording();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean isSaveToLocalAndDouyin() {
        return this.$$delegate_37.isSaveToLocalAndDouyin();
    }

    @Override // X.InterfaceC497690JWy
    public boolean isSecret() {
        return this.$$delegate_82.isSecret();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public boolean isShowStickerView() {
        return this.$$delegate_46.isShowStickerView();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isSlideSlipEnabled() {
        return this.$$delegate_5.isSlideSlipEnabled();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public boolean isSpecialPlusTipsShowed() {
        return this.$$delegate_23.isSpecialPlusTipsShowed();
    }

    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    public boolean isSuperEntranceResReady() {
        return this.$$delegate_25.isSuperEntranceResReady();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isSupportAIGCUnify() {
        return this.$$delegate_5.isSupportAIGCUnify();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isSupportLoraManagerEntranceOpt() {
        return this.$$delegate_5.isSupportLoraManagerEntranceOpt();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isSupportMultiLoraPortraitManager() {
        return this.$$delegate_5.isSupportMultiLoraPortraitManager();
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public boolean isSupportSmartVideo() {
        return this.$$delegate_22.isSupportSmartVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isTarotSupportFileProvider() {
        return this.$$delegate_5.isTarotSupportFileProvider();
    }

    @Override // X.InterfaceC497690JWy
    public boolean isTeenModeOn() {
        return this.$$delegate_82.isTeenModeOn();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public boolean isTopOnLineMemoryHidden(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return this.$$delegate_69.isTopOnLineMemoryHidden(version);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public boolean isUploadPermissionGranted() {
        return this.$$delegate_58.isUploadPermissionGranted();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentAdded() {
        return this.$$delegate_49.isVideoRecordFragmentAdded();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentInStack() {
        return this.$$delegate_49.isVideoRecordFragmentInStack();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean isVideoRecordFragmentVisible() {
        return this.$$delegate_49.isVideoRecordFragmentVisible();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isVolumeAndSwitchLinkage() {
        return this.$$delegate_5.isVolumeAndSwitchLinkage();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public boolean isWeakNetConnectionType() {
        return this.$$delegate_13.isWeakNetConnectionType();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean isZoomView() {
        return this.$$delegate_5.isZoomView();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public Object joinMultiPortraitTask(IAIGCLoraService.Business business, String str, String str2, List<IAIGCLoraService.MultiPortraitModelInfo> list, String str3, String str4, String str5, Continuation<? super IAIGCLoraService.MultiPortraitTaskInfo> continuation) {
        return this.$$delegate_91.joinMultiPortraitTask(business, str, str2, list, str3, str4, str5, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public void jumpToImageEditingPage(Activity activity, String imageResourcesStr, String enterFrom, String shootWay, String str, String str2, String str3, com.ss.android.ugc.aweme.services.social.composer.slabs.User user, List<? extends AVChallenge> list, boolean z, boolean z2, String str4, int i, String str5, boolean z3, String str6, String str7) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageResourcesStr, "imageResourcesStr");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.$$delegate_28.jumpToImageEditingPage(activity, imageResourcesStr, enterFrom, shootWay, str, str2, str3, user, list, z, z2, str4, i, str5, z3, str6, str7);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public ICreativeLancetService lancetService() {
        return this.$$delegate_19.lancetService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean landingProfileAfterCollecting() {
        return this.$$delegate_5.landingProfileAfterCollecting();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchAlbum(int i) {
        this.$$delegate_7.launchAlbum(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchFirstDraft() {
        this.$$delegate_7.launchFirstDraft();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchImage() {
        this.$$delegate_7.launchImage();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchImage(int i) {
        this.$$delegate_7.launchImage(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchInfini() {
        this.$$delegate_7.launchInfini();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchInfini(ArrayList<String> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        this.$$delegate_7.launchInfini(paths);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesLaunchService launchService() {
        return this.$$delegate_69.launchService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void launchStoryRecordActivity(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.$$delegate_36.launchStoryRecordActivity(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void launchStoryRecordActivityNew(Context context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.$$delegate_36.launchStoryRecordActivityNew(context, intent, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public void launchToAlbum(Activity activity, String id, boolean z, PixelPlasticContextModel contextModel, HashMap<String, Object> map, boolean z2, int i, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        this.$$delegate_83.launchToAlbum(activity, id, z, contextModel, map, z2, i, map2, map3);
    }

    @Override // com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService
    public boolean launchToAlbum(Activity activity, Object model, boolean z, PixelPlasticContextModel contextModel, HashMap<String, Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        return this.$$delegate_83.launchToAlbum(activity, model, z, contextModel, map, map2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICaoService
    public void launchVideo() {
        this.$$delegate_7.launchVideo();
    }

    @Override // X.InterfaceC497700JWz
    public InterfaceC1346980l2z legacyCommerceService() {
        return this.$$delegate_54.legacyCommerceService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public ILegacyEffectSDKService legacyEffectSDKService() {
        return this.$$delegate_39.legacyEffectSDKService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public ILegacyMainService legacyMainService() {
        return this.$$delegate_39.legacyMainService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public ILegacyPublishService legacyPublishService() {
        return this.$$delegate_39.legacyPublishService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public ILegacyRouterService legacyRouterService() {
        return this.$$delegate_39.legacyRouterService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVLoaderService libraryLoaderService() {
        return this.$$delegate_0.libraryLoaderService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void loadAwemeDraftThumbCover(AwemeDraft draft, IEffectService.OnVideoCoverCallback callback) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_4.loadAwemeDraftThumbCover(draft, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void loadImg(Flower flower, String assetId) {
        Intrinsics.checkNotNullParameter(flower, "flower");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.$$delegate_58.loadImg(flower, assetId);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public Job loadLoraMultiPortraitDataList(String scene, C0GFA callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.$$delegate_64.loadLoraMultiPortraitDataList(scene, callback);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public Job loadLoraPortraitData(String scene, LoraPortraitCallback callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.$$delegate_64.loadLoraPortraitData(scene, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Triple<Integer, Integer, Pair<List<User>, List<User>>> loadPrivacySettingFromKeva() {
        return this.$$delegate_27.loadPrivacySettingFromKeva();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void loadPrivacySettingFromKeva(BaseShortVideoContext baseShortVideoContext) {
        this.$$delegate_27.loadPrivacySettingFromKeva(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public ILocalMemoryHelper localMemoryHelper() {
        return this.$$delegate_69.localMemoryHelper();
    }

    @Override // X.InterfaceC497690JWy
    @Deprecated(message = "工具线内部收敛到CreativeLoginDSL")
    public void login(Context activity, String enterFrom, String enterMethod, Bundle bundle, InterfaceC497820JXl interfaceC497820JXl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.$$delegate_82.login(activity, enterFrom, enterMethod, bundle, interfaceC497820JXl);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInitTaskService
    public LegoTask mainCleanEffectsTask() {
        return this.$$delegate_17.mainCleanEffectsTask();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void markFromClick() {
        this.$$delegate_27.markFromClick();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void markRecreate(boolean z) {
        this.$$delegate_33.markRecreate(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean mergeImageAlbumData(BaseShortVideoContext from, BaseShortVideoContext to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        return this.$$delegate_36.mergeImageAlbumData(from, to);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel microAppModelConvert2CommerceData(String str) {
        return this.$$delegate_54.microAppModelConvert2CommerceData(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String mixCaption(String str, String str2) {
        return this.$$delegate_27.mixCaption(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void mobActivityPrivateDialog(HashMap<String, String> map, String str) {
        this.$$delegate_27.mobActivityPrivateDialog(map, str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void mobDeleteTask(int i, int i2, List<Integer> aigcTypeList, List<String> propList) {
        Intrinsics.checkNotNullParameter(aigcTypeList, "aigcTypeList");
        Intrinsics.checkNotNullParameter(propList, "propList");
        this.$$delegate_63.mobDeleteTask(i, i2, aigcTypeList, propList);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void mobEvent(DuetMobEventConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_33.mobEvent(config);
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public IShareStoryMobService mobLogService() {
        return this.$$delegate_32.mobLogService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public void mobOnCloseFriendsEntryClicked(CloseFriendsMobParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.$$delegate_28.mobOnCloseFriendsEntryClicked(params);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void mobPitayaRedPacketJsbEvent(boolean z, int i, String scene, Integer num) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_13.mobPitayaRedPacketJsbEvent(z, i, scene, num);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesMobService mobService() {
        return this.$$delegate_69.mobService();
    }

    @Override // X.C0JX5
    public void monitorFetchVideoFeatures(String str, String scene, boolean z, long j, int i, String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_96.monitorFetchVideoFeatures(str, scene, z, j, i, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void monitorStartRecord() {
        this.$$delegate_49.monitorStartRecord();
    }

    @Override // X.C0JX5
    public void monitorUseVideoFeatures(String str, String scene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_96.monitorUseVideoFeatures(str, scene, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int musicDetailMatchType() {
        return this.$$delegate_5.musicDetailMatchType();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public String musicPanelNoMicPermissionTips() {
        return this.$$delegate_27.musicPanelNoMicPermissionTips();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IMvThemeService mvThemeService() {
        return this.$$delegate_0.mvThemeService();
    }

    @Override // X.InterfaceC497690JWy
    public boolean needBindPhone() {
        return this.$$delegate_82.needBindPhone();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean needBtnTextToRedWhenSelect(int i) {
        return this.$$delegate_36.needBtnTextToRedWhenSelect(i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean needCloseFriendDialogSearch() {
        return this.$$delegate_36.needCloseFriendDialogSearch();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.ILandingRecordService
    public boolean needLegoExecutionDegrade() {
        return this.$$delegate_68.needLegoExecutionDegrade();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void needRestoreCheckPoint(Function2<? super Boolean, ? super Boolean, Void> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_27.needRestoreCheckPoint(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean needRestoreCheckPoint() {
        return this.$$delegate_27.needRestoreCheckPoint();
    }

    @Override // X.C0JX0
    public boolean needSkipOppoIsDeviceSupportLivePhoto() {
        return this.$$delegate_50.needSkipOppoIsDeviceSupportLivePhoto();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean nextPublishTaskExist() {
        return this.$$delegate_27.nextPublishTaskExist();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int nextPublishTaskSize() {
        return this.$$delegate_27.nextPublishTaskSize();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean noticeEnterEditPage(Context context, String aigcType, Uri noticeScheme, C0GNG c0gng) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(noticeScheme, "noticeScheme");
        return this.$$delegate_63.noticeEnterEditPage(context, aigcType, noticeScheme, c0gng);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void notifyAndClear(ResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.$$delegate_76.notifyAndClear(data);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void notifyRouteOutIdToXS() {
        this.$$delegate_19.notifyRouteOutIdToXS();
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public String observeAnchorLoad(LifecycleOwner owner, String sourceInfo, String str, ISicilyCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.$$delegate_87.observeAnchorLoad(owner, sourceInfo, str, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public IEffectCacheManager.EffectInfo observeEffectLoad(LifecycleOwner owner, String id, IEffectCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.$$delegate_86.observeEffectLoad(owner, id, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public IVegaCacheManager.VegaAnchorInfo observeVegaAnchorLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.$$delegate_89.observeVegaAnchorLoad(str, owner, sourceInfo, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public List<String> observeVegaHashTagLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyVegaHashTagNotifier lazyVegaHashTahNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyVegaHashTahNotifier, "lazyVegaHashTahNotifier");
        return this.$$delegate_89.observeVegaHashTagLoad(str, owner, sourceInfo, lazyVegaHashTahNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onActivityFinish() {
        return this.$$delegate_49.onActivityFinish();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void onActivityResult(int i, int i2, Intent intent) {
        this.$$delegate_49.onActivityResult(i, i2, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onBackPress() {
        return this.$$delegate_49.onBackPress();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.$$delegate_49.onConfigurationChanged(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void onEnterSocialTextMode(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.$$delegate_36.onEnterSocialTextMode(diContainer);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void onExitSocialTextMode(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.$$delegate_36.onExitSocialTextMode(diContainer);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.$$delegate_49.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.$$delegate_49.onKeyLongPress(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.$$delegate_49.onKeyUp(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.$$delegate_49.onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.services.IRecordWatchService
    public void onPreloadClass() {
        this.$$delegate_10.onPreloadClass();
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void onRecordActivityOpen() {
        this.$$delegate_22.onRecordActivityOpen();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        return this.$$delegate_49.onRequestPermissionsResult(i, permissions, grantResults);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void openAICreationEditPageForDebug(Context context, Effect effect, String resourcePath, String creationId, String enterMethod, String shootWay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.$$delegate_64.openAICreationEditPageForDebug(context, effect, resourcePath, creationId, enterMethod, shootWay);
    }

    @Override // X.InterfaceC497700JWz
    public boolean openAdOpenUrl(Context context, String str, boolean z) {
        return this.$$delegate_54.openAdOpenUrl(context, str, z);
    }

    @Override // X.InterfaceC497700JWz
    public boolean openAdWebUrl(Context context, String str, String str2) {
        return this.$$delegate_54.openAdWebUrl(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IStoryMaskCameraService
    public void openCamera(Activity activity, StoryMaskCameraBizData storyMaskCameraBizData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(storyMaskCameraBizData, "storyMaskCameraBizData");
        this.$$delegate_74.openCamera(activity, storyMaskCameraBizData);
    }

    @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IAvExternalJsBridgeService
    public void openCameraPositionDetail(Context context, String enterFrom, String fromEntrance, String shootPositionId, String groupId, String fromAuthorId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
        Intrinsics.checkNotNullParameter(shootPositionId, "shootPositionId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(fromAuthorId, "fromAuthorId");
        this.$$delegate_41.openCameraPositionDetail(context, enterFrom, fromEntrance, shootPositionId, groupId, fromAuthorId);
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void openDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_22.openDebug(context);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean openDraft(Context context, Long l, String draftId, List<String> list, String enterMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_63.openDraft(context, l, draftId, list, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void openPoiImageEditingActivity(Activity activity, PoiImageEditConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_65.openPoiImageEditingActivity(activity, config);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void openRingToneRecord(Context context, String outCreationId, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outCreationId, "outCreationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_36.openRingToneRecord(context, outCreationId, callback);
    }

    @Override // X.InterfaceC497690JWy
    public void openSyncToutiaoSwitch(AppCompatActivity appCompatActivity) {
        this.$$delegate_82.openSyncToutiaoSwitch(appCompatActivity);
    }

    @Override // X.InterfaceC497690JWy
    public void openSyncToutiaoSwitchNotToast(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_82.openSyncToutiaoSwitchNotToast(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean optCollectService() {
        return this.$$delegate_5.optCollectService();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean optPassAnchorId() {
        return this.$$delegate_27.optPassAnchorId();
    }

    @Override // X.InterfaceC497690JWy
    public void outOpenSyncToutiaoSwitchNotToast(Context context) {
        this.$$delegate_82.outOpenSyncToutiaoSwitchNotToast(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public String packFiles(String dir, List<? extends Pair<? extends File, String>> filePathEntries) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(filePathEntries, "filePathEntries");
        return this.$$delegate_4.packFiles(dir, filePathEntries);
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public Object parallelLoadTemplateResources(TemplateDataItem templateDataItem, long j, Continuation<? super String> continuation) {
        return this.$$delegate_72.parallelLoadTemplateResources(templateDataItem, j, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public boolean partialDownloadVideo(String url, String dir, String cachePath, long j, long j2, IDownloadCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.$$delegate_33.partialDownloadVideo(url, dir, cachePath, j, j2, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public void pastMemoryShowRecord(int i, int i2, long j, String str) {
        this.$$delegate_69.pastMemoryShowRecord(i, i2, j, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void pausePreloadEffects(String businessKey) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        this.$$delegate_11.pausePreloadEffects(businessKey);
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public IPhotoProcessService photoProcessService() {
        return this.$$delegate_43.photoProcessService();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void popTopNotice(AICreationNoticeBannerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.$$delegate_63.popTopNotice(info);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean popViewTakenOverByReShootGuide(Object obj) {
        return this.$$delegate_5.popViewTakenOverByReShootGuide(obj);
    }

    @Override // com.ss.android.ugc.aweme.services.effect.IEffectSdkService
    public void postBefViewMsg(View view, long j, long j2, long j3, String arg3) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        this.$$delegate_66.postBefViewMsg(view, j, j2, j3, arg3);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPlatformRecordEventService
    public void postOpenPlatformEvent(C683740Ql7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.$$delegate_3.postOpenPlatformEvent(event);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public void preCheckCameraPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_18.preCheckCameraPermission(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void preDownloadEffect(String str) {
        this.$$delegate_11.preDownloadEffect(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void preDownloadEffectUGC(String str, String str2) {
        this.$$delegate_11.preDownloadEffectUGC(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void preDownloadMomentsModel() {
        this.$$delegate_22.preDownloadMomentsModel();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void preDownloadMusic(Music music) {
        this.$$delegate_11.preDownloadMusic(music);
    }

    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    public void preDownloadSuperEntranceRes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_25.preDownloadSuperEntranceRes(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void preFetchBeauty() {
        this.$$delegate_11.preFetchBeauty();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public void preLoadConfig() {
        this.$$delegate_18.preLoadConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public Object preLoadTemplateResources(String str, long j, IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback, Continuation<? super Unit> continuation) {
        return this.$$delegate_72.preLoadTemplateResources(str, j, templateTaskCallback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVTypeFaceService
    public void prefetch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_15.prefetch(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void prefetchFont(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_36.prefetchFont(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void prefetchOriginTextBg() {
        this.$$delegate_36.prefetchOriginTextBg();
    }

    @Override // X.C0JX4
    public void preload(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.$$delegate_70.preload(schema);
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public void preloadAnchorInfo(String sourceInfo, String appName, String str) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.$$delegate_87.preloadAnchorInfo(sourceInfo, appName, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void preloadAvEnv() {
        this.$$delegate_67.preloadAvEnv();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void preloadComposedVideo(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.$$delegate_97.preloadComposedVideo(schema);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void preloadEffect(String str) {
        this.$$delegate_36.preloadEffect(str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public void preloadEffectInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.$$delegate_86.preloadEffectInfo(id);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public Object preloadLoraEffectCover(String str, Continuation<? super Unit> continuation) {
        return this.$$delegate_64.preloadLoraEffectCover(str, continuation);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public Object preloadLoraTaskData(String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, String str6, String str7, String str8, Continuation<? super Job> continuation) {
        return this.$$delegate_63.preloadLoraTaskData(str, str2, str3, str4, str5, list, list2, str6, str7, str8, continuation);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void preloadPortraitHistoryList() {
        this.$$delegate_64.preloadPortraitHistoryList();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void preloadProfilePortraitData(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.$$delegate_64.preloadProfilePortraitData(creationId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void preloadResources(Activity activity, String themeId, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.$$delegate_97.preloadResources(activity, themeId, schema);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void preloadSticker(int i, String businessKey, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        this.$$delegate_11.preloadSticker(i, businessKey, map);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public int prepare() {
        return this.$$delegate_38.prepare();
    }

    @Override // X.C0JX1
    public void prepareUpdateKey() {
        this.$$delegate_60.prepareUpdateKey();
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    @Deprecated(message = "不再维护，请使用新的调用方式：IComposerService.startEditor()")
    public void preview(Activity activity, VideoComposer videoComposer, Function1<? super Intent, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        this.$$delegate_30.preview(activity, videoComposer, function1, function12);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public IPrivacyConfig privacyConfig() {
        return this.$$delegate_18.privacyConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesPrivateService privateService() {
        return this.$$delegate_69.privateService();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean processChangeBanMusic(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.$$delegate_27.processChangeBanMusic(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public void processJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.$$delegate_56.processJSEvent(eventName, map);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean processPublish(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.$$delegate_27.processPublish(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVProcessService processService() {
        return this.$$delegate_0.processService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean profileEffectTemplateTab() {
        return this.$$delegate_5.profileEffectTemplateTab();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public IAVPerformance provideAVPerformance() {
        return this.$$delegate_16.provideAVPerformance();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public ICrashReportService provideCrashReportService() {
        return this.$$delegate_16.provideCrashReportService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public IAVMobService provideMobService() {
        return this.$$delegate_16.provideMobService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public IPerfStepMonitor providePerfStepMonitor() {
        return this.$$delegate_16.providePerfStepMonitor();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public IVideoQualityReportService provideVideoQualityReportService() {
        return this.$$delegate_16.provideVideoQualityReportService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void publishLogI(String str) {
        this.$$delegate_39.publishLogI(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public IAvPublishManagerModelService publishManagerModelService() {
        return this.$$delegate_34.publishManagerModelService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public IAvPublishModelService publishModelService() {
        return this.$$delegate_34.publishModelService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void publishMultiPortraitWithoutDraft(IAIGCLoraService.Business business, Context context, String schema, IAIGCLoraService.MultiPortraitMobParam mob) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.$$delegate_91.publishMultiPortraitWithoutDraft(business, context, schema, mob);
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.IShareStoryService
    public IPublishNetService publishNetService() {
        return this.$$delegate_32.publishNetService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void publishScanHistory(Activity activity, ScanHistory history, String str, Parcelable parcelable, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(history, "history");
        this.$$delegate_71.publishScanHistory(activity, history, str, parcelable, z);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesPublishService publishService() {
        return this.$$delegate_69.publishService();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public int publishedAwemeMaxReeditMinute() {
        return this.$$delegate_27.publishedAwemeMaxReeditMinute();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void putCloudAlbumSetting(boolean z) {
        this.$$delegate_58.putCloudAlbumSetting(z);
    }

    @Override // X.C0JX2
    public void queryAIGCTask(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_61.queryAIGCTask(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public AwemeDraft queryDraft(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.$$delegate_4.queryDraft(i, key);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public List<AwemeDraft> queryDraftList(boolean z) {
        return this.$$delegate_4.queryDraftList(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void queryDraftListAsync(boolean z, Function1<? super List<? extends AwemeDraft>, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.$$delegate_4.queryDraftListAsync(z, result);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public AwemeDraft queryFirstNormalDraft() {
        return this.$$delegate_4.queryFirstNormalDraft();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void queryFirstNormalDraftAsync(Function1<? super AwemeDraft, Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.$$delegate_4.queryFirstNormalDraftAsync(result);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public int queryMyDraftListCountForMob() {
        return this.$$delegate_4.queryMyDraftListCountForMob();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public int queryMyVisibleDraftCount() {
        return this.$$delegate_4.queryMyVisibleDraftCount();
    }

    @Override // X.C0JX1
    public RecommendCoverBean queryRecommendResult2(String str) {
        return this.$$delegate_60.queryRecommendResult2(str);
    }

    @Override // X.C0JX1
    public boolean queryRecommendTaskState(String str) {
        return this.$$delegate_60.queryRecommendTaskState(str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void queryTask(String querySource, int i, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        this.$$delegate_63.queryTask(querySource, i, c0gng, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void queryTask(String querySource, List<String> taskIdList, int i, boolean z, boolean z2, C0GNG c0gng, Function1<? super Map<String, AICreationTaskInfo>, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(taskIdList, "taskIdList");
        this.$$delegate_63.queryTask(querySource, taskIdList, i, z, z2, c0gng, function1, function0);
    }

    @Override // X.InterfaceC497690JWy
    public C0TIK queryUser(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.$$delegate_82.queryUser(uid, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public List<Integer> queryUserDraftCounts(boolean z) {
        return this.$$delegate_4.queryUserDraftCounts(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public int queryVisibleDraftCount(boolean z) {
        return this.$$delegate_4.queryVisibleDraftCount(z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickImageAlbumPublish(FragmentActivity activity, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        this.$$delegate_27.quickImageAlbumPublish(activity, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickPublish(FragmentActivity fragmentActivity, Intent intent, String str) {
        this.$$delegate_27.quickPublish(fragmentActivity, intent, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void quickPublish(FragmentActivity activity, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        this.$$delegate_27.quickPublish(activity, videoPublishConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void quitRecordPage() {
        this.$$delegate_33.quitRecordPage();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public Pair<String, String> recommendStickerImgPath() {
        return this.$$delegate_24.recommendStickerImgPath();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void recordSaveSettingsDialogShowed() {
        this.$$delegate_37.recordSaveSettingsDialogShowed();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public boolean recordVideoShouldNotResumeVideo() {
        return this.$$delegate_49.recordVideoShouldNotResumeVideo();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void recoverDraft(String tos) {
        Intrinsics.checkNotNullParameter(tos, "tos");
        this.$$delegate_4.recoverDraft(tos);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public String recreateUrl() {
        return this.$$delegate_33.recreateUrl();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public <D extends IComposerDaftModel, C extends Serializable> void registerConfigBuilder(ComposerType<D, C> type, String tag, Function1<? super D, ? extends C> builder) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.$$delegate_31.registerConfigBuilder(type, tag, builder);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void registerDeleteActionCallback(IPitayaFlashMobRedPacketAction deleteAction) {
        Intrinsics.checkNotNullParameter(deleteAction, "deleteAction");
        this.$$delegate_13.registerDeleteActionCallback(deleteAction);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public boolean registerFileReadyListener(String key, DownloadVideoListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.$$delegate_56.registerFileReadyListener(key, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerFlowControlCallback(IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_31.registerFlowControlCallback(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerFlowControlService(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.$$delegate_31.registerFlowControlService(service);
    }

    @Override // X.InterfaceC497690JWy
    public void registerLoginOrLogoutListener(InterfaceC500130Jce callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_82.registerLoginOrLogoutListener(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void registerPrivacyActionCallback(IPitayaFlashMobRedPacketAction privacyAction) {
        Intrinsics.checkNotNullParameter(privacyAction, "privacyAction");
        this.$$delegate_13.registerPrivacyActionCallback(privacyAction);
    }

    @Override // X.C0JX1
    public void registerRecommendFrameUploadListener(C097A c097a) {
        this.$$delegate_60.registerRecommendFrameUploadListener(c097a);
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void registerResourceFinder() {
        this.$$delegate_84.registerResourceFinder();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerTrackCondition(TrackParamsCondition condition, List<String> eventNames) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        this.$$delegate_31.registerTrackCondition(condition, eventNames);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void release() {
        this.$$delegate_46.release();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeAVNationalTaskTips() {
        this.$$delegate_27.removeAVNationalTaskTips();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeAutoRetryInfo(String str) {
        this.$$delegate_27.removeAutoRetryInfo(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void removeDeleteActionList() {
        this.$$delegate_13.removeDeleteActionList();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void removePrivacyActionList() {
        this.$$delegate_13.removePrivacyActionList();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removePublishCallback(PublishCallback publishCallback, String str) {
        this.$$delegate_27.removePublishCallback(publishCallback, str);
    }

    @Override // X.InterfaceC497700JWz
    public void removeStarAtlasInfo() {
        this.$$delegate_54.removeStarAtlasInfo();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void removeStickerFilter(C0JXK c0jxk) {
        this.$$delegate_46.removeStickerFilter(c0jxk);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void removeVEFileDownloadListener(String url, VEFileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_36.removeVEFileDownloadListener(url, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void removeVideoBindMaterial() {
        this.$$delegate_27.removeVideoBindMaterial();
    }

    @Override // com.ss.android.ugc.aweme.services.social.ISocialBrandService
    public String replaceBrand(int i, Map<String, String> map) {
        return this.$$delegate_94.replaceBrand(i, map);
    }

    @Override // com.ss.android.ugc.aweme.services.social.ISocialBrandService
    public String replaceBrand(String str, Map<String, String> map) {
        return this.$$delegate_94.replaceBrand(str, map);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesRepoService repoService() {
        return this.$$delegate_69.repoService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void reportCardShow(PastMemoryType pastMemoryType, PastMemoryShowEntrance entranceType, String themeId) {
        Intrinsics.checkNotNullParameter(pastMemoryType, "pastMemoryType");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        this.$$delegate_97.reportCardShow(pastMemoryType, entranceType, themeId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void reportCommentPicShow(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.$$delegate_65.reportCommentPicShow(str, params);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public void reportPastMemoryAlbums(List<String> versions, int i, Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(versions, "versions");
        this.$$delegate_69.reportPastMemoryAlbums(versions, i, function0, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void requestMusicPanelAudioPermission(FragmentActivity fragmentActivity, IAVPublishService.PermissionCallback permissionCallback) {
        this.$$delegate_27.requestMusicPanelAudioPermission(fragmentActivity, permissionCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void requestUploadPermission(Context context, String enterFrom, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.$$delegate_58.requestUploadPermission(context, enterFrom, onResult);
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public void resetRecordFragment() {
        this.$$delegate_49.resetRecordFragment();
    }

    @Override // X.C0JX1
    public void resetUploadFrameResultFromDraft(C731250SfY c731250SfY) {
        this.$$delegate_60.resetUploadFrameResultFromDraft(c731250SfY);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean restoreEffectEnvAndOpenAIGCDraft(Activity activity, String draftId, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        return this.$$delegate_63.restoreEffectEnvAndOpenAIGCDraft(activity, draftId, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void restoreFeedbackDraft(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.$$delegate_4.restoreFeedbackDraft(path);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public String retryFailedModel(Context context, String retryFromModelId, IAIGCLoraService.Business business, boolean z, IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, IAIGCLoraService.MultiPortraitMobParam mob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(retryFromModelId, "retryFromModelId");
        Intrinsics.checkNotNullParameter(mob, "mob");
        return this.$$delegate_91.retryFailedModel(context, retryFromModelId, business, z, iCreateModelCallback, str, mob);
    }

    @Override // X.C0JX1
    public void reuseCacheInfo(C731250SfY c731250SfY) {
        this.$$delegate_60.reuseCacheInfo(c731250SfY);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public void routeToSearchResultPage(Activity activity, IScanExtService.Builder builder, ScanHistory scanHistory, IScanExtService.MobBuilder mobBuilder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(scanHistory, "scanHistory");
        Intrinsics.checkNotNullParameter(mobBuilder, "mobBuilder");
        this.$$delegate_71.routeToSearchResultPage(activity, builder, scanHistory, mobBuilder);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp
    public int run(String str, IVideoEditorListener iVideoEditorListener) {
        return this.$$delegate_38.run(str, iVideoEditorListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.generalpost.IGeneralPostService
    public void runSchema(Activity activity, String themeId, String schema, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.$$delegate_97.runSchema(activity, themeId, schema, z);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void saveDraft(BaseShortVideoContext model, Function1<? super AwemeDraft, Unit> onSuccess, Function1<? super Throwable, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        this.$$delegate_63.saveDraft(model, onSuccess, onFailed);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void saveDraftForLocalFile(String path, Intent extras, IDraftSaveCallback iDraftSaveCallback) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.$$delegate_4.saveDraftForLocalFile(path, extras, iDraftSaveCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveEditImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        this.$$delegate_27.saveEditImageToLocal(fragmentActivity, intent, view);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveEditVideoToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        this.$$delegate_27.saveEditVideoToLocal(fragmentActivity, intent, view);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveImageAndConvertToVideo(FragmentActivity fragmentActivity, Intent intent, View view, String str, Function1<? super Boolean, Unit> function1) {
        this.$$delegate_27.saveImageAndConvertToVideo(fragmentActivity, intent, view, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int saveImageToVideoMaxImageCount() {
        return this.$$delegate_5.saveImageToVideoMaxImageCount();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int saveImageToVideoMaxMemory() {
        return this.$$delegate_5.saveImageToVideoMaxMemory();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveRecommendCameraPositioCache(String str, Object obj) {
        this.$$delegate_27.saveRecommendCameraPositioCache(str, obj);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveSingleImageToLocal(FragmentActivity fragmentActivity, Intent intent, View view) {
        this.$$delegate_27.saveSingleImageToLocal(fragmentActivity, intent, view);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public String saveSystemAlbumFile(String str, String str2, boolean z, String str3) {
        return this.$$delegate_36.saveSystemAlbumFile(str, str2, z, str3);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void saveToLocalAndUploadToCloud(FragmentActivity fragmentActivity, int i, Intent intent, View view, Function1<? super Pair<Boolean, Boolean>, Unit> function1) {
        this.$$delegate_27.saveToLocalAndUploadToCloud(fragmentActivity, i, intent, view, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public String saveToSystemAlbumFile(String str, String str2, boolean z) {
        return this.$$delegate_28.saveToSystemAlbumFile(str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<ArrayList<?>> scanOnlyQRCode(FragmentActivity activity, String str, String enterFrom, String enterMethod, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_71.scanOnlyQRCode(activity, str, enterFrom, enterMethod, bitmap, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
    public String scanPicture(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_6.scanPicture(path);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
    public List<String> scanPicture(Bitmap bitmap, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.$$delegate_6.scanPicture(bitmap, z, z2, z3);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IQrCodeService
    public List<String> scanPicture(String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.$$delegate_6.scanPicture(path, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public List<FaceDetectResult> scanPictureFaceDetect(Bitmap bitmap, String str, String str2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.$$delegate_8.scanPictureFaceDetect(bitmap, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IScanExtService
    public Observable<Unit> scanQRCode(FragmentActivity activity, String str, String enterFrom, String enterMethod, Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return this.$$delegate_71.scanQRCode(activity, str, enterFrom, enterMethod, bitmap, z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public void schemaParser(Activity activity, Uri composerUri, Creation creation, CommonData commonData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composerUri, "composerUri");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        this.$$delegate_78.schemaParser(activity, composerUri, creation, commonData);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public void schemaParser(Activity activity, String str, String str2, boolean z, String str3, String rawSchema, SchemaCallback schemaCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rawSchema, "rawSchema");
        this.$$delegate_78.schemaParser(activity, str, str2, z, str3, rawSchema, schemaCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void sendMsgToEffect(Fragment fragment, FaceFeaturePickMessage msg) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.$$delegate_36.sendMsgToEffect(fragment, msg);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public void sendPostCommentEvent(CommentVideoModel commentVideoModel) {
        this.$$delegate_51.sendPostCommentEvent(commentVideoModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISocialExpressService
    public Object serviceGenerateVideoCover(String str, Bitmap.Config config, Continuation<? super Bitmap> continuation) {
        return this.$$delegate_28.serviceGenerateVideoCover(str, config, continuation);
    }

    @Override // X.C0JX2
    public void setAIGCTaskStatus(String taskId, int i) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.$$delegate_61.setAIGCTaskStatus(taskId, i);
    }

    @Override // X.InterfaceC497690JWy
    public void setAuthorzieBindResultNull() {
        this.$$delegate_82.setAuthorzieBindResultNull();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void setByteBenchScoreParams(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.$$delegate_84.setByteBenchScoreParams(bundle);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void setCheckDraftEntranceActuallyShowUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.$$delegate_4.setCheckDraftEntranceActuallyShowUid(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void setCheckDraftEntranceNeedShowUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.$$delegate_4.setCheckDraftEntranceNeedShowUid(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IEffectFetchService
    public void setChildrenEffectListResponse(EffectListResponse effectListResponse) {
        this.$$delegate_11.setChildrenEffectListResponse(effectListResponse);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public void setCommentActivityClass(Class<? extends FragmentActivity> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.$$delegate_51.setCommentActivityClass(clazz);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel setCommerceDataSource(String str, int i) {
        return this.$$delegate_54.setCommerceDataSource(str, i);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setCurMusic(MusicModel musicModel) {
        this.$$delegate_27.setCurMusic(musicModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setCurMusic(MusicModel musicModel, Boolean bool, Boolean bool2) {
        this.$$delegate_27.setCurMusic(musicModel, bool, bool2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void setDuetShouldUseVerticalLayout(boolean z) {
        this.$$delegate_39.setDuetShouldUseVerticalLayout(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void setDuetVerticalLayout(Effect effect) {
        this.$$delegate_39.setDuetVerticalLayout(effect);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void setDuetVerticalLayoutIndex(int i) {
        this.$$delegate_39.setDuetVerticalLayoutIndex(i);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setEditVideoListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_76.setEditVideoListener(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void setEverphotoAuthVersion(int i) {
        this.$$delegate_58.setEverphotoAuthVersion(i);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setExperiment(int i, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.$$delegate_76.setExperiment(i, value);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVFilterService
    public void setFilterFolder(FilterBean filterBean, String string) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Intrinsics.checkNotNullParameter(string, "string");
        this.$$delegate_20.setFilterFolder(filterBean, string);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setFriendsFetcher(IFriendsFetcher fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        this.$$delegate_76.setFriendsFetcher(fetcher);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setGeckoLoader(IGeckoLoader api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.$$delegate_76.setGeckoLoader(api);
    }

    @Override // X.InterfaceC497690JWy
    public void setIsOldUser(boolean z) {
        this.$$delegate_82.setIsOldUser(z);
    }

    @Override // X.InterfaceC497690JWy
    public void setIsPublishSyncToToutiaoCache(boolean z) {
        this.$$delegate_82.setIsPublishSyncToToutiaoCache(z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setKitManageRegister(boolean z) {
        this.$$delegate_27.setKitManageRegister(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void setLastPlayVideoInfo(Aweme aweme, String str, String str2) {
        this.$$delegate_19.setLastPlayVideoInfo(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void setLibraryLoader(C0JXH loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.$$delegate_39.setLibraryLoader(loader);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setLightInteractionMsgListener(Function2<? super String, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_76.setLightInteractionMsgListener(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInteractFloatWindowService
    public void setLinkMicFloatWindowState(boolean z) {
        this.$$delegate_75.setLinkMicFloatWindowState(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.$$delegate_33.setListModelForMemoryStation(model);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setLiveThumCallback(IAVPublishService.LiveThumCallback liveThumCallback) {
        this.$$delegate_27.setLiveThumCallback(liveThumCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setLogger(Function2<? super LogLevel, ? super String, Unit> logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.$$delegate_76.setLogger(logger);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setMusicChooseType(int i) {
        this.$$delegate_27.setMusicChooseType(i);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setMusicFetcher(IMusicFetcher fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        this.$$delegate_76.setMusicFetcher(fetcher);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setOnGameStateChangeListener(C0JXB c0jxb) {
        this.$$delegate_46.setOnGameStateChangeListener(c0jxb);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void setPhotoShareBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.$$delegate_36.setPhotoShareBitmap(bitmap);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setPixelLoopDataAndUpdateUI(List<Pair<String, Boolean>> list, int i) {
        this.$$delegate_46.setPixelLoopDataAndUpdateUI(list, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setPixelLoopLiveStickerPresenterProcessor(C0JXG c0jxg) {
        this.$$delegate_46.setPixelLoopLiveStickerPresenterProcessor(c0jxg);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setPrivateChatPageListener(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_76.setPrivateChatPageListener(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setProfileApi(IProfile api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.$$delegate_76.setProfileApi(api);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public void setPublishImageGuideShown(boolean z) {
        this.$$delegate_8.setPublishImageGuideShown(z);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setPublishListener(Function1<? super NaviPublishMediaInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_76.setPublishListener(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPitayaFlashMobRedPacketService
    public void setReceivedRedPacketAction(String str) {
        this.$$delegate_13.setReceivedRedPacketAction(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void setRecordPresetMusic(MusicModel musicModel, String str) {
        this.$$delegate_19.setRecordPresetMusic(musicModel, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void setSavePath(int i) {
        this.$$delegate_37.setSavePath(i);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void setShareApi(IShare api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.$$delegate_76.setShareApi(api);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setShowAnchorInSourceInfo(BaseShortVideoContext baseShortVideoContext, boolean z) {
        this.$$delegate_27.setShowAnchorInSourceInfo(baseShortVideoContext, z);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public void setShowRecommendStickerId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.$$delegate_24.setShowRecommendStickerId(id);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public void setSpecialPlusClicked() {
        this.$$delegate_23.setSpecialPlusClicked();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public void setSpecialPlusShowed() {
        this.$$delegate_23.setSpecialPlusShowed();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public void setSpecialPlusShownV2(long j) {
        this.$$delegate_24.setSpecialPlusShownV2(j);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public void setSpecialPlusTipsShowed() {
        this.$$delegate_23.setSpecialPlusTipsShowed();
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setStickerFilter(C0JXK c0jxk) {
        this.$$delegate_46.setStickerFilter(c0jxk);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void setStickerMobHelper(C0JXF c0jxf) {
        this.$$delegate_46.setStickerMobHelper(c0jxf);
    }

    @Override // com.ss.android.ugc.aweme.services.superentrance.ISuperEntranceService
    public void setSuperEntranceRecordClicked(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_25.setSuperEntranceRecordClicked(context, z);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setTasksStatusByPublishParallelType() {
        this.$$delegate_27.setTasksStatusByPublishParallelType();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void setUploadRecoverPath(String str) {
        this.$$delegate_27.setUploadRecoverPath(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.multimediasdk.IMultiMediaSDKService
    public void setValues(HashMap<String, String> kv) {
        Intrinsics.checkNotNullParameter(kv, "kv");
        this.$$delegate_95.setValues(kv);
    }

    @Override // X.InterfaceC497690JWy
    public void setVideoSyncOpenSyncCache(boolean z) {
        this.$$delegate_82.setVideoSyncOpenSyncCache(z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public ShareContext shareContextInfo(Object args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.$$delegate_19.shareContextInfo(args);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public boolean shareDailyOptimizeOpen() {
        return this.$$delegate_36.shareDailyOptimizeOpen();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean shareStoryNewArchV2SupportNonCompile() {
        return this.$$delegate_5.shareStoryNewArchV2SupportNonCompile();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean shareStoryNewArchV2SupportPostscript() {
        return this.$$delegate_5.shareStoryNewArchV2SupportPostscript();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String shareToDailyText() {
        return this.$$delegate_5.shareToDailyText();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService
    public void shootMultiPortraitWithFriends(IAIGCLoraService.Business business, Context context, String effectId, String extra, boolean z, String effectName, IAIGCLoraService.MultiPortraitMobParam mob, AiPortraitModelListResponse aiPortraitModelListResponse) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.$$delegate_91.shootMultiPortraitWithFriends(business, context, effectId, extra, z, effectName, mob, aiPortraitModelListResponse);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public IShortVideoConfig shortVideoConfig() {
        return this.$$delegate_18.shortVideoConfig();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public IAvShortVideoService shortVideoService() {
        return this.$$delegate_34.shortVideoService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean shouldAutoHidePoiList() {
        return this.$$delegate_5.shouldAutoHidePoiList();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean shouldNeedCleanCloudSaveSettings(String str) {
        return this.$$delegate_37.shouldNeedCleanCloudSaveSettings(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean shouldOptPublishTags() {
        return this.$$delegate_5.shouldOptPublishTags();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean shouldRemoveStarAtlasPublishData(BaseShortVideoContext baseShortVideoContext) {
        return this.$$delegate_27.shouldRemoveStarAtlasPublishData(baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean shouldShowCustomPublishSuccessAlter(CreateBaseAwemeResponse createBaseAwemeResponse) {
        return this.$$delegate_27.shouldShowCustomPublishSuccessAlter(createBaseAwemeResponse);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IImageService
    public boolean shouldShowPublishImageUserGuide() {
        return this.$$delegate_8.shouldShowPublishImageUserGuide();
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService
    public boolean shouldShowSpecialPlus() {
        return this.$$delegate_23.shouldShowSpecialPlus();
    }

    @Override // X.InterfaceC497690JWy
    public boolean shouldSyncToToutiao() {
        return this.$$delegate_82.shouldSyncToToutiao();
    }

    @Override // X.InterfaceC497700JWz
    public boolean shouldUseCommerceMusic() {
        return this.$$delegate_54.shouldUseCommerceMusic();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showActivityPrivateDialogIfNeeded(Context context, int i, int i2, String str) {
        return this.$$delegate_27.showActivityPrivateDialogIfNeeded(context, i, i2, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showChangeBanMusiPublishSuccessPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        this.$$delegate_27.showChangeBanMusiPublishSuccessPopwindow(fragmentActivity, str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showChangeBanMusicPublishFailedPopwindow(FragmentActivity fragmentActivity, String str, String str2, String str3, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i) {
        this.$$delegate_27.showChangeBanMusicPublishFailedPopwindow(fragmentActivity, str, str2, str3, editMusicStruct, editOriginalAudioStruct, i);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void showChangeRoleBottomSheet(FragmentActivity activity, FontEndInfo frontEndInfo, Function1<? super ArrayList<ChosenUser>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(frontEndInfo, "frontEndInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.$$delegate_76.showChangeRoleBottomSheet(activity, frontEndInfo, callBack);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public View showCustomPublishSuccessAlter(Activity activity, CreateBaseAwemeResponse createBaseAwemeResponse) {
        return this.$$delegate_27.showCustomPublishSuccessAlter(activity, createBaseAwemeResponse);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void showInnerPushFromPopView(Context context, int i, List<AICreationTaskInfo> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.$$delegate_63.showInnerPushFromPopView(context, i, taskList);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showLivePublishFailedPopwindow(FragmentActivity fragmentActivity, String str) {
        this.$$delegate_27.showLivePublishFailedPopwindow(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showLivePublishSuccessPopwindow(FragmentActivity fragmentActivity, String str, String str2) {
        this.$$delegate_27.showLivePublishSuccessPopwindow(fragmentActivity, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public ProgressDialog showLoading(Context context, OnCancelListener onCancelListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.$$delegate_56.showLoading(context, onCancelListener);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public long showLoadingTimeOut() {
        return this.$$delegate_56.showLoadingTimeOut();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public void showNeutralDialog(Context ctx, String title, String message, String btnText, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        this.$$delegate_12.showNeutralDialog(ctx, title, message, btnText, onClickListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRedPacketVideoService
    public void showNormalDialog(Context ctx, String title, String message, String negative, String positive, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(negative, "negative");
        Intrinsics.checkNotNullParameter(positive, "positive");
        this.$$delegate_12.showNormalDialog(ctx, title, message, negative, positive, onClickListener, onClickListener2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showPermissionConfirmToast(int i, C0TAY c0tay) {
        return this.$$delegate_27.showPermissionConfirmToast(i, c0tay);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void showPermissionDialog(Context context, String enterFrom, ICloudAlbumPermissionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_58.showPermissionDialog(context, enterFrom, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public InterfaceC748680TIh showPublishPermissionDialog(FragmentManager fragmentManager, C2255641DAh c2255641DAh, Function3<? super Boolean, ? super Integer, ? super PopupWindow.OnDismissListener, Unit> function3, Function1<? super C747690TEm, Unit> function1) {
        return this.$$delegate_27.showPublishPermissionDialog(fragmentManager, c2255641DAh, function3, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean showPublishSuccessToast(Context context, Aweme aweme) {
        return this.$$delegate_27.showPublishSuccessToast(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public Dialog showRestoreCheckPointDialog(Activity activity, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        return this.$$delegate_27.showRestoreCheckPointDialog(activity, z, onCancelListener);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void showSaveSettingsPanel(FragmentManager fragmentManager, int i, String str, Function1<? super Boolean, Unit> function1) {
        this.$$delegate_37.showSaveSettingsPanel(fragmentManager, i, str, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void showSettingsDialog(Context context, ICloudAlbumSettingsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_58.showSettingsDialog(context, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void showShareToDailyPermissionDialog(FragmentManager fragmentManager, String str, List<C0TFA> list, Function1<? super C0TFA, Unit> function1) {
        this.$$delegate_37.showShareToDailyPermissionDialog(fragmentManager, str, list, function1);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void showStickerView(AppCompatActivity p0, FragmentManager p1, String p2, FrameLayout p3, InterfaceC500110Jcc p4) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        Intrinsics.checkNotNullParameter(p4, "p4");
        this.$$delegate_46.showStickerView(p0, p1, p2, p3, p4);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void showStickerView(AppCompatActivity p0, String p1, FrameLayout p2, InterfaceC500110Jcc p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        Intrinsics.checkNotNullParameter(p3, "p3");
        this.$$delegate_46.showStickerView(p0, p1, p2, p3);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity) {
        this.$$delegate_27.showUploadRecoverIfNeed(awemeDraft, z, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadRecoverIfNeed(AwemeDraft awemeDraft, boolean z, FragmentActivity fragmentActivity, boolean z2) {
        this.$$delegate_27.showUploadRecoverIfNeed(awemeDraft, z, fragmentActivity, z2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    @Deprecated(message = "Deprecated in Java")
    public void showUploadRecoverIfNeed(boolean z, FragmentActivity fragmentActivity) {
        this.$$delegate_27.showUploadRecoverIfNeed(z, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void showUploadingDialog() {
        this.$$delegate_27.showUploadingDialog();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService
    public void shutDownWSConnectPool() {
        this.$$delegate_84.shutDownWSConnectPool();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public Object silentPublish(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_31.silentPublish(activity, editComposerCompat, publishComposer, bizData, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public Object silentPublish(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_31.silentPublish(activity, editorComposer, publishComposer, bizData, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public Object silentPublish(Activity activity, String str, String str2, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_31.silentPublish(activity, str, str2, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void silentPublish(Activity activity, Intent editorIntent, PublishComposer publish, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editorIntent, "editorIntent");
        Intrinsics.checkNotNullParameter(publish, "publish");
        this.$$delegate_31.silentPublish(activity, editorIntent, publish, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoComposerService
    public void silentPublish(Activity activity, VideoComposer videoComposer, Function2<? super Intent, ? super Continuation<? super Boolean>, ? extends Object> function2, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        this.$$delegate_30.silentPublish(activity, videoComposer, function2, function22);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ISyntheticService
    public void silentSynthetic(Activity activity, String videoPath, String imagePath, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.$$delegate_73.silentSynthetic(activity, videoPath, imagePath, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public long slimLocalImageCache(long j) {
        return this.$$delegate_27.slimLocalImageCache(j);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void start(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.$$delegate_31.start(activity, creation);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void start(Context context, ProfileNaviParam param, Function1<? super ResultData, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.$$delegate_76.start(context, param, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAIGCAlbum(activity, cameraComposer, album, editorComposer, publishComposer, bizData, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAIGCAlbum(activity, cameraComposer, album, editorComposer, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // X.C0JX2
    public void startAIGCTask(String taskId, Intent intent, String srcPath, String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        this.$$delegate_61.startAIGCTask(taskId, intent, srcPath, str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startAlbum(Activity activity, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbum(activity, album, editComposerCompat, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbum(activity, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startAlbum(Fragment fragment, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbum(fragment, album, editComposerCompat, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbum(fragment, album, editorComposer, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbum(fragment, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void startAlbumDetail(Activity activity, EcAlbumDetailConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_58.startAlbumDetail(activity, config);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbumWithDraftModel(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_31.startAlbumWithDraftModel(activity, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // X.C0JX6
    public void startBlockMonitor(String scene, int i, long j, C0JXE c0jxe) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.startBlockMonitor(scene, i, j, c0jxe);
    }

    @Override // X.C0JX6
    public void startBlockMonitor(String scene, int i, C0JXE c0jxe) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.startBlockMonitor(scene, i, c0jxe);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startCacheTask() {
        this.$$delegate_27.startCacheTask();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer cameraComposer, CameraComposerDraftModel cameraComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposerDraftModel albumComposerDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_31.startCamera(activity, cameraComposer, cameraComposerDraftModel, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, featureConfigDraftModel, flowConfigDraftModel, albumComposerDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startCamera(Activity activity, CameraComposer camera, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_31.startCamera(activity, camera, editor, publishComposer, bizData, featureConfig, flowConfig, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 videoComposer { }")
    public void startCamera(Activity activity, CameraComposer camera, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_31.startCamera(activity, camera, videoComposer, publishComposer, bizData, callback, albumComposer, flowConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_31.startCamera(activity, camera, editorComposer, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_31.startCamera(activity, camera, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public void startCamera(Activity context, Object cameraComposer, Object editComposerCompat, Object publishComposer, Object obj, Object bizData, Object obj2, Object callback, RecordConfig build, DuetConfig duetConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(duetConfig, "duetConfig");
        this.$$delegate_78.startCamera(context, cameraComposer, editComposerCompat, publishComposer, obj, bizData, obj2, callback, build, duetConfig);
    }

    @Override // X.C0JX0
    public void startChooseMediaActivity(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.$$delegate_50.startChooseMediaActivity(activity, bundle);
    }

    @Override // X.C0JX0
    public void startChooseMediaActivityForResult(Activity activity, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.$$delegate_50.startChooseMediaActivityForResult(activity, bundle, i);
    }

    @Override // X.C0JX0
    public void startChooseMediaActivityForResult(Fragment fragment, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.$$delegate_50.startChooseMediaActivityForResult(fragment, bundle, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IMainEntranceService
    public void startCleanEffect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_9.startCleanEffect(context);
    }

    @Override // X.C0GNS
    public C0GNG startConcurrentReportableProcedure(String pathName, String stepName, AIGCMobParams mobParams, Long l, Function1<? super C0GNX, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        return this.$$delegate_98.startConcurrentReportableProcedure(pathName, stepName, mobParams, l, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public void startDownload(String key, String url, DownloadVideoListener listener, DownloadMonitorData monitorData, DownloadCustomConfig downloadCustomConfig) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        this.$$delegate_56.startDownload(key, url, listener, monitorData, downloadCustomConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public void startDownloadEffectAlog(Effect effect, long j) {
        this.$$delegate_19.startDownloadEffectAlog(effect, j);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startDuet(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData, FeatureConfig featureConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_31.startDuet(activity, cameraComposer, editComposerCompat, editorComposer, publishComposer, albumComposer, bizData, commonData, featureConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startDuetResourceDownload(String str, String str2, String str3, DuetResourceDownloadListener duetResourceDownloadListener) {
        this.$$delegate_27.startDuetResourceDownload(str, str2, str3, duetResourceDownloadListener);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startECPublishDirectly(FragmentActivity activity, Bundle bundle, HashMap<String, String> anchorExtra, Object obj, Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(anchorExtra, "anchorExtra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_27.startECPublishDirectly(activity, bundle, anchorExtra, obj, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_55.startECommerceIMMediaChooseActivity(fragment, activity, config, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void startECommerceIMMediaChooseActivity(Fragment fragment, Activity activity, ChooseMediaConfig config, int i, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_55.startECommerceIMMediaChooseActivity(fragment, activity, config, i, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void startECommerceIMRecordActivity(Fragment fragment, Activity activity, com.ss.android.ugc.aweme.services.external.RecordConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_55.startECommerceIMRecordActivity(fragment, activity, config, i);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    @Deprecated(message = "use startEditPage instead")
    public void startEditActivity(Activity activity, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.$$delegate_36.startEditActivity(activity, i, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEditAwemeChapterPage(Activity activity, ChapterLaunchConfig config, Aweme aweme, IAVPublishService.ReeditChapterCallback reeditChapterCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.$$delegate_27.startEditAwemeChapterPage(activity, config, aweme, reeditChapterCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEditAwemePublishPage(Activity activity, VideoPublishConfig videoPublishConfig, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.$$delegate_27.startEditAwemePublishPage(activity, videoPublishConfig, aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startEditPageForAlbum(Activity activity, IMStartEditPageParam param, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        this.$$delegate_36.startEditPageForAlbum(activity, param, str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_31.startEditor(activity, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, featureConfigDraftModel, flowConfigDraftModel, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startEditor(Activity activity, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_31.startEditor(activity, editor, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startEditor(Activity activity, VideoComposer editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_31.startEditor(activity, editor, publishComposer, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        this.$$delegate_31.startEditor(activity, infiniEditor, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        this.$$delegate_31.startEditor(activity, infiniEditor, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void startEmojiEdit(Activity activity, boolean z, List<MediaModel> imageList, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.$$delegate_67.startEmojiEdit(activity, z, imageList, map);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startEncodeSynthetise(String str, int i, IAVPublishService.EncodeSynthetiseCallback encodeSynthetiseCallback) {
        this.$$delegate_27.startEncodeSynthetise(str, i, encodeSynthetiseCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public void startExcludeActivity(Fragment fragment, List<User> list, String str) {
        this.$$delegate_37.startExcludeActivity(fragment, list, str);
    }

    @Override // X.C0JX6
    public void startFpsMonitor(String scene, long j, C0JXE c0jxe) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.startFpsMonitor(scene, j, c0jxe);
    }

    @Override // X.C0JX6
    public void startFpsMonitor(String scene, C0JXE c0jxe) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.startFpsMonitor(scene, c0jxe);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startInteractWithEffect(Fragment fragment, String imagePath, SurfaceView surfaceView, String effectPath, InterfaceC497750JXe interfaceC497750JXe) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        this.$$delegate_36.startInteractWithEffect(fragment, imagePath, surfaceView, effectPath, interfaceC497750JXe);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void startLivePublishActivity(Context context, Intent intent, IAVPublishService.onLivePublishCallback onlivepublishcallback) {
        this.$$delegate_27.startLivePublishActivity(context, intent, onlivepublishcallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void startMediaMessageEdit(Activity activity, InfiniIMShareModel infiniIMShareModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniIMShareModel, "infiniIMShareModel");
        this.$$delegate_67.startMediaMessageEdit(activity, infiniIMShareModel);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void startMediaMessageEditForSolid(Activity activity, IMStartEditPageParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        this.$$delegate_67.startMediaMessageEditForSolid(activity, param);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startMusicStare(Activity activity, MusicModel musicModel, String musicFile, String enterFrom, Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        this.$$delegate_36.startMusicStare(activity, musicModel, musicFile, enterFrom, whenReadyGoNext);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startMusicStareCompose(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        this.$$delegate_36.startMusicStareCompose(activity, musicModel, enterFrom, bundle, z, whenReadyGoNext);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startMusicStareCompose(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super VideoComposer, Unit> dealVideoComposer, Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(dealVideoComposer, "dealVideoComposer");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        this.$$delegate_36.startMusicStareCompose(activity, musicModel, enterFrom, bundle, z, dealVideoComposer, whenReadyGoNext);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startMusicStareComposeNew(Activity activity, MusicModel musicModel, String enterFrom, Bundle bundle, boolean z, Function1<? super Creation, Unit> dealVideoComposer, Function1<? super Boolean, Unit> whenReadyGoNext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(dealVideoComposer, "dealVideoComposer");
        Intrinsics.checkNotNullParameter(whenReadyGoNext, "whenReadyGoNext");
        this.$$delegate_36.startMusicStareComposeNew(activity, musicModel, enterFrom, bundle, z, dealVideoComposer, whenReadyGoNext);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void startPoiRecordActivity(Activity activity, PoiCreation poiCreation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(poiCreation, "poiCreation");
        this.$$delegate_65.startPoiRecordActivity(activity, poiCreation);
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void startPreloadGuideImage(Aweme aweme, String str) {
        this.$$delegate_59.startPreloadGuideImage(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startPublish(Activity activity, EditorComposer editor, PublishComposer publish, BizData bizData, DataConfig dataConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(publish, "publish");
        this.$$delegate_31.startPublish(activity, editor, publish, bizData, dataConfig, callback);
    }

    @Override // X.C0JX4
    public void startPublishEndActivity(Activity activity, Bundle bundle, String publishId, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        this.$$delegate_70.startPublishEndActivity(activity, bundle, publishId, str);
    }

    @Override // X.C0JX4
    public boolean startPublishEndActivityIfNeed(Activity activity, String dynamicActivityInfo, String publishId, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dynamicActivityInfo, "dynamicActivityInfo");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        return this.$$delegate_70.startPublishEndActivityIfNeed(activity, dynamicActivityInfo, publishId, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startRecognizeSenseShoot(Activity activity, IMRecognizeSenseEntryData entryData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        this.$$delegate_36.startRecognizeSenseShoot(activity, entryData);
    }

    @Override // com.ss.android.ugc.aweme.services.IRecordWatchService
    public void startRecord() {
        this.$$delegate_10.startRecord();
    }

    @Override // X.C0GNS
    public void startReportableProcedure(String pathName, String stepName, Long l, Function1<? super C0GNP, ? extends List<C0GNQ>> function1, Function1<? super C0GNX, Unit> function12) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.startReportableProcedure(pathName, stepName, l, function1, function12);
    }

    @Override // com.ss.android.ugc.aweme.services.clonex.ICloneXService
    public void startService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_76.startService(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startShootTogether(Activity activity, ShootTogetherEntryData entryData, Function1<? super STShootResult, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        this.$$delegate_36.startShootTogether(activity, entryData, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public Observable<Integer> startSocialStoryPreview(FragmentActivity activity, StoryPublishInfo publishInfo, ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        return this.$$delegate_36.startSocialStoryPreview(activity, publishInfo, generator);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startStoryEditActivity(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.$$delegate_36.startStoryEditActivity(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void startTask(AICreationTaskInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.$$delegate_63.startTask(info);
    }

    @Override // X.C0JX1
    public void startUploadFrame(C0SHE paramsRecommend, C097A c097a) {
        Intrinsics.checkNotNullParameter(paramsRecommend, "paramsRecommend");
        this.$$delegate_60.startUploadFrame(paramsRecommend, c097a);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService
    public void startVideoShareToDailyPreview(FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.$$delegate_36.startVideoShareToDailyPreview(activity, aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IDuetAndDuetSingService
    public void stashDuetSingPage(int i) {
        this.$$delegate_33.stashDuetSingPage(i);
    }

    @Override // X.C0GNS
    public void stepConcurrentEndAndReport(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.stepConcurrentEndAndReport(pathName, stepName, c0gng, l, function1);
    }

    @Override // X.C0GNS
    public void stepConcurrentStartAndReport(String pathName, String stepName, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.stepConcurrentStartAndReport(pathName, stepName, c0gng, l, function1);
    }

    @Override // X.C0GNS
    public void stepEndAndReport(String pathName, String stepName, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.stepEndAndReport(pathName, stepName, l, function1);
    }

    @Override // X.C0GNS
    public void stepStartAndReport(String pathName, String stepName, Long l, Function1<? super C0GK2, Unit> function1) {
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.$$delegate_98.stepStartAndReport(pathName, stepName, l, function1);
    }

    @Override // X.C0JX6
    public void stopBlockMonitor(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.stopBlockMonitor(scene);
    }

    @Override // X.C0JX6
    public void stopFpsMonitor(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.$$delegate_53.stopFpsMonitor(scene);
    }

    @Override // com.ss.android.ugc.aweme.services.ISmartVideoAnchorService
    public void stopPreloadGuideImage() {
        this.$$delegate_59.stopPreloadGuideImage();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void storeJustUploadSucceedIfNeeded() {
        this.$$delegate_58.storeJustUploadSucceedIfNeeded();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void storeUploadSucceed(int i) {
        this.$$delegate_58.storeUploadSucceed(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.IStickerViewService
    public void supplementInteractStickerStructs(BaseShortVideoContext baseShortVideoContext, Aweme aweme) {
        this.$$delegate_46.supplementInteractStickerStructs(baseShortVideoContext, aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public boolean supportHandleClientKey(String str) {
        return this.$$delegate_89.supportHandleClientKey(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean supportMemories() {
        return this.$$delegate_5.supportMemories();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public boolean supportMultiMaterials(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.$$delegate_64.supportMultiMaterials(effect);
    }

    @Override // com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2
    public boolean supportShowByNotClick() {
        return this.$$delegate_24.supportShowByNotClick();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IIMService
    public void synthesisGif(String gifPath, String outputPath, SynthesisTextConfig textConfig, SynthesisPhotoCallBack callBack) {
        Intrinsics.checkNotNullParameter(gifPath, "gifPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.$$delegate_67.synthesisGif(gifPath, outputPath, textConfig, callBack);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService
    public void synthesisVideo(List<String> paths, IStickPointVideoService.SynthesisVideoCallback callback, C567980M9h c567980M9h) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_47.synthesisVideo(paths, callback, c567980M9h);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public String takePhotoButtonColor() {
        return this.$$delegate_5.takePhotoButtonColor();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public IMemoriesThemeVideoService themeVideoService() {
        return this.$$delegate_69.themeVideoService();
    }

    @Override // com.ss.android.ugc.aweme.services.moments.IMomentsService
    public void toChoosePhoto(Context context, Music music, String musicPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        this.$$delegate_22.toChoosePhoto(context, music, musicPath);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IComposerToolsService toolsService() {
        return this.$$delegate_31.toolsService();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService
    public boolean topOnLineShowShareMemoryEnabled() {
        return this.$$delegate_69.topOnLineShowShareMemoryEnabled();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVMonitorService
    public ITraceReportService traceReportService() {
        return this.$$delegate_16.traceReportService();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void trackVegaAnchor(boolean z, String str, EditReportModel editReportModel, VegaAnchorDeleteReason vegaAnchorDeleteReason) {
        this.$$delegate_27.trackVegaAnchor(z, str, editReportModel, vegaAnchorDeleteReason);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IChallengeService
    public AVChallenge tranformMusicModelToChallenge(Challenge challenge) {
        return this.$$delegate_52.tranformMusicModelToChallenge(challenge);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVTransformService transformService() {
        return this.$$delegate_0.transformService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean trimVideoNeedVerify() {
        return this.$$delegate_5.trimVideoNeedVerify();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public void tryCopyDuetDefaultLayout() {
        this.$$delegate_39.tryCopyDuetDefaultLayout();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean tryEnterEditPageOld(Context context, AICreationTaskInfo aICreationTaskInfo, String str, List<String> list, List<String> list2, String str2, C0GNG c0gng, boolean z) {
        return this.$$delegate_63.tryEnterEditPageOld(context, aICreationTaskInfo, str, list, list2, str2, c0gng, z);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean tryEnterEditPageWithDraftNew(Context context, AICreationTaskInfo taskInfo, C0GNG c0gng, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        return this.$$delegate_63.tryEnterEditPageWithDraftNew(context, taskInfo, c0gng, z);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean tryEnterEditPageWithoutDraft(Context context, String taskId, String effectId, String str, String str2, String str3, List<String> list, List<String> list2, String str4, String str5, String str6, boolean z, String str7, String str8, String str9, String str10, String str11, String str12, int i, Integer num, String str13, Map<String, String> map, boolean z2, C0GNG c0gng, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return this.$$delegate_63.tryEnterEditPageWithoutDraft(context, taskId, effectId, str, str2, str3, list, list2, str4, str5, str6, z, str7, str8, str9, str10, str11, str12, i, num, str13, map, z2, c0gng, z3, z4);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean tryEnterPortraitManagePage(Context context, String taskId, String modelId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return this.$$delegate_63.tryEnterPortraitManagePage(context, taskId, modelId);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public boolean tryEnterPortraitManagePageForMultiPortrait(Context context, String taskId, String modelId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        return this.$$delegate_63.tryEnterPortraitManagePageForMultiPortrait(context, taskId, modelId);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public View tryGetReshootGuideAfterPublish(Activity activity, Object obj, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.$$delegate_4.tryGetReshootGuideAfterPublish(activity, obj, z, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IInfoService
    public ICreativeUIKitService uiKitService() {
        return this.$$delegate_19.uiKitService();
    }

    @Override // com.ss.android.ugc.aweme.services.download.IDownloadVideoService
    public boolean unRegisterFileReadyListener(String key, DownloadVideoListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.$$delegate_56.unRegisterFileReadyListener(key, listener);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void unRegisterFlowControlCallback(String callbackTag) {
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        this.$$delegate_31.unRegisterFlowControlCallback(callbackTag);
    }

    @Override // X.C0JX1
    public void unRegisterRecommendFrameUploadListener() {
        this.$$delegate_60.unRegisterRecommendFrameUploadListener();
    }

    @Override // X.InterfaceC497690JWy
    public void unregisterLoginOrLogoutListener(InterfaceC500130Jce callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_82.unregisterLoginOrLogoutListener(callback);
    }

    @Override // X.C0JX3
    public void updateConsumed(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        this.$$delegate_62.updateConsumed(draftId);
    }

    @Override // X.InterfaceC497690JWy
    public void updateCurHideSearch(boolean z) {
        this.$$delegate_82.updateCurHideSearch(z);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public Object updateDraft(AICreationTaskInfo aICreationTaskInfo, String str, int i, String str2, List<String> list, Long l, String str3, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, C0GJ3 c0gj3, AigcInfoModel aigcInfoModel, Continuation<? super AwemeDraft> continuation) {
        return this.$$delegate_63.updateDraft(aICreationTaskInfo, str, i, str2, list, l, str3, function1, function12, c0gj3, aigcInfoModel, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    @Deprecated(message = "已废弃即将下线，勿用")
    public boolean updateDraft(DraftSaveFrom scene, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.$$delegate_4.updateDraft(scene, awemeDraft);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void updateDraftForMultiPostProcess(String draftId, C0GD1 postGetter, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(postGetter, "postGetter");
        this.$$delegate_63.updateDraftForMultiPostProcess(draftId, postGetter, function1, function12);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public Object updateDraftForPostProcess(String str, String str2, String str3, String str4, Effect effect, Function1<? super AwemeDraft, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super AwemeDraft> continuation) {
        return this.$$delegate_63.updateDraftForPostProcess(str, str2, str3, str4, effect, function1, function12, continuation);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel updateExcludeCustomStickerEntrance(CommerceModel commerceModel, boolean z, AVNationalTask aVNationalTask) {
        return this.$$delegate_54.updateExcludeCustomStickerEntrance(commerceModel, z, aVNationalTask);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IAVDraftService
    public void updateImage(String str, String id, String imagePath, String draftPath, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(draftPath, "draftPath");
        this.$$delegate_4.updateImage(str, id, imagePath, draftPath, function1);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public void updateImageInDraft(String str, String str2, String str3, Function1<? super Boolean, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        this.$$delegate_65.updateImageInDraft(str, str2, str3, onUpdate);
    }

    @Override // X.C0JX1
    public Object updateKey(Continuation<? super String> continuation) {
        return this.$$delegate_60.updateKey(continuation);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public void updateLocalPortraitModelId(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.$$delegate_64.updateLocalPortraitModelId(uid, str);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel updateMissionInfo(CommerceModel commerceModel, String str, String str2, String str3, String str4) {
        return this.$$delegate_54.updateMissionInfo(commerceModel, str, str2, str3, str4);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel updateNationalTaskIdFromChallenge(CommerceModel commerceModel, String str) {
        return this.$$delegate_54.updateNationalTaskIdFromChallenge(commerceModel, str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public void updateServerSettings(IESSettingsProxy iESSettingsProxy) {
        this.$$delegate_18.updateServerSettings(iESSettingsProxy);
    }

    @Override // X.InterfaceC497700JWz
    public CommerceModel updateStarAtlasOuter(CommerceModel commerceModel, String str, HashMap<String, String> map) {
        return this.$$delegate_54.updateStarAtlasOuter(commerceModel, str, map);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public Object updateTask(String str, List<String> list, int i, boolean z, boolean z2, boolean z3, C0GNG c0gng, Continuation<? super Boolean> continuation) {
        return this.$$delegate_63.updateTask(str, list, i, z, z2, z3, c0gng, continuation);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void updateTaskInfo(Function1<? super AICreationTaskInfo, AICreationTaskInfo> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.$$delegate_63.updateTaskInfo(block);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationQueueService
    public void updateTaskInfoStatus(List<AICreationTaskInfo> updateTaskList) {
        Intrinsics.checkNotNullParameter(updateTaskList, "updateTaskList");
        this.$$delegate_63.updateTaskInfoStatus(updateTaskList);
    }

    @Override // com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService
    public boolean updateVideoContextImageIndex(BaseShortVideoContext videoContext, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoContext, "videoContext");
        return this.$$delegate_65.updateVideoContextImageIndex(videoContext, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public void updateVideoReplyPublishProgress(Context context, CommentVideoModel commentVideoModel, String str, Aweme aweme, int i, Comment comment) {
        this.$$delegate_51.updateVideoReplyPublishProgress(context, commentVideoModel, str, aweme, i, comment);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void uploadImage(List<String> fileList, int i, AuthConfig config, ImageUploadOptions imageUploadOptions, Function1<? super JSONObject, Unit> singleCompleteCallback, Function1<? super JSONObject, Unit> singleFailedCallback, Function1<? super JSONObject, Unit> allCompleteCallback) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(imageUploadOptions, "imageUploadOptions");
        Intrinsics.checkNotNullParameter(singleCompleteCallback, "singleCompleteCallback");
        Intrinsics.checkNotNullParameter(singleFailedCallback, "singleFailedCallback");
        Intrinsics.checkNotNullParameter(allCompleteCallback, "allCompleteCallback");
        this.$$delegate_55.uploadImage(fileList, i, config, imageUploadOptions, singleCompleteCallback, singleFailedCallback, allCompleteCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void uploadImage(List<String> fileList, int i, AuthConfig config, Function1<? super JSONObject, Unit> singleCompleteCallback, Function1<? super JSONObject, Unit> singleFailedCallback, Function1<? super JSONObject, Unit> allCompleteCallback) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(singleCompleteCallback, "singleCompleteCallback");
        Intrinsics.checkNotNullParameter(singleFailedCallback, "singleFailedCallback");
        Intrinsics.checkNotNullParameter(allCompleteCallback, "allCompleteCallback");
        this.$$delegate_55.uploadImage(fileList, i, config, singleCompleteCallback, singleFailedCallback, allCompleteCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public void uploadMediasForAlbum(List<? extends EcMediaModel> medias, AlbumFlag albumFlag, String enterFrom, ICloudAlbumUploadCallback callback) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(albumFlag, "albumFlag");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_58.uploadMediasForAlbum(medias, albumFlag, enterFrom, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IECommerceIMService
    public void uploadVideo(String videoPath, int i, AuthConfig config, Function1<? super JSONObject, Unit> completeCallback, Function1<? super JSONObject, Unit> failCallback) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        this.$$delegate_55.uploadVideo(videoPath, i, config, completeCallback, failCallback);
    }

    @Override // X.C0JX1
    public Object uploadZipFileTos(String str, String str2, Continuation<? super String> continuation) {
        return this.$$delegate_60.uploadZipFileTos(str, str2, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public Pair<Creation, CommonData> uriToCreation(Uri composerUri) {
        Intrinsics.checkNotNullParameter(composerUri, "composerUri");
        return this.$$delegate_78.uriToCreation(composerUri);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public boolean useTopEndCollectUI() {
        return this.$$delegate_5.useTopEndCollectUI();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public void userAction(int i) {
        this.$$delegate_18.userAction(i);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public void userClosePublishRetry(String str) {
        this.$$delegate_27.userClosePublishRetry(str);
    }

    @Override // X.InterfaceC497690JWy
    public void userServiceQueryUser() {
        this.$$delegate_82.userServiceQueryUser();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IAVVeSdkService veSdkService() {
        return this.$$delegate_0.veSdkService();
    }

    @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService
    public boolean vegaUseNewImplement() {
        return this.$$delegate_27.vegaUseNewImplement();
    }

    @Override // com.ss.android.ugc.aweme.services.external.model.IAVModelService
    public IAvVideoPublishEditModelService videoPublishEditModelService() {
        return this.$$delegate_34.videoPublishEditModelService();
    }

    @Override // com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService
    public LiveData<Boolean> videoRecordFragmentState() {
        return this.$$delegate_49.videoRecordFragmentState();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public float viewZoomRatio() {
        return this.$$delegate_5.viewZoomRatio();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public void waterMark(int i, String videoPath, String outVideoPath, int[] videoSize, InterfaceC2318801Fit interfaceC2318801Fit) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outVideoPath, "outVideoPath");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        this.$$delegate_43.waterMark(i, videoPath, outVideoPath, videoSize, interfaceC2318801Fit);
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public void waterMark(C536020KtR waterMarkBuilder) {
        Intrinsics.checkNotNullParameter(waterMarkBuilder, "waterMarkBuilder");
        this.$$delegate_43.waterMark(waterMarkBuilder);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAbilityService
    public IWaterMarkService waterMarkService() {
        return this.$$delegate_0.waterMarkService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService
    public boolean waterMaskEnable() {
        return this.$$delegate_37.waterMaskEnable();
    }

    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService
    public IWaterMarkService.IWatermarkParamBuilderService watermarkParamBuilderService() {
        return this.$$delegate_43.watermarkParamBuilderService();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public int xrEnableSearchEffect() {
        return this.$$delegate_5.xrEnableSearchEffect();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public void zoomView(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.$$delegate_5.zoomView(view, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public void zoomViewGroup(ViewGroup view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.$$delegate_5.zoomViewGroup(view, z, z2);
    }

    public StubAllServices() {
        StubServiceDelegate.Companion companion = StubServiceDelegate.Companion;
        this.$$delegate_0 = (IAbilityService) companion.create(IAbilityService.class);
        this.$$delegate_1 = (ILargeTransactionService) companion.create(ILargeTransactionService.class);
        this.$$delegate_2 = (IOpenPhotoNextService) companion.create(IOpenPhotoNextService.class);
        this.$$delegate_3 = (IOpenPlatformRecordEventService) companion.create(IOpenPlatformRecordEventService.class);
        this.$$delegate_4 = (IAVDraftService) companion.create(IAVDraftService.class);
        this.$$delegate_5 = (IABTestService) companion.create(IABTestService.class);
        this.$$delegate_6 = (IQrCodeService) companion.create(IQrCodeService.class);
        this.$$delegate_7 = (ICaoService) companion.create(ICaoService.class);
        this.$$delegate_8 = (IImageService) companion.create(IImageService.class);
        this.$$delegate_9 = (IMainEntranceService) companion.create(IMainEntranceService.class);
        this.$$delegate_10 = (IRecordWatchService) companion.create(IRecordWatchService.class);
        this.$$delegate_11 = (IEffectFetchService) companion.create(IEffectFetchService.class);
        this.$$delegate_12 = (IRedPacketVideoService) companion.create(IRedPacketVideoService.class);
        this.$$delegate_13 = (IPitayaFlashMobRedPacketService) companion.create(IPitayaFlashMobRedPacketService.class);
        this.$$delegate_14 = (IKtvLyricViewAdapter) companion.create(IKtvLyricViewAdapter.class);
        this.$$delegate_15 = (IAVTypeFaceService) companion.create(IAVTypeFaceService.class);
        this.$$delegate_16 = (IAVMonitorService) companion.create(IAVMonitorService.class);
        this.$$delegate_17 = (IInitTaskService) companion.create(IInitTaskService.class);
        this.$$delegate_18 = (IConfigService) companion.create(IConfigService.class);
        this.$$delegate_19 = (IInfoService) companion.create(IInfoService.class);
        this.$$delegate_20 = (IAVFilterService) companion.create(IAVFilterService.class);
        this.$$delegate_21 = (IAVExternalFamiliarService) companion.create(IAVExternalFamiliarService.class);
        this.$$delegate_22 = (IMomentsService) companion.create(IMomentsService.class);
        this.$$delegate_23 = (ISpecialPlusService) companion.create(ISpecialPlusService.class);
        this.$$delegate_24 = (ISpecialPlusServiceV2) companion.create(ISpecialPlusServiceV2.class);
        this.$$delegate_25 = (ISuperEntranceService) companion.create(ISuperEntranceService.class);
        this.$$delegate_26 = (IActivityNameService) companion.create(IActivityNameService.class);
        this.$$delegate_27 = (IAVPublishService) companion.create(IAVPublishService.class);
        this.$$delegate_28 = (ISocialExpressService) companion.create(ISocialExpressService.class);
        this.$$delegate_29 = (ICloseFriendsExternalService) companion.create(ICloseFriendsExternalService.class);
        this.$$delegate_30 = (IVideoComposerService) companion.create(IVideoComposerService.class);
        this.$$delegate_31 = (IComposerService) companion.create(IComposerService.class);
        this.$$delegate_32 = (IShareStoryService) companion.create(IShareStoryService.class);
        this.$$delegate_33 = (IDuetAndDuetSingService) companion.create(IDuetAndDuetSingService.class);
        this.$$delegate_34 = (IAVModelService) companion.create(IAVModelService.class);
        this.$$delegate_35 = (ILocalTestService) companion.create(ILocalTestService.class);
        this.$$delegate_36 = (IStoryService) companion.create(IStoryService.class);
        this.$$delegate_37 = (IPublishPrivacyPermissionBizService) companion.create(IPublishPrivacyPermissionBizService.class);
        this.$$delegate_38 = (IVESdkServiceForMiniApp) companion.create(IVESdkServiceForMiniApp.class);
        this.$$delegate_39 = (ILegacyService) companion.create(ILegacyService.class);
        this.$$delegate_40 = (IAvWaterMarkService) companion.create(IAvWaterMarkService.class);
        this.$$delegate_41 = (IAvExternalJsBridgeService) companion.create(IAvExternalJsBridgeService.class);
        this.$$delegate_42 = (IFeedbackService) companion.create(IFeedbackService.class);
        this.$$delegate_43 = (IWaterMarkService) companion.create(IWaterMarkService.class);
        this.$$delegate_44 = (IFestivalService) companion.create(IFestivalService.class);
        this.$$delegate_45 = (IAVLocalMediaService) companion.create(IAVLocalMediaService.class);
        this.$$delegate_46 = (IStickerViewService) companion.create(IStickerViewService.class);
        this.$$delegate_47 = (IStickPointVideoService) companion.create(IStickPointVideoService.class);
        this.$$delegate_48 = (IShareCommodityService) companion.create(IShareCommodityService.class);
        this.$$delegate_49 = (IRecordPageFragmentService) companion.create(IRecordPageFragmentService.class);
        this.$$delegate_50 = (C0JX0) companion.create(C0JX0.class);
        this.$$delegate_51 = (ICommentService) companion.create(ICommentService.class);
        this.$$delegate_52 = (IChallengeService) companion.create(IChallengeService.class);
        this.$$delegate_53 = (C0JX6) companion.create(C0JX6.class);
        this.$$delegate_54 = (InterfaceC497700JWz) companion.create(InterfaceC497700JWz.class);
        this.$$delegate_55 = (IECommerceIMService) companion.create(IECommerceIMService.class);
        this.$$delegate_56 = (IDownloadVideoService) companion.create(IDownloadVideoService.class);
        this.$$delegate_57 = (IGrootService) companion.create(IGrootService.class);
        this.$$delegate_58 = new CloudAlbumServiceDefault();
        this.$$delegate_59 = (ISmartVideoAnchorService) companion.create(ISmartVideoAnchorService.class);
        this.$$delegate_60 = (C0JX1) companion.create(C0JX1.class);
        this.$$delegate_61 = (C0JX2) companion.create(C0JX2.class);
        this.$$delegate_62 = (C0JX3) companion.create(C0JX3.class);
        this.$$delegate_63 = (IAICreationQueueService) companion.create(IAICreationQueueService.class);
        this.$$delegate_64 = (IAICreationService) companion.create(IAICreationService.class);
        this.$$delegate_65 = (ILocalLifeService) companion.create(ILocalLifeService.class);
        this.$$delegate_66 = (IEffectSdkService) companion.create(IEffectSdkService.class);
        this.$$delegate_67 = (IIMService) companion.create(IIMService.class);
        this.$$delegate_68 = (ILandingRecordService) companion.create(ILandingRecordService.class);
        this.$$delegate_69 = (IMemoriesService) companion.create(IMemoriesService.class);
        this.$$delegate_70 = (C0JX4) companion.create(C0JX4.class);
        this.$$delegate_71 = (IScanExtService) companion.create(IScanExtService.class);
        this.$$delegate_72 = (IExternalImageTemplateService) companion.create(IExternalImageTemplateService.class);
        this.$$delegate_73 = (ISyntheticService) companion.create(ISyntheticService.class);
        this.$$delegate_74 = (IStoryMaskCameraService) companion.create(IStoryMaskCameraService.class);
        this.$$delegate_75 = (IInteractFloatWindowService) companion.create(IInteractFloatWindowService.class);
        this.$$delegate_76 = (ICloneXService) companion.create(ICloneXService.class);
        this.$$delegate_77 = (ICameraLayoutService) companion.create(ICameraLayoutService.class);
        this.$$delegate_78 = (IComposerSchemaService) companion.create(IComposerSchemaService.class);
        this.$$delegate_79 = (IAVInnerPushService) companion.create(IAVInnerPushService.class);
        this.$$delegate_80 = (IAudioModelService) companion.create(IAudioModelService.class);
        this.$$delegate_81 = (IExternalMiniAppService) companion.create(IExternalMiniAppService.class);
        this.$$delegate_82 = (InterfaceC497690JWy) companion.create(InterfaceC497690JWy.class);
        this.$$delegate_83 = (IPixelPlasticService) companion.create(IPixelPlasticService.class);
        this.$$delegate_84 = (IVEPluginService) companion.create(IVEPluginService.class);
        this.$$delegate_85 = (IPublishVideoToolsService) companion.create(IPublishVideoToolsService.class);
        this.$$delegate_86 = (IEffectCacheManager) companion.create(IEffectCacheManager.class);
        this.$$delegate_87 = (ISicilyCacheManager) companion.create(ISicilyCacheManager.class);
        this.$$delegate_88 = (C0JX7) companion.create(C0JX7.class);
        this.$$delegate_89 = (IVegaCacheManager) companion.create(IVegaCacheManager.class);
        this.$$delegate_90 = (C0G9Z) companion.create(C0G9Z.class);
        this.$$delegate_91 = (IAIGCLoraService) companion.create(IAIGCLoraService.class);
        this.$$delegate_92 = (IGenericTemplateService) companion.create(IGenericTemplateService.class);
        this.$$delegate_93 = (ICommentInfiniService) companion.create(ICommentInfiniService.class);
        this.$$delegate_94 = (ISocialBrandService) companion.create(ISocialBrandService.class);
        this.$$delegate_95 = (IMultiMediaSDKService) companion.create(IMultiMediaSDKService.class);
        this.$$delegate_96 = (C0JX5) companion.create(C0JX5.class);
        this.$$delegate_97 = (IGeneralPostService) companion.create(IGeneralPostService.class);
        this.$$delegate_98 = (C0GNS) companion.create(C0GNS.class);
    }
}
