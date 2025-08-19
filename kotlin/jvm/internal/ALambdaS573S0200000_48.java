package kotlin.jvm.internal;

import X.AbstractC1040360d4R;
import X.AbstractC2166008Tv;
import X.AbstractC2246591Cpi;
import X.AbstractC2256321DCx;
import X.AbstractViewOnTouchListenerC2261271DVy;
import X.C0FF8;
import X.C0TFA;
import X.C0TS6;
import X.C0XNL;
import X.C1004320c8J;
import X.C1300600jqB;
import X.C1300620jqD;
import X.C1300640jqF;
import X.C1300660jqH;
import X.C1340340ksH;
import X.C1382170lxk;
import X.C1492110op4;
import X.C14K2;
import X.C1540640q5L;
import X.C1695330u6q;
import X.C1719980ukb;
import X.C1722340uoP;
import X.C1723450uqC;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1736770vBg;
import X.C1744080vNT;
import X.C1745560vPr;
import X.C1748700vUv;
import X.C1754050vdY;
import X.C1754140vdh;
import X.C19273510Lq;
import X.C1BNM;
import X.C1D09;
import X.C1D0A;
import X.C1D18;
import X.C1D1W;
import X.C1D96;
import X.C1D9S;
import X.C1DAN;
import X.C1DAO;
import X.C1DAP;
import X.C1DAQ;
import X.C1DCD;
import X.C1DCH;
import X.C1DD0;
import X.C1DD6;
import X.C1DDB;
import X.C1DIK;
import X.C1DSE;
import X.C1DTI;
import X.C1DXR;
import X.C20433414qf;
import X.C20553215Nv;
import X.C20848616bR;
import X.C2132608Gz;
import X.C2244611CmW;
import X.C2245551Co2;
import X.C2245821CoT;
import X.C2246261CpB;
import X.C2246391CpO;
import X.C2246471CpW;
import X.C2246481CpX;
import X.C2246621Cpl;
import X.C2246811Cq4;
import X.C2253121D0p;
import X.C2261671DXm;
import X.C2261681DXn;
import X.C2264571Ddc;
import X.C2264611Ddg;
import X.C2266401DgZ;
import X.C2266421Dgb;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C8284035j;
import X.C964790b6Y;
import X.InterfaceC1655206Tj;
import X.InterfaceC1722550uok;
import X.InterfaceC2209261BRx;
import X.InterfaceC2246461CpV;
import X.InterfaceC2246661Cpp;
import X.InterfaceC2260051DRg;
import X.InterfaceC2262541DaL;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2351151Gty;
import X.InterfaceC375520Eh9;
import X.InterfaceC576170Mc0;
import X.InterpolatorC827910WTa;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.JsonReader;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.livesdk.monitor.trace.TraceEventSenderImpl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView;
import com.bytedance.ott.sourceui.api.utils.extension.CastSourceUIDepndExtKt;
import com.bytedance.ott.sourceui.api.utils.extension.PrimitivesUIExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullExtendHeaderController;
import com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingInnerPushHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.tab.TopFamiliarHomeTab;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeRelativePositionCalcExp;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.userlist.RecommendUserHolder;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.task.WebSocketTask;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.homepage.popview.dialog.center.CenterPopViewBuilder;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.FacialGuessCell;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsHalfChatRoomFragment;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.ExtDataExtension;
import com.ss.android.ugc.aweme.im.quickshare.logic.FeedShareGuideBtnType12Logic;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendOnlineAndLaunchLandingSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill.GroupSplitBillCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.TextRefLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendOnlinePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineColdLaunchNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes.HolidayWishPushWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushBanner;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.PushState;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeBannerNB;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.MultiAccountSocialInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.PromoteFollowInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.QRCodeFollowInnerPushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social.SocialInteractionInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind.StreakRemindInnerPushWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationWindow;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessGameData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.im.shareflip.IMShareIconFlipPresenter;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.QueryResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushDisplayQueryResult;
import com.ss.android.ugc.aweme.innerpush.handler.GeneralInnerPushHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.view.CutMusicScrollTrimView;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.CollectMusicListView;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.payment.ability.PaymentAdUnlockAbility;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.CloseFriendsNewPermissionPresenter;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.CloseFriendsPermissionPresenter;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxAwemeClickComponent;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.HomePageUIService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.push.PastMemoryInnerPushHandler;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosisGuideDialog;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInteractionInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.storytab.ui.holder.SocialStoryPreviewHolder;
import com.ss.android.ugc.aweme.storytab.ui.holder.SocialStoryPublishHolder;
import com.ss.android.ugc.aweme.storytab.ui.holder.SocialStorySectionDateHolder;
import com.ss.android.ugc.aweme.storytab.ui.holder.SocialStorySectionYearTitleHolder;
import com.ss.android.ugc.aweme.storytab.ui.holder.StoryShootHolder;
import com.ss.android.ugc.aweme.tools.external.ma.MAPublishComponent;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.SoundEffectPlayHelper;
import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.network.MainThreadMusicDownloadListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.live.sdk.platform.bytelink.utils.WSSubscribeRequestManager;
import defpackage.v2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ALambdaS573S0200000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1735060v8v c1735060v8v, StreakRemindInnerPushWidget streakRemindInnerPushWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1735060v8v;
        this.l1 = streakRemindInnerPushWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C2244611CmW c2244611CmW, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2244611CmW;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C2245551Co2 c2245551Co2, ScenarioSayHelloContent scenarioSayHelloContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2245551Co2;
        this.l0 = scenarioSayHelloContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C2246261CpB c2246261CpB, C1745560vPr c1745560vPr, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2246261CpB;
        this.l0 = c1745560vPr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1DAN c1dan, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1dan;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1DAO c1dao, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1dao;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1DAP c1dap, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1dap;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1DAQ c1daq, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1daq;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(AbstractC2256321DCx abstractC2256321DCx, AIEmojiViewModel aIEmojiViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC2256321DCx;
        this.l1 = aIEmojiViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(C1DTI c1dti, CollectMusicListView collectMusicListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1dti;
        this.l1 = collectMusicListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(Context context, C1492110op4 c1492110op4, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1492110op4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(Context context, IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(Context context, WebSocketTask webSocketTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = webSocketTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(View view, C2266401DgZ c2266401DgZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c2266401DgZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(View view, EffectViewHolder effectViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = effectViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(View view, TextRefLiveViewHolder textRefLiveViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = textRefLiveViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ViewGroup viewGroup, C2253121D0p c2253121D0p, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = c2253121D0p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(TraceEventSenderImpl traceEventSenderImpl, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = traceEventSenderImpl;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ViewHolderSelectedHandler.Duplicated duplicated, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = duplicated;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(DuxAlertDialog duxAlertDialog, CenterPopViewBuilder centerPopViewBuilder, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxAlertDialog;
        this.l1 = centerPopViewBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(Js2NativeEvent js2NativeEvent, GroupSplitBillViewHolder groupSplitBillViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = js2NativeEvent;
        this.l1 = groupSplitBillViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(Js2NativeEvent js2NativeEvent, GroupSplitBillCellUI groupSplitBillCellUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = js2NativeEvent;
        this.l1 = groupSplitBillCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(IMGuessFacialFragment iMGuessFacialFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMGuessFacialFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(AbsCastSourcePluginLoadingView absCastSourcePluginLoadingView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = absCastSourcePluginLoadingView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ShoppingInnerPushHandler shoppingInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = shoppingInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(AiEmoji aiEmoji, AIEmojiViewModel aIEmojiViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = aiEmoji;
        this.l1 = aIEmojiViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(TopFamiliarHomeTab topFamiliarHomeTab, C1BNM c1bnm, int i) {
        super(0);
        this.$t = i;
        this.l1 = topFamiliarHomeTab;
        this.l0 = c1bnm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(VideoItemParams videoItemParams, FeedShareGuideBtnType12Logic feedShareGuideBtnType12Logic, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = feedShareGuideBtnType12Logic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FacialGameCellLogic facialGameCellLogic, SessionInfo sessionInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = facialGameCellLogic;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FacialResultCellLogic facialResultCellLogic, SessionInfo sessionInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = facialResultCellLogic;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FacialShareCellLogic facialShareCellLogic, SessionInfo sessionInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = facialShareCellLogic;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FacialGuessCell facialGuessCell, RefMsgHint refMsgHint, int i) {
        super(0);
        this.$t = i;
        this.l1 = facialGuessCell;
        this.l0 = refMsgHint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ExtDataExtension.AnonymousClass1 anonymousClass1, C2132608Gz c2132608Gz, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.l0 = c2132608Gz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(IMFeedLiveChannel iMFeedLiveChannel, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMFeedLiveChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(EffectGameDialogFragment effectGameDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectGameDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(EffectGameResponse effectGameResponse, EffectGameDialogFragment effectGameDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = effectGameResponse;
        this.l1 = effectGameDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget, IMUser iMUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = friendOnlineColdLaunchNotificationWidget;
        this.l0 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget, FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget2, List<IMUser> list) {
        super(0);
        this.$t = list;
        this.l1 = friendOnlineColdLaunchNotificationWidget;
        this.l0 = friendOnlineColdLaunchNotificationWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(HolidayWishPushWidget holidayWishPushWidget, IMUser iMUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = holidayWishPushWidget;
        this.l0 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(AntiAddictionPushBanner antiAddictionPushBanner, BannerInfo bannerInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = antiAddictionPushBanner;
        this.l0 = bannerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(STFinishNoticeBannerNB sTFinishNoticeBannerNB, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = sTFinishNoticeBannerNB;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(MultiAccountSocialInnerPushHandler multiAccountSocialInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiAccountSocialInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(PromoteFollowInnerPushHandler promoteFollowInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = promoteFollowInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(QRCodeFollowInnerPushHandler qRCodeFollowInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = qRCodeFollowInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(IMShareIconFlipPresenter iMShareIconFlipPresenter, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMShareIconFlipPresenter;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(IMShareIconFlipPresenter iMShareIconFlipPresenter, Drawable drawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMShareIconFlipPresenter;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(KtvResourceFetcher ktvResourceFetcher, InterfaceC2260051DRg interfaceC2260051DRg, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvResourceFetcher;
        this.l0 = interfaceC2260051DRg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(CutMusicScrollTrimView cutMusicScrollTrimView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = cutMusicScrollTrimView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FeedMuteCoverBasePresenter feedMuteCoverBasePresenter, AnimatorSet animatorSet, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedMuteCoverBasePresenter;
        this.l0 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(PaymentAdUnlockAbility paymentAdUnlockAbility, PaymentAdUnlockAbility paymentAdUnlockAbility2, Function1<? super C964790b6Y, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = paymentAdUnlockAbility;
        this.l0 = paymentAdUnlockAbility2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, C0TFA c0tfa, int i) {
        super(0);
        this.$t = i;
        this.l1 = duetAndDownloadPermissionDialog;
        this.l0 = c0tfa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(CloseFriendsNewPermissionPresenter closeFriendsNewPermissionPresenter, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsNewPermissionPresenter;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(CloseFriendsPermissionPresenter closeFriendsPermissionPresenter, PermissionPanelParams permissionPanelParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsPermissionPresenter;
        this.l0 = permissionPanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(CollectTabVideoFragment collectTabVideoFragment, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = collectTabVideoFragment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FireFoxAwemeClickComponent fireFoxAwemeClickComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = fireFoxAwemeClickComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FaceImageCheckResult faceImageCheckResult, IMRecognizeSenseEntryData iMRecognizeSenseEntryData, int i) {
        super(0);
        this.$t = i;
        this.l1 = faceImageCheckResult;
        this.l0 = iMRecognizeSenseEntryData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(PastMemoryInnerPushHandler pastMemoryInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = pastMemoryInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(SocialInteractionInnerPushHandler socialInteractionInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = socialInteractionInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(BaseNoticePresenter baseNoticePresenter, BaseNoticePresenter<VM> baseNoticePresenter2, Class<VM> cls) {
        super(0);
        this.$t = cls;
        this.l1 = baseNoticePresenter;
        this.l0 = baseNoticePresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(MAPublishComponent mAPublishComponent, C20848616bR c20848616bR, int i) {
        super(0);
        this.$t = i;
        this.l1 = mAPublishComponent;
        this.l0 = c20848616bR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(SoundEffectPlayHelper soundEffectPlayHelper, MusicBuzModel musicBuzModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = soundEffectPlayHelper;
        this.l0 = musicBuzModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(RelatedVideoTransitionFragmentV2.AsyncDialog asyncDialog, RelatedVideoTransitionFragmentV2.AsyncDialog asyncDialog2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = asyncDialog;
        this.l0 = asyncDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(MainThreadMusicDownloadListener mainThreadMusicDownloadListener, DownloadException downloadException, int i) {
        super(0);
        this.$t = i;
        this.l1 = mainThreadMusicDownloadListener;
        this.l0 = downloadException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(WSSubscribeRequestManager wSSubscribeRequestManager, C1DIK c1dik, int i) {
        super(0);
        this.$t = i;
        this.l1 = wSSubscribeRequestManager;
        this.l0 = c1dik;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(Function0 function0, Function0<Unit> function02, C1DCD c1dcd) {
        super(0);
        this.$t = c1dcd;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(Function0 function0, Function0<Unit> function02, NotificationWindow notificationWindow) {
        super(0);
        this.$t = notificationWindow;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(Function0 function0, Function0<Unit> function02, PublishPermissionDialog publishPermissionDialog) {
        super(0);
        this.$t = publishPermissionDialog;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxAlertDialog> objectRef2, CenterPopViewBuilder centerPopViewBuilder) {
        super(0);
        this.$t = centerPopViewBuilder;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        final TopFamiliarHomeTab topFamiliarHomeTab = (TopFamiliarHomeTab) aLambdaS573S0200000_48.l1;
        final C1BNM c1bnm = (C1BNM) aLambdaS573S0200000_48.l0;
        return new InterfaceC2209261BRx() { // from class: X.1D3g
            @Override // X.InterfaceC2209261BRx
            public final void LIZJ() {
                FragmentActivity fragmentActivity;
                ViewGroup viewGroup;
                Context context = c1bnm.LIZIZ;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                TopFamiliarHomeTab topFamiliarHomeTab2 = topFamiliarHomeTab;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTopPageEnter, activity=");
                sb.append(fragmentActivity);
                String strRelease = StringBuilderCache.release(sb);
                topFamiliarHomeTab2.getClass();
                C986103ma.LIZ("TopFamiliarHomeTab", strRelease);
                if (fragmentActivity != null && (viewGroup = (ViewGroup) fragmentActivity.findViewById(HomePageUIService.INSTANCE.getTopLeftEntranceResId())) != null) {
                    FamiliarTabService.INSTANCE.cornerExtensionsService().LIZLLL(fragmentActivity, viewGroup);
                }
            }

            @Override // X.InterfaceC2209261BRx
            public final void LIZIZ(int i, int i2, int i3) {
                TopFamiliarHomeTab topFamiliarHomeTab2 = topFamiliarHomeTab;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beforeTopPageEnter, lastTabType=");
                sb.append(i);
                sb.append(", curTabType=");
                sb.append(i2);
                sb.append(",curPosition=");
                sb.append(i3);
                sb.append(',');
                String strRelease = StringBuilderCache.release(sb);
                topFamiliarHomeTab2.getClass();
                C986103ma.LIZ("TopFamiliarHomeTab", strRelease);
                TopFamiliarHomeTab topFamiliarHomeTab3 = topFamiliarHomeTab;
                if (i2 == 22) {
                    InterfaceC2253771D3c interfaceC2253771D3cLJJLI = topFamiliarHomeTab3.LJJLI();
                    if (interfaceC2253771D3cLJJLI != null) {
                        interfaceC2253771D3cLJJLI.V61(Boolean.FALSE, "FAMILIAR");
                        return;
                    }
                    return;
                }
                topFamiliarHomeTab3.getClass();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2209261BRx
            public final void LIZ(int i, int i2, int i3, C1B2O c1b2o) {
                InterfaceC2253781D3d interfaceC2253781D3d;
                TopFamiliarHomeTab topFamiliarHomeTab2 = topFamiliarHomeTab;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("afterTopPageEnter, lastTabType=");
                sb.append(i);
                sb.append(", curTabType=");
                sb.append(i2);
                sb.append(",curPosition=");
                sb.append(i3);
                sb.append(',');
                String strRelease = StringBuilderCache.release(sb);
                topFamiliarHomeTab2.getClass();
                C986103ma.LIZ("TopFamiliarHomeTab", strRelease);
                TopFamiliarHomeTab topFamiliarHomeTab3 = topFamiliarHomeTab;
                topFamiliarHomeTab3.getClass();
                if (i2 == 22) {
                    InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
                    Boolean boolValueOf = null;
                    if (interfaceC2248271CsQLJFF != null) {
                        boolValueOf = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJI());
                    }
                    boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
                    int[] iArr = {53};
                    Lazy lazy = NoticeManager.LIZ;
                    if ((NoticeManager.LJI(iArr) > 0 || zLIZLLL) && (c1b2o instanceof C1BXO) && (interfaceC2253781D3d = (InterfaceC2253781D3d) c1b2o) != null) {
                        interfaceC2253781D3d.Qt(10);
                    }
                    InterfaceC2253771D3c interfaceC2253771D3cLJJLI = topFamiliarHomeTab3.LJJLI();
                    if (interfaceC2253771D3cLJJLI != null) {
                        interfaceC2253771D3cLJJLI.wQ(Boolean.FALSE);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return super/*androidx.fragment.app.DialogFragment*/.onGetLayoutInflater((Bundle) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        View view = (View) aLambdaS573S0200000_48.l0;
        return new C1722340uoP(((TextRefLiveViewHolder) aLambdaS573S0200000_48.l1).M4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return ((ColdLaunchFriendOnlinePushHandler) aLambdaS573S0200000_48.l1).checkShowCondition((ColdLaunchFriendsOnlinePushContent) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return ((MultiAccountSocialInnerPushHandler) aLambdaS573S0200000_48.l1).isEnableToDisplayNoticePush((InnerPushMessage) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return ((GeneralInnerPushHandler) aLambdaS573S0200000_48.l1).isEnableToDisplayNoticePush((InnerPushMessage) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300640jqF.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300640jqF.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300600jqB.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300660jqH.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300660jqH.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return C1300620jqD.LIZ((PermissionPanelParams) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return ((ShoppingInnerPushHandler) aLambdaS573S0200000_48.l1).isEnableToDisplayNoticePush((InnerPushMessage) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((MainThreadMusicDownloadListener) aLambdaS573S0200000_48.l1).LIZ.LIZIZ((DownloadException) aLambdaS573S0200000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        TraceEventSenderImpl traceEventSenderImpl = (TraceEventSenderImpl) aLambdaS573S0200000_48.l1;
        JSONObject jSONObject = (JSONObject) aLambdaS573S0200000_48.l0;
        traceEventSenderImpl.getClass();
        TraceEventSenderImpl.LIZIZ(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ViewHolderSelectedHandler.Duplicated duplicated = (ViewHolderSelectedHandler.Duplicated) aLambdaS573S0200000_48.l1;
        View content = (View) aLambdaS573S0200000_48.l0;
        duplicated.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id._3pk_res_0x7f0ac0cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        FrameLayout frameLayout = new FrameLayout(((ViewGroup) aLambdaS573S0200000_48.l0).getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return new C1D18(frameLayout, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        if (((DuxAlertDialog) aLambdaS573S0200000_48.l0).isShowing()) {
            ((DuxAlertDialog) aLambdaS573S0200000_48.l0).dismiss();
            ((CenterPopViewBuilder) aLambdaS573S0200000_48.l1).LJIIJ(PopViewCloseType.CLOSE_BY_AUTO_DISMISS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow) aLambdaS573S0200000_48.l1).LIZJ();
        Function0 function0 = (Function0) aLambdaS573S0200000_48.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS573S0200000_48.l0), ((AbsCastSourcePluginLoadingView) aLambdaS573S0200000_48.l1).getLayout(), (AbsCastSourcePluginLoadingView) aLambdaS573S0200000_48.l1, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        View.OnClickListener clickListener;
        STFinishNoticeBannerNB.STFinishNoticeBannerInfo sTFinishNoticeBannerInfo = ((STFinishNoticeBannerNB) aLambdaS573S0200000_48.l1).a;
        if (sTFinishNoticeBannerInfo != null && (clickListener = sTFinishNoticeBannerInfo.getClickListener()) != null) {
            clickListener.onClick((View) aLambdaS573S0200000_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735050v8u c1735050v8uLIZ = ((C1735060v8v) aLambdaS573S0200000_48.l0).LIZ();
        ViewGroup rootBannerView = ((StreakRemindInnerPushWidget) aLambdaS573S0200000_48.l1).getRootBannerView();
        if (rootBannerView != null) {
            C1744080vNT.LJI(rootBannerView, c1735050v8uLIZ, LinkScene.INNER_PUSH);
        }
        lightInteractionService.LIZJ(c1735050v8uLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        final KtvResourceFetcher ktvResourceFetcher = (KtvResourceFetcher) aLambdaS573S0200000_48.l1;
        C1340340ksH c1340340ksH = DoubleBallLoadingDialog.Companion;
        Context context = ktvResourceFetcher.LIZ;
        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S;
        final InterfaceC2260051DRg interfaceC2260051DRg = (InterfaceC2260051DRg) aLambdaS573S0200000_48.l0;
        InterfaceC1655206Tj interfaceC1655206Tj = new InterfaceC1655206Tj() { // from class: X.1DRh
            @Override // X.InterfaceC1655206Tj
            public final void LIZ() {
                ktvResourceFetcher.LIZJ.LIZ();
                ktvResourceFetcher.LIZIZ.LIZLLL();
                ((C2260171DRs) ktvResourceFetcher.LIZLLL.getValue()).LIZ();
                interfaceC2260051DRg.LIZIZ(0, null);
                IMusicExternalServiceKt.LIZ().LJIIJ().d("KtvResourceFetcher user cancel");
            }
        };
        c1340340ksH.getClass();
        ktvResourceFetcher.LJ = C1340340ksH.LIZIZ(context, cancelType, interfaceC1655206Tj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        final RecyclerView recyclerView = ((CutMusicScrollTrimView) aLambdaS573S0200000_48.l1).h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        final CutMusicScrollTrimView cutMusicScrollTrimView = (CutMusicScrollTrimView) aLambdaS573S0200000_48.l1;
        final Context context = (Context) aLambdaS573S0200000_48.l0;
        return new AbstractViewOnTouchListenerC2261271DVy(recyclerView) { // from class: X.1DVf
            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final boolean LIZIZ(int i) {
                return false;
            }

            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final boolean LIZ(int i) {
                RecyclerView recyclerView2 = cutMusicScrollTrimView.h;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView2 = null;
                }
                return recyclerView2.canScrollHorizontally(i);
            }

            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final void LJI(int i, int i2) {
                if (i == 0) {
                    return;
                }
                ConstraintLayout.LayoutParams layoutParams = cutMusicScrollTrimView.s;
                RecyclerView recyclerView2 = null;
                ConstraintLayout.LayoutParams layoutParams2 = null;
                if (layoutParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams = null;
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin > 0) {
                    ConstraintLayout.LayoutParams layoutParams3 = cutMusicScrollTrimView.s;
                    if (layoutParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams3 = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = cutMusicScrollTrimView.s;
                    if (layoutParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams4 = null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = RangesKt___RangesKt.coerceAtLeast(((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin + i, 0);
                    RecyclerView recyclerView3 = cutMusicScrollTrimView.h;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView3 = null;
                    }
                    recyclerView3.scrollBy(i, 0);
                    FrameLayout frameLayout = cutMusicScrollTrimView.k;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        frameLayout = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams5 = cutMusicScrollTrimView.s;
                    if (layoutParams5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    } else {
                        layoutParams2 = layoutParams5;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    CutMusicScrollTrimView cutMusicScrollTrimView2 = cutMusicScrollTrimView;
                    cutMusicScrollTrimView2.d = cutMusicScrollTrimView2.E1();
                    long musicLength = cutMusicScrollTrimView.getMusicLength();
                    Duration.Companion companion = Duration.Companion;
                    if (musicLength >= Duration.m3359getInWholeMillisecondsimpl(DurationKt.toDuration(CutMusicScrollTrimView.N, DurationUnit.SECONDS))) {
                        CutMusicScrollTrimView cutMusicScrollTrimView3 = cutMusicScrollTrimView;
                        CutMusicScrollTrimView.a2(cutMusicScrollTrimView3, cutMusicScrollTrimView3.T1(cutMusicScrollTrimView3.d), true);
                        return;
                    }
                    return;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView4 = cutMusicScrollTrimView;
                cutMusicScrollTrimView4.w -= i;
                int defaultContainer = cutMusicScrollTrimView4.getDefaultContainer();
                Duration.Companion companion2 = Duration.Companion;
                long musicLength2 = cutMusicScrollTrimView.getMusicLength();
                DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                long jM3379timesUwyO8pc = Duration.m3379timesUwyO8pc(DurationKt.toDuration(musicLength2, durationUnit), defaultContainer);
                long duration = DurationKt.toDuration(cutMusicScrollTrimView.getVideoLength(), durationUnit);
                CutMusicScrollTrimView cutMusicScrollTrimView5 = cutMusicScrollTrimView;
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(jM3379timesUwyO8pc, Duration.m3377plusLRDsOJo(duration, Duration.m3379timesUwyO8pc(cutMusicScrollTrimView5.x, cutMusicScrollTrimView5.w))) / CutMusicScrollTrimView.f11398O), cutMusicScrollTrimView.getMaxAreaCount());
                List<Float> list = cutMusicScrollTrimView.b;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                if (iCoerceAtLeast == list.size()) {
                    return;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView6 = cutMusicScrollTrimView;
                CutMusicScrollTrimView.Companion companion3 = CutMusicScrollTrimView.L;
                AVMusicWaveBean aVMusicWaveBean = cutMusicScrollTrimView6.a;
                if (aVMusicWaveBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveBean");
                    aVMusicWaveBean = null;
                }
                float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
                Intrinsics.checkNotNull(musicWavePointArray);
                companion3.getClass();
                cutMusicScrollTrimView6.b = ArraysKt___ArraysJvmKt.asList(CutMusicScrollTrimView.Companion.LIZ(iCoerceAtLeast, musicWavePointArray));
                notifyDataSetChanged();
                RecyclerView recyclerView4 = cutMusicScrollTrimView.h;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView4 = null;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView7 = cutMusicScrollTrimView;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(cutMusicScrollTrimView7.g, cutMusicScrollTrimView7.m944getTimePerPixelUwyO8pc())) - cutMusicScrollTrimView.getDefaultContainer();
                RecyclerView recyclerView5 = cutMusicScrollTrimView.h;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView5 = null;
                }
                recyclerView4.scrollBy(iRoundToInt - recyclerView5.computeHorizontalScrollOffset(), 0);
                RecyclerView recyclerView6 = cutMusicScrollTrimView.h;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                } else {
                    recyclerView2 = recyclerView6;
                }
                final CutMusicScrollTrimView cutMusicScrollTrimView8 = cutMusicScrollTrimView;
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.1DVm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CutMusicScrollTrimView cutMusicScrollTrimView9 = cutMusicScrollTrimView8;
                        cutMusicScrollTrimView9.d = cutMusicScrollTrimView9.E1();
                        CutMusicScrollTrimView cutMusicScrollTrimView10 = cutMusicScrollTrimView8;
                        cutMusicScrollTrimView10.e = cutMusicScrollTrimView10.H1();
                        long musicLength3 = cutMusicScrollTrimView8.getMusicLength();
                        Duration.Companion companion4 = Duration.Companion;
                        if (musicLength3 >= Duration.m3359getInWholeMillisecondsimpl(DurationKt.toDuration(CutMusicScrollTrimView.N, DurationUnit.SECONDS))) {
                            CutMusicScrollTrimView cutMusicScrollTrimView11 = cutMusicScrollTrimView8;
                            CutMusicScrollTrimView.a2(cutMusicScrollTrimView11, cutMusicScrollTrimView11.T1(cutMusicScrollTrimView11.d), true);
                        }
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            @Override // X.AbstractViewOnTouchListenerC2261271DVy, android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2261081DVf.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }

            {
                this.q = true;
                float[] fArr = this.j;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float[] fArr2 = this.i;
                fArr2[0] = 3.0E-4f;
                fArr2[1] = 3.0E-4f;
                float[] fArr3 = this.e;
                fArr3[0] = 0.45f;
                fArr3[1] = 0.0f;
                this.a.LIZIZ = 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        final RecyclerView recyclerView = ((CutMusicScrollTrimView) aLambdaS573S0200000_48.l1).h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("waveView");
            recyclerView = null;
        }
        final CutMusicScrollTrimView cutMusicScrollTrimView = (CutMusicScrollTrimView) aLambdaS573S0200000_48.l1;
        final Context context = (Context) aLambdaS573S0200000_48.l0;
        return new AbstractViewOnTouchListenerC2261271DVy(recyclerView) { // from class: X.1DVe
            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final boolean LIZIZ(int i) {
                return false;
            }

            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final boolean LIZ(int i) {
                RecyclerView recyclerView2 = cutMusicScrollTrimView.h;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView2 = null;
                }
                return recyclerView2.canScrollHorizontally(i);
            }

            @Override // X.AbstractViewOnTouchListenerC2261271DVy
            public final void LJI(int i, int i2) {
                if (i == 0) {
                    return;
                }
                ConstraintLayout.LayoutParams layoutParams = cutMusicScrollTrimView.s;
                RecyclerView recyclerView2 = null;
                ConstraintLayout.LayoutParams layoutParams2 = null;
                if (layoutParams == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    layoutParams = null;
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin > 0) {
                    ConstraintLayout.LayoutParams layoutParams3 = cutMusicScrollTrimView.s;
                    if (layoutParams3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams3 = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = cutMusicScrollTrimView.s;
                    if (layoutParams4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                        layoutParams4 = null;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = RangesKt___RangesKt.coerceAtLeast(((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin - i, 0);
                    RecyclerView recyclerView3 = cutMusicScrollTrimView.h;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("waveView");
                        recyclerView3 = null;
                    }
                    recyclerView3.scrollBy(i, 0);
                    FrameLayout frameLayout = cutMusicScrollTrimView.k;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                        frameLayout = null;
                    }
                    ConstraintLayout.LayoutParams layoutParams5 = cutMusicScrollTrimView.s;
                    if (layoutParams5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLayoutParams");
                    } else {
                        layoutParams2 = layoutParams5;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    CutMusicScrollTrimView cutMusicScrollTrimView2 = cutMusicScrollTrimView;
                    cutMusicScrollTrimView2.e = cutMusicScrollTrimView2.H1();
                    long musicLength = cutMusicScrollTrimView.getMusicLength();
                    Duration.Companion companion = Duration.Companion;
                    if (musicLength >= Duration.m3359getInWholeMillisecondsimpl(DurationKt.toDuration(CutMusicScrollTrimView.N, DurationUnit.SECONDS))) {
                        CutMusicScrollTrimView cutMusicScrollTrimView3 = cutMusicScrollTrimView;
                        CutMusicScrollTrimView.a2(cutMusicScrollTrimView3, cutMusicScrollTrimView3.T1(cutMusicScrollTrimView3.e), false);
                        return;
                    }
                    return;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView4 = cutMusicScrollTrimView;
                cutMusicScrollTrimView4.w += i;
                int defaultContainer = cutMusicScrollTrimView4.getDefaultContainer();
                Duration.Companion companion2 = Duration.Companion;
                long musicLength2 = cutMusicScrollTrimView.getMusicLength();
                DurationUnit durationUnit = DurationUnit.MILLISECONDS;
                long jM3379timesUwyO8pc = Duration.m3379timesUwyO8pc(DurationKt.toDuration(musicLength2, durationUnit), defaultContainer);
                long duration = DurationKt.toDuration(cutMusicScrollTrimView.getVideoLength(), durationUnit);
                CutMusicScrollTrimView cutMusicScrollTrimView5 = cutMusicScrollTrimView;
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(jM3379timesUwyO8pc, Duration.m3377plusLRDsOJo(duration, Duration.m3379timesUwyO8pc(cutMusicScrollTrimView5.x, cutMusicScrollTrimView5.w))) / CutMusicScrollTrimView.f11398O), cutMusicScrollTrimView.getMaxAreaCount());
                List<Float> list = cutMusicScrollTrimView.b;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    list = null;
                }
                if (iCoerceAtLeast == list.size()) {
                    return;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView6 = cutMusicScrollTrimView;
                CutMusicScrollTrimView.Companion companion3 = CutMusicScrollTrimView.L;
                AVMusicWaveBean aVMusicWaveBean = cutMusicScrollTrimView6.a;
                if (aVMusicWaveBean == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveBean");
                    aVMusicWaveBean = null;
                }
                float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
                Intrinsics.checkNotNull(musicWavePointArray);
                companion3.getClass();
                cutMusicScrollTrimView6.b = ArraysKt___ArraysJvmKt.asList(CutMusicScrollTrimView.Companion.LIZ(iCoerceAtLeast, musicWavePointArray));
                notifyDataSetChanged();
                RecyclerView recyclerView4 = cutMusicScrollTrimView.h;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView4 = null;
                }
                CutMusicScrollTrimView cutMusicScrollTrimView7 = cutMusicScrollTrimView;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(Duration.m3342divLRDsOJo(cutMusicScrollTrimView7.f, cutMusicScrollTrimView7.m944getTimePerPixelUwyO8pc()));
                RecyclerView recyclerView5 = cutMusicScrollTrimView.h;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                    recyclerView5 = null;
                }
                recyclerView4.scrollBy(iRoundToInt - recyclerView5.computeHorizontalScrollOffset(), 0);
                RecyclerView recyclerView6 = cutMusicScrollTrimView.h;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("waveView");
                } else {
                    recyclerView2 = recyclerView6;
                }
                final CutMusicScrollTrimView cutMusicScrollTrimView8 = cutMusicScrollTrimView;
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.1DVn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CutMusicScrollTrimView cutMusicScrollTrimView9 = cutMusicScrollTrimView8;
                        cutMusicScrollTrimView9.d = cutMusicScrollTrimView9.E1();
                        CutMusicScrollTrimView cutMusicScrollTrimView10 = cutMusicScrollTrimView8;
                        cutMusicScrollTrimView10.e = cutMusicScrollTrimView10.H1();
                        long musicLength3 = cutMusicScrollTrimView8.getMusicLength();
                        Duration.Companion companion4 = Duration.Companion;
                        if (musicLength3 >= Duration.m3359getInWholeMillisecondsimpl(DurationKt.toDuration(CutMusicScrollTrimView.N, DurationUnit.SECONDS))) {
                            CutMusicScrollTrimView cutMusicScrollTrimView11 = cutMusicScrollTrimView8;
                            CutMusicScrollTrimView.a2(cutMusicScrollTrimView11, cutMusicScrollTrimView11.T1(cutMusicScrollTrimView11.e), false);
                        }
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
            @Override // X.AbstractViewOnTouchListenerC2261271DVy, android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2261071DVe.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }

            {
                this.q = true;
                float[] fArr = this.j;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float[] fArr2 = this.i;
                fArr2[0] = 3.0E-4f;
                fArr2[1] = 3.0E-4f;
                float[] fArr3 = this.e;
                fArr3[0] = 0.45f;
                fArr3[1] = 0.0f;
                this.a.LIZIZ = 0;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CreativeMonitorExperiment.LJII("facial_features_audit_not_pass_click", new ALambdaS520S0200000_48((FaceImageCheckResult) aLambdaS573S0200000_48.l1, (IMRecognizeSenseEntryData) aLambdaS573S0200000_48.l0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CommonItemView commonItemView = (CommonItemView) ((DuetAndDownloadPermissionDialog) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.fx5);
        if (commonItemView != null) {
            commonItemView.setRightText(((C0TFA) aLambdaS573S0200000_48.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CommonItemView commonItemView = (CommonItemView) ((DuetAndDownloadPermissionDialog) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.fx4);
        if (commonItemView != null) {
            commonItemView.setRightText(((C0TFA) aLambdaS573S0200000_48.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CommonItemView commonItemView = (CommonItemView) ((DuetAndDownloadPermissionDialog) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.fx6);
        if (commonItemView != null) {
            commonItemView.setRightText(((C0TFA) aLambdaS573S0200000_48.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CreativeMonitorExperiment.LJII("facial_features_audit_not_pass_show", new ALambdaS520S0200000_48((FaceImageCheckResult) aLambdaS573S0200000_48.l1, (IMRecognizeSenseEntryData) aLambdaS573S0200000_48.l0, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        ((PublishPermissionDialog) aLambdaS573S0200000_48.l1).dismissSafely();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((CoverDiagnosisGuideDialog) aLambdaS573S0200000_48.l1).dismiss();
        ((Function0) aLambdaS573S0200000_48.l0).invoke();
        CreativeMonitorExperiment.LJ("cover_detect_guide_popup_click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return (BaseNoticeVM) ((BaseNoticePresenter) aLambdaS573S0200000_48.l1).getQContext().vmOfFragment((Class) aLambdaS573S0200000_48.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        return new C1D0A(new View(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        MapModeKtxKt.runOnUiThread((RelatedVideoTransitionFragmentV2.AsyncDialog) aLambdaS573S0200000_48.l1, 0L, new ALambdaS879S0100000_48((Function0) aLambdaS573S0200000_48.l0, (Function0<Unit>) 605));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((WSSubscribeRequestManager) aLambdaS573S0200000_48.l1).LIZJ.remove(Long.valueOf(((C1DIK) aLambdaS573S0200000_48.l0).LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        FrameLayout frameLayout = new FrameLayout(((ViewGroup) aLambdaS573S0200000_48.l0).getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        return new C1D1W(frameLayout, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d2c43, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecommendUserHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d2c43, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecommendUserHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        WsChannelBridgeService wsChannelBridgeService = WsServiceManager.INSTANCE.getWsChannelBridgeService();
        Context applicationContext = ((Context) aLambdaS573S0200000_48.l0).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        wsChannelBridgeService.init((Application) applicationContext);
        ((WebSocketTask) aLambdaS573S0200000_48.l1).connectWS();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS573S0200000_48.l0).element;
        if (dialog != null && dialog.isShowing()) {
            DuxAlertDialog duxAlertDialog = (DuxAlertDialog) ((Ref.ObjectRef) aLambdaS573S0200000_48.l0).element;
            if (duxAlertDialog != null) {
                duxAlertDialog.dismiss();
            }
            ((CenterPopViewBuilder) aLambdaS573S0200000_48.l1).LJIIJ(PopViewCloseType.CLOSE_BY_AUTO_DISMISS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        C1D96.LIZJ((VideoItemParams) aLambdaS573S0200000_48.l0);
        FeedShareGuideBtnType12Logic feedShareGuideBtnType12Logic = (FeedShareGuideBtnType12Logic) aLambdaS573S0200000_48.l1;
        long serverTime = NetworkUtils.getServerTime();
        feedShareGuideBtnType12Logic.getClass();
        C1754050vdY.LJ().LIZ.storeLong("key_feed_share_guide_bar_freq_time_v2", serverTime);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((EffectGameDialogFragment) aLambdaS573S0200000_48.l1).initErrorView(false);
        EffectGameDialogFragment effectGameDialogFragment = (EffectGameDialogFragment) aLambdaS573S0200000_48.l1;
        EffectGameResponse effectGameResponse = (EffectGameResponse) aLambdaS573S0200000_48.l0;
        Intrinsics.checkNotNull(effectGameResponse);
        effectGameDialogFragment.setRecentList(effectGameResponse);
        EffectGameDialogFragment effectGameDialogFragment2 = (EffectGameDialogFragment) aLambdaS573S0200000_48.l1;
        EffectGameResponse effectGameResponse2 = (EffectGameResponse) aLambdaS573S0200000_48.l0;
        Intrinsics.checkNotNull(effectGameResponse2);
        effectGameDialogFragment2.setRecommendList(effectGameResponse2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Context context = ((View) aLambdaS573S0200000_48.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final TTVideoPlayerManager tTVideoPlayerManager = new TTVideoPlayerManager(context, false, "im_effect_list_video", "im_effect_list_video_sub_tag", 2);
        final EffectViewHolder effectViewHolder = (EffectViewHolder) aLambdaS573S0200000_48.l1;
        tTVideoPlayerManager.LJJ(true);
        tTVideoPlayerManager.LJIILL(2);
        tTVideoPlayerManager.LJIJI(false);
        tTVideoPlayerManager.d = new InterfaceC2351151Gty() { // from class: X.1DDf
            @Override // X.InterfaceC2351151Gty
            public final void LLD(boolean z) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPlayComplete() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepare() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onPrepared() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onProgressUpdate(int i, int i2) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC2351151Gty
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC2351151Gty
            public final void m(boolean z) {
                EffectViewHolder effectViewHolder2 = effectViewHolder;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holder onPlayStateSwitch = ");
                sb.append(z);
                effectViewHolder2.i2(StringBuilderCache.release(sb));
                if (!z) {
                    RemoteImageView remoteImageView = effectViewHolder.b;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                RemoteImageView remoteImageView2 = effectViewHolder.b;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(8);
                }
                effectViewHolder.j2(true);
            }

            @Override // X.InterfaceC2351151Gty
            public final void onError(String str) {
                C503960Jip c503960Jip;
                UrlModel urlModelLJII;
                List<String> urlList;
                String str2;
                EffectViewHolder effectViewHolder2 = effectViewHolder;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("holder error = ");
                sb.append(str);
                effectViewHolder2.i2(StringBuilderCache.release(sb));
                effectViewHolder.j2(false);
                C2256471DDm c2256471DDm = effectViewHolder.f10656m;
                if (c2256471DDm != null && (c503960Jip = c2256471DDm.LIZ) != null && (urlModelLJII = c503960Jip.LJII()) != null && (urlList = urlModelLJII.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    TTVideoPlayerManager tTVideoPlayerManager2 = tTVideoPlayerManager;
                    EffectViewHolder effectViewHolder3 = effectViewHolder;
                    tTVideoPlayerManager2.LJIIZILJ(str2);
                    effectViewHolder3.f = false;
                    effectViewHolder3.k2();
                }
            }
        };
        return tTVideoPlayerManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String secUid;
        IMContact iMContact;
        ((FriendOnlineColdLaunchNotificationWidget) aLambdaS573S0200000_48.l1).recordBtmInfo();
        C1748700vUv c1748700vUv = C1748700vUv.LIZ;
        List list = (List) aLambdaS573S0200000_48.l0;
        if (list != null && (iMContact = (IMContact) list.get(0)) != null) {
            secUid = iMContact.getSecUid();
        } else {
            secUid = null;
        }
        c1748700vUv.LIZLLL("", secUid, "inner_push", null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CheckResult checkResultShouldShowInnerPush = ((QRCodeFollowInnerPushHandler) aLambdaS573S0200000_48.l1).shouldShowInnerPush((InnerPushMessage) aLambdaS573S0200000_48.l0);
        if (checkResultShouldShowInnerPush.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultShouldShowInnerPush.getReason());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ViewGroup.LayoutParams layoutParams = null;
        ICastLoadingView loadingView = CastSourceUIDepndExtKt.getLoadingView(((AbsCastSourcePluginLoadingView) aLambdaS573S0200000_48.l1).getDepend(), (Context) aLambdaS573S0200000_48.l0, null);
        View view = loadingView.getView();
        ((AbsCastSourcePluginLoadingView) aLambdaS573S0200000_48.l1).getLoadingStatusView().addView(view, 0);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = PrimitivesUIExtKt.getDpInt(28);
            layoutParams2.height = PrimitivesUIExtKt.getDpInt(28);
            layoutParams = layoutParams2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return loadingView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Function0 function0 = (Function0) aLambdaS573S0200000_48.l0;
        if (function0 != null) {
            function0.invoke();
        }
        AbstractC2246591Cpi abstractC2246591Cpi = ((NotificationWindow) aLambdaS573S0200000_48.l1).LIZIZ;
        if (abstractC2246591Cpi != null) {
            abstractC2246591Cpi.LJIIIZ();
        }
        InterfaceC2246661Cpp interfaceC2246661Cpp = ((NotificationWindow) aLambdaS573S0200000_48.l1).LIZLLL;
        if (interfaceC2246661Cpp != null) {
            interfaceC2246661Cpp.onWindowDismiss();
        }
        NotificationWindow notificationWindow = (NotificationWindow) aLambdaS573S0200000_48.l1;
        notificationWindow.LIZLLL = null;
        AbstractC2246591Cpi abstractC2246591Cpi2 = notificationWindow.LIZIZ;
        if (abstractC2246591Cpi2 != null && !abstractC2246591Cpi2.LJII()) {
            C2246621Cpl.LIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RemoteImageView remoteImageViewLJJJIL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJIL();
        if (remoteImageViewLJJJIL != null) {
            remoteImageViewLJJJIL.setImageDrawable(new BitmapDrawable((Bitmap) aLambdaS573S0200000_48.l0));
        }
        RemoteImageView remoteImageViewLJJJIL2 = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJIL();
        if (remoteImageViewLJJJIL2 != null) {
            ViewExtensionFunctionsKt.setMargin(remoteImageViewLJJJIL2, 0, 0, 0, 2);
        }
        TextView textViewLJJJJJL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJJJL();
        if (textViewLJJJJJL != null) {
            textViewLJJJJJL.setText(IMShareIconFlipExp.LIZ().LJI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RemoteImageView remoteImageViewLJJJIL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJIL();
        if (remoteImageViewLJJJIL != null) {
            remoteImageViewLJJJIL.setImageDrawable(new BitmapDrawable((Bitmap) aLambdaS573S0200000_48.l0));
        }
        RemoteImageView remoteImageViewLJJJIL2 = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJIL();
        if (remoteImageViewLJJJIL2 != null) {
            ViewExtensionFunctionsKt.setMargin(remoteImageViewLJJJIL2, 0, 0, 0, 2);
        }
        TextView textViewLJJJJJL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJJJL();
        if (textViewLJJJJJL != null) {
            textViewLJJJJJL.setText(IMShareIconFlipExp.LIZ().LJI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RemoteImageView remoteImageViewLJJJIL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJIL();
        if (remoteImageViewLJJJIL != null) {
            remoteImageViewLJJJIL.setImageDrawable((Drawable) aLambdaS573S0200000_48.l0);
        }
        TextView textViewLJJJJJL = ((IMShareIconFlipPresenter) aLambdaS573S0200000_48.l1).LJJJJJL();
        if (textViewLJJJJJL != null) {
            textViewLJJJJJL.setText(IMShareIconFlipExp.LIZ().LJI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Function0 function0 = (Function0) aLambdaS573S0200000_48.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((C1DCH) ((C1DCD) aLambdaS573S0200000_48.l1).d.getValue()).LIZIZ.setValue(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        AbstractC1040360d4R abstractC1040360d4R;
        C1DXR c1dxr;
        C2261681DXn c2261681DXn = ((CollectTabVideoFragment) aLambdaS573S0200000_48.l1).f11861X;
        if (c2261681DXn == null) {
            return null;
        }
        int iLJIJ = c2261681DXn.LJIJ(((Aweme) aLambdaS573S0200000_48.l0).getAid());
        RecyclerView recyclerView = ((CollectTabVideoFragment) aLambdaS573S0200000_48.l1).o;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJ);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) || (abstractC1040360d4R = (AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition) == null || (c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class)) == null) {
            return null;
        }
        return c1dxr.LJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        MomentPullExtendHeaderController momentPullExtendHeaderController = ((C2244611CmW) aLambdaS573S0200000_48.l1).a;
        Context context = ((View) aLambdaS573S0200000_48.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        momentPullExtendHeaderController.getClass();
        if (C8284035j.LIZ()) {
            momentPullExtendHeaderController.LJIJI(context, "message_icon_click");
        } else {
            MomentPullExtendHeaderController.LJIJJ(context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        AbstractC1040360d4R abstractC1040360d4R;
        C1DXR c1dxr;
        C2261671DXm c2261671DXm = ((FireFoxAwemeListFragment) aLambdaS573S0200000_48.l1).f11881t;
        if (c2261671DXm == null) {
            return null;
        }
        int iLJIJ = c2261671DXm.LJIJ(((Aweme) aLambdaS573S0200000_48.l0).getAid());
        RecyclerView recyclerView = ((FireFoxAwemeListFragment) aLambdaS573S0200000_48.l1).o;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJ);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) || (abstractC1040360d4R = (AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition) == null || (c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class)) == null) {
            return null;
        }
        return c1dxr.LJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        AbstractC1040360d4R abstractC1040360d4R;
        C1DXR c1dxr;
        C2261671DXm c2261671DXm = ((FireFoxAwemeListFragment) aLambdaS573S0200000_48.l1).f11881t;
        if (c2261671DXm == null) {
            return null;
        }
        int iLJIJ = c2261671DXm.LJIJ(((Aweme) aLambdaS573S0200000_48.l0).getAid());
        RecyclerView recyclerView = ((FireFoxAwemeListFragment) aLambdaS573S0200000_48.l1).o;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iLJIJ);
        } else {
            viewHolderFindViewHolderForAdapterPosition = null;
        }
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) || (abstractC1040360d4R = (AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition) == null || (c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class)) == null) {
            return null;
        }
        return c1dxr.LJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        CheckResult checkResultShouldShowInnerPush = ((SocialInteractionInnerPushHandler) aLambdaS573S0200000_48.l1).shouldShowInnerPush((InnerPushMessage) aLambdaS573S0200000_48.l0);
        if (checkResultShouldShowInnerPush.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultShouldShowInnerPush.getReason());
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d35a2, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SocialStoryPreviewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d359f, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SocialStoryPublishHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d3595, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SocialStorySectionDateHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d35a4, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SocialStorySectionYearTitleHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS573S0200000_48.l0).getContext()), R.layout.__res_0x7f0d35a6, (ViewGroup) aLambdaS573S0200000_48.l0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new StoryShootHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (C2253121D0p) aLambdaS573S0200000_48.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((C1DSE) ((SoundEffectPlayHelper) aLambdaS573S0200000_48.l1).LIZJ.getValue()).LIZLLL((MusicBuzModel) aLambdaS573S0200000_48.l0);
        SoundEffectPlayHelper soundEffectPlayHelper = (SoundEffectPlayHelper) aLambdaS573S0200000_48.l1;
        MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS573S0200000_48.l0;
        ((C1DSE) soundEffectPlayHelper.LIZJ.getValue()).LJ(musicBuzModel);
        soundEffectPlayHelper.LIZ.LJ(musicBuzModel, 0, musicBuzModel.getDuration(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        AbstractC2256321DCx abstractC2256321DCx = (AbstractC2256321DCx) aLambdaS573S0200000_48.l0;
        if ((abstractC2256321DCx instanceof C1DD6) || (abstractC2256321DCx instanceof C1DDB)) {
            ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).r = true;
            IMLog.i("terminatePoll");
            AIEmojiViewModel aIEmojiViewModel = (AIEmojiViewModel) aLambdaS573S0200000_48.l1;
            QmiHandler.removeMessages2(aIEmojiViewModel.el1(), 2);
            QmiHandler.removeMessages2(aIEmojiViewModel.el1(), 1);
            ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).nl1();
        }
        ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).dl1().setValue((AbstractC2256321DCx) aLambdaS573S0200000_48.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        C2266421Dgb c2266421DgbLIZ = LandscapeRelativePositionCalcExp.LIZ();
        View view = (View) aLambdaS573S0200000_48.l0;
        C2266401DgZ c2266401DgZ = (C2266401DgZ) aLambdaS573S0200000_48.l1;
        int height = ((view.getHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LJII(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LJIIIIZZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LJFF(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (c2266401DgZ.a.getInt("interaction_top", -1) != height) {
            c2266401DgZ.a.storeBoolean("force_calculate_relative_position", true);
            c2266401DgZ.a.storeInt("interaction_top", height);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        int i;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = ((Context) aLambdaS573S0200000_48.l0).getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS573S0200000_48.l1;
        iMGuessFacialFragment.t4 = displayMetrics.heightPixels;
        if (i2 / r0 > SpringFacialSettings.LIZ().getWideScreenBias()) {
            i = 1;
        } else {
            i = 0;
        }
        ((IMGuessFacialFragment) aLambdaS573S0200000_48.l1).s4 = i;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        XReadableMap xReadableMapOptMap;
        XReadableMap params = ((Js2NativeEvent) aLambdaS573S0200000_48.l0).getParams();
        if (params == null) {
            return null;
        }
        GroupSplitBillViewHolder groupSplitBillViewHolder = (GroupSplitBillViewHolder) aLambdaS573S0200000_48.l1;
        if (Intrinsics.areEqual(XCollectionsKt.optString(params, "message_id", ""), groupSplitBillViewHolder.Z2().getUuid()) && (xReadableMapOptMap = XCollectionsKt.optMap(params, "local_ext_params", null)) != null) {
            XCollectionsKt.optInt(xReadableMapOptMap, "bill_status", 0);
            int iOptInt = XCollectionsKt.optInt(xReadableMapOptMap, "user_status", 0);
            Map<String, String> localExt = groupSplitBillViewHolder.Z2().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:user_status", String.valueOf(iOptInt));
            Map<String, String> localExt2 = groupSplitBillViewHolder.Z2().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            localExt2.put("a:unpay_user_count", String.valueOf(XCollectionsKt.optInt(xReadableMapOptMap, "left_users_count", -1)));
            C1736770vBg.LJJII(groupSplitBillViewHolder.Z2());
            groupSplitBillViewHolder.q4(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RipsChatRoomFragment ripsChatRoomFragment;
        if (IMFacialManager.LJ(((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getActiveStatus(), ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getExerciseStatus())) {
            ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).mobClick();
            Context context = ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getContext();
            FragmentActivity activity = ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getActivity();
            boolean zIsSelfMessage = ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).isSelfMessage();
            FacialGameCellLogic facialGameCellLogic = (FacialGameCellLogic) aLambdaS573S0200000_48.l1;
            IMFacialManager.LJII(context, activity, zIsSelfMessage, facialGameCellLogic.response, facialGameCellLogic.getContent(), (SessionInfo) aLambdaS573S0200000_48.l0, ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getCurrentMessage(), ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getConversation());
            if (((SessionInfo) aLambdaS573S0200000_48.l0).getFromHalfScreen()) {
                Fragment fragment = ((FacialGameCellLogic) aLambdaS573S0200000_48.l1).getFragment();
                if ((fragment instanceof RipsHalfChatRoomFragment) && (ripsChatRoomFragment = (RipsChatRoomFragment) fragment) != null) {
                    ripsChatRoomFragment.w(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RipsChatRoomFragment ripsChatRoomFragment;
        if (IMFacialManager.LJFF(((FacialResultCellLogic) aLambdaS573S0200000_48.l1).getActiveStatus(), ((FacialResultCellLogic) aLambdaS573S0200000_48.l1).getExerciseStatus())) {
            ((FacialResultCellLogic) aLambdaS573S0200000_48.l1).mobClick();
            FacialResultCellLogic facialResultCellLogic = (FacialResultCellLogic) aLambdaS573S0200000_48.l1;
            IMFacialManager.LJIIIIZZ(facialResultCellLogic.response, facialResultCellLogic.getContent(), (SessionInfo) aLambdaS573S0200000_48.l0, ((FacialResultCellLogic) aLambdaS573S0200000_48.l1).getCurrentMessage(), ((FacialResultCellLogic) aLambdaS573S0200000_48.l1).getConversation());
            if (((SessionInfo) aLambdaS573S0200000_48.l0).getFromHalfScreen()) {
                Fragment fragment = ((FacialResultCellLogic) aLambdaS573S0200000_48.l1).getFragment();
                if ((fragment instanceof RipsHalfChatRoomFragment) && (ripsChatRoomFragment = (RipsChatRoomFragment) fragment) != null) {
                    ripsChatRoomFragment.w(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        RipsChatRoomFragment ripsChatRoomFragment;
        if (IMFacialManager.LJI(((FacialShareCellLogic) aLambdaS573S0200000_48.l1).getActiveStatus())) {
            ((FacialShareCellLogic) aLambdaS573S0200000_48.l1).mobClick();
            IMFacialManager.LJIIIZ((SessionInfo) aLambdaS573S0200000_48.l0, ((FacialShareCellLogic) aLambdaS573S0200000_48.l1).getCurrentMessage(), ((FacialShareCellLogic) aLambdaS573S0200000_48.l1).getConversation(), ((FacialShareCellLogic) aLambdaS573S0200000_48.l1).getContent());
            if (((SessionInfo) aLambdaS573S0200000_48.l0).getFromHalfScreen()) {
                Fragment fragment = ((FacialShareCellLogic) aLambdaS573S0200000_48.l1).getFragment();
                if ((fragment instanceof RipsHalfChatRoomFragment) && (ripsChatRoomFragment = (RipsChatRoomFragment) fragment) != null) {
                    ripsChatRoomFragment.w(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Resources.NotFoundException {
        XReadableMap xReadableMapOptMap;
        XReadableMap params = ((Js2NativeEvent) aLambdaS573S0200000_48.l0).getParams();
        if (params == null) {
            return null;
        }
        GroupSplitBillCellUI groupSplitBillCellUI = (GroupSplitBillCellUI) aLambdaS573S0200000_48.l1;
        if (Intrinsics.areEqual(XCollectionsKt.optString(params, "message_id", ""), groupSplitBillCellUI.getCurrentMessage().getUuid()) && (xReadableMapOptMap = XCollectionsKt.optMap(params, "local_ext_params", null)) != null) {
            XCollectionsKt.optInt(xReadableMapOptMap, "bill_status", 0);
            int iOptInt = XCollectionsKt.optInt(xReadableMapOptMap, "user_status", 0);
            Map<String, String> localExt = groupSplitBillCellUI.getCurrentMessage().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:user_status", String.valueOf(iOptInt));
            Map<String, String> localExt2 = groupSplitBillCellUI.getCurrentMessage().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            localExt2.put("a:unpay_user_count", String.valueOf(XCollectionsKt.optInt(xReadableMapOptMap, "left_users_count", -1)));
            C1736770vBg.LJJII(groupSplitBillCellUI.getCurrentMessage());
            GroupSplitBillCellUI.updateUI$default(groupSplitBillCellUI, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((FriendOnlineColdLaunchNotificationWidget) aLambdaS573S0200000_48.l1).entryConf);
        c1735060v8v.LJIILIIL(((IMUser) aLambdaS573S0200000_48.l0).getUid());
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((ScenarioSayHelloWidget) aLambdaS573S0200000_48.l1).entryConf);
        c1735060v8v.LJIILIIL(((IMUser) aLambdaS573S0200000_48.l0).getUid());
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "hello_interaction")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "hello_interaction")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        C2245551Co2 c2245551Co2 = (C2245551Co2) aLambdaS573S0200000_48.l1;
        ScenarioSayHelloContent scenarioSayHelloContent = (ScenarioSayHelloContent) aLambdaS573S0200000_48.l0;
        c2245551Co2.getClass();
        if (C1754140vdh.LIZJ(scenarioSayHelloContent.getFromSecUid())) {
            IMLog.i("ReverseSenderExpHelper.isLightInteractionReverse");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "light_interaction_reverse");
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "im_reduction");
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "teen_mode");
        }
        CheckResult checkResultLIZIZ = C2245821CoT.LIZIZ(ImPushInLiveExperiment.LIZ());
        if (!checkResultLIZIZ.getPass()) {
            IMLog.i("!checkShowNotification");
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZIZ.getReason());
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((HolidayWishPushWidget) aLambdaS573S0200000_48.l1).b);
        c1735060v8v.LJIILIIL(((IMUser) aLambdaS573S0200000_48.l0).getUid());
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", "message", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "holiday_interaction")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "holiday_interaction")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
        c1735060v8v.LJII(new C1382170lxk(true, 2));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        boolean z;
        C2246261CpB c2246261CpB = (C2246261CpB) aLambdaS573S0200000_48.l1;
        C1745560vPr c1745560vPr = (C1745560vPr) aLambdaS573S0200000_48.l0;
        c2246261CpB.getClass();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1745560vPr.LIZ);
        ImPushCheckStage imPushCheckStage = ImPushCheckStage.FINAL_BEFORE_SHOW;
        if (c1745560vPr.LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        List listLIZIZ = C2246811Cq4.LIZIZ(listListOf, new C2246391CpO(imPushCheckStage, null, z, 2));
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            CheckResult checkResultLIZ = C2246811Cq4.LIZ(c1745560vPr.LIZ, new C2246391CpO(imPushCheckStage, null, false, 6));
            if (checkResultLIZ.getPass()) {
                return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("规避，isEnableToDisplayImPush 规避检查 ");
            sb.append(checkResultLIZ.getReason());
            StringBuilderCache.release(sb);
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultLIZ.getReason());
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultAbandon, "");
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String localClassName;
        PromoteFollowInnerPushHandler promoteFollowInnerPushHandler = (PromoteFollowInnerPushHandler) aLambdaS573S0200000_48.l1;
        InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS573S0200000_48.l0;
        promoteFollowInnerPushHandler.getClass();
        Lazy lazy = SocialInteractionInnerPushManager.LIZ;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && (localClassName = topActivity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "friends.ui.RawAddFriendsActivity", false, 2, (Object) null)) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, "in_raw_add_friends_page");
        }
        CheckResult checkResultShouldShowInnerPush = promoteFollowInnerPushHandler.shouldShowInnerPush(innerPushMessage);
        if (checkResultShouldShowInnerPush.getPass()) {
            return new QueryResult(InnerPushDisplayQueryResult.QueryResultYes, "");
        }
        return new QueryResult(InnerPushDisplayQueryResult.QueryResultNext, checkResultShouldShowInnerPush.getReason());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ((C1DTI) aLambdaS573S0200000_48.l0).LLLLLLLZIL();
        RecyclerView mRvwMusicContainer = ((CollectMusicListView) aLambdaS573S0200000_48.l1).getMRvwMusicContainer();
        if (mRvwMusicContainer != null) {
            mRvwMusicContainer.setVisibility(4);
        }
        ViewGroup viewGroup = ((CollectMusicListView) aLambdaS573S0200000_48.l1).C;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        RecyclerView mRvwMusicContainer2 = ((CollectMusicListView) aLambdaS573S0200000_48.l1).getMRvwMusicContainer();
        if (mRvwMusicContainer2 != null) {
            mRvwMusicContainer2.setNestedScrollingEnabled(false);
        }
        CollectMusicListView collectMusicListView = (CollectMusicListView) aLambdaS573S0200000_48.l1;
        TextView textView = collectMusicListView.B;
        if (textView != null) {
            textView.setText(collectMusicListView.getContext().getResources().getString(R.string.__res_0x7f111593));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String value;
        QLiveData<String> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try start fadeOutIconAndText animator for presenter ");
        sb.append(((FeedMuteCoverBasePresenter) aLambdaS573S0200000_48.l1).hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM = ((FeedMuteCoverBasePresenter) aLambdaS573S0200000_48.l1).w;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.T4) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, "fade_out_icon_and_text")) {
            ((AnimatorSet) aLambdaS573S0200000_48.l0).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String value;
        QLiveData<String> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try start fadeOutIcon animator for presenter ");
        sb.append(((FeedMuteCoverBasePresenter) aLambdaS573S0200000_48.l1).hashCode());
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM = ((FeedMuteCoverBasePresenter) aLambdaS573S0200000_48.l1).w;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.T4) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, "fade_out_single_icon")) {
            ((AnimatorSet) aLambdaS573S0200000_48.l0).start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        String strLJJIJLIJ = ((PaymentAdUnlockAbility) aLambdaS573S0200000_48.l1).LJJIJLIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAD: login success, parentContentId=");
        C1695330u6q c1695330u6q = ((PaymentAdUnlockAbility) aLambdaS573S0200000_48.l1).LIZ;
        Integer num = null;
        if (c1695330u6q != null) {
            str = c1695330u6q.LJ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.i(strLJJIJLIJ, StringBuilderCache.release(sb));
        PaymentAdUnlockAbility paymentAdUnlockAbility = (PaymentAdUnlockAbility) aLambdaS573S0200000_48.l1;
        C1695330u6q c1695330u6q2 = paymentAdUnlockAbility.LIZ;
        if (c1695330u6q2 != null) {
            str2 = c1695330u6q2.LIZ;
            str3 = c1695330u6q2.LJ;
        } else {
            str2 = null;
            str3 = null;
        }
        Context context = paymentAdUnlockAbility.LIZIZ;
        if (context != null) {
            numValueOf = Integer.valueOf(context.hashCode());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        C1695330u6q c1695330u6q3 = ((PaymentAdUnlockAbility) aLambdaS573S0200000_48.l1).LIZ;
        if (c1695330u6q3 != null) {
            num = c1695330u6q3.LIZLLL;
        }
        ((Function1) aLambdaS573S0200000_48.l0).invoke(new C964790b6Y(str2, str3, strValueOf, num));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Integer awemePosition;
        RecyclerView.ViewHolder viewHolderRh1;
        AbstractC1040360d4R abstractC1040360d4R;
        C1DXR c1dxr;
        FireFoxAwemeClickComponent fireFoxAwemeClickComponent = (FireFoxAwemeClickComponent) aLambdaS573S0200000_48.l1;
        String aid = ((Aweme) aLambdaS573S0200000_48.l0).getAid();
        fireFoxAwemeClickComponent.getClass();
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) fireFoxAwemeClickComponent.LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL == null || (awemePosition = interfaceC2262541DaL.getAwemePosition(aid)) == null) {
            return null;
        }
        FireFoxAwemeClickComponent fireFoxAwemeClickComponent2 = (FireFoxAwemeClickComponent) aLambdaS573S0200000_48.l1;
        int iIntValue = awemePosition.intValue();
        fireFoxAwemeClickComponent2.getClass();
        InterfaceC2262541DaL interfaceC2262541DaL2 = (InterfaceC2262541DaL) fireFoxAwemeClickComponent2.LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL2 != null) {
            viewHolderRh1 = interfaceC2262541DaL2.Rh1(iIntValue);
        } else {
            viewHolderRh1 = null;
        }
        if (!(viewHolderRh1 instanceof ProfileAwemeHolder) || (abstractC1040360d4R = (AbstractC1040360d4R) viewHolderRh1) == null || (c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class)) == null) {
            return null;
        }
        return c1dxr.LJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        Integer awemePosition;
        RecyclerView.ViewHolder viewHolderRh1;
        AbstractC1040360d4R abstractC1040360d4R;
        C1DXR c1dxr;
        FireFoxAwemeClickComponent fireFoxAwemeClickComponent = (FireFoxAwemeClickComponent) aLambdaS573S0200000_48.l1;
        String aid = ((Aweme) aLambdaS573S0200000_48.l0).getAid();
        fireFoxAwemeClickComponent.getClass();
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) fireFoxAwemeClickComponent.LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL == null || (awemePosition = interfaceC2262541DaL.getAwemePosition(aid)) == null) {
            return null;
        }
        FireFoxAwemeClickComponent fireFoxAwemeClickComponent2 = (FireFoxAwemeClickComponent) aLambdaS573S0200000_48.l1;
        int iIntValue = awemePosition.intValue();
        fireFoxAwemeClickComponent2.getClass();
        InterfaceC2262541DaL interfaceC2262541DaL2 = (InterfaceC2262541DaL) fireFoxAwemeClickComponent2.LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL2 != null) {
            viewHolderRh1 = interfaceC2262541DaL2.Rh1(iIntValue);
        } else {
            viewHolderRh1 = null;
        }
        if (!(viewHolderRh1 instanceof ProfileAwemeHolder) || (abstractC1040360d4R = (AbstractC1040360d4R) viewHolderRh1) == null || (c1dxr = (C1DXR) abstractC1040360d4R.h2(C1DXR.class)) == null) {
            return null;
        }
        return c1dxr.LJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        PastMemoryInnerPushHandler.MemoryInfoModel memoryInfo;
        int iIntValue;
        long jLongValue;
        String openUrl;
        QueryResult pushDisplayQueryResult = ((PastMemoryInnerPushHandler) aLambdaS573S0200000_48.l1).getPushDisplayQueryResult((InnerPushMessage) aLambdaS573S0200000_48.l0);
        if (pushDisplayQueryResult.getResult() == InnerPushDisplayQueryResult.QueryResultYes && (memoryInfo = ((PastMemoryInnerPushHandler) aLambdaS573S0200000_48.l1).getMemoryInfo(((InnerPushMessage) aLambdaS573S0200000_48.l0).getOpenUrl())) != null) {
            InnerPushMessage innerPushMessage = (InnerPushMessage) aLambdaS573S0200000_48.l0;
            IMemoriesService iMemoriesServiceMemoriesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService();
            Integer type = memoryInfo.getType();
            if (type != null) {
                iIntValue = type.intValue();
            } else {
                iIntValue = 0;
            }
            Long version = memoryInfo.getVersion();
            if (version != null) {
                jLongValue = version.longValue();
            } else {
                jLongValue = 0;
            }
            IMemoriesService.DefaultImpls.pastMemoryShowRecord$default(iMemoriesServiceMemoriesService, iIntValue, 1, jLongValue, null, 8, null);
            Integer type2 = memoryInfo.getType();
            if (type2 != null && type2.intValue() == 7 && (openUrl = innerPushMessage.getOpenUrl()) != null) {
                iMemoriesServiceMemoriesService.dataService().preloadRemoteVideo(openUrl);
            }
        }
        return pushDisplayQueryResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        AiEmoji aiEmoji = (AiEmoji) aLambdaS573S0200000_48.l0;
        ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).p++;
        aiEmoji.LIZLLL = ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).p;
        ((AiEmoji) aLambdaS573S0200000_48.l0).LJI = true;
        ConcurrentHashMap<String, AiEmoji> concurrentHashMap = ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).l;
        AiEmoji aiEmoji2 = (AiEmoji) aLambdaS573S0200000_48.l0;
        String str = null;
        for (Map.Entry<String, AiEmoji> entry : concurrentHashMap.entrySet()) {
            String key = entry.getKey();
            AiEmoji value = entry.getValue();
            if (value.LJII && value.LIZLLL == aiEmoji2.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ch.kb holderAiEmojiId ");
                sb.append(key);
                sb.append(" position ");
                sb.append(aiEmoji2.LIZLLL);
                IMLog.i(StringBuilderCache.release(sb));
                str = key;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            TypeIntrinsics.asMutableMap(((AIEmojiViewModel) aLambdaS573S0200000_48.l1).l).remove(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ch.kb remove ");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        ((AIEmojiViewModel) aLambdaS573S0200000_48.l1).dl1().setValue(new C1DD0((AiEmoji) aLambdaS573S0200000_48.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String str;
        ((VideoRecordDatabaseHelper) aLambdaS573S0200000_48.l1).a.run();
        SQLiteDatabase writableDatabase = ((VideoRecordDatabaseHelper) aLambdaS573S0200000_48.l1).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("aid", ((C1D9S) aLambdaS573S0200000_48.l0).LIZ);
        String str2 = ((C1D9S) aLambdaS573S0200000_48.l0).LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        contentValues.put("enter_from", str2);
        contentValues.put("view_time_timestamp", Long.valueOf(((C1D9S) aLambdaS573S0200000_48.l0).LJIIIIZZ));
        contentValues.put("is_story", ((C1D9S) aLambdaS573S0200000_48.l0).LIZJ);
        boolean z = ((C1D9S) aLambdaS573S0200000_48.l0).LIZLLL;
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        contentValues.put("is_cf", str);
        if (!((C1D9S) aLambdaS573S0200000_48.l0).LJ) {
            str4 = "0";
        }
        contentValues.put("is_mask", str4);
        ((VideoRecordDatabaseHelper) aLambdaS573S0200000_48.l1).getClass();
        String strLJ = VideoRecordDatabaseHelper.LJ();
        String[] strArr = new String[2];
        C1D9S c1d9s = (C1D9S) aLambdaS573S0200000_48.l0;
        strArr[0] = c1d9s.LIZ;
        String str5 = c1d9s.LIZIZ;
        if (str5 != null) {
            str3 = str5;
        }
        strArr[1] = str3;
        if (writableDatabase.update(strLJ, contentValues, "aid = ? AND enter_from = ?", strArr) == 0) {
            writableDatabase.insert(strLJ, null, contentValues);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        ExtDataExtension.AnonymousClass1 anonymousClass1 = (ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1;
        anonymousClass1.getClass();
        anonymousClass1.LJ.LJI = false;
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme chain process on load success ");
        sb.append((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1);
        sb.append(", loadStep: ");
        sb.append(((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LIZLLL);
        List<Aweme> list = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        int i = C2264611Ddg.LIZ[((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LIZLLL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        InterfaceC2264641Ddj interfaceC2264641Ddj = ((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LJ.LJFF;
                        if (interfaceC2264641Ddj != null) {
                            C2132608Gz c2132608Gz = (C2132608Gz) aLambdaS573S0200000_48.l0;
                            if (c2132608Gz != null) {
                                list = c2132608Gz.LIZIZ;
                            }
                            interfaceC2264641Ddj.onRefreshResult(list, false);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    InterfaceC2264641Ddj interfaceC2264641Ddj2 = ((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LJ.LJFF;
                    if (interfaceC2264641Ddj2 != null) {
                        C2132608Gz c2132608Gz2 = (C2132608Gz) aLambdaS573S0200000_48.l0;
                        if (c2132608Gz2 != null) {
                            list = c2132608Gz2.LIZIZ;
                        }
                        interfaceC2264641Ddj2.onLoadMoreResult(list, false);
                    }
                }
            } else {
                InterfaceC2264641Ddj interfaceC2264641Ddj3 = ((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LJ.LJFF;
                if (interfaceC2264641Ddj3 != null) {
                    C2132608Gz c2132608Gz3 = (C2132608Gz) aLambdaS573S0200000_48.l0;
                    if (c2132608Gz3 != null) {
                        list = c2132608Gz3.LIZIZ;
                    }
                    interfaceC2264641Ddj3.onLoadLatestResult(list, false);
                }
            }
        } else {
            InterfaceC2264641Ddj interfaceC2264641Ddj4 = ((ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1).LJ.LJFF;
            if (interfaceC2264641Ddj4 != null) {
                C2132608Gz c2132608Gz4 = (C2132608Gz) aLambdaS573S0200000_48.l0;
                if (c2132608Gz4 != null) {
                    list = c2132608Gz4.LIZIZ;
                }
                interfaceC2264641Ddj4.onRefreshResult(list, false);
            }
        }
        ExtDataExtension.AnonymousClass1 anonymousClass12 = (ExtDataExtension.AnonymousClass1) aLambdaS573S0200000_48.l1;
        anonymousClass12.LJIJ(new C2264571Ddc(new Object(), anonymousClass12.LIZLLL));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS573S0200000_48 aLambdaS573S0200000_48) throws Throwable {
        String string;
        int i;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS573S0200000_48.l1;
        FragmentActivity fragmentActivityRequireActivity = iMGuessFacialFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityRequireActivity);
        builder.setUseDefaultView(false);
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((IMGuessFacialFragment) aLambdaS573S0200000_48.l1).requireContext(), R.color.__res_0x7f06012a));
        builder.LJJIIJZLJL = true;
        builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
        Context contextRequireContext = ((IMGuessFacialFragment) aLambdaS573S0200000_48.l1).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(contextRequireContext);
        IMGuessFacialFragment iMGuessFacialFragment2 = (IMGuessFacialFragment) aLambdaS573S0200000_48.l1;
        FacialGuessGameData facialGuessGameData = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData != null && facialGuessGameData.getEnableCloseMusic()) {
            boolean z = iMGuessFacialFragment2.GV().f;
            if (z) {
                string = iMGuessFacialFragment2.requireContext().getString(R.string.__res_0x7f113f0e);
            } else {
                string = iMGuessFacialFragment2.requireContext().getString(R.string.__res_0x7f113f0d);
            }
            Intrinsics.checkNotNull(string);
            if (z) {
                i = R.drawable.im_ic_facial_guess_open_music;
            } else {
                i = R.drawable.im_ic_facial_guess_close_music;
            }
            builder2.LIZIZ(string, Integer.valueOf(i), new ALambdaS70S0210000_48(iMGuessFacialFragment2, z, builder2, 0));
        }
        FacialGuessGameData facialGuessGameData2 = SpringFacialSettings.LIZ().getFacialGuessGameData();
        if (facialGuessGameData2 != null && facialGuessGameData2.getEnableRule()) {
            builder2.LIZIZ(iMGuessFacialFragment2.requireContext().getString(R.string.__res_0x7f113f11), Integer.valueOf(R.drawable.im_ic_facial_guess_rule), new ALambdaS932S0100000_48(iMGuessFacialFragment2, 42));
        }
        DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder2.LIZJ();
        duxPopoverEntranceMenuViewLIZJ.setElevation(100.0f);
        builder.setView(duxPopoverEntranceMenuViewLIZJ);
        builder.LIZ(80);
        iMGuessFacialFragment.K = builder.build();
        PopoverHelper popoverHelper = PopoverHelper.LIZ;
        DuxPopover duxPopover = ((IMGuessFacialFragment) aLambdaS573S0200000_48.l1).K;
        Intrinsics.checkNotNull(duxPopover);
        popoverHelper.showPopoverSmartly(duxPopover, (View) aLambdaS573S0200000_48.l0, 80, true, 0.0f, 0, -((int) UExKt.dp(9)), false);
        ((IMGuessFacialFragment) aLambdaS573S0200000_48.l1).PV("more");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String name;
        String uid;
        IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
        C14K2 c14k2 = new C14K2();
        C1492110op4 c1492110op4 = (C1492110op4) aLambdaS573S0200000_48.l1;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1492110op4.LIZIZ);
        if (conversationLJII == null) {
            IMLog.LIZJ("conversation is null, enter live room failed");
        } else {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(conversationLJII.getCoreInfo().getOwner());
            String secOwner = conversationLJII.getCoreInfo().getSecOwner();
            secOwner.toString();
            c0ff8.LIZ.LIZIZ = secOwner;
            c0ff8.LIZ.LJ = "enterLiveRoom";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            String str = "";
            if (conversationLJII.isSingleChat()) {
                c14k2.LJJIIZ = "personal";
                if (iMUserLJJIFFI == null || (uid = iMUserLJJIFFI.getUid()) == null) {
                    uid = "";
                }
                c14k2.LJIILL = uid;
                if (iMUserLJJIFFI != null) {
                    iMUserLJJIFFI.getSecUid();
                    String displayName = iMUserLJJIFFI.getDisplayName();
                    if (displayName != null) {
                        str = displayName;
                    }
                }
                c14k2.LJIILLIIL = str;
                if (iMUserLJJIFFI != null) {
                    iMUserLJJIFFI.getFollowStatus();
                }
            } else if (conversationLJII.isGroupChat()) {
                c14k2.LJJIIZ = "group";
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo != null && (name = coreInfo.getName()) != null) {
                    str = name;
                }
                c14k2.LJIILLIIL = str;
                c14k2.LJIJ = Long.valueOf(conversationLJII.getConversationShortId());
                conversationLJII.getConversationId();
            }
            c14k2.LIZJ = c1492110op4.LIZ;
            c14k2.LIZLLL = Integer.valueOf(c1492110op4.LIZJ.intValue());
            c14k2.LIZ = true;
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getConversationService().LJ();
            c14k2.LJJIIJZLJL = false;
            C19273510Lq c19273510Lq = new C19273510Lq();
            c19273510Lq.LJ = "chat_live_message_card";
            c19273510Lq.LIZ = "message";
            c19273510Lq.LIZIZ = "live_sharecard";
            c19273510Lq.LJII = "live_cover";
            c19273510Lq.LJIIIZ = "invite_panel";
            c14k2.LIZIZ = c19273510Lq;
            iManageRoomServiceLJIIJJI.LIZJ((Context) aLambdaS573S0200000_48.l0, c14k2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        SessionInfo sessionInfo;
        String conversationId;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        FacialGuessContent facialGuessContent;
        String conversationId2;
        String backgroundUrl;
        Drawable drawable;
        FacialGuessCardData game;
        String refCardTitle;
        FacialGuessCardData game2;
        IMFacialRequestViewModel iMFacialRequestViewModel;
        SessionInfo sessionInfo2;
        InterfaceC576170Mc0 interfaceC576170Mc0 = ((FacialGuessCell) aLambdaS573S0200000_48.l1).e;
        if (interfaceC576170Mc0 != null) {
            sessionInfo = interfaceC576170Mc0.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        StateHelper stateHelper = StateHelper.LIZ;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
            boolValueOf = Boolean.valueOf(sessionInfo.getFromHalfScreen());
            boolValueOf2 = Boolean.valueOf(sessionInfo.getChatWallpaperSet());
        } else {
            conversationId = null;
            boolValueOf = null;
            boolValueOf2 = null;
        }
        stateHelper.getClass();
        boolean zLJIIJJI = StateHelper.LJIIJJI(boolValueOf, boolValueOf2, conversationId);
        BaseContent refMsgContent = ((RefMsgHint) aLambdaS573S0200000_48.l0).getRefMsgContent();
        if ((refMsgContent instanceof FacialGuessContent) && (facialGuessContent = (FacialGuessContent) refMsgContent) != null) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            InterfaceC576170Mc0 interfaceC576170Mc02 = ((FacialGuessCell) aLambdaS573S0200000_48.l1).e;
            if (interfaceC576170Mc02 != null && (sessionInfo2 = interfaceC576170Mc02.getSessionInfo()) != null) {
                conversationId2 = sessionInfo2.getConversationId();
            } else {
                conversationId2 = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
            String str = "";
            switch (facialGuessContent.getType()) {
                case 16600:
                    ((FacialGuessCell) aLambdaS573S0200000_48.l1).LJIL(facialGuessContent, zLJIIJJI);
                    break;
                case 16601:
                    ((FacialGuessCell) aLambdaS573S0200000_48.l1).LJIL(facialGuessContent, zLJIIJJI);
                    FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
                    if (facialGuessCardData != null && (game2 = facialGuessCardData.getGame()) != null && game2.getEnableRequest() && (iMFacialRequestViewModel = (IMFacialRequestViewModel) ((FacialGuessCell) aLambdaS573S0200000_48.l1).q.getValue()) != null) {
                        String secExerciseId = facialGuessContent.getSecExerciseId();
                        if (secExerciseId != null) {
                            str = secExerciseId;
                        }
                        iMFacialRequestViewModel.bl1(str, new ALambdaS122S0400000_48((FacialGuessCell) aLambdaS573S0200000_48.l1, facialGuessContent, conversationLJII, (RefMsgHint) aLambdaS573S0200000_48.l0, 6));
                        break;
                    }
                    break;
                case 16602:
                    IMFacialRequestViewModel iMFacialRequestViewModel2 = (IMFacialRequestViewModel) ((FacialGuessCell) aLambdaS573S0200000_48.l1).q.getValue();
                    if (iMFacialRequestViewModel2 == null) {
                        ((FacialGuessCell) aLambdaS573S0200000_48.l1).LJIL(facialGuessContent, zLJIIJJI);
                        break;
                    } else {
                        FacialGuessCell facialGuessCell = (FacialGuessCell) aLambdaS573S0200000_48.l1;
                        facialGuessCell.getClass();
                        if (zLJIIJJI) {
                            backgroundUrl = facialGuessContent.getBackgroundDarkUrl();
                        } else {
                            backgroundUrl = facialGuessContent.getBackgroundUrl();
                        }
                        if (backgroundUrl != null && backgroundUrl.length() > 0) {
                            C555440Ljf c555440Ljf = new C555440Ljf(facialGuessCell.k);
                            c555440Ljf.LIZ("cause_FacialGuessCell_bind_imageView");
                            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                            frescoLoadParams.LIZLLL = backgroundUrl;
                            ImFrescoHelper.loadFresco(frescoLoadParams);
                        } else {
                            if (zLJIIJJI) {
                                drawable = ContextCompat.getDrawable(facialGuessCell.f, R.drawable.im_ic_face_guess_pure_card_bg_dark_3);
                            } else {
                                drawable = ContextCompat.getDrawable(facialGuessCell.f, R.drawable.im_ic_face_guess_pure_card_bg_light_3);
                            }
                            RemoteImageView remoteImageView = facialGuessCell.k;
                            if (remoteImageView != null) {
                                remoteImageView.setImageDrawable(drawable);
                            }
                        }
                        DuxTextView duxTextView = facialGuessCell.n;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        FrameLayout frameLayout = facialGuessCell.f10498m;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(0);
                        }
                        if (zLJIIJJI) {
                            DuxTextView duxTextView2 = facialGuessCell.n;
                            if (duxTextView2 != null) {
                                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(facialGuessCell.f, R.color.__res_0x7f0601af));
                            }
                        } else {
                            DuxTextView duxTextView3 = facialGuessCell.n;
                            if (duxTextView3 != null) {
                                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(facialGuessCell.f, R.color.__res_0x7f0601ac));
                            }
                        }
                        DuxTextView duxTextView4 = facialGuessCell.n;
                        if (duxTextView4 != null) {
                            FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                            if (facialGuessCardData2 == null || (refCardTitle = facialGuessCardData2.getRefCardTitle()) == null) {
                                refCardTitle = "一眼认出我";
                            }
                            duxTextView4.setText(refCardTitle);
                        }
                        RemoteImageView remoteImageView2 = facialGuessCell.l;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setImageDrawable(null);
                        }
                        FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                        if (facialGuessCardData3 != null && (game = facialGuessCardData3.getGame()) != null && game.getEnableRequest()) {
                            String secExerciseAnswerId = facialGuessContent.getSecExerciseAnswerId();
                            if (secExerciseAnswerId == null) {
                                secExerciseAnswerId = "";
                            }
                            iMFacialRequestViewModel2.al1(secExerciseAnswerId, new ALambdaS44S0500000_48((FacialGuessCell) aLambdaS573S0200000_48.l1, facialGuessContent, conversationLJII, (RefMsgHint) aLambdaS573S0200000_48.l0, iMFacialRequestViewModel2, 1));
                            break;
                        }
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        boolean z;
        Long lValueOf;
        ConversationCoreInfo coreInfo;
        String name;
        String str;
        Object obj;
        Object obj2;
        String uid;
        String displayName;
        C1719980ukb.LIZIZ(11, ((IMFeedLiveChannel) aLambdaS573S0200000_48.l1).LIZ.LIZ.getConversationId());
        IManageRoomService iManageRoomServiceLJIIJJI = FeedLiveShareServiceImpl.LJIIL().LJIIJJI();
        SessionInfo sessionInfo = ((IMFeedLiveChannel) aLambdaS573S0200000_48.l1).LIZ.LIZ;
        if (sessionInfo.isGroupChat() && XrtcProxyServiceImpl.LJJIJ().LJIILJJIL("chat") && sessionInfo.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) {
            z = true;
        } else {
            z = false;
        }
        C14K2 c14k2 = new C14K2();
        String str2 = "";
        if (sessionInfo instanceof SingleSessionInfo) {
            c14k2.LJJIIZ = "personal";
            SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
            IMUser fromUser = singleSessionInfo.getFromUser();
            if (fromUser == null || (uid = fromUser.getUid()) == null) {
                uid = "";
            }
            c14k2.LJIILL = uid;
            IMUser fromUser2 = singleSessionInfo.getFromUser();
            if (fromUser2 != null) {
                fromUser2.getSecUid();
            }
            IMUser fromUser3 = singleSessionInfo.getFromUser();
            if (fromUser3 != null && (displayName = fromUser3.getDisplayName()) != null) {
                str2 = displayName;
            }
            c14k2.LJIILLIIL = str2;
            IMUser fromUser4 = singleSessionInfo.getFromUser();
            if (fromUser4 != null) {
                fromUser4.getFollowStatus();
            }
        } else if (sessionInfo instanceof GroupSessionInfo) {
            c14k2.LJJIIZ = "group";
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                str2 = name;
            }
            c14k2.LJIILLIIL = str2;
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
            if (conversationLJII2 != null) {
                lValueOf = Long.valueOf(conversationLJII2.getConversationShortId());
            } else {
                lValueOf = null;
            }
            c14k2.LJIJ = lValueOf;
            sessionInfo.getConversationId();
        }
        c14k2.LIZ = true;
        c14k2.LJJIIJZLJL = false;
        C19273510Lq c19273510Lq = new C19273510Lq();
        if (z) {
            str = "group_chat_input_panel";
        } else {
            str = "single_chat_input_panel";
        }
        c19273510Lq.LJ = str;
        c19273510Lq.LIZ = "chat";
        c19273510Lq.LJI = "chat";
        c19273510Lq.LJII = "live_cover";
        c14k2.LIZIZ = c19273510Lq;
        if (z) {
            Context context = (Context) aLambdaS573S0200000_48.l0;
            if ((context instanceof FragmentActivity) && context != null) {
                RipsScene ripsScene = RipsScene.ChatRoom;
                obj = (InputApi) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
                if (obj == null || !(obj instanceof InterfaceC1722550uok)) {
                    if (context != null) {
                        obj2 = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                    } else {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof InterfaceC1722550uok)) {
                        obj2 = null;
                    }
                    obj = (InterfaceC1722550uok) obj2;
                }
            } else {
                obj = null;
            }
            InterfaceC1722550uok interfaceC1722550uok = (InterfaceC1722550uok) obj;
            if (interfaceC1722550uok != null) {
                interfaceC1722550uok.clickFeedShareCall(((IMFeedLiveChannel) aLambdaS573S0200000_48.l1).LJIIJ, null);
            }
        } else {
            iManageRoomServiceLJIIJJI.LIZJ((Context) aLambdaS573S0200000_48.l0, c14k2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        IMContact iMContact;
        int iOptInt;
        IMContact iMContact2;
        IMContact iMContact3;
        InnerPushMessage innerPushMessage;
        String extraStr;
        JSONObject jSONObject;
        ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS573S0200000_48.l1).getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        btmSDK.externalEvoke(startNodeInfo);
        String secUid = null;
        if (FriendOnlineAndLaunchLandingSetting.LIZ()) {
            ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS573S0200000_48.l1).a;
            if (coldLaunchFriendsOnlinePushContent != null && (innerPushMessage = coldLaunchFriendsOnlinePushContent.getInnerPushMessage()) != null && (extraStr = innerPushMessage.getExtraStr()) != null) {
                try {
                    jSONObject = new JSONObject(extraStr);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.nb.FriendOnlineColdLaunchNotificationWidgetNB$onClick$3", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                iOptInt = jSONObject.optInt("click_other_field_type");
            } else {
                iOptInt = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS573S0200000_48.l1).d;
            if (str != null) {
                C20553215Nv.LIZIZ.LJJIJL(str, new ALambdaS892S0100000_8(linkedHashMap, (Map<String, InterfaceC375520Eh9>) 278));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use new strategy, clickOtherFiledType = ");
            sb.append(iOptInt);
            IMLog.LIZIZ("FriendOnlineColdLaunchNotificationWidgetNB", StringBuilderCache.release(sb));
            if (iOptInt != 0 && iOptInt != 1) {
                if (iOptInt != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("clickOtherFiledType error, clickOtherFiledType = ");
                    sb2.append(iOptInt);
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                } else {
                    Context context = ((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS573S0200000_48.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    List list = (List) aLambdaS573S0200000_48.l0;
                    if (list != null && (iMContact3 = (IMContact) list.get(0)) != null) {
                        secUid = iMContact3.getSecUid();
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C0FF8 c0ff8 = new C0FF8();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = "";
                    userRequestParam.LIZIZ = secUid;
                    FriendActivePushHandler.Companion.getClass();
                    c0ff8.LIZJ(FriendActivePushHandler.tag);
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS0S3310000_8(context, secUid, "push_quickchat", "click_inner_push_online_friend", linkedHashMap2, true, linkedHashMap, 1));
                }
            } else {
                IMLog.i("FriendOnlineColdLaunchNotificationWidgetNB", "friend online, enter personal page");
                C1748700vUv c1748700vUv = C1748700vUv.LIZ;
                List list2 = (List) aLambdaS573S0200000_48.l0;
                if (list2 != null && (iMContact2 = (IMContact) list2.get(0)) != null) {
                    secUid = iMContact2.getSecUid();
                }
                c1748700vUv.LIZLLL("", secUid, "inner_push", null, null, "chat");
            }
        } else {
            C1748700vUv c1748700vUv2 = C1748700vUv.LIZ;
            List list3 = (List) aLambdaS573S0200000_48.l0;
            if (list3 != null && (iMContact = (IMContact) list3.get(0)) != null) {
                secUid = iMContact.getSecUid();
            }
            c1748700vUv2.LIZLLL("", secUid, "inner_push", null, null, "chat");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        String shootWay;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        BaseShortVideoContext baseShortVideoContext;
        QuickStoryModel quickStoryModel;
        Boolean boolIs24Story;
        String activityExtraJson;
        BaseShortVideoContext baseShortVideoContext2;
        EditReportModel editReportModel;
        String shootEnterFrom;
        MAPublishComponent mAPublishComponent = (MAPublishComponent) aLambdaS573S0200000_48.l1;
        C20848616bR c20848616bR = (C20848616bR) aLambdaS573S0200000_48.l0;
        String str = c20848616bR.LIZ;
        Object obj = c20848616bR.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
        mAPublishComponent.getClass();
        boolean z = obj instanceof BaseShortVideoContext;
        if (z) {
            shootWay = ((BaseShortVideoContext) obj).getEditReportModel().getShootWay();
        } else {
            shootWay = "";
        }
        PublishCallback publishCallback = null;
        if (z && (baseShortVideoContext2 = (BaseShortVideoContext) obj) != null && (editReportModel = baseShortVideoContext2.getEditReportModel()) != null && (shootEnterFrom = editReportModel.getShootEnterFrom()) != null) {
            boolValueOf = Boolean.valueOf(shootEnterFrom.equals("groot_page"));
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            if (shootWay != null) {
                boolValueOf2 = Boolean.valueOf(shootWay.equals("close_friends_moment"));
            } else {
                boolValueOf2 = null;
            }
            if (!Intrinsics.areEqual(boolValueOf2, bool)) {
                IExternalService.Companion companion = IExternalService.Companion;
                boolean z2 = true;
                IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(companion, null, 1, null);
                IAVPublishService iAVPublishServicePublishService = orDefault$default.publishService();
                if (!iAVPublishServicePublishService.isPublishPreview(str)) {
                    EventBusWrapper.postSticky(new C1004320c8J(-1, null));
                    EventBusWrapper.post(new C0TS6());
                    if (z) {
                        EditReportModel editReportModel2 = ((BaseShortVideoContext) obj).getEditReportModel();
                        if (editReportModel2 != null) {
                            activityExtraJson = editReportModel2.getActivityExtraJson();
                        } else {
                            activityExtraJson = null;
                        }
                        TextUtils.isEmpty(activityExtraJson);
                    }
                    boolean zLIZIZ = Publish.LIZIZ(obj);
                    if (z && (baseShortVideoContext = (BaseShortVideoContext) obj) != null && (quickStoryModel = baseShortVideoContext.getQuickStoryModel()) != null && (boolIs24Story = quickStoryModel.is24Story()) != null) {
                        boolIs24Story.booleanValue();
                    }
                    boolean zIsPublishInCommentPanel = false;
                    if (!IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isHasLandedToFamiliarAfterPublish() || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isMateEnable() || !IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().isObdRunningInFamiliarTab() || IExternalService.Companion.getOrDefault$default(companion, null, 1, null).modelService().videoPublishEditModelService().isQuickShareToStory(obj)) {
                        z2 = false;
                    }
                    boolean zIsLandingSunroof = FeedModuleServiceImpl.LIZ().isLandingSunroof(zLIZIZ, shootWay);
                    ICommentService iCommentService = (ICommentService) ServiceManagerExt.getOrNull(ICommentService.class);
                    if (iCommentService != null) {
                        zIsPublishInCommentPanel = iCommentService.isPublishInCommentPanel(obj);
                    }
                    if (mAPublishComponent.a == null) {
                        IPublishDialogFragment iPublishDialogFragmentCreatePublishDialogFragment = orDefault$default.legacyService().legacyPublishService().createPublishDialogFragment(Integer.valueOf(iAVPublishServicePublishService.getNoClickPublishProgress(str)));
                        mAPublishComponent.a = iPublishDialogFragmentCreatePublishDialogFragment;
                        if (iPublishDialogFragmentCreatePublishDialogFragment != null) {
                            iPublishDialogFragmentCreatePublishDialogFragment.attachPublishComponent(mAPublishComponent);
                        }
                        if (!zIsLandingSunroof && !zIsPublishInCommentPanel && !mAPublishComponent.LLIIII(obj, str, shootWay) && !z2) {
                            IPublishDialogFragment iPublishDialogFragment = mAPublishComponent.a;
                            if (iPublishDialogFragment != null) {
                                FragmentManager supportFragmentManager = mAPublishComponent.getActivity().getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                iPublishDialogFragment.show(supportFragmentManager, "publish");
                            }
                        } else {
                            IPublishDialogFragment iPublishDialogFragment2 = mAPublishComponent.a;
                            if (iPublishDialogFragment2 != null) {
                                FragmentManager supportFragmentManager2 = mAPublishComponent.getActivity().getSupportFragmentManager();
                                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                                iPublishDialogFragment2.addAndHide(supportFragmentManager2, "publish");
                            }
                        }
                    } else if (!zIsLandingSunroof && !zIsPublishInCommentPanel && !mAPublishComponent.LLIIII(obj, str, shootWay) && !z2) {
                        IPublishDialogFragment iPublishDialogFragment3 = mAPublishComponent.a;
                        if (iPublishDialogFragment3 != null) {
                            iPublishDialogFragment3.show();
                        }
                    } else {
                        IPublishDialogFragment iPublishDialogFragment4 = mAPublishComponent.a;
                        if (iPublishDialogFragment4 != null) {
                            iPublishDialogFragment4.hide();
                        }
                    }
                    IPublishDialogFragment iPublishDialogFragment5 = mAPublishComponent.a;
                    if (iPublishDialogFragment5 != null) {
                        iPublishDialogFragment5.addPublishId(str);
                    }
                    IPublishDialogFragment iPublishDialogFragment6 = mAPublishComponent.a;
                    if (iPublishDialogFragment6 != null) {
                        publishCallback = iPublishDialogFragment6.getPublishCallback();
                    }
                    iAVPublishServicePublishService.addPublishCallback(publishCallback, str);
                    C1D09.LIZIZ.LIZ().LIZJ(str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS573S0200000_48 aLambdaS573S0200000_48) {
        final AntiAddictionBannerInfo bannerInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        boolean z;
        TextView textView;
        View view_$_findCachedViewById;
        super/*X.1CnW*/.showBannerContent((BannerInfo) aLambdaS573S0200000_48.l0);
        AntiAddictionPushBanner antiAddictionPushBanner = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
        if (antiAddictionPushBanner.pushState == PushState.HOME && (bannerInfo = antiAddictionPushBanner.getBannerInfo()) != null) {
            final C2246471CpW c2246471CpW = bannerInfo.getPush().LIZ;
            final AbstractC2166008Tv abstractC2166008Tv = bannerInfo.getPush().LIZIZ;
            AntiAddictionPushBanner antiAddictionPushBanner2 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
            Context context = antiAddictionPushBanner2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (antiAddictionPushBanner2.generateBackground(context, c2246471CpW) != null && (view_$_findCachedViewById = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.blj)) != null) {
                AntiAddictionPushBanner antiAddictionPushBanner3 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
                Context context2 = antiAddictionPushBanner3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                view_$_findCachedViewById.setBackground(antiAddictionPushBanner3.generateBackground(context2, c2246471CpW));
            }
            AntiAddictionPushBanner antiAddictionPushBanner4 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
            Context context3 = antiAddictionPushBanner4.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            boolean zIsSmallScreen = antiAddictionPushBanner4.isSmallScreen(context3);
            String strLJII = c2246471CpW.LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2246471CpW.LJII());
            sb.append(File.separator);
            String relativePath = StringBuilderCache.release(sb);
            C1540640q5L geckoResLoader = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader();
            Intrinsics.checkNotNullParameter(geckoResLoader, "<this>");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            try {
                geckoResLoader.LIZIZ(relativePath);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant5", "gbunpatsaf1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            int i = 8;
            if (zIsSmallScreen) {
                View view_$_findCachedViewById2 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(8);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                if (strLJII != null && C2246481CpX.LIZ(((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader(), relativePath)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLJII);
                    String str = File.separator;
                    sb2.append(str);
                    sb2.append(c2246471CpW.LJIIIZ());
                    final String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(str);
                    sb3.append("lottie.json");
                    final String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLJII);
                    sb4.append(str);
                    sb4.append(c2246471CpW.LJIIIIZZ());
                    String strRelease3 = StringBuilderCache.release(sb4);
                    View view_$_findCachedViewById3 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                    if (view_$_findCachedViewById3 != null) {
                        view_$_findCachedViewById3.setVisibility(0);
                    }
                    if (C2246481CpX.LIZ(((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader(), strRelease2)) {
                        ImageView imageView = (ImageView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.k0v);
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        ImageView imageView2 = (ImageView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.laf);
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        try {
                            LottieTask<LottieComposition> lottieTaskFromJsonReader = LottieCompositionFactory.fromJsonReader(new JsonReader(new InputStreamReader(((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader().LIZ.LJ(strRelease2))), strRelease2);
                            final AntiAddictionPushBanner antiAddictionPushBanner5 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
                            lottieTaskFromJsonReader.addListener(new LottieListener() { // from class: X.0zXa
                                @Override // com.airbnb.lottie.LottieListener
                                public final void onResult(Object obj) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                    LottieComposition lottieComposition = (LottieComposition) obj;
                                    View view_$_findCachedViewById4 = antiAddictionPushBanner5._$_findCachedViewById(R.id.kza);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                                    if (view_$_findCachedViewById4 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById4, R.id.k0v);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                                    }
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                    if (lottieAnimationView != null) {
                                        lottieAnimationView.setComposition(lottieComposition);
                                    }
                                    View view_$_findCachedViewById5 = antiAddictionPushBanner5._$_findCachedViewById(R.id.kza);
                                    if (view_$_findCachedViewById5 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById5, R.id.k0v);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                                    }
                                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                    if (lottieAnimationView2 != null) {
                                        String strLIZIZ = antiAddictionPushBanner5.getGeckoResLoader().LIZIZ(strRelease);
                                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getBundlePath(...)");
                                        lottieAnimationView2.setImageAssetDelegate(new ImageAssetDelegate(strLIZIZ) { // from class: X.0zXV
                                            public final String a;

                                            {
                                                Intrinsics.checkNotNullParameter(strLIZIZ, "lottieJsonDir");
                                                this.a = strLIZIZ;
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
                                            @Override // com.airbnb.lottie.ImageAssetDelegate
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r9) {
                                                /*
                                                    r8 = this;
                                                    r3 = 0
                                                    if (r9 != 0) goto L4
                                                    return r3
                                                L4:
                                                    android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
                                                    r4.<init>()
                                                    r6 = 1
                                                    r4.inScaled = r6
                                                    r0 = 160(0xa0, float:2.24E-43)
                                                    r4.inDensity = r0
                                                    X.1HgY r0 = X.C2368421Hgj.LIZJ
                                                    boolean r0 = r0.LIZ
                                                    if (r0 == 0) goto L1d
                                                    boolean r0 = r9.canDownSampleBitmap
                                                    if (r0 == 0) goto L1d
                                                    r0 = 2
                                                    r4.inSampleSize = r0
                                                L1d:
                                                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L45
                                                    java.lang.String r0 = r8.a     // Catch: java.lang.Exception -> L45
                                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                                    java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L45
                                                    r2.append(r1)     // Catch: java.lang.Exception -> L45
                                                    java.lang.String r0 = r9.getDirName()     // Catch: java.lang.Exception -> L45
                                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                                    r2.append(r1)     // Catch: java.lang.Exception -> L45
                                                    java.lang.String r0 = r9.getFileName()     // Catch: java.lang.Exception -> L45
                                                    r2.append(r0)     // Catch: java.lang.Exception -> L45
                                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L45
                                                    android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r4)     // Catch: java.lang.Exception -> L45
                                                    goto L57
                                                L45:
                                                    r5 = move-exception
                                                    java.lang.String r4 = "c.s.a.u.aw.i.sd.no.leg.op.ant.SimpleDelegate"
                                                    java.lang.String r2 = "fetbit"
                                                    java.lang.String r1 = "java/lang/Exception"
                                                    java.lang.String r0 = "1"
                                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
                                                    r1 = 14
                                                    r0 = 0
                                                    X.C559630LqQ.LJI(r5, r0, r0, r1)
                                                L57:
                                                    X.1HgY r1 = X.C2368421Hgj.LIZJ
                                                    boolean r0 = r1.LIZ
                                                    if (r0 == 0) goto Ld8
                                                    int r4 = r9.getWidth()
                                                    int r5 = r9.getHeight()
                                                    if (r3 == 0) goto Ld8
                                                    if (r4 <= 0) goto Ld8
                                                    if (r5 <= 0) goto Ld8
                                                    boolean r0 = r1.LJFF
                                                    java.lang.String r7 = "createScaledBitmap(...)"
                                                    if (r0 == 0) goto Lc0
                                                    boolean r0 = X.C2367691HfY.LIZIZ()
                                                    if (r0 == 0) goto Lbd
                                                    int r2 = r9.getWidth()
                                                    int r1 = r9.getHeight()
                                                    r0 = 32
                                                    if (r2 < r0) goto Lbd
                                                    if (r1 < r0) goto Lbd
                                                    int r2 = r4 / 2
                                                    int r1 = r5 / 2
                                                L89:
                                                    int r0 = r3.getWidth()
                                                    if (r0 > r2) goto Lb2
                                                    int r0 = r3.getHeight()
                                                    if (r0 > r1) goto Lb2
                                                    r1 = r3
                                                L96:
                                                    int r0 = r1.getWidth()
                                                    if (r0 < r4) goto La2
                                                    int r0 = r1.getHeight()
                                                    if (r0 >= r5) goto La4
                                                La2:
                                                    r9.bitmapHasBeenOptMemory = r6
                                                La4:
                                                    boolean r0 = X.C2368421Hgj.LIZ
                                                    if (r0 == 0) goto Lb1
                                                    int r0 = r3.getWidth()
                                                    if (r0 != r4) goto Lb1
                                                    r3.getHeight()
                                                Lb1:
                                                    return r1
                                                Lb2:
                                                    android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r2, r1, r6)
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                                                    r3.recycle()
                                                    goto L96
                                                Lbd:
                                                    r2 = r4
                                                    r1 = r5
                                                    goto L89
                                                Lc0:
                                                    int r0 = r3.getWidth()
                                                    if (r0 != r4) goto Lcd
                                                    int r0 = r3.getHeight()
                                                    if (r0 != r5) goto Lcd
                                                    return r3
                                                Lcd:
                                                    android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r4, r5, r6)
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
                                                    r3.recycle()
                                                    return r0
                                                Ld8:
                                                    return r3
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C1904060zXV.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
                                            }
                                        });
                                    }
                                    View view_$_findCachedViewById6 = antiAddictionPushBanner5._$_findCachedViewById(R.id.kza);
                                    if (view_$_findCachedViewById6 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById6, R.id.k0v);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
                                    }
                                    LottieAnimationView lottieAnimationView3 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                    if (lottieAnimationView3 != null) {
                                        lottieAnimationView3.setRepeatCount(0);
                                    }
                                    View view_$_findCachedViewById7 = antiAddictionPushBanner5._$_findCachedViewById(R.id.kza);
                                    if (view_$_findCachedViewById7 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById7, R.id.k0v);
                                    }
                                    LottieAnimationView lottieAnimationView4 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                    if (lottieAnimationView4 != null) {
                                        lottieAnimationView4.playAnimation();
                                    }
                                }
                            });
                            final AntiAddictionPushBanner antiAddictionPushBanner6 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
                            lottieTaskFromJsonReader.addFailureListener(new LottieListener() { // from class: X.0zXf
                                @Override // com.airbnb.lottie.LottieListener
                                public final void onResult(Object obj) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("parse composition failed, ");
                                    sb5.append(strRelease2);
                                    sb5.append(' ');
                                    CrashlyticsWrapper.log(StringBuilderCache.release(sb5));
                                    antiAddictionPushBanner6.setDefaultUi();
                                }
                            });
                        } catch (FileNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.AntiAddictionPushBanner$showBannerContent$1", "inv1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, false, 14);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("cannot found composition file, ");
                            sb5.append(strRelease2);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb5));
                            ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).setDefaultUi();
                        }
                    } else if (C2246481CpX.LIZ(((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader(), strRelease3)) {
                        ImageView imageView3 = (ImageView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.k0v);
                        if (imageView3 != null) {
                            imageView3.setVisibility(8);
                        }
                        ImageView imageView4 = (ImageView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.laf);
                        if (imageView4 != null) {
                            imageView4.setVisibility(0);
                        }
                        Uri uriFromFile = Uri.fromFile(new File(((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).getGeckoResLoader().LIZIZ(strRelease3)));
                        View view_$_findCachedViewById4 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                        if (view_$_findCachedViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById4, R.id.laf);
                        }
                        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setImageURI(uriFromFile);
                        }
                    } else {
                        ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1).setDefaultUi();
                    }
                } else {
                    View view_$_findCachedViewById5 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                    if (view_$_findCachedViewById5 != null) {
                        view_$_findCachedViewById5.setVisibility(0);
                    }
                    View view_$_findCachedViewById6 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                    if (view_$_findCachedViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById6, R.id.k0v);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    ImageView imageView5 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (imageView5 != null) {
                        imageView5.setVisibility(8);
                    }
                    View view_$_findCachedViewById7 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                    if (view_$_findCachedViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById7, R.id.laf);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    ImageView imageView6 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                    View view_$_findCachedViewById8 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.kza);
                    if (view_$_findCachedViewById8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById8, R.id.laf);
                    }
                    SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    if (simpleDraweeView2 != null) {
                        simpleDraweeView2.setActualImageResource(R.drawable.im_anti_addiction_icon_default);
                    }
                }
            }
            String strLJI = c2246471CpW.LJI();
            if (strLJI != null && (!StringsKt__StringsKt.isBlank(strLJI))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextView textView2 = (TextView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.content);
                if (textView2 != null) {
                    textView2.setText(strLJI);
                }
            } else {
                TextView textView3 = (TextView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.content);
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f11061b);
                }
            }
            View view_$_findCachedViewById9 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById9 != null) {
                if (bannerInfo.getEnableManageTime()) {
                    i = 0;
                }
                view_$_findCachedViewById9.setVisibility(i);
            }
            if (bannerInfo.getEnableManageTime()) {
                if (c2246471CpW.LIZIZ() != null && (!StringsKt__StringsKt.isBlank(r0)) && (textView = (TextView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.action)) != null) {
                    textView.setText(c2246471CpW.LIZIZ());
                }
                String strLIZJ = c2246471CpW.LIZJ();
                if (strLIZJ != null && (!StringsKt__StringsKt.isBlank(strLIZJ))) {
                    int iLIZIZ = C2246481CpX.LIZIZ(-119723, strLIZJ);
                    TextView textView4 = (TextView) ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.action);
                    if (textView4 != null) {
                        textView4.setTextColor(iLIZIZ);
                    }
                }
                View view_$_findCachedViewById10 = ((AntiAddictionPushBanner) aLambdaS573S0200000_48.l1)._$_findCachedViewById(R.id.bo7);
                if (view_$_findCachedViewById10 != null) {
                    final AntiAddictionPushBanner antiAddictionPushBanner7 = (AntiAddictionPushBanner) aLambdaS573S0200000_48.l1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById10, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushBanner$showBannerContent$1$3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, AntiAddictionPushBanner$showBannerContent$1$3.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(AntiAddictionPushBanner$showBannerContent$1$3 antiAddictionPushBanner$showBannerContent$1$3, View view) {
                            String simpleName;
                            String string;
                            int height;
                            int height2;
                            int width;
                            int height3;
                            if (antiAddictionPushBanner7.pushState == PushState.HOME) {
                                IAntiAddictionService iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ();
                                CharSequence text = ((DmtTextView) antiAddictionPushBanner7._$_findCachedViewById(R.id.content)).getText();
                                if (text != null) {
                                    string = text.toString();
                                } else {
                                    string = null;
                                }
                                iAntiAddictionServiceLIZIZ.LJJIJ(string, bannerInfo.getToastType(), bannerInfo.getPush().LIZJ, bannerInfo.getToastEvent());
                                Object obj = abstractC2166008Tv;
                                if ((obj instanceof InterfaceC2246461CpV) && ((InterfaceC2246461CpV) obj).LIZ()) {
                                    ViewStub viewStub = (ViewStub) antiAddictionPushBanner7._$_findCachedViewById(R.id.xlf);
                                    if (viewStub != null) {
                                        viewStub.setVisibility(0);
                                    }
                                    AntiAddictionPushBanner antiAddictionPushBanner8 = antiAddictionPushBanner7;
                                    antiAddictionPushBanner8.pushState = PushState.SECONDARY;
                                    antiAddictionPushBanner8.resetWindowTimer();
                                    AntiAddictionPushBanner antiAddictionPushBanner9 = antiAddictionPushBanner7;
                                    final ConstraintLayout constraintLayout = (ConstraintLayout) antiAddictionPushBanner9._$_findCachedViewById(R.id.bo7);
                                    final ConstraintLayout constraintLayout2 = (ConstraintLayout) antiAddictionPushBanner7._$_findCachedViewById(R.id._0sn_res_0x7f0aae66);
                                    final FrameLayout frameLayout = (FrameLayout) antiAddictionPushBanner7._$_findCachedViewById(R.id.blj);
                                    final FrameLayout frameLayout2 = (FrameLayout) antiAddictionPushBanner7._$_findCachedViewById(R.id.kza);
                                    final DmtTextView dmtTextView = (DmtTextView) antiAddictionPushBanner7._$_findCachedViewById(R.id.content);
                                    final DmtTextView dmtTextView2 = (DmtTextView) antiAddictionPushBanner7._$_findCachedViewById(R.id.action);
                                    final AppCompatImageButton appCompatImageButton = (AppCompatImageButton) antiAddictionPushBanner7._$_findCachedViewById(R.id._0sm_res_0x7f0aae65);
                                    final DmtTextView dmtTextView3 = (DmtTextView) antiAddictionPushBanner7._$_findCachedViewById(R.id._0so_res_0x7f0aae67);
                                    final DuxButton duxButton = (DuxButton) antiAddictionPushBanner7._$_findCachedViewById(R.id._0sk_res_0x7f0aae63);
                                    final DuxButton duxButton2 = (DuxButton) antiAddictionPushBanner7._$_findCachedViewById(R.id._0sj_res_0x7f0aae62);
                                    final DuxButton duxButton3 = (DuxButton) antiAddictionPushBanner7._$_findCachedViewById(R.id._0sl_res_0x7f0aae64);
                                    final AbstractC2166008Tv secondaryPush = abstractC2166008Tv;
                                    final ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(antiAddictionPushBanner7, 228);
                                    Intrinsics.checkNotNullParameter(secondaryPush, "secondaryPush");
                                    if (constraintLayout != null) {
                                        height = constraintLayout.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    final float fDip2Px = UIUtils.dip2Px(116.0f) - height;
                                    if (frameLayout != null) {
                                        height2 = frameLayout.getHeight();
                                    } else {
                                        height2 = 0;
                                    }
                                    final float fDip2Px2 = UIUtils.dip2Px(108.0f) - height2;
                                    final float fDip2Px3 = UIUtils.dip2Px(27.0f);
                                    final float fDip2Px4 = UIUtils.dip2Px(12.0f) - fDip2Px3;
                                    if (frameLayout2 != null) {
                                        width = frameLayout2.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    final float fDip2Px5 = UIUtils.dip2Px(48.0f) - width;
                                    if (frameLayout2 != null) {
                                        height3 = frameLayout2.getHeight();
                                    } else {
                                        height3 = 0;
                                    }
                                    final float fDip2Px6 = UIUtils.dip2Px(41.0f) - height3;
                                    final float fDip2Px7 = UIUtils.dip2Px(12.0f);
                                    final float fDip2Px8 = UIUtils.dip2Px(20.0f);
                                    ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                    valueAnimatorOfFloat.setDuration(160L);
                                    valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.58f, 0.0f, 0.16f, 1.0f));
                                    final int i2 = height2;
                                    final int i3 = height3;
                                    final int i4 = width;
                                    final int i5 = height;
                                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03h9
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator it) {
                                            ViewGroup.MarginLayoutParams marginLayoutParams;
                                            GradientDrawable gradientDrawable;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            float animatedFraction = it.getAnimatedFraction();
                                            ConstraintLayout constraintLayout3 = constraintLayout;
                                            if (constraintLayout3 != null) {
                                                int i6 = i5;
                                                float f = fDip2Px;
                                                ViewGroup.LayoutParams layoutParams = constraintLayout3.getLayoutParams();
                                                if (layoutParams != null) {
                                                    layoutParams.height = (int) (i6 + (f * animatedFraction));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, layoutParams);
                                                }
                                            }
                                            FrameLayout frameLayout3 = frameLayout;
                                            if (frameLayout3 != null) {
                                                int i7 = i2;
                                                float f2 = fDip2Px2;
                                                float f3 = fDip2Px3;
                                                float f4 = fDip2Px4;
                                                ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
                                                if (layoutParams2 != null) {
                                                    layoutParams2.height = (int) (i7 + (f2 * animatedFraction));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
                                                    Drawable background = frameLayout3.getBackground();
                                                    if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                                                        gradientDrawable.setCornerRadius(f3 + (f4 * animatedFraction));
                                                    }
                                                }
                                            }
                                            FrameLayout frameLayout4 = frameLayout2;
                                            if (frameLayout4 != null) {
                                                int i8 = i3;
                                                float f5 = fDip2Px6;
                                                int i9 = i4;
                                                float f6 = fDip2Px5;
                                                float f7 = fDip2Px7;
                                                float f8 = fDip2Px8;
                                                if (frameLayout4.getVisibility() == 0) {
                                                    ViewGroup.LayoutParams layoutParams3 = frameLayout4.getLayoutParams();
                                                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                                        marginLayoutParams.height = (int) (i8 + (f5 * animatedFraction));
                                                        marginLayoutParams.width = (int) (i9 + (f6 * animatedFraction));
                                                        frameLayout4.setTranslationX(f7 * animatedFraction);
                                                        frameLayout4.setTranslationY(f8 * animatedFraction);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, marginLayoutParams);
                                                    }
                                                }
                                            }
                                            float f9 = 1 - animatedFraction;
                                            DmtTextView dmtTextView4 = dmtTextView;
                                            if (dmtTextView4 != null) {
                                                dmtTextView4.setAlpha(f9);
                                            }
                                            DmtTextView dmtTextView5 = dmtTextView2;
                                            if (dmtTextView5 != null) {
                                                dmtTextView5.setAlpha(f9);
                                            }
                                        }
                                    });
                                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08Tw
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animator) {
                                            Intrinsics.checkNotNullParameter(animator, "animator");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animator) {
                                            Intrinsics.checkNotNullParameter(animator, "animator");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animator) {
                                            Intrinsics.checkNotNullParameter(animator, "animator");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animator) {
                                            Intrinsics.checkNotNullParameter(animator, "animator");
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_toast_setting_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("notice_type", secondaryPush.LJFF().getType()), TuplesKt.to("enter_method", "2")), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.zoomin.AntiAddictionZoomInAnimatorHelper", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.zoomin.AntiAddictionZoomInAnimatorHelper$startStateChangeAnimator$lambda$1$$inlined$doOnStart$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "0");
                                        }
                                    });
                                    ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                    valueAnimatorOfFloat2.setDuration(160L);
                                    valueAnimatorOfFloat2.setInterpolator(new InterpolatorC827910WTa(0.58f, 0.0f, 0.16f, 1.0f));
                                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) constraintLayout2, 2));
                                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.08Tt
                                        public DelegateAnimatorListener _d_p;
                                        public boolean a;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            this.a = true;
                                        }

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                                            String strLIZLLL;
                                            ViewGroup.MarginLayoutParams marginLayoutParams;
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            if (!this.a) {
                                                ConstraintLayout constraintLayout3 = constraintLayout2;
                                                if (constraintLayout3 != null) {
                                                    constraintLayout3.setVisibility(0);
                                                }
                                                DmtTextView dmtTextView4 = dmtTextView;
                                                if (dmtTextView4 != null) {
                                                    dmtTextView4.setVisibility(4);
                                                }
                                                DmtTextView dmtTextView5 = dmtTextView2;
                                                if (dmtTextView5 != null) {
                                                    dmtTextView5.setVisibility(4);
                                                }
                                                FrameLayout frameLayout3 = frameLayout2;
                                                DmtTextView dmtTextView6 = dmtTextView3;
                                                AppCompatImageButton appCompatImageButton2 = appCompatImageButton;
                                                DuxButton duxButton4 = duxButton;
                                                DuxButton duxButton5 = duxButton2;
                                                DuxButton duxButton6 = duxButton3;
                                                AbstractC2166008Tv abstractC2166008Tv2 = secondaryPush;
                                                Function1<Boolean, Unit> function1 = aLambdaS932S0100000_48;
                                                if (appCompatImageButton2 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageButton2, new ACListenerS18S0200000_4(function1, abstractC2166008Tv2, 0));
                                                }
                                                String str2 = abstractC2166008Tv2.LIZ.LJI;
                                                try {
                                                } catch (Exception e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.ant.abs127", "pacolsaf1", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                if (!StringsKt__StringsKt.isBlank(str2)) {
                                                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                                                } else {
                                                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -15329245;
                                                }
                                                List<Integer> list = abstractC2166008Tv2.LIZ.LIZ;
                                                Triple triple = new Triple(abstractC2166008Tv2.LIZIZ(list.get(0).intValue()), abstractC2166008Tv2.LIZIZ(list.get(1).intValue()), abstractC2166008Tv2.LIZIZ(list.get(2).intValue()));
                                                String str3 = (String) triple.getFirst();
                                                String str4 = (String) triple.getSecond();
                                                String str5 = (String) triple.getThird();
                                                if (duxButton4 != null) {
                                                    duxButton4.setText(str3);
                                                    duxButton4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS6S0300000_4(abstractC2166008Tv2, duxButton4, function1, 0));
                                                }
                                                if (duxButton5 != null) {
                                                    duxButton5.setText(str4);
                                                    duxButton5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton5, new ACListenerS6S0300000_4(abstractC2166008Tv2, duxButton5, function1, 1));
                                                }
                                                if (duxButton6 != null) {
                                                    duxButton6.setText(str5);
                                                    duxButton6.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS6S0300000_4(abstractC2166008Tv2, duxButton6, function1, 2));
                                                }
                                                if (dmtTextView6 != null) {
                                                    if (StringsKt__StringsKt.isBlank(abstractC2166008Tv2.LIZ.LIZIZ)) {
                                                        strLIZLLL = abstractC2166008Tv2.LIZLLL();
                                                    } else {
                                                        strLIZLLL = abstractC2166008Tv2.LIZ.LIZIZ;
                                                    }
                                                    dmtTextView6.setText(strLIZLLL);
                                                    if (frameLayout3 != null && frameLayout3.getVisibility() == 0) {
                                                        return;
                                                    }
                                                    ViewGroup.LayoutParams layoutParams = dmtTextView6.getLayoutParams();
                                                    if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                                                        return;
                                                    }
                                                    MarginLayoutParamsCompat.setMarginStart(marginLayoutParams, (int) UIUtils.dip2Px(16.0f));
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView6, marginLayoutParams);
                                                }
                                            }
                                        }
                                    });
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                                    animatorSet.start();
                                    antiAddictionPushBanner9.stateChangeAnimator = animatorSet;
                                } else {
                                    antiAddictionPushBanner7.tryOpenTimeManagerPage(bannerInfo, c2246471CpW);
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(System.currentTimeMillis());
                                    sb6.append(",2,");
                                    sb6.append(antiAddictionPushBanner$showBannerContent$1$3.toString());
                                    sb6.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb6.append(simpleName);
                                    sb6.append(',');
                                    sb6.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb6.toString());
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.ant.AntiAddictionPushBanner$showBannerContent$1$3", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner$showBannerContent$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(FireFoxAwemeListFragment fireFoxAwemeListFragment, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = fireFoxAwemeListFragment;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(VideoRecordDatabaseHelper videoRecordDatabaseHelper, C1D9S c1d9s, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoRecordDatabaseHelper;
        this.l0 = c1d9s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(GeneralInnerPushHandler generalInnerPushHandler, InnerPushMessage innerPushMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = generalInnerPushHandler;
        this.l0 = innerPushMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ScenarioSayHelloWidget scenarioSayHelloWidget, IMUser iMUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = scenarioSayHelloWidget;
        this.l0 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(CoverDiagnosisGuideDialog coverDiagnosisGuideDialog, CoverDiagnosisGuideDialog coverDiagnosisGuideDialog2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = coverDiagnosisGuideDialog;
        this.l0 = coverDiagnosisGuideDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS573S0200000_48(ColdLaunchFriendOnlinePushHandler coldLaunchFriendOnlinePushHandler, ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = coldLaunchFriendOnlinePushHandler;
        this.l0 = coldLaunchFriendsOnlinePushContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow notificationWindow, com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow notificationWindow2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = notificationWindow;
        this.l0 = notificationWindow2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS573S0200000_48(FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB, FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB2, List<IMUser> list) {
        super(0);
        this.$t = list;
        this.l1 = friendOnlineColdLaunchNotificationWidgetNB;
        this.l0 = friendOnlineColdLaunchNotificationWidgetNB2;
    }
}
