package kotlin.jvm.internal;

import X.AbstractC1355160lGB;
import X.AbstractC1355180lGD;
import X.AbstractC1358400lLP;
import X.AbstractC1380720lvP;
import X.AbstractC693060R0j;
import X.C0G77;
import X.C0LOC;
import X.C0S1M;
import X.C0S9C;
import X.C0T3C;
import X.C0TM6;
import X.C0YVD;
import X.C1039903vG;
import X.C1121080fAd;
import X.C1150060fvN;
import X.C1279710jIU;
import X.C1355130lG8;
import X.C1357360lJj;
import X.C1357370lJk;
import X.C1357380lJl;
import X.C1357390lJm;
import X.C1358040lKp;
import X.C1358260lLB;
import X.C1358390lLO;
import X.C1358760lLz;
import X.C1359750lNa;
import X.C1362820lSX;
import X.C1364400lV5;
import X.C1367960lap;
import X.C1368140lb7;
import X.C1369990le6;
import X.C1370100leH;
import X.C1370240leV;
import X.C1370820lfR;
import X.C1370830lfS;
import X.C1370950lfe;
import X.C1371030lfm;
import X.C1372030lhO;
import X.C1373200ljH;
import X.C1373270ljO;
import X.C1373580ljt;
import X.C1373660lk1;
import X.C1374200lkt;
import X.C1374300ll3;
import X.C1374820llt;
import X.C1374960lm7;
import X.C1374980lm9;
import X.C1375680lnH;
import X.C1376510loc;
import X.C1376760lp1;
import X.C1376770lp2;
import X.C1376950lpK;
import X.C1376960lpL;
import X.C1376990lpO;
import X.C1378540lrt;
import X.C1380390lus;
import X.C1380770lvU;
import X.C1382480lyF;
import X.C1383880m0V;
import X.C1384390m1K;
import X.C1384720m1r;
import X.C1385120m2V;
import X.C1385330m2q;
import X.C1385430m30;
import X.C1385500m37;
import X.C1385590m3G;
import X.C1385740m3V;
import X.C1387530m6O;
import X.C1387540m6P;
import X.C1387570m6S;
import X.C1387740m6j;
import X.C1389270m9C;
import X.C1390950mBu;
import X.C1391910mDS;
import X.C1394610mHo;
import X.C1394620mHp;
import X.C1396010mK4;
import X.C1396290mKW;
import X.C1396330mKa;
import X.C1396470mKo;
import X.C1397040mLj;
import X.C1398490mO4;
import X.C1399550mPm;
import X.C1400020mQX;
import X.C1400030mQY;
import X.C1400180mQn;
import X.C1400390mR8;
import X.C1401810mTQ;
import X.C1402590mUg;
import X.C1402600mUh;
import X.C1402610mUi;
import X.C1406910mbe;
import X.C1406960mbj;
import X.C1690690tzM;
import X.C1787420wVN;
import X.C1795780wir;
import X.C1822560xQ3;
import X.C1831510xeU;
import X.C2005407mb;
import X.C2005507mc;
import X.C21331918Ti;
import X.C2199881AwZ;
import X.C2268221DjV;
import X.C23618097d;
import X.C318960CVn;
import X.C413510G3e;
import X.C445900HTt;
import X.C470410IQa;
import X.C528010KgW;
import X.C692300Qyv;
import X.C704300RdB;
import X.C738060SqX;
import X.C765500Tth;
import X.C963800b4x;
import X.InterfaceC1355140lG9;
import X.InterfaceC1355150lGA;
import X.InterfaceC1357450lJs;
import X.InterfaceC1357460lJt;
import X.InterfaceC1357470lJu;
import X.InterfaceC1357620lK9;
import X.InterfaceC1358270lLC;
import X.InterfaceC1370620lf7;
import X.InterfaceC1385320m2p;
import X.InterfaceC1391800mDH;
import X.InterfaceC1392200mDv;
import X.InterfaceC1392390mEE;
import X.InterfaceC1392410mEG;
import X.InterfaceC1394080mGx;
import X.InterfaceC1394270mHG;
import X.InterfaceC1761790vq2;
import X.InterfaceC1772420w7B;
import X.InterpolatorC729390ScY;
import Y.ACListenerS66S0100000_29;
import Y.AObjectS137S0000000_46;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.live.effect.avadjust.AvAdjustViewModel;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model.LivePromotionListStreamOptConfig;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.data.ExplainCardPopStrategyConfig;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.apm.logging.Logger;
import com.bytedance.bdp.app.miniapp.business.security.SensitiveService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashResourceMarker;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ad.splash.core.version.kv.VersionConvertBusinessFactory;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.service.StoryFeedServiceImpl;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkConfig;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ApplogFlushConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2ApplogFlushExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreviewDiskCacheExp;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordBarConfig;
import com.ss.android.ugc.aweme.closefriends.doublecamera.controller.DoubleCameraController;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentNotesAudioPublishExperiment;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentNotesAudioPublishMaxDurationExperiment;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentNotesCharLimit;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentNotesQuickActionConfigSetting;
import com.ss.android.ugc.aweme.closefriends.experiment.NewMomentPermissionRecordVersion;
import com.ss.android.ugc.aweme.closefriends.impls.MomentCommonServiceImpl;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.detail.ab.DetailWaterMaskExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.dylite_homepage_setting.dialog.FrequencyControl;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.enterprise.commentlink.api.CommentLinkApi;
import com.ss.android.ugc.aweme.enterprise.commentlink.handler.GetRealUserInterface;
import com.ss.android.ugc.aweme.experiment.CreativeMovieTagAnchorConfig;
import com.ss.android.ugc.aweme.experiment.CreativeStickerAnchorConfig;
import com.ss.android.ugc.aweme.experiment.FollowLittleBellGuideSettings;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.face2face.config.ABHlgF2fConfigExperiment;
import com.ss.android.ugc.aweme.face2face.setting.F2fPageConfigSettings;
import com.ss.android.ugc.aweme.face2face.v2.share_panel.F2fSharePanelSettings;
import com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.experiment.SearchFeedBarScrollBackKeepWordFixExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.settings.CompilationPlayFinishSettings;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMShareGetConvSyncExp;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fGroupApi;
import com.ss.android.ugc.aweme.im.face2face.group.setting.ABHlgF2fConfigExperiment2;
import com.ss.android.ugc.aweme.im.sdk.chat.net.ExamReportApi;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerRepository;
import com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.EmptyThemeVideoServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesLaunchServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesMobServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl;
import com.ss.android.ugc.aweme.memories.settings.FlashbackDayDenyList;
import com.ss.android.ugc.aweme.memories.settings.HideTopOnLinePastMemorySettings;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoCount;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideResManager;
import com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService;
import com.ss.android.ugc.aweme.minilunaplayer.views.CollectionToastManager;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartCDNRankMLModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.OpenVideoTab;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationPlayletReportApi;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraBigNetworkImages;
import com.ss.android.ugc.aweme.property.AVPreferences;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.property.MomentStylePublisherBottomButtonColor;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.request.BeautyPanelDataStrategy;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.back.SearchBackOneStepBlockPageSettings;
import com.ss.android.ugc.aweme.search.back.SearchBackOneStepMiddlePageSettings;
import com.ss.android.ugc.aweme.services.IAVFilterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.servicimpl.CaoService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.EnableShoot3MinOptimize;
import com.ss.android.ugc.aweme.setting.ImCameraToolbarUiSetting;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import com.ss.android.ugc.aweme.shortvideo.beauty.UlikeParams;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentTrailTimeThresholdType;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose.WaterMarkPositionConfig;
import com.ss.android.ugc.aweme.shortvideo.water.WaterMaskLayerKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.experiment.GlobalPopupExperiment;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelStates;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.sticker.live.service.LiveNoticeEconomyRequest;
import com.ss.android.ugc.aweme.storytab.logic.banner.StoryTabMomentMigrateBannerConfig;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.TeenInfoStickerInstances;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransConnectScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransEnsureScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.CreativeAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationPropCoverExportWidth;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.CreativeEditEraseConfig;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.video.experiment.ProgressThumbSRExp;
import com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationPublishModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationResultModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationScreenModel;
import com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot;
import com.ss.android.ugc.aweme.xsearch.searchlist.HorizontalSlideCardInterceptOptimize;
import com.ss.android.ugc.aweme.xsearch.searchlist.XSearchListOverrideCanScrollHorizontally;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericEffectPanelDragExperiment;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerRepositoryImpl;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.UploadCustomStickerApi;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationPropCoverShowWidth;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.infosticker.repository.internal.DefaultLegacyInfoStickerRepository;
import com.ss.android.ugc.tools.infosticker.repository.internal.main.DefaultInfoStickerRepositoryFactoryKt;
import com.ss.android.ugc.tools.infosticker.repository.internal.main1.DefaultInfoStickerNewRepositoryFactoryKt;
import com.ss.android.ugc.tools.repository.internal.downloader.OkHttpSimpleDownloaderInternal;
import com.ss.android.vesdk.VEWaterMarkPosition;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.clientreport.data.Config;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public class AFLambdaS327S0000000_29 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(781);
    public final int $t;

    public static AFLambdaS327S0000000_29 get$arr$(int i) {
        AFLambdaS327S0000000_29 aFLambdaS327S0000000_29 = (AFLambdaS327S0000000_29) arr$.get(i);
        if (aFLambdaS327S0000000_29 != null) {
            return aFLambdaS327S0000000_29;
        }
        arr$.compareAndSet(i, null, new AFLambdaS327S0000000_29(i));
        return (AFLambdaS327S0000000_29) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "ai_erase";
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1402590mUg.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1402600mUh.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1402610mUi.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1390950mBu.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "infostickerecommerce";
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "dy_edit_sticker";
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "dy_edit_video_sticker";
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "lab";
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "stickers";
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "dy_edit_video_sticker";
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "search";
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "propsforpic";
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "teen-mode-emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "teen-mode-infostickerv2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "teen-mode-emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "lab";
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "stickers";
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "teen-mode-infostickerv2";
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "teen-mode-emoji-android";
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "search";
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new float[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new float[2];
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$758(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$759(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$760(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$774(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return "dy_edit_video_sticker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS327S0000000_29(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return EComABUtils.getLiveListFpsOptConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("CameraKitBtcRepo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new SplashResourceMarker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_ad_resource");
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_ad_video_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_ad_video_uri");
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1362820lSX(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_grade_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_ad_realtime_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1383880m0V();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("splash_ad_realtime_model");
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1358760lLz<C21331918Ti>() { // from class: X.0lM1
            {
                new VersionConvertBusinessFactory();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new AbstractC1358400lLP() { // from class: X.0lLR
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1358390lLO();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("commerce_others_homepage_video_show");
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1376990lpO(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("search_video_transcode");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("c2_applog_flush");
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MusicListRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new AvAdjustViewModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1761790vq2() { // from class: X.0mL3
            @Override // X.InterfaceC1761790vq2
            public final void LIZ(final String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (StoryOptimizeSwitch.LJ()) {
                    Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                    C0L9S.LIZ().LIZLLL(new Runnable() { // from class: X.0mL6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1771850w6G.LJI("vesdk", message);
                        }
                    });
                } else {
                    C1771850w6G.LJI("vesdk", message);
                }
            }

            @Override // X.InterfaceC1761790vq2
            public final void logD(final String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (StoryOptimizeSwitch.LJ()) {
                    Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                    C0L9S.LIZ().LIZLLL(new Runnable() { // from class: X.0mL4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1771850w6G.LIZ("vesdk", message);
                        }
                    });
                } else {
                    C1771850w6G.LIZ("vesdk", message);
                }
            }

            @Override // X.InterfaceC1761790vq2
            public final void logE(final String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (StoryOptimizeSwitch.LJ()) {
                    Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
                    C0L9S.LIZ().LIZLLL(new Runnable() { // from class: X.0mL5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1771850w6G.LIZJ("vesdk", message);
                        }
                    });
                } else {
                    C1771850w6G.LIZJ("vesdk", message);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1385320m2p() { // from class: X.0m2m
            @Override // X.InterfaceC1385320m2p
            public final String LIZIZ(List<? extends IMomentUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), list, new TypeToken<List<C1775560wCF>>() { // from class: X.0m2o
                }.getType());
                if (json == null) {
                    return "";
                }
                return json;
            }

            @Override // X.InterfaceC1385320m2p
            public final List<IMomentUser> LIZ(String json) {
                User userLIZ;
                Intrinsics.checkNotNullParameter(json, "json");
                try {
                    List<C1775560wCF> list = (List) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(json, new TypeToken<List<C1775560wCF>>() { // from class: X.0m2n
                    }.getType());
                    List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    if (list != null) {
                        for (C1775560wCF c1775560wCF : list) {
                            if (c1775560wCF != null) {
                                userLIZ = c1775560wCF.LIZ();
                            } else {
                                userLIZ = null;
                            }
                            if (userLIZ != null) {
                                listCreateListBuilder.add(c1775560wCF);
                            }
                        }
                    }
                    return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.imp3.mom35", "con1lifj", "java/lang/Exception", ProfileManager.VERSION);
                    return new ArrayList();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1772420w7B() { // from class: X.0mSO
            @Override // X.InterfaceC1772420w7B
            public final void LJII() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIIJ() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIILIIL() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIILLIIL() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIJI() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIL() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJJI() {
            }

            @Override // X.InterfaceC1772420w7B
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1772420w7B
            public final int LIZJ() {
                return MomentNotesCharLimit.INSTANCE.getLimit();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LIZLLL() {
                return MomentService.INSTANCE.LJIIJ();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJ() {
                return EnableShoot3MinOptimize.enableOptimize();
            }

            @Override // X.InterfaceC1772420w7B
            public final int LJIIIZ() {
                return MomentNotesAudioPublishMaxDurationExperiment.INSTANCE.maxDuration();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIILJJIL() {
                return C8284035j.LIZ();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIJJ() {
                return MomentNotesAudioPublishExperiment.INSTANCE.isEnabled();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIJJLI() {
                return NewMomentPermissionRecordVersion.INSTANCE.needClearPermissionRecord();
            }

            @Override // X.InterfaceC1772420w7B
            public final long LIZ() {
                return ABManager.getInstance().getIntValue(true, "camera_audio_scenes_check_time", 31744, 5);
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LIZIZ() {
                return CloseFriendsSettings.LIZ().getMomentVibratorEnable();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJFF() {
                return ABManager.getInstance().getBooleanValue(true, "enable_camera_leak_moment_close", 31744, false);
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJI() {
                return ABManager.getInstance().getBooleanValue(true, "enable_tab_camera_leak_check", 31744, false);
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIIJJI() {
                return FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIIL() {
                return !C2268221DjV.LIZ().LIZLLL().disableMsgPullFrame();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIIZILJ() {
                if (C0RXV.LIZIZ() == 14) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJJ() {
                return IMProxy.get().getExperimentService().LLIIJI();
            }

            @Override // X.InterfaceC1772420w7B
            public final boolean LJIILL() {
                if (ABManager.getInstance().getBooleanValue(true, "moment_support_publish_permission", 31744, true)) {
                    return true;
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MomentCommonServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MomentFeedPageParam();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C738060SqX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArgbEvaluator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("convert_feedback_repository_key");
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("convert_feedback_repository_key_V2");
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1391910mDS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new BeautyPanelDataStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new FrequencyControl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("dylite_homepage_setting_frequency_control");
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Paint(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1376950lpK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("aweme_stats_last_item");
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("FollowLittleBellGuide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CleanModeServiceImpl.LJJIIJZLJL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1690690tzM.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("FollowLittleBellGuide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("FeedLongClickNewUserGuideComponent");
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return DataFunctionsKt.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new OkHttpSimpleDownloaderInternal();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C0S1M() { // from class: X.0lc3
            @Override // X.C0S1M
            public final void LIZ() {
                int i = C1390120mAZ.LIZ;
            }

            @Override // X.C0S1M
            public final void LIZJ() {
                int i = C1390120mAZ.LIZ;
            }

            @Override // X.C0S1M
            public final void LIZIZ() {
                int i = C1390120mAZ.LIZ;
                C2268221DjV.LIZ().LJIJJLI().setUlikeBeautyCopied(false);
                C2268221DjV.LIZ().LJIJJLI().setContourModelCopied(false);
                C2268221DjV.LIZ().LJIJJLI().setReshapeModelCopied(false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("follow_launch");
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        IMLog.i("enter app");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1376960lpL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LogNewDownloadObserver();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LogNewDownloadObserver();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LogNewDownloadObserver();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1358270lLC<Effect, C318960CVn>() { // from class: X.0leU
            @Override // X.InterfaceC1358270lLC
            public final void LIZIZ(int i, int i2, Effect key) {
                Intrinsics.checkNotNullParameter(key, "key");
            }

            @Override // X.InterfaceC1358270lLC
            public final void LIZ(Long l, Object obj, Object obj2) {
                Effect key = (Effect) obj;
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    JSONObject jSONObject = new JSONObject();
                    String json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(key.getFileUrl());
                    if (json == null) {
                        json = "";
                    }
                    jSONObject.put("url", json);
                    jSONObject.put("duration", String.valueOf(l));
                    jSONObject.put("effect_id", key.getEffectId());
                    jSONObject.put("effect_name", key.getName());
                    jSONObject.put("effect_type", key.getEffectType());
                    TerminalMonitor.monitorStatusRate("info_sticker_download_error_rate", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.log22", "odowsu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS502S0200000_29(l, key, 37));
            }

            @Override // X.InterfaceC1358270lLC
            public final void LIZJ(Effect effect, Long l, Exception exc, C318960CVn c318960CVn) {
                Integer num;
                Effect key = effect;
                C318960CVn c318960CVn2 = c318960CVn;
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("effect_id", key.getEffectId());
                    jSONObject.put("effect_name", key.getName());
                    jSONObject.put("effect_type", key.getEffectType());
                    String json = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(key.getFileUrl());
                    if (json == null) {
                        json = "";
                    }
                    jSONObject.put("url", json);
                    jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(exc));
                    String str = null;
                    if (c318960CVn2 != null) {
                        num = c318960CVn2.LIZ;
                    } else {
                        num = null;
                    }
                    jSONObject.put("errorCode", String.valueOf(num));
                    if (c318960CVn2 != null) {
                        str = c318960CVn2.LIZIZ;
                    }
                    jSONObject.put("errorMsg", String.valueOf(str));
                    TerminalMonitor.monitorStatusRate("info_sticker_download_error_rate", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inf2.log22", "odowfai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS252S0300000_29(l, key, c318960CVn2, 4));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C2005407mb(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0lky
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1374960lm7(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MemoriesThumbnailScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C2005507mc(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LocalMemoryHelperImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("repo_share_my_memories");
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1387530m6O();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MemoriesThemeVideoServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MemoriesDataServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MemoriesLaunchServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MemoriesMobServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("repo_share_my_memories");
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new PastMemoryGuideResManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new CollectionToastManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("ml_channel_valid_session");
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("UpdateUgInfoRouter");
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1690690tzM.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1690690tzM.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return PoiUgcUiHelperKt.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new CaoService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new IAVFilterService() { // from class: X.0lcr
            @Override // com.ss.android.ugc.aweme.services.IAVFilterService
            public final String getFilterFolder(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                String filterFolder = filterBean.getFilterFolder();
                Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
                return filterFolder;
            }

            @Override // com.ss.android.ugc.aweme.services.IAVFilterService
            public final void setFilterFolder(FilterBean filterBean, String string) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                Intrinsics.checkNotNullParameter(string, "string");
                filterBean.setFilterFolder(string);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("re_creation_playlet_video_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("poi_common_frequency_control");
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return PoiUgcUiHelperKt.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("contact_risk_hint_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return EComABUtils.getEcomLivePromotionListHintBarOptConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("images_mvp");
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1385330m2q();
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370820lfR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370820lfR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370830lfS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("pinch_gesture_guide_show");
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1400020mQX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1400030mQY();
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1385590m3G();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("keva_repo_profile_component");
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_private_cloud_count", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1359750lNa();
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("mes_entra_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("flash_mob_rec_list");
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1385120m2V();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new AtFriendLogPbManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("sticker_bind_music");
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370240leV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$563(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TeenInfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370240leV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TeenInfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TeenInfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TeenInfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return UiExtKt.LJIILJJIL(R.string.__res_0x7f11881c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TeenInfoStickerInstances.LIZ();
    }

    public static final Object invoke$600(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object();
    }

    public static final Object invoke$602(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1382480lyF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new DraftTransConnectScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new DraftTransDoingScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new DraftTransEnsureScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new DraftTransQRCodeScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new AbstractC693060R0j() { // from class: X.0ly3
            public Button b;
            public TextView c;

            @Override // X.AbstractC693060R0j
            public final void initListener() {
                Button button = this.b;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnStart");
                    button = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS66S0100000_29(this, 58));
            }

            @Override // X.AbstractC693060R0j
            public final void LLJJIJIL() {
                String strRelease;
                TextView textView = this.c;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDiskPrompt");
                    textView = null;
                }
                Context contextRequireSceneContext = requireSceneContext();
                Object[] objArr = new Object[1];
                List<? extends AwemeDraft> list = LLJJIJIIJIL().s;
                int i = C755520Tdb.LIZ;
                Intrinsics.checkNotNullParameter(list, "<this>");
                Iterator<? extends AwemeDraft> it = list.iterator();
                long jLIZJ = 0;
                while (it.hasNext()) {
                    jLIZJ += it.next().LIZJ();
                }
                DecimalFormat decimalFormat = new DecimalFormat();
                decimalFormat.setMaximumFractionDigits(1);
                if (jLIZJ / 1073741824 >= 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(decimalFormat.format(Float.valueOf((jLIZJ * 1.0f) / 1073741824)));
                    sb.append("GB");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(decimalFormat.format(Float.valueOf((jLIZJ * 1.0f) / Config.DEFAULT_MAX_FILE_LENGTH)));
                    sb2.append("MB");
                    strRelease = StringBuilderCache.release(sb2);
                }
                objArr[0] = strRelease;
                String string = contextRequireSceneContext.getString(R.string.__res_0x7f112037, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[0], 0));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }

            @Override // com.bytedance.scene.Scene
            public final void onViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                View viewRequireViewById = requireViewById(R.id.chg);
                Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
                this.b = (Button) viewRequireViewById;
                View viewRequireViewById2 = requireViewById(R.id._17r_res_0x7f0ab70e);
                Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
                this.c = (TextView) viewRequireViewById2;
            }

            @Override // com.bytedance.scene.Scene
            public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(container, "container");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2db1, container, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1367960lap(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("adjustment_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1391800mDH() { // from class: X.0mE2
            @Override // X.InterfaceC1391800mDH
            public final void LIZ(C698360RKt data, BeautyCategoryGender gender) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gender, "gender");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1392200mDv() { // from class: X.0mDG
            @Override // X.InterfaceC1392200mDv
            public final void LIZ(C698360RKt data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1392200mDv
            public final void LIZIZ(C1391680mD5 mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
            }

            @Override // X.InterfaceC1392200mDv
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1392200mDv
            public final List<C1391640mD1> V() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1391910mDS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new BeautyPanelDataStrategy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0ljY
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0ljX
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370950lfe(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CreativeNetworkFactory.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new NewCoverTextRootScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1371030lfm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new CoverTextRootScene();
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1378540lrt(null, false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new GenericEffectPanelStates(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1380770lvU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ArrayDeque();
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Path();
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new PathMeasure();
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new AbstractC1380720lvP() { // from class: X.0lvK
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0m3Q
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0m3R
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0m3T
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0m3S
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new GenericEffectPanelStates(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1373660lk1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new NLEEditor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1368140lb7(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C470410IQa(-1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0m3L
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1374980lm9(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0lmC
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1385430m30(null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1385500m37();
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1374300ll3(false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1380390lus(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1372030lhO(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new Object() { // from class: X.0mIB
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterpolatorC729390ScY(4.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InterfaceC1392410mEG() { // from class: X.0mEF
            @Override // X.InterfaceC1392410mEG
            public final void d(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1392410mEG
            public final void e(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new IVideoFeatureSupplier() { // from class: com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplierKt$EMPTY$2$1
            @Override // com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier
            public final Map<String, Object> getVideoFeature(String str, Object obj) {
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new PthreadHandlerThreadV2("VQEScreenShot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new IWaterMarkService.IWatermarkParamBuilderService() { // from class: X.0mJw
            @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
            public final IWaterMarkService.IWatermarkParam createAILivePhotoWatermark(String str, int[] videoSize) {
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                if (TextUtils.isEmpty(str) || !AILivePhotoWatermarkConfig.LIZIZ()) {
                    return null;
                }
                File fileLIZ = C1898770zOy.LIZ(AILivePhotoWatermarkUtils.LIZJ, false);
                if (!fileLIZ.exists()) {
                    C1G59.LJIILJJIL(C0GE0.LIZIZ, "AILivePhotoWatermark", "no preloaded ai livephoto watermark, use build-in watermark");
                    C1898770zOy.LIZ(AILivePhotoWatermarkUtils.LIZIZ, false).mkdirs();
                    Resources resources = C2268221DjV.LIZIZ().getApplicationContext().getResources();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f080380, options);
                    if (bitmapDecodeResource == null) {
                        return null;
                    }
                    C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmapDecodeResource, fileLIZ);
                    C540660L2f.LJI(bitmapDecodeResource);
                }
                String path = fileLIZ.getPath();
                if (path == null || path.length() == 0) {
                    return null;
                }
                int i = videoSize[0];
                int i2 = videoSize[1];
                String[] strArr = {path};
                final VEWatermarkParam vEWatermarkParam = new VEWatermarkParam();
                vEWatermarkParam.images = strArr;
                vEWatermarkParam.interval = 2;
                int[] iArrLIZ = C524550Kaw.LIZ(strArr[0]);
                int i3 = iArrLIZ[0];
                int i4 = iArrLIZ[1];
                float f = i;
                float fLJFF = AILivePhotoWatermarkConfig.LIZ().LJFF() * f;
                vEWatermarkParam.width = (int) fLJFF;
                vEWatermarkParam.height = (int) ((i4 * fLJFF) / i3);
                vEWatermarkParam.xOffset = (int) (AILivePhotoWatermarkConfig.LIZ().LIZLLL() * f);
                vEWatermarkParam.yOffset = (int) (AILivePhotoWatermarkConfig.LIZ().LJ() * i2);
                vEWatermarkParam.position = VEWaterMarkPosition.BR;
                VEWatermarkParam.VEWatermarkMask vEWatermarkMask = new VEWatermarkParam.VEWatermarkMask();
                vEWatermarkMask.maskImage = WaterMaskLayerKt.LIZ(!C1395980mK1.LJ(videoSize[1], videoSize[0]));
                vEWatermarkMask.xOffset = 0;
                vEWatermarkMask.yOffset = 0;
                int i5 = videoSize[0];
                vEWatermarkMask.width = i5;
                int i6 = videoSize[1];
                vEWatermarkMask.height = i6;
                if (C1395980mK1.LJ(i6, i5)) {
                    vEWatermarkMask.yOffset += (((int) (videoSize[0] * 1.7777777777777777d)) - videoSize[1]) / 2;
                }
                vEWatermarkParam.mask = vEWatermarkMask;
                return new IWaterMarkService.IWatermarkParam(vEWatermarkParam) { // from class: X.0mJx
                    public final VEWatermarkParam LIZ;

                    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                    public final Object getRaw() {
                        return this.LIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                    public final int getXOffset() {
                        return this.LIZ.xOffset;
                    }

                    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                    public final int getYOffset() {
                        return this.LIZ.yOffset;
                    }

                    {
                        this.LIZ = vEWatermarkParam;
                    }

                    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                    public final void setXOffset(int i7) {
                        this.LIZ.xOffset = i7;
                    }

                    @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                    public final void setYOffset(int i7) {
                        this.LIZ.yOffset = i7;
                    }
                };
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v81, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v17 */
            /* JADX WARN: Type inference failed for: r1v21 */
            /* JADX WARN: Type inference failed for: r1v22 */
            /* JADX WARN: Type inference failed for: r1v23 */
            @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
            public final IWaterMarkService.IWatermarkParam createWatermark(String str, String usernumber, String Nickname, int[] videoSize) throws Resources.NotFoundException {
                boolean z;
                float f;
                Intrinsics.checkNotNullParameter(usernumber, "Usernumber");
                Intrinsics.checkNotNullParameter(Nickname, "Nickname");
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                BitmapFactory.Options options = null;
                strArrLIZJ = null;
                String[] strArrLIZJ = null;
                if (!TextUtils.isEmpty(usernumber) && !TextUtils.isEmpty(Nickname) && !TextUtils.isEmpty(str)) {
                    int i = 0;
                    ?? r1 = 1;
                    r1 = 1;
                    r1 = 1;
                    boolean z2 = true;
                    C1395920mJv c1395920mJv = new C1395920mJv(str, videoSize[0], videoSize[1], 0);
                    String filePrefix = DigestUtils.md5Hex(c1395920mJv.LIZ);
                    if (TextUtils.isEmpty(usernumber)) {
                        C1G59.LJIIIZ(C530450KkS.LIZIZ, new IllegalArgumentException("userId is empty"));
                    } else {
                        File file = new File(C1FEY.LJIIJJI);
                        if (!file.exists() && !file.mkdirs()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (c1395920mJv.LIZIZ != 0 && c1395920mJv.LIZJ != 0) {
                            if (!z) {
                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("provide error ");
                                sb.append(z);
                                sb.append(" ");
                                sb.append(c1395920mJv.LIZIZ);
                                sb.append(" ");
                                sb.append(c1395920mJv.LIZJ);
                                C1G59.LJIIIZ(c530450KkS, new IllegalStateException(StringBuilderCache.release(sb)));
                            } else {
                                Intrinsics.checkNotNullParameter(usernumber, "usernumber");
                                Intrinsics.checkNotNullParameter(filePrefix, "filePrefix");
                                StringBuilder sb2 = new StringBuilder();
                                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope.getHasMatched()) {
                                    callScope.getCallResult().value = Integer.valueOf(R.string.__res_0x7f110ac5);
                                }
                                sb2.append(applicationLIZIZ.getString(((Number) callScope.getCallResult().value).intValue()));
                                sb2.append(usernumber);
                                String string = sb2.toString();
                                TypedArray typedArrayObtainTypedArray = C2317371Fga.LIZ.getResources().obtainTypedArray(((Integer) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(12))).intValue());
                                int length = typedArrayObtainTypedArray.length();
                                ArrayList arrayList = new ArrayList();
                                int i2 = 0;
                                while (i2 < length) {
                                    C1392740mEn c1392740mEn = new C1392740mEn();
                                    Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C2317371Fga.LIZ.getResources(), typedArrayObtainTypedArray.getResourceId(i2, i), options);
                                    Resources resources = C2317371Fga.LIZ.getResources();
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDecodeResource, 168, 87, z2);
                                    if (TextUtils.isEmpty(Nickname)) {
                                        c1392740mEn.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                                    } else {
                                        TextPaint textPaint = new TextPaint();
                                        textPaint.setAntiAlias(z2);
                                        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                                        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061737));
                                        textPaint.setTextSize(30.0f);
                                        float fLIZ = C04AB.LIZ(C2317371Fga.LIZ, 1.0f);
                                        textPaint.setShadowLayer(fLIZ * 2.0f, 0.0f, fLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060967));
                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(Math.max(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), Math.max((int) (textPaint.measureText(Nickname) + 5.0f), (int) (textPaint.measureText(string) + 5.0f))) + 15, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + 88 + 2, Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                        Paint paint = new Paint();
                                        paint.setAntiAlias(true);
                                        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, r5 - bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), 0.0f, paint);
                                        canvas.drawText(Nickname, (r5 - r15) - 4, (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + 2) - textPaint.ascent(), textPaint);
                                        canvas.drawText(string, (r5 - r14) - 4, ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() + textPaint.getFontSpacing()) + 2.0f) - textPaint.ascent(), textPaint);
                                        c1392740mEn.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    }
                                    arrayList.add(c1392740mEn);
                                    i2++;
                                    options = null;
                                    i = 0;
                                    z2 = true;
                                }
                                typedArrayObtainTypedArray.recycle();
                                C1392740mEn[] c1392740mEnArr = (C1392740mEn[]) arrayList.toArray(new C1392740mEn[arrayList.size()]);
                                String str2 = C1FEY.LJIIJJI;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(filePrefix);
                                sb3.append("_rightalign");
                                strArrLIZJ = C1395900mJt.LIZJ(c1392740mEnArr, str2, StringBuilderCache.release(sb3));
                                Intrinsics.checkNotNullExpressionValue(strArrLIZJ, "saveAll(...)");
                                r1 = z2;
                            }
                        } else {
                            Logger.e("wht", "please init videoWidth and videoHeight");
                            strArrLIZJ = null;
                        }
                    }
                    float f2 = c1395920mJv.LIZIZ / 1080.0f;
                    int i3 = (int) (72.0f * f2);
                    int i4 = (int) (f2 * 48.0f);
                    WaterMarkPositionConfig waterMarkPositionConfig = new WaterMarkPositionConfig();
                    waterMarkPositionConfig.xOffset = i3;
                    waterMarkPositionConfig.yOffset = i4;
                    waterMarkPositionConfig.position = VEWaterMarkPosition.TR;
                    C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("WaterMarkPositionConfig xOffset:");
                    sb4.append(i3);
                    sb4.append(" yOffset:");
                    sb4.append(i4);
                    sb4.append(" videoWidth:");
                    sb4.append(c1395920mJv.LIZIZ);
                    C1G59.LIZJ(c530450KkS2, StringBuilderCache.release(sb4));
                    final VEWatermarkParam vEWatermarkParam = new VEWatermarkParam();
                    vEWatermarkParam.images = strArrLIZJ;
                    vEWatermarkParam.interval = 2;
                    int[] iArrLIZ = C524550Kaw.LIZ(strArrLIZJ[0]);
                    int i5 = iArrLIZ[0];
                    int i6 = iArrLIZ[r1];
                    int i7 = videoSize[0];
                    int i8 = videoSize[r1];
                    if (i7 < i8) {
                        f = 0.08695652f;
                    } else {
                        f = 0.13122173f;
                    }
                    float fMax = Math.max(i8 * f, 58.0f);
                    vEWatermarkParam.width = (int) ((i5 * fMax) / i6);
                    vEWatermarkParam.height = (int) fMax;
                    vEWatermarkParam.xOffset = waterMarkPositionConfig.xOffset;
                    vEWatermarkParam.yOffset = waterMarkPositionConfig.yOffset;
                    vEWatermarkParam.position = waterMarkPositionConfig.position;
                    VEWatermarkParam.VEWatermarkMask vEWatermarkMask = new VEWatermarkParam.VEWatermarkMask();
                    vEWatermarkMask.maskImage = WaterMaskLayerKt.LIZ(!C1395980mK1.LJ(videoSize[r1], videoSize[0]));
                    vEWatermarkMask.xOffset = 0;
                    vEWatermarkMask.yOffset = 0;
                    int i9 = videoSize[0];
                    vEWatermarkMask.width = i9;
                    int i10 = videoSize[r1];
                    vEWatermarkMask.height = i10;
                    if (C1395980mK1.LJ(i10, i9)) {
                        vEWatermarkMask.yOffset += (((int) (videoSize[0] * 1.7777777777777777d)) - videoSize[r1]) / 2;
                    }
                    vEWatermarkParam.mask = vEWatermarkMask;
                    return new IWaterMarkService.IWatermarkParam(vEWatermarkParam) { // from class: X.0mJz
                        public final VEWatermarkParam LIZ;

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final Object getRaw() {
                            return this.LIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final int getXOffset() {
                            return this.LIZ.xOffset;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final int getYOffset() {
                            return this.LIZ.yOffset;
                        }

                        {
                            this.LIZ = vEWatermarkParam;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final void setXOffset(int i11) {
                            this.LIZ.xOffset = i11;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final void setYOffset(int i11) {
                            this.LIZ.yOffset = i11;
                        }
                    };
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParamBuilderService
            public final IWaterMarkService.IWatermarkParam createWatermark(int i, String videoPath, C0TIK c0tik, int[] videoSize, boolean z, String extFile, boolean z2) {
                Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                Intrinsics.checkNotNullParameter(extFile, "extFile");
                final VEWatermarkParam vEWatermarkParamLIZIZ = C1395980mK1.LIZIZ(i, videoPath, c0tik, videoSize, z, extFile, z2);
                if (vEWatermarkParamLIZIZ != null) {
                    return new IWaterMarkService.IWatermarkParam(vEWatermarkParamLIZIZ) { // from class: X.0mJy
                        public final VEWatermarkParam LIZ;

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final Object getRaw() {
                            return this.LIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final int getXOffset() {
                            return this.LIZ.xOffset;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final int getYOffset() {
                            return this.LIZ.yOffset;
                        }

                        {
                            this.LIZ = vEWatermarkParamLIZIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final void setXOffset(int i2) {
                            this.LIZ.xOffset = i2;
                        }

                        @Override // com.ss.android.ugc.aweme.services.watermark.IWaterMarkService.IWatermarkParam
                        public final void setYOffset(int i2) {
                            this.LIZ.yOffset = i2;
                        }
                    };
                }
                return null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1370830lfS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return EComABUtils.ecLiveListAccessChannels();
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ToolsLivePhotoName.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new ContextProviderFactory();
    }

    public static /* bridge */ /* synthetic */ Object invoke$757(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new EffectManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$762(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$763(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("repo_origin_text");
    }

    public static /* bridge */ /* synthetic */ Object invoke$764(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$766(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C692300Qyv(Boolean.TRUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$767(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C692300Qyv(Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$768(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C0S9C();
    }

    public static /* bridge */ /* synthetic */ Object invoke$769(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        UploaderService.LIZ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$773(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return InfoStickerInstances.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$776(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("bundle_survive_count_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$777(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("large_transaction_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$778(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Keva.getRepo("bundle_timestamp_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$779(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1358260lLB();
    }

    public static /* bridge */ /* synthetic */ Object invoke$780(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new RectF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableShowShoppingCartAnim());
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.fixControllerState());
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ec_live_fix_live_room_entrance_info", Boolean.TRUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getLiveListCardContentMargin());
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getLiveListCardImageHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getExplainCardShowOptType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableLiveAnimControllerNotChangeThread());
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableLiveFixBottomSelect());
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableLiveFixFunctionHandlerAttached());
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.getLiveListFpsOptConfig().getEnableSwitchResolution());
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2());
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_show_fake_cart", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        XrConfigFetchImpl.LJJJJI().LJFF();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(XrConfigFetchImpl.LJJJJI().LJJIII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(XrConfigFetchImpl.LJJJJI().LJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(XrConfigFetchImpl.LJJJJI().LJIJJLI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(PadCommonServiceImpl.LIZJ().isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (SensitiveService) BdpManager.getInst().getService(SensitiveService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (SensitiveService) BdpManager.getInst().getService(SensitiveService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (SensitiveService) BdpManager.getInst().getService(SensitiveService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "RiflePassBackWebInfoHandler$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(StatusBarUtil.getStatusBarHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C1394610mHo(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C1394620mHp(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        return Float.valueOf(DoubleCameraController.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("cf_invoke_main_use_new", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_chat_session_color_ring_optimize_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_moment_page_same_uri_check", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("moment_recall_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ != null) {
            return c1787420wVNLIZJ.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Bundle) PopViewManager.LIZLLL("CloseFriendsFeedTrigger");
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        EventBusWrapper.post(new C1121080fAd(true, "cf_invite_dialog"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        DuxBasicPanel duxBasicPanel = C1406910mbe.LIZ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismissAllowingStateLoss();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("moment_audio_replace_video_by_draft", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        int i = C0YVD.LIZJ;
        return C0LOC.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        int i = C0YVD.LIZJ;
        return C0LOC.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        int i = C0YVD.LIZJ;
        return C0LOC.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1690690tzM.LIZJ().getClass();
        return DPlayerFeedUtilsKt.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
        if (c1787420wVNLIZJ != null) {
            return c1787420wVNLIZJ.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (GetRealUserInterface) C1039903vG.LIZ(GetRealUserInterface.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (CommentLinkApi) C1039903vG.LIZ(CommentLinkApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("detail_page_fragment_get_current_aweme_config", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("image_message_exempt_filtering", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("f2f_show_light_interaction", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ecom_live_detail_show_hot_atmosphere", Boolean.TRUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (C1384720m1r) F2fSharePanelSettings.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.disableLegacyLoadCouponRenderLogic());
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(PoiServiceImpl.LLJJJJLIIL().LJLJLJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Observable.timer(3L, TimeUnit.SECONDS);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new LruCache(SearchFeedBarScrollBackKeepWordFixExperiment.LIZ().getLruMultiBarModelCacheMax());
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableReplayInteraction());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ecom_enable_list_vibe_v2", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new C1375680lnH(applicationLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TokenCert.Companion.with("bpea-familiar_face_to_face_group_getLocationCache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return TokenCert.Companion.with("bpea-familiar_face_to_face_group_tryToLocate");
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("f2f_show_light_interaction_im", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (ExamReportApi) C1831510xeU.LIZ(ExamReportApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.getEcomLiveCartCardLinkedAnimV2());
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357620lK9) InfoStickerInstances.LJIIIIZZ.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getEcomLiveCartCardLinkedAnimV2Tuning());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357620lK9) InfoStickerInstances.LJIIIZ.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357620lK9) InfoStickerInstances.LJII.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357450lJs) InfoStickerInstances.LJIIJ.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ecom_live_enable_related_info_update_deduplicate", Boolean.TRUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357460lJt) InfoStickerInstances.LJI.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357470lJu) InfoStickerInstances.LJIIL.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ResUtil.INSTANCE.getScreenWidth());
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        if (ILAReverseExp.LIZ()) {
            return EmptyThemeVideoServiceImpl.LIZ;
        }
        return new MemoriesThemeVideoServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_flash_back_move_back_show_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(FeedPinchService.INSTANCE.getPinchPlayStepSettings());
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(FeedPinchService.INSTANCE.getPinchPlayStepSettings());
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (IMusicPluginGlueService) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IMusicPluginGlueService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("fix_video_background", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("create_enable_image_dynamic", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Map) EComABUtils.getLiveSettingValue("ecom_live_route_rule_heat", new LinkedHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ABManager.getInstance().getStringValue(true, "tools_live_photo_name", 31744, "动图");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Map) EComABUtils.getLiveSettingValue("ecom_live_route_rule_normal", new LinkedHashMap());
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("iesec_pdp_panel_clear_live_pendant_type", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("interact_sticker_big_font_opt_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ecom_live_tryon_click_area", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ArrayList arrayList = new ArrayList();
        C0T3C.LIZIZ().getClass();
        C0T3C.LIZ();
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_add_cart_animation_opt", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1389270m9C(PaymentTrailTimeThresholdType.PRECENT.getType(), 50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1389270m9C(PaymentTrailTimeThresholdType.ABSOULTE.getType(), 10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_add_cart_animation_retail_opt", 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (String) EComABUtils.getLiveSettingValue("ec_live_anchor_flash_panel_explain_url", "https://school.jinritemai.com/doudian/web/lark-doc/fdJMkijcaciE9?from=buyin_article");
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (String) EComABUtils.getLiveSettingValue("ec_anchor_flash_purchase_publish_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2F10181%2Fgecko%2Fresource%2Fecommerce_trade_business%2Fflash_buy%2Fpublish%2Ftemplate.js&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%2300ffffff&load_taro=0&top_level=1&inject_config_channel=ecommerce_trade_business&type=popup&gravity=bottom&height_percent=100&page_name=flash_buy_lynx&enable_code_cache=1&mix_container_type=annie&open_animate=0");
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (LiveNoticeEconomyRequest.Api) CreativeNetworkFactory.LIZ("https://lianmengapi.snssdk.com/", LiveNoticeEconomyRequest.Api.class, 1014, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C2268221DjV.LIZ().getAccountService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1370100leH.LIZ(UiExtKt.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357620lK9) TeenInfoStickerInstances.LJII.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357620lK9) TeenInfoStickerInstances.LJI.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (String) EComABUtils.getLiveSettingValue("ec_live_atmosphere_ui_config", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357450lJs) TeenInfoStickerInstances.LJIIIIZZ.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (String) EComABUtils.getLiveSettingValue("ec_live_auction_card_report_path", "/live/promotions/auction/report/");
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357460lJt) TeenInfoStickerInstances.LJFF.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ((InterfaceC1357470lJu) TeenInfoStickerInstances.LJIIJ.getValue()).create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        List<String> listLiveCardAdaptionWhiteList = EComABUtils.liveCardAdaptionWhiteList();
        if (listLiveCardAdaptionWhiteList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLiveCardAdaptionWhiteList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C0TM6(new CopyOnWriteArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(EComABUtils.cardHotAtmosphereExtendTime());
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C0TM6(new CopyOnWriteArrayList());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(EComABUtils.cardObscuredExtendTime());
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.enableLiveCardAdaption());
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ArrayList arrayList = new ArrayList();
        C0T3C.LIZIZ().getClass();
        C0T3C.LIZ();
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.enableLiveCardPopRecvRefreshMsg());
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (C1374820llt) GenericEffectPanelDragExperiment.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableLargeModeAdapt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C2268221DjV.LIZ().LJJZZI().LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enalbeLiveEnterRoomRelatedMatch());
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        return new C1373270ljO(z, z, ToolsSeekBarState.Action.VIDEO_CHANGE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        return new C1373270ljO(z, z, ToolsSeekBarState.Action.VIDEO_CHANGE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InfoStickerRepository(C2268221DjV.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        InfoStickerRepositoryImpl infoStickerRepositoryImpl = new InfoStickerRepositoryImpl();
        infoStickerRepositoryImpl.LIZJ();
        return infoStickerRepositoryImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        InfoStickerRepositoryImpl infoStickerRepositoryImpl = new InfoStickerRepositoryImpl();
        infoStickerRepositoryImpl.LIZJ();
        return infoStickerRepositoryImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new InfoStickerRepository(C2268221DjV.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ec_live_forbid_preview_controller", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1795780wir.LIZ().LJIIIIZZ().LJIIJ();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$755(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        InfoStickerRepositoryImpl infoStickerRepositoryImpl = new InfoStickerRepositoryImpl();
        infoStickerRepositoryImpl.LIZJ();
        return infoStickerRepositoryImpl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$756(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (UploadCustomStickerApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", UploadCustomStickerApi.class, 1102, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.ecLiveListAccessEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.getEcomUsePromotionV2());
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_opt_ec_tag_group_preload_num", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_opt_ec_tag_preload_num", 15);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getLiveRelatedInfoMaxLength());
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ec_live_replace_top_promotion_opt", Boolean.TRUE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Integer) EComABUtils.getLiveSettingValue("ec_live_report_platform_max_length", 204800);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(EComABUtils.getLiveSkinLruCacheSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ec_live_use_new_anchor_flash_sale", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ec_live_use_new_flash_dialog", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableControllerOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableConverterOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableEcLiveControllerMonitor());
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableFixLiveListScrollBottom());
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableInstantRoomRelatedCardQuery());
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (Boolean) EComABUtils.getLiveSettingValue("ecom_live_is_use_slice_explain_card", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableListCompleteDataFix());
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableLiveListStreamMonitor());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (EComABUtils.getLiveRoomApiOpt2() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(EComABUtils.enableRequestInteraction());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "filemoniter_perf_optimization_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "redline_diskcache_cleanup", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Integer value = new SSettingKey<Integer>() { // from class: X.04VC
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new LruCache(value.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "low_storage_protect_is_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "redline_size_mb", 31744, 100000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(((Keva) EnableSplashMaskHideOpt.LIZ.getValue()).getBoolean("key_enable_splash_mask_hide_opt", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ultra_low_storage_protect_is_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "learning_feed_video_top_card_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Pair pair = TuplesKt.to(new AbstractC1355180lGD() { // from class: X.0lGE
        }, new AbstractC1355160lGB() { // from class: X.0lGC
        });
        Intrinsics.checkNotNullParameter(pair, "<this>");
        return new C1355130lG8((InterfaceC1355150lGA) pair.getFirst(), (InterfaceC1355140lG9) pair.getSecond(), false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryFeedService.class, false);
        if (serviceFromMap != null) {
            return (IStoryFeedService) serviceFromMap;
        }
        return StoryFeedServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_ugc_fusion_main_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_ugc_key_words_new_format", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "creative_tools_reverse_ila", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_tools_reverse_ila_os", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1396290mKW[] c1396290mKWArr = C1396330mKa.LIZ;
        C1396290mKW[] c1396290mKWArr2 = (C1396290mKW[]) settingsManager.getValueSafely("studio_brush_paint_strokeWidth", C1396290mKW[].class, c1396290mKWArr);
        if (c1396290mKWArr2 != null) {
            return c1396290mKWArr2;
        }
        return c1396290mKWArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_inner_router_flow", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C2ApplogFlushConfig c2ApplogFlushConfig = C2ApplogFlushExp.LIZ;
        C2ApplogFlushConfig c2ApplogFlushConfig2 = (C2ApplogFlushConfig) aBManager.getValueSafely(true, "c2_applog_flush_exp", 31744, C2ApplogFlushConfig.class, c2ApplogFlushConfig);
        if (c2ApplogFlushConfig2 != null) {
            return c2ApplogFlushConfig2;
        }
        return c2ApplogFlushConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_rec_preview_disk_cache_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_new_moment_browse_record", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1401810mTQ c1401810mTQ = NewMomentBrowseRecordBarConfig.LIZIZ;
        C1401810mTQ c1401810mTQ2 = (C1401810mTQ) settingsManager.getValueSafely("new_moment_browse_record_bar_config", C1401810mTQ.class, c1401810mTQ);
        if (c1401810mTQ2 != null) {
            return c1401810mTQ2;
        }
        return c1401810mTQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("close_friends_aggregate_page_preload_optimize", 108));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "close_friends_new_journey_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "color_ring_support_draft", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_new_moment_anim", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_publish_audio_notes_moment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "audio_notes_max_record_duration", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("notes_moment_max_input_count", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1406960mbj c1406960mbj = MomentNotesQuickActionConfigSetting.LIZ;
        C1406960mbj c1406960mbj2 = (C1406960mbj) settingsManager.getValueSafely("my_notes_panel_config", C1406960mbj.class, c1406960mbj);
        if (c1406960mbj2 != null) {
            return c1406960mbj2;
        }
        return c1406960mbj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1795780wir.LIZ().getCommonService().LIZ(CukaieManifest.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1795780wir.LIZ().getCommonService().LIZ(CukaieManifest.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("moment_audio_playable_interval", 500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("storymoment_use_blur_bg", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "comment_ai_clone_play_progress", 31744, PageSessionHandleDelay.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "enable_inner_feed_bottom_mask_view", 31744, 0);
        Lazy lazy = DetailWaterMaskExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_rebuild_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_delete_method_p_indetail", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_delete_method_p_indetail", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_long_press_panel_use_config", 31744, 0);
        Lazy lazy = SearchLongPressPanelExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_effect_ready_check_skip_lru_beauty", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(C704300RdB.LIZIZ());
        return EffectPlatformFactory.LIZ().create(effectPlatformBuilder, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1384390m1K c1384390m1K = CreativeMovieTagAnchorConfig.LIZ;
        C1384390m1K c1384390m1K2 = (C1384390m1K) aBManager.getValueSafely(true, "awe_creative_native_template_anchor_config", 31744, C1384390m1K.class, c1384390m1K);
        if (c1384390m1K2 != null) {
            return c1384390m1K2;
        }
        return c1384390m1K;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1384390m1K c1384390m1K = CreativeStickerAnchorConfig.LIZ;
        C1384390m1K c1384390m1K2 = (C1384390m1K) aBManager.getValueSafely(true, "awe_creative_sticker_anchor_config", 31744, C1384390m1K.class, c1384390m1K);
        if (c1384390m1K2 != null) {
            return c1384390m1K2;
        }
        return c1384390m1K;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "detail_feed_back_btn_large_font_adapt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_feed_back_btn_large_font_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_page_enable_new_text_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "disable_chapter_optimize_backup", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_feed_tag_report", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1398490mO4 c1398490mO4 = FollowLittleBellGuideSettings.LIZ;
        C1398490mO4 c1398490mO42 = (C1398490mO4) settingsManager.getValueSafely("follow_bell_push_function_guide_settings", C1398490mO4.class, c1398490mO4);
        if (c1398490mO42 != null) {
            return c1398490mO42;
        }
        return c1398490mO4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "record_request_opti_prefetch_filter_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Boolean boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_donation_reduce_cost", 31744, true));
        boolValueOf.booleanValue();
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1376760lp1 c1376760lp1 = ABHlgF2fConfigExperiment.LIZ;
        C1376760lp1 c1376760lp12 = (C1376760lp1) aBManager.getValueSafely(true, "hlg_f2f_config", 31744, C1376760lp1.class, c1376760lp1);
        if (c1376760lp12 == null) {
            C1376760lp1 c1376760lp13 = ABHlgF2fConfigExperiment.LIZ;
        } else {
            c1376760lp1 = c1376760lp12;
        }
        if (c1376760lp1 != null) {
            FormatExtensionKtKt.toJSONString(c1376760lp1);
        }
        return c1376760lp1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shake_share_aweme_empty_guide_title", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shake_share_aweme_onboarding", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shake_share_aweme_share_panel_entry_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("f2f_follow_notice_anim_expired_duration", 500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = F2fPageConfigSettings.LIZ;
        return (C1376950lpK) settingsManager.getValueSafely("f2f_page_config", C1376950lpK.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = F2fSharePanelSettings.LIZ;
        C1384720m1r c1384720m1r = (C1384720m1r) aBManager.getValueSafely(true, "face_to_face_share_panel_config_android", 31744, C1384720m1r.class, null);
        if (c1384720m1r == null) {
            return null;
        }
        return c1384720m1r;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("face_to_face", null);
        if (entryLightInteractionConfLJIIIIZZ == null) {
            ALog.i("f2f_log", "face_to_face lightInteraction config is empty");
        }
        return entryLightInteractionConfLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "chapter_list_filter_enable", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "compilation_play_finish_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "reward_profile_feed_group", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "lpp_clean_mode_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "auto_play_optimize", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_video_seek_bar_large_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_disable_quick_share_bubble", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "seek_bar_chapter_enhance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
        C1399550mPm c1399550mPm2 = (C1399550mPm) aBManager.getValueSafely(true, "seek_bar_tracking_play_progress", 31744, C1399550mPm.class, c1399550mPm);
        if (c1399550mPm2 == null) {
            C1399550mPm c1399550mPm3 = SeekBarTrackingPlayProgressAb.LIZ;
            return c1399550mPm;
        }
        return c1399550mPm2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "awe_info_sticker_cover_use_fresco_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1364400lV5 c1364400lV5 = IMShareGetConvSyncExp.LIZ;
        C1364400lV5 c1364400lV52 = (C1364400lV5) aBManager.getValueSafely(true, "im_share_get_conv_sync_exp", 31744, C1364400lV5.class, c1364400lV5);
        if (c1364400lV52 != null) {
            return c1364400lV52;
        }
        return c1364400lV5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (F2fGroupApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(PlatformAbility.LIZIZ.getLegacy().LIZIZ()).create(F2fGroupApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ecom_live_activity_label_stock", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("face_to_face", null);
        if (entryLightInteractionConfLJIIIIZZ == null) {
            ALog.i("f2f_log", "face_to_face lightInteraction config is empty");
        }
        return entryLightInteractionConfLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1376770lp2 c1376770lp2 = ABHlgF2fConfigExperiment2.LIZ;
        C1376770lp2 c1376770lp22 = (C1376770lp2) aBManager.getValueSafely(true, "hlg_f2f_ui_config_for_default", 31744, C1376770lp2.class, c1376770lp2);
        if (c1376770lp22 == null) {
            C1376770lp2 c1376770lp23 = ABHlgF2fConfigExperiment2.LIZ;
        } else {
            c1376770lp2 = c1376770lp22;
        }
        if (c1376770lp2 != null) {
            FormatExtensionKtKt.toJSONString(c1376770lp2);
        }
        return c1376770lp2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = com.ss.android.ugc.aweme.im.face2face.group.setting.F2fPageConfigSettings.LIZ;
        return (C1376960lpL) settingsManager.getValueSafely("f2f_page_config_im", C1376960lpL.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "flashback_specific_memory_show", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "im_skylight_interaction_longpress_send_interval", 31744, 100L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_once_view_has_icon_experiment", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_photo_progress_bar_show_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        if (StoryOptimizeSwitch.LJII()) {
            return EffectPlatformExtension.LIZLLL();
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_enable_explain_bar", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_enable_top_promotion_append_listlevelstate", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new C1357390lJm(applicationLIZIZ, get$arr$(369), get$arr$(370));
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "barrage_and_bottom_bar_big_font_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return BrandService.INSTANCE.getString(ABManager.getInstance().getStringValue(true, "barrage_story_brandname", 31744, "{social_brand}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_barrage_mode_clean_mode", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_playdata_recreate", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "listen_aweme_playdata_recreate", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "listen_aweme_radio_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1400390mR8 c1400390mR8 = ManualRadioModeExperiment.LIZ;
        C1400390mR8 c1400390mR82 = (C1400390mR8) aBManager.getValueSafely(true, "listen_aweme_manual_audio_mode", 31744, C1400390mR8.class, c1400390mR8);
        if (c1400390mR82 == null) {
            C1400390mR8 c1400390mR83 = ManualRadioModeExperiment.LIZ;
            return c1400390mR8;
        }
        return c1400390mR82;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "lvideo_player_observer_leak_fix", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_explain_bar_show_in_all_tab", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_explain_bar_show_in_other_tab", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new RenamedLruCache(RangesKt___RangesKt.coerceAtMost(((Number) PastMemoryThemeVideoCount.LIZ.getValue()).intValue() * 2, 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_explain_bar_show_under_top_explain", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_memories_enter_infini_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_memories_single_live_as_image", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (C1387540m6P) SettingsManager.getInstance().getValueSafely("hide_toponline_pastmemory_entrance_settings", C1387540m6P.class, HideTopOnLinePastMemorySettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("past_memory_permission_dialog_time_limit", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "memories_player_use_nle", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_flash_back_bottom_ui", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ecom_live_fix_promotion_footer_view_bg_size", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_hide_flash_back_list_view_local_permission", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "flash_back_total_local_count", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_flash_back_theme_video_support_edit", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1387740m6j c1387740m6j = PastMemoryThemeVideoConfig.LIZ;
        C1387740m6j c1387740m6j2 = (C1387740m6j) aBManager.getValueSafely(true, "studio_past_memory_theme_video_config", 31744, C1387740m6j.class, c1387740m6j);
        if (c1387740m6j2 != null) {
            return c1387740m6j2;
        }
        return c1387740m6j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "past_memory_video_count", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "past_memory_video_min_slot_count", 31744, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$416(kotlin.jvm.internal.AFLambdaS327S0000000_29 r3) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.memories.settings.PastMemorySwitch.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "player_thumbnail_white_border"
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS327S0000000_29.invoke$416(kotlin.jvm.internal.AFLambdaS327S0000000_29):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "past_memory_sky_light_aggregate", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ecom_live_fix_promotion_list_update", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        UIConfig ui;
        LaunchConfig launchConfig = MemoriesDataCenter.LJII;
        int i = 0;
        if ((launchConfig != null && (ui = launchConfig.getUi()) != null && ui.getPlayerHideMenu()) || ILAReverseExp.LIZ()) {
            i = 8;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = SmartCDNRankExperiment.LIZ;
        return (SmartCDNRankMLModel) aBManager.getValueSafely(true, "smart_cdn_rank_config", 31744, SmartCDNRankMLModel.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_music_stream_download", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ecom_live_fix_related_promotion_list_update", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("adapter_accessible_seek_player", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1369990le6 c1369990le6 = new C1369990le6();
        for (OpenVideoTab data : OpenVideoTab.values()) {
            Intrinsics.checkNotNullParameter(data, "data");
            ((ArrayList) c1369990le6.LIZ).add(data);
        }
        return c1369990le6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_activity_oom_access_stack_upload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pad_enable_enterprise_rotate_experiment", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_bottom_tab_per_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_old_explain_bar_show_in_other_tab", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "pad_cast_sink_enable", 31744, 0) != 1 || !IPadCommonServiceDelegate.INSTANCE.LJII()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_cast_sink_enable", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_tools_dynamic_payload_adjust", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_tools_dynamic_payload_sub_title", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "playlet_ad_prefetch", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (ReCreationPlayletReportApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(ReCreationPlayletReportApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_promotion_list_other_tab_show_top_explain_card", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return (C1396010mK4) SettingsManager.getInstance().getValueSafely("tools_ai_creation_lora_ugc_big_network_images", C1396010mK4.class, AICreationUgcLoraBigNetworkImages.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_refactor_multi_mode_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "beauty_refactor_memory_leak_bugfix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "camera_ui_unify_v1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_creation_model_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_disable_beauty_meta_data", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_beauty_fix_ilasdk_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1385740m3V c1385740m3V = EditPageAddBeauty.LIZ;
        C1385740m3V c1385740m3V2 = (C1385740m3V) aBManager.getValueSafely(true, "edit_page_add_beauty", 31744, C1385740m3V.class, c1385740m3V);
        if (c1385740m3V2 != null) {
            return c1385740m3V2;
        }
        return c1385740m3V;
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "panel_enable_delete_custom_sticker", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "editor_sticker_panel_access_IM_sticker", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_brush_edit_magnifier_view", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_brush_popwindow_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_editor_recently_used_stickers_filter", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_effect_ready_check_skip_lru", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_video_template_proceed_edit_fix_3250", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ecom_live_route_new", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "filter_add_show_tracker", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_sticker_panel_force_image_panel", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1396470mKo c1396470mKo = MomentStylePublisherBottomButtonColor.LIZ;
        C1396470mKo c1396470mKo2 = (C1396470mKo) settingsManager.getValueSafely("moment_mini_bottom_button_color", C1396470mKo.class, c1396470mKo);
        if (c1396470mKo2 != null) {
            return c1396470mKo2;
        }
        return c1396470mKo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_brush_edit_fold_photo_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "past_memory_fix_memory", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pinch_canvas_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "quick_switch_edit_multi_material_opti_ui_remember_play_status", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "quick_switch_edit_multi_material_opti_ui_scroll", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "quick_switch_edit_multi_material_opti_ui_show_footer", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_new_navigation_bar", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_camera_specifications_record_side_bar", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_template_sticker_transform_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_nita_view_get_failed", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_sc_fix_view_margin_top", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_sync_loading_time", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_ai_creation_lora_ugc_sync_loading_animation_duration", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "tools_loading_template_interval_aigc", 31744, 150));
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "unified_prompt_text_ui", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "video_cover_editor_text_template_history", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_cover_edit_use_pixel_template_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "infini_publish_exp_opt_no_net_work_check_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "perf_fix_text_sticker_editor_show_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_back_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = SearchBackOneStepBlockPageSettings.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "search_back_one_step_block_page", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = SearchBackOneStepBlockPageSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_back_one_step_enable_common", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_back_one_step_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = SearchBackOneStepMiddlePageSettings.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "search_back_one_step_middle_page", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = SearchBackOneStepMiddlePageSettings.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_back_press_enable", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disk_trace_deep_value", 31744, 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ImCameraToolbarUiSetting.ConfigDataList configDataList = ImCameraToolbarUiSetting.DEFAULT;
        ImCameraToolbarUiSetting.ConfigDataList configDataList2 = (ImCameraToolbarUiSetting.ConfigDataList) settingsManager.getValueSafely("im_camera_toolbar_margin_setting", ImCameraToolbarUiSetting.ConfigDataList.class, configDataList);
        if (configDataList2 != null) {
            return configDataList2;
        }
        return configDataList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_create_friends_daily_publish_shoot_way_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z;
        UlikeParams ulikeParams = (UlikeParams) SettingsManager.getInstance().getValueSafely("ulike_params", UlikeParams.class, null);
        if (ulikeParams != null) {
            z = ulikeParams.enableBeautySharpen;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        float f;
        UlikeParams ulikeParams = (UlikeParams) SettingsManager.getInstance().getValueSafely("ulike_params", UlikeParams.class, null);
        if (ulikeParams != null) {
            f = ulikeParams.ulikeSharpenDefaultValue;
        } else {
            f = 0.05f;
        }
        return Float.valueOf(f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (CoverDiagnoseApi) CreativeNetworkFactory.LIZ(strLIZIZ, CoverDiagnoseApi.class, 1505, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "publish_title_error_correction_request_delay_experiment", 31744, 500L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_user_mount_anchor_to_history_items", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_payment_vip_watch_iap_free", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_payment_settings_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "publish_preview_time_view_style", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_clear_authkey_cache_after_upgrade", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        return (SubtitleApi) CreativeNetworkFactory.LIZ(strLIZIZ, SubtitleApi.class, 1106, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStyleDialogService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStylePopoverService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IAVInitialIzerConfigProviderService iAVInitialIzerConfigProviderService = (IAVInitialIzerConfigProviderService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IAVInitialIzerConfigProviderService.class));
        if (iAVInitialIzerConfigProviderService != null) {
            return iAVInitialIzerConfigProviderService.getICreativeStyleToastService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "flame_notice_button_style", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_danmaku_own_posted", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "global_popup_switch", 31744, 0);
        Lazy lazy = GlobalPopupExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1397040mLj c1397040mLj = StoryTabMomentMigrateBannerConfig.LIZ;
        C1397040mLj c1397040mLj2 = (C1397040mLj) settingsManager.getValueSafely("story_tab_moment_migrate_banner", C1397040mLj.class, c1397040mLj);
        if (c1397040mLj2 != null) {
            return c1397040mLj2;
        }
        return c1397040mLj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        INowCameraComponentService nowComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService == null || (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) == null || (nowComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService()) == null) {
            return null;
        }
        nowComponentService.LIZ();
        return MomentPublishManager.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_atmosphere_opt_switch", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1357390lJm(UiExtKt.LJI(), get$arr$(590), get$arr$(591));
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "dynamic_template_apply_tip_style", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_aigc_template_support_async", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_process_template_hide_loading_when_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "toolbar_optim_toolbar_fading_edge_length", 31744, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "toolbar_show_auto_mob_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "toolbar_show_auto_mob_ratio", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disk_tracing_open", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_adjustment_apply_all_bug", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        CreativeAIEnhanceConfig creativeAIEnhanceConfig = AIEnhanceSwitch.LIZ;
        CreativeAIEnhanceConfig creativeAIEnhanceConfig2 = (CreativeAIEnhanceConfig) aBManager.getValueSafely(true, "edit_ai_enhance_config", 31744, CreativeAIEnhanceConfig.class, creativeAIEnhanceConfig);
        if (creativeAIEnhanceConfig2 == null) {
            CreativeAIEnhanceConfig creativeAIEnhanceConfig3 = AIEnhanceSwitch.LIZ;
            return creativeAIEnhanceConfig;
        }
        return creativeAIEnhanceConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1373580ljt(true, false, 0, 0, ToolsSeekBarState.Action.VIDEO_CHANGE, false, false, TuplesKt.to(0, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1396290mKW[] c1396290mKWArr = C1396330mKa.LIZ;
        C1396290mKW[] c1396290mKWArr2 = (C1396290mKW[]) settingsManager.getValueSafely("studio_brush_paint_strokeWidth", C1396290mKW[].class, c1396290mKWArr);
        if (c1396290mKWArr2 != null) {
            return c1396290mKWArr2;
        }
        return c1396290mKWArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "open_config_deconstruct_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "editkit_mode_change_optimized", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_enable_slides_template_pinch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf((int) ((((Number) AICreationPropCoverExportWidth.LIZ.getValue()).intValue() * 4) / 3.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_prop_cover_export_width", 450));
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(((Number) AICreationPropCoverExportWidth.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_enable_enter_room_preload_resource", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        CreativeEditEraseConfig creativeEditEraseConfig = EditEraseSwitch.LIZ;
        CreativeEditEraseConfig creativeEditEraseConfig2 = (CreativeEditEraseConfig) aBManager.getValueSafely(true, "creative_edit_erase_switch", 31744, CreativeEditEraseConfig.class, creativeEditEraseConfig);
        if (creativeEditEraseConfig2 == null) {
            CreativeEditEraseConfig creativeEditEraseConfig3 = EditEraseSwitch.LIZ;
            return creativeEditEraseConfig;
        }
        return creativeEditEraseConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_enable_promotion_track", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "one_click_film_panel_preload_count", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "tool_theme_video_support_template", 31744, 0);
        Lazy lazy = ToolThemeVideoSupportTemplate.LIZ;
        if (intValue <= 0 || !CreateEnableTemplate.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "tool_theme_video_support_template", 31744, 0);
        Lazy lazy = ToolThemeVideoSupportTemplate.LIZ;
        if (intValue != 1 || !CreateEnableTemplate.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "tool_theme_video_support_template", 31744, 0);
        Lazy lazy = ToolThemeVideoSupportTemplate.LIZ;
        if (intValue != 2 || !CreateEnableTemplate.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multi_photo_one_click_film_slide_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_event_attribution_params_upload", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "disk_tracing_native_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_fix_promotion_card_label", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_publish_preview_progress_missing", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "try_fix_get_duration_npe", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_fix_related_info", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1374200lkt c1374200lkt = SelectAudioTrackSubtitles.LIZ;
        C1374200lkt c1374200lkt2 = (C1374200lkt) aBManager.getValueSafely(true, "select_audio_track_subtitles", 31744, C1374200lkt.class, c1374200lkt);
        if (c1374200lkt2 == null) {
            C1374200lkt c1374200lkt3 = SelectAudioTrackSubtitles.LIZ;
            return c1374200lkt;
        }
        return c1374200lkt2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_fix_tag_countdown_gone", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "quick_switch_edit_default_open_thumbs", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_quick_switch_memories_crash", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z;
        if (((Number) ProgressThumbSRExp.LIZ.getValue()).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$729(kotlin.jvm.internal.AFLambdaS327S0000000_29 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.video.experiment.ProgressThumbSRExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            if (r1 == 0) goto L14
            r0 = 1
            if (r1 == r0) goto L15
            r0 = 2
            if (r1 == r0) goto L15
        L14:
            r0 = -1
        L15:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS327S0000000_29.invoke$729(kotlin.jvm.internal.AFLambdaS327S0000000_29):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "progress_thumb_sr_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "sim_radar_scalpel_log_enabled_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "progress_loading_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "horizontal_slide_card_intercept_optimize", 31744, 0);
        Lazy lazy = HorizontalSlideCardInterceptOptimize.LIZ;
        if (intValue != 1 || !NewHubbleHomePageSearchPlan.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "x_search_list_override_can_scroll_horizontally", 31744, 0);
        Lazy lazy = XSearchListOverrideCanScrollHorizontally.LIZ;
        if (intValue != 1 || !NewHubbleHomePageSearchPlan.LIZ()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_jumpdispatcher_oom_fix", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return C1795780wir.LIZ().getCommonService().LIZ(CukaieManifest.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_generic_effect_panel_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "edit_generic_effect_prefetch_count", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "edit_generic_effect_panel_side_bar_show_slide", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "support_edit_effect_music_exclude_bgm", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ABManager aBManager = ABManager.getInstance();
        C1374820llt c1374820llt = GenericEffectPanelDragExperiment.LIZ;
        C1374820llt c1374820llt2 = (C1374820llt) aBManager.getValueSafely(true, "tools_edit_generic_effect_panel_drag_config", 31744, C1374820llt.class, c1374820llt);
        if (c1374820llt2 != null) {
            return c1374820llt2;
        }
        return c1374820llt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "generic_template_shoot_reuse_save_frames", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        VQEvaluationScreenModel screenShotModel;
        VQEvaluationModel vQEvaluationModel = C528010KgW.LIZ;
        if (vQEvaluationModel == null || (screenShotModel = vQEvaluationModel.getScreenShotModel()) == null) {
            return null;
        }
        return new VQEvaluationScreenShot(screenShotModel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$761(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "text_editor_text_align_mode_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$765(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, AFLambdaS387S0000000_29.get$arr$(436));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = true;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_list_card_tag_sdk_cache", 1);
        if (num == null || num.intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$770(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf((int) ((((Number) AICreationPropCoverShowWidth.LIZ.getValue()).intValue() * 4) / 3.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$771(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("tools_ai_creation_prop_cover_show_width", 300));
    }

    public static /* bridge */ /* synthetic */ Object invoke$772(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(((Number) AICreationPropCoverShowWidth.LIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_list_header_extra_padding_enable", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disk_trace_event_size", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        boolean z = false;
        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_opt_ec_tag_perf", 0);
        if (num != null && num.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "disk_usage_event_size", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Lazy lazy = C2RecPreviewDiskCacheExp.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Map<String, C963800b4x> map = DoubleCameraController.LIZIZ;
        return new Rect(DoubleCameraController.LIZJ[0].intValue(), DoubleCameraController.LIZJ[1].intValue(), DoubleCameraController.LIZJ[2].intValue(), DoubleCameraController.LIZJ[3].intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        if (!AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId()) && ((C1376760lp1) ABHlgF2fConfigExperiment.LIZIZ.getValue()).LIZ()) {
            return C1150060fvN.LIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1400180mQn c1400180mQn = CompilationPlayFinishSettings.LIZ;
            C1400180mQn c1400180mQn2 = (C1400180mQn) settingsManager.getValueSafely("compilation_play_finish_strategy_time", C1400180mQn.class, c1400180mQn);
            if (c1400180mQn2 != null) {
                return c1400180mQn2;
            }
            return c1400180mQn;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.set1.CompilationPlayFinishSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return CompilationPlayFinishSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#EEEDE6", "#E7E0D4", "#EBCABE", "#E8D0D3", "#D4CBE7", "#DBE6D3", "#D3D4B5", "#AFBAB1", "#D0D3D8", "#D7B981", "#858A7F", "#9D90A4", "#8484A0", "#676770"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new C1357380lJl(applicationLIZIZ, get$arr$(358), get$arr$(359), get$arr$(360));
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(363);
        C1357360lJj c1357360lJjLIZ = DefaultInfoStickerRepositoryFactoryKt.LIZ(get$arr$(364), get$arr$(365), AFLambdaS305S0000000_9.get$arr$(297), get$arr$(366), AFLambdaS305S0000000_9.get$arr$(298));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357360lJjLIZ.LIZJ = provider;
        return c1357360lJjLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1373200ljH(true, false, 0, 0, ToolsSeekBarState.Action.VIDEO_CHANGE, false, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1387570m6S[] c1387570m6SArr = FlashbackDayDenyList.LIZ;
            C1387570m6S[] c1387570m6SArr2 = (C1387570m6S[]) aBManager.getValueSafely(true, "studio_memories_date_deny_list", 31744, C1387570m6S[].class, c1387570m6SArr);
            if (c1387570m6SArr2 != null) {
                return c1387570m6SArr2;
            }
            return c1387570m6SArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.set1.FlashbackDayDenyList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return FlashbackDayDenyList.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(562);
        C1357370lJk c1357370lJkLIZ = DefaultInfoStickerNewRepositoryFactoryKt.LIZ(UiExtKt.LJI(), get$arr$(563), get$arr$(564), get$arr$(565), get$arr$(566), get$arr$(567));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357370lJkLIZ.LIZLLL = provider;
        return c1357370lJkLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(570);
        C1357370lJk c1357370lJkLIZ = DefaultInfoStickerNewRepositoryFactoryKt.LIZ(UiExtKt.LJI(), get$arr$(571), get$arr$(572), get$arr$(573), get$arr$(574), get$arr$(575));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357370lJkLIZ.LIZLLL = provider;
        return c1357370lJkLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return new C1357380lJl(UiExtKt.LJI(), get$arr$(578), get$arr$(579), get$arr$(580));
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        return DefaultInfoStickerRepositoryFactoryKt.LIZ(get$arr$(583), get$arr$(584), get$arr$(585), get$arr$(586), get$arr$(587));
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        String strCardPopupStrategyConfig = EComABUtils.cardPopupStrategyConfig();
        if (strCardPopupStrategyConfig != null && strCardPopupStrategyConfig.length() > 0) {
            try {
                return (ExplainCardPopStrategyConfig) new Gson().fromJson(strCardPopupStrategyConfig, ExplainCardPopStrategyConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ab.ECLiveABUtils$EC_LIVE_CARD_POPUP_STRATEGY$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$775(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C1358040lKp c1358040lKp = new C1358040lKp(get$arr$(773), get$arr$(774));
        return new DefaultLegacyInfoStickerRepository(new C413510G3e(c1358040lKp.LIZ, c1358040lKp.LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        String liveListStreamOptConfig = EComABUtils.getLiveListStreamOptConfig();
        if (liveListStreamOptConfig != null && liveListStreamOptConfig.length() > 0) {
            try {
                return (LivePromotionListStreamOptConfig) GsonUtil.fromJson(liveListStreamOptConfig, LivePromotionListStreamOptConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ab.ECLiveABUtils$EC_LIVE_LIST_STREAM_OPT$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        String localClassName;
        String localClassName2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppBackground, ActivityStack.getTopActivity()?.localClassName =");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            localClassName = topActivity.getLocalClassName();
        } else {
            localClassName = null;
        }
        sb.append(localClassName);
        C1822560xQ3.LIZLLL(xrRtcLogger, StringBuilderCache.release(sb), null, null, 6);
        Activity topActivity2 = ActivityStack.getTopActivity();
        if (topActivity2 != null) {
            localClassName2 = topActivity2.getLocalClassName();
        } else {
            localClassName2 = null;
        }
        if (Intrinsics.areEqual(localClassName2, Reflection.getOrCreateKotlinClass(XrAvCallActivity.class).getQualifiedName())) {
            ActivityStack.getTopActivity().finish();
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, "onAppBackground, showFeedShareFloatWindow, hasEnteringFeedShareScene", null, null, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(339);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C1357370lJk c1357370lJkLIZ = DefaultInfoStickerNewRepositoryFactoryKt.LIZ(applicationLIZIZ, get$arr$(340), get$arr$(341), AFLambdaS305S0000000_9.get$arr$(291), get$arr$(342), AFLambdaS305S0000000_9.get$arr$(292));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357370lJkLIZ.LIZLLL = provider;
        return c1357370lJkLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(346);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C1357370lJk c1357370lJkLIZ = DefaultInfoStickerNewRepositoryFactoryKt.LIZ(applicationLIZIZ, get$arr$(347), get$arr$(348), AFLambdaS305S0000000_9.get$arr$(293), get$arr$(349), AFLambdaS305S0000000_9.get$arr$(294));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357370lJkLIZ.LIZLLL = provider;
        return c1357370lJkLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        AFLambdaS327S0000000_29 provider = get$arr$(352);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C1357370lJk c1357370lJkLIZ = DefaultInfoStickerNewRepositoryFactoryKt.LIZ(applicationLIZIZ, get$arr$(353), get$arr$(354), AFLambdaS305S0000000_9.get$arr$(295), get$arr$(355), AFLambdaS305S0000000_9.get$arr$(296));
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1357370lJkLIZ.LIZLLL = provider;
        return c1357370lJkLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        BeautyContext beautyContext = BeautyContext.INSTANCE;
        beautyContext.setContext(C2268221DjV.LIZIZ());
        beautyContext.setIsMBeautyMode(false);
        beautyContext.setUseMInstantBeauty(false);
        beautyContext.setIsInDouyinRegion(true);
        beautyContext.setBeautificationMode(C2268221DjV.LIZ().LJIJJLI().getBeautificationMode(0));
        beautyContext.setClearBeautyGenderRecognize(C2268221DjV.LIZ().LJIJJLI().getBeautyClearFemaleRecognize(false));
        beautyContext.setUlikeAVSetting(new InterfaceC1394080mGx() { // from class: X.0mGl
            public final AVPreferences LIZ = C2268221DjV.LIZ().LJIJJLI();

            @Override // X.InterfaceC1394080mGx
            public final void LIZ() {
            }
        });
        beautyContext.setStoreFullDialog(new InterfaceC1392390mEE() { // from class: X.0mGn
            @Override // X.InterfaceC1392390mEE
            public final void showStorageFullDialog() {
                StorageManagerService.LIZ().showStorageFullDialog();
            }
        });
        beautyContext.setUseComposer(new InterfaceC1394270mHG() { // from class: X.0TG8
            @Override // X.InterfaceC1394270mHG
            public final boolean LIZ() {
                return C0RR2.LIZ;
            }
        });
        beautyContext.setEnableQuickShootExperiment(false);
        beautyContext.setBeautyDataMonitor(new InterfaceC1370620lf7() { // from class: com.ss.android.ugc.aweme.shortvideo.beauty.RecordBeautyComponentFactoryKt$createBeautyComponent$contextSetup$1$4
            @Override // X.InterfaceC1370620lf7
            public final void catchException(Exception throwable) {
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                CrashlyticsWrapper.logException(throwable);
            }

            @Override // X.InterfaceC1370620lf7
            public final void LIZ(String serviceName, final HashMap<String, String> params) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(params, "params");
                CreativeMonitorExperiment.LJII(serviceName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.beauty.RecordBeautyComponentFactoryKt$createBeautyComponent$contextSetup$1$4$monitorDataEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) params);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        beautyContext.setUseBeautyUiRefactor(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C2268221DjV.LIZ().getSummonFriendService().getClass();
        List listLIZ = C1279710jIU.LIZ(IMProxy.get().getContactService().LJIILIIL("ExcludeSearchViewModel-allFollowingUserList"));
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!Intrinsics.areEqual(((User) next).getUid(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        C2268221DjV.LIZ().getSummonFriendService().getClass();
        List listLIZ = C1279710jIU.LIZ(IMProxy.get().getContactService().LJIILIIL("AtFriendsViewModel-allFollowingFriends"));
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!Intrinsics.areEqual(((User) next).getUid(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        ADVEditorSupportEffect.LIZ.getClass();
        String strLJIIIIZZ = ADVEditorSupportEffect.LIZ().LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "gaobiantexiao";
        }
        return new C0G77(strLJIIIIZZ, true, false, false, ADVEditorSupportEffect.LIZ().LJIIJ(), null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -20, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) {
        VQEvaluationPublishModel publishModel;
        VQEvaluationModel vQEvaluationModel = C528010KgW.LIZ;
        if (vQEvaluationModel != null && (publishModel = vQEvaluationModel.getPublishModel()) != null) {
            VQEvaluationResultModel resultModel = publishModel.getResultModel();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(publishModel.getOutputPath()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(resultModel.getFinishTagPath()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(resultModel.getFailInfoPath()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(resultModel.getSuccessInfoPath()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS327S0000000_29 aFLambdaS327S0000000_29) throws Throwable {
        boolean z;
        String str;
        String string;
        StringBuilder sb;
        InputStream inputStreamOpen;
        BufferedReader bufferedReader;
        if (C1376510loc.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return C1376510loc.LIZ;
        }
        C445900HTt c445900HTt = C445900HTt.LIZ;
        Context context = C765500Tth.LIZIZ();
        if (AIEnhanceSwitch.LIZ().getUseC1500Alg()) {
            str = "creative_dynamic_js/smart_optimize_c1500.js";
        } else {
            str = "creative_dynamic_js/smart_optimize.js";
        }
        c445900HTt.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            sb = new StringBuilder();
            inputStreamOpen = context.getAssets().open(str);
            Throwable th = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.cov.uti.ass10", "reaass1con2", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.uti.ass10", "reaass1con2", "java/io/IOException", ProfileManager.VERSION);
            string = "";
        }
        try {
            Iterator<String> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\n");
            }
            CloseableKt.closeFinally(bufferedReader, null);
            CloseableKt.closeFinally(inputStreamOpen, null);
            string = sb.toString();
            Intrinsics.checkNotNull(string);
            C1376510loc.LIZ = string;
            return string;
        } finally {
            th = th;
        }
    }
}
