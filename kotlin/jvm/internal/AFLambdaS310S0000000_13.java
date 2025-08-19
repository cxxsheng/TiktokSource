package kotlin.jvm.internal;

import X.AbstractC547890LUa;
import X.AbstractC567930M9c;
import X.C0IIC;
import X.C0LRO;
import X.C0LS1;
import X.C0LTU;
import X.C0LWZ;
import X.C0LXD;
import X.C0LXF;
import X.C0LZS;
import X.C0M0R;
import X.C0M0S;
import X.C0M0T;
import X.C0M25;
import X.C0M6K;
import X.C0M7R;
import X.C0M92;
import X.C0M93;
import X.C0M9C;
import X.C0M9M;
import X.C0M9X;
import X.C0MAR;
import X.C0MDA;
import X.C0MF2;
import X.C0MI9;
import X.C0MO2;
import X.C0MWK;
import X.C0MXM;
import X.C1211300hW9;
import X.C1320950kN0;
import X.C14HE;
import X.C15AS;
import X.C1702170uHs;
import X.C1723670uqY;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1804430wwo;
import X.C1831510xeU;
import X.C1846730y32;
import X.C1892540zEv;
import X.C1893890zH6;
import X.C1900090zR6;
import X.C19QF;
import X.C1B49;
import X.C20548315Ly;
import X.C2070507x6;
import X.C21331418Td;
import X.C21580619Qz;
import X.C2203161B4l;
import X.C2249061Cth;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2376091Ht6;
import X.C2405581IzZ;
import X.C2405591Iza;
import X.C404130FmC;
import X.C464000I1j;
import X.C546700LPl;
import X.C547340LRx;
import X.C548700LXd;
import X.C548970LYe;
import X.C549470La2;
import X.C549840Lad;
import X.C550080Lb1;
import X.C550430Lba;
import X.C551470LdG;
import X.C552500Lev;
import X.C552601yr;
import X.C552690LfE;
import X.C552720LfH;
import X.C552920Lfb;
import X.C554700LiT;
import X.C555230LjK;
import X.C555340LjV;
import X.C556170Lkq;
import X.C556460LlJ;
import X.C556480LlL;
import X.C557200LmV;
import X.C558200Lo7;
import X.C558860LpB;
import X.C559630LqQ;
import X.C561650Ltg;
import X.C562990Lvq;
import X.C563170Lw8;
import X.C563300LwL;
import X.C563310LwM;
import X.C563400LwV;
import X.C566890M5c;
import X.C567040M5r;
import X.C568180MAb;
import X.C569040MDj;
import X.C569740MGb;
import X.C575190MaQ;
import X.C575240MaV;
import X.C575420Man;
import X.C575840MbT;
import X.C576810Md2;
import X.C576820Md3;
import X.C577030MdO;
import X.C577050MdQ;
import X.C577320Mdr;
import X.C580540Mj3;
import X.C580570Mj6;
import X.C581550Mkg;
import X.C582100MlZ;
import X.C582120Mlb;
import X.C920003bv;
import X.C928130a9Q;
import X.InterfaceC1772780w7l;
import X.InterfaceC550290LbM;
import X.InterfaceC555310LjS;
import X.InterfaceC577330Mds;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.os.HandlerCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import cn.ever.cloud.utils.error.ErrorCode;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.config.bean.ViewVirtualNode;
import com.bytedance.android.accessibilityLib_Core.config.remote.step.ApplyStep;
import com.bytedance.android.accessibilityLib_Core.config.remote.step.ParseStep;
import com.bytedance.android.accessibilityLib_Core.config.remote.step.TransferStep;
import com.bytedance.android.accessibilityLib_Core.config.remote.step.ViewIdReplaceStep;
import com.bytedance.android.accessibilityLib_Core.processor.RemoteConfigProcessor;
import com.bytedance.android.accessibilityLib_Core.processor.ViewAccessibilityDelegateProcessor;
import com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import com.bytedance.creativex.mediaimport.repository.api.QueryParamFunctionsKt;
import com.bytedance.creativex.mediaimport.repository.api.UnaryOperator;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultQueryParamsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSettingV2;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.popviewmanager.debug.UnitUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfigV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.strategy.HttpUpload;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedDetailPageSearchExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.helper.FixSizeLinkedList;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2DiskCacheHandler;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2RecDiskClearExp;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputAlignAB;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.detail.ab.DetailFeedOptPageSelectAB;
import com.ss.android.ugc.aweme.detail.ab.FixBottomViewState;
import com.ss.android.ugc.aweme.detail.ab.JxAppSelectUgDebarSettings;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.navigation.DefaultStyleTopNavComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentBottomBarComponent;
import com.ss.android.ugc.aweme.detect.DetectServiceImpl;
import com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.experiment.DetailFeedAdaptationOpt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.bottombar.operation.BottomInputComponentOperation;
import com.ss.android.ugc.aweme.feed.bottombar.operation.SearchInputComponentOperation;
import com.ss.android.ugc.aweme.feed.bottombar.operation.Side;
import com.ss.android.ugc.aweme.feed.bottombar.operation.StoryReplyBottomView;
import com.ss.android.ugc.aweme.feed.cocreate.live.CoCreateFetcherExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedHolderSelectedFixInDetail;
import com.ss.android.ugc.aweme.feed.experiment.JXAppBannerExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.RollingDigitView;
import com.ss.android.ugc.aweme.follow.redpoint.FollowOftenWatchLabelFrequencyManager;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IncentiveCoreEventServiceDummy;
import com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager;
import com.ss.android.ugc.aweme.homepage.operation.data.HomeOperationDataManager;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundAB;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.abtest.IMDisableScrollBottomMsgTypeSettings;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMFireWidgetGuideSetting;
import com.ss.android.ugc.aweme.im.abtest.IMHistoryRefMsgConfigSettings;
import com.ss.android.ugc.aweme.im.abtest.IMMsgBubbleDressUpSetting;
import com.ss.android.ugc.aweme.im.abtest.IMWidgetAliveNoticeSetting;
import com.ss.android.ugc.aweme.im.abtest.IMWidgetGuideSetting;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumDataUpdateExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumGestureExp;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumPartPermissionOptExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImColorCardBugfixExp;
import com.ss.android.ugc.aweme.im.abtest.ImCustomerAutoReplayConfig;
import com.ss.android.ugc.aweme.im.abtest.ImCustomerServiceSettings;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.abtest.ImExternalThreadMessageBlockListSetting;
import com.ss.android.ugc.aweme.im.abtest.ImGroupAQSetting;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.ImPickerPostOpt;
import com.ss.android.ugc.aweme.im.abtest.ImXplanInteractiveStyleSetting;
import com.ss.android.ugc.aweme.im.abtest.MessageTypeData;
import com.ss.android.ugc.aweme.im.abtest.PlogMsgCodeSettings;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeRefreshTimeIntervalConfigExperiment;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeSupportWhiteMsgConfigExperiment;
import com.ss.android.ugc.aweme.im.abtest.SmartAssistantConfigUrlSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.SupportEmojiMsgWhiteListSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.IMSendGuideToMayaMessageContentSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.ABMediaMessageCoverOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.SettingsMediaMessageCoverConfig;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGViewModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeKeva;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeNetApi;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.UploadThemeBgUseCase;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper.IMEditVideoPlayHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.helper.MediaPlayHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonCreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ApplyJoinGroupSourceTemplate;
import com.ss.android.ugc.aweme.im.group.impl.business.album.api.ISharedAlbumApi;
import com.ss.android.ugc.aweme.im.group.impl.business.album.config.settings.SharedAlbumMsgWhiteListSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumUIConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.api.ICollectMedialApi;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.GroupCollectConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.GroupCollectMsgWhiteListSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.exp.IMGroupCollectExp;
import com.ss.android.ugc.aweme.im.picker.preload.PickerNitaPreloader;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABGroupCreateSuccessSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.CheckConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ExternalRefDowngradeConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFMsgCardExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSocialGroupCreateGuildSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSpecificAweTypeSupportStatusSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAlbumCheckSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImVideoLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.MsgDowngradeConfigExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.OutShareBehaviorInfoData;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsImageUploadConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.SireDowngradeConfigExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoSharePanelSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.IMAIGroupPhotoSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootTogetherSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.MsgCardContentConfigModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.setting.ImAIBotUserClickOpen;
import com.ss.android.ugc.aweme.im.sdk.share.model.LruLinkedHashMap;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeRecentShareContact;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImAnimatedWhiteListSetting;
import com.ss.android.ugc.aweme.im.service.model.IMBottomOperationType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.settings.IMAchieveAddPetWidgetGuideExp;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpExp;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpGuideExp;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager;
import com.ss.android.ugc.aweme.im.streak.widget.SingleStreakPetWidgetGuideLogic;
import com.ss.android.ugc.aweme.im.utils.IIMNoticeClickSpanApi;
import com.ss.android.ugc.aweme.image.experiment.ABMLFirstFeedCacheCustomCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.mid.JxAppBottomView;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelRefreshStyleOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLViewLoadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheCardPlayExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.BaseCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PadCacheRepository;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.mob.DetectServiceMob;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedJingxuanCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.rank.api.search.ISearchOutFeedDelegate;
import com.ss.android.ugc.aweme.rank.impl.search.warpper.SearchOutFeedDelegateWrapper;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppBannerClientFrequencyExperiment;
import com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter.TypeWriterService;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import com.ss.android.ugc.aweme.search.intermediate.FeedSearchIntermediateLynxHelper;
import com.ss.android.ugc.aweme.search.model.GuideBarClientFrequencyManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomView;
import com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterConfigSettings;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.xbiz.CreationXBizConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterFinishedFragment;
import com.ss.android.ugc.aweme.young.SchoolDailyButtonBottomView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.closefriends.editor.brush.BrushEffectHelp;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.android.editor.track.frame.EditAbility;
import com.ss.ugc.aweme.LifePoiFeedButtonBarStruct;
import com.ss.ugc.aweme.LifePoiFeedButtonStruct;
import com.ss.ugc.aweme.SelectUGBarInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public class AFLambdaS310S0000000_13 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(423);
    public final int $t;

    public static AFLambdaS310S0000000_13 get$arr$(int i) {
        AFLambdaS310S0000000_13 aFLambdaS310S0000000_13 = (AFLambdaS310S0000000_13) arr$.get(i);
        if (aFLambdaS310S0000000_13 != null) {
            return aFLambdaS310S0000000_13;
        }
        arr$.compareAndSet(i, null, new AFLambdaS310S0000000_13(i));
        return (AFLambdaS310S0000000_13) arr$.get(i);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS310S0000000_13(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C563300LwL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_author_send_switch", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C563170Lw8();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Keva.getRepo("SearchBottomGuideView");
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C563310LwM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Keva.getRepo("follow_feed_cache");
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ActivityStack.OnAppBackGroundListener() { // from class: X.0LtG
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                HomeCombineDataManager.LJI = true;
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                if (HomeCombineDataManager.LJI) {
                    HomeCombineDataManager homeCombineDataManager = HomeCombineDataManager.LIZ;
                    CombineRequestScene combineRequestScene = CombineRequestScene.HOT_LAUNCH;
                    homeCombineDataManager.getClass();
                    HomeCombineDataManager.LIZLLL(combineRequestScene);
                }
                HomeCombineDataManager.LJI = false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new IAccountService.ILoginOrLogoutListener() { // from class: X.0LtH
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "HomeCombineDataManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                HomeCombineDataManager homeCombineDataManager = HomeCombineDataManager.LIZ;
                CombineRequestScene combineRequestScene = CombineRequestScene.ACCOUNT_CHANGE;
                homeCombineDataManager.getClass();
                HomeCombineDataManager.LIZLLL(combineRequestScene);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return C561650Ltg.LIZIZ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new JsonParser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new IAccountService.ILoginOrLogoutListener() { // from class: X.0LtV
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "HomeOperationDataManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (!z) {
                    return;
                }
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                HomeOperationDataManager.LIZLLL.clear();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new JsonParser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0LXD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new Object() { // from class: X.0Lxc
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new AppWindows();
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C552601yr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("KeyBoardHeightSp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C1702170uHs();
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return CoroutineScopeKt.MainScope();
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        return C0MXM.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        return C0MXM.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NitaViewFactory() { // from class: X.0MRJ
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMLog.LIZJ("openChannel need load tools plugin , but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C552500Lev();
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Keva.getRepo("im_ka_manager_repo");
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0M6K();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new IMEditVideoPlayHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return C0M9X.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NextLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new MediaPlayHelper();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return DefaultQueryParamsKt.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMLog.LIZJ("openChannel need load tools plugin , but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0M9C();
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new NitaViewFactory() { // from class: X.0MRI
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new PickerNitaPreloader();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new CopyOnWriteArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ViewVirtualNode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C557200LmV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new FakeRecentShareContact();
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new InterfaceC555310LjS() { // from class: X.0Lez
            @Override // X.InterfaceC555310LjS
            public final Class<? extends RipsServiceLogic> LJIILJJIL() {
                return SingleStreakPetWidgetGuideLogic.class;
            }

            @Override // X.InterfaceC555310LjS
            public final long LIZIZ() {
                return C1748600vUl.LIZJ();
            }

            @Override // X.InterfaceC555310LjS
            public final void LIZJ() {
                ImStreakPetWidgetManager.LIZ.getClass();
                if (ImStreakPetWidgetManager.LJ()) {
                    if (((Boolean) IMAchieveAddPetWidgetGuideExp.LIZ.getValue()).booleanValue()) {
                        PlatformAbility.LIZIZ.getUg().LIZIZ("im_streak_pet_widget_guide_lynx");
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ImStreakPetWidgetManager_init");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0LfC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ImStreakPetWidgetManager.LIZ.getClass();
                            ImStreakPetWidgetManager.LJIIJJI();
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            platformAbility.getAccount().LJIJJ(new InterfaceC19389010mb() { // from class: X.0Lf3
                                @Override // X.InterfaceC19389010mb
                                public final String getListenerTag() {
                                    return "ImStreakPetWidgetManager";
                                }

                                @Override // X.InterfaceC19389010mb
                                public final void onUserInfoUpdate(User user, User p1) {
                                    Intrinsics.checkNotNullParameter(p1, "p1");
                                }

                                @Override // X.InterfaceC19389010mb
                                public final void onUserLogin(User user) {
                                    C552550Lf0.LIZ.clear();
                                    C552550Lf0.LIZIZ.clear();
                                    C552550Lf0.LIZJ = null;
                                    ImStreakPetWidgetManager.LIZ.LJIIJ();
                                }

                                @Override // X.InterfaceC19389010mb
                                public final void onUserLogout(User p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    C552550Lf0.LIZ.clear();
                                    C552550Lf0.LIZIZ.clear();
                                    C552550Lf0.LIZJ = null;
                                    ImStreakPetWidgetManager.LIZ.LJIIJ();
                                }

                                @Override // X.InterfaceC19389010mb
                                public final void onUserSwitched(User p0, User p1) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    Intrinsics.checkNotNullParameter(p1, "p1");
                                    C552550Lf0.LIZ.clear();
                                    C552550Lf0.LIZIZ.clear();
                                    C552550Lf0.LIZJ = null;
                                    ImStreakPetWidgetManager.LIZ.LJIIJ();
                                }
                            });
                            platformAbility.getSecurityCompliance().LJ(new InterfaceC2252341Cyz() { // from class: X.0LfD
                                @Override // X.InterfaceC2252341Cyz
                                public final void onReceiveServerStatus(boolean z) {
                                    ImStreakPetWidgetManager.LIZ.LJIIJ();
                                }

                                @Override // X.InterfaceC2252341Cyz
                                public final void onTeenModeStatusChange(boolean z) {
                                    ImStreakPetWidgetManager.LIZ.LJIIJ();
                                }
                            }, false);
                        }
                    }, 5000L);
                }
            }

            @Override // X.InterfaceC555310LjS
            public final void LJ(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                ImStreakPetWidgetManager.LIZ.getClass();
                ImStreakPetWidgetManager.LJIIL(conversationId, false);
            }

            @Override // X.InterfaceC555310LjS
            public final boolean LJIIJJI(String secUid) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                if (C552550Lf0.LIZIZ.get(secUid) != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC555310LjS
            public final void LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ImStreakPetWidgetManager.LIZ.getClass();
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager onDisabled}", null, 6);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setStreakPetWidgetUidMap("");
                ImStreakPetWidgetManager.LJIIJJI();
            }

            @Override // X.InterfaceC555310LjS
            public final void LJFF(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                int[] widgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) C552540Lez.class));
                ImStreakPetWidgetManager imStreakPetWidgetManager = ImStreakPetWidgetManager.LIZ;
                Intrinsics.checkNotNull(widgetIds);
                imStreakPetWidgetManager.getClass();
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImStreakPetWidgetManager onEnabled: ");
                String string = Arrays.toString(widgetIds);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
                if (!ImStreakPetWidgetManager.LJ()) {
                    for (int i : widgetIds) {
                        ImStreakPetWidgetManager.LIZIZ.getClass();
                        C555290LjQ.LIZIZ(i, context);
                    }
                    return;
                }
                ImStreakPetWidgetManager.LIZJ(context, true, false, widgetIds);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC555310LjS
            public final void LJIIL(List<Message> list) {
                long jLongValue;
                Intrinsics.checkNotNullParameter(list, "list");
                ImStreakPetWidgetManager.LIZ.getClass();
                if (ImStreakPetWidgetManager.LJ()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        Message message = (Message) obj;
                        ImStreakPetWidgetManager.LIZ.getClass();
                        if (C20456814uR.LIZJ(message) && !message.isSelf() && !IMWidgetManager.LIZLLL().LJI().contains(message.getSecSender()) && C552550Lf0.LIZ().contains(message.getSecSender())) {
                            String secSender = message.getSecSender();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (secSender == null) {
                                jLongValue = System.currentTimeMillis();
                            } else {
                                Long l = ImStreakPetWidgetManager.LIZJ.get(secSender);
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                            }
                            if (jCurrentTimeMillis - jLongValue >= ((Number) ImStreakPetWidgetManager.LJII.getValue()).intValue()) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String secSender2 = ((Message) it.next()).getSecSender();
                        if (secSender2 == null) {
                            secSender2 = "";
                        }
                        arrayList2.add(secSender2);
                    }
                    Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
                    if (!set.isEmpty()) {
                        ImStreakPetWidgetManager.LIZJ(C1740710vI2.LIZJ(), false, false, ImStreakPetWidgetManager.LIZ(CollectionsKt___CollectionsKt.toList(set)));
                        for (Object secUid : set) {
                            ImStreakPetWidgetManager.LIZ.getClass();
                            Intrinsics.checkNotNullParameter(secUid, "secUid");
                            ImStreakPetWidgetManager.LIZJ.put(secUid, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
            }

            @Override // X.InterfaceC555310LjS
            public final boolean LJII(String conversationId, boolean z) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                return ImStreakPetWidgetGuideHelper.LIZ(conversationId, z);
            }

            @Override // X.InterfaceC555310LjS
            public final void LJIILL(long j, String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                ImStreakPetWidgetGuideHelper.LIZLLL(j, conversationId);
            }

            @Override // X.InterfaceC555310LjS
            public final void LJI(int i, String secUid) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                ImStreakPetWidgetManager.LIZ.getClass();
                if (!ImStreakPetWidgetManager.LJ()) {
                    C555290LjQ c555290LjQ = ImStreakPetWidgetManager.LIZIZ;
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    c555290LjQ.getClass();
                    C555290LjQ.LIZIZ(i, contextLIZJ);
                    return;
                }
                C552550Lf0.LIZJ(i, secUid);
                ImStreakPetWidgetManager.LJIIJJI();
                C555290LjQ c555290LjQ2 = ImStreakPetWidgetManager.LIZIZ;
                Context contextLIZJ2 = C1740710vI2.LIZJ();
                c555290LjQ2.getClass();
                C555290LjQ.LIZIZ(i, contextLIZJ2);
                ImStreakPetWidgetManager.LIZJ(C1740710vI2.LIZJ(), false, false, new int[]{i});
            }

            @Override // X.InterfaceC555310LjS
            public final void LIZLLL(Context context, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                ImStreakPetWidgetManager.LIZ.getClass();
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImStreakPetWidgetManager onUpdate: ");
                String string = Arrays.toString(widgetIds);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
                if (!ImStreakPetWidgetManager.LJ()) {
                    for (int i : widgetIds) {
                        ImStreakPetWidgetManager.LIZIZ.getClass();
                        C555290LjQ.LIZIZ(i, context);
                    }
                    return;
                }
                ImStreakPetWidgetManager.LIZJ(context, true, false, widgetIds);
            }

            @Override // X.InterfaceC555310LjS
            public final void LJIIJ(Context context, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                ImStreakPetWidgetManager.LIZ.getClass();
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImStreakPetWidgetManager onDeleted: ");
                String string = Arrays.toString(widgetIds);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb.append(string);
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), null, 6);
                for (int i : widgetIds) {
                    HashMap mapLIZIZ = C552550Lf0.LIZIZ();
                    mapLIZIZ.remove(Integer.valueOf(i));
                    String strLJIIIZ = GsonUtil.LJIIIZ(mapLIZIZ);
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setStreakPetWidgetUidMap(strLJIIIZ);
                }
                ImStreakPetWidgetManager.LJIIJJI();
            }

            @Override // X.InterfaceC555310LjS
            public final View LJIIIZ(Context context, String conversationId) {
                C552510Lew c552510LewLJI;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                String strLJIILJJIL;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(context, "context");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                Bitmap bitmap = null;
                if (conversationLJII == null) {
                    return null;
                }
                String secUid = ConversationExtKt.LJIJ(conversationLJII);
                if (secUid != null && secUid.length() != 0) {
                    Intrinsics.checkNotNullParameter(secUid, "secUid");
                    C552500Lev c552500Lev = C552550Lf0.LIZIZ.get(secUid);
                    if (IMStreakPetWidgetWebpExp.LIZ()) {
                        if (IMStreakPetWidgetWebpGuideExp.LIZ() && c552500Lev != null && (strLJIILJJIL = c552500Lev.LJIILJJIL()) != null && strLJIILJJIL.length() > 0) {
                            return C552530Ley.LJFF(context, c552500Lev, false);
                        }
                        return C552530Ley.LJFF(context, c552500Lev, true);
                    }
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d17ab, (ViewGroup) null);
                    ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m4x);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nau);
                    IMResManager iMResManager = IMResManager.LIZ;
                    ResFetchScene resFetchScene = ResFetchScene.WIDGET;
                    iMResManager.getClass();
                    String strLIZIZ = IMResManager.LIZIZ(resFetchScene, "guide@3x.png");
                    if (strLIZIZ != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZIZ)) != null && imImageView != null) {
                        imImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    }
                    if (c552500Lev != null && (c552510LewLJI = c552500Lev.LJI()) != null) {
                        bitmap = c552510LewLJI.LJIIIZ;
                    }
                    imageView.setImageBitmap(bitmap);
                    Intrinsics.checkNotNull(viewInflate);
                    return viewInflate;
                }
                C20553215Nv.LIZIZ.LJJIIZI("getStreakPetWidgetGuideView secUid is empty");
                return null;
            }

            @Override // X.InterfaceC555310LjS
            public final Object LJIILIIL(C552500Lev c552500Lev, Context context, Continuation continuation) {
                Object objLJIIIZ = ImStreakPetWidgetManager.LIZ.LJIIIZ(c552500Lev, context, true, "preview", continuation);
                if (objLJIIIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLJIIIZ;
                }
                return Unit.INSTANCE;
            }

            @Override // X.InterfaceC555310LjS
            public final String LJIIIIZZ(Integer num, String str, String str2, String str3) {
                C1748600vUl c1748600vUl = C1748600vUl.LIZ;
                if (num != null) {
                    if (num.intValue() != 1 && num.intValue() != 4 && num.intValue() != 5) {
                        if (num.intValue() == 2) {
                            return c1748600vUl.LIZIZ(str2, str3);
                        }
                        return "";
                    }
                    return str;
                }
                return "";
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C1804430wwo(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return DefaultQueryParamsKt.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Keva.getRepo("compilation_recommend_swipe_guide");
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C550080Lb1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new HttpUpload();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return 1073741824;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IncentiveCoreEventServiceDummy.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return C554700LiT.LIZ.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0MAR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new WatchLaterFinishedFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return AwemeService.LJIJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new BrushEffectHelp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new Object() { // from class: X.0LVw
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new Object() { // from class: X.0LVy
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new EditAbility();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2DiskCacheHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2DiskCacheHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2DiskCacheHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2DiskCacheHandler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return C2VariableStore.LJIIJ("homepage_square");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Button.class.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new InterfaceC1772780w7l() { // from class: X.0Lxk
            @Override // X.InterfaceC1772780w7l
            public final Activity getTopActivity() {
                return ActivityStack.getTopActivity();
            }

            @Override // X.InterfaceC1772780w7l
            public final Context getApplicationContext() {
                Context applicationContext;
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null || (applicationContext = topActivity.getApplicationContext()) == null) {
                    return AppContextManager.INSTANCE.getApplicationContext();
                }
                return applicationContext;
            }

            @Override // X.InterfaceC1772780w7l
            public final Activity LIZ() {
                Activity mainActivity = ActivityStack.getMainActivity();
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && !SettingsManager.getInstance().getBooleanValue("moment_publish_activity_downgrade", false) && mainActivity != null) {
                    return mainActivity;
                }
                return ActivityStack.getValidTopActivity();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return 3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return EditText.class.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C1320950kN0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new CommentBottomBarComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new DefaultStyleTopNavComponent();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new DetectServiceMob();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new DetectServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("chat_theme_cache_bug_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_album_serialize_opt_key", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_bullet_ref_add_refcontent", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_chat_theme_entrance_other_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_chat_theme_fps_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_chat_theme_mob_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_chat_wallpaper_card_compatible", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return SettingsManager.getInstance().getStringValue("im_group_ai_at_bubble_btn_url", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return SettingsManager.getInstance().getStringValue("im_pet_ai_at_bubble_btn_url", "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_enable_wallpaper_dialog_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_local_video_player_release_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_media_link_check_key", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sire_content_long_tab_event_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_add_friend_theme_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("share_merge_avatar_click_illegal_handle", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("share_merge_msg_refresh_time_interval", 5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_sire_video_wallpaper_view_color_fix_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_story_picture_view_holder_mob_frequency_setting", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C552690LfE c552690LfE = ABIMWidgetContinuesChat.LIZ;
        return Boolean.valueOf(ABIMWidgetContinuesChat.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_tickle_lottie_anim_safe_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "ImGroupTaskCallupManager$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "IMGroupTopBanner$mainHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "AIMsgSugLoadingView$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "BasicAIChatLoadingService$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "AISugLoadingComponent$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "AwemePreloadHandler$mUIHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "MsgCardCheckAndUpdateHelper$uiHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15161823"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Float.valueOf(UIUtils.dip2Px(C1740710vI2.LIZJ(), 4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "ChatThemeMobServiceLogic$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMLog2.LIZJ(IMModuleTag.CHAT_BUBBLE, "openChannel need load tools plugin , but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Lazy lazy = ChatThemeKeva.LIZ;
        return Keva.getRepo("ChatThemeKeva");
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(UnitUtils.INSTANCE.dp2px(28.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Float.valueOf(UnitUtils.INSTANCE.dp2px(11.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(UnitUtils.INSTANCE.dp2px(22.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(UnitUtils.INSTANCE.dp2px(28.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Float.valueOf(UnitUtils.INSTANCE.dp2px(22.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(UnitUtils.INSTANCE.dp2px(155.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new TTVideoPlayerManager(C1740710vI2.LIZJ(), false, "im_video", "im_video_album_preview", 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new TTVideoPlayerManager(C1740710vI2.LIZJ(), false, "im_video", "im_video_album_preview", 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMLog.e("ChatWallpaperSettingAct", "openChannel need load tools plugin , but fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "FormatAiSugLoadingComponent$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C0M9M) DefaultQueryParamsKt.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_group_member_tag_exp_default", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_group_media_detail_report_open", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_group_ai_message_adapt_ellipsize", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_mango_contact_with_activity", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_once_view_spannable_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMDBReconstructSettingConfigV2 dBReconstructConfig = IMDBReconstructSettingV2.getDBReconstructConfig();
        if (dBReconstructConfig == null) {
            return IMDBReconstructSettingV2.INSTANCE.getDEFAULT();
        }
        return dBReconstructConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_support_long_press_share_group_invite_card", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("once_picture_and_vedio_new_hint", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(MusicABTest.createIMusicABTestbyMonsterPlugin(false).useMiniLuna());
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_shoot_together_show_ai_portrait", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_shoot_together_show_duoshan", 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("new_shoot_send_update_event", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return ImShootTogetherSetting.LIZIZ().LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return ImShootTogetherSetting.LIZIZ().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ScreenUtils.getScreenWidth(C1740710vI2.LIZJ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_ab_send_message_check_toast_settings", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return HandlerCompat.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_fix_recall_edit_msg_twice_at", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_detail_fragment_new_callback", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(IMWidgetGuideSetting.LIZ() * 60000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        LiveOuterService.LLLLLLIL().LLJIJIL();
        return C928130a9Q.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C0M9M) DefaultQueryParamsKt.LIZIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2FeedJingxuanCacheManager(C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Lazy lazy = CacheRepository.LIZ;
        return (Pair) CacheRepository.LIZ().LJI.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ("aweme://favorite?enter_from=playlet&enter_method=click_favourite_hint&tab_name=playlet");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), "该剧已下线，为你发现更多短剧", (Drawable) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ("aweme://favorite?enter_from=playlet&enter_method=click_favourite_hint&tab_name=playlet");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setTextSize(com.ss.android.ugc.aweme.base.utils.UnitUtils.sp2px(16.0d));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setTextSize(com.ss.android.ugc.aweme.base.utils.UnitUtils.sp2px(16.0d));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C0LS1.LIZ.getClass();
        return Boolean.valueOf(C0LS1.LIZIZ.LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C0LS1.LIZ.getClass();
        return Integer.valueOf(C0LS1.LIZIZ.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ScreenUtils.getStatusBarHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return IMProxy.get().getMiscService().getRepairModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain();
        accessibilityNodeInfoCompatObtain.setScreenReaderFocusable(false);
        return accessibilityNodeInfoCompatObtain;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(C1211300hW9.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return ABManager.getInstance().getStringValue(true, "ai_share_reflow_dialog_desc", 31744, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return StateFlowKt.MutableStateFlow(new FixSizeLinkedList(6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ALog.d("RefreshRecallHistory", "刷新结束时，当前屏幕中无符合条件的历史卡片");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C2FeedCommonCacheManager(C2Scene.HOMEPAGE_SQUARE.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ScreenUtils.getStatusBarHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z;
        if (BravoCommentDetailFeedInputOptAB.LIZLLL() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z;
        if (BravoCommentDetailFeedInputOptAB.LIZLLL() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z;
        if (BravoCommentDetailFeedInputOptAB.LIZLLL() == 3) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (BravoCommentDetailFeedInputOptAB.LIZLLL() <= 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_fix_search_bottom_input_bar_hide", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0M92(CollectionsKt__CollectionsJVMKt.listOf(C0M93.LIZIZ()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("comment_disable_bottom_input_click", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("detail_live_mode_index_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return CollectionsKt___CollectionsKt.sortedWith(ArraysKt___ArraysKt.toList(ErrorCode.values()), new Comparator<T>() { // from class: cn.ever.cloud.utils.error.ErrorCode$Companion$orderedCode$2$$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ErrorCode) t2).getCode()), Integer.valueOf(((ErrorCode) t3).getCode()));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jank_cold_launch_class_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jank_cold_launch_mob_bg", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jank_cold_launch_split_on_success", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jank_show_load_empty", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "favorites_opt_by_social", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (((Number) FavoritesOptBySocialExp.LIZ.getValue()).intValue() < 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z;
        if (((Number) FavoritesOptBySocialExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C548970LYe c548970LYe = CoCreateFetcherExp.LIZ;
        C548970LYe c548970LYe2 = (C548970LYe) aBManager.getValueSafely(true, "union_video_live_status_config", 31744, C548970LYe.class, c548970LYe);
        if (c548970LYe2 == null) {
            C548970LYe c548970LYe3 = CoCreateFetcherExp.LIZ;
            return c548970LYe;
        }
        return c548970LYe2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_detailpage_bottom_guide", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = FeedHolderSelectedFixInDetail.LIZIZ;
        List list2 = (List) aBManager.getValueSafely(true, "feed_holder_selected_fix_in_detail_block", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = FeedHolderSelectedFixInDetail.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_holder_selected_fix_in_detail_switch", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "medium_and_film_anchor_optimize", 31744, 0) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "nearby_dual_inner_live_pre_stream", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_preview_trace_data_enable_monitor_exception", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_preview_trace_data_enable", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "do_not_unselect_when_refresh", 31744, 1) != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "main_seek_bar_draw_region_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "main_seek_bar_draw_region_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (Boolean) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_feed_support_ktv_room", Boolean.FALSE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        String[] stringArray = ((Keva) FollowOftenWatchLabelFrequencyManager.LIZ.getValue()).getStringArray("often_watch_degrade_time", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Lazy lazy = ViewTraverseProcessor.LIZ;
        return new C563400LwV((C563310LwM) lazy.getValue(), new ViewAccessibilityDelegateProcessor((C563310LwM) lazy.getValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "hotsoon_double_columns_follow_tab", 31744, true);
        Lazy lazy = HtsFollowTwoColumnsAb.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C552720LfH) ABManager.getInstance().getValueSafely(true, "hotspot_channel_background_ab", 31744, C552720LfH.class, HotSpotChannelBackgroundAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_quick_album_change_fix", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C552690LfE c552690LfE = ABIMWidgetContinuesChat.LIZ;
        C552690LfE c552690LfE2 = (C552690LfE) aBManager.getValueSafely(true, "im_widget_continues_chat_config", 31744, C552690LfE.class, c552690LfE);
        if (c552690LfE2 != null) {
            return c552690LfE2;
        }
        return c552690LfE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sire_support_audio_reply_bullet", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_bg_card_refresh_bugfix_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C552920Lfb c552920Lfb = IMChatThemeEntranceExp.LIZ;
        C552920Lfb c552920Lfb2 = (C552920Lfb) aBManager.getValueSafely(true, "im_chat_theme_entrance_exp", 31744, C552920Lfb.class, c552920Lfb);
        if (c552920Lfb2 == null) {
            C552920Lfb c552920Lfb3 = IMChatThemeEntranceExp.LIZ;
            return c552920Lfb;
        }
        return c552920Lfb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MessageTypeData[] messageTypeDataArr = IMDisableScrollBottomMsgTypeSettings.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) settingsManager.getValueSafely("im_disable_scroll_bottom_msg_type_settings", MessageTypeData[].class, messageTypeDataArr);
        if (messageTypeDataArr2 != null) {
            return messageTypeDataArr2;
        }
        return messageTypeDataArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (int[]) ABManager.getInstance().getValueSafely(true, "im_exception_opt_setting", 31744, int[].class, IMExperienceOpt.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C555340LjV c555340LjV = IMFireWidgetGuideSetting.LIZ;
        C555340LjV c555340LjV2 = (C555340LjV) settingsManager.getValueSafely("im_fire_widget_settings", C555340LjV.class, c555340LjV);
        if (c555340LjV2 == null) {
            C555340LjV c555340LjV3 = IMFireWidgetGuideSetting.LIZ;
            return c555340LjV;
        }
        return c555340LjV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C577050MdQ c577050MdQ = IMHistoryRefMsgConfigSettings.LIZ;
        C577050MdQ c577050MdQ2 = (C577050MdQ) settingsManager.getValueSafely("im_history_ref_msg_config", C577050MdQ.class, c577050MdQ);
        if (c577050MdQ2 != null) {
            return c577050MdQ2;
        }
        return c577050MdQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_is_exist_bg_v1", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_panel_nav_add_search_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_panel_search_open_keyboard_click_mob", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "im_text_only_cell_expand_bg", 31744, true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_video_play_cache_on_card_click", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C555230LjK c555230LjK = IMWidgetAliveNoticeSetting.LIZ;
        C555230LjK c555230LjK2 = (C555230LjK) settingsManager.getValueSafely("im_friend_widget_switch_settings", C555230LjK.class, c555230LjK);
        if (c555230LjK2 == null) {
            C555230LjK c555230LjK3 = IMWidgetAliveNoticeSetting.LIZ;
            return c555230LjK;
        }
        return c555230LjK2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("im_album_data_update_key", 1);
        Lazy lazy = ImAlbumDataUpdateExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_album_fps_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C0M25 c0m25 = ImAlbumGestureExp.LIZ;
        C0M25 c0m252 = (C0M25) aBManager.getValueSafely(true, "im_album_gesture_config_key", 31744, C0M25.class, c0m25);
        if (c0m252 != null) {
            return c0m252;
        }
        return c0m25;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_album_part_permission_opt_key", 31744, 0);
        Lazy lazy = ImAlbumPartPermissionOptExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_album_data_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_chat_bg_advance", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C0MO2 c0mo2 = ImColorCardBugfixExp.LIZ;
        C0MO2 c0mo22 = (C0MO2) aBManager.getValueSafely(true, "im_color_card_bug_fix_exp", 31744, C0MO2.class, c0mo2);
        if (c0mo22 != null) {
            return c0mo22;
        }
        return c0mo2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_media_choose_count", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ImCustomerAutoReplayConfig imCustomerAutoReplayConfig = ImCustomerServiceSettings.LIZ;
        ImCustomerAutoReplayConfig imCustomerAutoReplayConfig2 = (ImCustomerAutoReplayConfig) settingsManager.getValueSafely("im_custom_service", ImCustomerAutoReplayConfig.class, imCustomerAutoReplayConfig);
        if (imCustomerAutoReplayConfig2 != null) {
            return imCustomerAutoReplayConfig2;
        }
        return imCustomerAutoReplayConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$178(kotlin.jvm.internal.AFLambdaS310S0000000_13 r1) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ImCustomerServiceSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.abtest.ImCustomerAutoReplayConfig r0 = (com.ss.android.ugc.aweme.im.abtest.ImCustomerAutoReplayConfig) r0
            java.lang.Integer r0 = r0.getOpen()
            if (r0 == 0) goto L1a
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L1a:
            r1 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS310S0000000_13.invoke$178(kotlin.jvm.internal.AFLambdaS310S0000000_13):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ImEnterGroupApplySetting.Config config = ImEnterGroupApplySetting.LIZ;
        ImEnterGroupApplySetting.Config config2 = (ImEnterGroupApplySetting.Config) settingsManager.getValueSafely("im_enter_group_apply_setting", ImEnterGroupApplySetting.Config.class, config);
        if (config2 != null) {
            return config2;
        }
        return config;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MessageTypeData[] messageTypeDataArr = ImExternalThreadMessageBlockListSetting.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) settingsManager.getValueSafely("im_external_thread_message_block_list", MessageTypeData[].class, messageTypeDataArr);
        if (messageTypeDataArr2 != null) {
            return messageTypeDataArr2;
        }
        return messageTypeDataArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C0MWK) SettingsManager.getInstance().getValueSafely("im_group_question_config", C0MWK.class, ImGroupAQSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0M7R c0m7r = ImMediaDataSetting.LIZ;
        C0M7R c0m7r2 = (C0M7R) settingsManager.getValueSafely("im_media_data_setting", C0M7R.class, c0m7r);
        if (c0m7r2 == null) {
            C0M7R c0m7r3 = ImMediaDataSetting.LIZ;
            return c0m7r;
        }
        return c0m7r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_multi_choose_msg_share_single_max_count", 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "im_picker_post_opt", 31744, 0);
        Lazy lazy = ImPickerPostOpt.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_public_group_support_multiple_choice_apply", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_friend_widget", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("im_x_interactive_animation_style", true);
        Lazy lazy = ImXplanInteractiveStyleSetting.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C575190MaQ c575190MaQ = PlogMsgCodeSettings.LIZ;
        C575190MaQ c575190MaQ2 = (C575190MaQ) settingsManager.getValueSafely("im_plog_msg_code_settings", C575190MaQ.class, c575190MaQ);
        if (c575190MaQ2 != null) {
            return c575190MaQ2;
        }
        return c575190MaQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C580540Mj3 c580540Mj3 = ShareMergeRefreshTimeIntervalConfigExperiment.LIZ;
        C580540Mj3 c580540Mj32 = (C580540Mj3) settingsManager.getValueSafely("share_merge_refresh_time_interval_config", C580540Mj3.class, c580540Mj3);
        if (c580540Mj32 == null) {
            C580540Mj3 c580540Mj33 = ShareMergeRefreshTimeIntervalConfigExperiment.LIZ;
            return c580540Mj3;
        }
        return c580540Mj32;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C580570Mj6 c580570Mj6 = ShareMergeSupportWhiteMsgConfigExperiment.LIZ;
        C580570Mj6 c580570Mj62 = (C580570Mj6) settingsManager.getValueSafely("share_merge_support_white_msg_config", C580570Mj6.class, c580570Mj6);
        if (c580570Mj62 == null) {
            C580570Mj6 c580570Mj63 = ShareMergeSupportWhiteMsgConfigExperiment.LIZ;
            return c580570Mj6;
        }
        return c580570Mj62;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C581550Mkg c581550Mkg = SmartAssistantConfigUrlSettings.LIZ;
        C581550Mkg c581550Mkg2 = (C581550Mkg) settingsManager.getValueSafely("im_smart_assistant_modify_url", C581550Mkg.class, c581550Mkg);
        if (c581550Mkg2 != null) {
            return c581550Mkg2;
        }
        return c581550Mkg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MessageTypeData[] messageTypeDataArr = SupportEmojiMsgWhiteListSetting.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) settingsManager.getValueSafely("im_match_emotions_notice_types", MessageTypeData[].class, messageTypeDataArr);
        if (messageTypeDataArr2 != null) {
            return messageTypeDataArr2;
        }
        return messageTypeDataArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_story_pic_bind_report_mob", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C0M9M c0m9mLIZ = DefaultQueryParamsKt.LIZ();
        MimeType.Companion.getClass();
        return C0M9M.LIZ(c0m9mLIZ, null, QueryParamFunctionsKt.asSelection(C2376091Ht6.LIZ(true)), 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "quick_reply_button_group", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, Object> map = IMSendGuideToMayaMessageContentSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_send_guide_to_maya_message_content", Map.class, map);
        if (map2 == null) {
            Map<String, Object> map3 = IMSendGuideToMayaMessageContentSettings.LIZ;
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "im_recall_notice_reserve", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int iIntValue;
        Integer intervalSec = ((ImCustomerAutoReplayConfig) ImCustomerServiceSettings.LIZIZ.getValue()).getIntervalSec();
        if (intervalSec != null) {
            iIntValue = intervalSec.intValue();
        } else {
            iIntValue = 1800;
        }
        return Integer.valueOf(iIntValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ChatBGViewModel(new UploadThemeBgUseCase(new BDUploadController()), new C549840Lad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ChatThemeNetApi.Companion companion = ChatThemeNetApi.Companion.LIZ;
        return (ChatThemeNetApi) C1831510xeU.LIZIZ(ChatThemeNetApi.class, ChatThemeNetApi.Companion.LIZIZ.getValue(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new C0M9M(MediaType.VIDEO, DefaultQueryParamsKt.LIZJ(), null, CollectionsKt__CollectionsJVMKt.listOf(new C568180MAb()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        if (IMWidgetManager.LJ()) {
            return new FriendWidgetInfoManager();
        }
        return new FriendWidgetInfoManager() { // from class: X.0LjJ
            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LIZIZ(String updateSource) {
                Intrinsics.checkNotNullParameter(updateSource, "updateSource");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LIZLLL(Set<String> secUidList) {
                Intrinsics.checkNotNullParameter(secUidList, "secUidList");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LJ(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LJFF(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final boolean LJIIJJI(IMUser iMUser) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LJIIL(int i, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final void LJIILIIL(int i, String secUid) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final boolean LJIILL(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final boolean LJIILLIIL(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final List<String> LJI() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            {
                IMWidgetManager callback = IMWidgetManager.LIZ;
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.aweme.im.business.desktopfriendpage.FriendWidgetInfoManager
            public final C552500Lev LJII(int i) {
                return (C552500Lev) this.LJI.getValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        return Boolean.valueOf(((Boolean) IMWidgetManager.LIZLLL.getValue()).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_inline_reset_placeholder", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/video/check");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/video/cover");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/video/thumbnail");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/video/video");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/story");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (CommonCreatorFansGroupApi) network.LIZ(CommonCreatorFansGroupApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_mix_ai_complete_notice_push", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Map map;
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map2 = ApplyJoinGroupSourceTemplate.LIZ;
        Object valueSafely = settingsManager.getValueSafely("im_group_entry_approval_source_template", Map.class, map2);
        if ((valueSafely instanceof Map) && (map = (Map) valueSafely) != null) {
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (ISharedAlbumApi) network.LIZ(ISharedAlbumApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MessageTypeData[] messageTypeDataArr = SharedAlbumMsgWhiteListSetting.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) settingsManager.getValueSafely("im_shared_album_msg_whitelist", MessageTypeData[].class, messageTypeDataArr);
        if (messageTypeDataArr2 != null) {
            return messageTypeDataArr2;
        }
        return messageTypeDataArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int i;
        if (PlatformAbility.LIZIZ.getPad().LJFF()) {
            i = 50;
        } else {
            i = 30;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new StaggeredGridLayoutManager(((Number) SharedAlbumUIConfig.LIZ.getValue()).intValue(), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int i;
        if (PlatformAbility.LIZIZ.getPad().LJFF()) {
            i = 3;
        } else {
            i = 2;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C15AS network = PlatformAbility.LIZIZ.getNetwork();
        String API_HOST = Constants.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_HOST, "API_HOST");
        return (ICollectMedialApi) network.LIZ(ICollectMedialApi.class, API_HOST);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        MessageTypeData[] messageTypeDataArr = GroupCollectMsgWhiteListSetting.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) settingsManager.getValueSafely("im_group_collect_msg_whitelist", MessageTypeData[].class, messageTypeDataArr);
        if (messageTypeDataArr2 != null) {
            return messageTypeDataArr2;
        }
        return messageTypeDataArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0MF2 c0mf2 = ABGroupCreateSuccessSetting.LIZ;
        C0MF2 c0mf22 = (C0MF2) settingsManager.getValueSafely("im_group_create_success_settings", C0MF2.class, c0mf2);
        if (c0mf22 == null) {
            C0MF2 c0mf23 = ABGroupCreateSuccessSetting.LIZ;
            return c0mf2;
        }
        return c0mf22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        OutShareBehaviorInfoData outShareBehaviorInfoData2 = (OutShareBehaviorInfoData) settingsManager.getValueSafely("im_mango_out_share_activity_behavior_info", OutShareBehaviorInfoData.class, outShareBehaviorInfoData);
        if (outShareBehaviorInfoData2 == null) {
            OutShareBehaviorInfoData outShareBehaviorInfoData3 = ABMangoOutShareInfoSetting.LIZ;
            return outShareBehaviorInfoData;
        }
        return outShareBehaviorInfoData2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ab_im_mate_apply_message_reply", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_cf_notice_frequency_text_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C2070507x6 c2070507x6 = IMEnableCFMsgCardExp.LIZ;
        C2070507x6 c2070507x62 = (C2070507x6) aBManager.getValueSafely(true, "im_enable_skii_msg_card", 31744, C2070507x6.class, c2070507x6);
        if (c2070507x62 != null) {
            return c2070507x62;
        }
        return c2070507x6;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C575420Man c575420Man = IMLongCoverSizeSetting.LIZ;
        C575420Man c575420Man2 = (C575420Man) settingsManager.getValueSafely("im_long_cover_size", C575420Man.class, c575420Man);
        if (c575420Man2 != null) {
            return c575420Man2;
        }
        return c575420Man;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0MF2 c0mf2 = IMSocialGroupCreateGuildSetting.LIZ;
        C0MF2 c0mf22 = (C0MF2) settingsManager.getValueSafely("im_social_group_create_guild_settings", C0MF2.class, c0mf2);
        if (c0mf22 == null) {
            C0MF2 c0mf23 = IMSocialGroupCreateGuildSetting.LIZ;
            return c0mf2;
        }
        return c0mf22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = IMSpecificAweTypeSupportStatusSetting.LIZ;
        C577030MdO c577030MdO = (C577030MdO) settingsManager.getValueSafely("im_specific_awe_type_support_status", C577030MdO.class, null);
        if (c577030MdO == null) {
            Lazy lazy2 = IMSpecificAweTypeSupportStatusSetting.LIZ;
            return null;
        }
        return c577030MdO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C562990Lvq) SettingsManager.getInstance().getValueSafely("im_ai_config", C562990Lvq.class, ImAiConfigSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CheckConfig checkConfig = ImAlbumCheckSetting.LIZ;
        CheckConfig checkConfig2 = (CheckConfig) settingsManager.getValueSafely("im_album_check_setting", CheckConfig.class, checkConfig);
        if (checkConfig2 != null) {
            return checkConfig2;
        }
        return checkConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("im_album_send_limit_key", 0) != 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C566890M5c c566890M5c = ImGifLimitSetting.LIZ;
        C566890M5c c566890M5c2 = (C566890M5c) settingsManager.getValueSafely("im_image_size_limit", C566890M5c.class, c566890M5c);
        if (c566890M5c2 == null) {
            C566890M5c c566890M5c3 = ImGifLimitSetting.LIZ;
            return c566890M5c;
        }
        return c566890M5c2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("im_long_cover_ratio", 2.5f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_media_album_uri_opt_key", 31744, NitaOptAB.OPEN_ALL));
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_media_album_uri_version_key", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_pic_send_without_check", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_picture_show_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_url_text_add_btm_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C567040M5r c567040M5r = ImVideoLimitSettings.LIZ;
        C567040M5r c567040M5r2 = (C567040M5r) settingsManager.getValueSafely("im_video_size_limit", C567040M5r.class, c567040M5r);
        if (c567040M5r2 == null) {
            C567040M5r c567040M5r3 = ImVideoLimitSettings.LIZ;
            return c567040M5r;
        }
        return c567040M5r2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_sdk_slow_db_op_cost_limit", ImSdkSlowDbOpCostLimitSettings.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C404130FmC) ABManager.getInstance().getValueSafely(true, "im_msg_common_downgrade_config", 31744, C404130FmC.class, MsgDowngradeConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_resource_url_valid_time", 31536000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (C576810Md2) ABManager.getInstance().getValueSafely(true, "im_msg_sire_downgrade_config", 31744, C576810Md2.class, SireDowngradeConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C575840MbT c575840MbT = IMMangoSharePanelSettings.LIZ;
        C575840MbT c575840MbT2 = (C575840MbT) settingsManager.getValueSafely("im_mango25_play_sticker_share_config", C575840MbT.class, c575840MbT);
        if (c575840MbT2 == null) {
            C575840MbT c575840MbT3 = IMMangoSharePanelSettings.LIZ;
            return c575840MbT;
        }
        return c575840MbT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_music_card_play_state_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AIGroupPhotoConfig aIGroupPhotoConfig = IMAIGroupPhotoSettings.LIZ;
        AIGroupPhotoConfig aIGroupPhotoConfig2 = (AIGroupPhotoConfig) settingsManager.getValueSafely("im_mix_photo_initiate_data", AIGroupPhotoConfig.class, aIGroupPhotoConfig);
        if (aIGroupPhotoConfig2 == null) {
            AIGroupPhotoConfig aIGroupPhotoConfig3 = IMAIGroupPhotoSettings.LIZ;
            return aIGroupPhotoConfig;
        }
        return aIGroupPhotoConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        float fDp2px = DuxUnitExtensionKt.dp2px(4.0f);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(fDp2px, fDp2px, 0.0f, 0.0f);
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return (Map) SettingsManager.getInstance().getValueSafely("im_ai_bot_user_click_open", Map.class, ImAIBotUserClickOpen.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        LinkedHashMap<String, Integer> linkedHashMapLJJJJIZL = C1754050vdY.LJ().LJJJJIZL();
        if (linkedHashMapLJJJJIZL == null) {
            return new LruLinkedHashMap(10);
        }
        return linkedHashMapLJJJJIZL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        InterfaceC577330Mds.LIZ.getClass();
        C577320Mdr.LIZ();
        return String.valueOf(SDKManager.o.getUid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_system_share_count", 35));
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ArrayList<String> arrayList = ImAnimatedWhiteListSetting.LIZ;
        ArrayList arrayList2 = (ArrayList) settingsManager.getValueSafely("im_album_animated_white_list_setting", ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if ((SettingsManager.getInstance().getIntValue("im_media_store_orientation_fix", 2) & 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z;
        if ((SettingsManager.getInstance().getIntValue("im_media_store_orientation_fix", 2) & 2) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_achieve_add_pet_widget_guide_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        return (IIMNoticeClickSpanApi) platformAbility.getNetwork().LJFF(IIMNoticeClickSpanApi.class, platformAbility.getLegacy().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mention_feed_opt_bottom_bar_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_im_detail_bottom_adapt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mix_tab_api_video_count_buffer", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        float fApplyDimension = TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.LJFF = new C1892540zEv(fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension);
        return builder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mix_tab_api_mix_count", 31744, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mix_tab_mix_preload_threshold", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "mix_tab_video_preload_threshold", 31744, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (((Number) MLChannelRefreshStyleOpt.LIZIZ.getValue()).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_refresh_style_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C0LRO c0lro = CacheCardPlayExperiment.LIZ;
        C0LRO c0lro2 = (C0LRO) aBManager.getValueSafely(true, "big_card_play_experiment", 31744, C0LRO.class, c0lro);
        if (c0lro2 == null) {
            C0LRO c0lro3 = CacheCardPlayExperiment.LIZ;
            return c0lro;
        }
        return c0lro2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ml_channel_fix_action_type", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = ViewModel.class.getDeclaredMethod("onCleared", new Class[0]);
        Intrinsics.checkNotNullExpressionValue(declaredMethod, "ViewModel::class.java.ge…claredMethod(\"onCleared\")");
        declaredMethod.setAccessible(true);
        return new ALambdaS897S0100000_13(declaredMethod, 58);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_more_icon_style", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return new PadCacheRepository();
        }
        return new BaseCacheRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_data_repeat_gids_max_num", 31744, LivePhotoEditExperiments.DEFAULT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_fix_jedi_view_holder", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_aigc_douyin_qrcode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_switch_qrcode_bg", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_upload_image_aigc_qrcode", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = QrCodeConfigExperiments.LIZ;
        C548700LXd c548700LXd = (C548700LXd) aBManager.getValueSafely(true, "qrcode_config", 31744, C548700LXd.class, null);
        if (c548700LXd == null) {
            return new C548700LXd();
        }
        return c548700LXd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITypeWriterService.class, false);
        if (serviceFromMap != null) {
            return (ITypeWriterService) serviceFromMap;
        }
        return TypeWriterService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (bool = (Boolean) iLiveOuterServiceLLLLLLIL.getLiveSettingValue("multi_link_search_feed_view_interact_manager_init_opt", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Float.valueOf(C2268221DjV.LIZ().LJIJJLI().getMaleProbThreshold(0.8f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return (SmartChapterApi) CreativeNetworkFactory.LIZ(API_URL_PREFIX_SI, SmartChapterApi.class, 1120, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = SmartChapterConfigSettings.LIZ;
        C0LTU c0ltu = (C0LTU) settingsManager.getValueSafely("smart_chapter_config", C0LTU.class, null);
        if (c0ltu == null) {
            return new C0LTU();
        }
        return c0ltu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0LWZ c0lwz = CreationXBizConfig.LIZ;
        C0LWZ c0lwz2 = (C0LWZ) settingsManager.getValueSafely("creation_x_biz_config", C0LWZ.class, c0lwz);
        if (c0lwz2 == null) {
            C0LWZ c0lwz3 = CreationXBizConfig.LIZ;
            return c0lwz;
        }
        return c0lwz2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setStrokeWidth(C556170Lkq.LIZIZ(2));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Paint paint = new Paint();
        paint.setStrokeWidth(C556170Lkq.LIZIZ(2));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "login_panel_access_panel_manager", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "watch_later_progress_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "xiaoyi_last_donation_clear_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_share_reflow_card_type", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C546700LPl c546700LPl = C2FeedDetailPageSearchExp.LIZ;
        boolean z = true;
        if (((C546700LPl) C2FeedDetailPageSearchExp.LIZIZ.getValue()).LIZ() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C546700LPl c546700LPl = C2FeedDetailPageSearchExp.LIZ;
        C546700LPl c546700LPl2 = (C546700LPl) aBManager.getValueSafely(true, "c2_feed_detail_page_search", 31744, C546700LPl.class, c546700LPl);
        if (c546700LPl2 == null) {
            C546700LPl c546700LPl3 = C2FeedDetailPageSearchExp.LIZ;
            return c546700LPl;
        }
        return c546700LPl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_inner_refresh_select_fix", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C0MDA c0mda = C2RecFeedListFpsOpt.LIZ;
        C0MDA c0mda2 = (C0MDA) aBManager.getValueSafely(true, "c2_rec_feed_list_fps_opt", 31744, C0MDA.class, c0mda);
        if (c0mda2 != null) {
            return c0mda2;
        }
        return c0mda;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "c2_auto_refresh_fix_settings", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        C569040MDj c569040MDj = C2RecDiskClearExp.LIZ;
        C569040MDj c569040MDj2 = (C569040MDj) aBManager.getValueSafely(true, "c2rec_cover_expired_cover_delete_opt", 31744, C569040MDj.class, c569040MDj);
        if (c569040MDj2 == null) {
            C569040MDj c569040MDj3 = C2RecDiskClearExp.LIZ;
            return c569040MDj;
        }
        return c569040MDj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bravo_comment_detail_feed_bottom_input_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "bravo_comment_detail_feed_bottom_input_opt_fix_anr", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_exit_clean_prepare_session", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        String[] strArr = DetailFeedOptPageSelectAB.LIZ;
        String[] strArr2 = (String[]) aBManager.getValueSafely(true, "detail_feed_launch_page_select_opt", 31744, strArr);
        if (strArr2 == null) {
            String[] strArr3 = DetailFeedOptPageSelectAB.LIZ;
            return strArr;
        }
        return strArr2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("fix_detail_bottom_view", true);
        Lazy lazy = FixBottomViewState.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "detail_drag_exit_anim_opt", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "photo_and_video_detail_exit_anim_with_mask", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return new ApplyStep(new TransferStep(new ViewIdReplaceStep(new ParseStep(RemoteConfigProcessor.LIZIZ))));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (bool = (Boolean) iLiveOuterServiceLLLLLLIL.getLiveSettingValue("multi_link_search_feed_view_interact_manager_init_opt", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchOutFeedDelegate.class, false);
        if (serviceFromMap != null) {
            return (ISearchOutFeedDelegate) serviceFromMap;
        }
        return SearchOutFeedDelegateWrapper.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int i;
        if (C464000I1j.LIZIZ()) {
            i = 20;
        } else {
            i = 40;
        }
        return new LruCache(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "playlet_inner_preload_opt", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("RemoteConfigProcessor");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        RemoteConfigProcessor.InternalHandler internalHandler = new RemoteConfigProcessor.InternalHandler(looper);
        QmiHandler.setName2(internalHandler, "RemoteConfigProcessor$internalHandler$2_invoke");
        return internalHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "compilation_auto_show_panel_inner", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_ad_update_use_package_meathod", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_back_style_with_slide", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        ABManager aBManager = ABManager.getInstance();
        List<String> list = DetailFeedAdaptationOpt.LIZ;
        List list2 = (List) aBManager.getValueSafely(true, "detail_feed_adaptation_opt", 31744, List.class, list);
        if (list2 == null) {
            List<String> list3 = DetailFeedAdaptationOpt.LIZ;
            return list;
        }
        return list2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "detail_fragment_mem_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "detail_slide_back_style", 31744, -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "hp_lazy_load_launch_drawable_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "jank_cold_launch_ab_cache_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        return CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newFixedThreadPoolContext(4, "AccessibilityLib-TraverseProcessor").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C0IIC(CoroutineExceptionHandler.Key)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        float fDip2Px;
        if (ScreenUtils.getScreenSize()[1] <= 0) {
            fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 500.0f);
        } else {
            fDip2Px = (r0 / 2) + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 50.0f);
        }
        return Float.valueOf(fDip2Px);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object objCreateFailure;
        C1723670uqY c1723670uqY = ABIMExperienceOptPart1.LIZ;
        try {
            objCreateFailure = (C1723670uqY) ABManager.getInstance().getValueSafely(true, "ab_im_experience_opt_part1", 31744, C1723670uqY.class, ABIMExperienceOptPart1.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ABIMExperienceOptPart1$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1723670uqY c1723670uqY2 = (C1723670uqY) objCreateFailure;
        if (c1723670uqY2 == null) {
            C1723670uqY c1723670uqY3 = ABIMExperienceOptPart1.LIZ;
            return ABIMExperienceOptPart1.LIZ;
        }
        return c1723670uqY2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C575240MaV c575240MaV;
        try {
            c575240MaV = (C575240MaV) SettingsManager.getInstance().getValueSafely("im_bubble_decorate_btn_config", C575240MaV.class, IMMsgBubbleDressUpSetting.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMMsgBubbleDressUpSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        if (c575240MaV == null) {
            return IMMsgBubbleDressUpSetting.LIZ;
        }
        return c575240MaV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object objCreateFailure;
        C582120Mlb c582120Mlb = ABMediaMessageCoverOpt.LIZ;
        try {
            objCreateFailure = (C582120Mlb) ABManager.getInstance().getValueSafely(true, "ab_media_message_cover_opt", 31744, C582120Mlb.class, ABMediaMessageCoverOpt.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.ABMediaMessageCoverOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C582120Mlb c582120Mlb2 = (C582120Mlb) objCreateFailure;
        if (c582120Mlb2 == null) {
            return ABMediaMessageCoverOpt.LIZ;
        }
        return c582120Mlb2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object objCreateFailure;
        Lazy lazy = SettingsMediaMessageCoverConfig.LIZ;
        try {
            objCreateFailure = (C582100MlZ) SettingsManager.getInstance().getValueSafely("settings_media_message_cover_config", C582100MlZ.class, SettingsMediaMessageCoverConfig.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.SettingsMediaMessageCoverConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C582100MlZ c582100MlZ = (C582100MlZ) objCreateFailure;
        if (c582100MlZ == null) {
            return SettingsMediaMessageCoverConfig.LIZIZ;
        }
        return c582100MlZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        MimeType.Companion.getClass();
        return new C0M9M(MediaType.IMAGE, DefaultQueryParamsKt.LIZIZ(), QueryParamFunctionsKt.asSelection(C2376091Ht6.LIZ(false)), CollectionsKt__CollectionsJVMKt.listOf(new C568180MAb()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMWidgetPeriodUpdateAssistant, minute=");
        sb.append(IMWidgetGuideSetting.LIZ());
        IMLog.i(StringBuilderCache.release(sb));
        return Integer.valueOf(IMWidgetGuideSetting.LIZ() * 60000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        AbstractC567930M9c abstractC567930M9cLIZLLL = QueryParamFunctionsKt.mimeType("%ts%", UnaryOperator.LIKE).LIZLLL();
        abstractC567930M9cLIZLLL.LIZ = !abstractC567930M9cLIZLLL.LIZ;
        return C0M9M.LIZ((C0M9M) DefaultQueryParamsKt.LIZJ.getValue(), null, abstractC567930M9cLIZLLL, 11);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean boolLIZIZ = ((C555230LjK) IMWidgetAliveNoticeSetting.LIZIZ.getValue()).LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        boolean zBooleanValue2 = boolValueOf.booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMWidgetManager, widgetEnable=");
        sb.append(zBooleanValue2);
        IMLog.i(StringBuilderCache.release(sb));
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        Boolean boolLIZIZ = ((C555230LjK) IMWidgetAliveNoticeSetting.LIZIZ.getValue()).LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        boolean zBooleanValue2 = boolValueOf.booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMWidgetManager, widgetEnable=");
        sb.append(zBooleanValue2);
        IMLog.i(StringBuilderCache.release(sb));
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object objCreateFailure;
        try {
            objCreateFailure = (GroupCollectConfig) ABManager.getInstance().getValueSafely(true, "im_group_collect_config", 31744, GroupCollectConfig.class, IMGroupCollectExp.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.col.exp1.IMGroupCollectExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        GroupCollectConfig groupCollectConfig = (GroupCollectConfig) objCreateFailure;
        if (groupCollectConfig == null) {
            return IMGroupCollectExp.LIZ;
        }
        return groupCollectConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C576820Md3 c576820Md3 = ExternalRefDowngradeConfig.LIZ;
            C576820Md3 c576820Md32 = (C576820Md3) aBManager.getValueSafely(true, "im_externalref_downgrade_config", 31744, C576820Md3.class, c576820Md3);
            if (c576820Md32 != null) {
                return c576820Md32;
            }
            return c576820Md3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ExternalRefDowngradeConfig$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return ExternalRefDowngradeConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C558200Lo7 c558200Lo7 = IMWallpaperConfigSetting.LIZ;
            C558200Lo7 c558200Lo72 = (C558200Lo7) settingsManager.getValueSafely("im_wallpaper_config_setting", C558200Lo7.class, c558200Lo7);
            if (c558200Lo72 == null) {
                C558200Lo7 c558200Lo73 = IMWallpaperConfigSetting.LIZ;
                return c558200Lo7;
            }
            return c558200Lo72;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMWallpaperConfigSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C558200Lo7 c558200Lo74 = IMWallpaperConfigSetting.LIZ;
            return IMWallpaperConfigSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Object objCreateFailure;
        C0LXF c0lxf = SettingsImageUploadConfig.LIZ;
        try {
            objCreateFailure = (C0LXF) SettingsManager.getInstance().getValueSafely("settings_im_image_upload_config", C0LXF.class, SettingsImageUploadConfig.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.SettingsImageUploadConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C0LXF c0lxf2 = (C0LXF) objCreateFailure;
        if (c0lxf2 == null) {
            return SettingsImageUploadConfig.LIZ;
        }
        return c0lxf2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C569740MGb c569740MGb = ImShootTogetherSetting.LIZIZ;
            C569740MGb c569740MGb2 = (C569740MGb) settingsManager.getValueSafely("im_activity_mix_photo", C569740MGb.class, c569740MGb);
            if (c569740MGb2 == null) {
                MsgCardContentConfigModel msgCardContentConfigModel = ImShootTogetherSetting.LIZ;
                return c569740MGb;
            }
            return c569740MGb2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.set.ImShootTogetherSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            MsgCardContentConfigModel msgCardContentConfigModel2 = ImShootTogetherSetting.LIZ;
            return ImShootTogetherSetting.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        if (C1900090zR6.LJIILIIL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1900090zR6.LJIILIIL());
            sb.append("/im/video/video");
            String strRelease = StringBuilderCache.release(sb);
            FileHelper.LIZJ(strRelease, false);
            return strRelease;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1893890zH6 c1893890zH6 = ABMLFirstFeedCacheCustomCache.LIZ;
            C1893890zH6 c1893890zH62 = (C1893890zH6) aBManager.getValueSafely(true, "fresco_ml_first_feed_cache", 31744, C1893890zH6.class, c1893890zH6);
            if (c1893890zH62 == null) {
                C1893890zH6 c1893890zH63 = ABMLFirstFeedCacheCustomCache.LIZ;
                return c1893890zH6;
            }
            return c1893890zH62;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.ex.ABMLFirstFeedCacheCustomCache$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C1893890zH6 c1893890zH64 = ABMLFirstFeedCacheCustomCache.LIZ;
            return ABMLFirstFeedCacheCustomCache.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            AppContextManager.INSTANCE.getApplicationContext();
            ABManager aBManager = ABManager.getInstance();
            C2203161B4l c2203161B4l = MLChannelCacheCategoryOpt.LIZ;
            C2203161B4l c2203161B4l2 = (C2203161B4l) aBManager.getValueSafely(true, "homepage_mediumvideo_cache_category_opt", 31744, C2203161B4l.class, c2203161B4l);
            if (c2203161B4l2 == null) {
                C2203161B4l c2203161B4l3 = MLChannelCacheCategoryOpt.LIZ;
                return c2203161B4l;
            }
            return c2203161B4l2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLChannelCacheCategoryOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C2203161B4l c2203161B4l4 = MLChannelCacheCategoryOpt.LIZ;
            return MLChannelCacheCategoryOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            C551470LdG c551470LdG = (C551470LdG) ABManager.getInstance().getValueSafely(true, "homepage_mediumvideo_cache_category_opt", 31744, C2203161B4l.class, MLChannelCacheCategoryOpt.LIZ);
            if (c551470LdG == null) {
                C551470LdG c551470LdG2 = MLViewLoadOpt.LIZ;
                return MLViewLoadOpt.LIZ;
            }
            return c551470LdG;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.ab.MLViewLoadOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C551470LdG c551470LdG3 = MLViewLoadOpt.LIZ;
            return MLViewLoadOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        boolean zBooleanValue;
        try {
            Lazy lazy = CacheRepository.LIZ;
            zBooleanValue = ((Boolean) CacheRepository.LIZ().LJIIJ.getValue()).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.rep.CacheRepository$jxHasCache$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C21331418Td.LIZIZ("jxHasCacheCheck, cache is error " + e);
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Map mutableMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, C1B49> mapLIZ = ((C549470La2) com.ss.android.ugc.aweme.utils.GsonUtil.getGson().fromJson(RealTimeBannerUtils.LIZ.getString("ML_CHANNEL_SHOW_BANNERS", ""), C549470La2.class)).LIZ();
            if (mapLIZ == null || (mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) == null) {
                return new LinkedHashMap();
            }
            return mutableMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.ut.RealTimeBannerUtils$bannerMap$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return linkedHashMap;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context applicationContext = ApplicationUtil.INSTANCE.getApplication().getApplicationContext();
        c14he.getClass();
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(applicationContext), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        String str = (String) FeedSearchIntermediateLynxHelper.LIZ.getValue();
        if (str != null) {
            Uri uri = Uri.parse(str);
            SchemaService companion = SchemaService.Companion.getInstance();
            Intrinsics.checkNotNull(uri);
            return companion.generateSchemaData("default_bid", uri).getQueryItems().get("bundle");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        String str = (String) FeedSearchIntermediateLynxHelper.LIZ.getValue();
        if (str != null) {
            Uri uri = Uri.parse(str);
            SchemaService companion = SchemaService.Companion.getInstance();
            Intrinsics.checkNotNull(uri);
            return companion.generateSchemaData("default_bid", uri).getQueryItems().get("channel");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        try {
            return (C547340LRx) ABManager.getInstance().getValueSafely(true, "publish_video_intelligent_chapter_config", 31744, C547340LRx.class, SmartChapterOptExperiment.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.sma.SmartChapterOptExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return SmartChapterOptExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Drawable drawableMutate = C2317371Fga.LIZ.getResources().getDrawable(R.drawable.__res_0x7f083188).mutate();
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2317371Fga.LIZ.getResources(), R.color.TextReverse));
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "also(...)");
        return drawableMutate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        Drawable drawableMutate = C2317371Fga.LIZ.getResources().getDrawable(R.drawable.__res_0x7f083149).mutate();
        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2317371Fga.LIZ.getResources(), R.color.TextReverse));
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "also(...)");
        return drawableMutate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C0M9M c0m9m = (C0M9M) DefaultQueryParamsKt.LIZJ.getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(DefaultQueryParamsKt.LIZJ());
        arrayList.add("live_photo");
        return C0M9M.LIZ(c0m9m, arrayList, null, 13);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        IMResManager.LIZ.getClass();
        try {
            HashMap map = (HashMap) GsonUtil.LJFF(C1754050vdY.LJ().LIZ.getString("key_res_info_by_scene", ""), new TypeToken<HashMap<String, C20548315Ly>>() { // from class: X.0Lfw
            }.getType());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() != null && IMExtensionsKt.isNonNullOrEmpty((String) entry.getKey())) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNull(key);
                        Object value = entry.getValue();
                        Intrinsics.checkNotNull(value);
                        linkedHashMap.put(key, value);
                    }
                }
                return linkedHashMap;
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.desktopfriendpage.ut.imr3", "loima", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return new LinkedHashMap();
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        String string;
        try {
            Keva kevaLIZ = TopKFriendsManager.LIZ();
            if (kevaLIZ == null) {
                string = null;
            } else {
                string = kevaLIZ.getString("im_topk_friend_data_key", "");
            }
            TopKFriendsManager.LIZJ = (TopKFriendsManager.TopKFriendListData) GsonUtil.LJ(TopKFriendsManager.TopKFriendListData.class, string);
            IMModuleTag iMModuleTag = IMModuleTag.INIT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init topKFriendListData ");
            sb.append(TopKFriendsManager.LIZJ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            TopKFriendsManager.LJFF.onNext("");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.top39.TopKFriendsManager$iniHelper$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("FriendsTopKManager ");
            sb2.append(e);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1846730y32 fontMode = platformAbility.getFont().getFontMode();
        float f = fontMode.LIZ;
        float fLJ = 1.0f;
        if (1.0f <= f && f <= 1.05f) {
            fLJ = platformAbility.getFont().LJIILLIIL();
        } else if (1.05f <= f && f <= 1.225f) {
            fLJ = platformAbility.getFont().LIZLLL();
        } else if (f > 1.225f) {
            fLJ = platformAbility.getFont().LJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generalFontScale ret=");
        sb.append(fLJ);
        sb.append(",fontMode=");
        sb.append(fontMode);
        IMLog.i(StringBuilderCache.release(sb));
        return Float.valueOf(fLJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1846730y32 fontMode = platformAbility.getFont().getFontMode();
        float f = fontMode.LIZ;
        float fLJ = 1.0f;
        if (1.0f <= f && f <= 1.05f) {
            fLJ = platformAbility.getFont().LJIILLIIL();
        } else if (1.05f <= f && f <= 1.225f) {
            fLJ = platformAbility.getFont().LIZLLL();
        } else if (f > 1.225f) {
            fLJ = platformAbility.getFont().LJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generalFontScale ret=");
        sb.append(fLJ);
        sb.append(",fontMode=");
        sb.append(fontMode);
        IMLog.i(StringBuilderCache.release(sb));
        return Float.valueOf(fLJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        int i = RollingDigitView.d;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(RollingDigitView.d, RollingDigitView.e * 20, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        paint.setTextSize(RollingDigitView.f);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setAntiAlias(true);
        int i2 = 0;
        do {
            int iIntValue = RollingDigitView.g.get(i2).intValue();
            paint.getTextBounds(String.valueOf(i2), 0, 1, new Rect());
            String strValueOf = String.valueOf(i2);
            int i3 = RollingDigitView.d;
            int i4 = RollingDigitView.e;
            canvas.drawText(strValueOf, RollingDigitView.d / 2, ((iIntValue + 1) * i4) - ((i4 - r12.height()) / 2), paint);
            i2++;
        } while (i2 < 10);
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() / 2.0f, (Paint) null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        C2405581IzZ c2405581IzZ;
        C2405591Iza c2405591Iza;
        C0MI9 c0mi9LJFF = ImShootTogetherSetting.LIZIZ().LJFF();
        if (c0mi9LJFF == null || (c2405581IzZ = c0mi9LJFF.LIZ()) == null) {
            c2405581IzZ = new C2405581IzZ("传照片生成多人合照，领红包", "选择参与人数与风格", "照片原图将上传服务端用以生成合照并展示给其他合拍方", "上传照片开启合拍", "暂不可上传", "面部有遮挡，无法用于生成合照，请调整滤镜效果或重新拍照", "网络错误，请稍后重试", "活动太火爆了，请稍后重试", "重新拍照", "调整一下", "知道了", "拍合照", "等待合拍中 {0}/{1}", "合照生成中", "生成失败，再试一次", "合拍已过期", "你们的合照", "拍合照领红包", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "同一任务每人仅能抽到一次现金奖励", "发起新合拍", "参与合拍", "已参与", "生成中", "查看参与者图片", "上传图片拍合照", "拍合照领红包", "上传你的照片，与朋友生成合照（{0}/{1}）", "立即生成", "邀请更多朋友参与", "活动已结束", "本轮合照已完成", "知道了", "保存并发起", "上传并发起合照", "上传并参与合照");
        }
        C0MI9 c0mi9LJFF2 = ImShootTogetherSetting.LIZIZ().LJFF();
        if (c0mi9LJFF2 == null || (c2405591Iza = c0mi9LJFF2.LIZJ()) == null) {
            c2405591Iza = new C2405591Iza("传照片生成两人合照，领红包", "请选择风格", "照片原图将上传服务端用以生成合照并展示给其他合拍方", "上传照片开启合拍", "暂不可上传", "面部有遮挡，无法用于生成合照，请调整滤镜效果或重新拍照", "网络错误，请稍后重试", "活动太火爆了，请稍后重试", "重新拍照", "调整一下", "知道了", "拍合照", "等待合拍中 {0}/{1}", "合照生成中", "生成失败，再试一次", "合拍已过期", "你们的合照", "拍合照领红包", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "上传你的照片，与朋友生成合照", "同一任务每人仅能抽到一次现金奖励", "发起新合拍", "参与合拍", "已参与", "生成中", "查看参与者图片", "上传图片拍合照", "拍合照领红包", "上传你的照片，与朋友生成合照（{0}/{1}）", "立即生成", "邀请更多朋友参与", "活动已结束", "本轮合照已完成", "知道了", "保存并发起", "上传并发起合照", "上传并参与合照");
        }
        return new Pair(c2405581IzZ, c2405591Iza);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS310S0000000_13 aFLambdaS310S0000000_13) {
        final boolean z = false;
        final boolean z2 = true;
        AbstractC547890LUa[] abstractC547890LUaArr = {new C19QF(), new C21580619Qz(false)};
        AbstractC547890LUa[] abstractC547890LUaArr2 = {new C556480LlL(), new AbstractC547890LUa() { // from class: X.0LaN
            public static Aweme LIZIZ;
            public static FeedParam LIZJ;

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LaL
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b1e;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "VideoAnalyzeTop";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new ViewOnClickListenerC549650LaK(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (C0LOM.LIZ(param)) {
                    if (!Intrinsics.areEqual(LIZJ, param) || !Intrinsics.areEqual(LIZIZ, aweme)) {
                        LIZIZ = aweme;
                        LIZJ = param;
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }};
        AbstractC547890LUa[] abstractC547890LUaArr3 = {new C556480LlL(), new C21580619Qz(true)};
        AbstractC547890LUa[] abstractC547890LUaArr4 = {new C556480LlL(), new C21580619Qz(false)};
        AbstractC547890LUa[] abstractC547890LUaArr5 = {new C556480LlL(), new C21580619Qz(false)};
        final IMBottomOperationType iMBottomOperationType = IMBottomOperationType.CHANGE_PICTURE_AGAIN;
        final IMBottomOperationType iMBottomOperationType2 = IMBottomOperationType.VIDEO_PUBLISH;
        final IMBottomOperationType iMBottomOperationType3 = IMBottomOperationType.REPLY;
        Object objLJII = ToolsDetailServiceImpl.LJJIJIIJI().LJII();
        Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombar.components.IBottomBarCreatable");
        Object objLJIILIIL = ToolsDetailServiceImpl.LJJIJIIJI().LJIILIIL();
        Intrinsics.checkNotNull(objLJIILIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.bottombar.components.IBottomBarCreatable");
        final InterfaceC550290LbM[] interfaceC550290LbMArr = {new InterfaceC550290LbM() { // from class: X.0M0Y
            public final C0M0S LIZ = new C0M0S();
            public final C0M0T LIZIZ = new C0M0T();
            public List<? extends AbstractC550300LbN> LIZJ = CollectionsKt__CollectionsKt.emptyList();

            @Override // X.InterfaceC550290LbM
            public final int LJFF() {
                return R.layout.__res_0x7f0d0b49;
            }

            @Override // X.InterfaceC550290LbM
            public final Side LJII() {
                return Side.RIGHT;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZLLL() {
                if (!BravoCommentDetailFeedInputOptAB.LIZJ() && !BravoCommentDetailFeedInputOptAB.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZIZ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return LJIIIIZZ(rootView, managerContext);
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJI(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (this.LIZ.LIZ(aweme, param) && this.LIZIZ.LIZ(aweme, param)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZJ.isEmpty()) {
                    this.LIZJ = LJIIIIZZ(rootView, managerContext);
                }
                return this.LIZJ;
            }

            public final List<AbstractC550300LbN> LJIIIIZZ(View view, InterfaceC550250LbI interfaceC550250LbI) {
                int iIntValue;
                int iIntValue2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cef);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    Integer num = 8;
                    num.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZJ()).booleanValue()) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(iIntValue2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    Integer num2 = 8;
                    num2.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZ()).booleanValue()) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(iIntValue);
                    ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, -1, -1, C1501905na.LIZ(3.0f), -1);
                    if (C0M0Z.LIZ) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        c1317904z0LIZ.LIZJ.setCornerRadius(com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(16.0d));
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f06008e);
                        c1317904z0LIZ.LIZJ();
                    }
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC550300LbN[]{new ShareDairyButtonBottomView(view, interfaceC550250LbI, false), new AddToCollectBtnBottomView(view, interfaceC550250LbI)});
            }
        }, new InterfaceC550290LbM() { // from class: X.0LbY
            public final C550430Lba LIZ = new C550430Lba();
            public SchoolDailyButtonBottomView LIZIZ;

            @Override // X.InterfaceC550290LbM
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final int LJFF() {
                return R.layout.__res_0x7f0d0b46;
            }

            @Override // X.InterfaceC550290LbM
            public final Side LJII() {
                return Side.RIGHT;
            }

            @Override // X.InterfaceC550290LbM
            @Deprecated(message = "临时兼容现有场景")
            public final List<AbstractC550300LbN> LIZIZ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            @Deprecated(message = "临时兼容现有场景")
            public final List<AbstractC550300LbN> LIZJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return this.LIZ.LIZ(aweme, param);
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fzk);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = -2;
                }
                return new SchoolDailyButtonBottomView(rootView, managerContext);
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJI(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZIZ == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fzk);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = -2;
                    }
                    this.LIZIZ = new SchoolDailyButtonBottomView(rootView, managerContext);
                }
                return this.LIZIZ;
            }
        }, new InterfaceC550290LbM() { // from class: X.0M0W
            public final C0M0R LIZ = new C0M0R();
            public final C0M0T LIZIZ = new C0M0T();
            public List<? extends AbstractC550300LbN> LIZJ = CollectionsKt__CollectionsKt.emptyList();

            @Override // X.InterfaceC550290LbM
            public final int LJFF() {
                return R.layout.__res_0x7f0d0b49;
            }

            @Override // X.InterfaceC550290LbM
            public final Side LJII() {
                return Side.RIGHT;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZLLL() {
                if (!BravoCommentDetailFeedInputOptAB.LIZJ() && !BravoCommentDetailFeedInputOptAB.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZIZ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return LJIIIIZZ(rootView, managerContext);
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJI(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (this.LIZ.LIZ(aweme, param) && this.LIZIZ.LIZ(aweme, param)) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZJ.isEmpty()) {
                    this.LIZJ = LJIIIIZZ(rootView, managerContext);
                }
                return this.LIZJ;
            }

            public final List<AbstractC550300LbN> LJIIIIZZ(View view, InterfaceC550250LbI interfaceC550250LbI) {
                int iIntValue;
                int iIntValue2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cef);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    Integer num = 8;
                    num.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZJ()).booleanValue()) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(iIntValue2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    Integer num2 = 8;
                    num2.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZ()).booleanValue()) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(iIntValue);
                    ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, -1, -1, C1501905na.LIZ(3.0f), -1);
                    if (C0M0Z.LIZ) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        c1317904z0LIZ.LIZJ.setCornerRadius(com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(16.0d));
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f06008e);
                        c1317904z0LIZ.LIZJ();
                    }
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC550300LbN[]{new ShareToDiaryBottomView(view, interfaceC550250LbI, false), new AddToCollectBtnBottomView(view, interfaceC550250LbI)});
            }
        }, new InterfaceC550290LbM() { // from class: X.0M0X
            public List<? extends AbstractC550300LbN> LIZ = CollectionsKt__CollectionsKt.emptyList();

            @Override // X.InterfaceC550290LbM
            public final int LJFF() {
                return R.layout.__res_0x7f0d0b49;
            }

            @Override // X.InterfaceC550290LbM
            public final Side LJII() {
                return Side.RIGHT;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZLLL() {
                if (!BravoCommentDetailFeedInputOptAB.LIZJ() && !BravoCommentDetailFeedInputOptAB.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZIZ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return LJIIIIZZ(rootView, managerContext);
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final AbstractC550300LbN LJI(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return null;
            }

            @Override // X.InterfaceC550290LbM
            public final List<AbstractC550300LbN> LIZJ(View rootView, InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZ.isEmpty()) {
                    this.LIZ = LJIIIIZZ(rootView, managerContext);
                }
                return this.LIZ;
            }

            @Override // X.InterfaceC550290LbM
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!C1093580eSH.LIZIZ.getCommonService().LJFF(aweme) || C1073000dv5.LIZJ(aweme)) {
                    return false;
                }
                if ((aweme.isMeteor() || IMProxy.get().isImReduction() || aweme.isAwemeFromXiGua() || C21629519e6.LJJJJLL(aweme) || C21621719cq.LJIILLIIL(aweme) || ((!C1087900eJ7.LIZIZ(aweme) && !C1390260mAn.LJII(C1390260mAn.LJI(aweme), 16)) || (!((Boolean) BravoCommentDetailFeedInputAlignAB.LIZJ.getValue()).booleanValue() ? !((Boolean) BravoCommentDetailFeedInputAlignAB.LIZIZ.getValue()).booleanValue() || !Intrinsics.areEqual(param.getFrom(), "from_profile_self") || (!Intrinsics.areEqual(param.getTabName(), "familiar_recommend_tab") && !Intrinsics.areEqual(param.getTabName(), "collection")) : !Intrinsics.areEqual(param.getFrom(), "from_profile_self") ? !((Intrinsics.areEqual(param.getFrom(), "from_profile_other") || Intrinsics.areEqual(param.getFrom(), "folder_other_page")) && Intrinsics.areEqual(param.getTabName(), "collection")) : !(Intrinsics.areEqual(param.getTabName(), "familiar_recommend_tab") || Intrinsics.areEqual(param.getTabName(), "collection") || Intrinsics.areEqual(param.getTabName(), "like"))))) && !param.getShowShareToDiaryButton()) {
                    return false;
                }
                return true;
            }

            public final List<AbstractC550300LbN> LJIIIIZZ(View view, InterfaceC550250LbI interfaceC550250LbI) {
                int iIntValue;
                int iIntValue2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = -2;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cef);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    Integer num = 8;
                    num.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZJ()).booleanValue()) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(iIntValue2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    Integer num2 = 8;
                    num2.intValue();
                    if (Boolean.valueOf(BravoCommentDetailFeedInputOptAB.LIZ()).booleanValue()) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(iIntValue);
                    if (C0M0Z.LIZ) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        c1317904z0LIZ.LIZJ.setCornerRadius(com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(16.0d));
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f06008e);
                        c1317904z0LIZ.LIZJ();
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jo8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, -1, -1, C1501905na.LIZ(3.0f), -1);
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new ShareDairyButtonBottomView(view, interfaceC550250LbI, false));
            }
        }};
        return CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0Lbg
            public C550470Lbe LIZIZ;

            /* JADX WARN: Type inference failed for: r0v2, types: [X.0LUY, X.0Lbe] */
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                C550470Lbe c550470Lbe = this.LIZIZ;
                if (c550470Lbe == null) {
                    ?? r0 = new BaseDetailBottomOperation(managerContext) { // from class: X.0Lbe
                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            return R.layout.__res_0x7f0d1eb0;
                        }

                        @Override // X.C0LUY
                        public final String getTag() {
                            return "JxAppJumpEntranceOp";
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            View view = this.LIZIZ;
                            if (view != null) {
                                return new JxAppBottomView(view, this.LIZ);
                            }
                            return null;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                    this.LIZIZ = r0;
                    return r0;
                }
                return c550470Lbe;
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                String nickname;
                SelectUGBarInfo selectUGBarInfo;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JXAppJumpEntranceWrapper.shouldShow: desc=");
                sb.append(aweme.getDesc());
                sb.append(" author=");
                User author = aweme.getAuthor();
                String str = null;
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(" param.eventType=");
                sb.append(param.getEventType());
                sb.append(", JXAppBannerExp.enable=");
                sb.append(JXAppBannerExp.LIZ());
                StringBuilderCache.release(sb);
                if (((C0G2P) JxAppSelectUgDebarSettings.LIZIZ.getValue()).LIZ().contains(param.getEventType()) && (selectUGBarInfo = aweme.selectUgBar) != null && selectUGBarInfo.text != null) {
                    if (selectUGBarInfo != null) {
                        str = selectUGBarInfo.schema;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str) && JXAppBannerExp.LIZ()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }), CollectionsKt__CollectionsKt.listOf((Object[]) abstractC547890LUaArr), CollectionsKt__CollectionsJVMKt.listOf(new C19QF()), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LbW
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LbV
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d3259;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "ScheduledPublishBottomOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new AbstractC550300LbN(view, this.LIZ) { // from class: X.0LbU
                                public TextView q;
                                public TextView r;
                                public DmtTextView s;

                                @Override // X.AbstractC550510Lbi
                                public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJIIIZ() {
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJII(View view2) {
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    this.k = view2;
                                    this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.xrn);
                                    this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.xrl);
                                    this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILJJIL(), R.id.xrm);
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJFF(VideoItemParams videoItemParams) {
                                    LifePoiFeedButtonStruct button;
                                    String content;
                                    String title;
                                    Aweme aweme;
                                    LJI(videoItemParams);
                                    LifePoiFeedButtonBarStruct lifePoiFeedButtonBarStruct = null;
                                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                                        lifePoiFeedButtonBarStruct = aweme.lifePoiFeedButtonBarInfo;
                                    }
                                    TextView textView = this.q;
                                    if (textView != null) {
                                        if (lifePoiFeedButtonBarStruct == null || (title = lifePoiFeedButtonBarStruct.getTitle()) == null) {
                                            title = "带货赚佣金";
                                        }
                                        textView.setText(title);
                                    }
                                    TextView textView2 = this.r;
                                    if (textView2 != null) {
                                        if (lifePoiFeedButtonBarStruct == null || (content = lifePoiFeedButtonBarStruct.getContent()) == null) {
                                            content = "";
                                        }
                                        textView2.setText(content);
                                    }
                                    if (lifePoiFeedButtonBarStruct != null && (button = lifePoiFeedButtonBarStruct.getButton()) != null) {
                                        DmtTextView dmtTextView = this.s;
                                        if (dmtTextView != null) {
                                            dmtTextView.setVisibility(0);
                                            String text = button.getText();
                                            if (text == null) {
                                                text = "立即发布";
                                            }
                                            dmtTextView.setText(text);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, button, 491));
                                            return;
                                        }
                                        return;
                                    }
                                    DmtTextView dmtTextView2 = this.s;
                                    if (dmtTextView2 == null) {
                                        return;
                                    }
                                    dmtTextView2.setVisibility(8);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view, managerContext);
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                                }
                            };
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if ((Intrinsics.areEqual(param.getPoiFeedParam().getTrackerData().get("enter_from"), "creator_endorsement") || Intrinsics.areEqual(param.getPoiFeedParam().getTrackerData().get("_enter_from"), "creator_endorsement")) && aweme.lifePoiFeedButtonBarInfo != null) {
                    Map<String, String> trackerData = param.getPoiFeedParam().getTrackerData();
                    String str = param.getPoiFeedParam().getTrackerData().get("pre_page");
                    if (str == null) {
                        str = "";
                    }
                    trackerData.put("enter_from", str);
                    param.getPoiFeedParam().getTrackerData().put("_enter_from", "creator_endorsement");
                    return true;
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LbS
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LbR
                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        return null;
                    }

                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b33;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "VideoInvalidBottomOperation";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final View LJI(ViewGroup container) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(container, "container");
                        View viewLJI = super.LJI(container);
                        if (viewLJI != null && (layoutParams = viewLJI.getLayoutParams()) != null) {
                            int i = C14HE.LJIIL;
                            C14HE c14he = C920003bv.LIZ;
                            Context context = container.getContext();
                            c14he.getClass();
                            layoutParams.height = C14HE.LJFF(context);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJI, layoutParams);
                        }
                        return viewLJI;
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (aweme.getAwemeType() == -1) {
                    return true;
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LuH
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LuF
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b3a;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "LvDetailBottomOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new AbstractC550300LbN(view, this.LIZ) { // from class: X.0LuE
                                @Override // X.AbstractC550510Lbi
                                public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJIIIZ() {
                                }

                                @Override // X.AbstractC550300LbN
                                public final void onShow() {
                                    LJIILJJIL().setAlpha(1.0f);
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJFF(VideoItemParams videoItemParams) {
                                    LJIILJJIL().setAlpha(1.0f);
                                }

                                @Override // X.AbstractC550510Lbi
                                public final void LJII(View view2) {
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k46);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    LJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lal);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                    LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new DebounceOnClickListener() { // from class: X.0MiS
                                        {
                                            super(700L);
                                        }

                                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                        public final void doClick(View view3) {
                                            String strLJ = LVTServiceImpl.LJJI().LJ();
                                            if (strLJ != null) {
                                                Context context = LJIILJJIL().getContext();
                                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                SmartRoute smartRoute = new SmartRoute(context);
                                                smartRoute.withUrl(strLJ);
                                                Intrinsics.checkNotNull(smartRoute);
                                                smartRoute.withParam("from_page", "personal_homepage_like");
                                                smartRoute.open();
                                            }
                                        }
                                    });
                                    if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                                        ViewExtensionsKt.LJII(LJIILJJIL());
                                    } else {
                                        ViewExtensionsKt.LJIIIIZZ(LJIILJJIL());
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view, managerContext);
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                                }
                            };
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                ILongVideoPlusService.LIZ.getClass();
                if (ILongVideoPlusService.Companion.LIZ().LJIILIIL(aweme) && !Intrinsics.areEqual(param.getEnterFrom(), "homepage_mediumvideo") && !C09EF.LIZIZ(param.getEventType())) {
                    return true;
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LdW
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LdY
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b40;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "NewStickerChallenge";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new ViewOnClickListenerC1150070fvO(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new C0LZS()), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0Lde
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Ldg
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d08d3;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "DuetSing";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new C551750Ldi(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (Intrinsics.areEqual(param.getEventType(), "duet_page") && CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"duet_page_duet", "duet_page_sing"}).contains(param.getFrom())) {
                    return true;
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LlG
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LlI
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b50;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "StoryReplyBottom";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new StoryReplyBottomView(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return FamiliarFeedService.INSTANCE.shouldShowDetailBottomReplyAction(param, aweme);
            }
        }), CollectionsKt__CollectionsKt.listOf((Object[]) abstractC547890LUaArr2), CollectionsKt__CollectionsKt.listOf((Object[]) abstractC547890LUaArr3), CollectionsKt__CollectionsJVMKt.listOf(new C556460LlJ()), CollectionsKt__CollectionsKt.listOf((Object[]) abstractC547890LUaArr4), CollectionsKt__CollectionsKt.listOf((Object[]) abstractC547890LUaArr5), CollectionsKt__CollectionsJVMKt.listOf(new C21580619Qz(false)), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa(iMBottomOperationType) { // from class: X.0Lpt
            public final IMBottomOperationType LIZIZ;
            public boolean LIZJ;

            {
                Intrinsics.checkNotNullParameter(iMBottomOperationType, "opType");
                this.LIZIZ = iMBottomOperationType;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZJ) {
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpx
                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            return null;
                        }

                        @Override // X.C0LUY
                        public final String getTag() {
                            return "IMVoidBottomOperation";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            PlatformAbility.LIZIZ.getCommonFeed().LJJIIZ();
                            return R.layout.__res_0x7f0d1c38;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                int i = C551700Ldd.LIZ[this.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpu
                            @Override // X.C0LUY
                            public final String getTag() {
                                return "IMReplyBottomOperation";
                            }

                            @Override // X.C0LUY
                            public final int getLayoutId() {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                return R.layout.__res_0x7f0d1686;
                            }

                            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                            public final AbstractC550300LbN LIZLLL() {
                                View view = this.LIZIZ;
                                C1732220v4L c1732220v4L = null;
                                if (view != null) {
                                    C0LMC c0lmcR2 = this.LIZ.r2();
                                    if (c0lmcR2 != null) {
                                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                        c1732220v4L = new C1732220v4L(view, c0lmcR2);
                                    }
                                    Intrinsics.checkNotNull(c1732220v4L, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                    c1732220v4L.LJJII(this.LIZ);
                                }
                                return c1732220v4L;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(managerContext);
                                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                            }
                        };
                    }
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpv
                        @Override // X.C0LUY
                        public final String getTag() {
                            return "VideoPublishBottomIm";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            return R.layout.__res_0x7f0d1ca9;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            View view = this.LIZIZ;
                            C559430Lq6 c559430Lq6 = null;
                            if (view != null) {
                                C0LMC c0lmcR2 = this.LIZ.r2();
                                if (c0lmcR2 != null) {
                                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                    c559430Lq6 = new C559430Lq6(view, c0lmcR2);
                                }
                                Intrinsics.checkNotNull(c559430Lq6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                c559430Lq6.LJJII(this.LIZ);
                            }
                            return c559430Lq6;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpw
                    @Override // X.C0LUY
                    public final String getTag() {
                        return "ChangePictureAgainBottomIm";
                    }

                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                        return R.layout.__res_0x7f0d16bd;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        C559360Lpz c559360Lpz = null;
                        if (view != null) {
                            C0LMC c0lmcR2 = this.LIZ.r2();
                            if (c0lmcR2 != null) {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                c559360Lpz = new C559360Lpz(view, c0lmcR2);
                            }
                            Intrinsics.checkNotNull(c559360Lpz, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                            c559360Lpz.LJJII(this.LIZ);
                        }
                        return c559360Lpz;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                boolean z3;
                boolean z4;
                boolean z5;
                ShootTogetherContent shootTogetherContent;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = param.isShareMergeCanSlide();
                String from = param.getFrom();
                if (from == null) {
                    from = "";
                }
                if (!param.isFromChatDetail() && !param.isFromSharedAlbum()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                if (activityStack.length == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z6 = !z4;
                if (param.isShareMergeCanSlide() && aweme.getAwemeType() != 6000) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((Intrinsics.areEqual("from_chat", from) || param.isFromSharedAlbum()) && z3 && z6 && !z5) {
                    InterfaceC559380Lq1 replyInputService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService();
                    IMBottomOperationType iMBottomOperationType4 = this.LIZIZ;
                    replyInputService.getClass();
                    if (iMBottomOperationType4 == IMBottomOperationType.CHANGE_PICTURE_AGAIN) {
                        List<Integer> list = C575280MaZ.LIZ;
                        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ != null && ((!C20456814uR.LIZIZ(messageLIZJ) || (messageLIZJ.getMsgType() != 111 && messageLIZJ.getMsgType() != 116)) && ((messageLIZJ.getMsgType() == 111 || messageLIZJ.getMsgType() == 116) && !messageLIZJ.isSelf() && !CommonExtKt.LJIILIIL(messageLIZJ)))) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.VIDEO_PUBLISH) {
                        if (C0M0Q.LIZ(aweme)) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.REPLY) {
                        List<Integer> list2 = C575280MaZ.LIZ;
                        Message messageLIZJ2 = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ2 == null) {
                            return true;
                        }
                        if (messageLIZJ2.getMsgType() != 141 && messageLIZJ2.getMsgType() != 153) {
                            return true;
                        }
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLIZJ2);
                        if (!(baseContentLIZ instanceof ShootTogetherContent) || (shootTogetherContent = (ShootTogetherContent) baseContentLIZ) == null || !shootTogetherContent.shouldShowPublishInFeedDetail()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa(iMBottomOperationType2) { // from class: X.0Lpt
            public final IMBottomOperationType LIZIZ;
            public boolean LIZJ;

            {
                Intrinsics.checkNotNullParameter(iMBottomOperationType2, "opType");
                this.LIZIZ = iMBottomOperationType2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZJ) {
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpx
                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            return null;
                        }

                        @Override // X.C0LUY
                        public final String getTag() {
                            return "IMVoidBottomOperation";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            PlatformAbility.LIZIZ.getCommonFeed().LJJIIZ();
                            return R.layout.__res_0x7f0d1c38;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                int i = C551700Ldd.LIZ[this.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpu
                            @Override // X.C0LUY
                            public final String getTag() {
                                return "IMReplyBottomOperation";
                            }

                            @Override // X.C0LUY
                            public final int getLayoutId() {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                return R.layout.__res_0x7f0d1686;
                            }

                            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                            public final AbstractC550300LbN LIZLLL() {
                                View view = this.LIZIZ;
                                C1732220v4L c1732220v4L = null;
                                if (view != null) {
                                    C0LMC c0lmcR2 = this.LIZ.r2();
                                    if (c0lmcR2 != null) {
                                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                        c1732220v4L = new C1732220v4L(view, c0lmcR2);
                                    }
                                    Intrinsics.checkNotNull(c1732220v4L, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                    c1732220v4L.LJJII(this.LIZ);
                                }
                                return c1732220v4L;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(managerContext);
                                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                            }
                        };
                    }
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpv
                        @Override // X.C0LUY
                        public final String getTag() {
                            return "VideoPublishBottomIm";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            return R.layout.__res_0x7f0d1ca9;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            View view = this.LIZIZ;
                            C559430Lq6 c559430Lq6 = null;
                            if (view != null) {
                                C0LMC c0lmcR2 = this.LIZ.r2();
                                if (c0lmcR2 != null) {
                                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                    c559430Lq6 = new C559430Lq6(view, c0lmcR2);
                                }
                                Intrinsics.checkNotNull(c559430Lq6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                c559430Lq6.LJJII(this.LIZ);
                            }
                            return c559430Lq6;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpw
                    @Override // X.C0LUY
                    public final String getTag() {
                        return "ChangePictureAgainBottomIm";
                    }

                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                        return R.layout.__res_0x7f0d16bd;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        C559360Lpz c559360Lpz = null;
                        if (view != null) {
                            C0LMC c0lmcR2 = this.LIZ.r2();
                            if (c0lmcR2 != null) {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                c559360Lpz = new C559360Lpz(view, c0lmcR2);
                            }
                            Intrinsics.checkNotNull(c559360Lpz, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                            c559360Lpz.LJJII(this.LIZ);
                        }
                        return c559360Lpz;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                boolean z3;
                boolean z4;
                boolean z5;
                ShootTogetherContent shootTogetherContent;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = param.isShareMergeCanSlide();
                String from = param.getFrom();
                if (from == null) {
                    from = "";
                }
                if (!param.isFromChatDetail() && !param.isFromSharedAlbum()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                if (activityStack.length == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z6 = !z4;
                if (param.isShareMergeCanSlide() && aweme.getAwemeType() != 6000) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((Intrinsics.areEqual("from_chat", from) || param.isFromSharedAlbum()) && z3 && z6 && !z5) {
                    InterfaceC559380Lq1 replyInputService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService();
                    IMBottomOperationType iMBottomOperationType4 = this.LIZIZ;
                    replyInputService.getClass();
                    if (iMBottomOperationType4 == IMBottomOperationType.CHANGE_PICTURE_AGAIN) {
                        List<Integer> list = C575280MaZ.LIZ;
                        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ != null && ((!C20456814uR.LIZIZ(messageLIZJ) || (messageLIZJ.getMsgType() != 111 && messageLIZJ.getMsgType() != 116)) && ((messageLIZJ.getMsgType() == 111 || messageLIZJ.getMsgType() == 116) && !messageLIZJ.isSelf() && !CommonExtKt.LJIILIIL(messageLIZJ)))) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.VIDEO_PUBLISH) {
                        if (C0M0Q.LIZ(aweme)) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.REPLY) {
                        List<Integer> list2 = C575280MaZ.LIZ;
                        Message messageLIZJ2 = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ2 == null) {
                            return true;
                        }
                        if (messageLIZJ2.getMsgType() != 141 && messageLIZJ2.getMsgType() != 153) {
                            return true;
                        }
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLIZJ2);
                        if (!(baseContentLIZ instanceof ShootTogetherContent) || (shootTogetherContent = (ShootTogetherContent) baseContentLIZ) == null || !shootTogetherContent.shouldShowPublishInFeedDetail()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa(iMBottomOperationType3) { // from class: X.0Lpt
            public final IMBottomOperationType LIZIZ;
            public boolean LIZJ;

            {
                Intrinsics.checkNotNullParameter(iMBottomOperationType3, "opType");
                this.LIZIZ = iMBottomOperationType3;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                if (this.LIZJ) {
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpx
                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            return null;
                        }

                        @Override // X.C0LUY
                        public final String getTag() {
                            return "IMVoidBottomOperation";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            PlatformAbility.LIZIZ.getCommonFeed().LJJIIZ();
                            return R.layout.__res_0x7f0d1c38;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                int i = C551700Ldd.LIZ[this.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpu
                            @Override // X.C0LUY
                            public final String getTag() {
                                return "IMReplyBottomOperation";
                            }

                            @Override // X.C0LUY
                            public final int getLayoutId() {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                return R.layout.__res_0x7f0d1686;
                            }

                            @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                            public final AbstractC550300LbN LIZLLL() {
                                View view = this.LIZIZ;
                                C1732220v4L c1732220v4L = null;
                                if (view != null) {
                                    C0LMC c0lmcR2 = this.LIZ.r2();
                                    if (c0lmcR2 != null) {
                                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                        c1732220v4L = new C1732220v4L(view, c0lmcR2);
                                    }
                                    Intrinsics.checkNotNull(c1732220v4L, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                    c1732220v4L.LJJII(this.LIZ);
                                }
                                return c1732220v4L;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(managerContext);
                                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                            }
                        };
                    }
                    return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpv
                        @Override // X.C0LUY
                        public final String getTag() {
                            return "VideoPublishBottomIm";
                        }

                        @Override // X.C0LUY
                        public final int getLayoutId() {
                            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                            return R.layout.__res_0x7f0d1ca9;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                        public final AbstractC550300LbN LIZLLL() {
                            View view = this.LIZIZ;
                            C559430Lq6 c559430Lq6 = null;
                            if (view != null) {
                                C0LMC c0lmcR2 = this.LIZ.r2();
                                if (c0lmcR2 != null) {
                                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                    c559430Lq6 = new C559430Lq6(view, c0lmcR2);
                                }
                                Intrinsics.checkNotNull(c559430Lq6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                                c559430Lq6.LJJII(this.LIZ);
                            }
                            return c559430Lq6;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(managerContext);
                            Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                        }
                    };
                }
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lpw
                    @Override // X.C0LUY
                    public final String getTag() {
                        return "ChangePictureAgainBottomIm";
                    }

                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                        return R.layout.__res_0x7f0d16bd;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        C559360Lpz c559360Lpz = null;
                        if (view != null) {
                            C0LMC c0lmcR2 = this.LIZ.r2();
                            if (c0lmcR2 != null) {
                                ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService().getClass();
                                c559360Lpz = new C559360Lpz(view, c0lmcR2);
                            }
                            Intrinsics.checkNotNull(c559360Lpz, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.widget.IMCommonDetailBottomView");
                            c559360Lpz.LJJII(this.LIZ);
                        }
                        return c559360Lpz;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                boolean z3;
                boolean z4;
                boolean z5;
                ShootTogetherContent shootTogetherContent;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = param.isShareMergeCanSlide();
                String from = param.getFrom();
                if (from == null) {
                    from = "";
                }
                if (!param.isFromChatDetail() && !param.isFromSharedAlbum()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                if (activityStack.length == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z6 = !z4;
                if (param.isShareMergeCanSlide() && aweme.getAwemeType() != 6000) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((Intrinsics.areEqual("from_chat", from) || param.isFromSharedAlbum()) && z3 && z6 && !z5) {
                    InterfaceC559380Lq1 replyInputService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getReplyInputService();
                    IMBottomOperationType iMBottomOperationType4 = this.LIZIZ;
                    replyInputService.getClass();
                    if (iMBottomOperationType4 == IMBottomOperationType.CHANGE_PICTURE_AGAIN) {
                        List<Integer> list = C575280MaZ.LIZ;
                        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ != null && ((!C20456814uR.LIZIZ(messageLIZJ) || (messageLIZJ.getMsgType() != 111 && messageLIZJ.getMsgType() != 116)) && ((messageLIZJ.getMsgType() == 111 || messageLIZJ.getMsgType() == 116) && !messageLIZJ.isSelf() && !CommonExtKt.LJIILIIL(messageLIZJ)))) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.VIDEO_PUBLISH) {
                        if (C0M0Q.LIZ(aweme)) {
                            return true;
                        }
                    } else if (iMBottomOperationType4 == IMBottomOperationType.REPLY) {
                        List<Integer> list2 = C575280MaZ.LIZ;
                        Message messageLIZJ2 = C575280MaZ.LIZJ(aweme, false);
                        if (messageLIZJ2 == null) {
                            return true;
                        }
                        if (messageLIZJ2.getMsgType() != 141 && messageLIZJ2.getMsgType() != 153) {
                            return true;
                        }
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLIZJ2);
                        if (!(baseContentLIZ instanceof ShootTogetherContent) || (shootTogetherContent = (ShootTogetherContent) baseContentLIZ) == null || !shootTogetherContent.shouldShowPublishInFeedDetail()) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new C556480LlL()), CollectionsKt__CollectionsJVMKt.listOf(objLJII), CollectionsKt__CollectionsJVMKt.listOf(objLJIILIIL), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0Lda
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Ldc
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b1b;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "CollectChallengeBottomOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new C1330210kbw(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (aweme.isLive()) {
                    return false;
                }
                return param.isChallengeCollectBottomBarShow();
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0LUf
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(final InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LZQ
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b5b;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "VideoDiaryOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new ViewOnClickListenerC559750Lqc(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!AccountProxyService.userService().isMe(aweme.getAuthorUid()) && param.isVideoDiary() && !Intrinsics.areEqual(param.getEventType(), "monthly_diary")) {
                    return true;
                }
                return false;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0l8K
            public static final /* synthetic */ int LIZJ = 0;
            public C1350300l8L LIZIZ;

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                C1350300l8L c1350300l8L = this.LIZIZ;
                if (c1350300l8L == null) {
                    C1350300l8L c1350300l8L2 = new C1350300l8L(managerContext);
                    this.LIZIZ = c1350300l8L2;
                    return c1350300l8L2;
                }
                return c1350300l8L;
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                String nickname;
                ViewOnClickListenerC1079900e6D viewOnClickListenerC1079900e6D;
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchAppJumpEntranceWrapper.shouldShow: desc=");
                sb.append(aweme.getDesc());
                sb.append(" author=");
                User author = aweme.getAuthor();
                String nickname2 = null;
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(' ');
                StringBuilderCache.release(sb);
                boolean zLIZ = C1079910e6E.LIZ(aweme, param);
                if (zLIZ) {
                    if (((Boolean) SearchAppBannerClientFrequencyExperiment.LIZ.getValue()).booleanValue() && (aid = aweme.getAid()) != null) {
                        zLIZ = GuideBarClientFrequencyManager.LIZ(C21578319Qc.LIZ(aweme), aid, false);
                        if (zLIZ) {
                        }
                    } else {
                        zLIZ = true;
                    }
                    C1350300l8L c1350300l8L = this.LIZIZ;
                    if (c1350300l8L != null && (viewOnClickListenerC1079900e6D = c1350300l8L.LJI) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SearchAppBottomView.updateContent: desc=");
                        sb2.append(aweme.getDesc());
                        sb2.append(" author=");
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            nickname2 = author2.getNickname();
                        }
                        sb2.append(nickname2);
                        sb2.append("  ");
                        StringBuilderCache.release(sb2);
                        viewOnClickListenerC1079900e6D.LJJII(aweme);
                    }
                }
                return zLIZ;
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa() { // from class: X.0l8I
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new SearchInputComponentOperation(managerContext);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
            @Override // X.C0LUZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, com.ss.android.ugc.aweme.feed.param.FeedParam r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "param"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "aweme"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    boolean r4 = com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan.LIZ()
                    boolean r0 = X.C21621719cq.LJIILIIL(r6)
                    r3 = 1
                    if (r0 != 0) goto L95
                    java.lang.String r0 = r7.getEventType()
                    if (r0 == 0) goto L21
                    boolean r0 = r7.isTrendsFeed()
                    if (r0 != 0) goto L95
                L21:
                    java.lang.String r1 = r7.getEventType()
                    java.lang.String r0 = "duet_page"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L37
                    java.lang.String r0 = r7.getDuetOriginId()
                    boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
                    if (r0 != 0) goto L95
                L37:
                    java.lang.String r1 = r7.getEventType()
                    java.lang.String r0 = "single_song"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L95
                    java.lang.String r1 = r7.getEventType()
                    java.lang.String r0 = "getEventType(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1717891592: goto Lc1;
                        case -1318110986: goto Lb8;
                        case -728615316: goto Lca;
                        case -728228373: goto Laf;
                        case 1707753023: goto La6;
                        case 2115406067: goto L9d;
                        default: goto L53;
                    }
                L53:
                    java.lang.String r1 = r7.getEventType()
                    java.lang.String r0 = "mv_page"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L95
                    java.lang.String r0 = r7.getEventType()
                    java.lang.String r2 = "jianying_mv_page"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                    java.lang.String r1 = "from_detail_activity"
                    if (r0 == 0) goto L77
                    java.lang.String r0 = r7.getFrom()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L95
                L77:
                    java.lang.String r0 = r7.getEventType()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                    if (r0 == 0) goto L9b
                    java.lang.String r0 = r7.getFrom()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L9b
                    com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService r0 = com.ss.android.ugc.aweme.ToolsDetailServiceImpl.LJJIJIIJI()
                    boolean r0 = r0.LJIJJ()
                    if (r0 == 0) goto L9b
                L95:
                    r0 = 1
                L96:
                    if (r4 == 0) goto Ld3
                    if (r0 != 0) goto Ld3
                    return r3
                L9b:
                    r0 = 0
                    goto L96
                L9d:
                    java.lang.String r0 = "video_shoot_page"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L95
                    goto L53
                La6:
                    java.lang.String r0 = "diary_prop_shoot"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L95
                    goto L53
                Laf:
                    java.lang.String r0 = "prop_page"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L95
                    goto L53
                Lb8:
                    java.lang.String r0 = "prop_as_templage_page"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L95
                    goto L53
                Lc1:
                    java.lang.String r0 = "h5_aigc_activity"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L95
                    goto L53
                Lca:
                    java.lang.String r0 = "prop_card"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L53
                    goto L95
                Ld3:
                    r3 = 0
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1350270l8I.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam):boolean");
            }
        }), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa(interfaceC550290LbMArr) { // from class: X.0LUe
            public final List<InterfaceC550290LbM> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC550290LbMArr, "sideViews");
                this.LIZIZ = ArraysKt___ArraysKt.toList(interfaceC550290LbMArr);
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BottomInputComponentOperation(this.LIZIZ, managerContext);
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return BravoCommentDetailFeedInputOptAB.LIZIZ();
            }
        }), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R(), new C0M0T()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R(), new C0M0T()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new C0M0S(), new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0T()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C550430Lba()}), CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC547890LUa[]{new AbstractC547890LUa(z2) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z2;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        }, new C0M0R(), new C0M0T()}), CollectionsKt__CollectionsJVMKt.listOf(new AbstractC547890LUa(z) { // from class: X.0LbJ
            public final boolean LIZIZ;

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            {
                this.LIZIZ = z;
            }

            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new C550240LbH(managerContext, this.LIZIZ);
            }
        })});
    }
}
