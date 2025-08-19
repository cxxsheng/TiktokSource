package com.bytedance.ies.popviewmanager;

import X.AbstractC792370Uvw;
import X.C112J;
import X.C112K;
import X.C11BW;
import X.C11BX;
import X.C11BY;
import X.C11D4;
import X.C11DC;
import X.C11DE;
import X.C11DO;
import X.C11DP;
import X.C11DR;
import X.C11DT;
import X.C11EQ;
import X.C1245104nG;
import X.C19404110p2;
import X.C19428810t1;
import X.C19428910t2;
import X.C19429310t6;
import X.C19429410t7;
import X.C19430510tI;
import X.C19432610td;
import X.C19432710te;
import X.C19433910tq;
import X.C194932118d;
import X.C19504711Co;
import X.C19507211Dn;
import X.C19507911Du;
import X.C19527511Li;
import X.C2251421CxV;
import X.C792360Uvv;
import X.InterfaceC19821612aB;
import X.InterfaceC19823112aQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS131S0200000_38;
import Y.AContinuationS688S0100000_44;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.expore.cleartips.CacheClearTipsView;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.CouponHalfScreenDesktopGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.CustomHalfScreenGuideGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.HalfScreenDesktopGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.IncentiveRewardScreenGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.MediaHalfScreenGuideGuideDialog;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.ImageSnackbarGuidePopupTrigger;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.MessagePageStayTrigger;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview.NearbyToHomeGuideWith5SecondDealyTrigger;
import com.bytedance.android.ug.legacy.material.MaterialSchemaAppForegroundDialogRegistry;
import com.bytedance.android.ug.legacy.material.MaterialSchemaColdBootDialogRegistry;
import com.bytedance.android.ug.legacy.material.MaterialSchemaNetChangedDialogRegistry;
import com.bytedance.android.ug.legacy.material.MaterialSchemaXFeedDialogRegistry;
import com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameDialogTrigger;
import com.bytedance.android.ug.legacy.userdialog.RecallPersonalRecommendDialogInterceptImpl;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.page.InterestSelectionRegistry;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.jedi.ext.adapter.ExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideRegistry;
import com.ss.android.ugc.aweme.account.business.popview.LoginGuideColdLaunchRegistry;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountGuideBindPhoneTask;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountUnbindSafePhoneTask;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginColdBootRegistry;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginNetChangeRegistry;
import com.ss.android.ugc.aweme.account.credential.pop.ProfileCredentialPopRegistry;
import com.ss.android.ugc.aweme.account.credential.pop.ProfileCredentialPopRegistryAfterOnce;
import com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask;
import com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask;
import com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneTrigger;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.backflow.clipboard.SearchBackFlowClipboardPermissionTrigger;
import com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackbarTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyGeneralBubbleTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyMallBubbleTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyRecommendBubbleTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbySearchBubbleTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyShopBubbleTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyGeneralBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyMainActivityResumeTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyMallBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyRecommendBubbleTrigger;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyShopBubbleTrigger;
import com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2RecommendTrigger;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentFusionObdDialog;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentFusionTransPopTrigger;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentTransBrowseGuideTask;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.RebuildCloseFriendTask;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.enter.CloseFriendMarkNoticeInviteTask;
import com.ss.android.ugc.aweme.closefriends.popview.CloseFriendsFeedTrigger;
import com.ss.android.ugc.aweme.closefriends.widget.FamiliarCloseFriendsGuideDialog;
import com.ss.android.ugc.aweme.closefriends.widget.FamiliarCloseFriendsGuideDialogController;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopViewTrigger;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager;
import com.ss.android.ugc.aweme.comment.experiment.CommentScreenshotSettings;
import com.ss.android.ugc.aweme.comment.experiment.FeedQuickCommentExperiment;
import com.ss.android.ugc.aweme.comment.experiment.ScreenshotGuideConfig;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.popview.OnCommentListShowTrigger;
import com.ss.android.ugc.aweme.comment.popview.OnEnterImageFlowTrigger;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.trigger.CommentListHiddenTrigger;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.LittleBellGuideDialog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.ElderModeDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.teenrecommend.FirstTimeTeenRecommendTrigger;
import com.ss.android.ugc.aweme.compliance.protection.teenrecommend.TeenRecommendFirstTimeDialog;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseForceTrigger;
import com.ss.android.ugc.aweme.contact.popview.UpLoadBindDialogTask;
import com.ss.android.ugc.aweme.deeplink.ab.MaterialAbLynxDialogAppForegroundRegistry;
import com.ss.android.ugc.aweme.deeplink.ab.MaterialAbLynxDialogColdBootRegistry;
import com.ss.android.ugc.aweme.detail.popview.DetailFeedPopViewTrigger;
import com.ss.android.ugc.aweme.detail.popview.EnterSelfDetailPageTrigger;
import com.ss.android.ugc.aweme.detail.popview.PushGuidePopViewAsyncTask;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTask;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.DyliteAssistantPopViewTrigger;
import com.ss.android.ugc.aweme.dylite_homepage_setting.dialog.DyLiteHomePageLuckyBagDialogTask;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.experiment.CommentPopViewFrequencySettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.pop.NoticePushGuideDialogRegistry;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFeedPageSelected;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFriendTabTrigger;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarPopViewTrigger;
import com.ss.android.ugc.aweme.feed.collect.CollectGuideTrigger;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceTrigger;
import com.ss.android.ugc.aweme.feed.guide.followlist.FollowListShowTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeNoticePopupTask;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeNoticeToastTask;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ui.MultiDeviceResumeNoticeTrigger;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideTrigger;
import com.ss.android.ugc.aweme.feed.pin_tab.PinTopTabSnackBar;
import com.ss.android.ugc.aweme.feed.pin_tab.popview.PinTopTabSnackBarTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.popview.AntiAddictionPopViewTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.dialog.FeedAutoNextEnablePromptDialogFragment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.popview.ShowFeedAutoNextPromptTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide.AutoPlayDisableGuideTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide.AutoPlayEnableGuideTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.keva.KeyboardControlKeva;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.popview.ShowKeyboardControllerGuideTrigger;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.view.KeyboardControllerGuideLayout;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.feed.recommend.popview.FamiliarRecommendSuccessTrigger;
import com.ss.android.ugc.aweme.feed.recommend.popview.FansRecommendVisibilitySnackBarTask;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupWindow;
import com.ss.android.ugc.aweme.feed.screenshot_panel.register.ScreenshotPanelPopViewTrigger;
import com.ss.android.ugc.aweme.feed.share.long_click.CommentLongClickReverse;
import com.ss.android.ugc.aweme.feed.trigger.FeedFollowTrigger;
import com.ss.android.ugc.aweme.feed.trigger.FeedSlideTrigger;
import com.ss.android.ugc.aweme.feed.ui.seekbar.popview.VRDetailDoubleClickTrigger;
import com.ss.android.ugc.aweme.feed.ui.seekbar.popview.VRDetailSwipeLeftTrigger;
import com.ss.android.ugc.aweme.feed.utils.ProfileCollectGuideHelper;
import com.ss.android.ugc.aweme.feed.vr.detail.guide.VRDetailHeadPoseGuideTrigger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.friendlist.FriendListPrivateHintDialogFragment;
import com.ss.android.ugc.aweme.friends.trigger.FriendsListPageSelectedTrigger;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.ChallengeTaskPublishTask;
import com.ss.android.ugc.aweme.goldbooster.popup.LostUserBigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster_api.popup.AppStayTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.BigRedPacketCompensateTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.EcommerceVideoTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.GoldBoosterTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.LongLinkTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.RedPacketVideoTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.SignInCompensateTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.VideoPlayTrigger;
import com.ss.android.ugc.aweme.guide.edgeleftslideguide.EdgeLeftSlideTrigger;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePagePinTopTrigger;
import com.ss.android.ugc.aweme.homepage.caption.popview.HomePageCaptionTrigger;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.trigger.CommonSubscribePanelPopViewTrigger;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideTrigger;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CModeGuideDialog;
import com.ss.android.ugc.aweme.im.b2c.dialog.ServiceGuideDialog3;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDiskCleanDialogSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.GifSearchHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.sdk.notification.trigger.XrLowPopViewRegistry;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.setting.EnableImGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.view.ImDiskCleanActivity;
import com.ss.android.ugc.aweme.im.service.AbsFrequencyControl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.popview.MessagePopViewTrigger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.manager.trigger.InnerPushLowPopViewRegistry;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.main.BackToHomepageTrigger;
import com.ss.android.ugc.aweme.main.MainPopViewTrigger;
import com.ss.android.ugc.aweme.main.guide.shoot.ShootTrigger;
import com.ss.android.ugc.aweme.main.guidemanager.AIGCDraftRestoreTask;
import com.ss.android.ugc.aweme.main.guidemanager.LuckyBagGuideTask;
import com.ss.android.ugc.aweme.main.guidemanager.RestoreCheckPointTask;
import com.ss.android.ugc.aweme.main.guidemanager.SplashAdKeva;
import com.ss.android.ugc.aweme.main.guidemanager.SplashAdPopViewManager;
import com.ss.android.ugc.aweme.main.guidemanager.SplashAdTask;
import com.ss.android.ugc.aweme.main.guidemanager.VcdRelationHomeDialogTask;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.UndertakingTrigger;
import com.ss.android.ugc.aweme.main.manager.VolumeChangeTrigger;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.message.widget.popview.AfterSharePushGuideRegistry;
import com.ss.android.ugc.aweme.message.widget.popview.FoldGroupDialogTask;
import com.ss.android.ugc.aweme.message.widget.popview.MessagePushGuideDialogRegistry;
import com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideCenterDialogRegistry;
import com.ss.android.ugc.aweme.message.widget.popview.NoticePushGuideRegistryFullScreenDS;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTrigger;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.common.vc.popup.AnchorPopupGuideTrigger;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.popview.FeedRedPacketOpenTrigger;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.ProfileCollectSubTabChangeTrigger;
import com.ss.android.ugc.aweme.profile.ProfileEditPageTrigger;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.ProfilePopViewTriggerAfterOnce;
import com.ss.android.ugc.aweme.profile.ProfileScreenShotTrigger;
import com.ss.android.ugc.aweme.profile.UserProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryDiamondGuideTask;
import com.ss.android.ugc.aweme.profile.clonex.CloneXGuideChangeAvatarSheetFragment;
import com.ss.android.ugc.aweme.profile.clonex.CloneXGuideChangeAvatarTrigger;
import com.ss.android.ugc.aweme.profile.guide.OtherProfilePopViewTrigger;
import com.ss.android.ugc.aweme.profile.guide.enter.OtherProfileLoginGuideRegistry;
import com.ss.android.ugc.aweme.profile.guide.flow.OptProfileEditGuideFillFlow;
import com.ss.android.ugc.aweme.profile.guide.flow.ProfileGuideFillFlowTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.HomePageBottomToast;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.moment.bubble.MomentTabBubbleManager;
import com.ss.android.ugc.aweme.profile.moment.bubble.MomentTabBubbleUtils;
import com.ss.android.ugc.aweme.profile.moment.bubble.MomentTabTrigger;
import com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterGuideTrigger;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.popview.OtherProfileFollowPopViewTrigger;
import com.ss.android.ugc.aweme.profile.tab.collectbubble.CollectOpenPopViewTrigger;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabKevaUtil;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabPopTrigger;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectBottomBatchManageTask;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavBottomBatchManageTask;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileFavTabVisibleTrigger;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.profile.widgets.popview.CompleteProfileV2Task;
import com.ss.android.ugc.aweme.profile.widgets.popview.ContactAndLocationAuthTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.FeelGoodV2PopViewTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.HtsEasyAccountSwitchBubbleTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.HtsEasyAccountSwitchDialogTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.ProfileAuthAndInfoGuideTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.ProfileTipTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.SurveyDeterminedPopViewTask;
import com.ss.android.ugc.aweme.profile.widgets.popview.UniqueIdTask;
import com.ss.android.ugc.aweme.recall.IRecallPersonalRecommendDialogInterceptService;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendDialog;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendScene;
import com.ss.android.ugc.aweme.recall.RecallPersonalRecommendStrategy;
import com.ss.android.ugc.aweme.recall.dynamic.RPEDialogCompatDynamicAB;
import com.ss.android.ugc.aweme.recuser.config.RecommendType;
import com.ss.android.ugc.aweme.recuser.core.popview.HorizontalRecUserFollowPopViewTrigger;
import com.ss.android.ugc.aweme.recuser.core.popview.VerticalRecUserFollowPopViewTrigger;
import com.ss.android.ugc.aweme.school.campus2023.popview.CampusFuncCardDialogTask;
import com.ss.android.ugc.aweme.school.campus2023.popview.trigger.CampusCertificationTrigger;
import com.ss.android.ugc.aweme.school.campus2023.popview.trigger.CampusDetailPopViewTrigger;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.services.external.legacy.IAvatarDecoHintManager;
import com.ss.android.ugc.aweme.services.external.model.IAvVideoPublishEditModelService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import com.ss.android.ugc.aweme.share.popview.AfterPublishAuthGuideTask;
import com.ss.android.ugc.aweme.share.popview.CreationShareCommentToStoryPublishDialog;
import com.ss.android.ugc.aweme.share.popview.FansToolsDialogTask;
import com.ss.android.ugc.aweme.share.popview.IMShareDialogRegistryKt;
import com.ss.android.ugc.aweme.share.popview.PrivatePopTask;
import com.ss.android.ugc.aweme.share.popview.PublishSuccessPopViewUtils;
import com.ss.android.ugc.aweme.share.popview.PushPermissionUseUgRegistry;
import com.ss.android.ugc.aweme.share.popview.StoryFlowPublishSnackBarTask;
import com.ss.android.ugc.aweme.share.popview.UserMaterialAuthTask;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MatchDonateResult;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.popview.SideBarEntryAnimTrigger;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideManager;
import com.ss.android.ugc.aweme.social.relation.mate.ProfileMateEntranceGuideRegistryKt$delayAndSetResult$1;
import com.ss.android.ugc.aweme.social.relation.storytab.ui.StoryTabBubbleTask;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.task.ui.WidgetIncentiveDialogTrigger;
import com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService;
import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelDialogFragment;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelTrigger;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.popview.UpdateDialogTrigger;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.campaign.coin.task.digg.AfterPublishSharePanelTask;
import com.ss.android.ugc.campaign.popup.gold.NormalGoldPopupTask;
import com.ss.android.ugc.campaign.popup.gold.NormalGoldTrigger;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeGuidePopover;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeGuidePopoverTrigger;
import com.ss.android.ugc.incentive_social.socialgold.ShareGuidePopoverTrigger;
import com.ss.android.ugc.push.permission_dialog.popview.AfterCommentPushGuideRegistry;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS64S1000000_13;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PopViewManager {
    public static final PopViewManager LIZ = new PopViewManager();

    @JvmStatic
    public static final void addRegistry() {
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dj
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FansRecommendVisibilityIconGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarRecommendSuccessTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.11FV
                    public C2253531D2e b;

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FansRecommendVisibilityGuideManager fansRecommendVisibilityGuideManager = FansRecommendVisibilityGuideManager.LIZ;
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        fansRecommendVisibilityGuideManager.getClass();
                        return FansRecommendVisibilityGuideManager.LJFF(fragmentActivityLIZJ, null);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Aweme aweme;
                        String aid;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FamiliarRecommendSuccessTrigger familiarRecommendSuccessTrigger = FamiliarRecommendSuccessTrigger.LIZ;
                        familiarRecommendSuccessTrigger.getClass();
                        C2253531D2e c2253531D2e = (C2253531D2e) PopViewManager.LIZLLL(C0LNW.LIZ(familiarRecommendSuccessTrigger));
                        this.b = c2253531D2e;
                        if (c2253531D2e != null && c2253531D2e.LJIIJ) {
                            FansRecommendVisibilityGuideManager.LIZ.getClass();
                            if (!FansRecommendVisibilityGuideManager.LIZ()) {
                                FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilityIconGuideTask fail: guideCommonCondition");
                                return false;
                            }
                            if (ABManager.getInstance().getBooleanValue(true, "guide_high_fans_user_open_fans_visibility", 31744, false) && !C1D3J.LJII.LIZIZ()) {
                                FansRecommendVisibilityGuideManager.LIZJ("isModifyIcon true: debug");
                                return false;
                            }
                            C2253531D2e c2253531D2e2 = this.b;
                            Aweme aweme2 = null;
                            if (c2253531D2e2 != null) {
                                aweme2 = c2253531D2e2.LIZ;
                            }
                            if (!FansRecommendVisibilityGuideManager.LIZIZ(aweme2)) {
                                FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilityIconGuideTask fail: isShowEducationTextAweme");
                                return false;
                            }
                            C2253531D2e c2253531D2e3 = this.b;
                            if (c2253531D2e3 != null && (aweme = c2253531D2e3.LIZ) != null && (aid = aweme.getAid()) != null && aid.length() != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("removeShowEducationTextAweme:");
                                sb.append(aid);
                                FansRecommendVisibilityGuideManager.LIZJ(StringBuilderCache.release(sb));
                                FansRecommendVisibilityGuideManager.LIZIZ.remove(aid);
                            }
                            return true;
                        }
                        FansRecommendVisibilityGuideManager.LIZ.getClass();
                        FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilityIconGuideTask fail: 非点击路径 1 标签");
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.119R
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RebuildCloseFriendRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CloseFriendsFeedTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new RebuildCloseFriendTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tp
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImageFilterPanelRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ImageFilterPanelTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<ImageFilterPanelDialogFragment>() { // from class: X.0dqz
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentManager supportFragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Bundle bundle = (Bundle) PopViewManager.LIZLLL("ImageFilterPanelTrigger");
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        ImageFilterPanelDialogFragment imageFilterPanelDialogFragment = new ImageFilterPanelDialogFragment();
                        imageFilterPanelDialogFragment.setArguments(bundle);
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                            imageFilterPanelDialogFragment.show(supportFragmentManager, "ImageFilterPanelDialogFragment");
                        }
                        return imageFilterPanelDialogFragment;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CI
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CouponGotDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.11FF
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
                        if (PopViewManager.LIZLLL("CouponGotDialogRegistry") == null) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        AbsActivity absActivityLIZIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
                        CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) PopViewManager.LIZLLL("CouponGotDialogRegistry");
                        if (createBaseAwemeResponse != null && (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) != null) {
                            C11FI r = new Runnable() { // from class: X.11FI
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                }
                            };
                            Intrinsics.checkNotNullParameter(r, "r");
                            return PublishSuccessPopViewUtils.LJFF().showCouponGotDialogIfAvailable(absActivityLIZIZ, createBaseAwemeResponse, r);
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(MaterialAbLynxDialogAppForegroundRegistry.LIZ);
        LJIIJ(InterestSelectionRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cg
            public static final C0X5J LIZIZ = new C0X5J();
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final VRDetailHeadPoseGuideTrigger LIZLLL = VRDetailHeadPoseGuideTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "VRDetailHeadPoseGuidePopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(C19507211Dn.LIZ);
        LJIIJ(MessagePushGuideDialogRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tA
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CardEntryDiamondGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 3300;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new CardEntryDiamondGuideTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tJ
            public static final ProfileScreenShotTrigger LIZIZ = ProfileScreenShotTrigger.LIZ;
            public static final C11ED LIZJ = C11ED.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ShareProfileLinkSnackbarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 5000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ShareProfileLinkSnackbarTask();
            }
        });
        LJIIJ(NoticePushGuideDialogRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dk
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MuteDialogVolumeClickRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return VolumeChangeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824012aZ<DuxBasicPanel>() { // from class: X.19Dv
                    public static boolean LJFF() {
                        boolean z = C2236151CXi.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mute guide experiment open: ");
                        sb.append(z);
                        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
                        return z;
                    }

                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return LJFF();
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (LJFF()) {
                            C549160LYx.LIZ(this, true);
                        } else {
                            C549160LYx.LIZ(this, false);
                        }
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        C523701uC c523701uC = new C523701uC(fragmentActivityLIZJ);
                        if (!C21546719Dy.LIZ) {
                            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                            final DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivityLIZJ, 0);
                            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(fragmentActivityLIZJ, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(c523701uC, 4686);
                            ACListenerS40S0100000_2 aCListenerS40S0100000_22 = new ACListenerS40S0100000_2(c523701uC, 4687);
                            duxInfoPanelDoubleBtnActionView.configLeftBtn("拒绝", aCListenerS40S0100000_2);
                            duxInfoPanelDoubleBtnActionView.configRightBtn("去设置", aCListenerS40S0100000_22);
                            duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DuxUnitExtensionKt.dp2px(55), DuxUnitExtensionKt.dp2px(45));
                            layoutParams.gravity = 17;
                            layoutParams.setMargins(0, DuxUnitExtensionKt.dp2px(36), 0, DuxUnitExtensionKt.dp2px(32));
                            duxInfoPanelView.getTopImgView().setImageResource(R.drawable.__res_0x7f082ed9);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxInfoPanelView.getTopImgView(), layoutParams);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c523701uC.LIZJ);
                            lightenImageRequestBuilderLoad.autoPlayAnimations(false);
                            lightenImageRequestBuilderLoad.intoImageView(duxInfoPanelView.getTopImgView());
                            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.19Dw
                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onFailed(Uri uri, View view, Throwable th) {
                                    duxInfoPanelView.getTopImgView().setImageResource(R.drawable.__res_0x7f082ede);
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, final Animatable animatable) {
                                    TimonTransmit.android_view_View_postDelayed(duxInfoPanelView.getTopImgView(), new Runnable() { // from class: X.19Dx
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Animatable animatable2 = animatable;
                                            if (animatable2 != null) {
                                                animatable2.start();
                                            }
                                        }
                                    }, 800L);
                                }
                            });
                            duxInfoPanelView.setTitle(c523701uC.LIZLLL);
                            duxInfoPanelView.setDesc(c523701uC.LJ);
                            builder.content(duxInfoPanelView);
                            builder.allowHeaderFloating(true);
                            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivityLIZJ, new ACListenerS40S0100000_2(c523701uC, 4688), null, false, false, 28, null);
                            basicPanelDefaultHeader.LJII.setContentDescription(basicPanelDefaultHeader.LIZ.getResources().getString(R.string.__res_0x7f11bc0c));
                            builder.header(basicPanelDefaultHeader);
                            DuxBasicPanel duxBasicPanelBuild = builder.build();
                            c523701uC.LIZIZ = new WeakReference<>(duxBasicPanelBuild);
                            duxBasicPanelBuild.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("open_silence_mode_popup_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteDialog", "com.ss.android.ugc.aweme.mute.mutebusiness.ui.muteguide.MuteDialog", "muteDialogMobEventShow", "()V", "0");
                            Keva keva = MuteStoreUtils.LIZ;
                            MuteStoreUtils.LIZ.storeLong("mute_guide_show_time", System.currentTimeMillis());
                            C21546719Dy.LIZ = true;
                        }
                        return c523701uC.LIZ();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r9) {
                        /*
                            Method dump skipped, instructions count: 262
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21546419Dv.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bw
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "DyLiteHomePageLuckyBagDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 380;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new DyLiteHomePageLuckyBagDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cm
            public static final ActivityPopupTask LIZIZ;
            public static final RedPacketVideoTrigger LIZJ;
            public static final C19822912aO LIZLLL;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupRedVideoRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }

            static {
                ActivityPopupTask activityPopupTask = new ActivityPopupTask();
                activityPopupTask.e = new C1143390fkc() { // from class: X.0fkb
                    @Override // X.InterfaceC1143300fkT
                    public final void onShow(DialogInterface dialogInterface) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                    }

                    @Override // X.InterfaceC1143300fkT
                    public final void onDismiss(DialogInterface dialogInterface) {
                        C1143210fkK c1143210fkK = C1143070fk6.LIZIZ;
                        if (c1143210fkK != null && c1143210fkK.LJJII) {
                            return;
                        }
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                    }
                };
                LIZIZ = activityPopupTask;
                LIZJ = RedPacketVideoTrigger.LIZ;
                LIZLLL = C19822912aO.LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DH
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UndertakingBargainStartupDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return UndertakingTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                BargainStartupDialogTask.h.getClass();
                return BargainStartupDialogTask.i.getValue();
            }
        });
        LJIIJ(MaterialSchemaColdBootDialogRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CW
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "TabPopGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return TabPopGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C0XY6();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cj
            public static final C0LZ0 LIZIZ = new C0LZ0();
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final VRDetailSwipeLeftTrigger LIZLLL = VRDetailSwipeLeftTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "VRDetailSwipeLeftPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ce
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImageFlowSaveImage";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnEnterImageFlowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<InterfaceC856300Xbl>() { // from class: X.0dhO
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        final Fragment fragmentFindFragmentByTag = fragmentActivityLIZJ.getSupportFragmentManager().findFragmentByTag("comment_feed_page");
                        final C1064550dhS c1064550dhS = new C1064550dhS((ViewStub) fragmentActivityLIZJ.findViewById(R.id.d___res_0x7f0a2022));
                        c1064550dhS.LJ();
                        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.0dhN
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r3 = this;
                                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentFeedCacheLeakageExp.LIZ
                                    java.lang.Object r0 = r0.getValue()
                                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                                    boolean r0 = r0.booleanValue()
                                    if (r0 == 0) goto L43
                                    androidx.fragment.app.Fragment r1 = r1
                                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment
                                    if (r0 == 0) goto L43
                                    java.lang.Class<X.0cy3> r0 = X.InterfaceC1036400cy3.class
                                    X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r1)
                                    X.0cy3 r0 = (X.InterfaceC1036400cy3) r0
                                L1c:
                                    r2 = 0
                                    if (r0 == 0) goto L42
                                    int r0 = r0.LJII()
                                    if (r0 != 0) goto L42
                                    X.0dhS r0 = r3
                                    com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView r1 = r0.f
                                    if (r1 == 0) goto L3d
                                    r1.cancelAnimation()
                                    androidx.constraintlayout.widget.ConstraintLayout r0 = r0.d
                                    if (r0 == 0) goto L35
                                    r0.setVisibility(r2)
                                L35:
                                    r1.playAnimation()
                                    java.lang.String r0 = "CommentFeed#save image guide: play anim"
                                    X.C1053000dOp.LJI(r0)
                                L3d:
                                    java.lang.String r0 = "comment_feed_save_image_guide"
                                    X.C1061020dbl.LIZIZ(r0)
                                L42:
                                    return
                                L43:
                                    java.lang.Class<X.0cy3> r1 = X.InterfaceC1036400cy3.class
                                    androidx.fragment.app.FragmentActivity r0 = r2
                                    X.0WaA r0 = X.C1056400dUJ.LIZ(r1, r0)
                                    X.0cy3 r0 = (X.InterfaceC1036400cy3) r0
                                    goto L1c
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1064500dhN.run():void");
                            }
                        }, PageSessionHandleDelay.DEFAULT);
                        return c1064550dhS;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        OnEnterImageFlowTrigger onEnterImageFlowTrigger = OnEnterImageFlowTrigger.LIZ;
                        onEnterImageFlowTrigger.getClass();
                        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(onEnterImageFlowTrigger));
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        return Intrinsics.areEqual(bundle.getString("trigger_from"), "ImageFlowSaveImage");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CV
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ChallengeTaskPublishRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 300;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ChallengeTaskPublishTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cq
            public static final C11DM LIZIZ = new ActivityPopupTask() { // from class: X.11DM
                @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask, X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return false;
                }
            };
            public static final VideoPlayTrigger LIZJ = VideoPlayTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupVideoPlayRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tG
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ClueCallEvaluationRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return LivePhotoEditExperiments.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return UserProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DuxPopupNotice>() { // from class: X.10a0
                    public User b;

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return EnterpriseServiceImpl.LJJJJLL().LJJIIZI(context.LIZJ(), this.b);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        BasePandaFragment basePandaFragment;
                        C10TZ c10tz;
                        Intrinsics.checkNotNullParameter(context, "context");
                        LifecycleOwner lifecycleOwner = context.LIZIZ;
                        if ((lifecycleOwner instanceof UserPandaFragment) && (basePandaFragment = (BasePandaFragment) lifecycleOwner) != null && (c10tz = basePandaFragment.f) != null) {
                            this.b = c10tz.LJIILIIL().LJIIIIZZ;
                            boolean zLJ = AdShowUtilsServiceImpl.LJI().LJ(c10tz.LJIILLIIL());
                            if (EnterpriseServiceImpl.LJJJJLL().LJIIJ(this.b) && !zLJ) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cn
            public static final ActivityPopupTask LIZIZ;
            public static final SignInCompensateTrigger LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SignInPopupCompensateTask";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }

            static {
                ActivityPopupTask activityPopupTask = new ActivityPopupTask();
                activityPopupTask.i = true;
                LIZIZ = activityPopupTask;
                LIZJ = SignInCompensateTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DK
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RemindBindPhoneDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 140;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return RemindBindPhoneTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new RemindBindPhoneDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10u2
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ServiceGuideDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9998;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824112aa<BottomSheetDialogFragment>() { // from class: X.0yX7
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity fragmentActivity;
                        FragmentManager supportFragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        ServiceGuideDialog3 serviceGuideDialog3 = null;
                        if (abstractC1866010yY8LIZJ != null && abstractC1866010yY8LIZJ.getActivity() != null) {
                            serviceGuideDialog3 = new ServiceGuideDialog3();
                            Activity topActivity = ActivityStack.getTopActivity();
                            if ((topActivity instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                serviceGuideDialog3.show(supportFragmentManager, "ServiceGuideDialog3");
                            }
                        }
                        return serviceGuideDialog3;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        DefaultMessageTabFlavorService.LJIJI().LIZIZ();
                        if (!LJFF(context, 9998)) {
                            return false;
                        }
                        if (C1865400yX9.LIZIZ(9998)) {
                            return true;
                        }
                        if (!C1865400yX9.LIZ()) {
                            return false;
                        }
                        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                        boolean zLIZIZ = C1750140vXF.LIZIZ();
                        boolean zLJFF = C1750140vXF.LJFF();
                        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("canShowBySync hasShowServiceGuideDialog=");
                        sb.append(zLIZIZ);
                        sb.append(" support=");
                        sb.append(zLJFF);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (zLIZIZ || !zLJFF) {
                            return false;
                        }
                        return true;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.118b
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileChangeMusicRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return CameraPositionSearchWaitTime.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C19434410tv();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tk
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "GifSearchHintDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824112aa<DialogFragment>() { // from class: X.0yX8
                    public InterfaceC1865410yXA b;

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Fragment fragment;
                        FragmentManager childFragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        LifecycleOwner lifecycleOwner = context.LIZIZ;
                        InterfaceC1865410yXA interfaceC1865410yXA = null;
                        if (!(lifecycleOwner instanceof Fragment) || (fragment = (Fragment) lifecycleOwner) == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                            return null;
                        }
                        InterfaceC1865410yXA interfaceC1865410yXA2 = this.b;
                        if (interfaceC1865410yXA2 != null) {
                            interfaceC1865410yXA = interfaceC1865410yXA2;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("gifSearchFrequencyControl");
                        }
                        interfaceC1865410yXA.LIZ();
                        GifSearchHintDialogFragment.Companion.getClass();
                        return C1848170y5M.LIZJ(childFragmentManager);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (ImEnterChatFragmentExp.LIZIZ()) {
                            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            c1736950vByLIZJ.getClass();
                            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                                IMLog.i(" in chat room by fragment not show");
                                return false;
                            }
                        }
                        if (!LJFF(context, 20000)) {
                            return false;
                        }
                        if (C1865400yX9.LIZIZ(20000)) {
                            return true;
                        }
                        AbsFrequencyControl absFrequencyControl = new AbsFrequencyControl() { // from class: X.0yRI
                            @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
                            public final int LJFF() {
                                return 4;
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
                            public final boolean LIZJ() {
                                if (!LJ()) {
                                    return false;
                                }
                                GifSearchHintDialogFragment.Companion.getClass();
                                return C1848170y5M.LIZIZ();
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.AbsFrequencyControl
                            public final boolean LIZLLL() {
                                if (!C1865400yX9.LIZ()) {
                                    return false;
                                }
                                GifSearchHintDialogFragment.Companion.getClass();
                                return C1848170y5M.LIZ();
                            }
                        };
                        this.b = absFrequencyControl;
                        return absFrequencyControl.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(MaterialSchemaXFeedDialogRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cx
            public static final C19507811Dt LIZIZ = new AbstractC19823812aX<DialogFragment>() { // from class: X.11Dt
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return false;
                }

                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) {
                    FragmentManager supportFragmentManager;
                    Intrinsics.checkNotNullParameter(context, "context");
                    FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                    if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                        C698402hH.LIZ();
                        FeedAutoNextEnablePromptDialogFragment.Companion.getClass();
                        return C1671940tV7.LIZ(supportFragmentManager, "video_play");
                    }
                    ALog.w("ShowFeedAutoNextPromptTask", "host activity is not FragmentActivity");
                    return null;
                }
            };
            public static final ShowFeedAutoNextPromptTrigger LIZJ = ShowFeedAutoNextPromptTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ShowFeedAutoNextPromptRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tl
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentTransMateObdRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MomentFusionTransPopTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.10tx
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C118W.LIZIZ.LJII();
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Fragment fragmentLJ = context.LJ();
                        if (fragmentLJ == null) {
                            return null;
                        }
                        return C118W.LIZIZ.LIZLLL(fragmentLJ, AFLambdaS336S0000000_38.get$arr$(139), AFLambdaS336S0000000_38.get$arr$(140));
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MessagePushGuideDialogRegistryDS";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19823312aS.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C20537415Ht();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CY
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "WelfareDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.16EV
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null) {
                            return false;
                        }
                        return c16exLIZLLL.LJI instanceof CreateAwemeResponse;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        AbsActivity absActivityLIZIZ;
                        CreateAwemeResponse createAwemeResponse;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        MatchDonateResult matchDonateResult = null;
                        if (c16exLIZLLL == null || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null) {
                            return null;
                        }
                        ToolsDetailService toolsDetailServiceLJJIJIIJI = ToolsDetailServiceImpl.LJJIJIIJI();
                        String str = c16exLIZLLL.LJIILJJIL;
                        CreateBaseAwemeResponse createBaseAwemeResponse = c16exLIZLLL.LJI;
                        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
                            matchDonateResult = createAwemeResponse.matchDonateResult;
                        }
                        return toolsDetailServiceLJJIJIIJI.LJIILLIIL(absActivityLIZIZ, str, matchDonateResult);
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dd
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UserMaterialAuthRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return ReportExperiment.REPORT_RANDOM_MAX;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new UserMaterialAuthTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bz
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "TopUserBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return LivePhotoEditExperiments.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<BubblePopupWindow>() { // from class: X.11Do
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        View view;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C19507411Dp c19507411Dp = C19507411Dp.LIZIZ;
                        final FragmentActivity activity = context.LIZJ();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                        c19507411Dp.getClass();
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        WeakReference<View> weakReference = C19507411Dp.LIZLLL;
                        if (weakReference != null && (view = weakReference.get()) != null) {
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601d2);
                            BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
                            if (C19507411Dp.LJ) {
                                bubblePopupWindow.LJIIJJI(R.string.__res_0x7f118410);
                            } else {
                                bubblePopupWindow.LJIIJJI(R.string.__res_0x7f118418);
                            }
                            bubblePopupWindow.LIZJ.setTextSize(1, 13);
                            bubblePopupWindow.LJIILJJIL(UnitUtils.dp2px(181.0d), UnitUtils.dp2px(50.0d));
                            int iLIZ = C19304310Xm.LIZ(UnitUtils.dp2px(181.0d), view);
                            bubblePopupWindow.LJI = iLIZ;
                            bubblePopupWindow.LJIIJ = -iLIZ;
                            bubblePopupWindow.LJIIJJI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            BubbleLayout bubbleLayout = bubblePopupWindow.LIZ;
                            if (bubbleLayout != null) {
                                bubbleLayout.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                            }
                            bubblePopupWindow.LJIIZILJ = 200L;
                            bubblePopupWindow.LJIILIIL(false);
                            bubblePopupWindow.LJIJ = 200L;
                            bubblePopupWindow.LJIILJJIL = 0L;
                            bubblePopupWindow.setOutsideTouchable(true);
                            bubblePopupWindow.setFocusable(true);
                            bubblePopupWindow.setClippingEnabled(true);
                            bubblePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.11Dq
                                @Override // android.widget.PopupWindow.OnDismissListener
                                public final void onDismiss() {
                                    Activity activity2 = activity;
                                    if (activity2 instanceof FragmentActivity) {
                                        C202386140v c202386140vLIZ = C2255108lm.LIZ((FragmentActivity) activity2);
                                        c202386140vLIZ.l.setValue(2);
                                        c202386140vLIZ.k = false;
                                    }
                                    C19507411Dp.LIZIZ.LIZ = null;
                                    C19507411Dp.LIZLLL = null;
                                }
                            });
                            bubblePopupWindow.LJIILLIIL(0.0f, 80, view, true, false);
                            if (bubblePopupWindow.isShowing()) {
                                c19507411Dp.LIZ = new WeakReference<>(bubblePopupWindow);
                                C202386140v c202386140vLIZ = C2255108lm.LIZ(activity);
                                c202386140vLIZ.l.setValue(1);
                                c202386140vLIZ.k = true;
                            }
                            return bubblePopupWindow;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!PopViewManager.LJI(FollowListShowTrigger.LIZ).isEmpty()) {
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() there is pop showing");
                            return false;
                        }
                        AnonymousClass1435.LIZ.getClass();
                        Keva keva = AnonymousClass1435.LIZIZ;
                        if (keva == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mKeva");
                            keva = null;
                        }
                        if (!(!keva.getBoolean("edit_guide_has_shown", false))) {
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() couldShowEditGuide false");
                            return false;
                        }
                        if (HomepageCommonService.LJII().LJJI()) {
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() mainTabStripBubble is showing");
                            return false;
                        }
                        if (HomepageDetailService.LIZ().LJIILJJIL()) {
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() homeBubble is showing");
                            return false;
                        }
                        if (InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing()) {
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() isInnerPushShowing");
                            return false;
                        }
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        Intrinsics.checkNotNull(fragmentActivityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        Boolean value = C2255108lm.LIZ(fragmentActivityLIZJ).b.getValue();
                        if (value != null && value.booleanValue()) {
                            if (C2397141Ilx.LIZIZ.LJIIL()) {
                                return true;
                            }
                            CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() is not in FollowTab");
                            return false;
                        }
                        CrashlyticsWrapper.log("TopUserBubbleTask", "canShowBySync() skyLightShowing false");
                        return false;
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FollowListShowTrigger.LIZ;
            }
        });
        LJIIJ(C19504711Co.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t0
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileFollowGuideFillFlowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 15000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OtherProfileFollowPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                String str;
                String uid;
                boolean z;
                User user;
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                C10YT c10yt = (C10YT) PopViewManager.LIZLLL("key_familiar_scene_popview_trigger_params");
                if (c10yt == null || (str = c10yt.LIZJ) == null) {
                    str = "";
                }
                C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
                C10YT c10yt2 = (C10YT) PopViewManager.LIZLLL("key_familiar_scene_popview_trigger_params");
                if (c10yt2 != null && (user = c10yt2.LIZIZ) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                if (c381700Er7.LJIIJ(uid) && C19311110a2.LIZIZ((C10YT) PopViewManager.LIZLLL("key_familiar_scene_popview_trigger_params"))) {
                    z = true;
                } else {
                    z = false;
                }
                return c19512111Fk.getFamiliarProfileGuideFillFlowTask("acquaintance_profile_after_follow", str, "follow_in_othershomepage", z);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bi
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "DyliteAssistantPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return DyliteAssistantPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new DyliteAssistantPopViewTask();
            }
        });
        LJIIJ(new NoticePushGuideRegistryFullScreenDS());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10ty
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "VcdRelationHomeDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 600;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new VcdRelationHomeDialogTask();
            }
        });
        LJIIJ(new MaterialSchemaNetChangedDialogRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.119Q
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RestoreCheckPointRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 450;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new RestoreCheckPointTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.118Z
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MateObdPublishDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C118X();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tV
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FeelGoodV2Registry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 2099;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new FeelGoodV2PopViewTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bu
            public static final int LIZIZ;
            public static final String LIZJ;
            public static final C1143270fkQ LIZLLL;
            public static final EnterHomeTrigger LJ;
            public static final C19822912aO LJFF;

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LJFF;
            }

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LJ;
            }

            /* JADX WARN: Type inference failed for: r0v8, types: [X.0fkQ] */
            static {
                int i;
                Boolean boolLIZ = ((C1103230ehq) IntelligentPopupExperiment.LIZIZ.getValue()).LIZ();
                if (boolLIZ != null && boolLIZ.booleanValue()) {
                    i = 303;
                } else {
                    i = 410;
                }
                LIZIZ = i;
                LIZJ = "LuckyCatPopupColdLaunchRegistry";
                LIZLLL = new ActivityPopupTask() { // from class: X.0fkQ
                    {
                        C1143070fk6.LIZJ = "launch";
                    }

                    @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask, X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        super.showPopView(context, wrapper);
                    }
                };
                LJ = EnterHomeTrigger.LIZ;
                LJFF = C19822912aO.LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cs
            public final NormalGoldPopupTask LIZ = new NormalGoldPopupTask();
            public final NormalGoldTrigger LIZIZ = NormalGoldTrigger.LIZ;
            public final C19822912aO LIZJ = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NormalGoldRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return this.LIZIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cc
            public static final C1079000e4l LIZIZ = new AbstractC19823812aX<View>() { // from class: X.0e4l
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) throws Throwable {
                    String string;
                    TextView textView;
                    int i;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Pair pair = (Pair) PopViewManager.LIZLLL("PinchEntranceTrigger");
                    SimpleDraweeView simpleDraweeView = null;
                    if (pair == null) {
                        return null;
                    }
                    ViewOnTouchListenerC1079020e4n viewOnTouchListenerC1079020e4n = (ViewOnTouchListenerC1079020e4n) pair.getFirst();
                    BaseBundle baseBundle = (BaseBundle) pair.getSecond();
                    if (baseBundle != null && (string = baseBundle.getString("enterFrom")) != null) {
                        int i2 = baseBundle.getInt("showMethod");
                        if (viewOnTouchListenerC1079020e4n == null) {
                            return null;
                        }
                        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            if (!viewOnTouchListenerC1079020e4n.f && !((DialogShowingManager) viewOnTouchListenerC1079020e4n.h.getValue()).isSharePanelShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079020e4n.h.getValue()).isCommentPanelShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079020e4n.h.getValue()).isLongPressLayerShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079020e4n.h.getValue()).isAnyDanmakuPanelShowing(true)) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewOnTouchListenerC1079020e4n.a), R.layout.__res_0x7f0d0854, viewOnTouchListenerC1079020e4n.c, false);
                                viewOnTouchListenerC1079020e4n.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                    simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.emy);
                                }
                                viewOnTouchListenerC1079020e4n.e = simpleDraweeView;
                                View view = viewOnTouchListenerC1079020e4n.d;
                                if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.emz)) != null) {
                                    if (Intrinsics.areEqual(string, "homepage_follow")) {
                                        i = R.string.__res_0x7f111ba2;
                                    } else {
                                        i = R.string.__res_0x7f111ba1;
                                    }
                                    textView.setText(i);
                                }
                                View view2 = viewOnTouchListenerC1079020e4n.d;
                                if (view2 != null) {
                                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, viewOnTouchListenerC1079020e4n);
                                }
                                View view3 = viewOnTouchListenerC1079020e4n.d;
                                if (view3 != null) {
                                    viewOnTouchListenerC1079020e4n.c.addView(view3);
                                    viewOnTouchListenerC1079020e4n.f = true;
                                }
                                View view4 = viewOnTouchListenerC1079020e4n.d;
                                if (view4 != null) {
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f);
                                    objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.455f, 0.03f, 0.515f, 0.955f));
                                    objectAnimatorOfFloat.setDuration(260L).start();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("res://");
                                sb.append(viewOnTouchListenerC1079020e4n.a.getPackageName());
                                sb.append('/');
                                sb.append(R.drawable.__res_0x7f0814d1);
                                Uri uri = Uri.parse(StringBuilderCache.release(sb));
                                SimpleDraweeView simpleDraweeView2 = viewOnTouchListenerC1079020e4n.e;
                                if (simpleDraweeView2 != null) {
                                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
                                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                    simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                                }
                                Keva keva = ViewOnTouchListenerC1079020e4n.j;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("key_pinch_guide_shown_");
                                sb2.append(string);
                                keva.storeBoolean(StringBuilderCache.release(sb2), true);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", string), TuplesKt.to("show_method", String.valueOf(i2))));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("double_finger_pinch_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceGuide", "com.ss.android.ugc.aweme.feed.double_column.guide.PinchEntranceGuide", "logPinchGuideShow", "(Ljava/lang/String;I)V", "0");
                            }
                        } else {
                            throw new IllegalStateException("call in main thread. ");
                        }
                    } else if (viewOnTouchListenerC1079020e4n == null) {
                        return null;
                    }
                    return viewOnTouchListenerC1079020e4n.d;
                }
            };
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final PinchEntranceTrigger LIZLLL = PinchEntranceTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PinchEntrancePopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bq
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbyMallBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return NearbyMallBubbleTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new NearbyMallBubbleTask();
            }
        });
        LJIIJ(C11BY.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CJ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ShareCommentPopRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 7500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.11FN
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Boolean boolValueOf;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL);
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        Dialog shareCommentPublishDialog = null;
                        if (c16exLIZLLL != null && awemeLIZJ != null && absActivityLIZIZ != null) {
                            IExternalService.Companion companion = IExternalService.Companion;
                            IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                            if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                                boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.needBlockPublishToast(c16exLIZLLL.LIZLLL));
                            } else {
                                boolValueOf = null;
                            }
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (shareCommentPublishDialog = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getShareCommentPublishDialog(absActivityLIZIZ, awemeLIZJ, c16exLIZLLL.LIZLLL)) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(shareCommentPublishDialog);
                            }
                        }
                        return shareCommentPublishDialog;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        String shootWay;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null) {
                            return false;
                        }
                        Object obj = c16exLIZLLL.LIZLLL;
                        Lazy lazy = CreationShareCommentToStoryPublishDialog.LIZ;
                        Boolean boolValueOf = null;
                        if (((Boolean) CreationShareCommentToStoryPublishDialog.LIZ.getValue()).booleanValue() && (obj instanceof BaseShortVideoContext)) {
                            EditReportModel editReportModel = ((BaseShortVideoContext) obj).getEditReportModel();
                            if (editReportModel != null) {
                                shootWay = editReportModel.getShootWay();
                            } else {
                                shootWay = null;
                            }
                            if (Intrinsics.areEqual(shootWay, "my_cmt_share")) {
                                return true;
                            }
                        }
                        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).modelService().videoPublishEditModelService();
                        if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                            boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.isNeedHidePublishDialog(c16exLIZLLL.LIZLLL));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ShareCommentPopRegistry isQuickShareToStoryShowCustomDialog: ");
                        sb.append(boolValueOf);
                        ALog.i("ShareCommentPopTask", StringBuilderCache.release(sb));
                        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C8
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SubAccountGuideBindPhoneRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 307;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SubAccountGuideBindPhoneTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tM
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "StoryTabBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 3800;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new StoryTabBubbleTask(500L);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10ta
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileGuideFillFlowMeTabRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 590;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ProfileGuideFillFlowTask(new AbstractC1327500kXZ() { // from class: X.0kXb
                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterFrom() {
                        return "personal_homepage";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterMethod() {
                        return "enter_homepage_guide";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getTag() {
                        return "my_tab";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final boolean canShowBySync(C112J context) {
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (ABManager.getInstance().getBooleanValue(true, "is_profile_guide_Fill_flow_me_dismiss", 31744, true)) {
                            return false;
                        }
                        Context context2 = context.LIZ;
                        if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null) {
                            return false;
                        }
                        AbstractC21647719h2.w.getClass();
                        return Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivity).j, "USER");
                    }
                });
            }
        });
        LJIIJ(new InnerPushLowPopViewRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11By
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AppForegroundSplashAdRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AppForegroundTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SplashAdTask() { // from class: X.18i9
                    @Override // X.AbstractC1022380cbR, X.InterfaceC549150LYw
                    public final long getTimeout() {
                        int i = C191500hi.LIZ;
                        return TimeUnit.SECONDS.toMillis(C191500hi.LIZ);
                    }

                    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        Lazy lazy = SplashAdPopViewManager.LIZ;
                        SplashAdPopViewManager.LIZIZ(System.currentTimeMillis(), -1L, "start_trigger", "AppForegroundSplashAdRegistry");
                        if (!C160100ce.LIZ) {
                            SplashAdPopViewManager.LIZ("AppForegroundSplashAdTask canShowBySync false: exp off");
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.main.guidemanager.SplashAdTask, X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.b = System.currentTimeMillis();
                        if (SplashAdKeva.LIZ().getBoolean("key_foreground_async_running", false)) {
                            long j = SplashAdKeva.LIZ().getLong("key_foreground_async_start_time", 0L);
                            Lazy lazy = SplashAdPopViewManager.LIZ;
                            SplashAdPopViewManager.LIZIZ(j, this.b - j, "async_task_not_end", "AppForegroundSplashAdRegistry");
                        }
                        SplashAdKeva.LIZ().storeBoolean("key_foreground_async_running", true);
                        SplashAdKeva.LIZ().storeLong("key_foreground_async_start_time", this.b);
                        Lazy lazy2 = SplashAdPopViewManager.LIZ;
                        SplashAdPopViewManager.LIZIZ(this.b, -1L, "async_task_start", "AppForegroundSplashAdRegistry");
                        super.runAsyncTask(context);
                    }

                    @Override // X.AbstractC856610XcG
                    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        if (toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
                            Disposable disposable = this.a;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            if (SplashAdKeva.LIZ().getBoolean("key_foreground_async_running", false)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                SplashAdKeva.LIZ().storeBoolean("key_foreground_async_running", false);
                                Lazy lazy = SplashAdPopViewManager.LIZ;
                                SplashAdPopViewManager.LIZIZ(jCurrentTimeMillis, jCurrentTimeMillis - this.b, "async_task_end", "AppForegroundSplashAdRegistry");
                            }
                        }
                    }
                };
            }
        });
        LJIIJ(C19432710te.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CH
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CameraWidgetPopRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return CameraPositionSearchWaitTime.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.11FE
                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Object obj;
                        boolean zLIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        boolean zHasStickerID = false;
                        if (absActivityLIZIZ == null) {
                            return false;
                        }
                        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(PublishSuccessPopViewUtils.LIZLLL());
                        if (awemeLIZJ != null) {
                            zHasStickerID = awemeLIZJ.hasStickerID();
                        }
                        if (zHasStickerID) {
                            obj = "effect";
                        } else {
                            obj = "camera";
                        }
                        if (Intrinsics.areEqual(obj, "effect") && PublishSuccessPopViewUtils.LIZ(absActivityLIZIZ, "effect")) {
                            zLIZ = true;
                        } else {
                            zLIZ = PublishSuccessPopViewUtils.LIZ(absActivityLIZIZ, "camera");
                        }
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Boolean.valueOf(zLIZ);
                        }
                        return ((Boolean) callScope.getCallResult().value).booleanValue();
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        String str;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        if (absActivityLIZIZ == null) {
                            return;
                        }
                        wrapper.LIZIZ();
                        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(PublishSuccessPopViewUtils.LIZLLL());
                        if (awemeLIZJ != null && awemeLIZJ.hasStickerID()) {
                            str = "effect";
                        } else {
                            str = "camera";
                        }
                        ((IAVCameraService) PublishSuccessPopViewUtils.LIZ.getValue()).openAddCameraWidgetPop(absActivityLIZIZ, "homepage_familiar", str, "publish");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ck
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "GoldBoosterPushGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9999;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return GoldBoosterTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C15E9();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11EA
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PushPermissionNotUgRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 3500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.11FP
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        if (absActivityLIZIZ == null) {
                            return null;
                        }
                        return C15IU.LJI(absActivityLIZIZ, 1, null);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Aweme awemeLIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || PublishSuccessPopViewUtils.LJII(awemeLIZJ) || PublishSuccessPopViewUtils.LJ(c16exLIZLLL) != null || ABManager.getInstance().getIntValue(false, "ug_uniform_push_permission_guide", 31744, 0) == 1) {
                            return false;
                        }
                        return C11FQ.LIZ(c16exLIZLLL, awemeLIZJ);
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return new C19821312a8("CouponGotDialogRegistry", "ActivityH5Registry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.118c
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentActivityH5Registry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.0XVu
                    public String a;

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String str = (String) PopViewManager.LIZLLL("MomentActivityH5Registry");
                        this.a = str;
                        if (str != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        if (this.a != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open red packaet, url: ");
                            sb.append(this.a);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            Activity topActivity = ActivityStack.getTopActivity();
                            C2249061Cth.LIZLLL();
                            C2249061Cth.LJFF.LJI(topActivity, this.a);
                            wrapper.LIZIZ();
                            return;
                        }
                        wrapper.LIZJ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bj
            public static final C1322270kP8 LIZIZ = new C1322270kP8();
            public static final ShootTrigger LIZJ = ShootTrigger.LIZ;
            public static final C11ED LIZLLL = C11ED.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ShootGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v8
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FamiliarCloseFriendsGuideDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19823312aS.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarFriendTabTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<FamiliarCloseFriendsGuideDialog>() { // from class: X.10n3
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        FamiliarCloseFriendsGuideDialog familiarCloseFriendsGuideDialog = new FamiliarCloseFriendsGuideDialog(fragmentActivityLIZJ);
                        familiarCloseFriendsGuideDialog.setTryOnceBlock(new ALambdaS869S0100000_38(context, 150));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(familiarCloseFriendsGuideDialog);
                        return familiarCloseFriendsGuideDialog;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (10000 == C216800ln.LIZ) {
                            return true;
                        }
                        Fragment fragmentLJ = context.LJ();
                        if (fragmentLJ == null) {
                            return false;
                        }
                        C2319041FjH c2319041FjH = C2319041FjH.LIZIZ;
                        if (!c2319041FjH.LJIIZILJ()) {
                            return false;
                        }
                        Lazy lazy = FamiliarCloseFriendsGuideDialogController.LIZ;
                        if (!c2319041FjH.LJIILJJIL() && AccountProxyService.get().userService().isLogin()) {
                            Keva keva = (Keva) FamiliarCloseFriendsGuideDialogController.LIZ.getValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("familiar_close_friends_guide_shown_key_");
                            sb.append(AccountProxyService.get().userService().getCurUserId());
                            if (!keva.getBoolean(StringBuilderCache.release(sb), false) && C19391710n2.LIZIZ.LJJIIZ(fragmentLJ) && C194921117s.LIZIZ.LIZIZ() <= 0) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DA
            public static final CardClickGuideTask LIZIZ = CardClickGuideTask.b;
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final CardClickGuideTrigger LIZLLL = CardClickGuideTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MLChannelCardClickGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CF
            public static final C15LK LIZIZ = new AbstractC19823812aX<Dialog>() { // from class: X.15LK
                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) {
                    Activity currentActivity;
                    Intrinsics.checkNotNullParameter(context, "context");
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    Activity currentActivity2 = appMonitor.getCurrentActivity();
                    if (currentActivity2 != null && MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentRecommendPage(currentActivity2)) {
                        if (RecallPersonalRecommendStrategy.LIZIZ().getLong("turnoff_personal_recommend", 0L) - System.currentTimeMillis() <= 0 && (currentActivity = appMonitor.getCurrentActivity()) != null) {
                            RecallPersonalRecommendDialog recallPersonalRecommendDialog = new RecallPersonalRecommendDialog(currentActivity, "homepage_hot", RecallPersonalRecommendScene.HOME_RECOMMEND_DIALOG);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(recallPersonalRecommendDialog);
                            return recallPersonalRecommendDialog;
                        }
                        return null;
                    }
                    CrashlyticsWrapper.log("RecallPersonalRecommend", "showPopView: no recommend page && no nearby page");
                    return null;
                }

                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    IRecallPersonalRecommendDialogInterceptService iRecallPersonalRecommendDialogInterceptServiceLIZ;
                    Activity currentActivity;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecallPersonalRecommendDialogInterceptService.class, false);
                    if (serviceFromMap != null) {
                        iRecallPersonalRecommendDialogInterceptServiceLIZ = (IRecallPersonalRecommendDialogInterceptService) serviceFromMap;
                    } else {
                        iRecallPersonalRecommendDialogInterceptServiceLIZ = RecallPersonalRecommendDialogInterceptImpl.LIZ();
                    }
                    if ((iRecallPersonalRecommendDialogInterceptServiceLIZ != null && !iRecallPersonalRecommendDialogInterceptServiceLIZ.canShowBySync(context)) || RPEDialogCompatDynamicAB.LIZ() || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null || !MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentRecommendPage(currentActivity)) {
                        return false;
                    }
                    Lazy lazy = RecallPersonalRecommendStrategy.LIZ;
                    if (!RecallPersonalRecommendStrategy.LIZJ(RecallPersonalRecommendScene.HOME_RECOMMEND_DIALOG)) {
                        return false;
                    }
                    return true;
                }
            };
            public static final EnterHomeTrigger LIZJ = EnterHomeTrigger.LIZ;
            public static final C11ED LIZLLL = C11ED.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RecallPersonalRecommendDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 310;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C3
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FamiliarExtensionsTipsPopupWindowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.11Dw
                    public static CornerExtensionsView LJFF(C112J c112j) {
                        LifecycleOwner lifecycleOwner = c112j.LIZIZ;
                        if (!(lifecycleOwner instanceof InterfaceC1025670cgk)) {
                            return null;
                        }
                        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                        View view = ((Fragment) lifecycleOwner).getView();
                        if (view == null) {
                            return null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.on1);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.on1);
                            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof CornerExtensionsView)) {
                                return null;
                            }
                            return (CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h9d);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() != 0) {
                            return null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h9d);
                        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof CornerExtensionsView)) {
                            return null;
                        }
                        return (CornerExtensionsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        String strLIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (20000 == C216800ln.LIZ) {
                            return true;
                        }
                        CornerExtensionsView cornerExtensionsViewLJFF = LJFF(context);
                        View iconView = null;
                        if (cornerExtensionsViewLJFF != null) {
                            iconView = cornerExtensionsViewLJFF.getIconView();
                        }
                        boolean zIsEmpty = PopViewManager.LJI(FamiliarFeedPageSelected.LIZ).isEmpty();
                        C11F6.a.getClass();
                        if (!C11F6.b) {
                            Keva keva = C19508211Dx.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tip_window_has_shown_");
                            sb.append(AccountProxyService.userService().getCurUserId());
                            if (!keva.getBoolean(StringBuilderCache.release(sb), false) && iconView != null && iconView.getVisibility() == 0) {
                                Keva keva2 = FamiliarLeftCornerManager.LIZ;
                                C19511711Fg c19511711FgLIZ = C11E0.LIZ();
                                if (c19511711FgLIZ != null && (strLIZJ = c19511711FgLIZ.LIZJ()) != null && strLIZJ.length() != 0) {
                                    if ((C20611815eL.LIZJ() || (!FamiliarLeftCornerManager.LIZIZ().isEmpty())) && zIsEmpty) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        int measuredWidth;
                        String strLIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        CornerExtensionsView cornerExtensionsViewLJFF = LJFF(context);
                        if (cornerExtensionsViewLJFF == null) {
                            return null;
                        }
                        final C19508211Dx c19508211Dx = new C19508211Dx();
                        Context context2 = context.LIZ;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        Activity activity = (Activity) context2;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        View iconView = cornerExtensionsViewLJFF.getIconView();
                        if (iconView != null) {
                            iconView.measure(0, 0);
                        }
                        Keva keva = C19508211Dx.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tip_window_has_shown_");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        keva.storeBoolean(StringBuilderCache.release(sb), true);
                        if (iconView != null) {
                            measuredWidth = iconView.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                        C1668590tPi c1668590tPi = new C1668590tPi(activity);
                        c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060180);
                        Keva keva2 = FamiliarLeftCornerManager.LIZ;
                        C19511711Fg c19511711FgLIZ = C11E0.LIZ();
                        if (c19511711FgLIZ == null || (strLIZJ = c19511711FgLIZ.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        c1668590tPi.LJIIJ = strLIZJ;
                        c1668590tPi.LJ = false;
                        c1668590tPi.LJFF = (-measuredWidth) / 4;
                        c1668590tPi.LJIIL = 14.0f;
                        c1668590tPi.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary);
                        c1668590tPi.LJIILL = new InterfaceC1365760lXH() { // from class: X.11Dy
                            @Override // X.InterfaceC1365760lXH
                            public final void bubbleDismiss() {
                                Function0<Unit> function0 = c19508211Dx.LIZ;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        };
                        C10XR c10xr = new C10XR(c1668590tPi);
                        c10xr.LJIILIIL(iconView, 80, false);
                        c19508211Dx.LIZ = new ALambdaS873S0100000_42(cornerExtensionsViewLJFF, 180);
                        return c10xr;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tY
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EntertainmentTabGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EntertainmentTabPopTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.10tg
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C1115700f1x.LIZ(100)) {
                            return true;
                        }
                        if (!AccountProxyService.userService().isLogin() || EntertainmentTabKevaUtil.LIZ()) {
                            return false;
                        }
                        Keva keva = (Keva) EntertainmentTabKevaUtil.LIZ.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("entertainment_has_user_see_open_guide_dialog");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        final MyPandaFragment myPandaFragment;
                        Context context2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean z = context.LJ() instanceof MyPandaFragment;
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null || C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ)) {
                            Fragment fragmentLJ = context.LJ();
                            if ((fragmentLJ instanceof MyPandaFragment) && (myPandaFragment = (MyPandaFragment) fragmentLJ) != null && (context2 = myPandaFragment.getContext()) != null) {
                                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context2, 0);
                                DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context2, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                                duxInfoPanelDoubleBtnActionView.configLeftBtn(ResUtilKt.getString(R.string.__res_0x7f116ead), new View.OnClickListener() { // from class: X.04lB
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, ViewOnClickListenerC1232204lB.class.getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1232204lB viewOnClickListenerC1232204lB, View view) {
                                        String simpleName;
                                        viewOnClickListenerC1232204lB.getClass();
                                        DuxBasicPanel duxBasicPanel = C1245104nG.LIZ;
                                        if (duxBasicPanel != null) {
                                            duxBasicPanel.dismiss();
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1232204lB.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ent3.EntertainmentTabGuideDialogUtil$getLeftBtnClickListener$1", "com_ss_android_ugc_aweme_profile_tab_entertainment_EntertainmentTabGuideDialogUtil$getLeftBtnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                duxInfoPanelDoubleBtnActionView.configRightBtn(ResUtilKt.getString(R.string.__res_0x7f116eb0), new ACListenerS40S0100000_2(myPandaFragment, 4702));
                                duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                                duxInfoPanelView.H1(UtilityKotlinExtentionsKt.getDpInt(ReportExperiment.MASK_REPORT), UtilityKotlinExtentionsKt.getDpInt(120));
                                C19427610sp.LIZJ(duxInfoPanelView.getTopImgView(), "profile", "ic_profile_public_entertainment_tab.png");
                                duxInfoPanelView.setTitle(ResUtilKt.getString(R.string.__res_0x7f116eaf));
                                duxInfoPanelView.setDesc(ResUtilKt.getString(R.string.__res_0x7f116eae));
                                builder.content(duxInfoPanelView);
                                builder.LJIIIZ = true;
                                builder.maxPanelHeight(DuxUnitExtensionKt.LIZIZ(context2));
                                builder.allowHeaderFloating(true);
                                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context2, null, null, false, false, 30, null);
                                basicPanelDefaultHeader.setOnCloseClickListener(new View.OnClickListener() { // from class: X.04lC
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, ViewOnClickListenerC1232304lC.class.getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1232304lC viewOnClickListenerC1232304lC, View view) {
                                        String simpleName;
                                        viewOnClickListenerC1232304lC.getClass();
                                        DuxBasicPanel duxBasicPanel = C1245104nG.LIZ;
                                        if (duxBasicPanel != null) {
                                            duxBasicPanel.dismiss();
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1232304lC.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ent3.EntertainmentTabGuideDialogUtil$showDialog$2$1", "com_ss_android_ugc_aweme_profile_tab_entertainment_EntertainmentTabGuideDialogUtil$showDialog$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                                basicPanelDefaultHeader.switchToBlackIconStyle();
                                builder.header(basicPanelDefaultHeader);
                                DuxBasicPanel duxBasicPanelBuild = builder.build();
                                C1245104nG.LIZ = duxBasicPanelBuild;
                                if (duxBasicPanelBuild != null) {
                                    duxBasicPanelBuild.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabGuideDialogUtil$getDismissListener$1
                                        @Override // android.content.DialogInterface.OnDismissListener
                                        public final void onDismiss(DialogInterface dialogInterface) {
                                            if (!C1245104nG.LIZIZ) {
                                                PopViewManager.LJIIIIZZ(myPandaFragment, new String[]{"CollectOpenPopViewTrigger"}, AFLambdaS325S0000000_27.get$arr$(1342));
                                                Context context3 = myPandaFragment.getContext();
                                                if (context3 != null) {
                                                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context3, myPandaFragment), CollectOpenPopViewTrigger.LIZ);
                                                }
                                            }
                                            C1245104nG.LIZ = null;
                                        }
                                    });
                                }
                                DuxBasicPanel duxBasicPanel = C1245104nG.LIZ;
                                if (duxBasicPanel != null) {
                                    duxBasicPanel.setAutoSwitchDayNight(false);
                                }
                                if (C19295510Uc.LIZIZ(myPandaFragment)) {
                                    FragmentManager childFragmentManager = myPandaFragment.getChildFragmentManager();
                                    C1245104nG.LIZIZ = false;
                                    DuxBasicPanel duxBasicPanel2 = C1245104nG.LIZ;
                                    if (duxBasicPanel2 != null) {
                                        duxBasicPanel2.show(childFragmentManager, "profile_star_entertainment_tab_guide_dialog");
                                    }
                                    Keva keva = (Keva) EntertainmentTabKevaUtil.LIZ.getValue();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("entertainment_has_user_see_open_guide_dialog");
                                    sb.append(AccountProxyService.userService().getCurUserId());
                                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                                }
                                return C1245104nG.LIZ;
                            }
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tN
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SetLiveForNoticeRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1300;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.10UZ
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ != null) {
                            NoticeView noticeViewLIZIZ = myProfileGuideWidgetLIZJ.LIZIZ();
                            if (noticeViewLIZIZ != null) {
                                myProfileGuideWidgetLIZJ.LJIILL(noticeViewLIZIZ, myProfileGuideWidgetLIZJ.LJ());
                            }
                            return myProfileGuideWidgetLIZJ.LIZIZ();
                        }
                        return null;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
                    
                        if (r1.enable() == false) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            r0 = 1300(0x514, float:1.822E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r2 = 1
                            if (r0 != 0) goto L5c
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r8)
                            r4 = 0
                            if (r0 == 0) goto L53
                            com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideState r1 = r0.LJ()
                            java.lang.String r0 = "myProfileGuideState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            boolean r0 = X.AnonymousClass0146.LIZ()
                            if (r0 == 0) goto L53
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r6 = r0.getCurUser()
                            if (r6 == 0) goto L53
                            com.ss.android.ugc.aweme.profile.model.LiveAnchorInfo r5 = r6.getLiveAnchorInfo()
                            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
                            r3 = 0
                            if (r0 == 0) goto Lb5
                            com.ss.android.ugc.aweme.live.ILive r0 = r0.getLive()
                            if (r0 == 0) goto Lb5
                            com.bytedance.android.livesdkapi.announcement.IAnnouncementService r1 = r0.announcementService()
                        L43:
                            if (r5 == 0) goto L5d
                            boolean r0 = r5.isGlobalSwitch()
                            if (r0 == 0) goto L5d
                            if (r1 == 0) goto L82
                            boolean r0 = r1.enable()
                            if (r0 != 0) goto L5f
                        L53:
                            r1 = 0
                        L54:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto Lb7
                            if (r1 == 0) goto Lb7
                        L5c:
                            return r2
                        L5d:
                            if (r1 == 0) goto L82
                        L5f:
                            boolean r0 = r1.enable()
                            if (r0 != r2) goto L82
                            r1 = 1
                        L66:
                            java.lang.String r0 = "keva_repo_profile_component"
                            if (r1 == 0) goto L84
                            com.bytedance.keva.Keva r1 = com.bytedance.keva.Keva.getRepo(r0)
                            java.lang.String r0 = "profile_page_has_show_announce_guide"
                            java.lang.String r0 = X.C08RA.LIZ(r0)
                            boolean r0 = r1.getBoolean(r0, r4)
                            if (r0 == 0) goto L95
                            java.lang.String r1 = "announcement"
                            java.lang.String r0 = "show announcement guide failed : has showed!"
                            com.ss.alog.middleware.ALogService.dSafely(r1, r0)
                            goto L53
                        L82:
                            r1 = 0
                            goto L66
                        L84:
                            com.bytedance.keva.Keva r1 = com.bytedance.keva.Keva.getRepo(r0)
                            java.lang.String r0 = "profile_page_has_show_set_live_forenotice_time"
                            java.lang.String r0 = X.C08RA.LIZ(r0)
                            boolean r0 = r1.getBoolean(r0, r4)
                            if (r0 == 0) goto L95
                            goto L53
                        L95:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "scheduledTimeText:"
                            r1.append(r0)
                            if (r5 == 0) goto La4
                            java.lang.String r3 = r5.getScheduledTimeText()
                        La4:
                            r1.append(r3)
                            com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = r6.getAnchorScheduleGuideTxt()
                            boolean r0 = android.text.TextUtils.isEmpty(r0)
                            r1 = r0 ^ 1
                            goto L54
                        Lb5:
                            r1 = r3
                            goto L43
                        Lb7:
                            r2 = 0
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10UZ.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cy
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UndertakeFrameDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return C1109270era.e;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return UndertakeFrameDialogTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10ti
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentTransBrowseGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 300;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MomentFusionTransPopTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new MomentTransBrowseGuideTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CN
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MultiGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 40;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnCommentListShowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0dJM
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) throws Resources.NotFoundException {
                        FragmentManager supportFragmentManager;
                        InterfaceC1048380dHN interfaceC1048380dHN;
                        Fragment commentListFragment;
                        final C1049600dJL c1049600dJLMd;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        boolean z;
                        Integer numValueOf;
                        int iLIZIZ;
                        String strLIZIZ;
                        int i;
                        View view;
                        InterfaceC1049520dJD interfaceC1049520dJD;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null && (interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, supportFragmentManager.findFragmentByTag("comment_page"))) != null && (commentListFragment = interfaceC1048380dHN.getCommentListFragment()) != null) {
                            C1043750d9u c1043750d9uLIZ = C1037980d0b.LIZ(commentListFragment);
                            if (c1043750d9uLIZ != null && (interfaceC1049520dJD = c1043750d9uLIZ.G) != null) {
                                c1049600dJLMd = interfaceC1049520dJD.md();
                            } else {
                                c1049600dJLMd = null;
                            }
                            if (commentListFragment != null && (view = commentListFragment.getView()) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_h);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            if (c1049600dJLMd != null) {
                                FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MultiManager#checkGuideBubble: ");
                                if (fragmentActivityLIZJ2 == null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                sb.append(", ");
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility());
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                                if (fragmentActivityLIZJ2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                                    List<InterfaceC1049590dJK> listLIZJ = c1049600dJLMd.LIZJ();
                                    final ArrayList arrayList = new ArrayList();
                                    if (listLIZJ != null) {
                                        Iterator it = ((ArrayList) listLIZJ).iterator();
                                        while (it.hasNext()) {
                                            InterfaceC1049590dJK interfaceC1049590dJK = (InterfaceC1049590dJK) it.next();
                                            if (interfaceC1049590dJK.LIZIZ().LIZJ() && !interfaceC1049590dJK.LIZIZ().LJIIIIZZ() && (i = c1049600dJLMd.LJ.getInt((strLIZIZ = C1049600dJL.LIZIZ(c1049600dJLMd.LJI, interfaceC1049590dJK)), 0)) < c1049600dJLMd.LJFF) {
                                                arrayList.add(interfaceC1049590dJK);
                                                c1049600dJLMd.LJ.storeInt(strLIZIZ, i + 1);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        if (arrayList.size() == 1) {
                                            iLIZIZ = ((InterfaceC1049590dJK) arrayList.get(0)).LIZIZ().LIZIZ();
                                        } else {
                                            iLIZIZ = R.string.__res_0x7f1109ce;
                                        }
                                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ2);
                                        builder.LJFF = true;
                                        builder.setNeedArrow(true);
                                        String string = fragmentActivityLIZJ2.getResources().getString(iLIZIZ);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        builder.setBubbleText(string);
                                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0dJC
                                            @Override // X.InterfaceC1036180cxh
                                            public final void bubbleShow() {
                                                CommentRoot<?> group;
                                                String enterFrom;
                                                String uid;
                                                String str;
                                                User userLIZIZ;
                                                ArrayList<InterfaceC1049590dJK> arrayList2 = arrayList;
                                                C1049600dJL c1049600dJL = c1049600dJLMd;
                                                Iterator<InterfaceC1049590dJK> it2 = arrayList2.iterator();
                                                while (it2.hasNext()) {
                                                    InterfaceC1049590dJK next = it2.next();
                                                    next.LIZ();
                                                    InterfaceC1049520dJD interfaceC1049520dJD2 = c1049600dJL.LIZ;
                                                    String strLJIILJJIL = null;
                                                    if (interfaceC1049520dJD2 != null) {
                                                        group = interfaceC1049520dJD2.getGroup();
                                                    } else {
                                                        group = null;
                                                    }
                                                    InterfaceC1049520dJD interfaceC1049520dJD3 = c1049600dJL.LIZ;
                                                    if (interfaceC1049520dJD3 != null) {
                                                        enterFrom = interfaceC1049520dJD3.getEnterFrom();
                                                    } else {
                                                        enterFrom = null;
                                                    }
                                                    String strLIZJ = next.LIZJ();
                                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                                                    eventMapBuilderNewBuilder.appendParam("feature_name", strLIZJ);
                                                    if (group != null && (userLIZIZ = group.LIZIZ()) != null) {
                                                        uid = userLIZIZ.getUid();
                                                    } else {
                                                        uid = null;
                                                    }
                                                    eventMapBuilderNewBuilder.appendParam("author_id", uid);
                                                    if (group != null) {
                                                        str = group.LIZ;
                                                    } else {
                                                        str = null;
                                                    }
                                                    eventMapBuilderNewBuilder.appendParam("group_id", str);
                                                    if (group != null && group.LIZIZ() != null) {
                                                        strLJIILJJIL = C1044620dBJ.LJIILJJIL(group);
                                                    }
                                                    eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
                                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobMultiItemGuideShow", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                                                }
                                            }
                                        };
                                        builder.getClass();
                                        builder.LJIJJLI = interfaceC1036180cxh;
                                        DuxPopover duxPopoverBuild = builder.build();
                                        PopoverHelper.LIZ.autoOffsetShow(duxPopoverBuild, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 48, true, 0, 0);
                                        return duxPopoverBuild;
                                    }
                                }
                            }
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DB
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SwitchFontModeDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.15jR
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FontMode fontMode;
                        Intrinsics.checkNotNullParameter(context, "context");
                        SwitchFontModeDialog switchFontModeDialog = null;
                        try {
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            Intrinsics.checkNotNull(fragmentActivityLIZJ);
                            if (fragmentActivityLIZJ.isFinishing()) {
                                return null;
                            }
                            FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
                            Intrinsics.checkNotNull(fragmentActivityLIZJ2);
                            SwitchFontModeDialog switchFontModeDialog2 = new SwitchFontModeDialog(fragmentActivityLIZJ2, "homepage_hot");
                            try {
                                int i = C20643915jW.LIZ;
                                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                                if (iLargeFontModeServiceLIZ == null || (fontMode = iLargeFontModeServiceLIZ.getFontMode()) == null) {
                                    fontMode = FontMode.FollowSystem;
                                }
                                C20643915jW.LIZLLL(fontMode.getModeLevel(), "large_font_mode_layer_show", "homepage_hot", null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(switchFontModeDialog2);
                                Keva.getRepo("largeFontModeRepo").storeBoolean("fontDialogHasShowed", true);
                                return switchFontModeDialog2;
                            } catch (Throwable th) {
                                th = th;
                                switchFontModeDialog = switchFontModeDialog2;
                                CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.di.swi28", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showPopView() exception: ");
                                sb.append(th.getMessage());
                                C0T5W.LIZ(1, "large_font_dialog", StringBuilderCache.release(sb));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                Keva.getRepo("largeFontModeRepo").storeBoolean("fontDialogHasShowed", true);
                                return switchFontModeDialog;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean z2 = false;
                        boolean z3 = Keva.getRepo("largeFontModeRepo").getBoolean("fontDialogHasShowed", false);
                        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                        boolean zShouldShowTeenModeGuideDialog = ComplianceServiceProvider.teenModeService().shouldShowTeenModeGuideDialog(ShowTeenDialogFrom.OTHERS);
                        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
                        C20643515jS.LIZ.getClass();
                        try {
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.set1.lar16", "isset1op", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (SettingsManager.getInstance().getIntValue("large_font_feed_dialog", 0) != 1) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!zIsTeenModeON && z && !zShouldShowTeenModeGuideDialog && LargeFontModeService.LIZ() != null && !z3) {
                            C11F6.a.getClass();
                            if (!C11F6.b && !zIsGuestMode) {
                                z2 = true;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hasShowed = ");
                        sb.append(z3);
                        sb.append(", isTeenModeOn = ");
                        sb.append(zIsTeenModeON);
                        sb.append(", isShowTeenDialogWillShow = ");
                        sb.append(zShouldShowTeenModeGuideDialog);
                        sb.append(", isGuestMode = ");
                        sb.append(zIsGuestMode);
                        sb.append(", result = ");
                        sb.append(z2);
                        sb.append("isSettingsOn = ");
                        sb.append(z);
                        ALog.i("LargeFontModeDialog", StringBuilderCache.release(sb));
                        return z2;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cl
            public static final ActivityPopupTask LIZIZ = new ActivityPopupTask();
            public static final LongLinkTrigger LIZJ = LongLinkTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupLongLinkRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(NoticePushGuideCenterDialogRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DD
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "com.ss.android.ugc.aweme.compliance.protection.teenrecommend.FirstTimeTeenRecommendRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FirstTimeTeenRecommendTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.0kP7
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            TeenRecommendFirstTimeDialog teenRecommendFirstTimeDialog = new TeenRecommendFirstTimeDialog(fragmentActivityLIZJ);
                            TeenModeSpHelper.LIZ().storeBoolean(TeenModeSpHelper.LIZJ(), true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(teenRecommendFirstTimeDialog);
                            return teenRecommendFirstTimeDialog;
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C7
            public static final C1674560tZL LIZIZ = new C1674560tZL();
            public static final AntiAddictionPopViewTrigger LIZJ = AntiAddictionPopViewTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AntiAddictionPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(C19433910tq.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tb
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CommonNoticeRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1600;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.10p1
                    /* JADX WARN: Removed duplicated region for block: B:21:0x005a A[EDGE_INSN: B:24:0x005a->B:21:0x005a BREAK  A[LOOP:0: B:11:0x003b->B:26:?]] */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            r0 = 1600(0x640, float:2.242E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r3 = 1
                            if (r0 != 0) goto L59
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r5)
                            if (r0 == 0) goto L5a
                            com.ss.android.ugc.aweme.profile.viewmodel.ProfileState r1 = r0.LJFF()
                            java.lang.String r0 = "profileState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r1 = r1.getFrom()
                            java.lang.String r0 = "from_main"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L5a
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            java.util.List r0 = r0.getHomepageBottomToast()
                            if (r0 == 0) goto L5a
                            java.util.Iterator r2 = r0.iterator()
                        L3b:
                            boolean r0 = r2.hasNext()
                            if (r0 == 0) goto L5a
                            java.lang.Object r1 = r2.next()
                            r0 = r1
                            com.ss.android.ugc.aweme.profile.model.HomePageBottomToast r0 = (com.ss.android.ugc.aweme.profile.model.HomePageBottomToast) r0
                            boolean r0 = com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget.LJIIJ(r0)
                            if (r0 == 0) goto L3b
                            if (r1 == 0) goto L5a
                            r1 = 1
                        L51:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto L5c
                            if (r1 == 0) goto L5c
                        L59:
                            return r3
                        L5a:
                            r1 = 0
                            goto L51
                        L5c:
                            r3 = 0
                            return r3
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19404010p1.canShowBySync(X.112J):boolean");
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        List<HomePageBottomToast> homepageBottomToast;
                        Object next;
                        Integer toastType;
                        String toast;
                        String string;
                        Intrinsics.checkNotNullParameter(context, "context");
                        final MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ == null) {
                            return null;
                        }
                        final NoticeView noticeViewLIZIZ = myProfileGuideWidgetLIZJ.LIZIZ();
                        if (noticeViewLIZIZ != null && (homepageBottomToast = AccountProxyService.userService().getCurUser().getHomepageBottomToast()) != null) {
                            Iterator<T> it = homepageBottomToast.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (MyProfileGuideWidget.LJIIJ((HomePageBottomToast) next)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            final HomePageBottomToast homePageBottomToast = (HomePageBottomToast) next;
                            if (homePageBottomToast != null && (toastType = homePageBottomToast.getToastType()) != null) {
                                final int iIntValue = toastType.intValue();
                                Integer groupId = homePageBottomToast.getGroupId();
                                if (groupId != null) {
                                    final int iIntValue2 = groupId.intValue();
                                    String str = "";
                                    if (homePageBottomToast.getToast() == null) {
                                        toast = "";
                                    } else {
                                        toast = homePageBottomToast.getToast();
                                    }
                                    if (homePageBottomToast.getJumpUrlTitle() != null) {
                                        string = homePageBottomToast.getJumpUrlTitle();
                                    } else {
                                        string = ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ).getString(R.string.__res_0x7f113641);
                                    }
                                    SpannableString spannableString = new SpannableString(string);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ).getResources(), R.color.__res_0x7f0600fd)), 0, spannableString.length(), 18);
                                    noticeViewLIZIZ.setTitleTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ).getResources(), R.color.TextPrimary));
                                    noticeViewLIZIZ.setTitleText(new SpannableStringBuilder(toast).append((CharSequence) spannableString));
                                    noticeViewLIZIZ.setIconImage(homePageBottomToast.getIconUrl());
                                    noticeViewLIZIZ.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showCommonNotice$1
                                        @Override // X.InterfaceC1451305fQ
                                        public final void onCloseClick() {
                                            noticeViewLIZIZ.setVisibility(8);
                                            C19404110p2.LIZLLL(iIntValue2);
                                            C19404110p2.LJ(iIntValue);
                                            C19404110p2.LIZJ(iIntValue2, Calendar.getInstance().getTimeInMillis() / 1000);
                                        }

                                        @Override // X.InterfaceC1451305fQ
                                        public final void onItemClick() {
                                            Context context2;
                                            IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                                            View contentView = myProfileGuideWidgetLIZJ.getContentView();
                                            if (contentView != null) {
                                                context2 = contentView.getContext();
                                            } else {
                                                context2 = null;
                                            }
                                            iEnterpriseServiceLJJJJLL.LJJJJ(context2, homePageBottomToast.getJumpUrl(), AFLambdaS367S0000000_13.get$arr$(186));
                                            noticeViewLIZIZ.setVisibility(8);
                                            C19404110p2.LIZLLL(iIntValue2);
                                            C19404110p2.LJ(iIntValue);
                                            C19404110p2.LIZJ(iIntValue2, Calendar.getInstance().getTimeInMillis() / 1000);
                                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                                            eventMapBuilderNewBuilder.appendParam("link_type", "elite_guide_link");
                                            String curUserId = AccountProxyService.userService().getCurUserId();
                                            if (curUserId == null) {
                                                curUserId = "";
                                            }
                                            eventMapBuilderNewBuilder.appendParam("author_id", curUserId);
                                            eventMapBuilderNewBuilder.appendParam("link_id", String.valueOf(homePageBottomToast.getToastType()));
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget$showCommonNotice$1", "onItemClick", "()V", "0");
                                        }
                                    });
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                                    eventMapBuilderNewBuilder.appendParam("link_type", "elite_guide_link");
                                    String curUserId = AccountProxyService.userService().getCurUserId();
                                    if (curUserId != null) {
                                        str = curUserId;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("author_id", str);
                                    eventMapBuilderNewBuilder.appendParam("link_id", String.valueOf(homePageBottomToast.getToastType()));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget", "showCommonNotice", "(Lcom/ss/android/ugc/aweme/discover/ui/NoticeView;)V", "0");
                                    noticeViewLIZIZ.setVisibility(0);
                                }
                            }
                        }
                        return myProfileGuideWidgetLIZJ.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tL
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "StoryTabBubbleRegistryAfterOnce";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 0;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTriggerAfterOnce.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new StoryTabBubbleTask(300L);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bg
            public static final C1114270eze LIZIZ = new AbstractC19823812aX<PopupWindow>() { // from class: X.0eze
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:33:0x00cf A[PHI: r1
                  0x00cf: PHI (r1v9 int) = (r1v4 int), (r1v10 int) binds: [B:47:0x013f, B:32:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x0139  */
                /* JADX WARN: Type inference failed for: r0v38, types: [T, com.bytedance.dux.popupNotice.DuxPopupNotice] */
                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZLLL(X.C112J r13) throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 383
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1114270eze.LIZLLL(X.112J):java.lang.Object");
                }
            };
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final NearbyToHomeGuideWith5SecondDealyTrigger LIZLLL = NearbyToHomeGuideWith5SecondDealyTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbyToHomeGuideSnackbarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10001;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D2
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SearchClipboardPermissionPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return SearchBackFlowClipboardPermissionTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.0LeA
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (context.LIZJ() == null) {
                            return null;
                        }
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        Intrinsics.checkNotNull(fragmentActivityLIZJ);
                        SearchClipboardPermissionDialog searchClipboardPermissionDialog = new SearchClipboardPermissionDialog(fragmentActivityLIZJ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(searchClipboardPermissionDialog);
                        return searchClipboardPermissionDialog;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FoldGroupLaunchDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10010;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new FoldGroupDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SubAccountUnbindSafePhoneRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 308;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SubAccountUnbindSafePhoneTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C0
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PublishSuccessToastRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 7300;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.11DF
                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Boolean bool = (Boolean) PopViewManager.LIZLLL("PublishSuccessToastRegistry");
                        if (bool != null) {
                            return bool.booleanValue();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        DuxToast.showSuccessToast(context.LIZ, "发布成功");
                        wrapper.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(MaterialAbLynxDialogColdBootRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tF
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileLittleBellGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OtherProfileFollowPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<LittleBellGuideDialog>() { // from class: X.0ftU
                    public final Keva b = Keva.getRepo("ProfileLittleBellGuide");

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity fragmentActivityLIZJ;
                        FragmentManager supportFragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C06R8 c06r8 = (C06R8) PopViewManager.LIZLLL("ProfileLittleBellGuideRegistry");
                        if (c06r8 != null && (fragmentActivityLIZJ = context.LIZJ()) != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                            LittleBellGuideDialog.Companion.getClass();
                            LittleBellGuideDialog littleBellGuideDialog = new LittleBellGuideDialog();
                            Bundle bundle = new Bundle();
                            bundle.putString("from", "profile");
                            littleBellGuideDialog.setArguments(bundle);
                            littleBellGuideDialog.setCallback(c06r8);
                            littleBellGuideDialog.show(supportFragmentManager, "");
                            Keva keva = this.b;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key_profile_little_bell_");
                            sb.append(AccountProxyService.userService().getCurUserId());
                            keva.storeBoolean(StringBuilderCache.release(sb), true);
                            return littleBellGuideDialog;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        OtherProfileFollowPopViewTrigger otherProfileFollowPopViewTrigger = OtherProfileFollowPopViewTrigger.LIZ;
                        otherProfileFollowPopViewTrigger.getClass();
                        FollowStatus followStatus = (FollowStatus) PopViewManager.LIZLLL(C0LNW.LIZ(otherProfileFollowPopViewTrigger));
                        if (followStatus == null || C1115400f1T.LIZIZ() || !C1090650eNY.LIZ) {
                            return false;
                        }
                        Keva keva = this.b;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_profile_little_bell_");
                        sb.append(AccountProxyService.userService().getCurUserId());
                        if (!(!keva.getBoolean(StringBuilderCache.release(sb), false))) {
                            return false;
                        }
                        if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2) {
                            return false;
                        }
                        LittleBellGuideDialog.Companion.getClass();
                        String strLIZ = C19456810xX.LIZ("profile", false);
                        if (strLIZ == null || !new File(strLIZ).exists()) {
                            return false;
                        }
                        return true;
                    }
                };
            }
        });
        LJIIJ(C19430510tI.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cp
            public static final C11DL LIZIZ = new ActivityPopupTask() { // from class: X.11DL
                @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask, X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return false;
                }
            };
            public static final AppStayTrigger LIZJ = AppStayTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupStayRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new ForceLoginNetChangeRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bb
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileTipRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1550;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ProfileTipTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CE
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "DBErrorDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C20454514u4();
            }
        });
        LJIIJ(C19428910t2.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tB
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileUpdateReminderPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 150;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OtherProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.10XL
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C1090650eNY.LIZ && !C1115400f1T.LIZIZ() && C19471010zp.LIZIZ.LJIJJ()) {
                            User user = (User) PopViewManager.LIZLLL("ProfileUpdateReminderPopViewRegistry");
                            if (C10W6.LJIILIIL(user) && !C10W6.LJIL(user)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:56:0x01c4  */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZLLL(X.C112J r16) {
                        /*
                            Method dump skipped, instructions count: 478
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10XL.LIZLLL(X.112J):java.lang.Object");
                    }
                };
            }
        });
        LJIIJ(new ProfileCredentialPopRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bp
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbySearchBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return NearbyMainActivityResumeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new NearbySearchBubbleTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tX
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UniqueIdGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 700;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new UniqueIdTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11EC
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PrivatePopRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new PrivatePopTask();
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return new C19821312a8("CouponGotDialogRegistry", "ActivityH5Registry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CU
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "LostUserBigRedPacketRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 115;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new LostUserBigRedPacketDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11FY
            public static final CampusFuncCardDialogTask LIZIZ = new CampusFuncCardDialogTask(CampusFuncCardDialogTask.Scene.CAMPUS_CERTIFICATION);
            public static final CampusCertificationTrigger LIZJ = CampusCertificationTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CampusCertificationRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10sx
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileMateEntranceGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 553;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                if (C015X.LIZ() == 1 && C19362310iI.LIZIZ.LJIIIIZZ()) {
                    return new AbstractC1022380cbR() { // from class: X.10st
                        public final long a = 500;

                        @Override // X.AbstractC19821912aE, X.C11DT
                        public final boolean canShowWithOtherTriggerPop() {
                            return false;
                        }

                        @Override // X.InterfaceC1022390cbS
                        public final boolean canShowByAppEnvironment(C112J context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (C3174014v.LIZ()) {
                                return true;
                            }
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            if (fragmentActivityLIZJ != null) {
                                return C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ);
                            }
                            return false;
                        }

                        @Override // X.InterfaceC549150LYw
                        public final void runAsyncTask(C112J context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileMateEntranceGuideRegistryKt$delayAndSetResult$1(this.a, context.LIZIZ, this, null), 2, null);
                        }

                        @Override // X.InterfaceC1022400cbT
                        public final boolean canShowBySync(C112J context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (C3174014v.LIZ()) {
                                return true;
                            }
                            if (!ProfileMateEntranceGuideManager.Companion.LIZ()) {
                                ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:common condition");
                                return false;
                            }
                            if (C208200kP.LIZ()) {
                                if (!C19431510tS.LJFF.LIZIZ()) {
                                    ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                                    return false;
                                }
                            } else if (!C19431610tT.LJFF.LIZIZ() && !C19431510tS.LJFF.LIZIZ()) {
                                ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                                return false;
                            }
                            return true;
                        }

                        @Override // X.InterfaceC19820312Zy
                        public final void showPopView(C112J context, C856600XcF wrapper) {
                            ProfileBubbleManager profileBubbleManager;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                            C10TZ c10tz = C10WB.LIZIZ(context).f;
                            if (c10tz != null && (profileBubbleManager = c10tz.q) != null) {
                                ((ProfileMateEntranceGuideManager) profileBubbleManager.LJIJI.getValue()).LJFF(wrapper);
                            } else {
                                wrapper.LIZJ();
                            }
                        }
                    };
                }
                if (C015X.LIZ() == 3 && C19362310iI.LIZIZ.LJIIIIZZ()) {
                    return new AbstractC1017220cT7() { // from class: X.10sv
                        @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                        public final Object LIZLLL(C112J context) {
                            ProfileBubbleManager profileBubbleManager;
                            Intrinsics.checkNotNullParameter(context, "context");
                            C10TZ c10tz = C10WB.LIZIZ(context).f;
                            if (c10tz == null || (profileBubbleManager = c10tz.q) == null) {
                                return null;
                            }
                            return ((ProfileMateEntranceGuideManager) profileBubbleManager.LJIJI.getValue()).LJII();
                        }

                        @Override // X.InterfaceC1022400cbT
                        public final boolean canShowBySync(C112J context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (C3174014v.LIZ()) {
                                return true;
                            }
                            if (!ProfileMateEntranceGuideManager.Companion.LIZ()) {
                                ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:common condition");
                                return false;
                            }
                            if (C19431610tT.LJFF.LIZIZ()) {
                                return true;
                            }
                            ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                            return false;
                        }
                    };
                }
                if (C015X.LIZ() == 2 && C19362310iI.LIZIZ.LJIIIIZZ()) {
                    return new AbstractC1017220cT7() { // from class: X.10su
                        @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                        public final Object LIZLLL(C112J context) {
                            ProfileBubbleManager profileBubbleManager;
                            Intrinsics.checkNotNullParameter(context, "context");
                            C10TZ c10tz = C10WB.LIZIZ(context).f;
                            if (c10tz == null || (profileBubbleManager = c10tz.q) == null) {
                                return null;
                            }
                            return ((ProfileMateEntranceGuideManager) profileBubbleManager.LJIJI.getValue()).LJI();
                        }

                        @Override // X.InterfaceC1022400cbT
                        public final boolean canShowBySync(C112J context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (C3174014v.LIZ()) {
                                return true;
                            }
                            if (!ProfileMateEntranceGuideManager.Companion.LIZ()) {
                                ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:common condition");
                                return false;
                            }
                            if (C19431510tS.LJFF.LIZIZ()) {
                                return true;
                            }
                            ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                            return false;
                        }
                    };
                }
                return new AbstractC1022380cbR() { // from class: X.10st
                    public final long a = 500;

                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C3174014v.LIZ()) {
                            return true;
                        }
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            return C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ);
                        }
                        return false;
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileMateEntranceGuideRegistryKt$delayAndSetResult$1(this.a, context.LIZIZ, this, null), 2, null);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C3174014v.LIZ()) {
                            return true;
                        }
                        if (!ProfileMateEntranceGuideManager.Companion.LIZ()) {
                            ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:common condition");
                            return false;
                        }
                        if (C208200kP.LIZ()) {
                            if (!C19431510tS.LJFF.LIZIZ()) {
                                ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                                return false;
                            }
                        } else if (!C19431610tT.LJFF.LIZIZ() && !C19431510tS.LJFF.LIZIZ()) {
                            ProfileMateEntranceGuideManager.Companion.LIZIZ("ProfileMateEntranceMutualGuideTask fail:频控不满足");
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        ProfileBubbleManager profileBubbleManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        C10TZ c10tz = C10WB.LIZIZ(context).f;
                        if (c10tz != null && (profileBubbleManager = c10tz.q) != null) {
                            ((ProfileMateEntranceGuideManager) profileBubbleManager.LJIJI.getValue()).LJFF(wrapper);
                        } else {
                            wrapper.LIZJ();
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11De
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "LuckyDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 304;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.11Dg
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1147990fs2.LIZLLL("LuckyDialogTask", "canShowBySync() 排队到激励弹窗优先级，进行触发");
                        if (!C018L.LIZ) {
                            C1147990fs2.LIZLLL("LuckyDialogTask", "canShowBySync() is SplashAd; return");
                            return false;
                        }
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            C1147990fs2.LIZLLL("LuckyDialogTask", "canShowBySync() is Default; return");
                            callResult.value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bt
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FamiliarTabGuideFillFlowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 8500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return C19512111Fk.LIZIZ.getFamiliarProfileGuideFillFlowTask("familiar_tab", "homepage_familiar", "enter_homepage_familiar", true);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v7
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileAuthAndInfoGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 651;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ProfileAuthAndInfoGuideTask();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, X.12aS] */
            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = C19823312aS.LIZ;
                }
                return (AbstractC19823412aT) callScope.getCallResult().value;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10sz
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HorizontalRecUserFollowGuideFillFlowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 15000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return HorizontalRecUserFollowPopViewTrigger.LIZ;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
            @Override // X.InterfaceC19821612aB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC856610XcG getTask() {
                /*
                    r5 = this;
                    X.11Fk r4 = X.C19512111Fk.LIZIZ
                    java.lang.String r2 = "key_familiar_scene_popview_trigger_params"
                    java.lang.Object r0 = com.bytedance.ies.popviewmanager.PopViewManager.LIZLLL(r2)
                    X.10YT r0 = (X.C10YT) r0
                    if (r0 == 0) goto L10
                    java.lang.String r3 = r0.LIZJ
                    if (r3 != 0) goto L12
                L10:
                    java.lang.String r3 = ""
                L12:
                    java.lang.Object r0 = com.bytedance.ies.popviewmanager.PopViewManager.LIZLLL(r2)
                    X.10YT r0 = (X.C10YT) r0
                    boolean r0 = X.C19311110a2.LIZ(r0)
                    if (r0 == 0) goto L45
                    X.10bv r0 = com.ss.android.ugc.aweme.recuser.config.RecommendType.Companion
                    r0.getClass()
                    java.util.List<java.lang.Integer> r1 = X.C19322810bv.LIZLLL
                    java.lang.Object r0 = com.bytedance.ies.popviewmanager.PopViewManager.LIZLLL(r2)
                    X.10YT r0 = (X.C10YT) r0
                    if (r0 == 0) goto L43
                    int r0 = r0.LJ
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                L33:
                    boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
                    if (r0 != 0) goto L45
                    r2 = 1
                L3a:
                    java.lang.String r1 = "recommend_user_horizonal_list_after_follow"
                    java.lang.String r0 = "follow_on_card"
                    X.0XcG r0 = r4.getFamiliarProfileGuideFillFlowTask(r1, r3, r0, r2)
                    return r0
                L43:
                    r0 = 0
                    goto L33
                L45:
                    r2 = 0
                    goto L3a
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19428610sz.getTask():X.0XcG");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11FX
            public static final CampusFuncCardDialogTask LIZIZ = new CampusFuncCardDialogTask(CampusFuncCardDialogTask.Scene.ENTER_CAMPUS_DETAIL_PAGE);
            public static final CampusDetailPopViewTrigger LIZJ = CampusDetailPopViewTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CampusCardDialogRegistryInCampusPage";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D1
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AIGCStickerDraftRestoreRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 449;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AIGCDraftRestoreTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C2
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UpLoadBindDialogColdBootRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 400;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new UpLoadBindDialogTask(EnterHomeTrigger.LIZ);
            }
        });
        LJIIJ(new LoginGuideColdLaunchRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bk
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "lucky_entrance_guide_registry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 369;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new LuckyBagGuideTask();
            }
        });
        LJIIJ(C19432610td.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.118a
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "OrderCenterGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OrderCenterGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C1328630kZO();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11EF
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EdgeLeftSlideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EdgeLeftSlideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C21635319f2();
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
                if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin != null && homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.isFullGuideMigratePizza()) {
                    return C19823312aS.LIZ;
                }
                return C11ED.LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dl
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RecommendMeToFamiliarPublishRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 2900;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                final RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene = RecommendMeToFamiliarGuideScene.PUBLISH_SUCCESS;
                return new AbstractC19823812aX<DialogFragment>(recommendMeToFamiliarGuideScene) { // from class: X.11FH
                    public final RecommendMeToFamiliarGuideScene b;

                    {
                        Intrinsics.checkNotNullParameter(recommendMeToFamiliarGuideScene, "scene");
                        this.b = recommendMeToFamiliarGuideScene;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        return PrivacyPermissionService.LIZIZ.LJIIIIZZ(fragmentActivityLIZJ, this.b);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Aweme awemeLIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null) {
                            return false;
                        }
                        return PrivacyPermissionService.LIZIZ.LJJJJJ(awemeLIZJ, this.b);
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ca
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbyGeneralBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return NearbyGeneralBubbleTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new NearbyGeneralBubbleTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CZ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "WidgetIncentiveDialogRegisty";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return WidgetIncentiveDialogTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824012aZ<DialogFragment>() { // from class: X.0emm
                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C549160LYx.LIZ(this, true);
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        WidgetIncentiveDialogTrigger widgetIncentiveDialogTrigger = WidgetIncentiveDialogTrigger.LIZ;
                        widgetIncentiveDialogTrigger.getClass();
                        C1106300emn c1106300emn = (C1106300emn) PopViewManager.LIZLLL(C0LNW.LIZ(widgetIncentiveDialogTrigger));
                        if (c1106300emn != null && (iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ()) != null) {
                            return iWidgetIncentiveTaskServiceLJ.LIZ(c1106300emn.LIZ, c1106300emn.LIZLLL, c1106300emn.LJI, c1106300emn.LIZIZ, c1106300emn.LIZJ, c1106300emn.LJ, c1106300emn.LJFF);
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C5
            public static final C1674560tZL LIZIZ = new C1674560tZL();
            public static final AppForegroundTrigger LIZJ = AppForegroundTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AntiAddictionAppForegroundRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 350;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cz
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HomePageCaptionRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return HomePageCaptionTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C0XUQ();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D3
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "KeyboardControllerGuidePopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ShowKeyboardControllerGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.19dZ
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        DialogShowingManager companion = DialogShowingManager.Companion.getInstance(AppContextManager.INSTANCE.getApplicationContext());
                        if (companion.isSharePanelShowing(true) || companion.isCommentPanelShowing(true) || companion.isLongPressLayerShowing(true) || companion.isPadControlPlaySpeedShowing(true) || companion.isDownloadDialogShowing(true) || companion.isDownloadedVideoShareDialogShowing(true) || companion.isPrivacyDialogShowing(true) || companion.isSwipeUpGuideShowing(true)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) throws Throwable {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C21626319da c21626319da = (C21626319da) PopViewManager.LIZLLL("KeyboardControllerGuidePopViewRegistry");
                        if (c21626319da == null) {
                            return null;
                        }
                        if (c21626319da.f == null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c21626319da.a.getContext()), R.layout.__res_0x7f0d0972, c21626319da.b, false);
                            c21626319da.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.view.KeyboardControllerGuideLayout");
                            KeyboardControllerGuideLayout keyboardControllerGuideLayout = (KeyboardControllerGuideLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            if (keyboardControllerGuideLayout != null) {
                                keyboardControllerGuideLayout.setViewPager(c21626319da.c);
                            }
                        }
                        View view = c21626319da.f;
                        if (view == null || view.getParent() == null) {
                            c21626319da.b.addView(c21626319da.f);
                        }
                        View view2 = c21626319da.f;
                        if (view2 != null) {
                            view2.getBackground().mutate().setAlpha(128);
                            view2.setVisibility(0);
                            Task.delay(5000L).continueWith(new AContinuationS688S0100000_44(c21626319da, 7));
                        }
                        String enterFrom = c21626319da.e;
                        String aid = c21626319da.d;
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        Intrinsics.checkNotNullParameter(aid, "aid");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                        eventMapBuilderNewBuilder.appendParam("is_pad_landscape", PadCommonServiceImpl.LIZJ().LJJIIJZLJL());
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_keyboard_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.mob.PadKeyboardControlMobUtils", "com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.mob.PadKeyboardControlMobUtils", "onKeyboardGuideShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        Object value = KeyboardControlKeva.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((Keva) value).storeBoolean("key_is_show_guide", true);
                        return c21626319da.f;
                    }
                };
            }
        });
        LJIIJ(new ProfileCredentialPopRegistryAfterOnce());
        LJIIJ(new C19507911Du());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cu
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AutoPlayRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return Integer.MIN_VALUE;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AutoPlayTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC1022380cbR() { // from class: X.0tZM
                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C549160LYx.LIZ(this, true);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        AutoPlayExperiment.LIZ.getClass();
                        return !AutoPlayExperiment.LIZJ();
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        QLiveData<String> qLiveData;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        wrapper.LJ();
                        AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(context.LIZJ());
                        if (autoPlayViewModelLIZ != null && (qLiveData = autoPlayViewModelLIZ.b) != null) {
                            qLiveData.postValue("trigger move to next action");
                        }
                        wrapper.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(AfterSharePushGuideRegistry.LIZ);
        LJIIJ(new ForceLoginColdBootRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ct
            public static final C2283121EHz LIZIZ = new AbstractC19823812aX<View>() { // from class: X.1EHz
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    boolean z = false;
                    boolean zIsOlderGuideShowing = DialogShowingManager.Companion.getInstance(context.LIZ).isOlderGuideShowing(true);
                    if (zIsOlderGuideShowing) {
                        List<String> guideHopper = C2269631Dlm.LIZ().getGuideHopper();
                        if (guideHopper == null) {
                            guideHopper = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (!guideHopper.contains("self")) {
                            OlderGuideManager.LIZ.getClass();
                            OlderGuideManager.LJIIJ("self");
                            z = zIsOlderGuideShowing;
                        }
                    } else {
                        z = zIsOlderGuideShowing;
                    }
                    return !z;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0135  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0176  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x02c3  */
                /* JADX WARN: Type inference failed for: r3v4, types: [T, android.view.View] */
                /* JADX WARN: Type inference failed for: r3v61, types: [T, android.view.View] */
                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZLLL(X.C112J r20) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 726
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2283121EHz.LIZLLL(X.112J):java.lang.Object");
                }
            };
            public static final OlderGuideTrigger LIZJ = OlderGuideTrigger.LIZ;
            public static final C11ED LIZLLL = C11ED.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "OlderGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bv
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EnterHomeSplashAdRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SplashAdTask() { // from class: X.18i8
                    {
                        if (C191400hh.LIZ) {
                            EventBusWrapper.register(this);
                        }
                    }

                    @Override // X.AbstractC1022380cbR, X.InterfaceC549150LYw
                    public final long getTimeout() {
                        int i = C191300hg.LIZ;
                        return TimeUnit.SECONDS.toMillis(C191300hg.LIZ);
                    }

                    @Subscribe(threadMode = ThreadMode.MAIN)
                    public final void onVideoPageChangeEvent(C1232430i4E event) {
                        Aweme aweme;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (C191400hh.LIZ && (aweme = event.LIZ) != null && aweme.getAuthor() != null && isAsyncTaskRunning().get()) {
                            C549160LYx.LIZ(this, false);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        Lazy lazy = SplashAdPopViewManager.LIZ;
                        SplashAdPopViewManager.LIZIZ(System.currentTimeMillis(), -1L, "start_trigger", "EnterHomeSplashAdRegistry");
                        if (!C018L.LIZ) {
                            SplashAdPopViewManager.LIZ("EnterHomeSplashAdTask canShowBySync false: exp off");
                            return false;
                        }
                        if (Intrinsics.areEqual(PopViewManager.LIZLLL("EnterHomeSplashAdRegistry"), Boolean.FALSE)) {
                            SplashAdPopViewManager.LIZ("canShowBySync false: first aweme is not ad");
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.main.guidemanager.SplashAdTask, X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.b = System.currentTimeMillis();
                        if (SplashAdKeva.LIZ().getBoolean("key_enter_home_async_running", false)) {
                            long j = SplashAdKeva.LIZ().getLong("key_enter_home_async_start_time", 0L);
                            Lazy lazy = SplashAdPopViewManager.LIZ;
                            SplashAdPopViewManager.LIZIZ(j, this.b - j, "async_task_not_end", "EnterHomeSplashAdRegistry");
                        }
                        SplashAdKeva.LIZ().storeBoolean("key_enter_home_async_running", true);
                        SplashAdKeva.LIZ().storeLong("key_enter_home_async_start_time", this.b);
                        Lazy lazy2 = SplashAdPopViewManager.LIZ;
                        SplashAdPopViewManager.LIZIZ(this.b, -1L, "async_task_start", "EnterHomeSplashAdRegistry");
                        super.runAsyncTask(context);
                    }

                    @Override // X.AbstractC856610XcG
                    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        if (toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
                            Disposable disposable = this.a;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            if (SplashAdKeva.LIZ().getBoolean("key_enter_home_async_running", false)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                SplashAdKeva.LIZ().storeBoolean("key_enter_home_async_running", false);
                                Lazy lazy = SplashAdPopViewManager.LIZ;
                                SplashAdPopViewManager.LIZIZ(jCurrentTimeMillis, jCurrentTimeMillis - this.b, "async_task_end", "EnterHomeSplashAdRegistry");
                            }
                            if (C191400hh.LIZ) {
                                EventBusWrapper.unregister(this);
                            }
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tc
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CompleteProfileV2Registry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1700;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new CompleteProfileV2Task();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cb
            public static final C1079030e4o LIZIZ = new AbstractC19823812aX<View>() { // from class: X.0e4o
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                /* JADX WARN: Type inference failed for: r7v1, types: [X.0e4q, java.lang.Runnable] */
                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) throws Throwable {
                    final ViewOnTouchListenerC1079040e4p viewOnTouchListenerC1079040e4p;
                    BaseBundle baseBundle;
                    String string;
                    SimpleDraweeView simpleDraweeView;
                    Uri uri;
                    String str;
                    String str2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Pair pair = (Pair) PopViewManager.LIZLLL("C2PinchEntranceTrigger");
                    TextView textView = null;
                    if (pair != null) {
                        viewOnTouchListenerC1079040e4p = (ViewOnTouchListenerC1079040e4p) pair.getFirst();
                        baseBundle = (BaseBundle) pair.getSecond();
                    } else {
                        viewOnTouchListenerC1079040e4p = null;
                        baseBundle = null;
                    }
                    if (baseBundle == null || (string = baseBundle.getString("aid")) == null) {
                        string = "";
                    }
                    if (viewOnTouchListenerC1079040e4p == null) {
                        return null;
                    }
                    if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        if (!viewOnTouchListenerC1079040e4p.g && !((DialogShowingManager) viewOnTouchListenerC1079040e4p.k.getValue()).isSharePanelShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079040e4p.k.getValue()).isCommentPanelShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079040e4p.k.getValue()).isLongPressLayerShowing(true) && !((DialogShowingManager) viewOnTouchListenerC1079040e4p.k.getValue()).isAnyDanmakuPanelShowing(true)) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewOnTouchListenerC1079040e4p.a), R.layout.__res_0x7f0d0854, viewOnTouchListenerC1079040e4p.d, false);
                            viewOnTouchListenerC1079040e4p.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.emy);
                            } else {
                                simpleDraweeView = null;
                            }
                            viewOnTouchListenerC1079040e4p.f = simpleDraweeView;
                            View view = viewOnTouchListenerC1079040e4p.e;
                            if (view != null) {
                                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.emz);
                            }
                            if (viewOnTouchListenerC1079040e4p.b == 0) {
                                if (textView != null) {
                                    textView.setText("双指缩小，切换双列模式");
                                }
                            } else if (textView != null) {
                                textView.setText("双指放大，切换单列模式");
                            }
                            View view2 = viewOnTouchListenerC1079040e4p.e;
                            if (view2 != null) {
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, viewOnTouchListenerC1079040e4p);
                            }
                            View view3 = viewOnTouchListenerC1079040e4p.e;
                            if (view3 != null) {
                                viewOnTouchListenerC1079040e4p.d.addView(view3);
                                viewOnTouchListenerC1079040e4p.g = true;
                            }
                            if (viewOnTouchListenerC1079040e4p.b == 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("res://");
                                sb.append(viewOnTouchListenerC1079040e4p.a.getPackageName());
                                sb.append('/');
                                sb.append(R.drawable.__res_0x7f0814d1);
                                uri = Uri.parse(StringBuilderCache.release(sb));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("res://");
                                sb2.append(viewOnTouchListenerC1079040e4p.a.getPackageName());
                                sb2.append('/');
                                sb2.append(R.drawable.__res_0x7f08154e);
                                uri = Uri.parse(StringBuilderCache.release(sb2));
                            }
                            SimpleDraweeView simpleDraweeView2 = viewOnTouchListenerC1079040e4p.f;
                            if (simpleDraweeView2 != null) {
                                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<com.facebook.imagepipeline.image.ImageInfo>() { // from class: X.0zFT
                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                    public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                                        AnimatedDrawable2 animatedDrawable2;
                                        if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                            final ViewOnTouchListenerC1079040e4p viewOnTouchListenerC1079040e4p2 = viewOnTouchListenerC1079040e4p;
                                            animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animatedDrawable2.getAnimationBackend()) { // from class: X.0zFS
                                                public final int LIZ = 3;

                                                @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                                                public final int getLoopCount() {
                                                    return this.LIZ;
                                                }
                                            });
                                            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0zFU
                                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                                    final ViewOnTouchListenerC1079040e4p viewOnTouchListenerC1079040e4p3 = viewOnTouchListenerC1079040e4p2;
                                                    View view4 = viewOnTouchListenerC1079040e4p3.e;
                                                    if (view4 != null) {
                                                        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0e4r
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                viewOnTouchListenerC1079040e4p3.LIZ(3);
                                                            }
                                                        });
                                                    }
                                                }
                                            });
                                        }
                                    }
                                });
                                simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                            }
                            ?? r7 = new Runnable() { // from class: X.0e4q
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ViewOnTouchListenerC1079040e4p viewOnTouchListenerC1079040e4p2 = viewOnTouchListenerC1079040e4p;
                                    viewOnTouchListenerC1079040e4p2.h = true;
                                    viewOnTouchListenerC1079040e4p2.i = null;
                                }
                            };
                            View view4 = viewOnTouchListenerC1079040e4p.e;
                            if (view4 != null) {
                                TimonTransmit.android_view_View_postDelayed(view4, r7, 500L);
                            }
                            viewOnTouchListenerC1079040e4p.i = r7;
                            if (viewOnTouchListenerC1079040e4p.b == 0) {
                                ViewOnTouchListenerC1079040e4p.f2926m.storeBoolean("key_pinch_guide_shown", true);
                            } else {
                                ViewOnTouchListenerC1079040e4p.f2926m.storeBoolean("key_quit_guide_shown", true);
                            }
                            int i = viewOnTouchListenerC1079040e4p.b;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Pair[] pairArr = new Pair[3];
                            if (i == 0) {
                                str = "homepage_hot";
                            } else {
                                str = "homepage_square";
                            }
                            pairArr[0] = TuplesKt.to("enter_from", str);
                            pairArr[1] = TuplesKt.to("group_id", string);
                            if (i == 0) {
                                str2 = "square_guide_pinch_gesture";
                            } else {
                                str2 = "square_exit_pinch_gesture";
                            }
                            pairArr[2] = TuplesKt.to("component_id", str2);
                            eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_square_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2PinchEntranceGuide", "com.ss.android.ugc.aweme.c2recommend.entrance.guide.C2PinchEntranceGuide", "logPinchGuideShow", "(Ljava/lang/String;I)V", "0");
                        }
                        return viewOnTouchListenerC1079040e4p.e;
                    }
                    throw new IllegalStateException("call in main thread. ");
                }
            };
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final C2RecommendTrigger LIZLLL = C2RecommendTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "C2PinchEntrancePopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(C19429410t7.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11EB
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FirstIMShareDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 2500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.11FO
                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Aweme awemeLIZJ;
                        AbsActivity absActivityLIZIZ;
                        Boolean boolValueOf;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null || !PublishSuccessPopViewUtils.LJII(awemeLIZJ)) {
                            return false;
                        }
                        IExternalService.Companion companion = IExternalService.Companion;
                        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                        if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                            boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.needBlockPublishToast(c16exLIZLLL.LIZLLL));
                        } else {
                            boolValueOf = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolValueOf, bool)) {
                            return false;
                        }
                        IAvatarDecoHintManager iAvatarDecoHintManagerProvideAvatarDecoHintManager = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).legacyService().legacyMainService().provideAvatarDecoHintManager();
                        iAvatarDecoHintManagerProvideAvatarDecoHintManager.reset();
                        PublishSuccessPopViewUtils.LJI(iAvatarDecoHintManagerProvideAvatarDecoHintManager, c16exLIZLLL, awemeLIZJ);
                        if (!PublishSuccessPopViewUtils.LJIIIZ(absActivityLIZIZ, c16exLIZLLL, awemeLIZJ, Intrinsics.areEqual(PopViewManager.LIZLLL("FirstIMShareDialogRegistry"), bool)) || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().popViewTakenOverByReShootGuide(c16exLIZLLL.LIZLLL)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        IMShareDialogRegistryKt.LIZ(context, wrapper);
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return new C19821312a8("CouponGotDialogRegistry", "ActivityH5Registry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CQ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AnchorPopupGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1001;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.16AF
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C11JH<View> c11jh = C16AD.LIZJ.get();
                        if (c11jh != null) {
                            return c11jh.LIZ();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16AD c16ad = C16AD.LIZ;
                        InterfaceC20773616Ap interfaceC20773616Ap = C16AD.LIZIZ.get();
                        if (interfaceC20773616Ap != null) {
                            return interfaceC20773616Ap.canShow();
                        }
                        return false;
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AnchorPopupGuideTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Di
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FansRecommendVisibilitySnackBarGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarRecommendSuccessTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new FansRecommendVisibilitySnackBarTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImDiskCleanDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 2;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC1022380cbR() { // from class: X.10ce
                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        ImTask.callInBackground("ImDiskCleanDialogTask_runAsyncTask", new ACallableS131S0200000_38(this, context, 1));
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ != null) {
                            boolean zIsViewValid = abstractC1866010yY8LIZJ.isViewValid();
                            if (!zIsTeenModeON && zIsViewValid && !zLJIJJLI && ((C1919590zwY) ImDiskCleanDialogSettings.LIZIZ.getValue()).LIZJ()) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
                        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ == null) {
                            return false;
                        }
                        boolean zIsViewValid = abstractC1866010yY8LIZJ.isViewValid();
                        if (ImEnterChatFragmentExp.LIZIZ()) {
                            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            c1736950vByLIZJ.getClass();
                            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                                IMLog.i(" in chat room by fragment not show");
                                return false;
                            }
                        }
                        if (zIsTeenModeON || !zIsViewValid || zLJIJJLI || !((C1919590zwY) ImDiskCleanDialogSettings.LIZIZ.getValue()).LIZJ()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        Intent intent = new Intent(context.LIZJ(), (Class<?>) ImDiskCleanActivity.class);
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivityLIZJ, intent);
                        }
                        int i = C1919600zwZ.LIZJ;
                        IMKevaConfig.Companion.getClass();
                        int diskCleanDialogShowCount = C1750190vXK.LIZ().getDiskCleanDialogShowCount();
                        long diskCleanDialogShowTime = C1750190vXK.LIZ().getDiskCleanDialogShowTime();
                        long diskCleanDialogClickTime = C1750190vXK.LIZ().getDiskCleanDialogClickTime();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if ((diskCleanDialogShowCount >= C1919600zwZ.LIZJ && jCurrentTimeMillis - diskCleanDialogShowTime > C1919600zwZ.LIZIZ) || (diskCleanDialogClickTime > 0 && System.currentTimeMillis() - diskCleanDialogClickTime > C1919600zwZ.LIZIZ)) {
                            C1750190vXK.LIZ().setDiskCleanDialogShowCount(1);
                            C1750190vXK.LIZ().setDiskCleanDialogClickTime(0L);
                        } else {
                            C1750190vXK.LIZ().setDiskCleanDialogShowCount(diskCleanDialogShowCount + 1);
                        }
                        C1750190vXK.LIZ().setDiskCleanDialogShowTime(System.currentTimeMillis());
                        wrapper.LJ();
                        wrapper.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CP
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PinchGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 25;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnCommentListShowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C1049690dJU();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.118n
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AfterPublishAuthGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return BalanceExecutionNormalLow.ID;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AfterPublishAuthGuideTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DY
            public final C1EQ0 LIZ = new AbstractC19823812aX<PopupWindow>() { // from class: X.1EQ0
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) {
                    C1EQ2 c1eq2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                    if (fragmentActivityLIZJ != null && (c1eq2 = (C1EQ2) PopViewManager.LIZLLL("PinTopTabSnackBarPopViewRegistry")) != null) {
                        PinTopTabSnackBar pinTopTabSnackBar = PinTopTabSnackBar.LIZ;
                        InterfaceC983050ba0 interfaceC983050ba0 = c1eq2.LIZ;
                        C1EQ1 c1eq1 = c1eq2.LIZIZ;
                        C1EQ8 c1eq8 = c1eq2.LIZJ;
                        pinTopTabSnackBar.getClass();
                        return PinTopTabSnackBar.LIZ(fragmentActivityLIZJ, interfaceC983050ba0, c1eq1, c1eq8);
                    }
                    return null;
                }
            };
            public final PinTopTabSnackBarTrigger LIZIZ = PinTopTabSnackBarTrigger.LIZ;
            public final C19822912aO LIZJ = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PinTopTabSnackBarPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 53;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return this.LIZIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CG
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityH5Registry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.11FG
                    public String a;

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        String activityH5Url;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
                        CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) PopViewManager.LIZLLL("CouponGotDialogRegistry");
                        if (createBaseAwemeResponse != null) {
                            activityH5Url = createBaseAwemeResponse.getActivityH5Url();
                        } else {
                            activityH5Url = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("activity h5 url: ");
                        sb.append(activityH5Url);
                        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                        if (!TextUtils.isEmpty(activityH5Url)) {
                            String str = (String) PopViewManager.LIZLLL("ActivityH5Registry");
                            this.a = str;
                            if (str != null) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        if (this.a != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open red packaet, url: ");
                            sb.append(this.a);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            C2249061Cth.LIZLLL();
                            C2249061Cth.LJFF.LJI(PublishSuccessPopViewUtils.LIZIZ(context), this.a);
                            wrapper.LIZIZ();
                            return;
                        }
                        wrapper.LIZJ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ch
            public static final C2205111BBy LIZIZ = new AbstractC19823812aX<View>() { // from class: X.1BBy
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZLLL(X.C112J r13) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 246
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2205111BBy.LIZLLL(X.112J):java.lang.Object");
                }
            };
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final com.ss.android.ugc.aweme.c2_base.constant.CardClickGuideTrigger LIZLLL = com.ss.android.ugc.aweme.c2_base.constant.CardClickGuideTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CardClickGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.1193
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "LoginGuideDialogsFinishRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 756;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.0XYI
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // X.AbstractC856610XcG
                    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        super.onPopViewStateChanged(fromState, toState);
                        if (toState == PopViewState.ON_IGNORED || toState == PopViewState.ON_FAILED) {
                            Set<String> set = C807860Vfp.LIZ;
                            C807860Vfp.LIZJ = true;
                            C807860Vfp.LIZ("冷启登录弹窗判断完毕");
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tC
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SignatureOptBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return CameraPositionSearchWaitTime.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfileEditPageTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DuxPopover>() { // from class: X.10TI
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        View view = (View) PopViewManager.LIZLLL("SignatureOptBubbleRegistry");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
                            builder.LJFF = true;
                            builder.setAutoDismissDelayMillis(5000L);
                            String string = context.LIZ.getString(R.string.__res_0x7f11709b);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            builder.setBubbleText(string);
                            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context.LIZ, R.color.__res_0x7f0601d2));
                            Typeface DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
                            Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD, "DEFAULT_BOLD");
                            builder.setTypeface(DEFAULT_BOLD);
                            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.10TJ
                                @Override // X.InterfaceC1036180cxh
                                public final void bubbleShow() {
                                    String str = C10TL.LIZIZ;
                                    C10TK.LIZ().LIZ.storeLong("profile_guide_at_bubble", System.currentTimeMillis());
                                }
                            };
                            builder.getClass();
                            builder.LJIJJLI = interfaceC1036180cxh;
                            DuxPopover duxPopoverBuild = builder.build();
                            if (duxPopoverBuild != null && view != null) {
                                PopoverHelper.LIZ.autoOffsetShow(duxPopoverBuild, view, 48, true, 0, 0);
                            }
                            return duxPopoverBuild;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        List<TextExtraStruct> signatureExtraList = AccountProxyService.userService().getCurUser().getSignatureExtraList();
                        if ((signatureExtraList == null || signatureExtraList.isEmpty()) && !C192374107t.LIZJ(AccountProxyService.userService().getCurUser())) {
                            String str = C10TL.LIZIZ;
                            if (System.currentTimeMillis() - C10TK.LIZ().LIZ.getLong("profile_guide_at_bubble", 0L) > 604800000) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E4
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CommonPublishDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 8000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.11FK
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL);
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        if (c16exLIZLLL != null && awemeLIZJ != null && absActivityLIZIZ != null) {
                            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().showPublishSuccessToast(absActivityLIZIZ, awemeLIZJ);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Boolean boolValueOf;
                        Boolean boolValueOf2;
                        Aweme awemeLIZJ;
                        AbsActivity absActivityLIZIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        boolean z = false;
                        if (c16exLIZLLL == null) {
                            return false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommonPublishDialogRegistry canShowBySync: shoot_way=");
                        sb.append(c16exLIZLLL.LJIIIIZZ);
                        ALog.d("ug_jianying_excitation", StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual(c16exLIZLLL.LJIIIIZZ, "ug_jianying_excitation")) {
                            return false;
                        }
                        IExternalService.Companion companion = IExternalService.Companion;
                        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                        if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                            boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.isNeedHidePublishDialog(c16exLIZLLL.LIZLLL));
                        } else {
                            boolValueOf = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CommonPublishDialogRegistry isQuickShareToStoryNeedHidePublishDialog: ");
                        sb2.append(boolValueOf);
                        ALog.i("CommonPublishDialogTask", StringBuilderCache.release(sb2));
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(boolValueOf, bool)) {
                            return false;
                        }
                        IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                        if (iAvVideoPublishEditModelServiceVideoPublishEditModelService2 != null) {
                            boolValueOf2 = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService2.needBlockPublishToast(c16exLIZLLL.LIZLLL));
                        } else {
                            boolValueOf2 = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CommonPublishDialogRegistry blockPublishToast: ");
                        sb3.append(boolValueOf2);
                        ALog.i("CommonPublishDialogTask", StringBuilderCache.release(sb3));
                        if (Intrinsics.areEqual(boolValueOf2, bool) || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().shouldShowCustomPublishSuccessAlter(c16exLIZLLL.LJI) || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null) {
                            return false;
                        }
                        if (PublishSuccessPopViewUtils.LJIIJ(context, !PublishSuccessPopViewUtils.LJIIIZ(absActivityLIZIZ, c16exLIZLLL, awemeLIZJ, Intrinsics.areEqual(PopViewManager.LIZLLL("SecondIMShareDialogRegistry"), bool)), false) && !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().popViewTakenOverByReShootGuide(c16exLIZLLL.LIZLLL)) {
                            z = true;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("CommonPublishDialogRegistry lastResult: ");
                        sb4.append(z);
                        ALog.i("CommonPublishDialogTask", StringBuilderCache.release(sb4));
                        return z;
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry", "ShareCommentPopRegistry");
            }
        });
        LJIIJ(OtherProfileLoginGuideRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11BV
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "BindPhoneDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11BS
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ != null) {
                            NoticeView noticeViewLIZIZ = myProfileGuideWidgetLIZJ.LIZIZ();
                            if (noticeViewLIZIZ != null) {
                                noticeViewLIZIZ.setIconImage(R.drawable.__res_0x7f08508a);
                                noticeViewLIZIZ.setTitleText(R.string.__res_0x7f110df3);
                                new C11BT(noticeViewLIZIZ, ExtensionsKt.activityFinder(myProfileGuideWidgetLIZJ));
                                if (!C11BT.LIZJ) {
                                    LegacyBindServiceImpl.LJIIJ().LJIIIZ(true);
                                    C11BT.LIZJ = true;
                                }
                                C2263821DcP.LIZIZ.LIZLLL();
                            }
                            return myProfileGuideWidgetLIZJ.LIZIZ();
                        }
                        return null;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r4) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            r0 = 1100(0x44c, float:1.541E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r2 = 1
                            if (r0 != 0) goto L3a
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r4)
                            if (r0 == 0) goto L3b
                            com.ss.android.ugc.aweme.profile.viewmodel.ProfileState r1 = r0.LJFF()
                            java.lang.String r0 = "profileState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            X.1DcP r0 = X.C2263821DcP.LIZIZ
                            boolean r0 = r0.LJIIJ()
                            if (r0 == 0) goto L3b
                            java.lang.String r1 = r1.getFrom()
                            java.lang.String r0 = "from_main"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L3b
                            r1 = 1
                        L32:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto L3d
                            if (r1 == 0) goto L3d
                        L3a:
                            return r2
                        L3b:
                            r1 = 0
                            goto L32
                        L3d:
                            r2 = 0
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BS.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CR
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "BigRedPacketColdBootRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 110;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new BigRedPacketDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cf
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImageFlowSwipeUp";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnEnterImageFlowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<InterfaceC856300Xbl>() { // from class: X.0dhQ
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        C1065910dje c1065910dje = new C1065910dje((ViewStub) fragmentActivityLIZJ.findViewById(R.id.d___res_0x7f0a2023));
                        c1065910dje.LJ();
                        C1061020dbl.LIZIZ("comment_feed_swipe_up_guide");
                        return c1065910dje;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        OnEnterImageFlowTrigger onEnterImageFlowTrigger = OnEnterImageFlowTrigger.LIZ;
                        onEnterImageFlowTrigger.getClass();
                        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(onEnterImageFlowTrigger));
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        return Intrinsics.areEqual(bundle.getString("trigger_from"), "ImageFlowSwipeUp");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tf
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FeedQuickCommentGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CommentListHiddenTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0dUr
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (((Boolean) CommentLongClickReverse.LIZ.getValue()).booleanValue()) {
                            return false;
                        }
                        CommentListHiddenTrigger commentListHiddenTrigger = CommentListHiddenTrigger.LIZ;
                        commentListHiddenTrigger.getClass();
                        C780360UcZ c780360UcZ = (C780360UcZ) PopViewManager.LIZLLL(C0LNW.LIZ(commentListHiddenTrigger));
                        if (c780360UcZ == null) {
                            return false;
                        }
                        if (!C0G0D.LIZLLL(Boolean.valueOf(c780360UcZ.LIZIZ))) {
                            ALog.d("logQuickCommentGuide", "canShowBySync: CommentListHiddenTriggerParam.isCommentSuccess is false");
                            return false;
                        }
                        if (!C1041870d6s.LIZ(c780360UcZ.LIZ)) {
                            ALog.d("logQuickCommentGuide", "canShowBySync: canQuickComment is false");
                            return false;
                        }
                        if (!C1041870d6s.LIZJ()) {
                            ALog.d("logQuickCommentGuide", "canShowBySync: shouldShowGuide is false");
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        boolean z;
                        String str;
                        String string;
                        String string2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null) {
                            View viewFindViewById = fragmentActivityLIZJ.findViewById(R.id.d_j_res_0x7f0a2055);
                            if (viewFindViewById == null) {
                                ALog.d("logQuickCommentGuide", "showPopView: anchorView is null, return");
                            } else {
                                CommentListHiddenTrigger commentListHiddenTrigger = CommentListHiddenTrigger.LIZ;
                                commentListHiddenTrigger.getClass();
                                C780360UcZ c780360UcZ = (C780360UcZ) PopViewManager.LIZLLL(C0LNW.LIZ(commentListHiddenTrigger));
                                if (c780360UcZ != null) {
                                    if (((Number) FeedQuickCommentExperiment.LIZ.getValue()).intValue() == 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    String str2 = "";
                                    if (z) {
                                        Resources resources = context.LIZ.getResources();
                                        if (resources != null && (string2 = resources.getString(R.string.__res_0x7f111bd1)) != null) {
                                            str2 = string2;
                                        }
                                        str = "text";
                                    } else {
                                        Resources resources2 = context.LIZ.getResources();
                                        if (resources2 != null && (string = resources2.getString(R.string.__res_0x7f111bd2)) != null) {
                                            str2 = string;
                                        }
                                        str = "emoji";
                                    }
                                    DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
                                    builder.setBubbleText(str2);
                                    builder.setXOffset(-DuxUnitExtensionKt.dp2px(10));
                                    DuxPopover duxPopoverBuild = builder.build();
                                    duxPopoverBuild.show(viewFindViewById, 8388611, true);
                                    Aweme aweme = c780360UcZ.LIZ;
                                    if (aweme != null) {
                                        String str3 = c780360UcZ.LIZJ;
                                        String groupIdForMob = aweme.getGroupIdForMob();
                                        String authorUid = aweme.getAuthorUid();
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str3);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", groupIdForMob);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
                                        eventMapBuilderNewBuilder.appendParamIfNotNull("guide_type", str);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("press_comment_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.FeedCommentStatistics", "mobFeedQuickCommentGuideShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                                    }
                                    C1041870d6s.LIZLLL();
                                    return duxPopoverBuild;
                                }
                            }
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D7
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupCommerceVideoRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EcommerceVideoTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ActivityPopupTask() { // from class: X.0fkR
                    {
                        C1143070fk6.LIZJ = "feed_ecommerce_video_or_live";
                    }

                    @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask, X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        super.showPopView(context, wrapper);
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11BI
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "InfringementRemindRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 800;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11BF
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3 A[EDGE_INSN: B:47:0x00d3->B:48:0x00d4 BREAK  A[LOOP:0: B:20:0x005e->B:63:0x005e]] */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r13) {
                        /*
                            r12 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                            r0 = 800(0x320, float:1.121E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r6 = 1
                            if (r0 == 0) goto Lf
                            return r6
                        Lf:
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r13)
                            if (r0 == 0) goto Ld3
                            com.ss.android.ugc.aweme.profile.viewmodel.ProfileState r1 = r0.LJFF()
                            java.lang.String r0 = "profileState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r1 = r1.getFrom()
                            java.lang.String r0 = "from_main"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto Ld3
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            if (r0 == 0) goto Ld3
                            com.ss.android.ugc.aweme.profile.model.InfringementReportRemindInfo r7 = r0.infringementReportRemindInfo
                            if (r7 == 0) goto Ld3
                            java.lang.String r0 = r7.getRemindText()
                            boolean r0 = android.text.TextUtils.isEmpty(r0)
                            if (r0 != 0) goto Ld3
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            if (r0 == 0) goto Ld3
                            java.lang.String r5 = r0.getUid()
                            boolean r0 = android.text.TextUtils.isEmpty(r5)
                            if (r0 != 0) goto Ld3
                            java.util.List r0 = X.C11BG.LIZ()
                            java.util.Iterator r11 = r0.iterator()
                        L5e:
                            boolean r0 = r11.hasNext()
                            if (r0 == 0) goto Lcd
                            java.lang.Object r9 = r11.next()
                            X.11BH r9 = (X.C11BH) r9
                            if (r9 == 0) goto L5e
                            java.lang.String r0 = r9.LIZIZ
                            boolean r0 = android.text.TextUtils.equals(r0, r5)
                            if (r0 == 0) goto L5e
                            java.lang.String r1 = r9.LIZ
                            java.lang.String r0 = r7.getUniqueId()
                            boolean r0 = android.text.TextUtils.equals(r1, r0)
                            r0 = r0 ^ 1
                            if (r0 != 0) goto Lcd
                            long r1 = r9.LIZJ
                            r3 = 0
                            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                            if (r0 <= 0) goto Ldd
                            long r2 = java.lang.System.currentTimeMillis()
                            long r0 = r9.LIZJ
                            int r8 = r7.getShowDayLimit()
                            java.util.Calendar r4 = java.util.Calendar.getInstance()
                            r4.setTimeInMillis(r2)
                            java.util.Calendar r2 = java.util.Calendar.getInstance()
                            r2.setTimeInMillis(r0)
                            if (r8 >= 0) goto La5
                            r8 = 3
                        La5:
                            r0 = 6
                            int r10 = r4.get(r0)
                            int r4 = r4.get(r6)
                            int r3 = r2.get(r0)
                            int r2 = r2.get(r6)
                            r1 = 0
                        Lb7:
                            if (r2 >= r4) goto Lcf
                            int r0 = r2 % 4
                            if (r0 != 0) goto Lc1
                            int r0 = r2 % 100
                            if (r0 != 0) goto Lca
                        Lc1:
                            int r0 = r2 % 400
                            if (r0 == 0) goto Lca
                            int r1 = r1 + 365
                        Lc7:
                            int r2 = r2 + 1
                            goto Lb7
                        Lca:
                            int r1 = r1 + 366
                            goto Lc7
                        Lcd:
                            r1 = 1
                            goto Ld4
                        Lcf:
                            int r10 = r10 - r3
                            int r1 = r1 + r10
                            if (r1 >= r8) goto Ldd
                        Ld3:
                            r1 = 0
                        Ld4:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto Le6
                            if (r1 == 0) goto Le6
                            return r6
                        Ldd:
                            int r1 = r9.LIZLLL
                            int r0 = r7.getShowDetailCountLimit()
                            if (r1 < r0) goto L5e
                            goto Ld3
                        Le6:
                            r6 = 0
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BF.canShowBySync(X.112J):boolean");
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:29:0x00be, code lost:
                    
                        r4.LIZIZ(r2);
                     */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZLLL(X.C112J r16) {
                        /*
                            Method dump skipped, instructions count: 283
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BF.LIZLLL(X.112J):java.lang.Object");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SecondIMShareDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 7000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.11FJ
                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Aweme awemeLIZJ;
                        AbsActivity absActivityLIZIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null || !PublishSuccessPopViewUtils.LJIIJ(context, PublishSuccessPopViewUtils.LJIIIZ(absActivityLIZIZ, c16exLIZLLL, awemeLIZJ, Intrinsics.areEqual(PopViewManager.LIZLLL("SecondIMShareDialogRegistry"), Boolean.TRUE)), false) || IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().popViewTakenOverByReShootGuide(c16exLIZLLL.LIZLLL)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        IMShareDialogRegistryKt.LIZ(context, wrapper);
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tK
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentTabGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MomentTabTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DuxPopover>() { // from class: X.10UG
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Boolean boolValueOf;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!AccountProxyService.userService().isLogin() || ((Keva) MomentTabBubbleUtils.LIZ.getValue()).getInt(MomentTabBubbleUtils.LIZ(), 0) >= 1) {
                            return false;
                        }
                        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ != null) {
                            boolValueOf = Boolean.valueOf(myProfileGuideWidgetLIZJ.LJIILIIL());
                        } else {
                            boolValueOf = null;
                        }
                        if (C098S.LIZIZ(boolValueOf)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Boolean boolValueOf;
                        ProfileBubbleManager profileBubbleManager;
                        PandaTabLayout pandaTabLayout;
                        View view;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null || !C19512111Fk.LIZIZ.isInMainPageProfile(fragmentActivityLIZJ)) {
                            return null;
                        }
                        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ != null) {
                            boolValueOf = Boolean.valueOf(myProfileGuideWidgetLIZJ.LJIILIIL());
                        } else {
                            boolValueOf = null;
                        }
                        if (C098S.LIZIZ(boolValueOf)) {
                            return null;
                        }
                        C10TZ c10tz = C10WB.LIZIZ(context).f;
                        if (c10tz != null && (pandaTabLayout = (PandaTabLayout) c10tz.LIZLLL(PandaTabLayout.class)) != null) {
                            Object objLJLJJLL = pandaTabLayout.LJLJJLL(pandaTabLayout.C40(24));
                            if ((objLJLJJLL instanceof View) && (view = (View) objLJLJJLL) != null && !pandaTabLayout.LJJIZ().LJ()) {
                                ProfileBubbleManager profileBubbleManager2 = pandaTabLayout.LJJIZ().q;
                                profileBubbleManager2.getClass();
                                final MomentTabBubbleManager momentTabBubbleManager = (MomentTabBubbleManager) profileBubbleManager2.LJIILL.getValue();
                                momentTabBubbleManager.LIZJ = view;
                                if (view.getWidth() == 0) {
                                    View view2 = momentTabBubbleManager.LIZJ;
                                    if (view2 != null) {
                                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.10UH
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                momentTabBubbleManager.LIZLLL.invoke();
                                            }
                                        });
                                    }
                                } else {
                                    momentTabBubbleManager.LIZLLL.invoke();
                                }
                            }
                        }
                        C10TZ c10tz2 = C10WB.LIZIZ(context).f;
                        if (c10tz2 == null || (profileBubbleManager = c10tz2.q) == null) {
                            return null;
                        }
                        return ((MomentTabBubbleManager) profileBubbleManager.LJIILL.getValue()).LIZIZ;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CS
            public static final BigRedPacketDialogTask LIZIZ = new BigRedPacketDialogTask();
            public static final BigRedPacketCompensateTrigger LIZJ = BigRedPacketCompensateTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "BigRedPacketCompensateTask";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dh
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RPPopupRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FeedRedPacketOpenTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.0XVv
                    public String a;

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        String str = (String) PopViewManager.LIZLLL("RPPopupRegistry");
                        this.a = str;
                        if (str != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        if (this.a != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("open red packaet, url: ");
                            sb.append(this.a);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            C2249061Cth.LIZLLL();
                            C2249061Cth.LJFF.LJI(context.LIZJ(), this.a);
                            wrapper.LIZIZ();
                            return;
                        }
                        wrapper.LIZJ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10th
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentFusionObdRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 90;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MomentFusionTransPopTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.10IG
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!C039I.LIZIZ && C039I.LIZ().getBoolean("key_obd_show_comment", true)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Fragment fragmentLJ = context.LJ();
                        String string = null;
                        if (fragmentLJ == null) {
                            return null;
                        }
                        DetailFeedPopViewTrigger detailFeedPopViewTrigger = DetailFeedPopViewTrigger.LIZ;
                        detailFeedPopViewTrigger.getClass();
                        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(detailFeedPopViewTrigger));
                        C107F c107f = MomentFusionObdDialog.Companion;
                        if (baseBundle != null) {
                            string = baseBundle.getString("enter_from");
                        }
                        c107f.getClass();
                        MomentFusionObdDialog momentFusionObdDialog = new MomentFusionObdDialog();
                        Bundle arguments = momentFusionObdDialog.getArguments();
                        if (arguments == null) {
                            arguments = new Bundle();
                        }
                        arguments.putString("enter_from", string);
                        momentFusionObdDialog.setArguments(arguments);
                        momentFusionObdDialog.show(fragmentLJ.getChildFragmentManager(), "MomentFusionObdDialog");
                        return momentFusionObdDialog;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CO
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CmtNewGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 27;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnCommentListShowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0dJO
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentManager supportFragmentManager;
                        InterfaceC1048370dHM interfaceC1048370dHM;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null && (interfaceC1048370dHM = (InterfaceC1048370dHM) C1056400dUJ.LIZ(InterfaceC1048370dHM.class, supportFragmentManager.findFragmentByTag("comment_page"))) != null) {
                            return interfaceC1048370dHM.eo0();
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v4
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HtsEasyAccountSwitchDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new HtsEasyAccountSwitchDialogTask();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, X.12aS] */
            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = C19823312aS.LIZ;
                }
                return (AbstractC19823412aT) callScope.getCallResult().value;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cw
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AutoPlayEnableGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AutoPlayEnableGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC1674580tZN() { // from class: X.0tZJ
                    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZ
                            r0.getClass()
                            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LJFF()
                            r6 = 1
                            r2 = 0
                            if (r0 == 0) goto L67
                            java.lang.String r0 = "auto_play_enable_guide_key"
                            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo.LIZ(r0)
                            if (r0 != 0) goto L67
                            r5 = 1
                        L1b:
                            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZ()
                            if (r0 == 0) goto L5e
                            java.lang.String r0 = "ap_had_opened"
                            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo.LIZ(r0)
                            if (r0 != 0) goto L5e
                            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo.LIZIZ()
                            java.lang.String r0 = "ap_guide_close_times"
                            int r1 = r1.getInt(r0, r2)
                            r0 = 3
                            if (r1 >= r0) goto L5e
                            com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo.LIZIZ()
                            java.lang.String r0 = "ap_guide_show_time"
                            r3 = 0
                            long r1 = r1.getLong(r0, r3)
                            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                            if (r0 == 0) goto L65
                            long r3 = java.lang.System.currentTimeMillis()
                            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayConfig r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment.LIZIZ()
                            int r0 = r0.LIZLLL()
                            int r0 = r0 * 60
                            int r0 = r0 * 60
                            int r0 = r0 * 1000
                            long r3 = r3 - r1
                            long r1 = (long) r0
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L65
                        L5e:
                            r0 = 0
                        L5f:
                            if (r5 != 0) goto L64
                            if (r0 != 0) goto L64
                            r6 = 0
                        L64:
                            return r6
                        L65:
                            r0 = 1
                            goto L5f
                        L67:
                            r5 = 0
                            goto L1b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1674540tZJ.canShowBySync(X.112J):boolean");
                    }

                    @Override // X.AbstractC856610XcG
                    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        super.onPopViewStateChanged(fromState, toState);
                        if (toState == PopViewState.ON_SHOWED) {
                            AutoPlayExperiment.LIZ.getClass();
                            if (AutoPlayExperiment.LJFF()) {
                                AutoPlayRepo.LIZJ("auto_play_enable_guide_key", true);
                            }
                            if (AutoPlayExperiment.LIZ()) {
                                AutoPlayRepo.LIZIZ().storeLong("ap_guide_show_time", System.currentTimeMillis());
                            }
                        }
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            wrapper.LIZJ();
                            return;
                        }
                        AutoPlayExperiment.LIZ.getClass();
                        if (AutoPlayExperiment.LIZ()) {
                            AbstractC1674580tZN.LJFF(fragmentActivityLIZJ, wrapper, true).show();
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tj
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ThemeSettingGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 40000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824112aa<DialogFragment>() { // from class: X.0yXj
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                        Context context2 = context.LIZ;
                        FragmentManager supportFragmentManager = null;
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                        }
                        return c2397761Imx.showThemeSettingGuideByPopViewManager(supportFragmentManager, "message");
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!LJFF(context, 40000)) {
                            return false;
                        }
                        if (C1865400yX9.LIZIZ(40000)) {
                            return true;
                        }
                        if (!C1865400yX9.LIZ() || (abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context)) == null) {
                            return false;
                        }
                        boolean userVisibleHint = abstractC1866010yY8LIZJ.getUserVisibleHint();
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ2 = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ2 == null) {
                            return false;
                        }
                        boolean zIsViewValid = abstractC1866010yY8LIZJ2.isViewValid();
                        if (ImEnterChatFragmentExp.LIZIZ()) {
                            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            c1736950vByLIZJ.getClass();
                            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                                IMLog.i(" in chat room by fragment not show");
                                return false;
                            }
                        }
                        if (!userVisibleHint || !zIsViewValid || !C2397761Imx.LIZIZ.shouldShowThemeSettingGuide()) {
                            return false;
                        }
                        return true;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t4
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RecListEditRemarkNameGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 11000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return VerticalRecUserFollowPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return RelationService.INSTANCE.followService().LIZJ("RecListEditRemarkNameGuideRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v5
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HtsEasyAccountSwitchBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new HtsEasyAccountSwitchBubbleTask();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, X.12aS] */
            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = C19823312aS.LIZ;
                }
                return (AbstractC19823412aT) callScope.getCallResult().value;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bl
            public static final C19822912aO LIZIZ = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "GoldLikeGuidePopoverRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return GoldLikeGuidePopoverTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new GoldLikeGuidePopover();
            }
        });
        LJIIJ(LoginAndContactGuideRegistry.LIZ);
        LJIIJ(new XrLowPopViewRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E8
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FansToolsDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 6000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new FansToolsDialogTask();
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.16cN
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CacheClearViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return CacheClearTipsView.b;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CacheClearTipsView.CacheClearTipsTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10sy
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "VerticalRecUserFollowGuideFillFlowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 15000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return VerticalRecUserFollowPopViewTrigger.LIZ;
            }

            public final C10YT LIZ() {
                return (C10YT) PopViewManager.LIZLLL("key_familiar_scene_popview_trigger_params");
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                String str;
                String str2;
                C10YT c10ytLIZ;
                C10YT c10ytLIZ2;
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                C10YT c10ytLIZ3 = LIZ();
                if (c10ytLIZ3 == null || (str = c10ytLIZ3.LIZJ) == null) {
                    str = "";
                }
                C10YT c10ytLIZ4 = LIZ();
                Integer numValueOf = null;
                if (c10ytLIZ4 != null) {
                    str2 = c10ytLIZ4.LJII;
                } else {
                    str2 = null;
                }
                boolean z = false;
                if (!Intrinsics.areEqual(str2, "recommend_user_dialog") && C19311110a2.LIZ(LIZ())) {
                    RecommendType.Companion.getClass();
                    List<Integer> list = C19322810bv.LIZLLL;
                    C10YT c10ytLIZ5 = LIZ();
                    if (c10ytLIZ5 != null) {
                        numValueOf = Integer.valueOf(c10ytLIZ5.LJ);
                    }
                    if (!CollectionsKt___CollectionsKt.contains(list, numValueOf) && (((c10ytLIZ = LIZ()) == null || c10ytLIZ.LJ != 18) && ((c10ytLIZ2 = LIZ()) == null || c10ytLIZ2.LJ != 201))) {
                        z = true;
                    }
                }
                return c19512111Fk.getFamiliarProfileGuideFillFlowTask("recommend_user_vertical_list_after_follow", str, "follow_on_card", z);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D0
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SideBarEntryAnimRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return SideBarEntryAnimTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C0XUG();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D6
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ElderModeDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 110;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FeedSlideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824012aZ<Dialog>() { // from class: X.0c7u
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return this.c.get();
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        try {
                            C972020bID c972020bID = C972020bID.LIZ;
                            Context context2 = context.LIZ;
                            c972020bID.getClass();
                            C972020bID.LIZ(context2);
                            C549160LYx.LIZ(this, true);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.eld.dia13.eld1", "ruasta", "java/lang/Exception", ProfileManager.VERSION);
                            C549160LYx.LIZ(this, true);
                        }
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C972020bID c972020bID = C972020bID.LIZ;
                        Context context2 = context.LIZ;
                        c972020bID.getClass();
                        Intrinsics.checkNotNullParameter(context2, "context");
                        C972020bID.LIZJ = true;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        C1317630kHe c1317630kHe = C1317600kHb.LJJJJIZL;
                        int i = (gregorianCalendar.get(1) * 365) + gregorianCalendar.get(6);
                        c1317630kHe.getClass();
                        C1317600kHb.LJJJJJ.storeInt("key_last_elder_dialog_popup_time", i);
                        ElderModeDialog elderModeDialog = new ElderModeDialog(context2, C972020bID.LIZIZ);
                        elderModeDialog.setOnClickEnterButtonListener(new ACListenerS16S0200000_2(context2, elderModeDialog, 407));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(elderModeDialog);
                        return elderModeDialog;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            X.0bID r0 = X.C972020bID.LIZ
                            r0.getClass()
                            X.0kHe r0 = X.C1317600kHb.LJJJJIZL
                            r0.getClass()
                            X.0bAC r0 = X.C1317630kHe.LIZIZ()
                            r3 = 0
                            if (r0 == 0) goto L4f
                            X.C972020bID.LJ = r0
                            boolean r0 = X.C972020bID.LIZJ
                            if (r0 != 0) goto L4f
                            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
                            boolean r0 = r0.isElderModeEnable()
                            if (r0 != 0) goto L4f
                            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
                            boolean r0 = r0.isGuestMode()
                            if (r0 != 0) goto L4f
                            X.0bAC r0 = X.C972020bID.LJ
                            r6 = 0
                            java.lang.String r5 = "dialogConfig"
                            if (r0 != 0) goto L3b
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                            r0 = r6
                        L3b:
                            int r0 = r0.LIZ()
                            if (r0 != 0) goto L50
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto L49
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                            r0 = r6
                        L49:
                            int r0 = r0.LJ()
                            if (r0 != 0) goto L50
                        L4f:
                            return r3
                        L50:
                            int r2 = X.C673702dI.LIZ()
                            int r4 = X.C972020bID.LIZLLL
                            r1 = 1
                            if (r4 != 0) goto L91
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto L61
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                            r0 = r6
                        L61:
                            int r0 = r0.LJ()
                            if (r0 == 0) goto L81
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto L6f
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                            r0 = r6
                        L6f:
                            int r0 = r0.LJ()
                            if (r2 < r0) goto L81
                            com.bytedance.keva.Keva r1 = X.C1317600kHb.LJJJJJ
                            java.lang.String r0 = "key_is_from_install"
                            boolean r0 = r1.getBoolean(r0, r3)
                            if (r0 == 0) goto L81
                        L7f:
                            r3 = 1
                            return r3
                        L81:
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto L8f
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        L88:
                            int r0 = r6.LIZ()
                            if (r0 == 0) goto L4f
                            goto L7f
                        L8f:
                            r6 = r0
                            goto L88
                        L91:
                            java.util.GregorianCalendar r2 = new java.util.GregorianCalendar
                            r2.<init>()
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto L9e
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                            r0 = r6
                        L9e:
                            int r0 = r0.LIZ()
                            if (r0 == 0) goto L4f
                            int r0 = r2.get(r1)
                            int r1 = r0 * 365
                            r0 = 6
                            int r0 = r2.get(r0)
                            int r1 = r1 + r0
                            int r1 = r1 - r4
                            X.0bAC r0 = X.C972020bID.LJ
                            if (r0 != 0) goto Lbf
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        Lb8:
                            int r0 = r6.LIZ()
                            if (r1 < r0) goto L4f
                            goto L7f
                        Lbf:
                            r6 = r0
                            goto Lb8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1004070c7u.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CT
            public static final LostUserBigRedPacketDialogTask LIZIZ = new LostUserBigRedPacketDialogTask();
            public static final BigRedPacketCompensateTrigger LIZJ = BigRedPacketCompensateTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "LostUserBigRedPacketCompensateTask";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return CameraPositionSearchWaitTime.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new MaterialSchemaAppForegroundDialogRegistry());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CX
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HomePagePinTopSnackBarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return HomePagePinTopTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C1BYY();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E6
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PublishSuccessCustomAlterSnackBarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10200;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11FL
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
                        if (c16exLIZLLL == null || absActivityLIZIZ == null) {
                            return null;
                        }
                        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().showCustomPublishSuccessAlter(absActivityLIZIZ, c16exLIZLLL.LJI);
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        if (c16exLIZLLL == null || Intrinsics.areEqual(c16exLIZLLL.LJIIIIZZ, "ug_jianying_excitation")) {
                            return false;
                        }
                        IExternalService.Companion companion = IExternalService.Companion;
                        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().needBlockPublishToast(c16exLIZLLL.LIZLLL)) {
                            return false;
                        }
                        Object obj = c16exLIZLLL.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(obj, "getArgs(...)");
                        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isHasLandedToFamiliarAfterPublish() && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateEnable() && IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateObdRunningOrToShow() && !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isQuickShareToStory(obj)) {
                            return false;
                        }
                        return IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().shouldShowCustomPublishSuccessAlter(c16exLIZLLL.LJI);
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry", "InterestPopViewRegistry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CC
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImPlaneHomepageGuideRegistry2";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 12000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MainPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C20612415eR();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Ci
            public static final C549180LYz LIZIZ = new C549180LYz();
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final VRDetailDoubleClickTrigger LIZLLL = VRDetailDoubleClickTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "VRDetailDoubleClickPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bm
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImageSnackbarGuidePopupRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10001;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ImageSnackbarGuidePopupTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0ezi
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ezj, android.os.CountDownTimer, java.lang.Object] */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity fragmentActivityLIZJ;
                        final long jPow;
                        int height;
                        View containerView;
                        C1114300ezh c1114300ezh;
                        Intrinsics.checkNotNullParameter(context, "context");
                        ImageSnackbarGuidePopupTrigger imageSnackbarGuidePopupTrigger = ImageSnackbarGuidePopupTrigger.LIZ;
                        imageSnackbarGuidePopupTrigger.getClass();
                        C1111590evK c1111590evK = (C1111590evK) PopViewManager.LIZLLL(C0LNW.LIZ(imageSnackbarGuidePopupTrigger));
                        C1114300ezh c1114300ezh2 = null;
                        if (c1111590evK == null || (fragmentActivityLIZJ = context.LIZJ()) == null) {
                            return null;
                        }
                        final C1114300ezh c1114300ezh3 = new C1114300ezh(c1111590evK, fragmentActivityLIZJ);
                        if (!c1114300ezh3.LIZJ.isShowing()) {
                            CountDownTimerC1114320ezj countDownTimerC1114320ezj = c1114300ezh3.LJ;
                            if (countDownTimerC1114320ezj != null) {
                                countDownTimerC1114320ezj.cancel();
                            }
                            WeakReference<C1114300ezh> weakReference = C1114300ezh.LJI;
                            if (weakReference != null && (c1114300ezh = weakReference.get()) != null) {
                                if (c1114300ezh.LIZJ.isShowing()) {
                                    c1114300ezh2 = c1114300ezh;
                                }
                                if (c1114300ezh2 != null) {
                                    c1114300ezh2.LIZ();
                                }
                            }
                            if (5000 / 10 == 0) {
                                jPow = 1;
                            } else {
                                jPow = (long) Math.pow(10.0d, ((int) Math.log10(5000L)) - 1);
                            }
                            ?? r4 = new CountDownTimer(jPow) { // from class: X.0ezj
                                public AsyncContext _async_context;

                                @Override // android.os.CountDownTimer
                                public final void onTick(long j) {
                                }

                                @Override // android.os.CountDownTimer
                                public final void onFinish() {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        c1114300ezh3.LIZ();
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }
                            };
                            c1114300ezh3.LJ = r4;
                            CallbackContextCarrier.captureAndSet(r4);
                            r4.start();
                            try {
                                View viewFindViewById = c1114300ezh3.LIZ.findViewById(android.R.id.content);
                                if (viewFindViewById != null) {
                                    PopupWindow popupWindow = c1114300ezh3.LIZJ;
                                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility != null && (containerView = bottomTabAbility.getContainerView()) != null) {
                                        height = containerView.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, viewFindViewById, 81, 0, (height + C1019620cWz.LIZ(c1114300ezh3.LIZ)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        c1114300ezh3.LIZIZ.setAccessibilityPaneTitle(c1114300ezh3.LJFF);
                                    } else {
                                        c1114300ezh3.LIZIZ.announceForAccessibility(c1114300ezh3.LJFF);
                                    }
                                    c1114300ezh3.LIZLLL.onGuideShow();
                                    C1114300ezh.LJI = new WeakReference<>(c1114300ezh3);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.des.gui.ima39", "s", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        return c1114300ezh3.LIZJ;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tn
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentFusionTransPopRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return DetailFeedPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC1022380cbR() { // from class: X.10tm
                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.AbstractC1022380cbR, X.InterfaceC549150LYw
                    public final long getTimeout() {
                        return Long.MAX_VALUE;
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        PopViewManager.LJIIL(context, MomentFusionTransPopTrigger.LIZ, new InterfaceC19823112aQ() { // from class: X.10to
                            @Override // X.InterfaceC19823112aQ
                            public final void onTriggerStart() {
                            }

                            @Override // X.InterfaceC19823112aQ
                            public final void onTriggerEnd(AbstractC19822712aM endReason) {
                                Intrinsics.checkNotNullParameter(endReason, "endReason");
                                C549160LYx.LIZ(this.LIZ, true);
                            }
                        });
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        String string;
                        Intrinsics.checkNotNullParameter(context, "context");
                        DetailFeedPopViewTrigger detailFeedPopViewTrigger = DetailFeedPopViewTrigger.LIZ;
                        detailFeedPopViewTrigger.getClass();
                        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(detailFeedPopViewTrigger));
                        if (baseBundle != null) {
                            string = baseBundle.getString("event_type");
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, "close_friends_moment") && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        wrapper.LIZIZ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E7
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ReShootGuideSnackBarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11FM
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        boolean z = false;
                        if (c16exLIZLLL == null) {
                            return false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommonPublishDialogRegistry canShowBySync: shoot_way=");
                        sb.append(c16exLIZLLL.LJIIIIZZ);
                        ALog.d("ug_jianying_excitation", StringBuilderCache.release(sb));
                        if (Intrinsics.areEqual(c16exLIZLLL.LJIIIIZZ, "ug_jianying_excitation")) {
                            return false;
                        }
                        String str = null;
                        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().shouldShowCustomPublishSuccessAlter(c16exLIZLLL.LJI)) {
                            return false;
                        }
                        CreateBaseAwemeResponse createBaseAwemeResponse = c16exLIZLLL.LJI;
                        if (createBaseAwemeResponse != null) {
                            str = createBaseAwemeResponse.itemAwemeId;
                        }
                        String str2 = (String) PopViewManager.LIZLLL("InterestPopViewRegistry");
                        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && Intrinsics.areEqual(str2, str)) {
                            z = true;
                        }
                        return PublishSuccessPopViewUtils.LJIIJ(context, !z, true);
                    }

                    /* JADX WARN: Type inference failed for: r0v25, types: [T, kotlin.Unit] */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Boolean boolValueOf;
                        Boolean boolValueOf2;
                        String innerPushEnterFrom;
                        Intrinsics.checkNotNullParameter(context, "context");
                        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
                        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL);
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (!(fragmentActivityLIZJ instanceof FragmentActivity)) {
                            fragmentActivityLIZJ = null;
                        }
                        if (c16exLIZLLL != null && awemeLIZJ != null && fragmentActivityLIZJ != null) {
                            IExternalService.Companion companion = IExternalService.Companion;
                            IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                            if (iAvVideoPublishEditModelServiceVideoPublishEditModelService != null) {
                                boolValueOf = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService.isQuickShareToStory(c16exLIZLLL.LIZLLL));
                            } else {
                                boolValueOf = null;
                            }
                            Boolean bool = Boolean.TRUE;
                            if (!Intrinsics.areEqual(boolValueOf, bool)) {
                                IAvVideoPublishEditModelService iAvVideoPublishEditModelServiceVideoPublishEditModelService2 = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService();
                                if (iAvVideoPublishEditModelServiceVideoPublishEditModelService2 != null) {
                                    boolValueOf2 = Boolean.valueOf(iAvVideoPublishEditModelServiceVideoPublishEditModelService2.needBlockPublishToast(c16exLIZLLL.LIZLLL));
                                } else {
                                    boolValueOf2 = null;
                                }
                                if (!Intrinsics.areEqual(boolValueOf2, bool)) {
                                    Object obj = c16exLIZLLL.LIZLLL;
                                    Intrinsics.checkNotNullExpressionValue(obj, "getArgs(...)");
                                    IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().is24Story(obj);
                                    if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isHasLandedToFamiliarAfterPublish() || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateEnable() || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateObdRunningOrToShow() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isQuickShareToStory(obj)) {
                                        CallScope callScope = new CallScope();
                                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                        if (!callScope.getHasMatched()) {
                                            callScope.getCallResult().value = Unit.INSTANCE;
                                        }
                                        callScope.getCallResult();
                                        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
                                        if (imMainProxy == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null) {
                                            innerPushEnterFrom = "personal_homepage";
                                        }
                                        return IExternalService.Companion.getOrDefault$default(companion, null, 1, null).draftService().tryGetReshootGuideAfterPublish(fragmentActivityLIZJ, c16exLIZLLL.LIZLLL, PrivacyPermissionService.LIZIZ.LIZ(awemeLIZJ), innerPushEnterFrom);
                                    }
                                }
                            }
                        }
                        return null;
                    }
                };
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry", "InterestPopViewRegistry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11BQ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CompletePhoneRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1200;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11BN
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) throws JSONException {
                        Intrinsics.checkNotNullParameter(context, "context");
                        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
                        if (myProfileGuideWidgetLIZJ == null) {
                            return null;
                        }
                        NoticeView noticeViewLIZIZ = myProfileGuideWidgetLIZJ.LIZIZ();
                        if (noticeViewLIZIZ != null) {
                            noticeViewLIZIZ.setIconImage(R.drawable.__res_0x7f085091);
                            noticeViewLIZIZ.setTitleText(R.string.__res_0x7f110df1);
                            final C11BO c11bo = new C11BO(noticeViewLIZIZ);
                            if (c11bo.LIZJ() && c11bo.LIZJ) {
                                c11bo.LJ = "personal_homepage";
                                if (!c11bo.LIZLLL) {
                                    if (c11bo.LIZJ()) {
                                        c11bo.LIZLLL = true;
                                        if (c11bo.LIZJ) {
                                            noticeViewLIZIZ.setTitleText(R.string.__res_0x7f110df1);
                                        } else {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("show_from", c11bo.LJ);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.per37", "osm", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            MobClick mobClickObtain = MobClick.obtain();
                                            mobClickObtain.setEventName("profile_tip_show");
                                            mobClickObtain.setLabelName("profile_edit_link");
                                            mobClickObtain.setJsonObject(jSONObject);
                                            MobClickHelper.onEvent(mobClickObtain);
                                            if (TextUtils.isEmpty(null)) {
                                                c11bo.LIZ.setTitleText(R.string.__res_0x7f1166a9);
                                            } else {
                                                c11bo.LIZ.setTitleText((String) null);
                                            }
                                        }
                                        c11bo.LIZ.setVisibility(0);
                                        c11bo.LIZ.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: X.11BP
                                            public final /* synthetic */ String LIZ = "personal_homepage";
                                            public final /* synthetic */ boolean LIZIZ = false;

                                            @Override // X.InterfaceC1451305fQ
                                            public final void onCloseClick() {
                                                C11BO c11bo2 = c11bo;
                                                if (c11bo2.LIZJ) {
                                                    SharePrefCache.inst().getHasEnterBindPhone().LIZLLL(Boolean.TRUE, false);
                                                } else {
                                                    c11bo2.LIZIZ();
                                                }
                                                c11bo.LIZ(this.LIZIZ);
                                            }

                                            @Override // X.InterfaceC1451305fQ
                                            public final void onItemClick() throws JSONException {
                                                String str;
                                                if (!c11bo.LIZJ) {
                                                    JSONObject jSONObject2 = new JSONObject();
                                                    try {
                                                        jSONObject2.put("click_from", this.LIZ);
                                                    } catch (JSONException e2) {
                                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.w.PerfectUserInfoGuide$2", "oitcl", "org/json/JSONException", ProfileManager.VERSION);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                    }
                                                    MobClick mobClickObtain2 = MobClick.obtain();
                                                    mobClickObtain2.setEventName("profile_tip_click");
                                                    mobClickObtain2.setLabelName("profile_edit_link");
                                                    mobClickObtain2.setJsonObject(jSONObject2);
                                                    MobClickHelper.onEvent(mobClickObtain2);
                                                }
                                                C11BO c11bo2 = c11bo;
                                                if (c11bo2.LIZJ) {
                                                    if (TextUtils.equals("personal_homepage", c11bo2.LJ)) {
                                                        str = "personal_home";
                                                    } else {
                                                        str = "";
                                                    }
                                                    ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) c11bo2.LIZIZ, str, null, null);
                                                    MobClick mobClickObtain3 = MobClick.obtain();
                                                    mobClickObtain3.setEventName("tip_click");
                                                    mobClickObtain3.setLabelName("mobile_link");
                                                    MobClickHelper.onEvent(mobClickObtain3);
                                                    SharePrefCache.inst().getHasEnterBindPhone().LIZLLL(Boolean.TRUE, false);
                                                } else {
                                                    C2249061Cth.LIZLLL();
                                                    C2249061Cth.LJFF.LJIIIZ("aweme://profile_edit");
                                                    c11bo2.LIZIZ();
                                                }
                                                c11bo.LIZ(this.LIZIZ);
                                            }
                                        });
                                    } else {
                                        noticeViewLIZIZ.setVisibility(8);
                                    }
                                }
                            }
                        }
                        return myProfileGuideWidgetLIZJ.LIZIZ();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r4) {
                        /*
                            r3 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            r0 = 1200(0x4b0, float:1.682E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r2 = 1
                            if (r0 != 0) goto L80
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r4)
                            if (r0 == 0) goto L81
                            com.ss.android.ugc.aweme.profile.viewmodel.ProfileState r1 = r0.LJFF()
                            java.lang.String r0 = "profileState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            boolean r0 = r0.isLogin()
                            if (r0 == 0) goto L81
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            java.lang.String r0 = r0.getBindPhone()
                            if (r0 == 0) goto L3b
                            int r0 = r0.length()
                            if (r0 != 0) goto L81
                        L3b:
                            com.ss.android.ugc.aweme.app.SharePrefCache r0 = com.ss.android.ugc.aweme.app.SharePrefCache.inst()
                            com.ss.android.ugc.aweme.app.SharePrefCacheItem r0 = r0.getHasEnterBindPhone()
                            java.lang.Object r0 = r0.getCache()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 != 0) goto L81
                            java.lang.String r1 = r1.getFrom()
                            java.lang.String r0 = "from_main"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L81
                            X.1DcP r0 = X.C2263821DcP.LIZIZ
                            boolean r0 = r0.LJIILL()
                            if (r0 == 0) goto L81
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            boolean r0 = r0.isDouyinCommonEnterpriseAccountType()
                            if (r0 != 0) goto L81
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            boolean r0 = r0.isLarkEnterpriseEmployee()
                            if (r0 != 0) goto L81
                            r1 = 1
                        L78:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto L83
                            if (r1 == 0) goto L83
                        L80:
                            return r2
                        L81:
                            r1 = 0
                            goto L78
                        L83:
                            r2 = 0
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BN.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bx
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "DyLiteHomePageLuckyBagDialogAppForegroundRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 420;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AppForegroundTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new DyLiteHomePageLuckyBagDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.117m
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CloseFriendMarkNoticeInviteRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 21000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CloseFriendsFeedTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new CloseFriendMarkNoticeInviteTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C1
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UpLoadBindDialogAppForegroundRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 400;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AppForegroundTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new UpLoadBindDialogTask(AppForegroundTrigger.LIZ);
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tH
            public static final C10RP LIZIZ = new AbstractC19823812aX<PopupWindow>() { // from class: X.10RP
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return true;
                }

                @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                public final boolean canShowWithOtherTriggerPop() {
                    return false;
                }

                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                    if (fragmentActivityLIZJ != null) {
                        ScreenshotPanelPopViewTrigger screenshotPanelPopViewTrigger = ScreenshotPanelPopViewTrigger.LIZ;
                        screenshotPanelPopViewTrigger.getClass();
                        String str = (String) PopViewManager.LIZLLL(C0LNW.LIZ(screenshotPanelPopViewTrigger));
                        if (str != null) {
                            return ScreenshotPopupWindow.LIZJ(fragmentActivityLIZJ, str, (InterfaceC1659530tB6) PopViewManager.LIZLLL("feed_context"));
                        }
                        return null;
                    }
                    return null;
                }
            };
            public static final C11ED LIZJ = C11ED.LIZJ;
            public static final ScreenshotPanelPopViewTrigger LIZLLL = ScreenshotPanelPopViewTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ScreenshotPanelPopViewRegister";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return Integer.MIN_VALUE;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cd
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImageFlowPinch";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 30;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnEnterImageFlowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<InterfaceC856300Xbl>() { // from class: X.0dhP
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        C1065920djf c1065920djf = new C1065920djf((ViewStub) fragmentActivityLIZJ.findViewById(R.id.d__));
                        c1065920djf.LJ();
                        C1061020dbl.LIZIZ("comment_feed_pinch_guide");
                        return c1065920djf;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        OnEnterImageFlowTrigger onEnterImageFlowTrigger = OnEnterImageFlowTrigger.LIZ;
                        onEnterImageFlowTrigger.getClass();
                        BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(onEnterImageFlowTrigger));
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        return Intrinsics.areEqual(bundle.getString("trigger_from"), "ImageFlowPinch");
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D5
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CommentScreenshotPopViewRegister";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CommentScreenshotPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0dP9
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        int i = Build.VERSION.SDK_INT;
                        if (i >= 34) {
                            if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                                return false;
                            }
                        } else if (i >= 33) {
                            if (!TargetSdkAdaptKt.needAdaptToTarget33() || ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0) {
                                return false;
                            }
                        } else if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                            return false;
                        }
                        if (!C441740HDt.LIZJ()) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        TextView textView;
                        SimpleDraweeView simpleDraweeView;
                        ImageModel imageModel;
                        List<String> urlList;
                        String str;
                        boolean z;
                        CommentRoot<?> commentRoot;
                        String str2;
                        CommentRoot<?> commentRoot2;
                        String str3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        View view = (View) PopViewManager.LIZLLL("comment_screenshot_anchor");
                        final C1051420dMH c1051420dMH = (C1051420dMH) PopViewManager.LIZLLL("popview_context");
                        if (view == null) {
                            return null;
                        }
                        if (((Boolean) CommentPopViewFrequencySettings.LIZ.getValue()).booleanValue()) {
                            Set<String> set = C778860Ua9.LIZ;
                            if (c1051420dMH != null && (commentRoot2 = c1051420dMH.LIZLLL) != null && (str3 = commentRoot2.LIZ) != null && str3.length() != 0 && C778860Ua9.LIZ.contains(str3)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                return null;
                            }
                            C1061010dbk c1061010dbk = new C1061010dbk();
                            c1061010dbk.LIZ = "AWECommentScreenshotPopoverTodayKey";
                            c1061010dbk.LIZIZ = true;
                            c1061010dbk.LIZ(5, 1);
                            C1061020dbl.LIZ(c1061010dbk.LIZIZ());
                            if (!C1061020dbl.LJII("AWECommentScreenshotPopoverTodayKey")) {
                                return null;
                            }
                            C1061010dbk c1061010dbk2 = new C1061010dbk();
                            c1061010dbk2.LIZ = "AWECommentScreenshotPopoverTodayClickKey";
                            c1061010dbk2.LIZIZ = true;
                            c1061010dbk2.LIZ(3, 1);
                            C1061020dbl.LIZ(c1061010dbk2.LIZIZ());
                            if (!C1061020dbl.LJII("AWECommentScreenshotPopoverTodayClickKey")) {
                                return null;
                            }
                            C1061010dbk c1061010dbk3 = new C1061010dbk();
                            c1061010dbk3.LIZ = "AWECommentScreenshotPopoverContinuousShowKey";
                            c1061010dbk3.LIZIZ = true;
                            c1061010dbk3.LIZJ(10);
                            c1061010dbk3.LIZ(10, UserPublishActiveness.INVALID_VALUE);
                            C1061020dbl.LIZ(c1061010dbk3.LIZIZ());
                            if (C1061020dbl.LJIIIIZZ(7, "AWECommentScreenshotPopoverContinuousShowKey")) {
                                C1061020dbl.LIZJ("AWECommentScreenshotPopoverContinuousShowKey");
                                C1061020dbl.LIZLLL("AWECommentScreenshotPopoverContinuousShowKey");
                            } else if (!C1061020dbl.LJII("AWECommentScreenshotPopoverContinuousShowKey")) {
                                return null;
                            }
                            if (c1051420dMH != null && (commentRoot = c1051420dMH.LIZLLL) != null && (str2 = commentRoot.LIZ) != null) {
                                C778860Ua9.LIZ.add(str2);
                            }
                            C1061020dbl.LIZIZ("AWECommentScreenshotPopoverTodayKey");
                            C1061020dbl.LIZIZ("AWECommentScreenshotPopoverTodayClickKey");
                            C1061020dbl.LIZIZ("AWECommentScreenshotPopoverContinuousShowKey");
                        }
                        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        CommentScreenshotPopviewManager.LIZ.getClass();
                        View viewInflate = LayoutInflater.from(fragmentActivityLIZJ).inflate(R.layout.__res_0x7f0d04b5, (ViewGroup) null);
                        if (viewInflate != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.image);
                        } else {
                            textView = null;
                            simpleDraweeView = null;
                        }
                        if (textView != null) {
                            String title = ((ScreenshotGuideConfig) CommentScreenshotSettings.LIZIZ.getValue()).getTitle();
                            if (title == null) {
                                title = "点击添加图片";
                            }
                            textView.setText(title);
                        }
                        C1051480dMN c1051480dMN = CommentScreenshotPopviewManager.LJ;
                        if (c1051480dMN == null || (imageModel = c1051480dMN.LIZ) == null || (urlList = imageModel.getUrlList()) == null || (str = urlList.get(0)) == null) {
                            return null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommentScreenshot: screenshot uri-");
                        sb.append(str);
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setImageURI(str);
                        }
                        if (viewInflate == null) {
                            return null;
                        }
                        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
                        builder.setUseDefaultView(false);
                        builder.LJJIIZI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
                        builder.LJJIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        builder.setView(viewInflate);
                        builder.setNeedArrow(true);
                        builder.setNeedShadow(true);
                        builder.LJJIIJZLJL = true;
                        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000");
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.white));
                        builder.setAutoDismissDelayMillis(((ScreenshotGuideConfig) CommentScreenshotSettings.LIZIZ.getValue()).getDismissTime() * 1000);
                        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0dPA
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                            public final void clickBubble() {
                                C1063240dfL.LIZ(fragmentActivityLIZJ).f2857t.postValue(Boolean.TRUE);
                                if (((Boolean) CommentPopViewFrequencySettings.LIZ.getValue()).booleanValue()) {
                                    Set<String> set2 = C778860Ua9.LIZ;
                                    C1061020dbl.LIZJ("AWECommentScreenshotPopoverTodayClickKey");
                                    C1061020dbl.LIZJ("AWECommentScreenshotPopoverContinuousShowKey");
                                }
                                CommentScreenshotPopviewManager.LIZLLL = true;
                            }
                        });
                        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0dOC
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                                String str4;
                                CommentScreenshotPopviewManager.LIZLLL = false;
                                CommentScreenshotPopviewManager commentScreenshotPopviewManager = CommentScreenshotPopviewManager.LIZ;
                                C1051420dMH c1051420dMH2 = c1051420dMH;
                                CommentRoot<?> commentRoot3 = null;
                                if (c1051420dMH2 != null) {
                                    str4 = c1051420dMH2.LJ;
                                    commentRoot3 = c1051420dMH2.LIZLLL;
                                } else {
                                    str4 = null;
                                }
                                commentScreenshotPopviewManager.getClass();
                                CommentScreenshotPopviewManager.LIZ(commentRoot3, str4, "show");
                            }
                        };
                        builder.getClass();
                        builder.LJIJJLI = interfaceC1036180cxh;
                        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0dOB
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                            public final void bubbleDismiss() {
                                String str4;
                                CommentScreenshotPopviewManager.LIZ.getClass();
                                ThreadUtils.LIZIZ(RunnableC1051500dMP.a);
                                if (!CommentScreenshotPopviewManager.LIZLLL) {
                                    C1051420dMH c1051420dMH2 = c1051420dMH;
                                    CommentRoot<?> commentRoot3 = null;
                                    if (c1051420dMH2 != null) {
                                        str4 = c1051420dMH2.LJ;
                                        commentRoot3 = c1051420dMH2.LIZLLL;
                                    } else {
                                        str4 = null;
                                    }
                                    CommentScreenshotPopviewManager.LIZ(commentRoot3, str4, "dismiss");
                                }
                            }
                        });
                        DuxPopover duxPopoverBuild = builder.build();
                        duxPopoverBuild.setInputMethodMode(2);
                        PopoverHelperKt.showPopoverSmartly(duxPopoverBuild, view, 48, true, 0.0f, 0, 0, false);
                        return duxPopoverBuild;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CB
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HomePageBottom2TabReplaceTopTipsRegistry2";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return BackToHomepageTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C1016730cSK();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bs
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MessageTabGuideFillFlowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 70000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return C19512111Fk.LIZIZ.getIMProfileGuideFillFlowTask("notice_tab", "message", "enter_homepage_message", true);
            }
        });
        LJIIJ(AfterCommentPushGuideRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t5
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EditRemarkNameGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 11000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OtherProfileFollowPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return RelationService.INSTANCE.followService().LIZJ("EditRemarkNameGuideRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DJ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PassportRemindFeedDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new PassportRemindFeedDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11FW
            public static final CampusFuncCardDialogTask LIZIZ = new CampusFuncCardDialogTask(CampusFuncCardDialogTask.Scene.PUBLICATION_COMPLETED_LANDING_FAMILIAR_OR_FOLLOW_TAB);
            public static final PublishSuccessPopViewTrigger LIZJ = PublishSuccessPopViewTrigger.LIZ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CampusCardDialogRegistryInFamiliarOrFollowTab";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 8500;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CA
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HomePageBottom2TabReplaceTopTipsRegistry1";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 112;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C1016730cSK();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CD
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ImPlaneHomePageGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1900;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C20612415eR();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10u0
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EnableImGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10030;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824112aa<DialogFragment>() { // from class: X.0yXi
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentManager fragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        BottomSheetDialogFragment enableImGuideBottomSheet = C2397761Imx.LIZIZ.getEnableImGuideBottomSheet(C1754050vdY.LJ().LJIIIIZZ());
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ != null && (fragmentManager = abstractC1866010yY8LIZJ.getFragmentManager()) != null) {
                            C14UL.LIZJ(PushGuideScene.DEFAULT);
                            enableImGuideBottomSheet.show(fragmentManager, "EnableImGuideBottomSheetFragment");
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.LIZ.storeInt("key_enable_im_closed_count", c1754050vdYLJ.LIZ.getInt("key_enable_im_closed_count", 0) + 1);
                            C1754050vdY.LJ().LIZ.storeLong("key_enable_im_guide_hide_until", System.currentTimeMillis() + (((Number) EnableImGuideSettings.LIZJ.getValue()).intValue() * 86400000));
                        }
                        return enableImGuideBottomSheet;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!LJFF(context, 10030)) {
                            IMLog.i("rejected by super");
                            return false;
                        }
                        if (C1865400yX9.LIZIZ(10030)) {
                            IMLog.i("approved by debugByPriority");
                            return true;
                        }
                        DefaultFlavorService.LIZIZ().LJJI();
                        if (!LJFF(context, 10030)) {
                            IMLog.i("rejected by super");
                            return false;
                        }
                        if (!C14UL.LIZ(PushGuideScene.DEFAULT)) {
                            IMLog.i("rejected by GuideDialogController");
                            return false;
                        }
                        if (HomepageCommonService.LJII().LJIJJLI()) {
                            IMLog.i("rejected by another showing dialog");
                            return false;
                        }
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ != null && abstractC1866010yY8LIZJ.isViewValid()) {
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            long j = c1754050vdYLJ.LIZ.getLong("key_enable_im_guide_hide_until", 0L);
                            int i = c1754050vdYLJ.LIZ.getInt("key_enable_im_closed_count", 0);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int iIntValue = ((Number) EnableImGuideSettings.LIZLLL.getValue()).intValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("enableImGuideHideUntil=");
                            sb.append(j);
                            sb.append(", now=");
                            sb.append(jCurrentTimeMillis);
                            sb.append(", enableImGuideShowCount=");
                            sb.append(i);
                            sb.append(", maxShown=");
                            sb.append(iIntValue);
                            IMLog.i(StringBuilderCache.release(sb));
                            if (j > System.currentTimeMillis()) {
                                IMLog.i("rejected by enableImGuideHideUntil");
                                return false;
                            }
                            if (i > iIntValue) {
                                IMLog.i("rejected by enableImGuideShowCount");
                                return false;
                            }
                            if (ImEnterChatFragmentExp.LIZIZ()) {
                                C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                                FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                                c1736950vByLIZJ.getClass();
                                if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                                    IMLog.i("rejected by chat room fragment");
                                    return false;
                                }
                            }
                            return c1754050vdYLJ.LJIIIIZZ().LJI();
                        }
                        IMLog.i("rejected by valid messagesFragment");
                        return false;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11D8
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NotificationDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return CameraPositionSearchWaitTime.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<Dialog>() { // from class: X.15I0
                    public final int b = ABManager.getInstance().getIntValue(false, "push_open_guidance", 31744, 2);

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (AppContextManager.INSTANCE.isPreinstall()) {
                            String string = C1304180jvx.LIZ().getString("guide_show_preinstall_flag", "");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            TextUtils.isEmpty(string);
                        }
                        int i = this.b;
                        if (i != 3 && i != 1) {
                            if (i == 2 || ComplianceServiceProvider.businessService().isGuestMode()) {
                                return false;
                            }
                            return C15IU.LJIIIIZZ(context.LIZ, false);
                        }
                        return C15IU.LJIIJJI(0);
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (AppContextManager.INSTANCE.isPreinstall()) {
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            String string = C1304180jvx.LIZ().getString("guide_show_preinstall_flag", "");
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            if (TextUtils.isEmpty(string)) {
                                C1304180jvx.LIZ().storeString("guide_show_preinstall_flag", ProfileManager.VERSION);
                                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(fragmentActivityLIZJ, "android.permission.POST_NOTIFICATIONS") != 0) {
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("push_permission_toast_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "requestNotificationPermission", "(Landroid/content/Context;)V", ProfileManager.VERSION);
                                    C454070HkY.LIZ().requestPushPermission(ActivityStack.getTopActivity(), new IPushPermissionRequestCallback() { // from class: X.15I1
                                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                                        public final void onPermissionDenied() {
                                            C15IU.LJII(false);
                                        }

                                        @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                                        public final void onPermissionGranted() {
                                            C15IU.LJII(true);
                                        }
                                    });
                                }
                            }
                        } else {
                            int i = this.b;
                            if (i != 3 && i != 1) {
                                if (i == 0) {
                                    return C15IU.LJFF(context.LIZ, false, null, new C15IR() { // from class: X.15I3
                                        @Override // X.C15IR
                                        public final void onCancel() {
                                        }
                                    }, false);
                                }
                            } else {
                                return C15IU.LJI(context.LIZ, 0, C15I2.LIZ);
                            }
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tw
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CollectGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CollectGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0e5w
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        View view = (View) PopViewManager.LIZLLL("CollectGuideTrigger");
                        if (view != null) {
                            ProfileCollectGuideHelper profileCollectGuideHelper = ProfileCollectGuideHelper.LIZ;
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            profileCollectGuideHelper.getClass();
                            if (fragmentActivityLIZJ != null) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
                                builder.setNeedArrow(true);
                                builder.setBubbleText("对你有用？收藏起来以后看");
                                builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setArrowOffset(0.0f);
                                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                                builder.setBgColor(ResUtilKt.getColor(R.color.__res_0x7f0601d2));
                                DuxPopover duxPopoverBuild = builder.build();
                                duxPopoverBuild.show(view, 8388611, false);
                                return duxPopoverBuild;
                            }
                            return null;
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tz
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "PushGuidePopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return DetailFeedPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new PushGuidePopViewAsyncTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C4
            public static final C11DN LIZIZ = new ActivityPopupTask() { // from class: X.11DN
                /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
                
                    if ((java.lang.System.currentTimeMillis() - X.C11DU.LIZ) >= (com.bytedance.ies.abmock.SettingsManager.getInstance().getIntValue("rapid_shopping_boost_frequency_time", 60) * 1000)) goto L15;
                 */
                @Override // com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask, X.InterfaceC1022400cbT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean canShowBySync(X.C112J r8) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupAllowHotLaunchSettings.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        r2 = 1
                        r0 = r0 ^ 1
                        r6 = 0
                        if (r0 == 0) goto L18
                        return r6
                    L18:
                        com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                        java.lang.String r0 = "rapid_shopping_boost"
                        boolean r0 = r1.getBooleanValue(r0, r2)
                        if (r0 == 0) goto L6a
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                        boolean r0 = r0.isLogin()
                        if (r0 == 0) goto L6a
                        com.ss.android.ugc.aweme.share.ShareService r0 = com.ss.android.ugc.aweme.share.ShareProxyService.shareService()
                        boolean r0 = r0.isShowingShareCommandDialog()
                        if (r0 != 0) goto L6a
                        long r3 = X.C11DU.LIZ
                        r1 = 0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 == 0) goto L5b
                        com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                        java.lang.String r1 = "rapid_shopping_boost_frequency_time"
                        r0 = 60
                        int r2 = r2.getIntValue(r1, r0)
                        long r4 = java.lang.System.currentTimeMillis()
                        long r0 = X.C11DU.LIZ
                        long r4 = r4 - r0
                        long r2 = (long) r2
                        r0 = 1000(0x3e8, double:4.94E-321)
                        long r2 = r2 * r0
                        int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                        if (r0 < 0) goto L6a
                    L5b:
                        long r0 = java.lang.System.currentTimeMillis()
                        X.C11DU.LIZ = r0
                        java.lang.String r0 = "hot_launch"
                        X.C1143070fk6.LIZJ = r0
                        boolean r0 = super.canShowBySync(r8)
                        return r0
                    L6a:
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C11DN.canShowBySync(X.112J):boolean");
                }
            };
            public static final AppForegroundTrigger LIZJ = AppForegroundTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ActivityPopupHotLaunchRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 410;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tD
            public static final CollectBottomBatchManageTask LIZIZ = new CollectBottomBatchManageTask();

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CollectBottomNoticeBatchManageRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfileCollectSubTabChangeTrigger.LIZ;
            }
        });
        LJIIJ(C19429310t6.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E3
            public static final MultiDeviceResumeNoticeTrigger LIZIZ = MultiDeviceResumeNoticeTrigger.LIZ;
            public static final C19822912aO LIZJ = C19822912aO.LIZJ;
            public static final AbstractC1679530thM LIZLLL;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MDRNoticeTrigger";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 317;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZIZ;
            }

            static {
                AbstractC1679530thM multiDeviceResumeNoticePopupTask;
                if (((Number) MultiDeviceResumeExperiment.LIZIZ.getValue()).intValue() == 0) {
                    multiDeviceResumeNoticePopupTask = new MultiDeviceResumeNoticeToastTask();
                } else {
                    multiDeviceResumeNoticePopupTask = new MultiDeviceResumeNoticePopupTask();
                }
                LIZLLL = multiDeviceResumeNoticePopupTask;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E2
            public static final EnterHomeTrigger LIZIZ = EnterHomeTrigger.LIZ;
            public static final C19822912aO LIZJ = C19822912aO.LIZJ;
            public static final AbstractC1679530thM LIZLLL;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MDRNoticeTriggerInQueue";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 317;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZIZ;
            }

            static {
                AbstractC1679530thM multiDeviceResumeNoticePopupTask;
                if (((Number) MultiDeviceResumeExperiment.LIZIZ.getValue()).intValue() == 0) {
                    multiDeviceResumeNoticePopupTask = new MultiDeviceResumeNoticeToastTask();
                } else {
                    multiDeviceResumeNoticePopupTask = new MultiDeviceResumeNoticePopupTask();
                }
                LIZLLL = multiDeviceResumeNoticePopupTask;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DG
            public static final SimpleCustomPopViewTask LIZIZ;
            public static final C11ED LIZJ;
            public static final CommonSubscribePanelPopViewTrigger LIZLLL;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CommonSubscribePanelPopViewRegister";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return Integer.MIN_VALUE;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZLLL;
            }

            static {
                SimpleCustomPopViewTask c0fv8;
                if (C390120FBf.LIZ()) {
                    c0fv8 = new C0FV9();
                } else {
                    c0fv8 = new C0FV8();
                }
                LIZIZ = c0fv8;
                LIZJ = C11ED.LIZJ;
                LIZLLL = CommonSubscribePanelPopViewTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CK
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AfterPublishSharePanelRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AfterPublishSharePanelTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10u1
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "B2CGuideDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10020;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824112aa<BottomSheetDialog>() { // from class: X.0yX6
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity activity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
                        if (abstractC1866010yY8LIZJ != null && (activity = abstractC1866010yY8LIZJ.getActivity()) != null) {
                            B2CModeGuideDialog b2CModeGuideDialog = new B2CModeGuideDialog(activity);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(b2CModeGuideDialog);
                            ConsultingModeGuideConfig consultingModeGuideConfigLIZ = EnterpriseModeManager.LIZ();
                            if (consultingModeGuideConfigLIZ != null) {
                                consultingModeGuideConfigLIZ.showGuide();
                            }
                            return b2CModeGuideDialog;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        ConsultingModeGuideConfig consultingModeGuideConfigLIZ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!LJFF(context, 10020)) {
                            return false;
                        }
                        if (C1865400yX9.LIZIZ(10020)) {
                            return true;
                        }
                        if (!C1865400yX9.LIZ()) {
                            return false;
                        }
                        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
                        if (C1750140vXF.LJFF() || !EnterpriseModeManager.LIZLLL() || EnterpriseModeManager.LIZJ() || (consultingModeGuideConfigLIZ = EnterpriseModeManager.LIZ()) == null) {
                            return false;
                        }
                        Integer style = consultingModeGuideConfigLIZ.getStyle();
                        if (style != null && style.intValue() == 1) {
                            Boolean boolValueOf = EnterpriseModeManager.LJ;
                            if (boolValueOf == null) {
                                boolValueOf = Boolean.valueOf(C1754050vdY.LJ().LJII("sp_key_im_enterprise_mode_has_change"));
                                EnterpriseModeManager.LJ = boolValueOf;
                            }
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                return false;
                            }
                        }
                        if (!consultingModeGuideConfigLIZ.isGuideDialog() || !consultingModeGuideConfigLIZ.canShowGuide()) {
                            return false;
                        }
                        if (ImEnterChatFragmentExp.LIZIZ()) {
                            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
                            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                            c1736950vByLIZJ.getClass();
                            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                                IMLog.i("in chat room by fragment not show");
                                return false;
                            }
                        }
                        return true;
                    }
                };
            }
        });
        LJIIJ(new C194932118d());
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DS
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UpdateDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return UpdateDialogTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SimpleCustomPopViewTask() { // from class: X.12H0
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.AbstractC19821912aE, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, final C856600XcF wrapper) throws Resources.NotFoundException {
                        Activity activity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        UpdateDialogTrigger updateDialogTrigger = UpdateDialogTrigger.LIZ;
                        updateDialogTrigger.getClass();
                        C19770912Gy c19770912Gy = (C19770912Gy) PopViewManager.LIZLLL(C0LNW.LIZ(updateDialogTrigger));
                        if (c19770912Gy == null) {
                            UpdateLogKt.LJ("config null，can't show update dialog");
                            wrapper.LIZJ();
                            return;
                        }
                        Context context2 = context.LIZ;
                        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && activity.isFinishing()) {
                            UpdateLogKt.LJ("context finishing，can't show update dialog");
                            wrapper.LIZJ();
                        } else {
                            c19770912Gy.LIZLLL.LIZ(context2, c19770912Gy.LIZ, c19770912Gy.LIZIZ, c19770912Gy.LIZJ, new Runnable() { // from class: X.12H2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    wrapper.LJ();
                                }
                            }, new Runnable() { // from class: X.12H3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    wrapper.LIZIZ();
                                }
                            }, new Runnable() { // from class: X.12H1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    wrapper.LIZJ();
                                }
                            });
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tW
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FeedGuideFillProfileFlowFollowRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FeedFollowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ProfileGuideFillFlowTask(new AbstractC1327430kXS() { // from class: X.0fhw
                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterMethod() {
                        return "direct_follow_guide";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getTag() {
                        return "follow";
                    }

                    @Override // X.AbstractC1327430kXS
                    public final Aweme LIZLLL() {
                        FeedFollowTrigger feedFollowTrigger = FeedFollowTrigger.LIZ;
                        feedFollowTrigger.getClass();
                        C1983107j0 c1983107j0 = (C1983107j0) PopViewManager.LIZLLL(C0LNW.LIZ(feedFollowTrigger));
                        if (c1983107j0 != null) {
                            return c1983107j0.LIZ;
                        }
                        return null;
                    }

                    @Override // X.AbstractC1327430kXS
                    public final String LJ() {
                        FeedFollowTrigger feedFollowTrigger = FeedFollowTrigger.LIZ;
                        feedFollowTrigger.getClass();
                        C1983107j0 c1983107j0 = (C1983107j0) PopViewManager.LIZLLL(C0LNW.LIZ(feedFollowTrigger));
                        if (c1983107j0 != null) {
                            return c1983107j0.LIZIZ;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterFrom() {
                        String str;
                        FeedFollowTrigger feedFollowTrigger = FeedFollowTrigger.LIZ;
                        feedFollowTrigger.getClass();
                        C1983107j0 c1983107j0 = (C1983107j0) PopViewManager.LIZLLL(C0LNW.LIZ(feedFollowTrigger));
                        if (c1983107j0 == null || (str = c1983107j0.LIZIZ) == null) {
                            return "";
                        }
                        return str;
                    }
                });
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11DI
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "BargainStartupDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 350;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterHomeTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new BargainStartupDialogTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Dm
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RecommendMeToFamiliarSelfDetailRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 10000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return EnterSelfDetailPageTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                final RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene = RecommendMeToFamiliarGuideScene.SELF_DETAIL_PAGE;
                return new AbstractC19823812aX<DuxBasicPanel>(recommendMeToFamiliarGuideScene) { // from class: X.11EP
                    public final RecommendMeToFamiliarGuideScene b;

                    {
                        Intrinsics.checkNotNullParameter(recommendMeToFamiliarGuideScene, "scene");
                        this.b = recommendMeToFamiliarGuideScene;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C11F8.LIZJ(this.b);
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            return null;
                        }
                        return C11F8.LJ(fragmentActivityLIZJ, this.b);
                    }
                };
            }
        });
        LJIIJ(C19428810t1.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bf
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "SurveyDeterminedRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1400;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new SurveyDeterminedPopViewTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cr
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ShareGuidePopoverRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ShareGuidePopoverTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DuxPopover>() { // from class: X.0XV3
                    public static final /* synthetic */ int b = 0;

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v1, types: [X.04Gn, X.04Go, android.view.View] */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        String string;
                        View viewFindViewById;
                        View viewFindViewWithTag;
                        String string2;
                        long j;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Activity activityLIZJ = context.LIZJ();
                        if (activityLIZJ == null) {
                            activityLIZJ = AppMonitor.INSTANCE.getCurrentActivity();
                        }
                        ShareGuidePopoverTrigger shareGuidePopoverTrigger = ShareGuidePopoverTrigger.LIZ;
                        shareGuidePopoverTrigger.getClass();
                        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(shareGuidePopoverTrigger));
                        if (baseBundle != null) {
                            string = baseBundle.getString("aid");
                        } else {
                            string = null;
                        }
                        if (activityLIZJ != null) {
                            viewFindViewById = activityLIZJ.findViewById(android.R.id.content);
                        } else {
                            viewFindViewById = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("share_container");
                        sb.append(string);
                        String strRelease = StringBuilderCache.release(sb);
                        if (viewFindViewById != null) {
                            viewFindViewWithTag = viewFindViewById.findViewWithTag(strRelease);
                        } else {
                            viewFindViewWithTag = null;
                        }
                        if (baseBundle == null || (string2 = baseBundle.getString("text")) == null) {
                            string2 = "";
                        }
                        if (baseBundle != null) {
                            j = baseBundle.getLong("duration");
                        } else {
                            j = 0;
                        }
                        if (activityLIZJ == null || viewFindViewWithTag == null || !StringUtilsKt.isNonNullOrEmpty(string2) || j <= 0) {
                            return null;
                        }
                        ?? r7 = new C1112204Gn(activityLIZJ) { // from class: X.04Go
                            @Override // X.C1112204Gn, X.C1112104Gm
                            public final void LIZ() {
                                super.LIZ();
                                if (getLimitLargeFontScale()) {
                                    C1111104Gc.LIZ(24, 24, getIvIcon());
                                }
                            }

                            public final void setImageClickListener(View.OnClickListener listener) {
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getIvIcon(), listener);
                            }

                            public final void setShowArrow(boolean z) {
                                int i;
                                ImageView ivArrow = getIvArrow();
                                if (z) {
                                    i = 0;
                                } else {
                                    i = 8;
                                }
                                ivArrow.setVisibility(i);
                            }

                            @Override // X.C1112204Gn, X.C1112104Gm, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.du.pop.v.ImagePopoverView", "com_bytedance_dux_popover_view_ImagePopoverView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(activityLIZJ, null, false);
                                Intrinsics.checkNotNullParameter(activityLIZJ, "context");
                                ImageView ivIcon = getIvIcon();
                                ViewGroup.LayoutParams layoutParams = getIvIcon().getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                float f = 24;
                                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivIcon, marginLayoutParams);
                                getIvIcon().setImageTintList(null);
                                if (getLimitLargeFontScale()) {
                                    C1111104Gc.LIZ(24, 24, getIvIcon());
                                }
                            }

                            @Override // X.C1112204Gn
                            public void setLeftIcon(int i) {
                                float f = 8;
                                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                super.setLeftIcon(i);
                            }

                            @Override // X.C1112204Gn
                            public void setLeftIcon(Drawable drawable) {
                                float f = 8;
                                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                super.setLeftIcon(drawable);
                            }
                        };
                        r7.setTips(string2);
                        r7.setLeftIcon(R.drawable.__res_0x7f082330);
                        ImageView ivIcon = r7.getIvIcon();
                        ViewGroup.LayoutParams layoutParams = r7.getIvIcon().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        float f = 16;
                        marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivIcon, marginLayoutParams);
                        r7.getTvTips().setMaxLines(1);
                        r7.getTvTips().setEllipsize(TextUtils.TruncateAt.END);
                        r7.setShowArrow(false);
                        DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZJ);
                        builder.LJI = true;
                        builder.setAutoDismissDelayMillis(j);
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                        builder.setUseDefaultView(false);
                        builder.setView(r7);
                        builder.setOutSideTouchable(true);
                        builder.LIZ(8388611);
                        builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0XV4
                            @Override // X.InterfaceC1036180cxh
                            public final void bubbleShow() {
                            }
                        };
                        DuxPopover duxPopoverBuild = builder.build();
                        duxPopoverBuild.show(viewFindViewWithTag, 8388611, true);
                        return duxPopoverBuild;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bo
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbyRecommendBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return NearbyRecommendBubbleTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new NearbyRecommendBubbleTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10x9
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FriendListPrivateHintPopViewRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FriendsListPageSelectedTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.0Ljm
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Fragment fragment;
                        FragmentManager fragmentManager;
                        Intrinsics.checkNotNullParameter(context, "context");
                        LifecycleOwner lifecycleOwner = context.LIZIZ;
                        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && (fragmentManager = fragment.getFragmentManager()) != null) {
                            new FriendListPrivateHintDialogFragment().show(fragmentManager, "FriendListPrivateHintDialogFragment");
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CM
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "BuryGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return OnCommentListShowTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<PopupWindow>() { // from class: X.0dJN
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentManager supportFragmentManager;
                        RecyclerView recyclerView;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                        View anchorView;
                        AbstractC1040100d41 abstractC1040100d41;
                        InterfaceC1041670d6Y interfaceC1041670d6Y;
                        InterfaceC1041660d6X interfaceC1041660d6X;
                        Fragment commentListFragment;
                        View view;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                            InterfaceC1048380dHN interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, supportFragmentManager.findFragmentByTag("comment_page"));
                            if (interfaceC1048380dHN != null && (commentListFragment = interfaceC1048380dHN.getCommentListFragment()) != null && (view = commentListFragment.getView()) != null) {
                                recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
                            } else {
                                recyclerView = null;
                            }
                            BaseBundle bundle = (BaseBundle) PopViewManager.LIZLLL("BuryGuideRegistry");
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            int i = bundle.getInt("anchor_position");
                            if (recyclerView != null) {
                                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                            } else {
                                viewHolderFindViewHolderForAdapterPosition = null;
                            }
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof InterfaceC1041660d6X) && (interfaceC1041660d6X = (InterfaceC1041660d6X) viewHolderFindViewHolderForAdapterPosition) != null) {
                                anchorView = interfaceC1041660d6X.getAnchorView();
                            } else {
                                anchorView = null;
                            }
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) viewHolderFindViewHolderForAdapterPosition) != null && (interfaceC1041670d6Y = abstractC1040100d41.e) != null) {
                                interfaceC1041670d6Y.LIZIZ(anchorView);
                            }
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(C2251421CxV.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10v6
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ContactAndLocationAuthGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 650;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ContactAndLocationAuthTask();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, X.12aS] */
            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = C19823312aS.LIZ;
                }
                return (AbstractC19823412aT) callScope.getCallResult().value;
            }
        });
        LJIIJ(C11BW.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11BL
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "UserRateRemindRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 900;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfilePopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<View>() { // from class: X.11BK
                    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
                    
                        r4.LIZLLL(r5);
                     */
                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object LIZLLL(X.C112J r18) {
                        /*
                            r17 = this;
                            java.lang.String r0 = "context"
                            r1 = r18
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r9 = X.C10WB.LIZJ(r1)
                            if (r9 == 0) goto Lf5
                            com.ss.android.ugc.aweme.discover.ui.NoticeView r2 = r9.LIZIZ()
                            if (r2 == 0) goto Lf0
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r1 = r0.getUserRateRemindInfo()
                            if (r1 == 0) goto Lf0
                            r0 = 2131251339(0x7f08508b, float:1.8119321E38)
                            r2.setIconImage(r0)
                            r0 = 2131867169(0x7f11b621, float:1.9368373E38)
                            r2.setTitleText(r0)
                            X.11BJ r4 = new X.11BJ
                            r4.<init>(r2)
                            r2.setOnInternalClickListener(r4)
                            androidx.fragment.app.FragmentActivity r0 = com.bytedance.jedi.ext.adapter.ExtensionsKt.activityFinder(r9)
                            r4.LIZJ = r0
                            r4.LIZ = r1
                            java.lang.String r0 = r1.getRemindText()
                            boolean r0 = android.text.TextUtils.isEmpty(r0)
                            if (r0 != 0) goto Lf0
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Exception -> Le1
                            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getCurUser()     // Catch: java.lang.Exception -> Le1
                            if (r1 == 0) goto Lf0
                            java.lang.String r0 = r1.getUid()     // Catch: java.lang.Exception -> Le1
                            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> Le1
                            if (r0 != 0) goto Lf0
                            r4.LIZ()     // Catch: java.lang.Exception -> Le1
                            java.lang.String r6 = r1.getUid()     // Catch: java.lang.Exception -> Le1
                            java.util.List r5 = X.C11BJ.LIZIZ()     // Catch: java.lang.Exception -> Le1
                            java.util.Iterator r1 = r5.iterator()     // Catch: java.lang.Exception -> Le1
                        L6a:
                            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> Le1
                            r3 = 0
                            if (r0 == 0) goto Lce
                            java.lang.Object r8 = r1.next()     // Catch: java.lang.Exception -> Le1
                            X.11BM r8 = (X.C11BM) r8     // Catch: java.lang.Exception -> Le1
                            if (r8 == 0) goto L6a
                            java.lang.String r0 = r8.LIZIZ     // Catch: java.lang.Exception -> Le1
                            boolean r0 = android.text.TextUtils.equals(r0, r6)     // Catch: java.lang.Exception -> Le1
                            if (r0 == 0) goto L6a
                            long r6 = r8.LIZ     // Catch: java.lang.Exception -> Le1
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r0 = r4.LIZ     // Catch: java.lang.Exception -> Le1
                            long r1 = r0.getRateRecordId()     // Catch: java.lang.Exception -> Le1
                            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                            if (r0 == 0) goto L9e
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r0 = r4.LIZ     // Catch: java.lang.Exception -> Le1
                            long r0 = r0.getRateRecordId()     // Catch: java.lang.Exception -> Le1
                            r8.LIZ = r0     // Catch: java.lang.Exception -> Le1
                            r0 = 0
                            r8.LIZJ = r0     // Catch: java.lang.Exception -> Le1
                            r8.LIZLLL = r3     // Catch: java.lang.Exception -> Le1
                        L9b:
                            r4.LIZLLL(r5)     // Catch: java.lang.Exception -> Le1
                        L9e:
                            com.ss.android.ugc.aweme.discover.ui.NoticeView r0 = r4.LIZIZ     // Catch: java.lang.Exception -> Le1
                            int r0 = r0.getVisibility()     // Catch: java.lang.Exception -> Le1
                            if (r0 == 0) goto Lc8
                            java.lang.String r10 = "account_user_rate_toast_show"
                            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()     // Catch: java.lang.Exception -> Le1
                            java.lang.String r1 = "have_view_more"
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r0 = r4.LIZ     // Catch: java.lang.Exception -> Le1
                            int r0 = X.C11BJ.LIZJ(r0)     // Catch: java.lang.Exception -> Le1
                            r2.appendParam(r1, r0)     // Catch: java.lang.Exception -> Le1
                            java.util.Map r11 = r2.builder()     // Catch: java.lang.Exception -> Le1
                            java.lang.String r12 = "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController"
                            java.lang.String r13 = "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController"
                            java.lang.String r14 = "show"
                            java.lang.String r15 = "()V"
                            java.lang.String r16 = "0"
                            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> Le1
                        Lc8:
                            com.ss.android.ugc.aweme.discover.ui.NoticeView r0 = r4.LIZIZ     // Catch: java.lang.Exception -> Le1
                            r0.setVisibility(r3)     // Catch: java.lang.Exception -> Le1
                            goto Lf0
                        Lce:
                            X.11BM r2 = new X.11BM     // Catch: java.lang.Exception -> Le1
                            r2.<init>()     // Catch: java.lang.Exception -> Le1
                            r2.LIZIZ = r6     // Catch: java.lang.Exception -> Le1
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r0 = r4.LIZ     // Catch: java.lang.Exception -> Le1
                            long r0 = r0.getRateRecordId()     // Catch: java.lang.Exception -> Le1
                            r2.LIZ = r0     // Catch: java.lang.Exception -> Le1
                            r5.add(r2)     // Catch: java.lang.Exception -> Le1
                            goto L9b
                        Le1:
                            r4 = move-exception
                            java.lang.String r3 = "java/lang/Exception"
                            java.lang.String r2 = "1"
                            java.lang.String r1 = "c.s.a.u.aw.pr.ui.rat3"
                            java.lang.String r0 = "s"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                        Lf0:
                            com.ss.android.ugc.aweme.discover.ui.NoticeView r0 = r9.LIZIZ()
                            return r0
                        Lf5:
                            r0 = 0
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BK.LIZLLL(X.112J):java.lang.Object");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[EDGE_INSN: B:46:0x00ce->B:47:0x00cf BREAK  A[LOOP:0: B:19:0x005d->B:62:0x005d]] */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
                    @Override // X.InterfaceC1022400cbT
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean canShowBySync(X.C112J r13) {
                        /*
                            r12 = this;
                            java.lang.String r0 = "context"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                            r0 = 900(0x384, float:1.261E-42)
                            boolean r0 = X.C1115700f1x.LIZ(r0)
                            r6 = 1
                            if (r0 != 0) goto Le2
                            com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget r0 = X.C10WB.LIZJ(r13)
                            if (r0 == 0) goto Lce
                            com.ss.android.ugc.aweme.profile.viewmodel.ProfileState r1 = r0.LJFF()
                            java.lang.String r0 = "profileState"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.lang.String r1 = r1.getFrom()
                            java.lang.String r0 = "from_main"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto Lce
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            if (r0 == 0) goto Lce
                            com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo r7 = r0.userRateRemindInfo
                            if (r7 == 0) goto Lce
                            java.lang.String r0 = r7.getRemindText()
                            boolean r0 = android.text.TextUtils.isEmpty(r0)
                            if (r0 != 0) goto Lce
                            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                            if (r0 == 0) goto Lce
                            java.lang.String r5 = r0.getUid()
                            boolean r0 = android.text.TextUtils.isEmpty(r5)
                            if (r0 != 0) goto Lce
                            java.util.List r0 = X.C11BJ.LIZIZ()
                            java.util.Iterator r11 = r0.iterator()
                        L5d:
                            boolean r0 = r11.hasNext()
                            if (r0 == 0) goto Lc8
                            java.lang.Object r9 = r11.next()
                            X.11BM r9 = (X.C11BM) r9
                            if (r9 == 0) goto L5d
                            java.lang.String r0 = r9.LIZIZ
                            boolean r0 = android.text.TextUtils.equals(r0, r5)
                            if (r0 == 0) goto L5d
                            long r1 = r9.LIZ
                            long r3 = r7.getRateRecordId()
                            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                            if (r0 != 0) goto Lc8
                            long r1 = r9.LIZJ
                            r3 = 0
                            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                            if (r0 <= 0) goto Ld8
                            long r2 = java.lang.System.currentTimeMillis()
                            long r0 = r9.LIZJ
                            int r8 = r7.getShowDayLimit()
                            java.util.Calendar r4 = java.util.Calendar.getInstance()
                            r4.setTimeInMillis(r2)
                            java.util.Calendar r2 = java.util.Calendar.getInstance()
                            r2.setTimeInMillis(r0)
                            if (r8 >= 0) goto La0
                            r8 = 3
                        La0:
                            r0 = 6
                            int r10 = r4.get(r0)
                            int r4 = r4.get(r6)
                            int r3 = r2.get(r0)
                            int r2 = r2.get(r6)
                            r1 = 0
                        Lb2:
                            if (r2 >= r4) goto Lca
                            int r0 = r2 % 4
                            if (r0 != 0) goto Lbc
                            int r0 = r2 % 100
                            if (r0 != 0) goto Lc5
                        Lbc:
                            int r0 = r2 % 400
                            if (r0 == 0) goto Lc5
                            int r1 = r1 + 365
                        Lc2:
                            int r2 = r2 + 1
                            goto Lb2
                        Lc5:
                            int r1 = r1 + 366
                            goto Lc2
                        Lc8:
                            r1 = 1
                            goto Lcf
                        Lca:
                            int r10 = r10 - r3
                            int r1 = r1 + r10
                            if (r1 >= r8) goto Ld8
                        Lce:
                            r1 = 0
                        Lcf:
                            boolean r0 = X.C10WB.LIZ()
                            if (r0 == 0) goto Le1
                            if (r1 == 0) goto Le1
                            return r6
                        Ld8:
                            int r1 = r9.LIZLLL
                            int r0 = r7.getShowDetailCountLimit()
                            if (r1 < r0) goto L5d
                            goto Lce
                        Le1:
                            r6 = 0
                        Le2:
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C11BK.canShowBySync(X.112J):boolean");
                    }
                };
            }
        });
        LJIIJ(C11DE.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.119T
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "MomentRecordGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 30000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return FamiliarFeedPageSelected.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<DialogFragment>() { // from class: X.119S
                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Function0 function0 = (Function0) PopViewManager.LIZLLL("new_moment_browse_record_guide");
                        if (function0 != null) {
                            return function0.invoke();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!PopViewManager.LJI(CloseFriendsFeedTrigger.LIZ).isEmpty()) {
                            return false;
                        }
                        return C1401290mSa.LIZ();
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Cv
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AutoPlayDisableGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C19822912aO.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return AutoPlayDisableGuideTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC1674580tZN() { // from class: X.0tZK
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        AutoPlayExperiment.LIZ.getClass();
                        if (AutoPlayExperiment.LIZLLL() && !AutoPlayRepo.LIZ("auto_play_disable_guide_key")) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC856610XcG
                    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
                        Intrinsics.checkNotNullParameter(fromState, "fromState");
                        Intrinsics.checkNotNullParameter(toState, "toState");
                        super.onPopViewStateChanged(fromState, toState);
                        if (toState == PopViewState.ON_SHOWED) {
                            AutoPlayRepo.LIZJ("auto_play_disable_guide_key", true);
                        }
                    }

                    @Override // X.InterfaceC19820312Zy
                    public final void showPopView(C112J context, C856600XcF wrapper) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ == null) {
                            wrapper.LIZJ();
                            return;
                        }
                        AutoPlayExperiment.LIZ.getClass();
                        if (AutoPlayExperiment.LIZLLL()) {
                            AbstractC1674580tZN.LJFF(fragmentActivityLIZJ, wrapper, false).show();
                        }
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tE
            public static final FavBottomBatchManageTask LIZIZ = new FavBottomBatchManageTask();

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "FavBottomNoticeBatchManageRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return LivePhotoEditExperiments.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfileFavTabVisibleTrigger.LIZ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11CL
            public static final C19507711Ds LIZIZ = new AbstractC19823812aX<DialogFragment>() { // from class: X.11Ds
                @Override // X.InterfaceC1022400cbT
                public final boolean canShowBySync(C112J context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return false;
                }

                @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                public final Object LIZLLL(C112J context) {
                    FragmentManager supportFragmentManager;
                    Intrinsics.checkNotNullParameter(context, "context");
                    FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                    if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                        C698402hH.LIZ();
                        FeedAutoNextEnablePromptDialogFragment.Companion.getClass();
                        return C1671940tV7.LIZ(supportFragmentManager, "launch");
                    }
                    ALog.w("FeedAutoNextPromptPopViewTask", "host activity is not FragmentActivity");
                    return null;
                }
            };
            public static final EnterHomeTrigger LIZJ = EnterHomeTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EnterHomePromptRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 2147483646;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t3
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "RecCardEditRemarkNameGuideRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 11000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return HorizontalRecUserFollowPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return RelationService.INSTANCE.followService().LIZJ("RecCardEditRemarkNameGuideRegistry");
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Bn
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "HalfScreenDialogRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 1002;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return MessagePageStayTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19824012aZ<DialogFragment>() { // from class: X.0etu
                    @Override // X.InterfaceC1022390cbS
                    public final boolean canShowByAppEnvironment(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return true;
                    }

                    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
                    public final boolean canShowWithOtherTriggerPop() {
                        return false;
                    }

                    @Override // X.InterfaceC549150LYw
                    public final void runAsyncTask(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C549160LYx.LIZ(this, true);
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentActivity fragmentActivityLIZJ;
                        Intrinsics.checkNotNullParameter(context, "context");
                        MessagePageStayTrigger messagePageStayTrigger = MessagePageStayTrigger.LIZ;
                        messagePageStayTrigger.getClass();
                        C1110720etv c1110720etv = (C1110720etv) PopViewManager.LIZLLL(C0LNW.LIZ(messagePageStayTrigger));
                        if (c1110720etv != null && (fragmentActivityLIZJ = context.LIZJ()) != null) {
                            C1110520etb c1110520etb = c1110720etv.LIZ;
                            if (c1110520etb instanceof C1110880euB) {
                                C05EQ c05eq = HalfScreenDesktopGuideDialog.Companion;
                                C1110880euB halfScreenDesktopGuideData = (C1110880euB) c1110520etb;
                                InterfaceC1110690ets listener = c1110720etv.LIZIZ;
                                c05eq.getClass();
                                Intrinsics.checkNotNullParameter(halfScreenDesktopGuideData, "halfScreenDesktopGuideData");
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                HalfScreenDesktopGuideDialog halfScreenDesktopGuideDialog = new HalfScreenDesktopGuideDialog();
                                halfScreenDesktopGuideDialog.halfScreenDesktopGuideData = halfScreenDesktopGuideData;
                                halfScreenDesktopGuideDialog.listener = listener;
                                halfScreenDesktopGuideDialog.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                                return halfScreenDesktopGuideDialog;
                            }
                            if (c1110520etb instanceof C1110600etj) {
                                C1110700ett c1110700ett = MediaHalfScreenGuideGuideDialog.Companion;
                                C1110600etj halfScreenDesktopGuideData2 = (C1110600etj) c1110520etb;
                                InterfaceC1110690ets listener2 = c1110720etv.LIZIZ;
                                c1110700ett.getClass();
                                Intrinsics.checkNotNullParameter(halfScreenDesktopGuideData2, "halfScreenDesktopGuideData");
                                Intrinsics.checkNotNullParameter(listener2, "listener");
                                MediaHalfScreenGuideGuideDialog mediaHalfScreenGuideGuideDialog = new MediaHalfScreenGuideGuideDialog();
                                mediaHalfScreenGuideGuideDialog.halfScreenDesktopGuideData = halfScreenDesktopGuideData2;
                                mediaHalfScreenGuideGuideDialog.listener = listener2;
                                mediaHalfScreenGuideGuideDialog.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                                return mediaHalfScreenGuideGuideDialog;
                            }
                            if (c1110520etb instanceof C1110900euD) {
                                C1288204uD c1288204uD = CouponHalfScreenDesktopGuideDialog.Companion;
                                C1110900euD couponHalfScreenDesktopGuideData = (C1110900euD) c1110520etb;
                                InterfaceC1110690ets listener3 = c1110720etv.LIZIZ;
                                c1288204uD.getClass();
                                Intrinsics.checkNotNullParameter(couponHalfScreenDesktopGuideData, "couponHalfScreenDesktopGuideData");
                                Intrinsics.checkNotNullParameter(listener3, "listener");
                                CouponHalfScreenDesktopGuideDialog couponHalfScreenDesktopGuideDialog = new CouponHalfScreenDesktopGuideDialog();
                                couponHalfScreenDesktopGuideDialog.couponHalfScreenDesktopGuideData = couponHalfScreenDesktopGuideData;
                                couponHalfScreenDesktopGuideDialog.listener = listener3;
                                couponHalfScreenDesktopGuideDialog.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                                return couponHalfScreenDesktopGuideDialog;
                            }
                            if (c1110520etb instanceof C1110870euA) {
                                C1110730etw c1110730etw = IncentiveRewardScreenGuideDialog.Companion;
                                C1110870euA incentiveRewardDesktopGuideData = (C1110870euA) c1110520etb;
                                InterfaceC1110690ets listener4 = c1110720etv.LIZIZ;
                                c1110730etw.getClass();
                                Intrinsics.checkNotNullParameter(incentiveRewardDesktopGuideData, "incentiveRewardDesktopGuideData");
                                Intrinsics.checkNotNullParameter(listener4, "listener");
                                IncentiveRewardScreenGuideDialog incentiveRewardScreenGuideDialog = new IncentiveRewardScreenGuideDialog();
                                incentiveRewardScreenGuideDialog.desktopGuideData = incentiveRewardDesktopGuideData;
                                incentiveRewardScreenGuideDialog.dialogListener = listener4;
                                incentiveRewardScreenGuideDialog.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                                return incentiveRewardScreenGuideDialog;
                            }
                            if (c1110520etb instanceof C1110610etk) {
                                C1270604rN c1270604rN = CustomHalfScreenGuideGuideDialog.Companion;
                                C1110610etk halfScreenDesktopGuideData3 = (C1110610etk) c1110520etb;
                                InterfaceC1110690ets listener5 = c1110720etv.LIZIZ;
                                c1270604rN.getClass();
                                Intrinsics.checkNotNullParameter(halfScreenDesktopGuideData3, "halfScreenDesktopGuideData");
                                Intrinsics.checkNotNullParameter(listener5, "listener");
                                CustomHalfScreenGuideGuideDialog customHalfScreenGuideGuideDialog = new CustomHalfScreenGuideGuideDialog();
                                customHalfScreenGuideGuideDialog.halfScreenDesktopGuideData = halfScreenDesktopGuideData3;
                                customHalfScreenGuideGuideDialog.listener = listener5;
                                customHalfScreenGuideGuideDialog.show(fragmentActivityLIZJ.getSupportFragmentManager(), "");
                                return customHalfScreenGuideGuideDialog;
                            }
                            return null;
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11Br
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "NearbyShopBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return NearbyShopBubbleTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new NearbyShopBubbleTask();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11E5
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "StoryFlowPublishSnackBarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 9990;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return PublishSuccessPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new StoryFlowPublishSnackBarTask();
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                PushPermissionUseUgRegistry.LIZ.getClass();
                return new C19821312a8("CouponGotDialogRegistry", "RecommendMeToFamiliarPublishRegistry", "PushPermissionUseUgRegistry", "PushPermissionNotUgRegistry", "UserMaterialAuthRegistry", "ActivityH5Registry", "InterestPopViewRegistry", "ChallengeTaskPublishRegistry");
            }
        });
        LJIIJ(C11BX.LIZ);
        LJIIJ(C11D4.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10t8
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "ProfileGuideFillFlowEditPageRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 100;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return ProfileEditPageTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new ProfileGuideFillFlowTask(new AbstractC1327500kXZ() { // from class: X.0kXa
                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterFrom() {
                        return "profile_edit";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getEnterMethod() {
                        return "enter_homepage_guide";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final String getTag() {
                        return "profile_edit_page";
                    }

                    @Override // X.InterfaceC1327330kXI
                    public final boolean canShowBySync(C112J context) {
                        String string;
                        Intrinsics.checkNotNullParameter(context, "context");
                        ProfileEditPageTrigger profileEditPageTrigger = ProfileEditPageTrigger.LIZ;
                        profileEditPageTrigger.getClass();
                        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(profileEditPageTrigger));
                        if (baseBundle != null) {
                            string = baseBundle.getString("show_edit_flow");
                        } else {
                            string = null;
                        }
                        if (!Intrinsics.areEqual(string, ProfileManager.VERSION) || !SettingsManager.getInstance().getBooleanValue("enable_profile_guide_fill_flow_edit_profile_path", false) || OptProfileEditGuideFillFlow.LIZ()) {
                            return false;
                        }
                        return true;
                    }
                });
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11AX
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "CloneXGuideChangeAvatarRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 20000;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CloneXGuideChangeAvatarTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new AbstractC19823812aX<CloneXGuideChangeAvatarSheetFragment>() { // from class: X.0X5K
                    @Override // X.InterfaceC1022400cbT
                    public final boolean canShowBySync(C112J context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C1AVY.b.LJI();
                    }

                    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
                    public final Object LIZLLL(C112J context) {
                        FragmentManager supportFragmentManager;
                        CloneXGuideChangeAvatarSheetFragment cloneXGuideChangeAvatarSheetFragment;
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
                        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                            C1AVY c1avy = C1AVY.b;
                            C1AVR c1avrLJIIIZ = c1avy.LJIIIZ();
                            if (c1avrLJIIIZ.LJFF()) {
                                C830240Wap c830240Wap = CloneXGuideChangeAvatarSheetFragment.Companion;
                                String filePath = c1avrLJIIIZ.LIZJ();
                                c830240Wap.getClass();
                                Intrinsics.checkNotNullParameter(filePath, "filePath");
                                Bundle bundle = new Bundle();
                                bundle.putString("local_file_path", filePath);
                                cloneXGuideChangeAvatarSheetFragment = new CloneXGuideChangeAvatarSheetFragment();
                                cloneXGuideChangeAvatarSheetFragment.setArguments(bundle);
                            } else {
                                C830240Wap c830240Wap2 = CloneXGuideChangeAvatarSheetFragment.Companion;
                                UrlModel urlModelLIZIZ = c1avrLJIIIZ.LIZIZ();
                                if (urlModelLIZIZ == null) {
                                    urlModelLIZIZ = new UrlModel();
                                }
                                c830240Wap2.getClass();
                                Bundle bundle2 = new Bundle();
                                bundle2.putSerializable("anim_avatar", urlModelLIZIZ);
                                cloneXGuideChangeAvatarSheetFragment = new CloneXGuideChangeAvatarSheetFragment();
                                cloneXGuideChangeAvatarSheetFragment.setArguments(bundle2);
                            }
                            cloneXGuideChangeAvatarSheetFragment.show(supportFragmentManager, "CloneXGuideChangeAvatarSheetFragment");
                            c1avy.LJIILIIL();
                            return cloneXGuideChangeAvatarSheetFragment;
                        }
                        return null;
                    }
                };
            }
        });
        LJIIJ(PushPermissionUseUgRegistry.LIZ);
        LJIIJ(new InterfaceC19821612aB() { // from class: X.10tZ
            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "EntertainmentBubbleRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return LivePhotoEditExperiments.DEFAULT;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return C11ED.LIZJ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return CollectOpenPopViewTrigger.LIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return new C10US();
            }
        });
        LJIIJ(new InterfaceC19821612aB() { // from class: X.11C6
            public static final C1674560tZL LIZIZ = new C1674560tZL();
            public static final EnterHomeTrigger LIZJ = EnterHomeTrigger.LIZ;
            public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

            @Override // X.InterfaceC19821612aB
            public final String getId() {
                return "AntiAddictionEnterHomeRegistry";
            }

            @Override // X.InterfaceC19821612aB
            public final int getPriority() {
                return 306;
            }

            @Override // X.InterfaceC19821612aB
            public final C11EK getBarrierCondition() {
                return Avoid.INSTANCE;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC19823412aT getCondition() {
                return LIZLLL;
            }

            @Override // X.InterfaceC19821612aB
            public final AbstractC856610XcG getTask() {
                return LIZIZ;
            }

            @Override // X.InterfaceC19821612aB
            public final Trigger getTrigger() {
                return LIZJ;
            }
        });
    }

    @Deprecated(message = "deprecated", replaceWith = @ReplaceWith(expression = "stopByScene", imports = {}))
    @JvmStatic
    public static final void stop() {
        stop$default(false, 1, null);
    }

    @Deprecated(message = "deprecated", replaceWith = @ReplaceWith(expression = "restartByScene", imports = {}))
    @JvmStatic
    public static final void restart() {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        PopViewManagerDelegate.LJIILL(C11DR.LIZ);
    }

    public static PopViewManagerConfig LIZIZ() {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        popViewManagerDelegate.getClass();
        PopViewManagerConfig value = PopViewManagerDelegate.LJIILL.getValue(popViewManagerDelegate, PopViewManagerDelegate.LIZIZ[1]);
        if (value == null) {
            return C11EQ.LIZ;
        }
        return value;
    }

    public static Context LIZJ() throws Exception {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        popViewManagerDelegate.getClass();
        Context value = PopViewManagerDelegate.LJIILJJIL.getValue(popViewManagerDelegate, PopViewManagerDelegate.LIZIZ[0]);
        if (value != null) {
            return value;
        }
        throw new Exception("PopViewManager.init() is never called.");
    }

    @JvmStatic
    public static final List<String> LJFF() {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        LIZ.getClass();
        if (LIZIZ().LJJIII) {
            ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
            if (concurrentHashMap.isEmpty()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<Class<? super Trigger>, C11DC>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, it.next().getValue().JC());
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Collection<Trigger> collectionValues = PopViewManagerDelegate.LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Trigger trigger : collectionValues) {
            Intrinsics.checkNotNull(trigger);
            arrayList2.addAll(PopViewManagerDelegate.LJII(trigger));
        }
        return arrayList2;
    }

    @JvmStatic
    public static final boolean isAnyTriggerRunning() {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        LIZ.getClass();
        if (LIZIZ().LJJIII) {
            ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
            if (!concurrentHashMap.isEmpty()) {
                Iterator<Map.Entry<Class<? super Trigger>, C11DC>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isRunning()) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        Collection<Trigger> collectionValues = PopViewManagerDelegate.LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (!collectionValues.isEmpty()) {
            for (Trigger trigger : collectionValues) {
                Intrinsics.checkNotNull(trigger);
                if (PopViewManagerDelegate.LJIIJ(trigger)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final List<String> LJI(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return PopViewManagerDelegate.LJII(trigger);
    }

    @JvmStatic
    public static final boolean LJIIIZ(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return PopViewManagerDelegate.LJIIJ(trigger);
    }

    @JvmStatic
    public static final <T> T LIZLLL(String registryOrTrigger) {
        T t2;
        Intrinsics.checkNotNullParameter(registryOrTrigger, "registryOrTrigger");
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        Function0<Object> function0 = PopViewManagerDelegate.LJIIL.get(registryOrTrigger);
        if (function0 == null || (t2 = (T) function0.invoke()) == null) {
            return null;
        }
        return t2;
    }

    @JvmStatic
    public static final void LJIILLIIL(String str) {
        PopViewManagerDelegate.LIZ.getClass();
        if (str != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) PopViewManagerDelegate.LIZJ, (Function1) new ALambdaS64S1000000_13(str, 0));
        }
    }

    @JvmStatic
    public static final void LIZ(Trigger trigger) {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        LIZ.getClass();
        if (!LIZIZ().LJJ || trigger == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new PopViewManagerDelegate$dismissTrigger$1(trigger, null), 2, null);
    }

    @JvmStatic
    public static final void LJIIJ(InterfaceC19821612aB interfaceC19821612aB) {
        if (interfaceC19821612aB == null) {
            PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
            return;
        }
        AtomicInteger atomicInteger = PopViewManagerDelegate.LJIJJ;
        if (atomicInteger.get() < 2) {
            PopViewManagerDelegate.LJIJI.offer(interfaceC19821612aB);
            if (!atomicInteger.compareAndSet(2, 3)) {
                return;
            }
            PopViewManagerDelegate.LIZ.getClass();
            PopViewManagerDelegate.LIZJ();
            return;
        }
        if (atomicInteger.compareAndSet(2, 3)) {
            PopViewManagerDelegate.LIZ.getClass();
            PopViewManagerDelegate.LIZJ();
        }
        PopViewManagerDelegate.LIZ.getClass();
        PopViewManagerDelegate.LJIILJJIL(interfaceC19821612aB);
    }

    @JvmStatic
    public static final List<Pair<C11DT, WeakReference<C112J>>> LJ(Trigger trigger) {
        List<Pair<C11DT, WeakReference<C112J>>> listEmptyList;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        LIZ.getClass();
        if (LIZIZ().LJJIII) {
            ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
            if (concurrentHashMap.isEmpty()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Class<? super Trigger>, C11DC> entry : concurrentHashMap.entrySet()) {
                if (!Intrinsics.areEqual(entry.getValue().getTrigger(), trigger)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C11DC) ((Map.Entry) it.next()).getValue()).Xv());
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Collection<Trigger> collectionValues = PopViewManagerDelegate.LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Object obj : collectionValues) {
            if (!Intrinsics.areEqual(obj, trigger)) {
                C11DC c11dc = PopViewManagerDelegate.LJ.get(obj.getClass());
                if (c11dc == null || (listEmptyList = c11dc.Xv()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(listEmptyList);
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final List<C11DT> LJII(boolean z) {
        List<C11DT> listZo;
        List<C11DT> listZo2;
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        LIZ.getClass();
        if (LIZIZ().LJJIII) {
            ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
            if (concurrentHashMap.isEmpty()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            if (z) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<Class<? super Trigger>, C11DC>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, it.next().getValue().Zo());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!((C11DT) next).canShowWithOtherTriggerPop()) {
                        arrayList2.add(next);
                    }
                }
                return arrayList2;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<Map.Entry<Class<? super Trigger>, C11DC>> it3 = concurrentHashMap.entrySet().iterator();
            while (it3.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, it3.next().getValue().Zo());
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        if (z) {
            Collection<Trigger> collectionValues = PopViewManagerDelegate.LIZLLL.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it4 = collectionValues.iterator();
            while (it4.hasNext()) {
                C11DC c11dc = PopViewManagerDelegate.LJ.get(it4.next().getClass());
                if (c11dc != null && (listZo2 = c11dc.Zo()) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : listZo2) {
                        if (!((C11DT) obj).canShowWithOtherTriggerPop()) {
                            arrayList5.add(obj);
                        }
                    }
                    arrayList4.addAll(arrayList5);
                }
            }
            return arrayList4;
        }
        Collection<Trigger> collectionValues2 = PopViewManagerDelegate.LIZLLL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Iterator<T> it5 = collectionValues2.iterator();
        while (it5.hasNext()) {
            C11DC c11dc2 = PopViewManagerDelegate.LJ.get(it5.next().getClass());
            if (c11dc2 != null && (listZo = c11dc2.Zo()) != null) {
                arrayList4.addAll(listZo);
            }
        }
        return arrayList4;
    }

    @JvmStatic
    public static final void LJIIJJI(C112J context, Trigger trigger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        PopViewManagerDelegate.LJIL(context, trigger, null);
    }

    @JvmStatic
    public static final boolean LJIILIIL(C112J context, ForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return PopViewManagerDelegate.LJJ(context, trigger, null);
    }

    @JvmStatic
    public static final boolean LJIILL(C112J context, Trigger trigger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        CopyOnWriteArraySet<Class<?>> copyOnWriteArraySet = PopViewManagerDelegate.LJIIIZ;
        if (!copyOnWriteArraySet.contains(trigger.getClass())) {
            copyOnWriteArraySet.add(trigger.getClass());
            PopViewManagerDelegate.LJIL(context, trigger, null);
            return true;
        }
        return false;
    }

    @Deprecated(message = "该方法正在实验中，请勿直接调用", replaceWith = @ReplaceWith(expression = "PopViewManagerDelegate.triggerForce(context, trigger)", imports = {}))
    @JvmStatic
    public static final void LJIILJJIL(C112J context, final TimingCloseForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        if (PopViewManagerDelegate.LJIIJ(trigger)) {
            C19527511Li.LIZ(new ALambdaS858S0100000_27((ForceTrigger) trigger, 21));
            PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
            C11DP c11dp = C11DP.LIZJ;
            popViewManagerDelegate2.getClass();
            PopViewManagerDelegate.LJIIJJI(trigger, null, c11dp);
            return;
        }
        final Lifecycle lifecycle = context.LIZIZ.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            AbstractC792370Uvw abstractC792370Uvw = new AbstractC792370Uvw() { // from class: com.bytedance.ies.popviewmanager.PopViewManagerDelegate$triggerForceExperimental$observer$1
                @Override // X.AbstractC792370Uvw, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC792370Uvw
                public final void LIZ() {
                    ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
                    ForceTrigger forceTrigger = trigger;
                    Intrinsics.checkNotNull(forceTrigger, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.Trigger");
                    C11DC c11dc = concurrentHashMap.get(forceTrigger.getClass());
                    if (c11dc != null) {
                        C19527511Li.LIZ(new ALambdaS850S0100000_19(trigger, 66));
                        PopViewManager.LIZ.getClass();
                        if (PopViewManager.LIZIZ().LJJ) {
                            c11dc.aG(C792360Uvv.LIZJ);
                        }
                        c11dc.T8(C792360Uvv.LIZJ);
                    }
                    PopViewManagerDelegate popViewManagerDelegate3 = PopViewManagerDelegate.LIZ;
                    ForceTrigger forceTrigger2 = trigger;
                    C792360Uvv c792360Uvv = C792360Uvv.LIZJ;
                    popViewManagerDelegate3.getClass();
                    PopViewManagerDelegate.LJIJJ(forceTrigger2, false, c792360Uvv);
                    lifecycle.removeObserver(this);
                }
            };
            lifecycle.addObserver(abstractC792370Uvw);
            PopViewManagerDelegate.LIZLLL.put(trigger.LIZIZ, trigger);
            PopViewManagerDelegate.LIZ.getClass();
            PopViewManagerDelegate.LJIIZILJ(context, trigger, abstractC792370Uvw);
            return;
        }
        PopViewManagerDelegate popViewManagerDelegate3 = PopViewManagerDelegate.LIZ;
        C11DO c11do = C11DO.LIZJ;
        popViewManagerDelegate3.getClass();
        PopViewManagerDelegate.LJIIJJI(trigger, null, c11do);
    }

    public static void stop$default(boolean z, int i, Object obj) {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        PopViewManagerDelegate.LJIJI(C11DR.LIZ);
    }

    @JvmStatic
    public static final void LJIIL(C112J context, Trigger trigger, InterfaceC19823112aQ triggerListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(triggerListener, "triggerListener");
        PopViewManagerDelegate.LJIL(context, trigger, triggerListener);
    }

    @JvmStatic
    public static final void LJIIIIZZ(LifecycleOwner lifecycleOwner, final String[] registriesOrTriggers, Function0<? extends Object> function0) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(registriesOrTriggers, "registriesOrTriggers");
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        for (String str : registriesOrTriggers) {
            PopViewManagerDelegate.LJIIL.put(str, function0);
        }
        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LWf
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                for (String str2 : registriesOrTriggers) {
                    PopViewManagerDelegate.LJIIL.remove(str2);
                }
                lifecycle.removeObserver(this);
            }
        });
    }
}
