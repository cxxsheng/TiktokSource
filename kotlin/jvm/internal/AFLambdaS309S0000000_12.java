package kotlin.jvm.internal;

import X.AbstractC753930Tb2;
import X.C099P;
import X.C0A97;
import X.C0JX7;
import X.C0KKE;
import X.C0KKF;
import X.C0KKG;
import X.C0KNV;
import X.C0L1A;
import X.C0L2Z;
import X.C0L76;
import X.C0LCH;
import X.C0LCS;
import X.C0LEE;
import X.C0LH3;
import X.C0LHN;
import X.C0LM0;
import X.C0LM9;
import X.C0SZY;
import X.C0U09;
import X.C1200300hEP;
import X.C1226040htv;
import X.C1294300jg1;
import X.C1532150pre;
import X.C15AS;
import X.C1750190vXK;
import X.C1831510xeU;
import X.C1849320y7D;
import X.C1855750yHa;
import X.C1866710yZG;
import X.C19865312hE;
import X.C1DDX;
import X.C1FEY;
import X.C1IIL;
import X.C2065207wF;
import X.C2075507xu;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C23618097d;
import X.C2376081Ht5;
import X.C2382801I9j;
import X.C393660FOv;
import X.C405100Fnl;
import X.C420420GTt;
import X.C430240GnD;
import X.C500380Jd3;
import X.C501350Jec;
import X.C501410Jei;
import X.C501790JfK;
import X.C502670Jgk;
import X.C502680Jgl;
import X.C502690Jgm;
import X.C503230Jhe;
import X.C503310Jhm;
import X.C504700Jk1;
import X.C504710Jk2;
import X.C504720Jk3;
import X.C505030JkY;
import X.C505160Jkl;
import X.C505170Jkm;
import X.C515860K4v;
import X.C518610KFk;
import X.C518620KFl;
import X.C526070KdO;
import X.C526150KdW;
import X.C527330KfQ;
import X.C527600Kfr;
import X.C528800Khn;
import X.C529250KiW;
import X.C529440Kip;
import X.C530200Kk3;
import X.C531120KlX;
import X.C532940KoT;
import X.C533690Kpg;
import X.C534150KqQ;
import X.C534810KrU;
import X.C535330KsK;
import X.C535540Ksf;
import X.C535900KtF;
import X.C539820KzZ;
import X.C542930LAy;
import X.C544140LFp;
import X.C544440LGt;
import X.C706770RhA;
import X.C739390Ssg;
import X.C763250Tq4;
import X.C765500Tth;
import X.InterfaceC1382460lyD;
import X.InterfaceC1703370uJo;
import X.InterfaceC497690JWy;
import X.InterfaceC500130Jce;
import X.InterfaceC521040KOt;
import X.InterfaceC532120Kn9;
import X.InterfaceC534120KqN;
import X.InterfaceC535550Ksg;
import X.InterfaceC538980KyD;
import X.InterfaceC538990KyE;
import X.InterfaceC765020Tsv;
import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.TypedValue;
import androidx.collection.RenamedLruCache;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniAppAction;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.core.GlobalCommandMsgObserver;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MaterialDownloadController;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController;
import com.bytedance.ies.ugc.classroom_host_impl.business.ClassroomHostHomework;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostDownloader;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.websocket.utils.SocketManager;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.wave.core.WaveNode;
import com.example.ug.explore.api.experiment.TaskPageWidgetCommonConfig;
import com.example.ug.explore.api.experiment.TaskPageWidgetCommonSettings;
import com.google.common.base.Throwables;
import com.google.common.cache.CacheBuilder;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.als.livephoto.AbsolutePathAlbumLivePhotoHelper;
import com.ss.android.ugc.aweme.album.als.livephoto.DefaultAlbumLivePhotoHelper;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoDatabase;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt;
import com.ss.android.ugc.aweme.choosemusic.utils.UnPeekLiveData;
import com.ss.android.ugc.aweme.closefriends.impls.MomentMonitorServiceImpl;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParams;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParamsSetting;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentCompressHelper;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayCacheHelper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayLocalCacheExp;
import com.ss.android.ugc.aweme.creation.CameraComposerSettings;
import com.ss.android.ugc.aweme.dmt_integration.typeadapter.BooleanAsIntTypeAdapter;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.experiment.InheritEffectUGCConfig;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.external.PitayaFlashMobRedPacketServiceImpl;
import com.ss.android.ugc.aweme.external.ability.AVInfoServiceImpl;
import com.ss.android.ugc.aweme.external.ability.AVProcessServiceImpl;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.experiment.FeedVerticalColouringExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.CoroutineExtKt;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.im.abtest.ImBallGameScheduleSetting;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.abtest.SpamMsgTextConfig;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.api.ITickleApi;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner.ITransferOwnerApi;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.DiggObserver;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.notification.ImAwemeMsgPushInsertFeedHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupPFPConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.NetworkApi;
import com.ss.android.ugc.aweme.im.sdk.chat.net.ExamReportApi;
import com.ss.android.ugc.aweme.im.sdk.chat.net.download.ResourceUrlApi;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.ImCommunicationMisc;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.core.init.IMInitTaskManager$delayFetchIMConfig$1;
import com.ss.android.ugc.aweme.im.sdk.core.registry.IMTemplateManager;
import com.ss.android.ugc.aweme.im.sdk.core.task.TaskTrigger;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher;
import com.ss.android.ugc.aweme.im.sdk.hello.RecResponseData;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.username.IMUserNameUseSettings;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.BizCellInfoApi;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BusinessSessionStickTopManager;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshEnable;
import com.ss.android.ugc.aweme.im.setting.IMB2CPushRefreshRegisterDelay;
import com.ss.android.ugc.aweme.im.streak.fake.config.IMConsecutiveChatResetConfig;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.services.comment.IDanmakuTestService;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenRequest;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoriesRequest;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPrivateServiceImpl;
import com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesPublishServiceImpl;
import com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig;
import com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import com.ss.android.ugc.aweme.music.collect.CollectMusicManager;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalServiceDefault;
import com.ss.android.ugc.aweme.openplatform.im.OpenPlatformAuthImSchema;
import com.ss.android.ugc.aweme.openplatform.manager.OneActionCheck;
import com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager;
import com.ss.android.ugc.aweme.openplatform.manager.db.OpenPlatformDbHelper;
import com.ss.android.ugc.aweme.openplatform.share.ShareBulletManager;
import com.ss.android.ugc.aweme.openplatform.share.share.PublishCallbackManager;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabApiAwemeSplitExp;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.content.service.LocalLifeServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.ComposerShootWayCheckerSettings;
import com.ss.android.ugc.aweme.property.EditPageGenericTemplateConfig;
import com.ss.android.ugc.aweme.property.GeneralPostDownloadConfig;
import com.ss.android.ugc.aweme.publish.SerialTaskExecutor;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeIgnoreStoragePermissionSetting;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.ExternalServiceDefault;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingData;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.composer.ISearchAiPublishService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.IEffectFetchService;
import com.ss.android.ugc.aweme.services.external.ability.IAbilityService;
import com.ss.android.ugc.aweme.services.external.ability.IOpenPlatformRecordEventService;
import com.ss.android.ugc.aweme.services.external.plugin.IVEPluginService;
import com.ss.android.ugc.aweme.services.share_story.abs.LocalTestShareLiveToDailySetting;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.Style;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.models.LiveShareLayoutInfo;
import com.ss.android.ugc.aweme.services.share_story.new_arch.NonCompileShareTasker;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService;
import com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService;
import com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo;
import com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.share_story.util.ViewTypeAdapter;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.servicimpl.AVMobServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.SmartVideoAnchorServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.TabConfig;
import com.ss.android.ugc.aweme.servicimpl.record.StoryMaskCameraServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.settings.AnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.settings.CouponAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.share_story.ShareStoryServiceImpl;
import com.ss.android.ugc.aweme.share_story.new_arch.task.AuthKeyTask;
import com.ss.android.ugc.aweme.share_story.new_arch.task.CoverGenerateTask;
import com.ss.android.ugc.aweme.share_story.new_arch.task.DataProcessTask;
import com.ss.android.ugc.aweme.share_story.new_arch.task.RemoteConfigTask;
import com.ss.android.ugc.aweme.share_story.new_arch.task.StartShareTask;
import com.ss.android.ugc.aweme.share_story.new_arch.task.WaitClickShareTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingApiRx;
import com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand.ContentUnderstandingApiRxKt;
import com.ss.android.ugc.aweme.shortvideo.ui.EditDraftIntentKtxKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraSchemeForbidToRecordSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextBackgroundSetting;
import com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.draft.utils.CanvasVideoDataUpdateAdapter;
import com.ss.android.ugc.aweme.tools.draft.utils.InfiniDraftDeserializer;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateBaseCustomInfoProvider;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatApi;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateSocialInfoHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateWeatherInfoHandler;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.dynamic.api.DynamicRecordServiceImpl;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRecommendApiRx;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRecommendApiRxKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AFLambdaS309S0000000_12 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(563);
    public final int $t;

    public static AFLambdaS309S0000000_12 get$arr$(int i) {
        AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = (AFLambdaS309S0000000_12) arr$.get(i);
        if (aFLambdaS309S0000000_12 != null) {
            return aFLambdaS309S0000000_12;
        }
        arr$.compareAndSet(i, null, new AFLambdaS309S0000000_12(i));
        return (AFLambdaS309S0000000_12) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return PetAIServiceImpl.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return "multi_music";
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C0SZY.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS309S0000000_12(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0KEg
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new DynamicRecordServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new InterfaceC521040KOt() { // from class: X.0L8D
            @Override // X.InterfaceC521040KOt
            public final void LIZ(Intent intent, EditorComposer composer) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(composer, "composer");
                C0L8T.LIZIZ(intent, composer);
            }

            @Override // X.InterfaceC521040KOt
            public final void LIZJ(Intent intent, Creation creation) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(creation, "creation");
                IntentExtKt.putComposerStoryData(intent, creation.getBizData());
            }

            @Override // X.InterfaceC521040KOt
            public final void LJFF(Intent intent, MaterialBindingResponse materialBindingResponse) {
                List<MaterialBindingData> targetDataList;
                InteractStickerStruct flashMobSticker;
                if (materialBindingResponse != null && (targetDataList = materialBindingResponse.getTargetDataList()) != null) {
                    for (MaterialBindingData materialBindingData : targetDataList) {
                        Integer dataType = materialBindingData.getDataType();
                        if (dataType != null && dataType.intValue() == 1 && materialBindingData.getFlashMobSticker() != null && (flashMobSticker = materialBindingData.getFlashMobSticker()) != null && flashMobSticker.flashMobInfo != null && intent != null) {
                            InteractStickerStruct flashMobSticker2 = materialBindingData.getFlashMobSticker();
                            Intrinsics.checkNotNull(flashMobSticker2);
                            IntentExtKt.putQuickFlashSticker(intent, flashMobSticker2);
                        }
                    }
                }
            }

            @Override // X.InterfaceC521040KOt
            public final Object LIZLLL(Context context, VideoComposer videoComposer, Continuation<? super Intent> continuation) {
                return new EditComposerModelParser(context, C0L7N.LIZ(videoComposer), false, 12).LIZ(continuation);
            }

            @Override // X.InterfaceC521040KOt
            public final Intent LIZIZ(Context context, BaseShortVideoContext model, int i, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                return EditDraftIntentKtxKt.LIZ(context, (VideoPublishEditModel) model, i, intent, "CreativeImageEditServiceImpl.gotoImageEditActivity");
            }

            @Override // X.InterfaceC521040KOt
            public final Object LJ(Activity activity, Intent intent, InfiniComposer infiniComposer, EditorComposer editorComposer, DataConfig dataConfig, CompositeDisposable compositeDisposable, String str, ContinuationImpl continuationImpl) {
                Object objLIZ = C0L8T.LIZ(activity, intent, infiniComposer, editorComposer, dataConfig, str, continuationImpl, true);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C23618097d.LIZ(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new PitayaFlashMobRedPacketServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new AVInfoServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new AVProcessServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new AVMobServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ComposerServiceImpl composerServiceImpl = ComposerServiceImpl.LJI;
        return ComposerServiceImpl.LJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new StoryServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("keva_repo_profile_component");
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Rect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ITransform() { // from class: X.0L0R
            @Override // com.bytedance.lighten.core.listener.ITransform
            public final String getKey() {
                return "danmaku_circle_transform";
            }

            @Override // com.bytedance.lighten.core.listener.ITransform
            public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                Intrinsics.checkNotNullParameter(factory, "factory");
                C2293861Ejl.LJIIJJI(srcBitmap);
                BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(C2293861Ejl.LJIIJJI(srcBitmap));
                Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                return bitmapSupplierCreateBitmap;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0LAL
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineExtKt.createCoroutineScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineExtKt.createCoroutineScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_local_cache", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("hot_spot_keva_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MemoryStorageHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return TeaAgent.getServerDeviceId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new InterfaceC1703370uJo() { // from class: X.0Kj8
            public final PetAIServiceImpl LIZ = PetAIServiceImpl.LIZ;

            @Override // X.InterfaceC1703370uJo
            public final boolean LIZJ() {
                return this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1703370uJo
            public final boolean LIZ(Message message) {
                return this.LIZ.LIZ(message);
            }

            @Override // X.InterfaceC1703370uJo
            public final boolean LIZLLL(Conversation conversation) {
                return this.LIZ.LIZLLL(conversation);
            }

            @Override // X.InterfaceC1703370uJo
            public final boolean LJI(Message message) {
                PetAIServiceImpl petAIServiceImpl = this.LIZ;
                petAIServiceImpl.getClass();
                if (message != null && C1709040uSx.LJIIIZ(message) && petAIServiceImpl.LJFF(Long.valueOf(message.getConversationShortId()))) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1703370uJo
            public final C529520Kix LJFF(Long l, String str) {
                if (str != null && l != null) {
                    this.LIZ.getClass();
                    MemoryManagerImpl memoryManagerImplLJII = PetAIServiceImpl.LJII();
                    if (memoryManagerImplLJII != null) {
                        return memoryManagerImplLJII.LJIILIIL(l.longValue(), str);
                    }
                    return null;
                }
                return null;
            }

            @Override // X.InterfaceC1703370uJo
            public final void LJ(Long l, Map<String, String> map) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(map, "map");
                this.LIZ.getClass();
                if (l != null) {
                    l.longValue();
                    long jLongValue = Long.valueOf(((MemoryStorageHelper) PetAIServiceImpl.LIZJ.getValue()).LJII(l.toString(), PlatformAbility.LIZIZ.getAccount().getCurUserId())).longValue();
                    if (jLongValue > 0 && (lValueOf = Long.valueOf(jLongValue)) != null) {
                        ((HashMap) map).put("a:petai_memory_ts", String.valueOf(lValueOf.longValue()));
                    }
                }
            }

            @Override // X.InterfaceC1703370uJo
            public final Observable<UrlModel> LIZIZ(String str, String str2, String str3) {
                return this.LIZ.LIZIZ(str, str2, str3);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new DiggObserver();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new InterfaceC534120KqN() { // from class: X.0Kjs
            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LIZ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                C529980Kjh.LIZIZ(this, str, str2, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onAddMessage(int i, Message message) {
                C529980Kjh.LIZJ(this, i, message);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onClearMessage(String str, boolean z) {
                C529980Kjh.LIZLLL(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onDelMessage(Message message) {
                C529980Kjh.LJ(this, message);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
                C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
                C529980Kjh.LJI(this, message, map, map2);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadFrom(String str) {
                IMessageObserver.CC.$default$onLoadFrom(this, str);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
                IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                C529980Kjh.LJII(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoadOlder(List list) {
                C529980Kjh.LJIIIIZZ(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onLoadOlder(List list, boolean z) {
                C529980Kjh.LJIIIZ(this, list, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onLoading() {
                C529980Kjh.LJIIJ(this);
            }

            @Override // com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onMinIndexUpdated() {
                IMessageObserver.CC.$default$onMinIndexUpdated(this);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
                C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
                C529980Kjh.LJIIL(this, list, i, str);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onRegisterStickObserver(List list) {
                C529980Kjh.LJIILJJIL(this, list);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
                C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                C529980Kjh.LJIILLIIL(this, message, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final /* synthetic */ void onUpdateMessage(List list, int i) {
                C529980Kjh.LJIJ(this, list, i);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
                C529980Kjh.LJIJI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
                C529980Kjh.LJIJJ(this, interfaceC534120KqN);
            }

            @Override // X.InterfaceC534120KqN
            public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
                C529980Kjh.LJIJJLI(this, str, z);
            }

            @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
            public final void onRecallMessage(Message message) {
                if (message != null) {
                    long msgId = message.getMsgId();
                    Map<String, Integer> map = ImAwemeMsgPushInsertFeedHelper.LIZ;
                    LruCache<Long, Message> lruCache = ImAwemeMsgPushInsertFeedHelper.LIZIZ;
                    if (lruCache.get(Long.valueOf(msgId)) != null) {
                        lruCache.put(Long.valueOf(msgId), message);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CopyOnWriteArraySet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C405100Fnl(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return ImSocialEffectSetting.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("im_inner_push_record", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new RenamedLruCache(10);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C530200Kk3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ClassroomHostDownloader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ClassroomHostFilePicker();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Bundle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C1532150pre.LJ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ClassroomHostHomework();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("repo_cloud_album_upload_icon");
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        return CloudAlbumInnerService.LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        return CloudAlbumInnerService.LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        return CloudAlbumInnerService.LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        return CloudAlbumInnerService.LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C528800Khn(null, 1, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.emptyMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return ApplicationHolder.getApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return EcFileUtils.LIZJ(EcFileUtils.WorkspaceDir.SDK);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("repo_cloud_album");
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        return CloudAlbumInnerService.LJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MaterialDownloadController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MemoriesPrivateServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MemoriesPublishServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MediaDownloadController();
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(AnnualMemoryDataUtil.LIZJ, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("DailyMixLocalDataStore");
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("ug_cold_launch_data_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CollectMusicManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C533690Kpg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new OpenPlatformAuthImSchema();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C099P();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new OpenIdToUidManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C504700Jk1(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ShareBulletManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GsonUtil.getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C0LEE.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new PublishCallbackManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MediaContentHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C504710Jk2(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CloudAlbumServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C501790JfK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new GeneralPostServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new LocalLifeServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new IOpenPlatformRecordEventService() { // from class: X.0JeM
            @Override // com.ss.android.ugc.aweme.services.external.ability.IOpenPlatformRecordEventService
            public final void postOpenPlatformEvent(C683740Ql7 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                EventBusWrapper.post(event);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ShareStoryServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new SmartVideoAnchorServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new VideoComposerServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C504720Jk3(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C0LM9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new SocketManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return 1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new SerialTaskExecutor(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C503310Jhm();
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ExternalServiceDefault();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("smart_video_anchor_guide_keva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C535330KsK();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new StoryMaskCameraServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("miniapp_widget_keva_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new SharePipeline();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new IDynamicLayoutService() { // from class: X.0U08
            @Override // com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService
            public final Flow<DynamicLayout> getFeedShareLayout(Context context, final Aweme aweme, final Pair<Float, Float> contentSize, final String str) {
                Number numberValueOf;
                List<String> urlList;
                String str2;
                UrlModel avatarThumb;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(contentSize, "contentSize");
                if (contentSize.getFirst().floatValue() / contentSize.getSecond().floatValue() < 0.75f) {
                    numberValueOf = Float.valueOf(UIUtils.dip2Px(30.0f));
                } else {
                    numberValueOf = 0;
                }
                final Flow[] flowArr = new Flow[4];
                User author = aweme.getAuthor();
                if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                    urlList = avatarThumb.getUrlList();
                } else {
                    urlList = null;
                }
                flowArr[0] = ShareStoryFlowsKt.downloadImageFlow(context, urlList);
                flowArr[1] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3a);
                flowArr[2] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3c);
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                flowArr[3] = C763250Tq4.LIZ(numberValueOf.intValue(), context, str2);
                return new Flow<DynamicLayout>() { // from class: com.ss.android.ugc.aweme.share_story.feed.FeedShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.feed.FeedShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1$3", f = "FeedShareDynamicLayoutPresenter.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.share_story.feed.FeedShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super DynamicLayout>, Object[], Continuation<? super Unit>, Object> {
                        public final /* synthetic */ Aweme $aweme$inlined;
                        public final /* synthetic */ Pair $contentSize$inlined;
                        public final /* synthetic */ String $postscript$inlined;
                        public /* synthetic */ Object L$0;
                        public /* synthetic */ Object L$1;
                        public int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(Continuation continuation, Aweme aweme, String str, Pair pair) {
                            super(3, continuation);
                            this.$aweme$inlined = aweme;
                            this.$postscript$inlined = str;
                            this.$contentSize$inlined = pair;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super DynamicLayout> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$aweme$inlined, this.$postscript$inlined, this.$contentSize$inlined);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = objArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            DynamicLayout dynamicLayout;
                            View viewFindViewById;
                            Constraints constraints;
                            Align top;
                            float fFloatValue;
                            Float fBoxFloat;
                            Float width;
                            String nickname;
                            Object next;
                            String uri;
                            UrlModel avatarThumb;
                            UrlModel avatarThumb2;
                            List<String> urlList;
                            UrlModel avatarLarger;
                            List<String> urlList2;
                            UrlModel avatarMedium;
                            List<String> urlList3;
                            UrlModel avatarThumb3;
                            List<String> urlList4;
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            int i2 = 1;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                FlowCollector flowCollector = (FlowCollector) this.L$0;
                                Object[] objArr = (Object[]) this.L$1;
                                Object obj2 = objArr[0];
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo");
                                String path = ((ImageInfo) obj2).getPath();
                                Object obj3 = objArr[1];
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj3;
                                Object obj4 = objArr[2];
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) obj4;
                                Object obj5 = objArr[3];
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.PostscriptPngInfo");
                                C393660FOv c393660FOv = (C393660FOv) obj5;
                                String strLJIL = ToolsExternalBusinessServiceImpl.LJJJJZI().LJIL();
                                String str3 = null;
                                if (strLJIL != null) {
                                    dynamicLayout = SerializerUtilKt.toDynamicLayout(strLJIL);
                                    if (dynamicLayout != null) {
                                        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserPortrait");
                                        String str4 = "";
                                        if (imageView != null) {
                                            imageView.setUrl(path);
                                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                                            User author = this.$aweme$inlined.getAuthor();
                                            if (author != null && (avatarThumb3 = author.getAvatarThumb()) != null && (urlList4 = avatarThumb3.getUrlList()) != null) {
                                                Boxing.boxBoolean(linkedHashSet.addAll(urlList4));
                                            }
                                            User author2 = this.$aweme$inlined.getAuthor();
                                            if (author2 != null && (avatarMedium = author2.getAvatarMedium()) != null && (urlList3 = avatarMedium.getUrlList()) != null) {
                                                Boxing.boxBoolean(linkedHashSet.addAll(urlList3));
                                            }
                                            User author3 = this.$aweme$inlined.getAuthor();
                                            if (author3 != null && (avatarLarger = author3.getAvatarLarger()) != null && (urlList2 = avatarLarger.getUrlList()) != null) {
                                                linkedHashSet.addAll(urlList2);
                                            }
                                            Iterator it = linkedHashSet.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    next = it.next();
                                                    String str5 = (String) next;
                                                    if (StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) "jpeg", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) "png", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str5, (CharSequence) "jpg", false, 2, (Object) null)) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            String str6 = (String) next;
                                            if (str6 == null) {
                                                User author4 = this.$aweme$inlined.getAuthor();
                                                if (author4 != null && (avatarThumb2 = author4.getAvatarThumb()) != null && (urlList = avatarThumb2.getUrlList()) != null) {
                                                    str3 = (String) CollectionsKt___CollectionsKt.last((List) urlList);
                                                }
                                            } else {
                                                str3 = str6;
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("urs://url_resource?http_url=");
                                            sb.append(str3);
                                            ImageViewExtraExtKt.setURI(imageView, StringBuilderCache.release(sb));
                                            User author5 = this.$aweme$inlined.getAuthor();
                                            if (author5 == null || (avatarThumb = author5.getAvatarThumb()) == null || (uri = avatarThumb.getUri()) == null) {
                                                uri = "";
                                            }
                                            ImageViewExtraExtKt.setUniqueId(imageView, uri);
                                        }
                                        ImageView imageView2 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "shareIcon");
                                        if (imageView2 != null) {
                                            imageView2.setUrl(str);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("tos://");
                                            sb2.append("tos-cn-v-0000c2367/oUfs7QEWNEEAnABlhCWFPC4EE6DAH7E0eAf5xb");
                                            ImageViewExtraExtKt.setURI(imageView2, StringBuilderCache.release(sb2));
                                        }
                                        ImageView imageView3 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderImage");
                                        if (imageView3 != null) {
                                            imageView3.setUrl(str2);
                                        }
                                        TextView textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserName");
                                        if (textView != null) {
                                            User author6 = this.$aweme$inlined.getAuthor();
                                            if (author6 == null || (nickname = author6.getNickname()) == null) {
                                                nickname = "";
                                            }
                                            textView.setContent(nickname);
                                        }
                                        ImageView imageView4 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
                                        float fFloatValue2 = 0.0f;
                                        if (imageView4 != null) {
                                            String str7 = c393660FOv.LIZIZ;
                                            if (str7 != null) {
                                                str4 = str7;
                                            }
                                            imageView4.setUrl(str4);
                                            String str8 = this.$postscript$inlined;
                                            if (str8 != null) {
                                                ImageViewExtraExtKt.setPostscript(imageView4, str8);
                                            }
                                            Constraints constraints2 = imageView4.getConstraints();
                                            if (constraints2 != null) {
                                                if (imageView4.getUrl().length() == 0) {
                                                    fBoxFloat = Boxing.boxFloat(0.0f);
                                                } else {
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageView4.getUrl(), options);
                                                    Constraints constraints3 = imageView4.getConstraints();
                                                    if (constraints3 != null && (width = constraints3.getWidth()) != null) {
                                                        fFloatValue = width.floatValue();
                                                    } else {
                                                        fFloatValue = 0.0f;
                                                    }
                                                    fBoxFloat = Boxing.boxFloat(fFloatValue * (options.outHeight / options.outWidth) * 0.5625f);
                                                }
                                                constraints2.setHeight(fBoxFloat);
                                            }
                                        }
                                        String str9 = this.$postscript$inlined;
                                        if (str9 != null && !StringsKt__StringsKt.isBlank(str9) && (viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer")) != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                                            top.setOffset(Boxing.boxFloat(-100.0f));
                                        }
                                        View viewFindViewById2 = DynamicLayoutExtKt.findViewById(dynamicLayout, "mainShareContent");
                                        if (viewFindViewById2 != null) {
                                            float fFloatValue3 = ((Number) this.$contentSize$inlined.getFirst()).floatValue();
                                            float fFloatValue4 = ((Number) this.$contentSize$inlined.getSecond()).floatValue();
                                            Style style = viewFindViewById2.getStyle();
                                            if (style != null) {
                                                style.setOriginalWidth(Boxing.boxFloat(1.0f));
                                                style.setOriginalHeight(Boxing.boxFloat((fFloatValue4 * 0.5625f) / fFloatValue3));
                                            }
                                            Constraints constraints4 = viewFindViewById2.getConstraints();
                                            if (constraints4 != null) {
                                                float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(fFloatValue4, fFloatValue3 / 0.5625f) * 0.5625f) / fFloatValue3;
                                                Float width2 = constraints4.getWidth();
                                                if (width2 != null) {
                                                    fFloatValue2 = width2.floatValue();
                                                }
                                                constraints4.setHeight(Boxing.boxFloat(fFloatValue2 * fCoerceAtMost));
                                            }
                                        }
                                        Integer num = c393660FOv.LIZ;
                                        if (num != null) {
                                            C763250Tq4.LIZIZ(dynamicLayout, num.intValue(), AFLambdaS316S0000000_18.get$arr$(385));
                                        }
                                        i2 = 1;
                                    }
                                } else {
                                    dynamicLayout = null;
                                }
                                this.label = i2;
                                if (flowCollector.emit(dynamicLayout, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super DynamicLayout> flowCollector, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new ALambdaS849S0100000_18(flowArr2, 37), new AnonymousClass3(null, aweme, str, contentSize), continuation);
                        if (objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCombineInternal;
                        }
                        return Unit.INSTANCE;
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService
            public final Flow<DynamicLayout> getLiveShareLayout(Context context, final LiveShareLayoutInfo info, Pair<Float, Float> contentSize, final String str) {
                Number numberValueOf;
                String str2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(contentSize, "contentSize");
                final float fFloatValue = contentSize.getFirst().floatValue();
                final float fFloatValue2 = contentSize.getSecond().floatValue();
                if (fFloatValue / fFloatValue2 < 0.75f) {
                    numberValueOf = Float.valueOf(UIUtils.dip2Px(30.0f));
                } else {
                    numberValueOf = 0;
                }
                final Flow[] flowArr = new Flow[4];
                flowArr[0] = ShareStoryFlowsKt.downloadImageFlow(context, info.getAvatar());
                flowArr[1] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3a);
                flowArr[2] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3c);
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                flowArr[3] = C763250Tq4.LIZ(numberValueOf.intValue(), context, str2);
                return new Flow<DynamicLayout>() { // from class: com.ss.android.ugc.aweme.share_story.live.LiveShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.live.LiveShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1$3", f = "LiveShareDynamicLayoutPresenter.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.share_story.live.LiveShareDynamicLayoutPresenter$composeLayout$$inlined$combine$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super DynamicLayout>, Object[], Continuation<? super Unit>, Object> {
                        public final /* synthetic */ float $contentHeight$inlined;
                        public final /* synthetic */ float $contentWidth$inlined;
                        public final /* synthetic */ LiveShareLayoutInfo $info$inlined;
                        public final /* synthetic */ String $postscript$inlined;
                        public /* synthetic */ Object L$0;
                        public /* synthetic */ Object L$1;
                        public int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(Continuation continuation, LiveShareLayoutInfo liveShareLayoutInfo, String str, float f, float f2) {
                            super(3, continuation);
                            this.$info$inlined = liveShareLayoutInfo;
                            this.$postscript$inlined = str;
                            this.$contentHeight$inlined = f;
                            this.$contentWidth$inlined = f2;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super DynamicLayout> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$info$inlined, this.$postscript$inlined, this.$contentHeight$inlined, this.$contentWidth$inlined);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = objArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            DynamicLayout dynamicLayout;
                            View viewFindViewById;
                            Constraints constraints;
                            Align top;
                            float fFloatValue;
                            Float fBoxFloat;
                            Float width;
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                FlowCollector flowCollector = (FlowCollector) this.L$0;
                                Object[] objArr = (Object[]) this.L$1;
                                Object obj2 = objArr[0];
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo");
                                String path = ((ImageInfo) obj2).getPath();
                                Object obj3 = objArr[1];
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) obj3;
                                Object obj4 = objArr[2];
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) obj4;
                                Object obj5 = objArr[3];
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.PostscriptPngInfo");
                                C393660FOv c393660FOv = (C393660FOv) obj5;
                                String str3 = (String) LiveShareTemplateLayout.LIZ.getValue();
                                if (str3 != null) {
                                    dynamicLayout = SerializerUtilKt.toDynamicLayout(str3);
                                    if (dynamicLayout != null) {
                                        ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserPortrait");
                                        if (imageView != null) {
                                            imageView.setUrl(path);
                                        }
                                        ImageView imageView2 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "shareIcon");
                                        if (imageView2 != null) {
                                            imageView2.setUrl(str);
                                        }
                                        ImageView imageView3 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderImage");
                                        if (imageView3 != null) {
                                            imageView3.setUrl(str2);
                                        }
                                        TextView textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserName");
                                        if (textView != null) {
                                            textView.setContent(this.$info$inlined.getNickname());
                                        }
                                        ImageView imageView4 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText");
                                        float fFloatValue2 = 0.0f;
                                        if (imageView4 != null) {
                                            String str4 = c393660FOv.LIZIZ;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            imageView4.setUrl(str4);
                                            String str5 = this.$postscript$inlined;
                                            if (str5 != null) {
                                                ImageViewExtraExtKt.setPostscript(imageView4, str5);
                                            }
                                            Constraints constraints2 = imageView4.getConstraints();
                                            if (constraints2 != null) {
                                                if (imageView4.getUrl().length() == 0) {
                                                    fBoxFloat = Boxing.boxFloat(0.0f);
                                                } else {
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageView4.getUrl(), options);
                                                    Constraints constraints3 = imageView4.getConstraints();
                                                    if (constraints3 != null && (width = constraints3.getWidth()) != null) {
                                                        fFloatValue = width.floatValue();
                                                    } else {
                                                        fFloatValue = 0.0f;
                                                    }
                                                    fBoxFloat = Boxing.boxFloat(fFloatValue * (options.outHeight / options.outWidth) * 0.5625f);
                                                }
                                                constraints2.setHeight(fBoxFloat);
                                            }
                                        }
                                        String str6 = this.$postscript$inlined;
                                        if (str6 != null && !StringsKt__StringsKt.isBlank(str6) && (viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer")) != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                                            top.setOffset(Boxing.boxFloat(-100.0f));
                                        }
                                        View viewFindViewById2 = DynamicLayoutExtKt.findViewById(dynamicLayout, "mainShareContent");
                                        if (viewFindViewById2 != null) {
                                            Style style = viewFindViewById2.getStyle();
                                            if (style != null) {
                                                style.setOriginalWidth(Boxing.boxFloat(1.0f));
                                                style.setOriginalHeight(Boxing.boxFloat((this.$contentHeight$inlined * 0.5625f) / this.$contentWidth$inlined));
                                            }
                                            Constraints constraints4 = viewFindViewById2.getConstraints();
                                            if (constraints4 != null) {
                                                float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(this.$contentHeight$inlined, this.$contentWidth$inlined / 0.5625f) * 0.5625f) / this.$contentWidth$inlined;
                                                Float width2 = constraints4.getWidth();
                                                if (width2 != null) {
                                                    fFloatValue2 = width2.floatValue();
                                                }
                                                constraints4.setHeight(Boxing.boxFloat(fFloatValue2 * fCoerceAtMost));
                                            }
                                        }
                                        Integer num = c393660FOv.LIZ;
                                        if (num != null) {
                                            C763250Tq4.LIZIZ(dynamicLayout, num.intValue(), AFLambdaS316S0000000_18.get$arr$(386));
                                        }
                                    }
                                } else {
                                    dynamicLayout = null;
                                }
                                this.label = 1;
                                if (flowCollector.emit(dynamicLayout, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super DynamicLayout> flowCollector, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new ALambdaS849S0100000_18(flowArr2, 38), new AnonymousClass3(null, info, str, fFloatValue2, fFloatValue), continuation);
                        if (objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCombineInternal;
                        }
                        return Unit.INSTANCE;
                    }
                };
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [X.0U09] */
            @Override // com.ss.android.ugc.aweme.services.share_story.services.IDynamicLayoutService
            public final Flow<DynamicLayout> getThirdShareLayout(Context context, final StoryContentModel contentModel, final String str, final Pair<Float, Float> contentSize, final String str2) {
                List<String> urlList;
                UrlModel avatarThumb;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(contentModel, "contentModel");
                Intrinsics.checkNotNullParameter(contentSize, "contentSize");
                final ?? r4 = new Object() { // from class: X.0U09
                };
                final Flow[] flowArr = new Flow[3];
                User userLIZJ = C10W6.LIZJ();
                if (userLIZJ != null && (avatarThumb = userLIZJ.getAvatarThumb()) != null) {
                    urlList = avatarThumb.getUrlList();
                } else {
                    urlList = null;
                }
                flowArr[0] = ShareStoryFlowsKt.downloadImageFlow(context, urlList);
                flowArr[1] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3b);
                flowArr[2] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f085f3c);
                return new Flow<DynamicLayout>() { // from class: com.ss.android.ugc.aweme.share_story.third.ThirdShareDynamicLayoutPresent$composeLayout$$inlined$combine$1

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.share_story.third.ThirdShareDynamicLayoutPresent$composeLayout$$inlined$combine$1$3", f = "ThirdShareDynamicLayoutPresent.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.share_story.third.ThirdShareDynamicLayoutPresent$composeLayout$$inlined$combine$1$3, reason: invalid class name */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super DynamicLayout>, Object[], Continuation<? super Unit>, Object> {
                        public final /* synthetic */ StoryContentModel $contentModel$inlined;
                        public final /* synthetic */ Pair $contentSize$inlined;
                        public final /* synthetic */ String $layoutTemplate$inlined;
                        public final /* synthetic */ String $postscript$inlined;
                        public /* synthetic */ Object L$0;
                        public /* synthetic */ Object L$1;
                        public int label;
                        public final /* synthetic */ C0U09 this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(Continuation continuation, Pair pair, C0U09 c0u09, String str, String str2, StoryContentModel storyContentModel) {
                            super(3, continuation);
                            this.$contentSize$inlined = pair;
                            this.this$0 = c0u09;
                            this.$layoutTemplate$inlined = str;
                            this.$postscript$inlined = str2;
                            this.$contentModel$inlined = storyContentModel;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super DynamicLayout> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$contentSize$inlined, this.this$0, this.$layoutTemplate$inlined, this.$postscript$inlined, this.$contentModel$inlined);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = objArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:101:0x01bd  */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x0222  */
                        /* JADX WARN: Removed duplicated region for block: B:130:0x0250  */
                        /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
                        /* JADX WARN: Removed duplicated region for block: B:93:0x019e  */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                            /*
                                Method dump skipped, instructions count: 705
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share_story.third.ThirdShareDynamicLayoutPresent$composeLayout$$inlined$combine$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super DynamicLayout> flowCollector, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new ALambdaS849S0100000_18(flowArr2, 39), new AnonymousClass3(null, contentSize, r4, str, str2, contentModel), continuation);
                        if (objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCombineInternal;
                        }
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new IPublishNetService() { // from class: X.0LAB
            @Override // com.ss.android.ugc.aweme.services.share_story.services.IPublishNetService
            public final NonCompileShareTasker getNonCompileShareNet(ShareDataInput shareDataInput) {
                Intrinsics.checkNotNullParameter(shareDataInput, "shareDataInput");
                return C0LAA.LIZ(shareDataInput);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new AuthKeyTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CoverGenerateTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new AbstractC753930Tb2() { // from class: X.0L7p
            @Override // X.AbstractC753930Tb2
            public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
                Object next;
                final String creationId;
                boolean z;
                String str;
                boolean z2;
                String str2;
                String str3;
                BizData bizdata;
                Intrinsics.checkNotNullParameter(args, "args");
                Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
                Iterator<T> it = args.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next == null || (next instanceof UploadAuthKeyConfig)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof UploadAuthKeyConfig)) {
                    next = null;
                }
                UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next;
                Iterator<T> it2 = args.LIZ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (next2 instanceof ShareDataOutput) {
                        if (next2 != null) {
                            final ShareDataOutput shareDataOutput = (ShareDataOutput) next2;
                            Iterator<T> it3 = args.LIZ.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next3 = it3.next();
                                if (next3 instanceof ShareDataInput) {
                                    if (next3 != null) {
                                        ShareDataInput shareDataInput = (ShareDataInput) next3;
                                        final String coverPath = shareDataOutput.getCoverPath();
                                        ShareVideoToStoryModel storyModel = shareDataOutput.getStoryModel();
                                        if (storyModel != null && (bizdata = storyModel.getBizdata()) != null) {
                                            creationId = bizdata.getCreationId();
                                        } else {
                                            creationId = null;
                                        }
                                        final Aweme aweme = shareDataInput.getAweme();
                                        boolean z3 = false;
                                        if (coverPath != null && coverPath.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z && uploadAuthKeyConfig != null) {
                                            if (coverPath == null) {
                                                str = "";
                                            } else {
                                                str = coverPath;
                                            }
                                            if (!StringsKt__StringsKt.isBlank(str) && (str3 = (String) ((LinkedHashMap) C542040L7n.LIZIZ).get(str)) != null && str3.length() != 0) {
                                                shareDataOutput.setCoverTos(str3);
                                                String aid = aweme.getAid();
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("[hit cache. ");
                                                sb.append(str3);
                                                sb.append(". key=");
                                                sb.append(coverPath);
                                                sb.append(']');
                                                C0LAA.LIZIZ(aid, creationId, "CoverUploadTask", StringBuilderCache.release(sb), false);
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                                return;
                                            }
                                            UploadImageConfig uploadImageConfig = uploadAuthKeyConfig.c;
                                            if (uploadImageConfig == null) {
                                                uploadImageConfig = uploadAuthKeyConfig.d;
                                            }
                                            try {
                                                Intrinsics.checkNotNull(uploadImageConfig);
                                                UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                                                Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                                                final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(uploadImageConfig, uploadSettingConfig, "Share_CoverUploadTask");
                                                try {
                                                    C0LAA.LIZIZ(aweme.getAid(), creationId, "CoverUploadTask", "[start]", false);
                                                    final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                                    str2 = creationId;
                                                    try {
                                                        final UploadImageConfig uploadImageConfig2 = uploadImageConfig;
                                                        bDImageUploaderLJ.setListener(new BDImageUploaderListener(aweme, creationId, startNodeCallback, coverPath, shareDataOutput, uploadImageConfig2) { // from class: X.0L7q
                                                            public final /* synthetic */ Aweme LIZIZ;
                                                            public final /* synthetic */ String LIZJ;
                                                            public final /* synthetic */ C0R93 LIZLLL;
                                                            public final /* synthetic */ String LJ;
                                                            public final /* synthetic */ ShareDataOutput LJFF;

                                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                                            public final void onLog(int i, int i2, String str4) {
                                                            }

                                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                                            public final int imageUploadCheckNetState(int i, int i2) {
                                                                return C532740Ko9.LIZIZ("CoverUploadTask");
                                                            }

                                                            @Override // com.ss.bduploader.BDImageUploaderListener
                                                            public final void onNotify(int i, long j, BDImageInfo bDImageInfo) {
                                                                String value;
                                                                Long lValueOf;
                                                                if (i != 0) {
                                                                    if (i != 6) {
                                                                        if (i == 7) {
                                                                            this.LIZ.close();
                                                                            String aid2 = this.LIZIZ.getAid();
                                                                            String str4 = this.LIZJ;
                                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                                            sb2.append("failed. upload cover failed: ");
                                                                            if (bDImageInfo != null) {
                                                                                lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                                                            } else {
                                                                                lValueOf = null;
                                                                            }
                                                                            sb2.append(lValueOf);
                                                                            C0LAA.LIZIZ(aid2, str4, "CoverUploadTask", StringBuilderCache.release(sb2), true);
                                                                            this.LIZLLL.LIZIZ(null, false);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                    this.LIZ.close();
                                                                    if (bDImageInfo != null && (value = bDImageInfo.mImageTosKey) != null && value.length() != 0) {
                                                                        String str5 = this.LJ;
                                                                        if (str5 != null) {
                                                                            Intrinsics.checkNotNullParameter(value, "value");
                                                                            if (!StringsKt__StringsKt.isBlank(str5)) {
                                                                                C542040L7n.LIZIZ.put(str5, value);
                                                                            }
                                                                        }
                                                                        this.LJFF.setCoverTos(value);
                                                                        String aid3 = this.LIZIZ.getAid();
                                                                        String str6 = this.LIZJ;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("[success ");
                                                                        sb3.append(value);
                                                                        sb3.append(']');
                                                                        C0LAA.LIZIZ(aid3, str6, "CoverUploadTask", StringBuilderCache.release(sb3), false);
                                                                        this.LIZLLL.LIZIZ(null, false);
                                                                        return;
                                                                    }
                                                                    C0LAA.LIZIZ(this.LIZIZ.getAid(), this.LIZJ, "CoverUploadTask", "failed. tos is empty", true);
                                                                    this.LIZLLL.LIZIZ(null, false);
                                                                    return;
                                                                }
                                                                C1374160lkp.LIZJ();
                                                            }
                                                        });
                                                        String[] strArr = new String[1];
                                                        z2 = false;
                                                        try {
                                                            try {
                                                                strArr[0] = coverPath;
                                                                bDImageUploaderLJ.setFilePath(1, strArr);
                                                                bDImageUploaderLJ.start();
                                                                return;
                                                            } catch (Exception e) {
                                                                e = e;
                                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha76.new_arch.ta.CoverUploadTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                                String aid2 = aweme.getAid();
                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                sb2.append("(inner) failed. ");
                                                                sb2.append(e.getMessage());
                                                                try {
                                                                    C0LAA.LIZIZ(aid2, str2, "CoverUploadTask", StringBuilderCache.release(sb2), true);
                                                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, z2);
                                                                    return;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha76.new_arch.ta.CoverUploadTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                                    String aid3 = aweme.getAid();
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("(outer) failed. ");
                                                                    sb3.append(th.getMessage());
                                                                    C0LAA.LIZIZ(aid3, str2, "CoverUploadTask", StringBuilderCache.release(sb3), true);
                                                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, z2);
                                                                    return;
                                                                }
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha76.new_arch.ta.CoverUploadTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                            String aid32 = aweme.getAid();
                                                            StringBuilder sb32 = StringBuilderCache.get();
                                                            sb32.append("(outer) failed. ");
                                                            sb32.append(th.getMessage());
                                                            C0LAA.LIZIZ(aid32, str2, "CoverUploadTask", StringBuilderCache.release(sb32), true);
                                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, z2);
                                                            return;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        z2 = false;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        z2 = false;
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha76.new_arch.ta.CoverUploadTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                        String aid322 = aweme.getAid();
                                                        StringBuilder sb322 = StringBuilderCache.get();
                                                        sb322.append("(outer) failed. ");
                                                        sb322.append(th.getMessage());
                                                        C0LAA.LIZIZ(aid322, str2, "CoverUploadTask", StringBuilderCache.release(sb322), true);
                                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, z2);
                                                        return;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    z2 = false;
                                                    str2 = creationId;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    z2 = false;
                                                    str2 = creationId;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                z2 = false;
                                                str2 = creationId;
                                            }
                                        } else {
                                            String aid4 = aweme.getAid();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("failed, imagePath: ");
                                            sb4.append(coverPath);
                                            sb4.append(", authKeyConfig: ");
                                            if (uploadAuthKeyConfig == null) {
                                                z3 = true;
                                            }
                                            sb4.append(z3);
                                            C0LAA.LIZIZ(aid4, creationId, "CoverUploadTask", StringBuilderCache.release(sb4), true);
                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                            return;
                                        }
                                    }
                                }
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput");
                        }
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("minigame_widget_bubble_keva_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new DataProcessTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new RemoteConfigTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new StartShareTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new WaitClickShareTask();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("minigame_widget_keva_storage", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C539820KzZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new InterfaceC1382460lyD() { // from class: X.0JkC
            @Override // X.InterfaceC1382460lyD
            public final void LIZJ(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", type);
                    TerminalMonitor.monitorStatusRate("draft_migrate_connect_suc_rate", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra2.da.dra18", "mocon9suc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // X.InterfaceC1382460lyD
            public final void LIZIZ(String type, String stage, Throwable th) {
                String stackTraceAsString;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (th != null) {
                    stackTraceAsString = Throwables.getStackTraceAsString(th);
                } else {
                    stackTraceAsString = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", type);
                    jSONObject.put("stage", stage);
                    if (stackTraceAsString != null && stackTraceAsString.length() != 0) {
                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
                    }
                    TerminalMonitor.monitorStatusRate("draft_migrate_connect_suc_rate", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra2.da.dra18", "mocon9fa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }

            @Override // X.InterfaceC1382460lyD
            public final void LIZ(String type, String stage, Throwable th, boolean z) {
                String stackTraceAsString;
                int i;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (th != null) {
                    stackTraceAsString = Throwables.getStackTraceAsString(th);
                } else {
                    stackTraceAsString = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", type);
                    jSONObject.put("stage", stage);
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("is_same_system", i);
                    if (stackTraceAsString != null && stackTraceAsString.length() != 0) {
                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
                    }
                    TerminalMonitor.monitorStatusRate("draft_migrate_trans_suc_rate", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra2.da.dra18", "motra5fa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }

            @Override // X.InterfaceC1382460lyD
            public final void LIZLLL(int i, int i2, String type, boolean z, float f) {
                int i3;
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", type);
                    jSONObject.put("duration", i);
                    jSONObject.put("drafts_size", Float.valueOf(f));
                    jSONObject.put("drafts_count", i2);
                    if (z) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    jSONObject.put("is_same_system", i3);
                    TerminalMonitor.monitorStatusRate("draft_migrate_trans_suc_rate", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra2.da.dra18", "motra5suc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new CKTemplateServerFormatInfoHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new InterfaceC538980KyD() { // from class: com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl$accountService$2$1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(641));

            @Override // X.InterfaceC538980KyD
            public final boolean isLogin() {
                return CreativeLoginDSLKt.LJFF();
            }

            @Override // X.InterfaceC538980KyD
            public final String getCurUserId() {
                return ((InterfaceC497690JWy) this.LIZ.getValue()).getCurrentUserID();
            }

            @Override // X.InterfaceC538980KyD
            public final void LIZ(final InterfaceC538990KyE iLoginOrLogoutListener) {
                Intrinsics.checkNotNullParameter(iLoginOrLogoutListener, "iLoginOrLogoutListener");
                ((InterfaceC497690JWy) this.LIZ.getValue()).registerLoginOrLogoutListener(new InterfaceC500130Jce() { // from class: X.0KyF
                    @Override // X.InterfaceC500130Jce
                    public final void LIZ(int i, boolean z, int i2) {
                        iLoginOrLogoutListener.LLJLLL(i);
                    }
                });
            }

            @Override // X.InterfaceC538980KyD
            public final void LIZIZ(Context ctx, Bundle bundle, Function1<? super Boolean, Unit> callback) {
                boolean zIsLogin;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(callback, "callback");
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                String string = bundle.getString("enter_from", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = bundle.getString("enter_method", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                CreativeLoginDSLKt.LIZIZ(CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(ctx, string, string2, bundle)), new ALambdaS832S0100000_1(callback, (Function1<? super Boolean, Unit>) 436)), new ALambdaS832S0100000_1(callback, (Function1<? super Boolean, Unit>) 437));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.LIZJ("startEmojiEdit plugin load fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.LIZJ("startEmojiEdit plugin load fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.LIZJ("startEmojiEdit plugin load fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C531120KlX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new HashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C527330KfQ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("dynamic_activity_info");
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("dynamic_effect_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("dynamic_effect_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new IMusicExternalServiceDefault();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0KE2
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C526150KdW(CoroutineExceptionHandler.Key);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("album_live_photo_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0KEB
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new UnPeekLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new UnPeekLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new UnPeekLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new UnPeekLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new UnPeekLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0KEL
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MomentMonitorServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C542930LAy();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Keva.getRepo("sp_emoji_insert_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new Object() { // from class: X.0KEW
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UUID.randomUUID().toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("nearby_c2_btm_upgrade", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C2268221DjV.LIZ().LJJJJLL().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String strLJJJI = DesktopIconMiniAppAction.g.LJJJI("sslocal://land_tab?tabid=homepage_left_sidebar&enter_from=micro_app&business_id=recently_apps");
        if (strLJJJI == null) {
            return "";
        }
        return strLJJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String strLJJJI = DesktopIconMiniGameAction.g.LJJJI("sslocal://microapp?app_id=ttf9b08f0d668ef50201&bdp_log=%7B%22enter_from_merge%22%3A%22%22%2C%22enter_position%22%3A%22%22%2C%22entrance_form%22%3A%22%22%2C%22launch_from%22%3A%22desktop%22%2C%22location%22%3A%22widget%22%7D&scene=021020&version=v2&version_type=current&bdpsum=a46ce2d");
        if (strLJJJI == null) {
            return "";
        }
        return strLJJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_msg_publish_scale_opt", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C518620KFl c518620KFl = C518610KFk.LIZ;
        if (c518620KFl != null) {
            EventBusWrapper.post(c518620KFl);
            C518610KFk.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C518620KFl c518620KFl = C518610KFk.LIZ;
        if (c518620KFl != null) {
            EventBusWrapper.post(c518620KFl);
            C518610KFk.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C518620KFl c518620KFl = C518610KFk.LIZ;
        if (c518620KFl != null) {
            EventBusWrapper.post(c518620KFl);
            C518610KFk.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_petai_aggr_delay", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UUID.randomUUID().toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new LruCache(IncentiveChatEntranceSetting.LIZ().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        final int iLJIILIIL = IncentiveChatEntranceSetting.LIZ().LJIILIIL();
        return new LruCache<String, MutableLiveData<C1855750yHa>>(iLJIILIIL) { // from class: X.0Jli
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, MutableLiveData<C1855750yHa> mutableLiveData, MutableLiveData<C1855750yHa> mutableLiveData2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("entryRemoved,key=");
                sb.append(str);
                IMLog.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new LruCache(IncentiveChatEntranceSetting.LIZ().LJIILIIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        final int iLJIILIIL = IncentiveChatEntranceSetting.LIZ().LJIILIIL();
        return new LruCache<String, MutableLiveData<ChatRelation>>(iLJIILIIL) { // from class: X.0KIb
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_incentive_chat_logic_opt", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_fold_session_refresh_ui_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_only_enable_customer_service_cell_delete", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_media_file_version_key", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (IMOnceViewMsgHelper.IOnlySeeOnceService) C1831510xeU.LIZ(IMOnceViewMsgHelper.IOnlySeeOnceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.e("IMShareMediaHelper", "shareLocalVideo, load tools plugin fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (BizCellInfoApi) C1831510xeU.LIZ(BizCellInfoApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_add_take_same_style_btn_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "preload after first frame", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Float.valueOf(-com.bytedance.common.utility.UIUtils.dip2Px(UGFileUtilsKt.getContext(), 23.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Float.valueOf(-com.bytedance.common.utility.UIUtils.dip2Px(UGFileUtilsKt.getContext(), 23.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C2268221DjV.LIZ().LJJJJLL().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (EcTokenRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), EcTokenRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PastMemoriesRequest) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PastMemoriesRequest.class, 1307, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("past_memory_pre_download_aggregate_model", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C529250KiW(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new OpenPlatformDbHelper(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C535900KtF.LJ("IOpenplatformService", "ChooseAvatarDialog cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("auto_add_hashtag_for_specific_publish_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("qr_code_ignore_storage_permission", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UserDomainNativeProviderFactory.providerUserDomainNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UserDomainNativeProviderFactory.providerUserDomainNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UserDomainNativeProviderFactory.providerUserDomainNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C1200300hEP(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return UserDomainNativeProviderFactory.providerUserDomainNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("remove_redundant_permission_assignments_from_story", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 30) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C2268221DjV.LIZ().LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("social_camera_creation_remove_editor", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("social_camera_editor_music_auto", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_editor_performance_mob_for_social_text", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_record_performance_mob_for_social_camera", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("social_camera_reset_creation_id_for_reshoot", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_social_text_mode_auto_music", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).specialPlusServiceV2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (CKTemplateBaseCustomInfoProvider.LocationNetworkApi) CreativeNetworkFactory.LIZ("https://location.bytedance.com", CKTemplateBaseCustomInfoProvider.LocationNetworkApi.class, 1207, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CKTemplateBaseCustomInfoProvider.LocationNetworkNewApi.class, 1207, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (CKTemplateServerFormatApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CKTemplateServerFormatApi.class, 1207, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (CKTemplateSocialInfoHandler.SocialNetworkApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CKTemplateSocialInfoHandler.SocialNetworkApi.class, 1207, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (CKTemplateWeatherInfoHandler.WeatherNetworkApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CKTemplateWeatherInfoHandler.WeatherNetworkApi.class, 1207, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(875);
        return new Object(aFLambdaS365S0000000_12) { // from class: X.0245
            public final Function1<Effect, Unit> LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("InfiniSlideUIAction:%s", this.LIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_12, "onChooseEffect");
                this.LIZ = aFLambdaS365S0000000_12;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnonymousClass0245)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((AnonymousClass0245) obj).LIZ}, new Object[]{this.LIZ});
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.getEffectFetchService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.e("ToolsServiceHelper", "infiniCompile need load tools plugin ,but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.e("ToolsServiceHelper", "launchChangePictureActivity need load tools plugin ,but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.e("ToolsServiceHelper", "launchChangePictureActivity need load tools plugin ,but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMLog.e("ToolsServiceHelper", "launchStoryRecordActivity need load tools plugin ,but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(BigAwardTaskRepo.LIZ().getBoolean("key_increase_tfe_speed", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.albumService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (ActivityInfoApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), ActivityInfoApi.Api.class, 1007, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (PreloadImageApi.Api) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), PreloadImageApi.Api.class, 1008, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            return orNull.albumService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("moment_publish_finish_main_bugfix_v2_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new MomentMemoryManager(C500380Jd3.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_upload_uri_opt", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ec_comment_upload_preheat_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("ec_compress_read_src_adjust", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean z;
        AddressSDK addressSDK = AddressSDK.LIZ;
        if (((Number) AddressSDK.LJFF.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String uid;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ABManager aBManager = ABManager.getInstance();
        C0KKE c0kke = ContinuePlayLocalCacheExp.LIZ;
        C0KKE c0kke2 = (C0KKE) aBManager.getValueSafely(true, "revisit_video_record_local_play", 31744, C0KKE.class, c0kke);
        if (c0kke2 == null) {
            C0KKE c0kke3 = ContinuePlayLocalCacheExp.LIZ;
            return c0kke;
        }
        return c0kke2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("dsp_max_bitmap_allocation", 104857600L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(((Number) ImVideoPublishExperimentWrapper.LIZIZ.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "adjust_preload_mini_app", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "upload_mini_app_invoke", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        int intValue = 1;
        if (!NoDidFeedServerOptAB.LIZ() && !C1IIL.LJFF()) {
            intValue = ABManager.getInstance().getIntValue(true, "preload_mini_app_plugin_exp", 31744, 0);
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumImportConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVServiceProxy iAVServiceProxy = (IAVServiceProxy) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IAVServiceProxy.class));
        if (iAVServiceProxy != null && iAVServiceProxy.getStoryPublishService() != null) {
            return FamiliarToolsToolsServiceImpl.LJIIIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "general_post_clean_remaining_cache", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "shake_share_aweme_dice_entry_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVServiceProxy iAVServiceProxy = (IAVServiceProxy) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IAVServiceProxy.class));
        if (iAVServiceProxy != null && iAVServiceProxy.getStoryPublishService() != null) {
            return FamiliarToolsToolsServiceImpl.LJIIIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_activity_pendant_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmaku_resource_download_manager_enabled", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_danmaku_egg", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object service = ServiceManager.get().getService(IDanmakuTestService.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return Boolean.valueOf(((IDanmakuTestService) service).isDanmakuDebugLogOutput());
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C0L76(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (VisualSpeechApi.API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(VisualSpeechApi.API.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("TaskPageMemoryOptComponent").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C502670Jgk(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("TaskPageLeaveOptComponent").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C502680Jgl(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("TaskPageMemoryOptComponent").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C502690Jgm(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "HomePizza";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "hotspot_shoot_same_ai_style_ab", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_edit_use_increase_mode", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_mango25_recognize_sense_block", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_mango25_recognize_sense_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        HashMap<String, String> map = ImBallGameScheduleSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_ball_game_schedule", HashMap.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_biz_cell_top_status_migration", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_cancel_top_sort_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(1, "isCached");
        C1866710yZG.LJFF("bullet_card_cache_rate", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        PetAIServiceImpl.LIZ.getClass();
        return new MemoryManagerImpl((MemoryStorageHelper) PetAIServiceImpl.LIZJ.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(5L);
        return cacheBuilderNewBuilder.build().asMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(5L);
        cacheBuilderNewBuilder.LIZIZ(30L, TimeUnit.SECONDS);
        return cacheBuilderNewBuilder.build().asMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C529440Kip c529440Kip = PetAIMemorySetting.LIZ;
        C529440Kip c529440Kip2 = (C529440Kip) settingsManager.getValueSafely("im_petai_memory_config", C529440Kip.class, c529440Kip);
        if (c529440Kip2 == null) {
            C529440Kip c529440Kip3 = PetAIMemorySetting.LIZ;
            return c529440Kip;
        }
        return c529440Kip2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (ITickleApi) network.LIZ(ITickleApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(PlatformAbility.LIZIZ.getApplication().LJIIIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_media_jump_check", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (FansRepository.FansListApi) network.LIZ(FansRepository.FansListApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_download_storage_permission", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_public_group_experience_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_group_info_time_out", 3000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (FansRepository.FansListApi) network.LIZ(FansRepository.FansListApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (ITransferOwnerApi) network.LIZ(ITransferOwnerApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(IncentiveChatEntranceSetting.LIZ().LJIILIIL() * 2);
        return cacheBuilderNewBuilder.build().asMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ABManager aBManager = ABManager.getInstance();
        C515860K4v c515860K4v = C505160Jkl.LIZ;
        C515860K4v c515860K4v2 = (C515860K4v) aBManager.getValueSafely(true, "im_list_fetch_live_status_opt", 31744, C515860K4v.class, c515860K4v);
        if (c515860K4v2 != null) {
            return c515860K4v2;
        }
        return c515860K4v;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C0KKF c0kkfLIZ = C0KKG.LIZ();
        if (c0kkfLIZ == null) {
            return new C0KKF(false, 300000, 150000, 20, true);
        }
        return c0kkfLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "general_post_preload_sky_light", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_clear_msg_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C527600Kfr c527600Kfr = IMGroupPFPConfigSettings.LIZ;
        C527600Kfr c527600Kfr2 = (C527600Kfr) settingsManager.getValueSafely("im_group_exchange_config", C527600Kfr.class, c527600Kfr);
        if (c527600Kfr2 != null) {
            return c527600Kfr2;
        }
        return c527600Kfr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_read_switch_req", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return (C505170Jkm) SettingsManager.getInstance().getValueSafely("im_set_read_state_settings", C505170Jkm.class, IMSetReadStateSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(IMSetReadStateSettings.LIZ().LJFF());
        return cacheBuilderNewBuilder.build().asMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_once_view_show_expr", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_save_live_photo_vivo_fix_opt", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1DDX c1ddx = ImSocialEffectSetting.LIZ;
        C1DDX c1ddx2 = (C1DDX) settingsManager.getValueSafely("im_social_effect_setting", C1DDX.class, c1ddx);
        if (c1ddx2 == null) {
            C1DDX c1ddx3 = ImSocialEffectSetting.LIZ;
            return c1ddx;
        }
        return c1ddx2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_media_cache_switch_key", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_mango25_play_sticker_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(PlatformAbility.LIZIZ.getApplication().LJIIIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        NetworkApi.Companion companion = NetworkApi.Companion.LIZ;
        return (NetworkApi) C1831510xeU.LIZIZ(NetworkApi.class, NetworkApi.Companion.LIZIZ.getValue(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAbilityService iAbilityServiceAbilityService;
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iAbilityServiceAbilityService = iExternalServiceLIZ.abilityService()) != null) {
            return iAbilityServiceAbilityService.mvThemeService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(PlatformAbility.LIZIZ.getApplication().LJIIIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ResourceUrlApi.Companion companion = ResourceUrlApi.Companion.LIZ;
        return (ResourceUrlApi) C1831510xeU.LIZIZ(ResourceUrlApi.class, ResourceUrlApi.Companion.LIZIZ.getValue(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).modelService().videoPublishEditModelService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "session_list_logic_memory_leak_fix_expr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        boolean z = BusinessSessionStickTopManager.LIZ;
        if (BusinessSessionStickTopManager.LIZ) {
            concurrentHashMap.put("flow", 20001);
        }
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        boolean z = ExternalSessionStickTopManager.LIZ;
        if (ExternalSessionStickTopManager.LIZ) {
            concurrentHashMap.put("work_bench", "work_bench_cell_session_id");
        }
        if (IMCSBBoxExp.isEnable()) {
            concurrentHashMap.put("pigeon_csb", "csb_box");
        }
        return concurrentHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.qrCodeService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumImportConfig();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return C1294300jg1.LJIIL(new File(EcFileUtils.LIZJ(EcFileUtils.WorkspaceDir.VIDEO_INFO)), 1, 3145728L);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("cloud_album/");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return new MediaCheckHelper(applicationLIZIZ, new AvAlbumModel(-1), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ABManager aBManager = ABManager.getInstance();
        C0LCS c0lcs = AnnualMemoryAggregateConfig.LIZ;
        C0LCS c0lcs2 = (C0LCS) aBManager.getValueSafely(true, "annual_memory_authority_config", 31744, C0LCS.class, c0lcs);
        if (c0lcs2 != null) {
            return c0lcs2;
        }
        return c0lcs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "past_memory_video_view_exit_times", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("skyline_transition_delay_interval", 100L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "client-llm-serial-t";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IVEPluginService iVEPluginServiceVePluginService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
            return iVEPluginServiceVePluginService.getToolsByteNNAITrainer();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isRecordLiveOptEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"IMLogInternal.java", "HostUtils.kt", "IMLog2.kt", "TraceLog.kt", "LoggerDependImpl.kt", "AbstractMultiInstanceObject.kt"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isRecordMicrophoneOptEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isVolumeAndSwitchLinkage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableMusicChangeRecordDurationOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IEffectFetchService effectFetchService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preFetchBeauty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new OneActionCheck(AFLambdaS365S0000000_12.get$arr$(542), AFLambdaS365S0000000_12.get$arr$(543));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        HashMap map = new HashMap();
        map.put("mobile_alert", "openplatform.local.mobile_alert");
        map.put("location", "openplatform.local.location");
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_mi_hando_experiment", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).redPacketVideoService().getFlashMobTitle();
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "PizzaDB";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C501350Jec(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Lazy lazy = PlayletTabApiAwemeSplitExp.LIZ;
        boolean z = true;
        if (((Number) PlayletTabApiAwemeSplitExp.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "series_tab_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_primary_color_replace", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "general_post_preload_profile_banner", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_creative_mob_support_external_interceptor", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C534150KqQ c534150KqQ = EditPageGenericTemplateConfig.LIZ;
        C534150KqQ c534150KqQ2 = (C534150KqQ) settingsManager.getValueSafely("edit_page_generic_template_settings", C534150KqQ.class, c534150KqQ);
        if (c534150KqQ2 != null) {
            return c534150KqQ2;
        }
        return c534150KqQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_generic_template_photo_custom_info", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_template_subtitle_bug", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C0LCH c0lch = (C0LCH) ABManager.getInstance().getValueSafely(true, "general_post_preload_config", 31744, C0LCH.class, GeneralPostDownloadConfig.LIZ);
        if (c0lch == null) {
            return new C0LCH(14);
        }
        return c0lch;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jy_tool_anchor_local_upload_enabled", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_optimize_origin_test_publish", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_add_sc_text_root_scene", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        if (((Boolean) QRCodeIgnoreStoragePermissionSetting.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 29) {
            return new InterfaceC532120Kn9() { // from class: X.0Kn5
                @Override // X.InterfaceC532120Kn9
                public final void LIZIZ(Activity context, Function0<Unit> callback) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    callback.invoke();
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // X.InterfaceC532120Kn9
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZ(android.content.Context r12, android.graphics.Bitmap r13, java.lang.String r14) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r0 = "bitmap"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                        java.lang.String r0 = "fileName"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        java.lang.String r7 = "1"
                        java.lang.String r6 = "java/lang/Throwable"
                        java.lang.String r5 = "sabittmedsto1"
                        java.lang.String r4 = "c.s.a.u.aw.qr.log1.sto1.med19"
                        java.lang.String r2 = "image/png"
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L33
                        java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM     // Catch: java.lang.Throwable -> L33
                        r1.append(r0)     // Catch: java.lang.Throwable -> L33
                        java.lang.String r0 = "/Camera/"
                        r1.append(r0)     // Catch: java.lang.Throwable -> L33
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L33
                        android.net.Uri r1 = bytedance.io.BdMediaFileSystem.createImageUri(r12, r14, r2, r0)     // Catch: java.lang.Throwable -> L33
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L33
                        goto L3e
                    L33:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
                        kotlin.Result.m1866constructorimpl(r1)
                    L3e:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        r10 = 0
                        if (r0 == 0) goto L46
                        r1 = r10
                    L46:
                        android.net.Uri r1 = (android.net.Uri) r1
                        r3 = 0
                        if (r1 == 0) goto Lad
                        android.content.ContentResolver r0 = r12.getContentResolver()     // Catch: java.lang.Throwable -> L68
                        java.io.OutputStream r9 = r0.openOutputStream(r1)     // Catch: java.lang.Throwable -> L68
                        if (r9 == 0) goto L61
                        android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L5e
                        r0 = 100
                        boolean r8 = r13.compress(r1, r0, r9)     // Catch: java.lang.Throwable -> L5e
                        goto L62
                    L5e:
                        r0 = move-exception
                        r8 = 0
                        goto L6d
                    L61:
                        r8 = 0
                    L62:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
                        kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6c
                        goto L77
                    L68:
                        r0 = move-exception
                        r8 = 0
                        r9 = r10
                        goto L6d
                    L6c:
                        r0 = move-exception
                    L6d:
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                        kotlin.Result.m1866constructorimpl(r0)
                    L77:
                        java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                        if (r2 == 0) goto L94
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "saveWithMediaStore failed:"
                        r1.append(r0)
                        java.lang.String r0 = r2.getMessage()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C19404610p7.LIZ(r0)
                    L94:
                        if (r9 == 0) goto L9b
                        r9.close()     // Catch: java.lang.Throwable -> L9f
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9f
                    L9b:
                        kotlin.Result.m1866constructorimpl(r10)     // Catch: java.lang.Throwable -> L9f
                        goto Laa
                    L9f:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                        kotlin.Result.m1866constructorimpl(r0)
                    Laa:
                        if (r8 == 0) goto Lad
                        r3 = 1
                    Lad:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "saveWithMediaStore success:"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = ", "
                        r1.append(r0)
                        r1.append(r14)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C19404610p7.LIZ(r0)
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C532080Kn5.LIZ(android.content.Context, android.graphics.Bitmap, java.lang.String):boolean");
                }
            };
        }
        return new InterfaceC532120Kn9() { // from class: X.0Kn6
            @Override // X.InterfaceC532120Kn9
            public final void LIZIZ(final Activity context, final Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!TargetSdkAdaptKt.needAdaptToTarget33() && !EzPermission.isGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    C19404610p7.LIZ("saveQR with fileApi, requestPermission");
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(context, TokenCert.Companion.with("bpea-external_storage_save_my_qrcode"));
                    ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Kn7
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("saveQR with fileApi, request permission result, ");
                            sb.append(z);
                            C19404610p7.LIZ(StringBuilderCache.release(sb));
                            if (z) {
                                callback.invoke();
                            } else {
                                if (ActivityCompat.shouldShowRequestPermissionRationale(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                                    return;
                                }
                                Activity activity = context;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(activity, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0Kn8
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                    }
                                }, R.string.__res_0x7f111e64, new ACListenerS540S0100000_12(activity, 45)));
                            }
                        }
                    });
                    return;
                }
                callback.invoke();
            }

            @Override // X.InterfaceC532120Kn9
            public final boolean LIZ(Context context, Bitmap bitmap, String fileName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                String strLIZ = C483580Ir3.LIZ(context);
                boolean zSaveBitmapToSD = BitmapUtils.saveBitmapToSD(bitmap, strLIZ, fileName);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('/');
                sb.append(fileName);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveQR with fileApi, ret:");
                sb2.append(zSaveBitmapToSD);
                sb2.append(" -> ");
                sb2.append(strRelease);
                C19404610p7.LIZ(StringBuilderCache.release(sb2));
                if (zSaveBitmapToSD && !TextUtils.isEmpty(strRelease) && strRelease != null && strRelease.length() != 0) {
                    File file = new File(strRelease);
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(Uri.fromFile(file));
                    context.sendBroadcast(intent);
                }
                return zSaveBitmapToSD;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean asBoolean;
        JsonElement jsonElement;
        JsonObject jsonObject = TimonMediaManager.LIZ;
        JsonObject jsonObject2 = TimonMediaManager.LIZ;
        if (jsonObject2 != null && (jsonElement = jsonObject2.get("insert_retry")) != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = true;
        }
        return Boolean.valueOf(asBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean booleanValue;
        ABManager aBManager = ABManager.getInstance();
        if (aBManager != null) {
            booleanValue = aBManager.getBooleanValue(true, "live_share_to_daily_add_enter_from_merge", 31744, true);
        } else {
            booleanValue = LocalTestShareLiveToDailySetting.INSTANCE.getDEFAULT();
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(View.class, new ViewTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().mvThemeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            TaskPageWidgetCommonConfig taskPageWidgetCommonConfig = TaskPageWidgetCommonSettings.LIZ;
            TaskPageWidgetCommonConfig taskPageWidgetCommonConfig2 = (TaskPageWidgetCommonConfig) settingsManager.getValueSafely("task_page_widget_common_settings", TaskPageWidgetCommonConfig.class, taskPageWidgetCommonConfig);
            if (taskPageWidgetCommonConfig2 != null) {
                return taskPageWidgetCommonConfig2;
            }
            return taskPageWidgetCommonConfig;
        } catch (Throwable unused) {
            return TaskPageWidgetCommonSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C0LH3 c0lh3 = new C0LH3();
        c0lh3.LIZ.add("start");
        c0lh3.LIZ.add("end");
        return c0lh3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C0LHN c0lhn = new C0LHN(new Bundle());
        c0lhn.LIZIZ = "";
        c0lhn.LIZ = new C544140LFp();
        c0lhn.LJII = C544440LGt.LIZIZ(13);
        return c0lhn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11656e));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (PaymentSettingAPI.API) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, PaymentSettingAPI.API.class, 1318, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C0LM0(CoroutineExceptionHandler.Key));
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.networkService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().init();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        GsonBuilder gsonBuilderNewBuilder = C2317371Fga.LIZIZ.newBuilder();
        gsonBuilderNewBuilder.registerTypeAdapter(com.ss.ugc.aweme.creation.camera.Effect.class, new ComposerSchemaServiceImpl.EffectJsonDeserializer());
        gsonBuilderNewBuilder.registerTypeAdapter(Music.class, new ComposerSchemaServiceImpl.MusicJsonDeserializer());
        return gsonBuilderNewBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVServiceProxy iAVServiceProxy = (IAVServiceProxy) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IAVServiceProxy.class));
        if (iAVServiceProxy != null && iAVServiceProxy.getStoryPublishService() != null) {
            return FamiliarToolsToolsServiceImpl.LJIIIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_pre_open_camera_for_social_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<Integer> arrayList = SocialCameraSchemeForbidToRecordSettings.LIZ;
        List list = (List) settingsManager.getValueSafely("social_camera_scheme_forbid_to_record_initial_scene_list", ArrayList.class, arrayList);
        if (list != null) {
            return list;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C2075507xu c2075507xu = SocialTextBackgroundSetting.LIZ;
        C2075507xu c2075507xu2 = (C2075507xu) settingsManager.getValueSafely("social_text_mode_background", C2075507xu.class, c2075507xu);
        if (c2075507xu2 != null) {
            return c2075507xu2;
        }
        return c2075507xu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TabConfig tabConfig : TabConfig.values()) {
            linkedHashMap.put(C739390Ssg.LIZJ(tabConfig.getTagResId()), "");
        }
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tools_open_ability_fix_copy_file", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creative_tools_sticker_dynamic_cover_shrink", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "effect_http_use_monitor_config", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IEffectFetchService effectFetchService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preFetchBeauty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IEffectFetchService effectFetchService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (effectFetchService = orNull.getEffectFetchService()) != null) {
            effectFetchService.preFetchBeauty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableStickerDetailIconDynamic());
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1162f5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVServiceProxy iAVServiceProxy = (IAVServiceProxy) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IAVServiceProxy.class));
        if (iAVServiceProxy != null && iAVServiceProxy.getStoryPublishService() != null) {
            return FamiliarToolsToolsServiceImpl.LJIIIZ();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.networkService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        return (ISearchAiPublishService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchAiPublishService.class));
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "one_click_film_panel_entrance_show_limit_count", 31744, 20));
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isVolumeAndSwitchLinkage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("social_new_feed_style_swiper_count", 1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11656e));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).momentsService().initOneKeySDK();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "trends_detail_shoot_same_dont_preload_edit_resource", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.networkService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("social_new_feed_style_swiper_time", 4L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "init_vesdk_before_get_file_info", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "aigc_core_get_tos_auth_key_optimize", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C2317371Fga.LJIILJJIL.LIZ();
        return Float.valueOf(C706770RhA.LJI(C765500Tth.LIZIZ()) / C2382801I9j.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        C2317371Fga.LJIILJJIL.LIZ();
        return Float.valueOf(C706770RhA.LJIIIZ(C765500Tth.LIZIZ()) / C2382801I9j.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).momentsService().initOneKeySDK();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(!Intrinsics.areEqual(AlbumUtilsKt.LIZ.getValue(), "/storage/emulated/0"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).abilityService().mvThemeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        return FamiliarToolsToolsServiceImpl.LJIIIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).momentsService().initOneKeySDK();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.networkService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMusicExternalServiceKt.LIZ().LIZIZ().LIZIZ());
        sb.append("cache/");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        if (!C19865312hE.LIZLLL() && !C19865312hE.LJ()) {
            return new DefaultAlbumLivePhotoHelper();
        }
        return new AbsolutePathAlbumLivePhotoHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMusicExternalServiceKt.LIZ().LIZIZ().LIZIZ());
        sb.append("download/");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMusicExternalServiceKt.LIZ().LIZIZ().LIZIZ());
        sb.append("extract/");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        if (!C19865312hE.LIZLLL() && !C19865312hE.LJ()) {
            return new DefaultAlbumLivePhotoHelper();
        }
        return new AbsolutePathAlbumLivePhotoHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "videoLegalCheck";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "videoLegalCheck";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.LIZIZ = "videoLegalCheck";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "studio_try_fix_live_encode_problem", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(C2268221DjV.LIZIZ(), AlbumLivePhotoDatabase.class, "album_livephoto.db");
        builderDatabaseBuilder.fallbackToDestructiveMigration();
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (AlbumLivePhotoDatabase) roomDatabaseBuild;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "MaterialProcessPipelineHeavyWork";
        return ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().mvThemeService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C501410Jei(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = orNull.closeFriendsExternalService()) != null) {
            return iCloseFriendsExternalServiceCloseFriendsExternalService.getNowComponentService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("comment_image_upload_system_release", 33));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IVEPluginService iVEPluginServiceVePluginService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iVEPluginServiceVePluginService = orNull.vePluginService()) != null) {
            return iVEPluginServiceVePluginService.getToolsECDowngradeStrategyDouyin();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ec_after_sale_heic_img_cvt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ECCommentNewUploadParams eCCommentNewUploadParams = ECCommentNewUploadParamsSetting.LIZ;
        ECCommentNewUploadParams eCCommentNewUploadParams2 = (ECCommentNewUploadParams) settingsManager.getValueSafely("ec_comment_new_upload_params_setting", ECCommentNewUploadParams.class, eCCommentNewUploadParams);
        if (eCCommentNewUploadParams2 == null) {
            ECCommentNewUploadParams eCCommentNewUploadParams3 = ECCommentNewUploadParamsSetting.LIZ;
            return eCCommentNewUploadParams;
        }
        return eCCommentNewUploadParams2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ec_comment_uncommon_image_format_adapt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ABManager aBManager = ABManager.getInstance();
        ECCommentCompressHelper.ECCommentUploadCompressConfig eCCommentUploadCompressConfig = ECCommentCompressHelper.LIZ;
        ECCommentCompressHelper.ECCommentUploadCompressConfig eCCommentUploadCompressConfig2 = (ECCommentCompressHelper.ECCommentUploadCompressConfig) aBManager.getValueSafely(true, "ec_comment_upload_compress_config", 31744, ECCommentCompressHelper.ECCommentUploadCompressConfig.class, eCCommentUploadCompressConfig);
        if (eCCommentUploadCompressConfig2 == null) {
            ECCommentCompressHelper.ECCommentUploadCompressConfig eCCommentUploadCompressConfig3 = ECCommentCompressHelper.LIZ;
            return eCCommentUploadCompressConfig;
        }
        return eCCommentUploadCompressConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PoiContentSetting poiContentSetting = PoiContentSetting.LIZ;
        C0KNV c0knv = (C0KNV) settingsManager.getValueSafely("poi_content_setting", C0KNV.class, null);
        boolean z = false;
        if (c0knv != null && c0knv.LIZ() == 0) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        if (ContinuePlayDiskCacheExp.LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("continue_play_pos_cache", 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("continue_play_pos_cache_");
        Lazy lazy = ContinuePlayCacheHelper.LIZ;
        sb.append((String) ContinuePlayCacheHelper.LIZIZ.getValue());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        final int iLIZJ;
        C0KKE c0kke = ContinuePlayLocalCacheExp.LIZ;
        if (ContinuePlayDiskCacheExp.LIZ()) {
            iLIZJ = ContinuePlayDiskCacheExp.LIZIZ().LIZJ();
        } else {
            iLIZJ = ((C0KKE) ContinuePlayLocalCacheExp.LIZIZ.getValue()).LIZJ();
        }
        return new RenamedLruCache<String, C526070KdO>(iLIZJ) { // from class: X.0KdP
            @Override // androidx.collection.RenamedLruCache
            public final void entryRemoved(boolean z, String str, C526070KdO oldValue, C526070KdO c526070KdO) {
                String key = str;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                super.entryRemoved(z, key, oldValue, c526070KdO);
                if (z) {
                    Lazy lazy = ContinuePlayCacheHelper.LIZ;
                    ((Keva) ContinuePlayCacheHelper.LIZJ.getValue()).erase(key);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("热歌榜", "click_hot_music"), TuplesKt.to("飙升榜", "click_soar_music"), TuplesKt.to("原创榜", "click_original_music"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("热歌榜", "hot_music"), TuplesKt.to("飙升榜", "soar_music"), TuplesKt.to("原创榜", "original_music"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C532940KoT c532940KoT = InheritEffectUGCConfig.LIZ;
            C532940KoT c532940KoT2 = (C532940KoT) aBManager.getValueSafely(true, "inherit_effect_ugc_config", 31744, C532940KoT.class, c532940KoT);
            if (c532940KoT2 == null) {
                C532940KoT c532940KoT3 = InheritEffectUGCConfig.LIZ;
                return c532940KoT;
            }
            return c532940KoT2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.InheritEffectUGCConfig$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C532940KoT c532940KoT4 = InheritEffectUGCConfig.LIZ;
            return InheritEffectUGCConfig.LIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628421a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("report_new_user_no_did_feed_server_opt_again", -1);
        if (i > -1) {
            return Integer.valueOf(i);
        }
        int iNextInt = new SecureRandom().nextInt(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt("report_new_user_no_did_feed_server_opt_again", iNextInt);
        return Integer.valueOf(iNextInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        int intValue;
        if (!NoDidFeedServerOptAB.LIZ() && !C1IIL.LJFF()) {
            intValue = ABManager.getInstance().getIntValue(true, "async_call_mini_app", 31744, 0);
        } else {
            intValue = 2;
        }
        return Integer.valueOf(intValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        if (ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class)) == null) {
            return null;
        }
        return Integer.valueOf(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getUserPublishActiveness());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "click_schema_lhft_50677252a";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        FeedVerticalColouringExperiment.VerticalColouringConfigure verticalColouringConfigure = (FeedVerticalColouringExperiment.VerticalColouringConfigure) ABManager.getInstance().getValueSafely(true, "feed_vertical_colouring_ab", 31744, FeedVerticalColouringExperiment.VerticalColouringConfigure.class, FeedVerticalColouringExperiment.LIZ);
        if (verticalColouringConfigure == null) {
            return new FeedVerticalColouringExperiment.VerticalColouringConfigure(false, 0.175f, 25.0f, 20, 20, 1);
        }
        return verticalColouringConfigure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "021020";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C0L2Z(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return new C0L2Z(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(new CoroutineName("TabLottieCoroutine")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C503230Jhe(CoroutineExceptionHandler.Key)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "click_schema_lhft_50473201a";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        C0L1A c0l1a = SettingsFileMessageConfig.LIZ;
        try {
            objCreateFailure = (C0L1A) SettingsManager.getInstance().getValueSafely("im_file_message_config_android", C0L1A.class, SettingsFileMessageConfig.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.SettingsFileMessageConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C0L1A c0l1a2 = (C0L1A) objCreateFailure;
        if (c0l1a2 == null) {
            return SettingsFileMessageConfig.LIZ;
        }
        return c0l1a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "021020";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean enableBulletPreRenderGovern;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            enableBulletPreRenderGovern = bulletSettingsProvideBulletSettings.getEnableBulletPreRenderGovern();
        } else {
            enableBulletPreRenderGovern = false;
        }
        return Boolean.valueOf(enableBulletPreRenderGovern);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        long preRenderMaxCacheTime;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            preRenderMaxCacheTime = bulletSettingsProvideBulletSettings.getPreRenderMaxCacheTime();
        } else {
            preRenderMaxCacheTime = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        return Long.valueOf(preRenderMaxCacheTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AhaUtil.Companion.getClass();
        File fileLIZJ = C2376081Ht5.LIZJ();
        Intrinsics.checkNotNull(fileLIZJ);
        File file = new File(fileLIZJ, "/im/document/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        AhaUtil.Companion.getClass();
        File fileLIZJ = C2376081Ht5.LIZJ();
        Intrinsics.checkNotNull(fileLIZJ);
        File file = new File(fileLIZJ, "/im/document/temp");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        long preRenderMinFreeMemory;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            preRenderMinFreeMemory = bulletSettingsProvideBulletSettings.getPreRenderMinFreeMemory();
        } else {
            preRenderMinFreeMemory = 200;
        }
        return Long.valueOf(preRenderMinFreeMemory);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        boolean enableJSBReleaseCache;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            enableJSBReleaseCache = bulletSettingsProvideBulletSettings.getEnableJSBReleaseCache();
        } else {
            enableJSBReleaseCache = false;
        }
        return Boolean.valueOf(enableJSBReleaseCache);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IMKevaConfig.Companion.getClass();
        Map map = (Map) com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIIZZ(C1750190vXK.LIZ().getDownloadedResourceStr(), new TypeToken<ConcurrentHashMap<String, Object>>() { // from class: X.0ArJ
        }.getType());
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object obj;
        try {
            Field it = LynxUIOwner.class.getDeclaredField("mIsFirstLayout");
            Intrinsics.checkNotNullExpressionValue(it, "it");
            it.setAccessible(true);
            Result.m1866constructorimpl(it);
            obj = it;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.fmp.co.FmpCalculator$Companion$mIsFirstLayoutField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        return (Field) obj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(new InterfaceC535550Ksg() { // from class: X.0Ksi
            @Override // X.InterfaceC535550Ksg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC535550Ksg
            public final String getId() {
                return "IMServiceInitTask";
            }

            @Override // X.InterfaceC535550Ksg
            public final List<TaskTrigger> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(C535600Ksl.LIZ);
            }

            @Override // X.InterfaceC535550Ksg
            public final CoroutineDispatcher LIZJ() {
                return Dispatchers.getUnconfined();
            }

            @Override // X.InterfaceC535550Ksg
            public final InterfaceC535610Ksm getTask() {
                return new InterfaceC535610Ksm() { // from class: X.0vdA
                    @Override // X.InterfaceC535610Ksm
                    public final void run() {
                        float fLIZIZ;
                        IMUserNameUseSettings.LIZ.getClass();
                        ImMonitorUserNameModel imMonitorUserNameModel = (ImMonitorUserNameModel) IMUserNameUseSettings.LIZIZ.getValue();
                        if (imMonitorUserNameModel != null) {
                            fLIZIZ = imMonitorUserNameModel.LIZIZ();
                        } else {
                            fLIZIZ = 0.0f;
                        }
                        C1754080vdb.LIZ("im_name_check", fLIZIZ, "im_user_name_sample");
                        C1754080vdb.LIZ("im_view_holder_performance", 1.0f, "im_view_holder_performance_sample");
                        TopKFriendsManager.LJFF();
                        PlatformAbility.LIZIZ.getInnerPush().LJJI();
                        if (!IMServiceInitOptAB.LJI()) {
                            StrategyConfigManager.a.LJIILJJIL();
                        }
                    }
                };
            }
        });
        copyOnWriteArrayList.add(new InterfaceC535550Ksg() { // from class: X.0Ksj
            @Override // X.InterfaceC535550Ksg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC535550Ksg
            public final String getId() {
                return "IMServiceInitSubTask";
            }

            @Override // X.InterfaceC535550Ksg
            public final List<TaskTrigger> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(C535600Ksl.LIZ);
            }

            @Override // X.InterfaceC535550Ksg
            public final CoroutineDispatcher LIZJ() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            }

            @Override // X.InterfaceC535550Ksg
            public final InterfaceC535610Ksm getTask() {
                return new InterfaceC535610Ksm() { // from class: X.0yP3
                    @Override // X.InterfaceC535610Ksm
                    public final void run() {
                        IMModuleTag iMModuleTag = IMModuleTag.INIT;
                        IMLog2.LJIIJ(iMModuleTag, "start init ws", null);
                        WsDependImpl wsDependImpl = WsDependImpl.a;
                        wsDependImpl.LJFF(C1856460yIj.a);
                        wsDependImpl.LJFF(C1856450yIi.a);
                        wsDependImpl.LJFF(C1860060yOX.a);
                        IMLog2.LJIIJ(iMModuleTag, "start init IMCore", null);
                        InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
                        C1726780uvZ listener = C1726780uvZ.a;
                        ((C20433714qi) interfaceC1703210uJYLIZ).LIZ(listener);
                        C1730050v0q.LIZ().getClass();
                        C1748640vUp observer = C1748640vUp.LIZ;
                        Intrinsics.checkNotNullParameter(observer, "observer");
                        ((CopyOnWriteArraySet) GlobalCommandMsgObserver.LIZIZ.getValue()).add(observer);
                        ((C20433714qi) C1730050v0q.LIZ()).LIZ(C529990Kji.a);
                        C1730050v0q.LIZ().getClass();
                        C20434714qs.a.LIZ();
                        C1863770yUW c1863770yUW = C1863770yUW.LIZ;
                        if (!C1863770yUW.LIZIZ) {
                            IMLog2.LJIIJ(iMModuleTag, "start init IMVideoStoryCacheStorage", null);
                            C1289480jYF.LJ(c1863770yUW);
                            C1863770yUW.LIZIZ = true;
                        }
                        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                        Task.call(CallableC1856860yJN.a, Task.UI_THREAD_EXECUTOR);
                        if (UserActiveStatusManager.LJI) {
                            EventBusWrapper.register(UserActiveStatusManager.LIZ);
                        }
                        IMLog2.LJIIJ(iMModuleTag, "start init GroupActivityManager", null);
                        C1726940uvp.LIZJ();
                        OnlineListMonitor.LIZIZ();
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        platformAbility.getInnerPush().LJIIL();
                        EmojiServiceProxy.get().ee().LIZJ();
                        ImFrescoHelper.LIZ.getClass();
                        ImFrescoHelper.LJIILJJIL();
                        C1746440vRH.LJ().getClass();
                        C1746440vRH.LIZIZ();
                        VideoMsgSender.LJFF.getClass();
                        VideoMsgSender.LJFF();
                        SessionCacheManager.LIZ.getClass();
                        SessionCacheManager.LIZLLL();
                        MessageConfManager.LJIIIZ(true, "AwemeImManager", null, null);
                        MessageConfManager.LJIIIIZZ("AwemeImManager", true);
                        C1833720xi3.LJIIIZ(true, "coldLaunch", null, null);
                        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
                        IMLog2.LJIIJ(iMModuleTag, "start initWidget", null);
                        IMWidgetManager.LIZLLL().hashCode();
                        IMWidgetManager.LJI.getClass();
                        C20553215Nv.LIZIZ.LJJIII().LIZJ();
                        C1846380y2T.LIZIZ.LIZIZ().LJ("initForIMBusinessSub");
                        EnterpriseModeManager.LJI("initForIMBusinessSub");
                        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                        C1750140vXF.LJI(0, "initForIMBusinessSub", true);
                        Task.delay(60000L).continueWith((bolts.Continuation<Void, TContinuationResult>) IMInitTaskManager$delayFetchIMConfig$1.a, ImThreadManager.LIZ());
                        ConcurrentHashMap<String, C1737690vDA> concurrentHashMap = RecResponseData.LIZ;
                        Task.call(CallableC1737700vDB.a, ThreadPoolHelper.getIOExecutor());
                        ImCommunicationMisc imCommunicationMisc = ImCommunicationMisc.a;
                        imCommunicationMisc.LIZLLL();
                        imCommunicationMisc.LIZJ();
                        ImExceptionMonitor.LIZ.LJIJ();
                        platformAbility.getInnerPush().LJJIII();
                        C1735020v8r.LIZIZ();
                        ShareVideoTaskManager.LIZ.getClass();
                        ShareVideoTaskManager.LIZLLL(true);
                        platformAbility.getHuoLongGuo().init();
                        CopyOnWriteArrayList<InterfaceC1753990vdS> copyOnWriteArrayList2 = C1753980vdR.LIZ;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        C1753980vdR.LIZ.add(listener);
                        DBHelper.LJIILJJIL();
                        Task.delay(4000L).continueWith((bolts.Continuation<Void, TContinuationResult>) C1847990y54.a, ImThreadManager.LIZ());
                    }
                };
            }
        });
        copyOnWriteArrayList.add(new InterfaceC535550Ksg() { // from class: X.0Ksh
            @Override // X.InterfaceC535550Ksg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC535550Ksg
            public final String getId() {
                return "IMBootFinishTask";
            }

            @Override // X.InterfaceC535550Ksg
            public final List<TaskTrigger> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(C535590Ksk.LIZ);
            }

            @Override // X.InterfaceC535550Ksg
            public final CoroutineDispatcher LIZJ() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            }

            @Override // X.InterfaceC535550Ksg
            public final InterfaceC535610Ksm getTask() {
                return new InterfaceC535610Ksm() { // from class: X.0yTf
                    @Override // X.InterfaceC535610Ksm
                    public final void run() {
                        if (IMOptSubThreadExperiment.INSTANCE.optMainThreadInit()) {
                            ExamReportApi.LIZ.getClass();
                            ExamReportApi.Companion.LIZJ();
                        }
                        if (C1863250yTg.LIZ) {
                            IMLog iMLog = IMLog.LIZ;
                        } else {
                            C1863250yTg.LIZ = true;
                            IMLog2.LJIIJ(IMModuleTag.INIT, "IMTaskSchedulerUtils init done", null);
                            PlatformAbility.LIZIZ.getLego().LJI(new InterfaceC1237800iCt() { // from class: X.0yYi
                                @Override // X.InterfaceC1237800iCt
                                public final TriggerTypeStub triggerType() {
                                    return TriggerTypeStub.TASK_BOOT_FINISH;
                                }

                                @Override // X.InterfaceC1237800iCt
                                public final WorkTypeStub type() {
                                    return WorkTypeStub.BOOT_FINISH;
                                }

                                @Override // X.InterfaceC1237800iCt
                                public final int targetProcess() {
                                    PlatformAbility.LIZIZ.getLego().LIZ();
                                    return 1;
                                }

                                @Override // X.InterfaceC1237800iCt
                                public final void run() {
                                    IMLog.i("schedule boot finish");
                                    if (IMB2CPushRefreshEnable.LIZ()) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("schedule PushRefreshInitTask with delay ");
                                        long j = IMB2CPushRefreshRegisterDelay.LIZIZ;
                                        sb.append(j);
                                        IMLog.i(StringBuilderCache.release(sb));
                                        Task.delay(j).continueWith(new bolts.Continuation() { // from class: X.0yYh
                                            @Override // bolts.Continuation
                                            public final Object then(Task task) {
                                                new RunnableC1866350yYg().run();
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        ImTask.callInBackground("IMBootFinishTask_run", new Callable() { // from class: X.0yTd
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                if (PlatformAbility.LIZIZ.getFamiliarFeed().LJ()) {
                                    FamiliarListFetcher.LIZIZ = null;
                                    Task.call(CallableC1863230yTe.a, ImThreadManager.LJFF());
                                }
                                return Unit.INSTANCE;
                            }
                        });
                        IMTemplateManager.LIZ();
                    }
                };
            }
        });
        return new C535540Ksf(copyOnWriteArrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C505030JkY c505030JkY = IMConsecutiveChatResetConfig.LIZ;
            C505030JkY c505030JkY2 = (C505030JkY) settingsManager.getValueSafely("im_consecutive_chat_reset_config", C505030JkY.class, c505030JkY);
            if (c505030JkY2 != null) {
                return c505030JkY2;
            }
            return c505030JkY;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.str4.fak1.con1.IMConsecutiveChatResetConfig$data$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return IMConsecutiveChatResetConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveOuterService.LLLLLLIL().LLL().getClass();
        sb.append(Live.getLiveDomain());
        return (CustomizedFreeStrategyRequest.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(CustomizedFreeStrategyRequest.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            CameraComposerSettings cameraComposerSettings = ComposerShootWayCheckerSettings.LIZ;
            CameraComposerSettings cameraComposerSettings2 = (CameraComposerSettings) settingsManager.getValueSafely("debug_camera_composer_settings", CameraComposerSettings.class, cameraComposerSettings);
            if (cameraComposerSettings2 != null) {
                return cameraComposerSettings2;
            }
            return cameraComposerSettings;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.ComposerShootWayCheckerSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return ComposerShootWayCheckerSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        int i;
        AsyncService.Companion companion = AsyncService.Companion;
        if (((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().isOnlySaveToDouyin()) {
            i = 2;
        } else if (((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().isSaveToLocalAndDouyin()) {
            i = 3;
        } else {
            i = 1;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        gsonBuilder.registerTypeAdapter(CanvasVideoData.class, new CanvasVideoDataUpdateAdapter());
        gsonBuilder.registerTypeAdapter(InfiniProjectDraftData.class, new InfiniDraftDeserializer());
        gsonBuilder.registerTypeAdapter(Integer.TYPE, new BooleanAsIntTypeAdapter());
        return gsonBuilder.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        LiveOuterService.LLLLLLIL().LLL().getClass();
        sb.append(Live.getLiveDomain());
        return (PaymentSettingAPI.API) CreativeNetworkFactory.LIZ(StringBuilderCache.release(sb), PaymentSettingAPI.API.class, 1019, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ContentUnderstandingApiRx.LIZ.getClass();
        C0JX7 c0jx7 = (C0JX7) ContentUnderstandingApiRxKt.LIZ.getValue();
        if (c0jx7 != null) {
            return (ContentUnderstandingApiRx) c0jx7.creativeNetworkApi(CreativeNetworkFactory.LIZJ(), ContentUnderstandingApiRx.class, 2102, true, null, null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "click_schema_lhft_50677252a";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        CKTemplateSocialInfoHandler.SocialNetworkApi.LIZ.getClass();
        return CKTemplateSocialInfoHandler.SocialNetworkApi.Companion.LIZIZ.getValue().requestPreciseUserInfo(new C0A97(1, 1, Long.parseLong(C2268221DjV.LIZ().getAccountService().getCurrentUserID()), Integer.valueOf(C765500Tth.LIZ())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        IConfigService iConfigServiceConfigService;
        ICacheService iCacheServiceCacheConfig;
        Object obj = null;
        try {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iConfigServiceConfigService = orNull.configService()) != null && (iCacheServiceCacheConfig = iConfigServiceConfigService.cacheConfig()) != null) {
                objCreateFailure = iCacheServiceCacheConfig.applyShortVideoCacheDir("local_videos");
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.uti.IsolatedCacheStorageManager$destDir$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        IAVMonitorService iAVMonitorServiceMonitorService;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iAVMonitorServiceMonitorService = iExternalService.monitorService()) != null) {
            return iAVMonitorServiceMonitorService.provideMobService();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ChallengeRecommendApiRx.LIZ.getClass();
        C0JX7 c0jx7 = (C0JX7) ChallengeRecommendApiRxKt.LIZ.getValue();
        if (c0jx7 != null) {
            return (ChallengeRecommendApiRx) c0jx7.creativeNetworkApi("https://aweme.snssdk.com", ChallengeRecommendApiRx.class, 1121, true, null, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        C2ImageDiskCacheOpt c2ImageDiskCacheOpt = C2ImageDiskCacheOpt.LIZ;
        try {
            objCreateFailure = (C534810KrU) ABManager.getInstance().getValueSafely(true, "c2_image_disk_cache_opt", 31744, C534810KrU.class, C2ImageDiskCacheOpt.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.com.c2_image.ab.C2ImageDiskCacheOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C534810KrU c534810KrU = (C534810KrU) objCreateFailure;
        if (c534810KrU == null) {
            return C2ImageDiskCacheOpt.LIZIZ;
        }
        return c534810KrU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        try {
            objCreateFailure = C2268221DjV.LIZ().LIZ().getFileProvider().LJ("local_images");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.LocalImageCache$cacheDir$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map<java.lang.String, X.07wF>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        ?? linkedHashMap;
        try {
            linkedHashMap = new LinkedHashMap();
            Map map = (Map) SettingsManager.getInstance().getValue("im_spam_message_setting", Map.class);
            Intrinsics.checkNotNull(map);
            for (Map.Entry entry : map.entrySet()) {
                C2065207wF c2065207wF = (C2065207wF) com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(C2065207wF.class, com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(entry.getValue()));
                if (c2065207wF != null) {
                    linkedHashMap.put(entry.getKey(), c2065207wF);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.SpamMsgTextConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            linkedHashMap = SpamMsgTextConfig.LIZ;
        }
        if (linkedHashMap == 0) {
            return SpamMsgTextConfig.LIZ;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$385(kotlin.jvm.internal.AFLambdaS309S0000000_12 r4) {
        /*
            com.ss.android.ugc.aweme.im.IMShootTogetherFaceDetectConfig r0 = com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker.LIZLLL()
            int r0 = r0.getExp()
            if (r0 == 0) goto L41
            X.0GU1 r4 = com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker.LJ()
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker.LIZ
            com.ss.android.ugc.aweme.im.IMShootTogetherFaceDetectConfig r0 = com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker.LIZLLL()
            java.lang.String r3 = r0.getEffectId()
            if (r3 != 0) goto L1c
            java.lang.String r3 = "65748354"
        L1c:
            if (r1 == 0) goto L44
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherChecker.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r4.LJIJJ(r0)
            if (r0 == 0) goto L44
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadEffect "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " cache available"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.tools.infini.im.IMShootTogetherMob.LIZIZ(r0)
        L41:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            r0 = 1
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r3
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            X.0LAm r1 = new X.0LAm
            r1.<init>()
            r0 = 0
            r4.LIZ(r2, r0, r1)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS309S0000000_12.invoke$385(kotlin.jvm.internal.AFLambdaS309S0000000_12):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.AnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            Lazy lazy = AnchorPublishExtensionStarSetting.LIZ;
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("coupon_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.CouponAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            Lazy lazy = CouponAnchorPublishExtensionStarSetting.LIZ;
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("game_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.GameAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("live_reverse_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.LiveReserveAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("medium_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.MediumAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("micro_app_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.MicroAppAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("post_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.PostAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("eccommon_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.an.ab.ECCommonAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        Object objCreateFailure;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAnchorsPermissionCheckOpen()) {
            return Boolean.FALSE;
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("general_anchor_publish_extension_star_setting", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.GeneralAnchorPublishExtensionStarSetting$showStarAtlasAnchor$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.TRUE;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(51L);
        linkedHashSet.add(5L);
        linkedHashSet.add(2L);
        linkedHashSet.add(31L);
        linkedHashSet.add(24L);
        linkedHashSet.add(87L);
        linkedHashSet.add(83L);
        linkedHashSet.add(108L);
        linkedHashSet.add(105L);
        linkedHashSet.add(104L);
        linkedHashSet.add(7L);
        linkedHashSet.add(12L);
        linkedHashSet.add(77L);
        linkedHashSet.add(30L);
        linkedHashSet.add(8L);
        linkedHashSet.add(168L);
        linkedHashSet.add(27L);
        if (ImOnceViewShowExperiment.LIZ()) {
            linkedHashSet.add(91L);
            linkedHashSet.add(92L);
        }
        linkedHashSet.add(118L);
        linkedHashSet.add(111L);
        linkedHashSet.add(116L);
        linkedHashSet.add(110L);
        linkedHashSet.add(117L);
        linkedHashSet.add(154L);
        return linkedHashSet;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(5, new C1226040htv(new int[]{-11249065, -14004675}, new float[]{0.0f, 1.0f})), TuplesKt.to(6, new C1226040htv(new int[]{-11843733, -9874081, -8952998}, new float[]{0.0f, 0.6f, 1.0f})), TuplesKt.to(7, new C1226040htv(new int[]{-11968942, -10724593}, new float[]{0.0f, 1.0f})), TuplesKt.to(8, new C1226040htv(new int[]{-11901064, -13346444, -15125167}, new float[]{0.0f, 0.5f, 1.0f})));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(1, new C1226040htv(new int[]{-3222318, -4794439}, new float[]{0.0f, 1.0f})), TuplesKt.to(2, new C1226040htv(new int[]{-5397030, -997157, -1059131}, new float[]{0.0f, 0.6f, 1.0f})), TuplesKt.to(3, new C1226040htv(new int[]{-4202032, -274834}, new float[]{0.0f, 1.0f})), TuplesKt.to(4, new C1226040htv(new int[]{-4529433, -5058588, -9131038}, new float[]{0.0f, 0.5f, 1.0f})));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS309S0000000_12 aFLambdaS309S0000000_12) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("album", C739390Ssg.LIZJ(R.string.__res_0x7f110e56)), TuplesKt.to("now", C739390Ssg.LIZJ(R.string.__res_0x7f11743f)), TuplesKt.to("split", C739390Ssg.LIZJ(R.string.__res_0x7f117428)), TuplesKt.to("live_photo", C739390Ssg.LIZJ(R.string.__res_0x7f117439)), TuplesKt.to("mv", C739390Ssg.LIZJ(R.string.__res_0x7f11743c)), TuplesKt.to(UGCMonitor.TYPE_PHOTO, C739390Ssg.LIZJ(R.string.__res_0x7f117445)), TuplesKt.to("quickshoot", C739390Ssg.LIZJ(R.string.__res_0x7f11742f)), TuplesKt.to("text", C739390Ssg.LIZJ(R.string.__res_0x7f11744f)), TuplesKt.to("scan", C739390Ssg.LIZJ(R.string.__res_0x7f11744d)), TuplesKt.to("live", C739390Ssg.LIZJ(R.string.__res_0x7f11743a)), TuplesKt.to("sticker_theme", C739390Ssg.LIZJ(R.string.__res_0x7f117451)), TuplesKt.to("photo_m", C739390Ssg.LIZJ(R.string.__res_0x7f117446)), TuplesKt.to("video_15s", C739390Ssg.LIZJ(R.string.__res_0x7f117428)), TuplesKt.to("video_60s", C739390Ssg.LIZJ(R.string.__res_0x7f11742a)), TuplesKt.to("video_3m", C739390Ssg.LIZJ(R.string.__res_0x7f117429)), TuplesKt.to("picture_album", C739390Ssg.LIZJ(R.string.__res_0x7f110e56)), TuplesKt.to("aigc", C739390Ssg.LIZJ(R.string.__res_0x7f117423)));
    }
}
