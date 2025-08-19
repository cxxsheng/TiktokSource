package kotlin.jvm.internal;

import X.AnonymousClass1025;
import X.AnonymousClass1046;
import X.AnonymousClass1141;
import X.C01MN;
import X.C09B3;
import X.C09H3;
import X.C101C;
import X.C101D;
import X.C102G;
import X.C102W;
import X.C103G;
import X.C104E;
import X.C104P;
import X.C1052850dOa;
import X.C105J;
import X.C105K;
import X.C10AX;
import X.C10DD;
import X.C10EN;
import X.C10G5;
import X.C10GD;
import X.C10HM;
import X.C10IC;
import X.C10KS;
import X.C10Y5;
import X.C1149160ftv;
import X.C118I;
import X.C119W;
import X.C11B9;
import X.C11BD;
import X.C11F9;
import X.C11FA;
import X.C1324580kSr;
import X.C1381380lwT;
import X.C13Q6;
import X.C144W;
import X.C1790310wa2;
import X.C1790490waK;
import X.C1854570yFg;
import X.C1856900yJR;
import X.C1856920yJT;
import X.C1918680zv5;
import X.C1918760zvD;
import X.C1918800zvH;
import X.C1918810zvI;
import X.C1918840zvL;
import X.C1919070zvi;
import X.C1919080zvj;
import X.C1919150zvq;
import X.C1919210zvw;
import X.C1919220zvx;
import X.C1919250zw0;
import X.C1919270zw2;
import X.C1919330zw8;
import X.C1919340zw9;
import X.C1919350zwA;
import X.C1919370zwC;
import X.C1919390zwE;
import X.C1919420zwH;
import X.C1919430zwI;
import X.C1919470zwM;
import X.C1919480zwN;
import X.C1919490zwO;
import X.C1919500zwP;
import X.C1919510zwQ;
import X.C1919520zwR;
import X.C1919530zwS;
import X.C1919540zwT;
import X.C1919590zwY;
import X.C1919660zwf;
import X.C1919700zwj;
import X.C1919710zwk;
import X.C1919720zwl;
import X.C1919840zwx;
import X.C1919880zx1;
import X.C1919890zx2;
import X.C1919900zx3;
import X.C1920050zxI;
import X.C1920140zxR;
import X.C1920310zxi;
import X.C1920340zxl;
import X.C1921050zyu;
import X.C1921080zyx;
import X.C1921370zzQ;
import X.C1921650zzs;
import X.C1921660zzt;
import X.C192189100q;
import X.C192208101j;
import X.C192221101w;
import X.C192222101x;
import X.C192228102d;
import X.C192232102h;
import X.C192432109z;
import X.C19244310Ak;
import X.C19266510Iy;
import X.C19269810Kf;
import X.C19269910Kg;
import X.C19293810Tl;
import X.C19294110To;
import X.C19294310Tq;
import X.C19298810Vj;
import X.C19299610Vr;
import X.C19304610Xp;
import X.C19308210Yz;
import X.C19317910b8;
import X.C19318010b9;
import X.C19320110bU;
import X.C19326610cX;
import X.C19326710cY;
import X.C19333510de;
import X.C19345910fe;
import X.C19356610hN;
import X.C19362310iI;
import X.C19370010jX;
import X.C19372010jr;
import X.C19373010k1;
import X.C19373710k8;
import X.C19379610l5;
import X.C19382710la;
import X.C19385910m6;
import X.C19388110mS;
import X.C19389310me;
import X.C19391710n2;
import X.C19394710nW;
import X.C19423710sC;
import X.C19431710tU;
import X.C19448010w7;
import X.C19450410wV;
import X.C19459210xv;
import X.C19471010zp;
import X.C194748111b;
import X.C194846114v;
import X.C194849114y;
import X.C194928117z;
import X.C19507411Dp;
import X.C1D09;
import X.C205160159n;
import X.C20545715Ky;
import X.C20637715iW;
import X.C2254751D6w;
import X.C2256721DEl;
import X.C559630LqQ;
import X.C766120Tuh;
import X.C779650UbQ;
import X.C780840UdL;
import X.C8360038h;
import X.C886800Yjr;
import X.C887703Se;
import X.C896400YzL;
import X.C896410YzM;
import X.CallableC19355610hD;
import X.InterfaceC1065270dic;
import X.InterfaceC1856910yJS;
import X.InterfaceC2209471BSs;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Size;
import android.util.TypedValue;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.im.core.opt.SdkOptionsGroupCheckUserInfoFallback;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockBrandExperiment;
import com.bytedance.ies.ugc.aweme.debug.InterestFeedBackRecallTextShowAB;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutColdStartPlaceholderAB;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningFetchModel;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.novelapi.entry.NovelProfileCardEntryService;
import com.bytedance.im.core.abtest.GroupCheckUserInfoFallbackConfig;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ScrollBgTaskDelayTimeAB;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.feed.lynx.api.LightFeedbackApi;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionRefAlbumBottomTextConfig;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayCopyRightEntranceOpt;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bigcard.exp.RecommendCardDeduplicateCardSettings;
import com.ss.android.ugc.aweme.bigcard.manager.FamiliarFeedInsertRecommendUserCardManager;
import com.ss.android.ugc.aweme.bigcard.manager.InsertRecUserCardIntoRecFeedManager;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateInsertFrequency;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.FamiliarMateScene;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.LinkShareIntensifyConfigSettings;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendFrequency;
import com.ss.android.ugc.aweme.bizlogic.follow.greeting.FamiliarFollowBtnDowngradeSettings;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.api.RemarkApi;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeNAPlayerGeckoMinVersion;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt;
import com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler.C2ImageRequestScheduler;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntryColdLaunchGuideExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewHorizontalLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewVerticalLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.NewEntryConfig;
import com.ss.android.ugc.aweme.closefriends.ICloseFriendsOperationApi;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsRelationRefactorSettings;
import com.ss.android.ugc.aweme.closefriends.notes.NotesDataCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.api.ECMallMultiTabCoinFeedApi;
import com.ss.android.ugc.aweme.commercialize.ab.AdFeedGestureExp;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorAdapterServiceImpl;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.FeedConvertOrderCenterSettings;
import com.ss.android.ugc.aweme.commercialize.setting.SmartPhoneABSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextCombinedConfig;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.contact.component.UploadContactComponent$onCreate$1$2;
import com.ss.android.ugc.aweme.contact.experiment.ContactPermissionDenyTextExp;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.FansNoticeSyncContactNameConfigSetting;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.enterprise.settings.CommentLinkStyleExperiment;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseBtmChainConfigSetting;
import com.ss.android.ugc.aweme.exp.C2PreloadC2FakeRefreshTimeExp;
import com.ss.android.ugc.aweme.experiment.CheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.experiment.CommentPreloadConfig;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.FeedPageRequestOptOnlyOnCreate;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HandlePreloadPostDataOpt;
import com.ss.android.ugc.aweme.experiment.MiniGameFeedsAnchorAB;
import com.ss.android.ugc.aweme.experiment.MiniGameFeedsAnchorExpConfig;
import com.ss.android.ugc.aweme.experiment.PoiPythiaPerfMarkExperiment;
import com.ss.android.ugc.aweme.experiment.SinglePageRequestOptOnlyOnCreate;
import com.ss.android.ugc.aweme.experiment.XiaoyiOftenWatchDonationConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.notice.exp.ImmerseFriendsRequestNoticeBottomSettings;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.snackbar.SnackbarQueueManager;
import com.ss.android.ugc.aweme.familiar.statistics.UnFollowFamiliarVideoMonitorSettings;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.aweme.favorites.auto_group.IRecommendCollectionFolderService;
import com.ss.android.ugc.aweme.favorites.exp.LongVideoCollectTabAB;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesActionProxy;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.step.StepQuickChooseCollectByLongPress;
import com.ss.android.ugc.aweme.favorites.settings.SicilyShootPositionSettings;
import com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowActionBtnPriorityExperiment;
import com.ss.android.ugc.aweme.feed.experiment.PersonalRecommendBottomBarConfig;
import com.ss.android.ugc.aweme.feed.experiment.ProfileCollectSureExp;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.feed.mask.ab.AWENewFeedVideoMask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.experiment.ActiveFansPageConfigExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FamiliarListFetcher;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import com.ss.android.ugc.aweme.friends.friendlist.repository.QueryFriendListApi;
import com.ss.android.ugc.aweme.friends.friendlist.repository.RelationListFetcher;
import com.ss.android.ugc.aweme.friends.utils.LargeFontUtils;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingConfig;
import com.ss.android.ugc.aweme.generalpost.loading.ToolsGeneralPostLoadingConfig;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.hubble.feed.ab.SearchHubbleDoubleListElementConfig;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.ab.GuideMayaMainMangoDialogConfig;
import com.ss.android.ugc.aweme.im.ab.GuideMayaReverseSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMWaterMarkExp;
import com.ss.android.ugc.aweme.im.abtest.ABOptLongClickSpecialString;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyDialogConfig;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp2;
import com.ss.android.ugc.aweme.im.abtest.IMRemindOpenPushTipSetting;
import com.ss.android.ugc.aweme.im.abtest.IMWaterMarkConfig;
import com.ss.android.ugc.aweme.im.abtest.ImTextMergeEmojiSettings;
import com.ss.android.ugc.aweme.im.abtest.SmartAssistantGuideSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveMsgCardSetting;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMContinuesChatPushGuideSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSchemaOptimizeBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDiskCleanDialogSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupConfigBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRemindFriendOpenPushSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.ImMsgVibrateSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.EnableImGuideSettings;
import com.ss.android.ugc.aweme.im.service.IMFlavorService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImFriendActivePushControlSetting;
import com.ss.android.ugc.aweme.im.service.popview.AfterSharePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.share.settings.IMShareContactListStrategyConfig;
import com.ss.android.ugc.aweme.im.sparktoyguide.IMMayaGuideRewardPopupSettings;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakScreenShotUploadRetrySettings;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakWidgetRetrySettings;
import com.ss.android.ugc.aweme.interaction.digg.experiment.CommentLikeTabTextConfigSettings;
import com.ss.android.ugc.aweme.kiwi.performance.QVsyncWorker;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live_ad.ab.WindmillLandingPageLiveWindowExp;
import com.ss.android.ugc.aweme.longvideoplus.ad.api.MLVideoMidAdsRequestApi;
import com.ss.android.ugc.aweme.main.experiment.AntiBurnTimeoutGrayExp;
import com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment;
import com.ss.android.ugc.aweme.main.screenburn.v5.ScreenInBurnStrategyV5;
import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.mate.apply.exp.MateApplySayHelloText;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler;
import com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandlerKt;
import com.ss.android.ugc.aweme.mate.feedcard.exp.MateObdFeedCardSettings;
import com.ss.android.ugc.aweme.mate.feedcard.vm.MateObdFeedAddMateCardVM;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerSettings;
import com.ss.android.ugc.aweme.mate.guide.story_permission.StoryUnMatePermissionBannerConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.storytab.StoryTabMateFooterSettings;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpMiniGameGiftIconAb;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExperiment;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2EnterVideoAnimOptimizeExp;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperimentV3;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.custom_view.PadGameSkyViewNew;
import com.ss.android.ugc.aweme.pad_impl.channel.long_video.experiment.PadLongVideoTabExperiment;
import com.ss.android.ugc.aweme.pineapple.RPApi;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletInnerRequestRetry;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.location.permission.PoiCommonInterfaceExperiment;
import com.ss.android.ugc.aweme.poi.rate.api.PoiFTaskFeedApi;
import com.ss.android.ugc.aweme.privacy.publish.AwemeVisibilityProtectionSettings;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import com.ss.android.ugc.aweme.profile.api.ProfileTipApi;
import com.ss.android.ugc.aweme.profile.cardentry.BrowsingHistoryCardEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.FrequentlyVisitedCardEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.MoreCardEntryService;
import com.ss.android.ugc.aweme.profile.cardentry.WatchLaterCardEntryService;
import com.ss.android.ugc.aweme.profile.experiment.BlockItSeeMeTextExperiment;
import com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList;
import com.ss.android.ugc.aweme.profile.experiment.CommentCollectTabTextConfigSettings;
import com.ss.android.ugc.aweme.profile.experiment.DefaultAvatarSetOptSettings;
import com.ss.android.ugc.aweme.profile.experiment.PandaPerformanceMonitorExperimentV2;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreCloseFriendText;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsForbidList;
import com.ss.android.ugc.aweme.profile.experiment.VSLargeFontExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.settings.LoadLiveDynamicLabelSetting;
import com.ss.android.ugc.aweme.profile.settings.ProfileSocialTagDisplayOptSettings;
import com.ss.android.ugc.aweme.profile.settings.ProfileTagColorConfigSettings;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissAnimationConfigSettings;
import com.ss.android.ugc.aweme.profile.tab.groupbuy.TabInfoApi;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.property.ToolsAlbumFirstFrameOptPreloadLayout;
import com.ss.android.ugc.aweme.qrcode.utils.QRLargeFontUtils;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.logic.campaign.RecommendCampaignCellRemoteSettings;
import com.ss.android.ugc.aweme.recuser.core.model.RecUserRepository;
import com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader;
import com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper;
import com.ss.android.ugc.aweme.recuserbiz.experiment.RecommendUserFollowUserButtonTextSettings;
import com.ss.android.ugc.aweme.relation.RelationDowngradeSettings;
import com.ss.android.ugc.aweme.relation.mate.MateDataProvider;
import com.ss.android.ugc.aweme.relation.mate.operate.OperateMateApi;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnUIConfigExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPadAutoColumnNumExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoBusinessDataPlayOptExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoChunkClearExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterAllDataExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterPatchExp;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.setting.ABFrescoCoverShrinkOpt;
import com.ss.android.ugc.aweme.setting.CameraPositionConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ImAlbumSupportLivePhotoExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.ab.NotSeeHimPostPanelConfig;
import com.ss.android.ugc.aweme.setting.ab.NotSeeHimPostPanelConfigSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordTabNameSettings;
import com.ss.android.ugc.aweme.social.familiarrecommend.exp.ProfileRecommendTipSettings;
import com.ss.android.ugc.aweme.social.relation.experiment.ProfileMateEntranceGuideConfigSettings;
import com.ss.android.ugc.aweme.social.relation.userinfo.remark.OtherProfileSyncContactNameConfigSetting;
import com.ss.android.ugc.aweme.social.relation.utils.SocialSceneListSettings;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.count.NoticeCountClearManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.fans.FansNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestPresenter;
import com.ss.android.ugc.aweme.socialrelation.settings.SocialRelationDataSettings;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EffectSlidingCategory;
import com.ss.android.ugc.aweme.story.shootvideo.IMShootConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateDotFrequencyExp;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarSettings;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarTextSettings;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.simcommon.bitrate.AdAutoBitrateSetConfigExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.pizza_api.PzDomainName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.SoftReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes33.dex */
public class AFLambdaS336S0000000_38 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(755);
    public final int $t;

    public static AFLambdaS336S0000000_38 get$arr$(int i) {
        AFLambdaS336S0000000_38 aFLambdaS336S0000000_38 = (AFLambdaS336S0000000_38) arr$.get(i);
        if (aFLambdaS336S0000000_38 != null) {
            return aFLambdaS336S0000000_38;
        }
        arr$.compareAndSet(i, null, new AFLambdaS336S0000000_38(i));
        return (AFLambdaS336S0000000_38) arr$.get(i);
    }

    public static final Object invoke$352(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return null;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new InterfaceC2209471BSs() { // from class: X.11AL
            public final void LIZ(String str, String str2, boolean z, boolean z2) {
                SoftReference<C11AN> softReference;
                C11AN c11an;
                if (!Intrinsics.areEqual(str, str2) && (softReference = SnackbarQueueManager.b) != null && (c11an = softReference.get()) != null && c11an.LIZIZ()) {
                    SnackbarQueueManager.a.LJ(null, true);
                }
                SnackbarQueueManager snackbarQueueManager = SnackbarQueueManager.a;
                SnackbarQueueManager.LJFF();
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Function() { // from class: X.10Dp
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                Integer numLJIIIZ;
                C19252810Dr it = (C19252810Dr) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.LJIIIZ() != null && ((numLJIIIZ = it.LJIIIZ()) == null || numLJIIIZ.intValue() != 0)) {
                    return Observable.error(C19252710Dq.LIZIZ(it));
                }
                return Observable.just(it);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$247(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19266510Iy.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "favourite";
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "folder_select";
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "folder_create";
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "item";
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "item";
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19507411Dp.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return QVsyncWorker.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return FamiliarListFetcher.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return RelationListFetcher.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return FriendListRepository.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return FriendListRepository.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return FriendListRepository.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return AddMateBannerScene.SIMPLE_MATE_LIST;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "obd_card";
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "unRegister";
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "下拉更多";
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "热门动画";
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$496(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19266510Iy.LJFF;
    }

    public static final Object invoke$498(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19266510Iy.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$564(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "publish_push";
    }

    public static /* bridge */ /* synthetic */ Object invoke$565(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "item";
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "up_card";
    }

    public static /* bridge */ /* synthetic */ Object invoke$584(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$591(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$592(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$593(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$602(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "publish_push";
    }

    public static /* bridge */ /* synthetic */ Object invoke$619(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$620(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$621(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$622(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$624(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$626(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$627(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$630(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$645(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$647(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return MateDataProvider.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$669(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "home_side_bar";
    }

    public static /* bridge */ /* synthetic */ Object invoke$670(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "pad_navigation";
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "big_card";
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$706(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$708(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$715(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$719(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$733(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$734(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return "big_card";
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS336S0000000_38(int i) {
        super(0);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19388110mS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("OtherProfileLoginGuideTask");
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return true;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("is_complete_single_cf_obd", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new ConcurrentHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.103D
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "NotesDataCenter";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                NotesDataCenter.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                NotesDataCenter.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                NotesDataCenter.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("collection_folder_status");
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19471010zp.LIZIZ.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return BehaviorSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C144W();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new ViewPager.OnPageChangeListener() { // from class: X.11AM
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C11AN c11an;
                SoftReference<C11AN> softReference = SnackbarQueueManager.b;
                if (softReference != null && (c11an = softReference.get()) != null && c11an.LIZIZ()) {
                    SnackbarQueueManager.a.LJ(null, true);
                }
                SnackbarQueueManager snackbarQueueManager = SnackbarQueueManager.a;
                SnackbarQueueManager.LJFF();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C10HM(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("fans_like_snackbar");
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesActionProxy.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesActionProxy.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesActionProxy.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C10G5();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new FeedLearningFetchModel();
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new NovelProfileCardEntryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C2RecommendFeedNewEntryExp.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C2RecommendFeedNewEntryExp.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SimpleDateFormat("M月d日");
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new QUIManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("com.ss.android.ugc.aweme.familiar");
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19299610Vr();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Gson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C1918840zvL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SimpleDateFormat("M月d日");
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new HashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SimpleDateFormat("M月d日");
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IMFlavorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return AnchorAdapterServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return LargeFontModeService.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GsonUtil.getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return AnchorAdapterServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return AnchorAdapterServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MateObdFeedAddMateCardVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C11BD();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C11B9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return PublishSubject.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C09B3();
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new ConcurrentHashMap(16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19244310Ak.LIZ(0, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GsonUtil.getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        PadGameSkyViewNew.Companion.getClass();
        return PadGameSkyViewNew.entranceName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C192432109z c192432109z = C192432109z.LIZJ;
        return C192432109z.LJII.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("PadSideBarLoginExperiment");
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_tab_revisit_guide_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playlet_tab_enter_info_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesActionProxy.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesActionProxy.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C1052850dOa(new InterfaceC1065270dic() { // from class: X.0hlY
            @Override // X.InterfaceC1065270dic
            public final Object preload(Object[] objArr) {
                String secUid;
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadPostList ");
                sb.append(aweme.getAuthorUid());
                StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
                    aweme.getAuthorUid();
                    if (TextUtils.isEmpty("")) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("from_preload", Boolean.TRUE);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_post_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ProfileServiceImpl", "com.ss.android.ugc.aweme.profile.ProfileServiceImpl$postLocalStoreType$2$1", "preload", "([Ljava/lang/Object;)Ljava/lang/Object;", "0");
                    }
                }
                CrashlyticsWrapper.log("profile_preload", "preload post");
                String authorUid = aweme.getAuthorUid();
                User author = aweme.getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                } else {
                    secUid = null;
                }
                return C2262451DaC.LIZ(new C2262601DaR(authorUid, secUid, 20));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C1052850dOa(new InterfaceC1065270dic() { // from class: X.0hlZ
            @Override // X.InterfaceC1065270dic
            public final Object preload(Object[] objArr) {
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme aweme = (Aweme) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadProfile ");
                sb.append(aweme.getAuthorUid());
                StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(aweme.getAuthorUid())) {
                    aweme.getAuthorUid();
                    if (TextUtils.isEmpty("")) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("from_preload", Boolean.TRUE);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_user_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ProfileServiceImpl", "com.ss.android.ugc.aweme.profile.ProfileServiceImpl$profileLocalStoreType$2$1", "preload", "([Ljava/lang/Object;)Ljava/lang/Object;", "0");
                    }
                }
                CrashlyticsWrapper.log("profile_preload", "preload user");
                return ProfileApi.LIZLLL(ProfileApi.LJFF(aweme.getSecAuthorUid(), aweme.getAuthorUid(), null, 0, -1, "ProfileServiceImpl_localStore", 0, null, null, false));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new BrowsingHistoryCardEntryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("keva_repo_profile_component");
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new FrequentlyVisitedCardEntryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MoreCardEntryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$510(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new WatchLaterCardEntryService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$511(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new UserPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$512(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new UserPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$513(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ThreadPoolHelper.getScheduledExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$515(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("collect_sub_tab_dot");
    }

    public static /* bridge */ /* synthetic */ Object invoke$536(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_collect_entrance_exp", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$560(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new MutableLiveData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$562(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new UserPandaFragment();
    }

    public static /* bridge */ /* synthetic */ Object invoke$567(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new Object() { // from class: X.10Tu
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$568(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19293810Tl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$569(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19294310Tq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$570(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19294110To();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateInsertFrequency familiarFeedMateInsertFrequency = FamiliarFeedMateInsertFrequency.LIZ;
        FamiliarFeedMateInsertFrequency.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$588(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Keva.getRepo("keva_repo_profile_component");
    }

    public static /* bridge */ /* synthetic */ Object invoke$590(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19394710nW.LIZ.LIZ();
        return C19385910m6.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$594(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new LinkedHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$596(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new LinkedHashSet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$600(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("REPO_POST_GUIDE_SHOW_INFO", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$601(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C19471010zp.LIZIZ.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$603(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19304610Xp(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$604(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19304610Xp(4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$605(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19304610Xp(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$606(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19304610Xp(3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$623(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new GridLayoutManager.SpanSizeLookup() { // from class: X.105p
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                return 1;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$637(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19471010zp.LIZIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$638(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C105K(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$650(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GsonUtil.getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$656(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new FamiliarToolsToolsServiceImpl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(FamiliarMateScene.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$666(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return MainActivityTabServiceImpl.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$668(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarStoryFlowService.INSTANCE.forceSyncFocusItem();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$685(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C10KS();
    }

    public static /* bridge */ /* synthetic */ Object invoke$697(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_private_tab_repo", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$698(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new IAccountUserService.IAccountUserChangeListener() { // from class: X.116W
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "NoticeCountClearManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                NoticeCountClearManager.LIZ = null;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$705(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new FansNoticePresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$711(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new FollowRequestPresenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$721(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new ConcurrentHashMap();
    }

    public static /* bridge */ /* synthetic */ Object invoke$723(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IMFlavorServiceImpl.LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$732(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return C1918840zvL.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$740(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new LruCache<String, String>() { // from class: X.0CoU
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$742(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19345910fe(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$743(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) throws Exception {
        throw new Exception("must set config");
    }

    public static /* bridge */ /* synthetic */ Object invoke$744(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(null, null, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$745(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19370010jX(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$746(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19372010jr(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$753(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$754(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateInsertFrequency familiarFeedMateInsertFrequency = FamiliarFeedMateInsertFrequency.LIZ;
        FamiliarFeedMateInsertFrequency.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateInsertFrequency familiarFeedMateInsertFrequency = FamiliarFeedMateInsertFrequency.LIZ;
        FamiliarFeedMateInsertFrequency.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateInsertFrequency familiarFeedMateInsertFrequency = FamiliarFeedMateInsertFrequency.LIZ;
        FamiliarFeedMateInsertFrequency.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("refresh_notice_after_approve", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("remind_follow_back_same_user_max_times", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SettingsManager.getInstance().getStringValue("other_profile_strengthen_msg_light_interaction_source", "friend_recommand");
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice());
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad());
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C2RecommendFeedNewEntryExp.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("close_friends_add_min_count", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("close_friends_add_reverse_list_to_last", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("skii_close_friend_obd_choose_mob_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("close_friends_refactor_dialog_observe_global_change", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_publish_mate_moment", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_circle_use_annotation", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C1381380lwT.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("contacts_alert_click_refuse_max_times", -1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("contacts_no_did_revert_uid", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C10EN.LJ(0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("co_create_sec_uid_fix", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("friend_count_migrate_to_uc_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("value_area_onpredraw_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SettingKey<Integer>() { // from class: X.0zze
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return GsonProvider.CC.get().getGson();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        HangoutColdStartPlaceholderAB.Config config = HangoutColdStartPlaceholderAB.LIZ;
        return Integer.valueOf(HangoutColdStartPlaceholderAB.LIZ.getCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ConcatAdapter.Config config = ConcatAdapter.Config.LIZIZ;
        return new ConcatAdapter(ConcatAdapter.Config.LIZIZ, new RecyclerView.Adapter[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C1381380lwT.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(RelationService.INSTANCE.getCurUserDoubleFollowCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(RelationService.INSTANCE.getRelationUtils().LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(RelationService.INSTANCE.abService().LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(C205160159n.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return CircleOptions.newBuilder().build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (IRecommendCollectionFolderService) C09H3.LIZ(IRecommendCollectionFolderService.class);
    }

    public static final Object invoke$251(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FavoritesApiWrapper.LIZIZ(0, 4).subscribe();
        return C10IC.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        StepQuickChooseCollectByLongPress.LJFF.LIZLLL.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        StepQuickChooseCollectByLongPress.LJFF.LIZLLL.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ThreadUtils.LIZJ(150L, new Runnable() { // from class: X.10GC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StepQuickChooseCollectByLongPress.LJFF.LIZLLL.LJ();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        StepQuickChooseCollectByLongPress.LJFF.LIZLLL.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("favorite_load_fix", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1918810zvI c1918810zvI = SicilyShootPositionSettings.LIZ;
        return ((C1918810zvI) SicilyShootPositionSettings.LIZIZ.getValue()).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (ProfileCollectSureExp.LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("familiar_other_page_can_show_rec_btn", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SettingsManager.getInstance().getStringValue("recommend_mate_video_positive_negative_text", "暂不添加");
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SettingsManager.getInstance().getStringValue("recommend_mate_video_positive_button_text", "加朋友");
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("relation_list_support_pull_to_refresh", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("self_follower_rec_user_exit_logic_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("double_follow_list_ui_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("homepage_mate_count_show_at_last", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("activity_popup_allow_hotlaunch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("im_conv_cell_smart_preload_threshold", 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ((C1919520zwR) AigcUgcFusionRefAlbumBottomTextConfig.LIZIZ.getValue()).LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_avatar_update_setting", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_user_copy_role_id_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_search_query_enter_chat_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("inner_push_qr_code_click_switch", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("visitor_light_interaction_icon_enable", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("screen_in_burn_v6_optimize_bottom_publish_icon_switch", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SettingsManager.getInstance().getStringValue("mate_apply_say_hello_text", "打招呼");
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationLog.i("Social_Friends_IMateApplyStateHandler", "default handler initialized");
        return new IMateApplyStateHandler() { // from class: X.1183
            public final int LIZIZ;
            public final C194928117z LIZJ;

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final int getStatus() {
                return this.LIZIZ;
            }

            {
                int value = MateApplyStatusEnum.MATE_APPLY_DEFAULT.getValue();
                this.LIZIZ = value;
                this.LIZJ = new C194928117z(IMateApplyStateHandlerKt.LIZ(value), false, 8388629, R.color.__res_0x7f060198, null, false, null);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZIZ(C194925117w c194925117w) {
                AnonymousClass1185.LIZ(this, c194925117w);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final void LIZJ(C194924117v c194924117v) {
                AnonymousClass1185.LIZIZ(this, c194924117v);
            }

            @Override // com.ss.android.ugc.aweme.mate.apply.statehandler.IMateApplyStateHandler
            public final C194928117z LIZ(C378970Emi mateApplyInfo) {
                Intrinsics.checkNotNullParameter(mateApplyInfo, "mateApplyInfo");
                return this.LIZJ;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mate_enable_musician", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("hide_homepage_friend_count", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("hide_homepage_friend_tab", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("mate_list_show_send_msg_and_more", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ((C1919070zvi) BgPlayCopyRightEntranceOpt.LIZIZ.getValue()).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_event_no_landing_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (C10AX.LIZ()) {
            return C192432109z.LJFF.LIZIZ;
        }
        return C192432109z.LJI.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = PadLongVideoTabExperiment.LIZ;
        boolean z2 = true;
        PadLongVideoTabExperiment.LIZ = true;
        if (PadLongVideoTabExperiment.LIZIZ == 0) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = PadLongVideoTabExperiment.LIZ;
        boolean z2 = true;
        PadLongVideoTabExperiment.LIZ = true;
        if (PadLongVideoTabExperiment.LIZIZ != 1) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = PadLongVideoTabExperiment.LIZ;
        boolean z2 = true;
        PadLongVideoTabExperiment.LIZ = true;
        if (PadLongVideoTabExperiment.LIZIZ != 2) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ((C1920340zxl) PlayletInnerRequestRetry.LIZIZ.getValue()).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ((C1920340zxl) PlayletInnerRequestRetry.LIZIZ.getValue()).LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("playlet_series_tab_request_count", 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        PoiFTaskFeedApi.LIZ.getClass();
        return C103G.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("should_report_when_panel_permission_diff", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SettingKey<String>() { // from class: X.0zzE
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(PandaViewUtils.LJIIL(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(PandaViewUtils.LJIIL(2.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(PandaViewUtils.LJIIL(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$514(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_dot_opt_exp", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$521(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("disable_familiar_recommend_list_auto_show", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$534(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_bubble_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$535(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("virtual_avatar_profile_extension_max_shown_count", 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        InsertRecUserCardIntoRecFeedManager.LJIIIIZZ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$541(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_user_home_show_weaken_fans", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$542(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_more_cancel_mates_if_needed", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$545(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_more_items_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$546(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_more_negative_confirm_new_panel", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$549(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_post_my_count_shown", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$550(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_post_sort_guide_max_count", 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$551(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_post_sort_guide_max_count_v2", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$552(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_preload_user_sync_error_fix_settings", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$554(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_relation_manage_more_btn_show", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$556(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_subtab_scrollview_exception", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$557(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_subtab_scrollview_scroll_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$558(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_video_cover_click_opt", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$566(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (IHtsAccountSwitchService) ServiceManager.get().getService(IHtsAccountSwitchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$575(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(JXBrandExposeServiceImpl.LJ().isEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$576(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enterprise_ip_label_icon_show", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$577(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_identity_tags_switch", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$579(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_land_to_param_add", 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$583(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("special_account_status_new_style", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$595(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IPadUIService.LIZ.getInstance().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$597(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IPadUIService.LIZ.getInstance().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$598(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IPadUIService.LIZ.getInstance().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$599(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IPadUIService.LIZ.getInstance().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$610(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(PandaViewUtils.LJIIL(4.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$611(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(IPadUIService.LIZ.getInstance().LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$612(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (IHtsAccountSwitchService) ServiceManager.get().getService(IHtsAccountSwitchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$613(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (IHtsAccountSwitchService) ServiceManager.get().getService(IHtsAccountSwitchService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    }

    public static /* bridge */ /* synthetic */ Object invoke$629(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("recommend_campaign_ignore_frequency", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$632(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SettingsManager.getInstance().getStringValue("mate_rec_card_title", "为你推荐");
    }

    public static /* bridge */ /* synthetic */ Object invoke$633(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("follow_card_mob_delete_version1", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$643(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("recommend_dialog_online_disable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$678(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_attach_sticker_component_immediate_for_social_text", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$680(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_tip_refresh_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$681(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("private_tip_request_leak_fix", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$683(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("profile_page_ability_init_adjust", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$686(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return IPadUIService.LIZ.getInstance().LJIIJJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$691(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1D09.LIZIZ.LIZ().LJIIIZ();
        return C10Y5.LIZ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$692(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1D09.LIZIZ.LIZ().LJIIIZ();
        return C10Y5.LIZ.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$703(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C19391710n2.LIZIZ.LJIIIIZZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$704(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C19391710n2.LIZIZ.LJIIIIZZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$714(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(RelationService.INSTANCE.abService().LJJIII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$729(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("story_tab_footer_force_show_add_mate", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$738(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public static /* bridge */ /* synthetic */ Object invoke$739(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("user_center_fix_profile_user_write", true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("relation_feed_share_local_sort_enable", false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FamiliarFollowBtnDowngradeSettings familiarFollowBtnDowngradeSettings = FamiliarFollowBtnDowngradeSettings.LIZ;
        return (C19388110mS) settingsManager.getValueSafely("follow_btn_downgrade_config", C19388110mS.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("leave_msg_avatar_max_char_count", 8));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (RemarkApi.Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RemarkApi.Api.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919700zwj c1919700zwj = VideoTranscodeNAPlayerGeckoMinVersion.LIZ;
        C1919700zwj c1919700zwj2 = (C1919700zwj) settingsManager.getValueSafely("video_transcode_na_player_gecko_min_version", C1919700zwj.class, c1919700zwj);
        if (c1919700zwj2 == null) {
            C1919700zwj c1919700zwj3 = VideoTranscodeNAPlayerGeckoMinVersion.LIZ;
            return c1919700zwj;
        }
        return c1919700zwj2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "c2_anim_duration_enter", 31744, 0.2f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "c2_anim_duration_exit", 31744, 0.2f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "c2_back_alpha_anim_duration", 31744, 0.2f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "c2_enter_animation", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "c2_enter_animation", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("imsdk_report_main_db_stack", 0.1f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1921650zzs c1921650zzs = C2PreviewHorizontalLayoutConfig.LIZ;
        C1921650zzs c1921650zzs2 = (C1921650zzs) aBManager.getValueSafely(true, "c2_preview_horizontal_layout_config", 31744, C1921650zzs.class, c1921650zzs);
        if (c1921650zzs2 != null) {
            return c1921650zzs2;
        }
        return c1921650zzs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1921660zzt c1921660zzt = C2PreviewVerticalLayoutConfig.LIZ;
        C1921660zzt c1921660zzt2 = (C1921660zzt) aBManager.getValueSafely(true, "c2_preview_vertical_layout_config", 31744, C1921660zzt.class, c1921660zzt);
        if (c1921660zzt2 != null) {
            return c1921660zzt2;
        }
        return c1921660zzt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C192189100q c192189100q = C2PreviewWindowLayoutConfig.LIZ;
        C192189100q c192189100q2 = (C192189100q) aBManager.getValueSafely(true, "c2_preview_window_layout_config", 31744, C192189100q.class, c192189100q);
        if (c192189100q2 != null) {
            return c192189100q2;
        }
        return c192189100q;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        NewEntryConfig newEntryConfig = C2RecommendFeedNewEntryExp.LIZ;
        NewEntryConfig newEntryConfig2 = (NewEntryConfig) aBManager.getValueSafely(true, "c2_recommend_feed_entry_style", 31744, NewEntryConfig.class, newEntryConfig);
        if (newEntryConfig2 != null) {
            return newEntryConfig2;
        }
        return newEntryConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (ICloseFriendsOperationApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ICloseFriendsOperationApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        GroupCheckUserInfoFallbackConfig groupCheckUserInfoFallbackConfig = (GroupCheckUserInfoFallbackConfig) SettingsManager.getInstance().getValueSafely("im_sdk_group_check_user_info_fallback", GroupCheckUserInfoFallbackConfig.class, SdkOptionsGroupCheckUserInfoFallback.DEFAULT);
        if (groupCheckUserInfoFallbackConfig == null) {
            return SdkOptionsGroupCheckUserInfoFallback.INSTANCE.getDEFAULT();
        }
        return groupCheckUserInfoFallbackConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("close_friends_add_show_search_min_count", 10));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "replace_friend_list_data", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = CloseFriendsRelationRefactorSettings.LIZ;
        C1149160ftv c1149160ftv = (C1149160ftv) settingsManager.getValueSafely("close_friends_relation_refactor_config", C1149160ftv.class, null);
        if (c1149160ftv == null) {
            return new C1149160ftv();
        }
        return c1149160ftv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "close_friends_feature_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "book_detail_play_control", 31744, 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "mall_gc_heap_limit", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919660zwf c1919660zwf = AdFeedGestureExp.LIZ;
        C1919660zwf c1919660zwf2 = (C1919660zwf) aBManager.getValueSafely(true, "ad_feed_lt17_gesture", 31744, C1919660zwf.class, c1919660zwf);
        if (c1919660zwf2 == null) {
            C1919660zwf c1919660zwf3 = AdFeedGestureExp.LIZ;
            return c1919660zwf;
        }
        return c1919660zwf2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_page_enter_chat_opt_ab", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919530zwS c1919530zwS = FeedConvertOrderCenterSettings.LIZ;
        C1919530zwS c1919530zwS2 = (C1919530zwS) aBManager.getValueSafely(true, "convert_order_center_settings", 31744, C1919530zwS.class, c1919530zwS);
        if (c1919530zwS2 == null) {
            C1919530zwS c1919530zwS3 = FeedConvertOrderCenterSettings.LIZ;
            return c1919530zwS;
        }
        return c1919530zwS2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "use_user_label_parser", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8("加朋友", R.color.__res_0x7f0602da, true, Integer.valueOf(R.drawable.__res_0x7f08212f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8("发私信", R.color.TextPrimary, true, Integer.valueOf(R.drawable.__res_0x7f0844e7)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8("通过", R.color.__res_0x7f0602da, true, Integer.valueOf(R.drawable.__res_0x7f08212f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(true), new C19317910b8(null, R.color.__res_0x7f0602da, false, 0 == true ? 1 : 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8(8388629, "已申请", R.color.__res_0x7f060198, true, false, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8(null, R.color.__res_0x7f0602da, false, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19318010b9(new C1919840zwx(false), new C19317910b8(null, R.color.__res_0x7f0602da, false, 0 == true ? 1 : 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        Lazy lazy = ContactPermissionDenyTextExp.LIZ;
        return (C19356610hN) aBManager.getValueSafely(true, "contact_permission_deny_dialog_text", 31744, C19356610hN.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_contact_permission_card_debug_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(EzPermission.isGranted(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.READ_CONTACTS"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AnonymousClass1025 anonymousClass1025 = FansNoticeSyncContactNameConfigSetting.LIZ;
        AnonymousClass1025 anonymousClass10252 = (AnonymousClass1025) settingsManager.getValueSafely("fans_notice_sync_contact_name_config", AnonymousClass1025.class, anonymousClass1025);
        if (anonymousClass10252 != null) {
            return anonymousClass10252;
        }
        return anonymousClass1025;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_unfollow_actionbtn_anim", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "comment_content_more_link_ui_optimize", 31744, 0);
        Lazy lazy = CommentLinkStyleExperiment.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(Keva.getRepo("ab_repo_cold_boot").getLong("splash_brand_downgrade_delay_time", 0L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (((Number) C2PreloadC2FakeRefreshTimeExp.LIZIZ.getValue()).floatValue() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "preload_c2_fake_refresh_time", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_aweme_room_json_cache", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "long_video_high_light_ids_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "remove_familiar_mark_friend", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "ad_bottom_mask_alpha_v1", 31744, 0.68f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "DeviceReporExperiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (((Number) SplashAdBlockBrandExperiment.LIZ.getValue()).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "fans_like_enable_favorite", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "feed_page_request_opt_only_on_create", 31744, 0);
        Lazy lazy = FeedPageRequestOptOnlyOnCreate.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "handle_preload_post_data_opt", 31744, 0);
        Lazy lazy = HandlePreloadPostDataOpt.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "homepage_bubble_adapt_large_font", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, " individual_col_fragment_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("follow_red_point_insert_invalid_time", -1L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        MiniGameFeedsAnchorExpConfig miniGameFeedsAnchorExpConfig = MiniGameFeedsAnchorAB.LIZ;
        MiniGameFeedsAnchorExpConfig miniGameFeedsAnchorExpConfig2 = (MiniGameFeedsAnchorExpConfig) aBManager.getValueSafely(true, "mgl_anchor_double_line_config", 31744, MiniGameFeedsAnchorExpConfig.class, miniGameFeedsAnchorExpConfig);
        if (miniGameFeedsAnchorExpConfig2 != null) {
            return miniGameFeedsAnchorExpConfig2;
        }
        return miniGameFeedsAnchorExpConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1920050zxI c1920050zxI = PoiPythiaPerfMarkExperiment.LIZJ;
        C1920050zxI c1920050zxI2 = (C1920050zxI) aBManager.getValueSafely(true, "poi_pythia_perf_mark_config", 31744, C1920050zxI.class, c1920050zxI);
        if (c1920050zxI2 != null) {
            return c1920050zxI2;
        }
        return c1920050zxI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (Map) ABManager.getInstance().getValueSafely(true, "interest_feed_back_text_show_config", 31744, Map.class, InterestFeedBackRecallTextShowAB.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "post_load_more_cover_preload_count", 31744, 100));
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "post_load_more_cover_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "post_refresh_cover_preload_count", 31744, 6));
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "post_refresh_cover_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_add_mate_time_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_avatar_load_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_game_tab_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_collect_large_font_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_contribute_guide_back_to_post", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_favorite_rv_crash", 31744, 0) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_fix_firefox_in_out_sync", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_header_cover_load_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_header_space_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_large_font_refine_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_list_swipe_back_anim_exp", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_main_self_request_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_post_holder_xml_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_single_user_page_request_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_slide_scene_request_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_cell_longpress_optimized", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_tab_number_ui_optimize", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_user_fragment_add_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "rt_view_pager_slide_duration_x", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "single_page_request_opt_only_on_create", 31744, 0);
        Lazy lazy = SinglePageRequestOptOnlyOnCreate.LIZ;
        if (intValue == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        XiaoyiOftenWatchDonationConfig.OftenWatchConfig oftenWatchConfig = (XiaoyiOftenWatchDonationConfig.OftenWatchConfig) ABManager.getInstance().getValueSafely(true, "xiaoyi_donation_often_watch_config", 31744, XiaoyiOftenWatchDonationConfig.OftenWatchConfig.class, XiaoyiOftenWatchDonationConfig.LIZ);
        if (oftenWatchConfig == null) {
            return new XiaoyiOftenWatchDonationConfig.OftenWatchConfig(21600000L, false, false);
        }
        return oftenWatchConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(SettingsManager.getInstance().getLongValue("familiar_shake_guard_still_launch_distance", 60L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("waterfall_avatar_live_anim", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = UnFollowFamiliarVideoMonitorSettings.LIZ;
        return (C19423710sC) settingsManager.getValueSafely("unfollow_familiar_video_monitor", C19423710sC.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "long_video_profile_collection_tab", 31744, false);
        Lazy lazy = LongVideoCollectTabAB.LIZ;
        if (!booleanValue) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$255(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C10GD c10gd = C10GD.LJFF;
        FavoritesExternalKt.LIZ(c10gd, get$arr$(253), null, null, get$arr$(254));
        return c10gd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("comment_panel_video_shrink_filter", 0.2f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FeedColouringOptConfig feedColouringOptConfig = (FeedColouringOptConfig) ABManager.getInstance().getValueSafely(true, "feed_colouring_opt_ab", 31744, FeedColouringOptConfig.class, FeedColouringOptExperiment.LIZ);
        if (feedColouringOptConfig == null) {
            return new FeedColouringOptConfig(false, null, null, null, false);
        }
        return feedColouringOptConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (FeedColouringOptExperiment.LIZ().getOptEnable() && FeedColouringOptExperiment.LIZ().getUseFrameUrl()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "feed_interaction_adjust_btn_and_bar_priority_strategy", 31744, 0) == 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_interaction_adjust_btn_and_bar_priority_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "follow_feed_empty_rec_user_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "music_component_stop_by_volume_percent_exp", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919470zwM c1919470zwM = PersonalRecommendBottomBarConfig.LIZIZ;
        C1919470zwM c1919470zwM2 = (C1919470zwM) aBManager.getValueSafely(true, "personal_recommend_back_new_config", 31744, C1919470zwM.class, c1919470zwM);
        if (c1919470zwM2 == null) {
            PersonalRecommendBottomBarConfig.LIZ.getClass();
            return c1919470zwM;
        }
        return c1919470zwM2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_collect_sure_exp", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("familiar_item_not_follow_button_disable_hours", 24));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "unfollow_familiar_large_font", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "live_feed_bottom_extend_priority_android", 31744, 99795));
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Object value = ProfilePreloadHelper.LJIILL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IProfileService) value).getProfilePreloadManager().LIZ();
        return C19385910m6.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1918760zvD c1918760zvD = AWENewFeedVideoMask.LIZ;
        C1918760zvD c1918760zvD2 = (C1918760zvD) aBManager.getValueSafely(true, "AWENewFeedVideoMask", 31744, C1918760zvD.class, c1918760zvD);
        if (c1918760zvD2 == null) {
            C1918760zvD c1918760zvD3 = AWENewFeedVideoMask.LIZ;
            return c1918760zvD;
        }
        return c1918760zvD2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_video_interaction_optimize", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int i;
        if (((Number) FollowActionBtnPriorityExperiment.LIZIZ.getValue()).intValue() == 3) {
            i = 82000;
        } else {
            i = 9700;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int i;
        if (((Number) FollowActionBtnPriorityExperiment.LIZIZ.getValue()).intValue() == 3) {
            i = 81000;
        } else {
            i = 9600;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C19459210xv) SettingsManager.getInstance().getValueSafely("active_fans_page_config", C19459210xv.class, ActiveFansPageConfigExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "follower_list_replace_remove_with_more", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "following_list_filters_expr", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "following_live_draw_list_experiment", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "special_follow_fix_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        Lazy lazy = ScrollBgTaskDelayTimeAB.LIZ;
        return Integer.valueOf(repo.getInt("KEY_SCROLL_BG_TASK_DELAY_TIME", 600));
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "special_follow_live_dot_enable", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        QueryFriendListApi.LIZ.getClass();
        QueryFriendListApi value = QueryFriendListApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        QueryFriendListApi.LIZ.getClass();
        QueryFriendListApi value = QueryFriendListApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "slide_settle_time", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (QueryFriendListApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(QueryFriendListApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        QueryFriendListApi.LIZ.getClass();
        QueryFriendListApi value = QueryFriendListApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Integer numValueOf = Integer.valueOf(FamiliarTabService.INSTANCE.getRecommendDotHelper().LIZJ());
        numValueOf.intValue();
        return numValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "mutual_list";
        builder.LJJ = 55;
        builder.LJIIJ = 244;
        return builder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LJIIIZ = "";
        c19326610cX.LJIIJ = "mutual_list";
        c19326610cX.LIZ = 20;
        c19326610cX.LIZJ = null;
        c19326610cX.LIZIZ = 55;
        return c19326610cX.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (LargeFontUtils.LIZ() > FontMode.StandardFont100.getFontScale()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        GeneralPostLoadingConfig generalPostLoadingConfig = ToolsGeneralPostLoadingConfig.LIZ;
        GeneralPostLoadingConfig generalPostLoadingConfig2 = (GeneralPostLoadingConfig) aBManager.getValueSafely(true, "tools_general_post_loading_config", 31744, GeneralPostLoadingConfig.class, generalPostLoadingConfig);
        if (generalPostLoadingConfig2 == null) {
            GeneralPostLoadingConfig generalPostLoadingConfig3 = ToolsGeneralPostLoadingConfig.LIZ;
            return generalPostLoadingConfig;
        }
        return generalPostLoadingConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(((GeneralPostLoadingConfig) ToolsGeneralPostLoadingConfig.LIZIZ.getValue()).getEveryImageDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(((GeneralPostLoadingConfig) ToolsGeneralPostLoadingConfig.LIZIZ.getValue()).getEveryVideoDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(((GeneralPostLoadingConfig) ToolsGeneralPostLoadingConfig.LIZIZ.getValue()).getLoadingProgressDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(((GeneralPostLoadingConfig) ToolsGeneralPostLoadingConfig.LIZIZ.getValue()).getSuccessProgressDuration());
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "ad_component_font_scale", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "hp_top_tab_visibility_threshold", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919420zwH c1919420zwH = SearchHubbleDoubleListElementConfig.LIZ;
        C1919420zwH c1919420zwH2 = (C1919420zwH) aBManager.getValueSafely(true, "search_hubble_double_list_element_config", 31744, C1919420zwH.class, c1919420zwH);
        if (c1919420zwH2 != null) {
            return c1919420zwH2;
        }
        return c1919420zwH;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        IMWaterMarkConfig iMWaterMarkConfig = ABIMWaterMarkExp.LIZ;
        IMWaterMarkConfig iMWaterMarkConfig2 = (IMWaterMarkConfig) aBManager.getValueSafely(true, "im_water_mark_exp", 31744, IMWaterMarkConfig.class, iMWaterMarkConfig);
        if (iMWaterMarkConfig2 != null) {
            return iMWaterMarkConfig2;
        }
        return iMWaterMarkConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((IMWaterMarkConfig) ABIMWaterMarkExp.LIZIZ.getValue()).getEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (LightFeedbackApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(LightFeedbackApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((IMWaterMarkConfig) ABIMWaterMarkExp.LIZIZ.getValue()).getEnableAll());
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919370zwC c1919370zwC = ABOptLongClickSpecialString.LIZ;
        C1919370zwC c1919370zwC2 = (C1919370zwC) aBManager.getValueSafely(true, "im_opt_special_string_long_click", 31744, C1919370zwC.class, c1919370zwC);
        if (c1919370zwC2 == null) {
            C1919370zwC c1919370zwC3 = ABOptLongClickSpecialString.LIZ;
            return c1919370zwC;
        }
        return c1919370zwC2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_contact_db_sql_cost_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919080zvj c1919080zvj = SmartAssistantGuideSettings.LIZ;
        C1919080zvj c1919080zvj2 = (C1919080zvj) settingsManager.getValueSafely("im_smart_assistant_introduction_panel", C1919080zvj.class, c1919080zvj);
        if (c1919080zvj2 != null) {
            return c1919080zvj2;
        }
        return c1919080zvj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((C1919520zwR) AigcUgcFusionRefAlbumBottomTextConfig.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, C1854570yFg> map = IncentiveMsgCardSetting.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_singlechat_incentive_msg_card_config", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "im_file_disk_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (String[]) SettingsManager.getInstance().getValueSafely("im_schema_optimize_black_list_setting", String[].class, IMSchemaOptimizeBlackListSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (String[]) SettingsManager.getInstance().getValueSafely("im_group_types_force_use_local_conversation_feature_config", String[].class, ImGroupConfigBlackListSetting.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919540zwT) ImMsgVibrateSetting.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919540zwT c1919540zwT = ImMsgVibrateSetting.LIZ;
        C1919540zwT c1919540zwT2 = (C1919540zwT) settingsManager.getValueSafely("im_vibrate_inapp", C1919540zwT.class, c1919540zwT);
        if (c1919540zwT2 == null) {
            C1919540zwT c1919540zwT3 = ImMsgVibrateSetting.LIZ;
            return c1919540zwT;
        }
        return c1919540zwT2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919540zwT) ImMsgVibrateSetting.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919540zwT) ImMsgVibrateSetting.LIZIZ.getValue()).LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919430zwI c1919430zwI = EnableImGuideSettings.LIZ;
        C1919430zwI c1919430zwI2 = (C1919430zwI) settingsManager.getValueSafely("im_enable_guide_config", C1919430zwI.class, c1919430zwI);
        if (c1919430zwI2 != null) {
            return c1919430zwI2;
        }
        return c1919430zwI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919430zwI) EnableImGuideSettings.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919430zwI) EnableImGuideSettings.LIZIZ.getValue()).LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Long.valueOf(SettingsManager.getInstance().getLongValue("im_sky_eye_min_dialog_time_settings", 60000L));
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C20637715iW c20637715iW = (C20637715iW) ABManager.getInstance().getValueSafely(true, "im_global_plane_expr", 31744, C20637715iW.class, ABImGlobalPlaneExp.LIZ);
        if (c20637715iW == null) {
            return new C20637715iW();
        }
        return c20637715iW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, Map<String, String>> map = IMMayaGuideRewardPopupSettings.LIZIZ;
        Map map2 = (Map) settingsManager.getValueSafely("im_maya_guide_reward_popup", Map.class, map);
        if (map2 == null) {
            IMMayaGuideRewardPopupSettings.LIZ.getClass();
            return map;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919500zwP c1919500zwP = IMStreakScreenShotUploadRetrySettings.LIZ;
        C1919500zwP c1919500zwP2 = (C1919500zwP) settingsManager.getValueSafely("im_streak_pet_screen_shot_upload_retry", C1919500zwP.class, c1919500zwP);
        if (c1919500zwP2 != null) {
            return c1919500zwP2;
        }
        return c1919500zwP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919510zwQ c1919510zwQ = IMStreakWidgetRetrySettings.LIZ;
        C1919510zwQ c1919510zwQ2 = (C1919510zwQ) settingsManager.getValueSafely("im_streak_pet_widget_upload_retry", C1919510zwQ.class, c1919510zwQ);
        if (c1919510zwQ2 != null) {
            return c1919510zwQ2;
        }
        return c1919510zwQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "familiar_recommend_label_large_font_adaptation_v3", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_revisit_waterfall", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "screen_utils_init_info_experiment", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (MLVideoMidAdsRequestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(MLVideoMidAdsRequestApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C1918680zv5) ABManager.getInstance().getValueSafely(true, "anti_burn_timeout_gray_config", 31744, C1918680zv5.class, AntiBurnTimeoutGrayExp.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_screen_in_burn_strategy_v6", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_screen_in_burn_strategy_v6_simulate_color_change", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = false;
        if (ConfigCenter.getInstance().getBooleanValue("friend_rebrand_enable", false, false)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_enable_mate_applied_state", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19389310me c19389310me = MateObdFeedCardSettings.LIZ;
        C19389310me c19389310me2 = (C19389310me) settingsManager.getValueSafely("familiar_feed_obd_card_settings", C19389310me.class, c19389310me);
        if (c19389310me2 != null) {
            return c19389310me2;
        }
        return c19389310me;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = AddMateBannerSettings.LIZ;
        return (C11BD) settingsManager.getValueSafely("add_mate_banner_config", C11BD.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((C1919070zvi) BgPlayCopyRightEntranceOpt.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = StoryUnMatePermissionBannerConfigSettings.LIZ;
        return (C11B9) settingsManager.getValueSafely("not_mate_can_see_banner_config", C11B9.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(C19362310iI.LIZIZ.LJIJ().LIZIZ(AddMateBannerScene.SIMPLE_MATE_LIST));
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(null, CollectionsKt__CollectionsJVMKt.listOf(new C1856900yJR(UserActiveFetchScene.FOLLOWING_LIST_PULL.getValue())), 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C118I c118i = MateObdConfigSettings.LIZ;
        C118I c118i2 = (C118I) settingsManager.getValueSafely("mate_onboarding_config", C118I.class, c118i);
        if (c118i2 == null) {
            C118I c118i3 = MateObdConfigSettings.LIZ;
            return c118i;
        }
        return c118i2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19379610l5 c19379610l5 = StoryTabMateFooterSettings.LIZ;
        C19379610l5 c19379610l52 = (C19379610l5) settingsManager.getValueSafely("story_tab_mate_footer_config", C19379610l5.class, null);
        if (c19379610l52 == null) {
            return StoryTabMateFooterSettings.LIZ;
        }
        return c19379610l52;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919330zw8 c1919330zw8 = CompilationCreationTipExperiment.LIZ;
        C1919330zw8 c1919330zw82 = (C1919330zw8) aBManager.getValueSafely(true, "mix_creation_tip_v2", 31744, C1919330zw8.class, c1919330zw8);
        if (c1919330zw82 != null) {
            return c1919330zw82;
        }
        return c1919330zw8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919070zvi c1919070zvi = BgPlayCopyRightEntranceOpt.LIZ;
        C1919070zvi c1919070zvi2 = (C1919070zvi) aBManager.getValueSafely(true, "feed_bg_play_copy_right_entrance_view_opt", 31744, C1919070zvi.class, c1919070zvi);
        if (c1919070zvi2 == null) {
            C1919070zvi c1919070zvi3 = BgPlayCopyRightEntranceOpt.LIZ;
            return c1919070zvi;
        }
        return c1919070zvi2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "jx_feed_pull_refresh_drag_rate", 31744, 0.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919480zwN c1919480zwN = C2EnterVideoAnimOptimizeExp.LIZ;
        C1919480zwN c1919480zwN2 = (C1919480zwN) aBManager.getValueSafely(true, "c2_enter_video_animate_performance_opt", 31744, C1919480zwN.class, c1919480zwN);
        if (c1919480zwN2 == null) {
            C1919480zwN c1919480zwN3 = C2EnterVideoAnimOptimizeExp.LIZ;
            return c1919480zwN;
        }
        return c1919480zwN2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fix_pad_profile_page_listener_experiment", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pad_theater_lvideo_use_theater_container", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C1920310zxi) ABManager.getInstance().getValueSafely(true, "pad_media_region_adaption", 31744, C1920310zxi.class, PadFeedAllScreenExperiment.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C1920310zxi) ABManager.getInstance().getValueSafely(true, "pad_media_region_adaption_ocr", 31744, C1920310zxi.class, PadFeedAllScreenExperimentV3.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String stringValue = SettingsManager.getInstance().getStringValue("pad_cinema_vs_play_schedule_schema", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$470(kotlin.jvm.internal.AFLambdaS336S0000000_38 r3) {
        /*
            boolean r0 = X.C0IIG.LIZ()
            if (r0 == 0) goto L1a
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 1
            java.lang.String r1 = "pad_adapt_panel_grid"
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
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$470(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_home_page_service_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_long_video_jx", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_long_video_service_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_slide_bar_login_multi_apps", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "iap_in_others_homepage_smart_preload_config", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (RPApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RPApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (RPApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://minigame.zijieapi.com").create(RPApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        DuxWindowAdaptManager.INSTANCE.getClass();
        return StateFlowKt.MutableStateFlow(new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((C1920340zxl) PlayletInnerRequestRetry.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1920340zxl c1920340zxl = (C1920340zxl) ABManager.getInstance().getValueSafely(true, "playlet_inner_request_fail_retry_config", 31744, C1920340zxl.class, PlayletInnerRequestRetry.LIZ);
        if (c1920340zxl == null) {
            return new C1920340zxl();
        }
        return c1920340zxl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_video_collect_to_series", 31744, 0) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "video_channel_prefetch", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (PoiCommonInterfaceExperiment.AbParams) ABManager.getInstance().getValueSafely(true, "poi_use_location_permission_common_interface", 31744, PoiCommonInterfaceExperiment.AbParams.class, PoiCommonInterfaceExperiment.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map = AwemeVisibilityProtectionSettings.LIZ;
        Map map2 = (Map) settingsManager.getValueSafely("privacy_visibility_downgrade", Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr = RecommendCardDeduplicateCardSettings.LIZ;
        String[] strArr2 = (String[]) settingsManager.getValueSafely("support_cross_page_dedup_social_cards", String[].class, strArr);
        if (strArr2 != null) {
            return strArr2;
        }
        return strArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (ProfileTipApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ProfileTipApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$517(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C01MN) SettingsManager.getInstance().getValueSafely("card_entry_ability_control_white_list", C01MN.class, CardEntryAbilityControlWhiteList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$518(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "card_entry_manager_leak_fix", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        FamiliarFeedInsertRecommendUserCardManager.LJFF.getClass();
        builder.LIZIZ(FamiliarFeedInsertRecommendUserCardManager.LJII);
        builder.LJJ = 33;
        return builder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$520(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1921080zyx c1921080zyx = (C1921080zyx) SettingsManager.getInstance().getValueSafely("default_avatar_set_opt_settings", C1921080zyx.class, DefaultAvatarSetOptSettings.LIZ);
        if (c1921080zyx == null) {
            return new C1921080zyx();
        }
        return c1921080zyx;
    }

    public static /* bridge */ /* synthetic */ Object invoke$522(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "official_profile_program_tab_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$523(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "star_profile_program_tab_large_font_mode_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$524(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "follow_count_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$525(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "follower_count_fix", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$526(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "pad_profile_multi_scene_opt", 31744, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$527(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "panda_exception_protect", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$528(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "panda_monitor_max_record_experiment", 31744, 1000));
    }

    public static /* bridge */ /* synthetic */ Object invoke$529(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "panda_performance_experiment", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$530(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "panda_performance_monitor_experiment_v2", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$531(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "AWEPostTabPublishBannerOpt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$532(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_alter_like_batch_delete_confirm", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$533(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_avatar_height_opt", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$537(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_empty_status_ui_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$538(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_function_area_refactor", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$539(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_function_area_refactor_fix_animation", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$540(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_function_area_refactor_fix_app_track", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$543(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (C1918800zvH) SettingsManager.getInstance().getValueSafely("profile_more_close_friend_text", C1918800zvH.class, ProfileMoreCloseFriendText.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$544(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (ArrayList) SettingsManager.getInstance().getValueSafely("profile_more_items_forbid_list", ArrayList.class, ProfileMoreItemsForbidList.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$547(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_network_error_ui_opt", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$548(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_page_simplify_signature_fold", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$553(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("profile_quick_to_top_threshold", 1500));
    }

    public static /* bridge */ /* synthetic */ Object invoke$555(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_resize_mate_and_follow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$559(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("enable_font_scale", 1);
        Lazy lazy = VSLargeFontExp.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        InsertRecUserCardIntoRecFeedManager.LJFF.getClass();
        builder.LIZIZ(InsertRecUserCardIntoRecFeedManager.LJII);
        builder.LJJ = 16;
        return builder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$561(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        BrandService brandService = BrandService.INSTANCE;
        String stringValue = SettingsManager.getInstance().getStringValue("moment_tab_offline_hint", "{social_brand}作品已迁移至私密中");
        brandService.getClass();
        return brandService.getString(stringValue, BrandService.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$571(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "panda_monitor_clear_data_exp", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$572(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "panda_monitor_init_view_exp", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$573(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "panda_monitor_load_full_user_exp", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$574(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "panda_monitor_load_simple_user_exp", 31744, -1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$578(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        boolean booleanValue = true;
        if (aBManager != null) {
            booleanValue = aBManager.getBooleanValue(true, "load_live_dynamic_label_setting", 31744, true);
        } else {
            Lazy lazy = LoadLiveDynamicLabelSetting.LIZ;
        }
        return Boolean.valueOf(booleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$580(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("profile_social_tag_display_opt", 1);
        Lazy lazy = ProfileSocialTagDisplayOptSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$581(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = SettingsManager.getInstance().getIntValue("profile_tag_color_config_switch", 1);
        Lazy lazy = ProfileTagColorConfigSettings.LIZ;
        if (intValue != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$582(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_select_tab_on_screen_changed", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$586(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            return Keva.getRepo("repo_mix_tip_v2");
        }
        return Keva.getRepo("repo_mix_tip");
    }

    public static /* bridge */ /* synthetic */ Object invoke$587(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (TabInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(TabInfoApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$589(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_fav_tab_data_preload", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "homepage_familiar";
        builder.LJJ = 48;
        return builder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean zBooleanValue;
        Boolean boolLJIIJJI = C1921370zzQ.LIZ.getValue().LJIIJJI();
        if (boolLJIIJJI != null) {
            zBooleanValue = boolLJIIJJI.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$607(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (((Boolean) PandaPerformanceMonitorExperimentV2.LIZ.getValue()).booleanValue()) {
            return new C192232102h();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$608(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_slide_user_view_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$609(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_user_activity_view_preload", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateCardProvider familiarFeedMateCardProvider = FamiliarFeedMateCardProvider.LIZ;
        RecUserRepository recUserRepository = new RecUserRepository((C104P) FamiliarFeedMateCardProvider.LJIIIIZZ.getValue(), (RelationItemViewMobParams) FamiliarFeedMateCardProvider.LJII.getValue());
        recUserRepository.LJIIIIZZ = new C102W() { // from class: X.10e4
            @Override // X.C102W
            public final void LIZIZ(Throwable throwable, boolean z) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                RelationLog.i("FamiliarFeedMateCardProvider", "cardUserRepo onRecUserRequestFailure");
                FamiliarFeedMateCardProvider.LJI = false;
            }

            @Override // X.C102W
            public final void LIZ(boolean z, List list, boolean z2) {
                Intrinsics.checkNotNullParameter(list, "list");
                RelationLog.i("FamiliarFeedMateCardProvider", "cardUserRepo onRecUserRequestSuccess");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof RecUserUser) {
                        arrayList.add(obj);
                    }
                }
                ((ArrayList) FamiliarFeedMateCardProvider.LIZJ).addAll(arrayList);
                FamiliarFeedMateCardProvider familiarFeedMateCardProvider2 = FamiliarFeedMateCardProvider.LIZ;
                if (!(!z)) {
                    if (C014X.LIZ()) {
                        Lego.Transaction transaction = Lego.INSTANCE.transaction();
                        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider$preloadPalletBgColorIfNeeded$1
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
                            public final /* synthetic */ int targetProcess() {
                                return LegoComponent.CC.$default$targetProcess(this);
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                            public final /* synthetic */ TriggerType triggerType() {
                                return TriggerType.TASK_BOOT_FINISH;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask
                            public final WorkType type() {
                                return WorkType.BOOT_FINISH;
                            }

                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                            public final void run(Context context) {
                                FamiliarFeedMateCardProvider familiarFeedMateCardProvider3 = FamiliarFeedMateCardProvider.LIZ;
                                FamiliarFeedMateCardProvider.LJI(5);
                            }
                        });
                        transaction.commit();
                    } else {
                        FamiliarFeedMateCardProvider.LJI(5);
                    }
                }
                if (z && (!r2.isEmpty())) {
                    EventBusWrapper.post(new C19336210e5());
                }
            }
        };
        return recUserRepository;
    }

    public static /* bridge */ /* synthetic */ Object invoke$614(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "create_image_album_note_edit_use_template", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$615(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C1919490zwO c1919490zwO = ToolsAlbumFirstFrameOptPreloadLayout.LIZ;
        C1919490zwO c1919490zwO2 = (C1919490zwO) aBManager.getValueSafely(true, "tools_album_first_frame_opt_preload_layout", 31744, C1919490zwO.class, c1919490zwO);
        if (c1919490zwO2 != null) {
            return c1919490zwO2;
        }
        return c1919490zwO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$616(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((C1919490zwO) ToolsAlbumFirstFrameOptPreloadLayout.LIZLLL.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$617(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919490zwO) ToolsAlbumFirstFrameOptPreloadLayout.LIZLLL.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$618(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        if (QRLargeFontUtils.LIZIZ() > FontMode.StandardFont100.getFontScale()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$625(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(C19373710k8.LIZ, CollectionsKt__CollectionsJVMKt.listOf(new C1856920yJT(0)), 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$628(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = RecommendCampaignCellRemoteSettings.LIZ;
        return (C780840UdL) settingsManager.getValueSafely("recommend_campaign_cell_settings", C780840UdL.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "homepage_familiar";
        builder.LJJ = 53;
        return builder.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$631(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "rec_register_cell_downgrade", 31744, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$634(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = RecommendUserFollowUserButtonTextSettings.LIZ;
        return (FollowUserButtonTextCombinedConfig) settingsManager.getValueSafely("recommend_user_follow_user_button_text", FollowUserButtonTextCombinedConfig.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$639(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "rec_popup_tap_blank_exit", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$640(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rec_popup_exit_days", 31744, 30));
    }

    public static /* bridge */ /* synthetic */ Object invoke$641(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rec_popup_exit_skip_count", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$642(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "rec_popup_exit_skip_seconds", 31744, 4));
    }

    public static /* bridge */ /* synthetic */ Object invoke$644(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("recommend_dialog_recommend_type", 18));
    }

    public static /* bridge */ /* synthetic */ Object invoke$646(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = RelationDowngradeSettings.LIZ;
        return (C19333510de) settingsManager.getValueSafely("relation_downgrade_collection", C19333510de.class, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$648(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        RelationLog.i("MateOperator", "batch add mate success");
        RelationLog.i("Social_Relation_MateOperator", "addMates: batch add mate success in cache");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$649(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (OperateMateApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(OperateMateApi.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
        RecUserRepository recUserRepository = new RecUserRepository((C104P) FamiliarFeedMateListProvider.LJIIIIZZ.getValue(), (RelationItemViewMobParams) FamiliarFeedMateListProvider.LJII.getValue());
        recUserRepository.LJIIIIZZ = new C102W() { // from class: X.10e6
            @Override // X.C102W
            public final void LIZIZ(Throwable throwable, boolean z) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                RelationLog.i("FamiliarFeedMateListProvider", "listUserRepo onRecUserRequestFailure");
                FamiliarFeedMateListProvider.LJFF = false;
                FamiliarFeedMateListProvider.LJI.complete(Unit.INSTANCE);
            }

            @Override // X.C102W
            public final void LIZ(boolean z, List list, boolean z2) {
                Intrinsics.checkNotNullParameter(list, "list");
                RelationLog.i("FamiliarFeedMateListProvider", "listUserRepo onRecUserRequestSuccess");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof RecUserUser) {
                        arrayList.add(obj);
                    }
                }
                ((ArrayList) FamiliarFeedMateListProvider.LIZJ).addAll(arrayList);
                FamiliarFeedMateListProvider.LJI.complete(Unit.INSTANCE);
                if (z && (!r2.isEmpty())) {
                    EventBusWrapper.post(new C19336210e5());
                }
            }
        };
        return recUserRepository;
    }

    public static /* bridge */ /* synthetic */ Object invoke$651(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C10DD c10dd = SearchAutoMultiColumnUIConfigExp.LIZ;
        C10DD c10dd2 = (C10DD) aBManager.getValueSafely(true, "search_pad_mutilple_style_ui_config", 31744, C10DD.class, c10dd);
        if (c10dd2 == null) {
            C10DD c10dd3 = SearchAutoMultiColumnUIConfigExp.LIZ;
            return c10dd;
        }
        return c10dd2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$652(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_business_data_play_opt", 31744, 0);
        SearchVideoBusinessDataPlayOptExp.LIZ.getClass();
        if (intValue != SearchVideoBusinessDataPlayOptExp.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$653(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_clear_before_bind", 31744, 0);
        SearchVideoChunkClearExp.LIZ.getClass();
        if (intValue != SearchVideoChunkClearExp.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$654(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_play_way_after_all_data_exp", 31744, 0);
        SearchVideoPlayWayWithAutoAfterAllDataExp.LIZ.getClass();
        if (intValue != SearchVideoPlayWayWithAutoAfterAllDataExp.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$655(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "cachalot_chunk_2_play_way_after_patch_exp", 31744, 0);
        SearchVideoPlayWayWithAutoAfterPatchExp.LIZ.getClass();
        if (intValue != SearchVideoPlayWayWithAutoAfterPatchExp.LIZIZ) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$657(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABFrescoCoverShrinkOpt aBFrescoCoverShrinkOpt = ABFrescoCoverShrinkOpt.INSTANCE;
        boolean z = false;
        if (aBFrescoCoverShrinkOpt.getOpt() > 0.0f && aBFrescoCoverShrinkOpt.getOpt() != 1.0f) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$658(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "fresco_cover_shrink_opt", 31744, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$660(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(SettingsManager.getInstance().getIntValue("camera_position_search_keyword_count_setting", 15));
    }

    public static /* bridge */ /* synthetic */ Object invoke$661(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ep_read_dav_cache_switch", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$662(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("fold_viewpager_scroll_fix", 0) > 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$663(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_camera_album_sp_lp_opt_key", 31744, 1) != ImAlbumSupportLivePhotoExperiment.V1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$664(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        NotSeeHimPostPanelConfig notSeeHimPostPanelConfig = NotSeeHimPostPanelConfigSettings.LIZ;
        NotSeeHimPostPanelConfig notSeeHimPostPanelConfig2 = (NotSeeHimPostPanelConfig) settingsManager.getValueSafely("familiar_not_see_him_post_panel_config", NotSeeHimPostPanelConfig.class, notSeeHimPostPanelConfig);
        if (notSeeHimPostPanelConfig2 == null) {
            NotSeeHimPostPanelConfig notSeeHimPostPanelConfig3 = NotSeeHimPostPanelConfigSettings.LIZ;
            return notSeeHimPostPanelConfig;
        }
        return notSeeHimPostPanelConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$665(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("commodity_lynx_goods_refresh_reuse", 1) != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$667(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "creation_share_comment_to_story_publish_dialog", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$671(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_delay_create_lazy_component_for_social_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$672(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_social_camera_text_mode", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$673(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1921050zyu c1921050zyu = SocialCameraRecordTabNameSettings.LIZ;
        C1921050zyu c1921050zyu2 = (C1921050zyu) settingsManager.getValueSafely("social_camera_record_tab_name_config", C1921050zyu.class, c1921050zyu);
        if (c1921050zyu2 != null) {
            return c1921050zyu2;
        }
        return c1921050zyu;
    }

    public static /* bridge */ /* synthetic */ Object invoke$674(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("social_camera_record_tab_text", "{social_brand}"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$675(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(SettingsManager.getInstance().getFloatValue("social_camera_record_default_zoom", 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$676(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_skip_prepare_editor_resource_for_social_camera", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$677(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "enable_social_text_mode_upload_image", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$679(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "profile_split_mate_and_follow", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$682(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_menu_content_strategy", 31744, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$684(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "has_recent_delete_recover_entrance", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$687(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19450410wV c19450410wV = ProfileRecommendTipSettings.LIZIZ;
        C19450410wV c19450410wV2 = (C19450410wV) settingsManager.getValueSafely("profile_recommend_tip_config", C19450410wV.class, c19450410wV);
        if (c19450410wV2 != null) {
            return c19450410wV2;
        }
        return c19450410wV;
    }

    public static /* bridge */ /* synthetic */ Object invoke$689(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19382710la c19382710laLIZ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZ();
        if (c19382710laLIZ == null) {
            return new C19382710la();
        }
        return c19382710laLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$690(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1D09.LIZIZ.LIZ().LJIIIZ();
        return Integer.valueOf(C10Y5.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$693(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919340zw9 c1919340zw9 = OtherProfileSyncContactNameConfigSetting.LIZ;
        C1919340zw9 c1919340zw92 = (C1919340zw9) settingsManager.getValueSafely("other_profile_sync_contact_name_config", C1919340zw9.class, c1919340zw9);
        if (c1919340zw92 != null) {
            return c1919340zw92;
        }
        return c1919340zw9;
    }

    public static /* bridge */ /* synthetic */ Object invoke$694(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919340zw9) OtherProfileSyncContactNameConfigSetting.LIZIZ.getValue()).LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$695(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(((C1919340zw9) OtherProfileSyncContactNameConfigSetting.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$696(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return (String[]) SettingsManager.getInstance().getValueSafely("social_scene_list", String[].class, SocialSceneListSettings.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$699(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fans_notice_cell_add_separator_line", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$700(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "fans_notice_cell_remove_action_button", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$701(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notice_unread_status_consistency_check_enable", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$702(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "notification_detail_adapt_large_font", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$707(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ = 9;
        c19326610cX.LJIIJ = "message_card";
        c19326610cX.LJIILJJIL = true;
        c19326610cX.LIZ = 10;
        return c19326610cX.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$712(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(null, CollectionsKt__CollectionsJVMKt.listOf(new C1856920yJT(0)), 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$713(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(IMProxy.get().getExperimentService().LLIIIILZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$717(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Lazy lazy = SocialRelationDataSettings.LIZ;
        C192222101x c192222101x = (C192222101x) settingsManager.getValueSafely("social_relation_data_config", C192222101x.class, null);
        if (c192222101x == null) {
            Lazy lazy2 = SocialRelationDataSettings.LIZ;
            return (C192222101x) SocialRelationDataSettings.LIZIZ.getValue();
        }
        return c192222101x;
    }

    public static /* bridge */ /* synthetic */ Object invoke$720(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        for (SceneType sceneType : SceneType.values()) {
            LocalBasicUserService.INSTANCE.fetchAndUpdateDb(sceneType, 5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$722(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (!((IMFlavorService) IMShootConfig.LIZ.getValue()).isCameraEffectEnable()) {
            return EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        return EnableMode.ENABLEMOEE_FORCE_OPEN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$724(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(((IMFlavorService) IMShootConfig.LIZ.getValue()).isCameraTextReadEnable());
    }

    public static /* bridge */ /* synthetic */ Object invoke$725(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (!((IMFlavorService) IMShootConfig.LIZ.getValue()).isCameraMusicEnable()) {
            return EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        return EnableMode.ENABLEMOEE_FORCE_OPEN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$726(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (!((IMFlavorService) IMShootConfig.LIZ.getValue()).isCameraStickerEnable()) {
            return EnableMode.ENABLEMOEE_FORCE_CLOSE;
        }
        return EnableMode.ENABLEMOEE_FORCE_OPEN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$727(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_use_erase_exp", 31744, true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$728(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String stringValue = SettingsManager.getInstance().getStringValue("story24_tab_header_title", "{social_brand}仅互相关注的人可见");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return BrandService.INSTANCE.getString(stringValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$730(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String stringValue = SettingsManager.getInstance().getStringValue("storyV2_tab_empty_not_mate", "与 @%s 成为朋友后可查看对方{social_brand}");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return BrandService.INSTANCE.getString(stringValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$731(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String stringValue = SettingsManager.getInstance().getStringValue("storyV2_tab_host_header_text", "设置谁可以看我的{social_brand}");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return BrandService.INSTANCE.getString(stringValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$735(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "profile_post_guide_refresh_count", 31744, 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$737(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "update_problem_check_ab", 31744, false));
    }

    public static /* bridge */ /* synthetic */ Object invoke$741(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("follow_from_assign_enabled_settings", true)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$747(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "detail_feed_launch_report_sample_hit", 31744, 0.05f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$748(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Float.valueOf(ABManager.getInstance().getFloatValue(true, "page_load_report_tea_settings", 31744, 0.05f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$752(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1919720zwl c1919720zwl = (C1919720zwl) AdAutoBitrateSetConfigExp.LIZ.getValue();
        if (c1919720zwl != null) {
            final int iLIZ = c1919720zwl.LIZ();
            return new C13Q6<Integer>(iLIZ) { // from class: X.0zwi
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C13Q6
                public final void LIZ(Comparable comparable) {
                    ((Number) comparable).intValue();
                }
            };
        }
        final int i = UserPublishActiveness.INVALID_VALUE;
        return new C13Q6<Integer>(i) { // from class: X.0zwi
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C13Q6
            public final void LIZ(Comparable comparable) {
                ((Number) comparable).intValue();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean zBooleanValue;
        Boolean boolLJIIIZ = C1921370zzQ.LIZ.getValue().LJIIIZ();
        if (boolLJIIIZ != null) {
            zBooleanValue = boolLJIIIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int iIntValue;
        Integer numLJIILIIL = C1921370zzQ.LIZ.getValue().LJIILIIL();
        if (numLJIILIIL != null) {
            iIntValue = numLJIILIIL.intValue();
        } else {
            iIntValue = 3;
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean z;
        String[] strArr = RecommendCardDeduplicateCardSettings.LIZ;
        if (((String[]) RecommendCardDeduplicateCardSettings.LIZIZ.getValue()).length == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919150zvq c1919150zvq = LinkShareIntensifyConfigSettings.LIZ;
        C1919150zvq c1919150zvq2 = (C1919150zvq) settingsManager.getValueSafely("link_share_intensify_text_config", C1919150zvq.class, c1919150zvq);
        if (c1919150zvq2 != null) {
            return c1919150zvq2;
        }
        return c1919150zvq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        SettingsManager settingsManager = SettingsManager.getInstance();
        ShareRecommendFrequency.ShareRecommendFrequencyConfig shareRecommendFrequencyConfig = ShareRecommendFrequency.LIZ;
        ShareRecommendFrequency.ShareRecommendFrequencyConfig shareRecommendFrequencyConfig2 = (ShareRecommendFrequency.ShareRecommendFrequencyConfig) settingsManager.getValueSafely("afd_share_recommend_frequency_config", ShareRecommendFrequency.ShareRecommendFrequencyConfig.class, shareRecommendFrequencyConfig);
        if (shareRecommendFrequencyConfig2 == null) {
            ShareRecommendFrequency.ShareRecommendFrequencyConfig shareRecommendFrequencyConfig3 = ShareRecommendFrequency.LIZ;
            return shareRecommendFrequencyConfig;
        }
        return shareRecommendFrequencyConfig2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        boolean zBooleanValue;
        Boolean bool;
        Map<String, Object> liveSettings;
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        Object obj = null;
        if (gameCPService != null && (liveSettings = gameCPService.getLiveSettings()) != null) {
            obj = liveSettings.get("live_gamecp_opt_strategy_image_flash");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int iIntValue;
        C2ImageRequestOpt.LIZ.getClass();
        if (C2ImageRequestOpt.LIZJ("homepage_square")) {
            HashMap<String, C2ImageRequestScheduler> map = C101D.LIZ;
            C2ImageRequestScheduler c2ImageRequestScheduler = map.get("homepage_square");
            if (c2ImageRequestScheduler == null) {
                Integer numLJFF = C2ImageRequestOpt.LIZIZ().LJFF();
                if (numLJFF != null) {
                    iIntValue = numLJFF.intValue();
                } else {
                    iIntValue = 12;
                }
                c2ImageRequestScheduler = new C2ImageRequestScheduler(iIntValue);
                map.put("homepage_square", c2ImageRequestScheduler);
            }
            return c2ImageRequestScheduler;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Object objCreateFailure;
        C2ImageRequestOpt c2ImageRequestOpt = C2ImageRequestOpt.LIZ;
        try {
            objCreateFailure = (C101C) ABManager.getInstance().getValueSafely(true, "c2_image_request_opt", 31744, C101C.class, C2ImageRequestOpt.LIZIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2p.com.c2_image.ab.C2ImageRequestOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C101C c101c = (C101C) objCreateFailure;
        if (c101c == null) {
            return C2ImageRequestOpt.LIZIZ;
        }
        return c101c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = C2PreviewEntryColdLaunchGuideExp.LIZ;
            return (C1919710zwk) aBManager.getValueSafely(true, "c2_feed_bottom_cold_launch_guide_config", 31744, C1919710zwk.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.ex.C2PreviewEntryColdLaunchGuideExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = C2PreviewEntryColdLaunchGuideExp.LIZ;
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ECMallMultiTabCoinFeedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom5-normal-lf.ecombdapi.com").build().create(ECMallMultiTabCoinFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ECMallMultiTabCoinFeedApi) objCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "smart_phone_libra_config", 31744, JsonObject.class, SmartPhoneABSettings.LIZ);
            if (jsonObject == null) {
                return new JsonObject();
            }
            return jsonObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set.SmartPhoneABSettings$smartPhoneJSONObject$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            JsonObject jsonObject2 = SmartPhoneABSettings.LIZ;
            return SmartPhoneABSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return Completable.fromCallable(CallableC19355610hD.a).delay(SettingsManager.getInstance().getLongValue("contacts_related_launch_load_delay", 2000L), TimeUnit.MILLISECONDS).concatWith(UploadContactComponent$onCreate$1$2.a).subscribeOn(Schedulers.io()).subscribe();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C194748111b c194748111b = CheckLiveStateEntranceOpt.LIZ;
            C194748111b c194748111b2 = (C194748111b) aBManager.getValueSafely(true, "check_live_state_entrance_opt", 31744, C194748111b.class, c194748111b);
            if (c194748111b2 != null) {
                return c194748111b2;
            }
            return c194748111b;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.CheckLiveStateEntranceOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return CheckLiveStateEntranceOpt.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C119W c119w = ImmerseFriendsRequestNoticeBottomSettings.LIZ;
            C119W c119w2 = (C119W) settingsManager.getValueSafely("immerse_friends_request_notice_bottom_android", C119W.class, c119w);
            if (c119w2 != null) {
                return c119w2;
            }
            return c119w;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.not.exp1.ImmerseFriendsRequestNoticeBottomSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return ImmerseFriendsRequestNoticeBottomSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(null, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1856910yJS[]{new C1856920yJT(0), new C1856900yJR(UserActiveFetchScene.FOLLOWING_LIST_PULL.getValue())}), 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MessagePopViewTrigger.LIZ, TriggerIdentifyValue.ENTER_NOTIFICATION), TuplesKt.to(AfterSharePopViewTrigger.LIZ, TriggerIdentifyValue.AFTER_SHARE_IM), TuplesKt.to(FamiliarFeedPageSelected.LIZ, TriggerIdentifyValue.ENTER_FAMILIAR_SELECTED));
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1919890zx2 c1919890zx2 = GuideMayaMainMangoDialogConfig.LIZ;
            C1919890zx2 c1919890zx22 = (C1919890zx2) settingsManager.getValueSafely("guide_maya_main_mango_dialog_config", C1919890zx2.class, c1919890zx2);
            if (c1919890zx22 == null) {
                C1919890zx2 c1919890zx23 = GuideMayaMainMangoDialogConfig.LIZ;
                return c1919890zx2;
            }
            return c1919890zx22;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.GuideMayaMainMangoDialogConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1919890zx2 c1919890zx24 = GuideMayaMainMangoDialogConfig.LIZ;
            return GuideMayaMainMangoDialogConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1919220zvx c1919220zvx;
        C1919220zvx c1919220zvx2;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c1919220zvx = GuideMayaReverseSetting.LIZ;
            c1919220zvx2 = (C1919220zvx) settingsManager.getValueSafely("guide_maya_reverse_config", C1919220zvx.class, c1919220zvx);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.GuideMayaReverseSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        if (c1919220zvx2 != null) {
            return c1919220zvx2;
        }
        if (c1919220zvx != null) {
            return c1919220zvx;
        }
        return GuideMayaReverseSetting.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        long jLongValue = 259200;
        Long lValueOf = Long.valueOf(SettingsManager.getInstance().getLongValue("im_cf_apply_expire_time", 259200L));
        if (lValueOf.longValue() > 0) {
            jLongValue = lValueOf.longValue();
        }
        return Long.valueOf(jLongValue * 1000);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1919900zx3 c1919900zx3;
        try {
            c1919900zx3 = (C1919900zx3) SettingsManager.getInstance().getValueSafely("im_b2c_urge_reply_dialog_config", C1919900zx3.class, IMB2CUrgeReplyDialogConfig.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMB2CUrgeReplyDialogConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        if (c1919900zx3 == null) {
            return IMB2CUrgeReplyDialogConfig.LIZIZ;
        }
        return c1919900zx3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1919210zvw c1919210zvw;
        try {
            c1919210zvw = (C1919210zvw) ABManager.getInstance().getValueSafely(true, "im_new_title_bar_refactor_exp_2", 31744, C1919210zvw.class, IMNewTitleBarRefactorExp2.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMNewTitleBarRefactorExp2$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        if (c1919210zvw == null) {
            return IMNewTitleBarRefactorExp2.LIZ;
        }
        return c1919210zvw;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C20545715Ky c20545715Ky = IMRemindOpenPushTipSetting.LIZ;
            C20545715Ky c20545715Ky2 = (C20545715Ky) settingsManager.getValueSafely("im_remind_friend_open_push_receiver", C20545715Ky.class, c20545715Ky);
            if (c20545715Ky2 == null) {
                C20545715Ky c20545715Ky3 = IMRemindOpenPushTipSetting.LIZ;
                return c20545715Ky;
            }
            return c20545715Ky2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMRemindOpenPushTipSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20545715Ky c20545715Ky4 = IMRemindOpenPushTipSetting.LIZ;
            return IMRemindOpenPushTipSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1919270zw2 c1919270zw2 = IMContinuesChatPushGuideSetting.LIZ;
            C1919270zw2 c1919270zw22 = (C1919270zw2) settingsManager.getValueSafely("im_consecutive_chat_push_guide_setting", C1919270zw2.class, c1919270zw2);
            if (c1919270zw22 != null) {
                return c1919270zw22;
            }
            return c1919270zw2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.IMContinuesChatPushGuideSetting$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return IMContinuesChatPushGuideSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1919590zwY c1919590zwY;
        C1919590zwY c1919590zwY2 = ImDiskCleanDialogSettings.LIZ;
        try {
            c1919590zwY = (C1919590zwY) SettingsManager.getInstance().getValue("im_disk_clean_dialog_settings", C1919590zwY.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.imd26", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c1919590zwY == null) {
            return ImDiskCleanDialogSettings.LIZ;
        }
        return c1919590zwY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1919250zw0 c1919250zw0 = ImRemindFriendOpenPushSetting.LIZ;
            C1919250zw0 c1919250zw02 = (C1919250zw0) settingsManager.getValueSafely("im_remind_friend_open_push", C1919250zw0.class, c1919250zw0);
            if (c1919250zw02 != null) {
                return c1919250zw02;
            }
            return c1919250zw0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImRemindFriendOpenPushSetting$VALUE$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return ImRemindFriendOpenPushSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1919350zwA c1919350zwA = CSBBoxInfoSetting.LIZ;
            C1919350zwA c1919350zwA2 = (C1919350zwA) settingsManager.getValueSafely("im_ecom_conversation_box_config", C1919350zwA.class, c1919350zwA);
            if (c1919350zwA2 == null) {
                C1919350zwA c1919350zwA3 = CSBBoxInfoSetting.LIZ;
                return c1919350zwA;
            }
            return c1919350zwA2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.csbbox.CSBBoxInfoSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1919350zwA c1919350zwA4 = CSBBoxInfoSetting.LIZ;
            return CSBBoxInfoSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1919520zwR c1919520zwR = AigcUgcFusionRefAlbumBottomTextConfig.LIZ;
            C1919520zwR c1919520zwR2 = (C1919520zwR) aBManager.getValueSafely(true, "tools_aigc_ugc_fusion_ref_album_bottom_text_config", 31744, C1919520zwR.class, c1919520zwR);
            if (c1919520zwR2 != null) {
                return c1919520zwR2;
            }
            return c1919520zwR;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.AigcUgcFusionRefAlbumBottomTextConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return AigcUgcFusionRefAlbumBottomTextConfig.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1919880zx1 c1919880zx1 = ImFriendActivePushControlSetting.LIZ;
            C1919880zx1 c1919880zx12 = (C1919880zx1) aBManager.getValueSafely(true, "im_pull_push", 31744, C1919880zx1.class, c1919880zx1);
            if (c1919880zx12 == null) {
                C1919880zx1 c1919880zx13 = ImFriendActivePushControlSetting.LIZ;
                return c1919880zx1;
            }
            return c1919880zx12;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.ImFriendActivePushControlSetting$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C1919880zx1 c1919880zx14 = ImFriendActivePushControlSetting.LIZ;
            return ImFriendActivePushControlSetting.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            AnonymousClass1141 anonymousClass1141 = CommentLikeTabTextConfigSettings.LIZIZ;
            AnonymousClass1141 anonymousClass11412 = (AnonymousClass1141) settingsManager.getValueSafely("comment_like_tab_text_config", AnonymousClass1141.class, anonymousClass1141);
            if (anonymousClass11412 != null) {
                return anonymousClass11412;
            }
            return anonymousClass1141;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.dig1.ex.CommentLikeTabTextConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return CommentLikeTabTextConfigSettings.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C1919390zwE c1919390zwE = WindmillLandingPageLiveWindowExp.LIZ;
            C1919390zwE c1919390zwE2 = (C1919390zwE) aBManager.getValueSafely(true, "windmill_landing_page_live_window_config", 31744, C1919390zwE.class, c1919390zwE);
            if (c1919390zwE2 != null) {
                return c1919390zwE2;
            }
            return c1919390zwE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ab.WindmillLandingPageLiveWindowExp$abConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return WindmillLandingPageLiveWindowExp.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            C2256721DEl[] c2256721DElArr = LandingTabExperiment.LIZ;
            C2256721DEl[] c2256721DElArr2 = (C2256721DEl[]) aBManager.getValueSafely(true, "general_cold_launch_landing_strategy", 31744, C2256721DEl[].class, c2256721DElArr);
            if (c2256721DElArr2 == null) {
                C2256721DEl[] c2256721DElArr3 = LandingTabExperiment.LIZ;
                return c2256721DElArr;
            }
            return c2256721DElArr2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.lan2.exp16.LandingTabExperiment$landingGroup$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C2256721DEl[] c2256721DElArr4 = LandingTabExperiment.LIZ;
            return LandingTabExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        float fLIZIZ;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_action_gray", -1);
        if (i == -1) {
            Lazy lazy = ScreenInBurnStrategyV5.LIZ;
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_oled_auto_action_gray", -1), 230);
        } else {
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(i, 230);
        }
        return Float.valueOf(fLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        float fLIZIZ;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_bottom_tab_gray", -1);
        if (i == -1) {
            Lazy lazy = ScreenInBurnStrategyV5.LIZ;
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_oled_auto_bottom_gray", -1), 255);
        } else {
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(i, 255);
        }
        return Float.valueOf(fLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        float fLIZIZ;
        int i = Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_top_tab_gray", -1);
        if (i == -1) {
            Lazy lazy = ScreenInBurnStrategyV5.LIZ;
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(Keva.getRepo("ab_repo_cold_boot").getInt("screen_in_burn_v5_oled_auto_top_gray", -1), 255);
        } else {
            fLIZIZ = ScreenInBurnStrategyV5.LIZIZ(i, 255);
        }
        return Float.valueOf(fLIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Lazy lazy = MateApplySayHelloText.LIZ;
        return new C194928117z((String) MateApplySayHelloText.LIZ.getValue(), true, 17, R.color.TextPrimary, Integer.valueOf(R.drawable.__res_0x7f0844e7), true, Integer.valueOf(R.drawable.__res_0x7f082119));
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C19373010k1(null, CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1856910yJS[]{new C1856920yJT(0), new C1856900yJR(UserActiveFetchScene.FOLLOWING_LIST_PULL.getValue())}), 5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            BdpMiniGameGiftIconAb.Config config = BdpMiniGameGiftIconAb.DEFAULT;
            BdpMiniGameGiftIconAb.Config config2 = (BdpMiniGameGiftIconAb.Config) aBManager.getValueSafely(true, "mg_game_gift_icon", 31744, BdpMiniGameGiftIconAb.Config.class, config);
            if (config2 != null) {
                return config2;
            }
            return config;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.ex.BdpMiniGameGiftIconAb$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return BdpMiniGameGiftIconAb.DEFAULT;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C1920140zxR c1920140zxR;
        try {
            c1920140zxR = (C1920140zxR) ABManager.getInstance().getValueSafely(true, "im_move_notice_config", 31744, C1920140zxR.class, GeneralNoticeMigrationConfigExperiment.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.ab.GeneralNoticeMigrationConfigExperiment$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            c1920140zxR = GeneralNoticeMigrationConfigExperiment.LIZ;
        }
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "im_global_plane_expr", 31744, C20637715iW.class, ABImGlobalPlaneExp.LIZ);
        if (valueSafely != null) {
            FormatExtensionKtKt.toJSONString(valueSafely);
        }
        if (c1920140zxR == null) {
            return GeneralNoticeMigrationConfigExperiment.LIZ;
        }
        return c1920140zxR;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            C779650UbQ c779650UbQ = PadCoreSceneSplitScreenFixExperiment.LIZ;
            return PadCoreSceneSplitScreenFixExperiment.LIZ;
        }
        ABManager aBManager = ABManager.getInstance();
        C779650UbQ c779650UbQ2 = PadCoreSceneSplitScreenFixExperiment.LIZIZ;
        C779650UbQ c779650UbQ3 = (C779650UbQ) aBManager.getValueSafely(true, "pad_core_scene_split_screen_fix_experiment", 31744, C779650UbQ.class, c779650UbQ2);
        if (c779650UbQ3 == null) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            C779650UbQ c779650UbQ4 = PadCoreSceneSplitScreenFixExperiment.LIZ;
            return c779650UbQ2;
        }
        return c779650UbQ3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int i;
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZIZ(builder.LJIIIIZZ);
        String str = builder.LJIIIIZZ;
        if (Intrinsics.areEqual(str, "homepage_hot")) {
            i = 16;
        } else if (Intrinsics.areEqual(str, "homepage_familiar")) {
            i = 33;
        } else {
            i = 0;
        }
        builder.LJJ = i;
        return new RelationItemViewMobParams(builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$475(kotlin.jvm.internal.AFLambdaS336S0000000_38 r1) {
        /*
            boolean r0 = X.C0IIG.LIZ()
            if (r0 != 0) goto Lc
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LJI()
            if (r0 == 0) goto L26
        Lc:
            X.1CY9 r0 = com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment.LIZ()
            int r1 = r0.LJFF()
            r0 = -1
            if (r1 != r0) goto L21
            boolean r0 = X.C0IIG.LIZ()
            if (r0 == 0) goto L26
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            r1 = 1
        L21:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        L26:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$475(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$476(kotlin.jvm.internal.AFLambdaS336S0000000_38 r4) {
        /*
            boolean r0 = X.C0IIG.LIZ()
            if (r0 != 0) goto Lc
            boolean r0 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LJI()
            if (r0 == 0) goto L2d
        Lc:
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            r3 = 1
            java.lang.String r2 = "libra_pad_container_comment_split"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r1 = -1
            int r0 = r4.getIntValue(r3, r2, r0, r1)
            if (r0 != r1) goto L28
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L2d
            r0 = 2
        L28:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L2d:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$476(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        IABParcelWrapperService.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntity = (PoiVideoSettingEntity) C887703Se.LIZ().LIZIZ(false, PoiVideoSetting.class, PoiVideoSettingEntity.class, null);
        if (poiVideoSettingEntity == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            PoiVideoSetting poiVideoSetting = PoiVideoSetting.LIZ;
            return (PoiVideoSettingEntity) settingsManager.getValueSafely("poi_video_settings", PoiVideoSettingEntity.class, null);
        }
        return poiVideoSettingEntity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$516(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19298810Vj c19298810Vj = BlockItSeeMeTextExperiment.LIZ;
            C19298810Vj c19298810Vj2 = (C19298810Vj) settingsManager.getValueSafely("privacy_settings_toast", C19298810Vj.class, c19298810Vj);
            if (c19298810Vj2 == null) {
                C19298810Vj c19298810Vj3 = BlockItSeeMeTextExperiment.LIZ;
                return c19298810Vj;
            }
            return c19298810Vj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.BlockItSeeMeTextExperiment$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C19298810Vj c19298810Vj4 = BlockItSeeMeTextExperiment.LIZ;
            return BlockItSeeMeTextExperiment.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$519(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19448010w7 c19448010w7 = CommentCollectTabTextConfigSettings.LIZIZ;
            C19448010w7 c19448010w72 = (C19448010w7) settingsManager.getValueSafely("comment_collect_tab_text_config", C19448010w7.class, c19448010w7);
            if (c19448010w72 != null) {
                return c19448010w72;
            }
            return c19448010w7;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.CommentCollectTabTextConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return CommentCollectTabTextConfigSettings.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        FamiliarFeedInsertRecommendUserCardManager.LJFF.getClass();
        RecUserRepository recUserRepository = new RecUserRepository((C104P) FamiliarFeedInsertRecommendUserCardManager.LJIIIZ.getValue(), (RelationItemViewMobParams) FamiliarFeedInsertRecommendUserCardManager.LJIIIIZZ.getValue());
        recUserRepository.LJIIIIZZ = new C102W() { // from class: X.10e0
            @Override // X.C102W
            public final void LIZIZ(Throwable throwable, boolean z) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C102W
            public final void LIZ(boolean z, List list, boolean z2) {
                Intrinsics.checkNotNullParameter(list, "list");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof RecUserUser) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C19337910eM c19337910eM = C19337910eM.LIZ;
                    if (C19337910eM.LJFF(((User) next).getUid())) {
                        arrayList2.add(next);
                    }
                }
                FamiliarFeedInsertRecommendUserCardManager familiarFeedInsertRecommendUserCardManager = FamiliarFeedInsertRecommendUserCardManager.LJFF;
                ((ArrayList) familiarFeedInsertRecommendUserCardManager.LIZ).addAll(arrayList2);
                familiarFeedInsertRecommendUserCardManager.LJIIJJI(!z);
                if (z && (!((ArrayList) familiarFeedInsertRecommendUserCardManager.LIZ).isEmpty())) {
                    EventBusWrapper.post(new Object() { // from class: X.0cdl
                    });
                }
            }
        };
        return recUserRepository;
    }

    public static /* bridge */ /* synthetic */ Object invoke$585(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig dismissAnimationConfig = ProfileTabDismissAnimationConfigSettings.LIZ;
            ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig dismissAnimationConfig2 = (ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig) settingsManager.getValueSafely("profile_tab_dismiss_animation_config", ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig.class, dismissAnimationConfig);
            if (dismissAnimationConfig2 == null) {
                ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig dismissAnimationConfig3 = ProfileTabDismissAnimationConfigSettings.LIZ;
                return dismissAnimationConfig;
            }
            return dismissAnimationConfig2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ProfileTabDismissAnimationConfigSettings$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ProfileTabDismissAnimationConfigSettings.DismissAnimationConfig dismissAnimationConfig4 = ProfileTabDismissAnimationConfigSettings.LIZ;
            return ProfileTabDismissAnimationConfigSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$635(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Map<String, RecUserVMWrapper> map = RecUserDataPreloader.LIZ;
        Map<String, RecUserVMWrapper> map2 = RecUserDataPreloader.LIZ;
        map2.containsKey("story_waterfall_insert_rec_uer_horizontal_list");
        RecUserVMWrapper recUserVMWrapperLIZ = RecUserDataPreloader.LIZ();
        if (recUserVMWrapperLIZ != null) {
            C104E c104e = recUserVMWrapperLIZ.LIZIZ().c;
            synchronized (c104e.LIZ) {
                ((ArrayList) c104e.LIZIZ).clear();
            }
            c104e.LJ();
            recUserVMWrapperLIZ.LIZJ(false);
            recUserVMWrapperLIZ.LIZIZ().el1(false);
            map2.put("story_waterfall_insert_rec_uer_horizontal_list", recUserVMWrapperLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$636(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return new C105J(new Size(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 145, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 195, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), R.drawable.__res_0x7f085294, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$688(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C19431710tU c19431710tU = ProfileMateEntranceGuideConfigSettings.LIZ;
            C19431710tU c19431710tU2 = (C19431710tU) settingsManager.getValueSafely("profile_mate_entrance_guide_config", C19431710tU.class, c19431710tU);
            if (c19431710tU2 != null) {
                return c19431710tU2;
            }
            return c19431710tU;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.rel1.ex.ProfileMateEntranceGuideConfigSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return ProfileMateEntranceGuideConfigSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$709(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int iRoundToInt;
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$710(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        int iRoundToInt;
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Integer.valueOf(iRoundToInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$716(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C192221101w c192221101w = new C192221101w();
        c192221101w.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"POST_REPLY_COMMENT", "MateTrackExtension", "waterfall"}));
        C192222101x c192222101x = new C192222101x();
        Map<String, C192221101w> mapLIZ = c192222101x.LIZ();
        if (mapLIZ != null) {
            mapLIZ.put("mate_state", c192221101w);
        }
        return c192222101x;
    }

    public static /* bridge */ /* synthetic */ Object invoke$718(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            AnonymousClass1046 anonymousClass1046 = EffectSlidingCategory.LIZ;
            AnonymousClass1046 anonymousClass10462 = (AnonymousClass1046) aBManager.getValueSafely(true, "effect_sliding_category", 31744, AnonymousClass1046.class, anonymousClass1046);
            if (anonymousClass10462 == null) {
                AnonymousClass1046 anonymousClass10463 = EffectSlidingCategory.LIZ;
                return anonymousClass1046;
            }
            return anonymousClass10462;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.sli3.con1.EffectSlidingCategory$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            AnonymousClass1046 anonymousClass10464 = EffectSlidingCategory.LIZ;
            return EffectSlidingCategory.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$736(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ABManager aBManager = ABManager.getInstance();
        C192208101j c192208101j = UpdateDotFrequencyExp.LIZ;
        C192208101j c192208101j2 = (C192208101j) aBManager.getValueSafely(true, "version_update_red_dot_strategy", 31744, C192208101j.class, c192208101j);
        if (c192208101j2 != null && c192208101j2.LIZLLL()) {
            return c192208101j2;
        }
        ALog.i("UpdateDotFrequencyExp", "server config error " + c192208101j2);
        return c192208101j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$749(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C11FA c11fa = RecommendMeToFamiliarSettings.LIZ;
            C11FA c11fa2 = (C11FA) settingsManager.getValueSafely("recommend_me_to_familiar_config", C11FA.class, c11fa);
            if (c11fa2 != null) {
                return c11fa2;
            }
            return c11fa;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendMeToFamiliarSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return RecommendMeToFamiliarSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$750(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C11F9 c11f9 = RecommendMeToFamiliarTextSettings.LIZ;
            C11F9 c11f92 = (C11F9) settingsManager.getValueSafely("afd_recommend_me_to_others_guide_text", C11F9.class, c11f9);
            if (c11f92 != null) {
                return c11f92;
            }
            return c11f9;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RecommendMeToFamiliarTextSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return RecommendMeToFamiliarTextSettings.LIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$751(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = AdAutoBitrateSetConfigExp.LIZ;
            return (C1919720zwl) aBManager.getValueSafely(true, "player_ad_auto_bitrate_strategy", 31744, C1919720zwl.class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim24.bit3.AdAutoBitrateSetConfigExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Object objCreateFailure;
        try {
            C194849114y c194849114y = (C194849114y) SettingsManager.getInstance().getValueSafely("clue_btm_chain_config", C194849114y.class, EnterpriseBtmChainConfigSetting.LIZ);
            if (c194849114y != null) {
                objCreateFailure = c194849114y.LIZ();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.set1.EnterpriseBtmChainConfigSetting$chatConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C194849114y c194849114y2 = EnterpriseBtmChainConfigSetting.LIZ;
            objCreateFailure = EnterpriseBtmChainConfigSetting.LIZ.LIZ();
        }
        C194846114v c194846114v = (C194846114v) objCreateFailure;
        if (c194846114v == null) {
            return new C194846114v(10, false);
        }
        return c194846114v;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Object objCreateFailure;
        try {
            C194849114y c194849114y = (C194849114y) SettingsManager.getInstance().getValueSafely("clue_btm_chain_config", C194849114y.class, EnterpriseBtmChainConfigSetting.LIZ);
            if (c194849114y != null) {
                objCreateFailure = c194849114y.LIZIZ();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.set1.EnterpriseBtmChainConfigSetting$smartPhoneConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            C194849114y c194849114y2 = EnterpriseBtmChainConfigSetting.LIZ;
            objCreateFailure = EnterpriseBtmChainConfigSetting.LIZ.LIZIZ();
        }
        C194846114v c194846114v = (C194846114v) objCreateFailure;
        if (c194846114v == null) {
            return new C194846114v(10, false);
        }
        return c194846114v;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        try {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            CommentPreloadOptAB.LIZ.getClass();
            CommentPreloadConfig commentPreloadConfig = CommentPreloadOptAB.LIZIZ;
            CommentPreloadConfig commentPreloadConfig2 = (CommentPreloadConfig) iABParcelWrapperServiceLIZ.LIZIZ(false, CommentPreloadOptAB.class, CommentPreloadConfig.class, commentPreloadConfig);
            if (commentPreloadConfig2 == null) {
                commentPreloadConfig2 = (CommentPreloadConfig) ABManager.getInstance().getValueSafely(true, "comment_preload_opt_ab_v2", 31744, CommentPreloadConfig.class, commentPreloadConfig);
                if (commentPreloadConfig2 == null) {
                    return commentPreloadConfig;
                }
            }
            return commentPreloadConfig2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.CommentPreloadOptAB$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CommentPreloadOptAB.LIZ.getClass();
            return CommentPreloadOptAB.LIZIZ;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String str;
        try {
            Object valueByKey = ConfigCenter.getInstance().getValueByKey("shoot_position_config");
            if (valueByKey instanceof String) {
                str = (String) valueByKey;
            } else {
                str = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.set1.SicilyShootPositionSettings$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) C1918810zvI.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (C1918810zvI) objFromJson;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        C1918810zvI c1918810zvI = SicilyShootPositionSettings.LIZ;
        return SicilyShootPositionSettings.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C766120Tuh c766120Tuh = (C766120Tuh) SettingsManager.getInstance().getValueSafely("im_emoji_merge_text_config", C766120Tuh.class, ImTextMergeEmojiSettings.LIZ);
        if (c766120Tuh == null) {
            return new C766120Tuh(Float.valueOf(25.5f), Long.valueOf(EnvExperiment.NORMAL_THREAD_COUNT_MASK), Boolean.TRUE, Float.valueOf(0.1f), 4294967295L, Float.valueOf(0.0f), Float.valueOf(-0.76f));
        }
        return c766120Tuh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        Object objCreateFailure;
        try {
            Map<String, ShareListConfig> map = IMShareContactListStrategyConfig.LIZ;
            objCreateFailure = (Map) com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIIZZ(com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(SettingsManager.getInstance().getValueSafely("im_share_contact_list_strategy_config", Map.class, IMShareContactListStrategyConfig.LIZ)), new TypeToken<Map<String, ? extends ShareListConfig>>() { // from class: X.0zys
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sha.set1.IMShareContactListStrategyConfig$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Map map2 = (Map) objCreateFailure;
        if (map2 == null) {
            return IMShareContactListStrategyConfig.LIZ;
        }
        return map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19320110bU c19320110bU = new C19320110bU();
        FamiliarFeedInsertRecommendUserCardManager.LJFF.getClass();
        c19320110bU.LIZLLL = (RelationItemViewMobParams) FamiliarFeedInsertRecommendUserCardManager.LJIIIIZZ.getValue();
        RecUserModelConfig.Builder builder = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZ = 5;
        c19326610cX.LIZIZ = 33;
        c19326610cX.LIZIZ(FamiliarFeedInsertRecommendUserCardManager.LJI);
        c19326610cX.LJIIJ = FamiliarFeedInsertRecommendUserCardManager.LJII;
        c19326610cX.LJIILJJIL = true;
        builder.LIZ = new C19326710cY(c19326610cX);
        builder.LJFF = new C102G(false);
        builder.LJI = new C192228102d(2);
        c19320110bU.LJFF = builder.LIZ();
        return c19320110bU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19320110bU c19320110bU = new C19320110bU();
        InsertRecUserCardIntoRecFeedManager.LJFF.getClass();
        c19320110bU.LIZLLL = (RelationItemViewMobParams) InsertRecUserCardIntoRecFeedManager.LJIIJ.getValue();
        RecUserModelConfig.Builder builder = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ = 16;
        c19326610cX.LJIIJ = InsertRecUserCardIntoRecFeedManager.LJII;
        c19326610cX.LIZIZ(InsertRecUserCardIntoRecFeedManager.LJI);
        c19326610cX.LJIILJJIL = true;
        builder.LIZ = new C19326710cY(c19326610cX);
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(76);
        Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "<set-?>");
        builder.LIZJ = aFLambdaS353S0000000_1;
        builder.LJFF = new C102G(false);
        builder.LJI = new C192228102d(2);
        c19320110bU.LJFF = builder.LIZ();
        return c19320110bU.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$563(kotlin.jvm.internal.AFLambdaS336S0000000_38 r5) {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.util.List r0 = X.C192373107s.LIZIZ(r0)
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L4a
            java.util.Iterator r3 = r0.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r0
            int r1 = r0.type
            r0 = 11
            if (r1 != r0) goto L14
        L27:
            com.ss.android.ugc.aweme.profile.model.CardEntry r2 = (com.ss.android.ugc.aweme.profile.model.CardEntry) r2
            if (r2 == 0) goto L4a
            java.lang.String r1 = r2.cardData
            if (r1 == 0) goto L4a
            int r0 = r1.length()
            if (r0 == 0) goto L4a
            org.json.JSONObject r1 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r1)
            if (r1 == 0) goto L4a
            java.lang.String r0 = "expand_rich_content"
            int r0 = r1.optInt(r0)
            if (r0 != r4) goto L4a
        L43:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L48:
            r2 = r5
            goto L27
        L4a:
            r4 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$563(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19320110bU c19320110bU = new C19320110bU();
        FamiliarFeedMateCardProvider familiarFeedMateCardProvider = FamiliarFeedMateCardProvider.LIZ;
        c19320110bU.LIZLLL = (RelationItemViewMobParams) FamiliarFeedMateCardProvider.LJII.getValue();
        RecUserModelConfig.Builder builder = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZ = 10;
        c19326610cX.LIZIZ = 48;
        c19326610cX.LJIIJ = "homepage_familiar";
        c19326610cX.LJIILJJIL = true;
        builder.LIZ = new C19326710cY(c19326610cX);
        builder.LJFF = new C102G(false);
        builder.LJI = new C192228102d(2);
        builder.LJIIIZ = AFLambdaS300S0000000_4.get$arr$(189);
        c19320110bU.LJFF = builder.LIZ();
        return c19320110bU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C19320110bU c19320110bU = new C19320110bU();
        FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
        c19320110bU.LIZLLL = (RelationItemViewMobParams) FamiliarFeedMateListProvider.LJII.getValue();
        RecUserModelConfig.Builder builder = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZ = 10;
        c19326610cX.LIZIZ = 53;
        c19326610cX.LJIIJ = "homepage_familiar";
        c19326610cX.LJIILJJIL = true;
        builder.LIZ = new C19326710cY(c19326610cX);
        builder.LJFF = new C102G(false);
        builder.LJI = new C192228102d(2);
        builder.LJIIIZ = AFLambdaS300S0000000_4.get$arr$(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE);
        c19320110bU.LJFF = builder.LIZ();
        return c19320110bU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$659(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String str;
        try {
            Object valueByKey = ConfigCenter.getInstance().getValueByKey("shoot_position_config");
            if (valueByKey instanceof String) {
                str = (String) valueByKey;
            } else {
                str = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.CameraPositionConfig$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) CameraPositionConfig.Config.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (CameraPositionConfig.Config) objFromJson;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return CameraPositionConfig.INSTANCE.getDEFAULT();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        String str;
        HashMap<String, String> mobParams;
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        FamiliarMateScene familiarMateScene = FamiliarMateScene.LIZ;
        builder.LIZ = "homepage_familiar";
        builder.LJJ = 33;
        builder.LJIIJ = 2403;
        builder.LJIILLIIL = 2;
        Aweme aweme = FamiliarMateScene.LIZJ;
        if (aweme != null && (mobParams = aweme.getMobParams()) != null) {
            str = mobParams.get("rec_user_large_card_unique_key");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "push_people")) {
            builder.LJJIIJ = "push_people";
        }
        builder.LJJIIJZLJL = 1;
        RelationItemViewMobParams relationItemViewMobParamsLIZ = builder.LIZ();
        relationItemViewMobParamsLIZ.LJJIJ = get$arr$(66);
        relationItemViewMobParamsLIZ.LJJII = "big_card";
        return relationItemViewMobParamsLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        T arrayList;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (Intrinsics.areEqual(ConfigCenter.getInstance().getValueByKey("collect_groupon_ab_style"), (Object) 0)) {
                List<Integer> list = C1324580kSr.LIZ;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    CollectionType.Companion.getClass();
                    arrayList.add(new C19269810Kf(C19269910Kg.LIZ(iIntValue).getServerType(), "", 0L, 0L, false));
                }
            } else {
                List<Integer> list2 = C1324580kSr.LIZIZ;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    CollectionType.Companion.getClass();
                    arrayList.add(new C19269810Kf(C19269910Kg.LIZ(iIntValue2).getServerType(), "", 0L, 0L, false));
                }
            }
            callResult.value = arrayList;
        }
        return (List) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return SetsKt__SetsKt.setOf((Object[]) new String[]{"CommentScreenshotPopViewRegister", "BuryGuideRegistry", "CmtNewGuideRegistry", "MultiGuideRegistry", "ImageFlowSwipeUp", "ImageFlowSaveImage", "ImageFlowPinch", "PinchGuideRegistry", "CardClickGuideRegistry", "FeedQuickCommentGuideRegistry", "CollectGuideRegistry", "PinchEntrancePopViewRegistry", "MDRNoticeTrigger", "MDRNoticeTriggerInQueue", "OlderGuideRegistry", "PinTopTabSnackBarPopViewRegistry", "AntiAddictionAppForegroundRegistry", "AntiAddictionEnterHomeRegistry", "AntiAddictionPopViewRegistry", "AutoPlayRegistry", "AutoPlayDisableGuideRegistry", "AutoPlayEnableGuideRegistry", "KeyboardControllerGuidePopViewRegistry", "VRDetailDoubleClickPopViewRegistry", "VRDetailHeadPoseGuidePopViewRegistry", "VRDetailSwipeLeftPopViewRegistry", "EdgeLeftSlideRegistry", "FamiliarExtensionsTipsPopupWindowRegistry", "FansRecommendVisibilitySnackBarGuideRegistry", "TopUserBubbleRegistry", "GoldLikeGuidePopoverRegistry", "ShareGuidePopoverRegistry", "PublishSuccessToastRegistry", "HomePageTabBubble", "HomePagePinTopSnackBarRegistry", "HomePageCaptionRegistry", "HomePageBottom2TabReplaceTopTipsRegistry1", "HomePageBottom2TabReplaceTopTipsRegistry2", "TabPopGuideRegistry", "ShootGuideRegistry", "SideBarEntryAnimRegistry", "lucky_entrance_guide_registry", "EnterHomeSplashAdRegistry", "AppForegroundSplashAdRegistry", "money_lite_tab_guide_registry", "DyliteAssistantPopViewRegistry", "MLChannelCardClickGuideRegistry", "MomentFusionTransPopRegistry", "NearbyGeneralBubbleRegistry", "NearbyMallBubbleRegistry", "NearbyRecommendBubbleRegistry", "NearbySearchBubbleRegistry", "NearbyShopBubbleRegistry", "NearbyDialogRegistry", "AnchorPopupGuideRegistry", "CardEntryDiamondGuideRegistry", "ProfileChangeMusicRegistry", "ClueCallEvaluationRegistry", "ProfileUpdateReminderPopViewRegistry", "MomentTabGuideRegistry", "OrderCenterGuideRegistry", "SignatureOptBubbleRegistry", "EntertainmentBubbleRegistry", "CollectBottomNoticeBatchManageRegistry", "FavBottomNoticeBatchManageRegistry", "BindPhoneDialogRegistry", "CommonNoticeRegistry", "CompletePhoneRegistry", "CompleteProfileV2Registry", "ContactAndLocationAuthGuideRegistry", "FeelGoodV2Registry", "HtsEasyAccountSwitchBubbleRegistry", "InfringementRemindRegistry", "ProfileTipRegistry", "SetLiveForNoticeRegistry", "SurveyDeterminedRegistry", "UserRateRemindRegistry", "SocialMergeMomentTabGuideRegistry", "UnMateCanSeeStorySettingBubbleRegistry", "ProfileMateEntranceGuideRegistry", "StoryTabBubbleRegistry", "StoryTabBubbleRegistryAfterOnce", "C2PinchEntrancePopViewRegistry", "ShareProfileLinkSnackbarRegistry", "LoginGuideDialogsFinishRegistry", "CameraWidgetPopRegistry", "CommonPublishDialogRegistry", "ReShootGuideSnackBarRegistry", "PublishSuccessCustomAlterSnackBarRegistry", "StoryFlowPublishSnackBarRegistry", "ImageSnackbarGuidePopupRegistry", "NearbyToHomeGuideSnackbarRegistry"});
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        PzDomainName pzDomainName = PzDomainName.PopView;
        c2254751D6w.LIZ(pzDomainName, new C1790310wa2(CollectionsKt__CollectionsKt.mutableListOf(new C1790490waK("dialog_account_force_login_guide", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_all", "trigger_cold_boot", "trigger_net_changed"}), null, null, null), new C1790490waK("dialog_account_coldstart_login_guide", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_all", "trigger_cold_boot"}), null, null, null), new C1790490waK("dialog_account_find_friend", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_all", "trigger_cold_boot"}), null, null, null), new C1790490waK("dialog_account_other_homepage_login_guide", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"others_homepage", "trigger_enter_other_homepage"}), null, null, null), new C1790490waK("dialog_inner_push_forpupup", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"all", "inner_push_show"}), null, null, null), new C1790490waK("dialog_homepage_mall_popup", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"all_page_from_homepage_mall", "trigger_homepage_mall_dialog_show"}), null, null, null), new C1790490waK("dialog_legou_reach", "dialog", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"all", "trigger_legou_reach_dialog_show"}), null, null, null)), new ArrayList()));
        return c2254751D6w.LJIIIZ(pzDomainName.getValue(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$168(kotlin.jvm.internal.AFLambdaS336S0000000_38 r19) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$168(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$169(kotlin.jvm.internal.AFLambdaS336S0000000_38 r19) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$169(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011a A[EDGE_INSN: B:92:0x011a->B:57:0x011a BREAK  A[LOOP:1: B:48:0x0100->B:96:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$170(kotlin.jvm.internal.AFLambdaS336S0000000_38 r19) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$170(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$171(kotlin.jvm.internal.AFLambdaS336S0000000_38 r19) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$171(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        ArrayList arrayList = new ArrayList();
        Lazy lazy = SearchAutoMultiColumnUIConfigExp.LIZIZ;
        int iLIZ = (int) C886800Yjr.LIZ(((C10DD) lazy.getValue()).LIZIZ());
        C896410YzM c896410YzM = new C896410YzM(iLIZ, iLIZ, iLIZ, iLIZ);
        int iLIZ2 = (int) C886800Yjr.LIZ(((C10DD) lazy.getValue()).LIZ());
        int i = BreakPointClass.LIZJ.LIZ;
        arrayList.add(new C8360038h(i, new C896400YzL(SearchPadAutoColumnNumExp.LIZ(i), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass = BreakPointClass.LIZLLL;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass2 = BreakPointClass.LJ;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass2.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass2.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass3 = BreakPointClass.LJFF;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass3.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass3.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass4 = BreakPointClass.LJI;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass4.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass4.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass5 = BreakPointClass.LJII;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass5.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass5.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass6 = BreakPointClass.LJIIIIZZ;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass6.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass6.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass7 = BreakPointClass.LJIIIZ;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass7.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass7.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass8 = BreakPointClass.LJIIJ;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass8.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass8.LIZ), iLIZ2, c896410YzM)));
        BreakPointClass breakPointClass9 = BreakPointClass.LJIIJJI;
        arrayList.add(new C8360038h((int) C886800Yjr.LIZ(breakPointClass9.LIZ), new C896400YzL(SearchPadAutoColumnNumExp.LIZ(breakPointClass9.LIZ), iLIZ2, c896410YzM)));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS336S0000000_38 aFLambdaS336S0000000_38) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("new_friend_im", "social"), TuplesKt.to("new_friend_comment", "social"), TuplesKt.to("unread_mention_comment", "social"), TuplesKt.to("unread_video_im", "social"), TuplesKt.to("quick_comment_guidance", "social"), TuplesKt.to("friendpush_comment", "social"), TuplesKt.to("not_following_friend_btn", "social"), TuplesKt.to("push_guidance", "social"), TuplesKt.to("log_in_guidance", "social"), TuplesKt.to("social_btn", "social"), TuplesKt.to("emoji_fast_reply", "social"), TuplesKt.to("social_fast_reply", "social"), TuplesKt.to("like_im", "social"), TuplesKt.to("friend_fast_share", "social"), TuplesKt.to("join_flash_mob", "social"), TuplesKt.to("rec_group", "social"), TuplesKt.to("live_appointment", "live"), TuplesKt.to("live_information", "live"), TuplesKt.to("special_follow_btn", "basic_function"), TuplesKt.to("special_follow", "basic_function"), TuplesKt.to("follow_guidance", "basic_function"), TuplesKt.to("trans_tab", "basic_function"), TuplesKt.to("watch_later", "other"), TuplesKt.to("related_sug", "other"), TuplesKt.to("accept_cocreate", "other"));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c A[EDGE_INSN: B:89:0x010c->B:53:0x010c BREAK  A[LOOP:1: B:44:0x00f2->B:92:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$98(kotlin.jvm.internal.AFLambdaS336S0000000_38 r20) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS336S0000000_38.invoke$98(kotlin.jvm.internal.AFLambdaS336S0000000_38):java.lang.Object");
    }
}
