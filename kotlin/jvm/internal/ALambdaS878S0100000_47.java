package kotlin.jvm.internal;

import X.C06UJ;
import X.C0JJ3;
import X.C0XNL;
import X.C1561060qcH;
import X.C1621630sBy;
import X.C1920030zxG;
import X.C1C1R;
import X.C1C4Z;
import X.C1C7O;
import X.C1CAR;
import X.C1CUH;
import X.C1F2C;
import X.C2213251Bd2;
import X.C2214401Bet;
import X.C2217191BjO;
import X.C2217821BkP;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218311BlC;
import X.C2218321BlD;
import X.C2218641Blj;
import X.C2219991Bnu;
import X.C2220001Bnv;
import X.C2220031Bny;
import X.C2220231BoI;
import X.C2220261BoL;
import X.C2220271BoM;
import X.C2221321Bq3;
import X.C2221371Bq8;
import X.C2221391BqA;
import X.C2221401BqB;
import X.C2221441BqF;
import X.C2221461BqH;
import X.C2221491BqK;
import X.C2221501BqL;
import X.C2222271Bra;
import X.C2222671BsE;
import X.C2223141Bsz;
import X.C2226471ByM;
import X.C2226501ByP;
import X.C2226751Byo;
import X.C2229621C8f;
import X.C2235891CWi;
import X.C2235931CWm;
import X.C2235941CWn;
import X.C2383311IBi;
import X.C485420Iu1;
import X.C496360JRv;
import X.C637300OsP;
import X.C822390W7u;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2222531Bs0;
import X.InterfaceC2229701C8n;
import X.InterfaceC487020Iwb;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.android.interact_game.schema.LiveSchemaInfo;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSelectWidget;
import com.bytedance.android.livesdk.castscreen.padandpc.vm.PadAndPcPlayViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PadAndPcPlayLoader;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor;
import com.bytedance.android.lotus.service.ad.view.LynxPangleAdFeedView;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.ligo.context.LigoViewManager;
import com.bytedance.android.shopping.ligo.monitor.LigoMonitor;
import com.bytedance.android.ug.legacy.material.userservey.SurveyBannerHelper;
import com.bytedance.bdp.app.interactgame.biz.device.InteractDeviceInfoServiceImpl;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieStore;
import com.bytedance.bdp.app.miniapp.lynx.handler.OpenBulletContainer;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderPageFactoryService;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.AdContentReaderPage;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudHelper;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CallContainerApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CreateCloudSocketTaskSyncApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.open.aweme.CheckFollowAwemeStateApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestSchemaPaymentApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay.RequestWXH5PaymentApiHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.app.MiniProgramAppService;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpNetOptAb;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.IDuxEmojiService;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.utils.EmojiEditTextHelper;
import com.bytedance.dux.utils.EmojiLoadCallbackImpl;
import com.bytedance.dux.utils.EmojiTextViewHelper;
import com.bytedance.gkfs.io.GkFSChunkReader;
import com.bytedance.gkfs.io.GkFSError;
import com.bytedance.gkfs.io.GkFSFileInputStream;
import com.bytedance.gkfs.storage.ChunkIndexingInfo;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hunter.fullpage.HunterContainerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideEventHelper;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.coremedia.iso.boxes.MetaBox;
import com.dragon.reader.lib.parserlevel.AbsLayoutHandler;
import com.dragon.reader.lib.parserlevel.AbsPageResultHandler;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.task.v2.BlockingTaskQueue;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.google.gson.GsonBuilder;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.minigame.merge.miniapp.base.file.FileServiceImpl;
import com.minigame.merge.miniapp.business.device.TmgDeviceInfoServiceImpl;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.minigame.merge.miniapp.component.nativeview.liveplayer.LivePlayer;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.view.RecommendGameView;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.dycloud.UnityUploadServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelperOpt;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeDialog;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeExperiment;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsItemClickEvent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.forward.comment.ForwardCommentEditTextWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.AbsFrequencyControl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveDatePicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveCDDateOuterDialog;
import com.ss.android.ugc.aweme.livenoticesticker.widget.productnoticepicker.BuyInPicker;
import com.ss.android.ugc.aweme.miniapp.bdp.service.lynxmodal.LynxPayModalOnMainActivity;
import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.widget.CastLoadingView;
import com.ss.android.ugc.aweme.search.utils.SearchMixCorrectTools;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.setting.ui.Divider;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker.BuyInDatePicker;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.ui.shape.ShapeButton;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.KSAdjustBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout;
import com.tt.miniapp.cast.CastDevicesDialog;
import com.tt.miniapp.cloud.CallContainerService;
import com.tt.miniapp.component.awemeuser.AwemeUserCardController;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.awemeuser.LivePreviewAwemeUserCardView;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoPlaySystemEventListener;
import com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView;
import com.tt.miniapp.component.nativeview.video.controller.EmbedController;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.guide.RevisitGuideHandlerV2;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.guide.RevisitGuideUtilV2;
import com.tt.miniapp.guide.SideBarRevisitAnimGuideHandler;
import com.tt.miniapp.guide.requester.RevisitGuideRequester;
import com.tt.miniapp.guide.sidebar.RewardVideoAdSidebarRevisitService;
import com.tt.miniapp.guide.sidebar.view.RewardedVideoAdSidebarRevisitView;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchFileUtil;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRule;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchRuleList;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateStat;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper;
import com.tt.miniapp.trust.handler.GetStrategosResponseApiHandler;
import com.tt.miniapp.util.SystemInfoUtil;
import com.tt.miniapp.video.plugin.feature.gesture.VideoGesturePlugin;
import com.tt.miniapphost.ad.flow.ui.FlowAdContainer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.CompletableEmitter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ALambdaS878S0100000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C1920030zxG c1920030zxG, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1920030zxG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2221441BqF c2221441BqF, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2221441BqF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2222271Bra c2222271Bra, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2222271Bra;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(InterfaceC2222531Bs0 interfaceC2222531Bs0, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2222531Bs0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2222671BsE c2222671BsE, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2222671BsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2226471ByM c2226471ByM, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226471ByM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2226501ByP c2226501ByP, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226501ByP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2226751Byo c2226751Byo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226751Byo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2229621C8f c2229621C8f, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2229621C8f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C1CAR c1car, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1car;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2235891CWi c2235891CWi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2235891CWi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(C2383311IBi c2383311IBi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2383311IBi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LiveSchemaInfo liveSchemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveSchemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ByteCastSinkWrapper byteCastSinkWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = byteCastSinkWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AnnouncementTimeSelectWidget announcementTimeSelectWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = announcementTimeSelectWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(PadAndPcPlayLoader padAndPcPlayLoader, int i) {
        super(0);
        this.$t = i;
        this.l0 = padAndPcPlayLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LynxPangleAdFeedView lynxPangleAdFeedView, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxPangleAdFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(TypedDataDispatcher typedDataDispatcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = typedDataDispatcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LigoViewManager ligoViewManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = ligoViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LigoMonitor ligoMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = ligoMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(InteractDeviceInfoServiceImpl interactDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LaunchTaskOptimizer.InvokeOnceTask invokeOnceTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = invokeOnceTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LaunchTaskOptimizer launchTaskOptimizer, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchTaskOptimizer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CpRequestServiceImpl cpRequestServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = cpRequestServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(MiniAppCookieStore miniAppCookieStore, int i) {
        super(0);
        this.$t = i;
        this.l0 = miniAppCookieStore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(OpenBulletContainer openBulletContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = openBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(BulletContextService bulletContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bulletContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CardView cardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = cardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ReaderPageFactoryService readerPageFactoryService, int i) {
        super(0);
        this.$t = i;
        this.l0 = readerPageFactoryService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LoadingReaderPage loadingReaderPage, int i) {
        super(0);
        this.$t = i;
        this.l0 = loadingReaderPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AdContentReaderPage adContentReaderPage, int i) {
        super(0);
        this.$t = i;
        this.l0 = adContentReaderPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AwemeCloudHelper awemeCloudHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeCloudHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CallContainerApiHandler callContainerApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = callContainerApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CloudDownloadFileApiHandler cloudDownloadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudDownloadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CreateCloudSocketTaskSyncApiHandler createCloudSocketTaskSyncApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = createCloudSocketTaskSyncApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = checkFollowAwemeStateApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RequestSchemaPaymentApiHandler requestSchemaPaymentApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = requestSchemaPaymentApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RequestWXH5PaymentApiHandler requestWXH5PaymentApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = requestWXH5PaymentApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.bdp.app.minigame.lynx.service.BulletContextService bulletContextService, int i) {
        super(0);
        this.$t = i;
        this.l0 = bulletContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ToastManager toastManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = toastManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo liveSchemaInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveSchemaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(DuxPicker duxPicker, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxPicker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(DuxPopover duxPopover, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxPopover;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(EmojiEditTextHelper emojiEditTextHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = emojiEditTextHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(EmojiTextViewHelper emojiTextViewHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = emojiTextViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ChunkIndexingInfo chunkIndexingInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = chunkIndexingInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(HunterContainerActivity hunterContainerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = hunterContainerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LaunchTaskOptimizer.InvokeOnceTask invokeOnceTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = invokeOnceTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer launchTaskOptimizer, int i) {
        super(0);
        this.$t = i;
        this.l0 = launchTaskOptimizer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(FestivalGuideHelper festivalGuideHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = festivalGuideHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler callContainerApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = callContainerApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cloudDownloadFileApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateCloudSocketTaskSyncApiHandler createCloudSocketTaskSyncApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = createCloudSocketTaskSyncApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AbsLayoutHandler absLayoutHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = absLayoutHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AbsPageResultHandler absPageResultHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = absPageResultHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ChapterParserProxy chapterParserProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = chapterParserProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(DefaultFrameController defaultFrameController, int i) {
        super(0);
        this.$t = i;
        this.l0 = defaultFrameController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(BlockingTaskQueue blockingTaskQueue, int i) {
        super(0);
        this.$t = i;
        this.l0 = blockingTaskQueue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.minigame.merge.interactgame.cloud.AwemeCloudHelper awemeCloudHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeCloudHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(FileServiceImpl fileServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = fileServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(TmgDeviceInfoServiceImpl tmgDeviceInfoServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = tmgDeviceInfoServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(GameGiftNewServiceImpl gameGiftNewServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameGiftNewServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LivePlayer livePlayer, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePlayer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AwemeFollowServiceImpl awemeFollowServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeFollowServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(FollowConfirmationDialog followConfirmationDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = followConfirmationDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RecommendGameView recommendGameView, int i) {
        super(0);
        this.$t = i;
        this.l0 = recommendGameView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(UnityUploadServiceImpl unityUploadServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = unityUploadServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchSynthesisBulletActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(VideoPreTranscodeHelperOpt.JsExecutionTask jsExecutionTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsExecutionTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(VideoTranscodeHelper videoTranscodeHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoTranscodeHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(NovelMenuLayout novelMenuLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = novelMenuLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(NovelTranscodeResult novelTranscodeResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = novelTranscodeResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ForwardCommentEditTextWrapper forwardCommentEditTextWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = forwardCommentEditTextWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AbsFrequencyControl absFrequencyControl, int i) {
        super(0);
        this.$t = i;
        this.l0 = absFrequencyControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LiveCDDatePickerDialog liveCDDatePickerDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveCDDatePickerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LiveCDDateOuterDialog liveCDDateOuterDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveCDDateOuterDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LynxPayModalOnMainActivity.BulletViewModal bulletViewModal, int i) {
        super(0);
        this.$t = i;
        this.l0 = bulletViewModal;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LynxPayModalOnMainActivity lynxPayModalOnMainActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxPayModalOnMainActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LoadStrategy loadStrategy, int i) {
        super(0);
        this.$t = i;
        this.l0 = loadStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CastLoadingView castLoadingView, int i) {
        super(0);
        this.$t = i;
        this.l0 = castLoadingView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(SearchMixCorrectTools.OnOffsetChangedListener onOffsetChangedListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = onOffsetChangedListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(DiskDeepCleanActivity diskDeepCleanActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = diskDeepCleanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog liveCDDatePickerDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveCDDatePickerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ShapeButton shapeButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = shapeButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(VoiceInputDialog voiceInputDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = voiceInputDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(KSAdjustBar kSAdjustBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = kSAdjustBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ViewWindowSlideLayout viewWindowSlideLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewWindowSlideLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CastDevicesDialog castDevicesDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = castDevicesDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AwemeUserCardController awemeUserCardController, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeUserCardController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(AwemeUserCardView awemeUserCardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LivePreviewAwemeUserCardView livePreviewAwemeUserCardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePreviewAwemeUserCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(VideoBgPlayWindow videoBgPlayWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoBgPlayWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LivePreviewView livePreviewView, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePreviewView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(EmbedController embedController, int i) {
        super(0);
        this.$t = i;
        this.l0 = embedController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RevisitGuideHandlerV2 revisitGuideHandlerV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = revisitGuideHandlerV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RevisitGuideService revisitGuideService, int i) {
        super(0);
        this.$t = i;
        this.l0 = revisitGuideService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(SideBarRevisitAnimGuideHandler sideBarRevisitAnimGuideHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = sideBarRevisitAnimGuideHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(RewardVideoAdSidebarRevisitService rewardVideoAdSidebarRevisitService, int i) {
        super(0);
        this.$t = i;
        this.l0 = rewardVideoAdSidebarRevisitService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(PrefetchRule prefetchRule, int i) {
        super(0);
        this.$t = i;
        this.l0 = prefetchRule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(PrefetchRuleList prefetchRuleList, int i) {
        super(0);
        this.$t = i;
        this.l0 = prefetchRuleList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(GetStrategosResponseApiHandler getStrategosResponseApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = getStrategosResponseApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(VideoGesturePlugin videoGesturePlugin, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoGesturePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(FlowAdContainer flowAdContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = flowAdContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CompletableEmitter completableEmitter, int i) {
        super(0);
        this.$t = i;
        this.l0 = completableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(File file, int i) {
        super(0);
        this.$t = i;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(Object obj, int i) {
        super(0);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS878S0100000_47(Map.Entry entry, Map.Entry<String, LynxPayModalOnMainActivity.BulletViewModal> entry2) {
        super(0);
        this.$t = entry2;
        this.l0 = entry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(Pair pair, int i) {
        super(0);
        this.$t = i;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ALambdaS269S0300000_47 aLambdaS269S0300000_47, int i) {
        super(0);
        this.$t = i;
        this.l0 = aLambdaS269S0300000_47;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(byte[] bArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(char[] cArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = cArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(double[] dArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = dArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(float[] fArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = fArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(int[] iArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(long[] jArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = jArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(short[] sArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = sArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(boolean[] zArr, int i) {
        super(0);
        this.$t = i;
        this.l0 = zArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException, NoSuchAlgorithmException {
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
            default:
                return null;
        }
    }

    public static final Object invoke$185(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Bundle) aLambdaS878S0100000_47.l0;
    }

    public static final Object invoke$195(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Bundle) aLambdaS878S0100000_47.l0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Integer.valueOf(((ChunkIndexingInfo) aLambdaS878S0100000_47.l0).LIZLLL.length);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((HunterContainerActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.kwl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((Function0) aLambdaS878S0100000_47.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer launchTaskOptimizer = (com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer) aLambdaS878S0100000_47.l0;
        return new LaunchTaskOptimizer.InvokeOnceTask() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer$doAllTasks$2$1
            public CallbackRunnable _d_p;

            @Override // com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer.InvokeOnceTask
            public void action() throws Resources.NotFoundException, NoSuchAlgorithmException {
                if (launchTaskOptimizer.getDelayTaskTriggerTs() == null) {
                    launchTaskOptimizer.setDelayTaskTriggerTs(Long.valueOf(System.currentTimeMillis()));
                }
                QmiHandler.removeCallbacksAndMessages2(launchTaskOptimizer.getHandler(), null);
                ArrayList arrayList = new ArrayList();
                List<LaunchTaskOptimizer.InvokeOnceTask> taskList = launchTaskOptimizer.taskList;
                Intrinsics.checkNotNullExpressionValue(taskList, "taskList");
                LaunchTaskOptimizer launchTaskOptimizer2 = launchTaskOptimizer;
                synchronized (taskList) {
                    List<LaunchTaskOptimizer.InvokeOnceTask> taskList2 = launchTaskOptimizer2.taskList;
                    Intrinsics.checkNotNullExpressionValue(taskList2, "taskList");
                    arrayList.addAll(taskList2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((LaunchTaskOptimizer.InvokeOnceTask) it.next()).run();
                }
            }

            {
                super("", null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final FestivalGuideHelper festivalGuideHelper = (FestivalGuideHelper) aLambdaS878S0100000_47.l0;
        return new InterfaceC487020Iwb() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.FestivalGuideHelper$mLoginListener$2$1
            @Override // X.InterfaceC487020Iwb
            public void onLoginUnSupport() {
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginWhenBackground() {
            }

            @Override // X.InterfaceC487020Iwb
            public void onTriggerHostClientLogin(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginFail(String str) throws JSONException {
                FestivalGuideEventHelper.mpAwemeLoginResultEvent(Boolean.valueOf(festivalGuideHelper.getContext().getAppInfo().isGame()), festivalGuideHelper.getContext().getAppInfo().getAppId(), "hover_button", Boolean.FALSE);
            }

            @Override // X.InterfaceC487020Iwb
            public void onLoginSuccess(BdpUserInfo userInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                C0JJ3 hostClientUserInfo = ((UserInfoManager) festivalGuideHelper.getContext().getService(UserInfoManager.class)).getHostClientUserInfo();
                if (hostClientUserInfo.LJFF && !TextUtils.isEmpty(hostClientUserInfo.LJI)) {
                    FestivalGuideEventHelper.mpAwemeLoginResultEvent(Boolean.valueOf(festivalGuideHelper.getContext().getAppInfo().isGame()), festivalGuideHelper.getContext().getAppInfo().getAppId(), "hover_button", Boolean.TRUE);
                    FestivalGuideHelper festivalGuideHelper2 = festivalGuideHelper;
                    String str = hostClientUserInfo.LJIIIIZZ;
                    Intrinsics.checkNotNullExpressionValue(str, "userInfo.sessionId");
                    festivalGuideHelper2.realEnterFestivalCenter(str);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((AbsLayoutHandler) aLambdaS878S0100000_47.l0).getClass();
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((AbsPageResultHandler) aLambdaS878S0100000_47.l0).initProcessor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((ChapterParserProxy) aLambdaS878S0100000_47.l0).LIZJ.getChapterParser();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((ChapterParserProxy) aLambdaS878S0100000_47.l0).LIZJ.h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((DefaultFrameController) aLambdaS878S0100000_47.l0).getLogHelper().info("[prepareNearByData]停止上一个预加载请求");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) aLambdaS878S0100000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) aLambdaS878S0100000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) aLambdaS878S0100000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new com.minigame.merge.interactgame.cloud.AwemeCloudHelper((BdpAppContext) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).createGameGiftRequestTimer();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final GameGiftNewServiceImpl gameGiftNewServiceImpl = (GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0;
        return new InterfaceC487020Iwb() { // from class: X.1C1N
            @Override // X.InterfaceC487020Iwb
            public final void onLoginFail(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginUnSupport() {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginWhenBackground() {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onTriggerHostClientLogin(String str) {
            }

            @Override // X.InterfaceC487020Iwb
            public final void onLoginSuccess(BdpUserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                C0JJ3 hostClientUserInfo = ((UserInfoManager) gameGiftNewServiceImpl.context.getService(UserInfoManager.class)).getHostClientUserInfo();
                if (hostClientUserInfo.LJFF && !TextUtils.isEmpty(hostClientUserInfo.LJI)) {
                    gameGiftNewServiceImpl.openActivityAndGameGift();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).createGameGiftRequestTimer();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Dialog loadingDialog = ((AwemeFollowServiceImpl) aLambdaS878S0100000_47.l0).getLoadingDialog();
        if (loadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Dialog loadingDialog = ((AwemeFollowServiceImpl) aLambdaS878S0100000_47.l0).getLoadingDialog();
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((FollowConfirmationDialog) aLambdaS878S0100000_47.l0).changeFollowStatus();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (FileService) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(FileService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((LivePromotionListRepositoryMonitor) aLambdaS878S0100000_47.l0).LIZIZ.evictAll();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (PathService) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(PathService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DeviceService) ((C1CAR) aLambdaS878S0100000_47.l0).b.getService(DeviceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((RecommendGameView) aLambdaS878S0100000_47.l0).getCurrentItemDecoration();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((UnityUploadServiceImpl) aLambdaS878S0100000_47.l0).LIZ.getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Typeface.createFromAsset(((Context) aLambdaS878S0100000_47.l0).getAssets(), "fonts/splash_byte_num_medium.ttf");
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (FrameLayout) ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.cse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BulletContainerView) ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.bq_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BulletContainerView) ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.but);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BulletContainerView) ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.bq__res_0x7f0a0f9b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BulletContainerView) ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.bq__res_0x7f0a0f99);
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((DuxPopover) aLambdaS878S0100000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new LigoMonitor(((LigoViewManager) aLambdaS878S0100000_47.l0).f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        DuxBasicPanel duxBasicPanel = ((VideoTranscodeHelper) aLambdaS878S0100000_47.l0).LJIJI;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS878S0100000_47.l0;
        return new C822390W7u() { // from class: X.1Bkk
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                WebView webViewLJI;
                C2218011Bki c2218011BkiLJ;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                    super.onPageFinished(webView, str);
                }
                BulletContainerView bulletContainerView = videoTranscodeHelper.LJIJJLI;
                if (bulletContainerView != null && (webViewLJI = C2218071Bko.LJI(bulletContainerView)) != null && (c2218011BkiLJ = C2218071Bko.LJ(webViewLJI, false)) != null && c2218011BkiLJ.LIZLLL) {
                    videoTranscodeHelper.LJIIL();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        NovelMenuLayout novelMenuLayout = ((SearchNovelHelper) aLambdaS878S0100000_47.l0).LIZLLL;
        if (novelMenuLayout != null) {
            novelMenuLayout.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        NovelMenuLayout novelMenuLayout = ((SearchNovelHelper) aLambdaS878S0100000_47.l0).LIZLLL;
        if (novelMenuLayout != null) {
            novelMenuLayout.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        NovelMenuLayout novelMenuLayout = ((SearchNovelHelper) aLambdaS878S0100000_47.l0).LIZLLL;
        if (novelMenuLayout != null) {
            novelMenuLayout.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        NovelMenuLayout novelMenuLayout = ((SearchNovelHelper) aLambdaS878S0100000_47.l0).LIZLLL;
        if (novelMenuLayout != null) {
            novelMenuLayout.LJFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((NovelMenuLayout) aLambdaS878S0100000_47.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((NovelMenuLayout) aLambdaS878S0100000_47.l0).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new C2214401Bet(((LigoMonitor) aLambdaS878S0100000_47.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return NovelTranscodeResult.LIZ(((NovelTranscodeResult) aLambdaS878S0100000_47.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return NovelTranscodeResult.LIZ(((NovelTranscodeResult) aLambdaS878S0100000_47.l0).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ForwardCommentEditTextWrapper forwardCommentEditTextWrapper = (ForwardCommentEditTextWrapper) aLambdaS878S0100000_47.l0;
        return new C1CUH(forwardCommentEditTextWrapper.LIZIZ, forwardCommentEditTextWrapper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BuyInPicker) ((LiveCDDatePickerDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.cvo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LiveDatePicker) ((LiveCDDatePickerDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.fo8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (com.ss.android.ugc.aweme.livenoticesticker.widget.datepickerouter.LiveDatePicker) ((LiveCDDateOuterDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.fo8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BulletCardView bulletCardView;
        LynxPayModalOnMainActivity.BulletViewModal bulletViewModal = (LynxPayModalOnMainActivity.BulletViewModal) aLambdaS878S0100000_47.l0;
        if (bulletViewModal != null && (bulletCardView = bulletViewModal.LIZIZ) != null) {
            bulletCardView.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new DoubleColorBallAnimationView(((CastLoadingView) aLambdaS878S0100000_47.l0).a, null, "CastLoadingView");
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchMixCorrectTools.OnOffsetChangedListener) aLambdaS878S0100000_47.l0).a, R.id.e9b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchMixCorrectTools.OnOffsetChangedListener) aLambdaS878S0100000_47.l0).a, R.id.itc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((Function0) aLambdaS878S0100000_47.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Divider) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.k6m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gcx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gcy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gc1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.jkj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((Function0) aLambdaS878S0100000_47.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.s__res_0x7f0a0365);
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ta);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.to);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ty);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.t0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.t4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ul);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.u2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DoubleColorBallAnimationView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.rhr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.rhp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.sr8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButtonTitleBar) ((DiskDeepCleanActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.title_bar);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.s__res_0x7f0a0366);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Divider) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id._3r8_res_0x7f0ac13a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Divider) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ght);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Divider) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.k6m);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (Divider) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.shp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer launchTaskOptimizer = (com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer) aLambdaS878S0100000_47.l0;
        return new LaunchTaskOptimizer.InvokeOnceTask() { // from class: X.1C2r
            public CallbackRunnable _d_p;

            @Override // com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer.InvokeOnceTask
            public final void LIZ() throws Resources.NotFoundException, NoSuchAlgorithmException {
                if (launchTaskOptimizer.getDelayTaskTriggerTs() == null) {
                    launchTaskOptimizer.setDelayTaskTriggerTs(Long.valueOf(System.currentTimeMillis()));
                }
                QmiHandler.removeCallbacksAndMessages2(launchTaskOptimizer.getHandler(), null);
                ArrayList arrayList = new ArrayList();
                List<LaunchTaskOptimizer.InvokeOnceTask> taskList = launchTaskOptimizer.taskList;
                Intrinsics.checkNotNullExpressionValue(taskList, "taskList");
                com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer launchTaskOptimizer2 = launchTaskOptimizer;
                synchronized (taskList) {
                    List<LaunchTaskOptimizer.InvokeOnceTask> taskList2 = launchTaskOptimizer2.taskList;
                    Intrinsics.checkNotNullExpressionValue(taskList2, "taskList");
                    arrayList.addAll(taskList2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((LaunchTaskOptimizer.InvokeOnceTask) it.next()).run();
                }
            }

            {
                super("", null);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gcx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gc1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gc2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.gcy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.jkj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.kc__res_0x7f0a4696);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.kc8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.kc9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.s__res_0x7f0a0365);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ta);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.to);
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ty);
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.t0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.t4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (com.bytedance.bdp.appbase.service.protocol.file.FileService) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(com.bytedance.bdp.appbase.service.protocol.file.FileService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ui);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.ul);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.tb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButton) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.uk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (TextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.u2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DoubleColorBallAnimationView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.f8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.rhr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.qg5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (FrameLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.r5b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (ImageView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.r5c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.rhq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.y6n);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DmtTextView) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.sr8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LinearLayout) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.xzl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (DuxButtonTitleBar) ((DiskManagerActivity) aLambdaS878S0100000_47.l0)._$_findCachedViewById(R.id.title_bar);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (BuyInDatePicker) ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.cvo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ShapeButton shapeButton = (ShapeButton) aLambdaS878S0100000_47.l0;
        return new TouchDelegate(shapeButton.x, shapeButton);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((VoiceInputDialog) aLambdaS878S0100000_47.l0).setCurrentRecordState(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((VoiceInputDialog) aLambdaS878S0100000_47.l0).retryRecognize(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        IOUtils.delete((File) aLambdaS878S0100000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((ViewWindowSlideLayout) aLambdaS878S0100000_47.l0).config();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((CastDevicesDialog) aLambdaS878S0100000_47.l0).uiShowSearchTipsView(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (PathService) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(PathService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new VideoPlaySystemEventListener((VideoBgPlayWindow) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((RevisitGuideHandlerV2) aLambdaS878S0100000_47.l0).queryAwemeSideMenuStatus();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((RevisitGuideHandlerV2) aLambdaS878S0100000_47.l0).processLaunchSchema();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        RevisitGuideHandlerV2 revisitGuideHandlerV2 = (RevisitGuideHandlerV2) aLambdaS878S0100000_47.l0;
        return new RevisitGuideRequester(revisitGuideHandlerV2.appContext, revisitGuideHandlerV2.getConditionStore());
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return RevisitGuideUtilV2.INSTANCE.buildSharedPreferenceV2(((RevisitGuideHandlerV2) aLambdaS878S0100000_47.l0).appContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return aLambdaS878S0100000_47.l0.getClass().getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((BdpAppContext) aLambdaS878S0100000_47.l0).getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new RevisitGuideHandlerV2(((RevisitGuideService) aLambdaS878S0100000_47.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new SideBarRevisitAnimGuideHandler(((RevisitGuideService) aLambdaS878S0100000_47.l0).getAppContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        SideBarRevisitAnimGuideHandler sideBarRevisitAnimGuideHandler = (SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0;
        sideBarRevisitAnimGuideHandler.tmpBitmap = sideBarRevisitAnimGuideHandler.getSnapshotBitmap();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return RevisitGuideUtilV2.INSTANCE.buildSharedPreferenceV2(((SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).appContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView = ((RewardVideoAdSidebarRevisitService) aLambdaS878S0100000_47.l0).findExistSidebarRevisitView();
        if (rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView != null) {
            rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView.destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        RewardedVideoAdSidebarRevisitView rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView = ((RewardVideoAdSidebarRevisitService) aLambdaS878S0100000_47.l0).findExistSidebarRevisitView();
        if (rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView != null) {
            rewardedVideoAdSidebarRevisitViewFindExistSidebarRevisitView.destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((PrefetchRule) aLambdaS878S0100000_47.l0).getUri().getHost();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((PrefetchRule) aLambdaS878S0100000_47.l0).getUri().getPath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Uri.parse(((PrefetchRule) aLambdaS878S0100000_47.l0).getUrl());
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS878S0100000_47 aLambdaS878S0100000_47) throws NoSuchAlgorithmException {
        return CharacterUtils.md5Hex(((PrefetchRuleList) aLambdaS878S0100000_47.l0).getStartPage());
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS878S0100000_47.l0;
        cTCollectorDelegateStat.setSuccessCount(cTCollectorDelegateStat.getSuccessCount() + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS878S0100000_47.l0;
        cTCollectorDelegateStat.setCount(cTCollectorDelegateStat.getCount() + 1);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS878S0100000_47.l0;
        cTCollectorDelegateStat.setSuccessCount(cTCollectorDelegateStat.getSuccessCount() + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS878S0100000_47.l0;
        cTCollectorDelegateStat.setCount(cTCollectorDelegateStat.getCount() + 1);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CTCollectorDelegateStat cTCollectorDelegateStat = (CTCollectorDelegateStat) aLambdaS878S0100000_47.l0;
        cTCollectorDelegateStat.setSuccessCount(cTCollectorDelegateStat.getSuccessCount() + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((Function0) aLambdaS878S0100000_47.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LoadStateManager) ((OpenBulletContainer) aLambdaS878S0100000_47.l0).LIZ.getService(LoadStateManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((byte[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((short[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((int[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((long[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((float[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((double[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((boolean[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ArrayIteratorsKt.iterator((char[]) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CardView cardView = ((C2226501ByP) aLambdaS878S0100000_47.l0).LJIIL;
        if (cardView != null) {
            cardView.LJJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((C2222271Bra) aLambdaS878S0100000_47.l0).getListener().LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((CompletableEmitter) aLambdaS878S0100000_47.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new Scroller((Context) aLambdaS878S0100000_47.l0, new DecelerateInterpolator());
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new C2219991Bnu((C2222671BsE) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((InterfaceC2222531Bs0) aLambdaS878S0100000_47.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((AdContentReaderPage) aLambdaS878S0100000_47.l0).getAdResult().release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((InterfaceC2222531Bs0) aLambdaS878S0100000_47.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((CompletableEmitter) aLambdaS878S0100000_47.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new AwemeCloudHelper((BdpAppContext) aLambdaS878S0100000_47.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (CallContainerService) ((CallContainerApiHandler) aLambdaS878S0100000_47.l0).LIZ.getService(CallContainerService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (com.bytedance.bdp.appbase.service.protocol.file.FileService) ((CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).LIZ.getService(com.bytedance.bdp.appbase.service.protocol.file.FileService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (PathService) ((CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).LIZ.getService(PathService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (AwemeService) ((CheckFollowAwemeStateApiHandler) aLambdaS878S0100000_47.l0).LIZ.getService(AwemeService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2229621C8f c2229621C8f = (C2229621C8f) aLambdaS878S0100000_47.l0;
        InterfaceC2229701C8n interfaceC2229701C8n = c2229621C8f.LJIILL;
        if (interfaceC2229701C8n != null) {
            interfaceC2229701C8n.LIZIZ(c2229621C8f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((LiveSchemaInfo) aLambdaS878S0100000_47.l0).LIZ("start_page");
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2229621C8f c2229621C8f = (C2229621C8f) aLambdaS878S0100000_47.l0;
        InterfaceC2229701C8n interfaceC2229701C8n = c2229621C8f.LJIILL;
        if (interfaceC2229701C8n != null) {
            interfaceC2229701C8n.LIZ(c2229621C8f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((ToastManager) aLambdaS878S0100000_47.l0).removeAllToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((ToastManager) aLambdaS878S0100000_47.l0).removeAllToast();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return String.valueOf(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField(Constants.APP_ID));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.LIZ(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("bdp_log"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.LIZ(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("inspect"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.LIZ(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField(MetaBox.TYPE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo.LIZ(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("referer_info"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return String.valueOf(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField(Scene.SCENE_SERVICE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("start_page");
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String customField = ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("tech_type");
        if (customField == null) {
            return "";
        }
        return customField;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("token");
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String customField = ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("version_type");
        if (customField == null) {
            return "current";
        }
        return customField;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxPicker) aLambdaS878S0100000_47.l0, R.id.b9k);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxPicker) aLambdaS878S0100000_47.l0, R.id.z2u);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String strLIZ = ((LiveSchemaInfo) aLambdaS878S0100000_47.l0).LIZ("tech_type");
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxPicker) aLambdaS878S0100000_47.l0, R.id.j3x);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxPicker) aLambdaS878S0100000_47.l0, R.id.j3y);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxPicker) aLambdaS878S0100000_47.l0, R.id.j3z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final EmojiEditTextHelper emojiEditTextHelper = (EmojiEditTextHelper) aLambdaS878S0100000_47.l0;
        return new TextWatcher() { // from class: X.1CMw
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EmojiEditTextHelper emojiEditTextHelper2 = emojiEditTextHelper;
                if (emojiEditTextHelper2.LIZIZ && !emojiEditTextHelper2.LIZ.isInEditMode() && i2 <= i3) {
                    IDuxEmojiService iDuxEmojiServiceLIZ = emojiEditTextHelper.LIZ();
                    if (iDuxEmojiServiceLIZ != null && iDuxEmojiServiceLIZ.LJ()) {
                        IDuxEmojiService iDuxEmojiServiceLIZ2 = emojiEditTextHelper.LIZ();
                        if (iDuxEmojiServiceLIZ2 != null) {
                            iDuxEmojiServiceLIZ2.LIZ(emojiEditTextHelper.LIZ, charSequence);
                            return;
                        }
                        return;
                    }
                    IDuxEmojiService iDuxEmojiServiceLIZ3 = emojiEditTextHelper.LIZ();
                    if (iDuxEmojiServiceLIZ3 != null) {
                        EmojiEditTextHelper emojiEditTextHelper3 = emojiEditTextHelper;
                        EmojiLoadCallbackImpl emojiLoadCallbackImpl = emojiEditTextHelper3.LIZJ;
                        if (emojiLoadCallbackImpl == null) {
                            emojiLoadCallbackImpl = new EmojiLoadCallbackImpl(emojiEditTextHelper3.LIZ, (C2233451CMy) null, 6);
                            emojiEditTextHelper3.LIZJ = emojiLoadCallbackImpl;
                        }
                        iDuxEmojiServiceLIZ3.LIZLLL(emojiLoadCallbackImpl);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final EmojiTextViewHelper emojiTextViewHelper = (EmojiTextViewHelper) aLambdaS878S0100000_47.l0;
        return new InputFilter() { // from class: X.1CMy
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                EmojiTextViewHelper emojiTextViewHelper2 = emojiTextViewHelper;
                if (emojiTextViewHelper2.LIZIZ && charSequence != null && !emojiTextViewHelper2.LIZ.isInEditMode()) {
                    IDuxEmojiService iDuxEmojiService = (IDuxEmojiService) emojiTextViewHelper.LIZJ.getValue();
                    if (iDuxEmojiService != null && iDuxEmojiService.LJ()) {
                        if (i != 0 || i2 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i, i2);
                        }
                        IDuxEmojiService iDuxEmojiService2 = (IDuxEmojiService) emojiTextViewHelper.LIZJ.getValue();
                        if (iDuxEmojiService2 != null) {
                            return iDuxEmojiService2.LIZ(emojiTextViewHelper.LIZ, charSequence);
                        }
                        return null;
                    }
                    IDuxEmojiService iDuxEmojiService3 = (IDuxEmojiService) emojiTextViewHelper.LIZJ.getValue();
                    if (iDuxEmojiService3 != null) {
                        EmojiTextViewHelper emojiTextViewHelper3 = emojiTextViewHelper;
                        EmojiLoadCallbackImpl emojiLoadCallbackImpl = emojiTextViewHelper3.LJ;
                        if (emojiLoadCallbackImpl == null) {
                            emojiLoadCallbackImpl = new EmojiLoadCallbackImpl(emojiTextViewHelper3.LIZ, emojiTextViewHelper3.LIZ(), 4);
                            emojiTextViewHelper3.LJ = emojiLoadCallbackImpl;
                        }
                        iDuxEmojiService3.LIZLLL(emojiLoadCallbackImpl);
                    }
                    return charSequence;
                }
                return charSequence;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((C2221441BqF) aLambdaS878S0100000_47.l0).LIZLLL.LIZLLL.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        final C2221321Bq3 c2221321Bq3 = (C2221321Bq3) ((Pair) aLambdaS878S0100000_47.l0).getSecond();
        return new InputStream(c2221321Bq3) { // from class: X.1Bq2
            public int a;
            public final C2221321Bq3 b;

            @Override // java.io.InputStream
            public final synchronized int available() {
                return this.b.d - this.a;
            }

            @Override // java.io.InputStream
            public final synchronized int read() {
                int iLJI;
                int i = this.a;
                C2221321Bq3 c2221321Bq32 = this.b;
                if (i < c2221321Bq32.d) {
                    this.a = i + 1;
                    iLJI = c2221321Bq32.LJI(i) & 255;
                } else {
                    iLJI = -1;
                }
                return iLJI;
            }

            {
                this.b = c2221321Bq3;
            }

            @Override // java.io.InputStream
            public final synchronized int read(byte[] bArr, int i, int i2) {
                if (bArr != null) {
                    if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
                        if (i2 == 0) {
                            return 0;
                        }
                        int iAvailable = available();
                        if (iAvailable <= 0) {
                            return -1;
                        }
                        int iMin = Math.min(i2, iAvailable);
                        C2221321Bq3 c2221321Bq32 = this.b;
                        int i3 = this.a;
                        c2221321Bq32.LIZLLL(i, i3, i3 + iMin, bArr);
                        this.a += iMin;
                        return iMin;
                    }
                    throw new IndexOutOfBoundsException();
                }
                throw new NullPointerException();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPipeline succeed (");
        sb.append((C1F2C) ((ALambdaS269S0300000_47) aLambdaS878S0100000_47.l0).l1);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPipeline succeed (");
        sb.append((C1F2C) ((ALambdaS272S0300000_50) aLambdaS878S0100000_47.l0).l1);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        int i;
        C2221461BqH meta$geckox_noasanRelease = ((GkFSFileInputStream) aLambdaS878S0100000_47.l0).getMeta$geckox_noasanRelease();
        if (meta$geckox_noasanRelease != null) {
            C2221501BqL c2221501BqL = meta$geckox_noasanRelease.LIZIZ;
            i = (int) (c2221501BqL.LIZIZ + c2221501BqL.LIZJ);
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpAppContext context = ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CallContainerApiHandler) aLambdaS878S0100000_47.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new com.minigame.merge.interactgame.cloud.AwemeCloudHelper(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new File(((PathService) ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).getContext().getService(PathService.class)).getCurrentContextTempDir(), "tma/downloadfile/").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (FileService) ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).getContext().getService(FileService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (PathService) ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).getContext().getService(PathService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpAppContext context = ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CreateCloudSocketTaskSyncApiHandler) aLambdaS878S0100000_47.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new com.minigame.merge.interactgame.cloud.AwemeCloudHelper(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Long.valueOf(((FileServiceImpl) aLambdaS878S0100000_47.l0).getUserDirLimitSize() - ((FileServiceImpl) aLambdaS878S0100000_47.l0).getSimilarUserDirLimitSize());
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Long.valueOf((long) (((FileServiceImpl) aLambdaS878S0100000_47.l0).getUserDirLimitSize() * 0.9d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        PadAndPcPlayViewModel padAndPcPlayViewModel = new PadAndPcPlayViewModel();
        DataCenter dataCenter = ((PadAndPcPlayLoader) aLambdaS878S0100000_47.l0).a.LIZ;
        padAndPcPlayViewModel.b = dataCenter;
        padAndPcPlayViewModel.f6239m.b = dataCenter;
        padAndPcPlayViewModel.n.b = dataCenter;
        return padAndPcPlayViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        TextView textView = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView);
        return ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        TextView textView = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView);
        return ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1C7R] */
    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ArrayList arrayList = new ArrayList();
        final RecommendGameView recommendGameView = (RecommendGameView) aLambdaS878S0100000_47.l0;
        return new C1C7O(arrayList, new C06UJ() { // from class: X.1C7R
            @Override // X.C06UJ
            public final void LIZ(View view, C492110JBm item, String recommendType, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(recommendType, "recommendType");
                C06UJ c06uj = recommendGameView.c;
                if (c06uj != null) {
                    c06uj.LIZ(view, item, recommendType, i);
                }
            }
        }, recommendGameView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).o5();
        C2218641Blj.LJFF(((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).g5();
        C2218641Blj.LJFF(((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT4 != null) {
            videoTranscodeHelperT4.LIZJ(true, true, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        View viewFindViewById = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id._2au_res_0x7f0ab82b);
        if (viewFindViewById != null) {
            return (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.m_a);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        JSONObject jSONObject = (JSONObject) ((NovelTranscodeResult) aLambdaS878S0100000_47.l0).LJFF.getValue();
        if (jSONObject != null) {
            return jSONObject.optString("method");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        JSONObject jSONObject = (JSONObject) ((NovelTranscodeResult) aLambdaS878S0100000_47.l0).LJFF.getValue();
        if (jSONObject != null) {
            return jSONObject.optString("url");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getMiscService().getFrequencyControlSetting(((AbsFrequencyControl) aLambdaS878S0100000_47.l0).LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        SurveyBannerHelper.LIZIZ.storeBoolean(((C1920030zxG) aLambdaS878S0100000_47.l0).LIZIZ(), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BulletCardView bulletCardView = ((LynxPayModalOnMainActivity.BulletViewModal) ((Map.Entry) aLambdaS878S0100000_47.l0).getValue()).LIZIZ;
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BulletCardView bulletCardView;
        LynxPayModalOnMainActivity.BulletViewModal bulletViewModalX3 = ((LynxPayModalOnMainActivity) aLambdaS878S0100000_47.l0).X3();
        if (bulletViewModalX3 != null && bulletViewModalX3.LIZ == null && (bulletCardView = bulletViewModalX3.LIZIZ) != null) {
            bulletCardView.release();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return SystemInfoUtil.getDeviceScores(((InteractDeviceInfoServiceImpl) aLambdaS878S0100000_47.l0).getMAppContext().getApplicationContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Object parent = ((View) ((SearchMixCorrectTools.OnOffsetChangedListener) aLambdaS878S0100000_47.l0).c.getValue()).getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new LayerDrawable(new Drawable[]{((ShapeButton) aLambdaS878S0100000_47.l0).getShadowRoundRectDrawable(), ((ShapeButton) aLambdaS878S0100000_47.l0).getNormalGradientDrawable()});
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (RemoteDebugManager) ((CpRequestServiceImpl) aLambdaS878S0100000_47.l0).getAppContext().getService(RemoteDebugManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("common=");
        sb.append(((C2383311IBi) aLambdaS878S0100000_47.l0).LIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Integer.valueOf(ViewConfiguration.get(((KSAdjustBar) aLambdaS878S0100000_47.l0).getContext()).getScaledMaximumFlingVelocity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        View view = new View(((ViewWindowSlideLayout) aLambdaS878S0100000_47.l0).getContext());
        view.setBackground(((ViewWindowSlideLayout) aLambdaS878S0100000_47.l0).genBackgroundMaskDrawable());
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((AwemeUserCardView) aLambdaS878S0100000_47.l0).changeFollowBtnStyle(false);
        ((AwemeUserCardView) aLambdaS878S0100000_47.l0).notifyDuplicatedCardsFollowStateChange();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        LivePreviewView livePreviewView = (LivePreviewView) aLambdaS878S0100000_47.l0;
        LivePreviewAwemeUserCardView livePreviewAwemeUserCardView = livePreviewView.awemeUserCardView;
        if (livePreviewAwemeUserCardView != null) {
            livePreviewAwemeUserCardView.addView(livePreviewView.makeAwemeUserModel());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (((EmbedController) aLambdaS878S0100000_47.l0).isVideoPaused()) {
            ((EmbedController) aLambdaS878S0100000_47.l0).setNeedInvalidateVideoAndPoster(true);
            ((EmbedController) aLambdaS878S0100000_47.l0).tryInvalidateVideoAndPoster();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (LoadStateManager) ((GetStrategosResponseApiHandler) aLambdaS878S0100000_47.l0).getContext().getService(LoadStateManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return (com.bytedance.bdp.appbase.service.protocol.device.DeviceService) ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).getAppContext().getService(com.bytedance.bdp.appbase.service.protocol.device.DeviceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        TextView textView = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView);
        return ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        TextView textView = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView);
        return ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return ((TitleBarService) ((PageFactory) aLambdaS878S0100000_47.l0).LIZ.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpAppContext context = ((CallContainerApiHandler) aLambdaS878S0100000_47.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new AwemeCloudHelper(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return new File(((PathService) ((CloudDownloadFileApiHandler) aLambdaS878S0100000_47.l0).LIZ.getService(PathService.class)).getCurrentContextTempDir(), "tma/downloadfile/").getAbsolutePath();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpAppContext context = ((CreateCloudSocketTaskSyncApiHandler) aLambdaS878S0100000_47.l0).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new AwemeCloudHelper(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS878S0100000_47.l0;
        checkFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(checkFollowAwemeStateApiHandler.getApiName(), "awemeId not exist", 21103, 3, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS878S0100000_47.l0;
        checkFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(checkFollowAwemeStateApiHandler.getApiName(), "aweme uid is null", 21101, 1, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS878S0100000_47.l0;
        checkFollowAwemeStateApiHandler.callbackData(AbsApiHandler.Companion.buildParamsIsRequired(checkFollowAwemeStateApiHandler.getApiName(), "awemeId"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        CheckFollowAwemeStateApiHandler checkFollowAwemeStateApiHandler = (CheckFollowAwemeStateApiHandler) aLambdaS878S0100000_47.l0;
        checkFollowAwemeStateApiHandler.callbackData(ApiCallbackData.Builder.createFail(checkFollowAwemeStateApiHandler.getApiName(), "awemeId not exist", 21103, 3, "D").build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2226751Byo c2226751Byo = ((C2226471ByM) aLambdaS878S0100000_47.l0).LJIIIIZZ;
        if (c2226751Byo != null) {
            BdpPool.postMain(new ALambdaS878S0100000_47(c2226751Byo, 67));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        IDuxEmojiService iDuxEmojiServiceLIZ = ((EmojiEditTextHelper) aLambdaS878S0100000_47.l0).LIZ();
        boolean z = false;
        if (iDuxEmojiServiceLIZ != null && iDuxEmojiServiceLIZ.LIZIZ()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$96(kotlin.jvm.internal.ALambdaS878S0100000_47 r1) {
        /*
            java.lang.Object r0 = r1.l0
            com.bytedance.dux.utils.EmojiTextViewHelper r0 = (com.bytedance.dux.utils.EmojiTextViewHelper) r0
            kotlin.Lazy r0 = r0.LIZJ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.dux.api.IDuxEmojiService r0 = (com.bytedance.dux.api.IDuxEmojiService) r0
            if (r0 == 0) goto L1a
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L1a
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS878S0100000_47.invoke$96(kotlin.jvm.internal.ALambdaS878S0100000_47):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ByteCastSinkWrapper byteCastSinkWrapper = (ByteCastSinkWrapper) aLambdaS878S0100000_47.l0;
        String str = byteCastSinkWrapper.LJIIIIZZ.LIZ;
        byteCastSinkWrapper.LJ("onDisconnect");
        ByteCastSinkWrapper byteCastSinkWrapper2 = (ByteCastSinkWrapper) aLambdaS878S0100000_47.l0;
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = byteCastSinkWrapper2.LJI.get(byteCastSinkWrapper2.LIZIZ);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC2213031Bcg> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(0, str, "remote");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BlockingTaskQueue blockingTaskQueue = (BlockingTaskQueue) aLambdaS878S0100000_47.l0;
        if (blockingTaskQueue.LJ) {
            return null;
        }
        blockingTaskQueue.LJ = true;
        ArrayList arrayList = new ArrayList();
        LayoutTaskV2 layoutTaskV2 = ((BlockingTaskQueue) aLambdaS878S0100000_47.l0).LIZ;
        if (layoutTaskV2 != null) {
            arrayList.add(layoutTaskV2);
        }
        LayoutTaskV2 layoutTaskV22 = ((BlockingTaskQueue) aLambdaS878S0100000_47.l0).LIZIZ;
        if (layoutTaskV22 == null) {
            return arrayList;
        }
        arrayList.add(layoutTaskV22);
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        MiniProgramAppService.DycloudConfig dycloudConfig = ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getWebsocketHost() != null && ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getWebsocketHost());
            sb.append("/api/ws/extension/");
            return StringBuilderCache.release(sb);
        }
        return "https://cloud-ws.douyin.com/api/ws/extension/";
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C1C1R c1c1r = ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).floatActivityInfo;
        if (c1c1r != null) {
            ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).createActivityDurationDownTimer(c1c1r.LJFF * 1000);
        }
        CountDownTimer countDownTimer = ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).activityDurationTimer;
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
            countDownTimer.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((UserInfoManager) ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).context.getService(UserInfoManager.class)).requestLoginHostClient(((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).context.getCurrentActivity(), ((GameGiftNewServiceImpl) aLambdaS878S0100000_47.l0).getMLoginListener(), null, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        IGameTTLivePlayer iGameTTLivePlayerCreateLivePlayer = ((BdpGameLivePlayerService) BdpManager.getInst().getService(BdpGameLivePlayerService.class)).createLivePlayer(((LivePlayer) aLambdaS878S0100000_47.l0).getMContext());
        if (iGameTTLivePlayerCreateLivePlayer != null) {
            return iGameTTLivePlayerCreateLivePlayer;
        }
        throw new RuntimeException("feature is not supported in app");
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS878S0100000_47 aLambdaS878S0100000_47) throws Resources.NotFoundException {
        TextView textView = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView);
        Drawable drawable = textView.getResources().getDrawable(R.drawable.__res_0x7f08487e);
        TextView textView2 = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView2);
        textView2.getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(32.0f);
        drawable.setBounds(new Rect(0, 0, iLIZIZ, iLIZIZ));
        return drawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS878S0100000_47 aLambdaS878S0100000_47) throws Resources.NotFoundException {
        TextView textView = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView);
        Drawable drawable = textView.getResources().getDrawable(R.drawable.__res_0x7f084881);
        TextView textView2 = ((C1CAR) aLambdaS878S0100000_47.l0).p;
        Intrinsics.checkNotNull(textView2);
        textView2.getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(32.0f);
        drawable.setBounds(new Rect(0, 0, iLIZIZ, iLIZIZ));
        return drawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2218641Blj.LJIIJ(((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIIZ);
        if (!((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).r4().isLogin()) {
            final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
            AccountProxyService.showLogin(searchSynthesisBulletActivity, "search", "search_", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Blx
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    searchSynthesisBulletActivity.E4();
                }
            });
        } else {
            ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).E4();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2218641Blj.LJIIJ(((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIIZ);
        if (!((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).r4().isLogin()) {
            final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
            AccountProxyService.showLogin(searchSynthesisBulletActivity, "search", "search_", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Bly
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    searchSynthesisBulletActivity.B4();
                }
            });
        } else {
            ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).B4();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (((Boolean) VideoTranscodeExperiment.LIZ.getValue()).booleanValue()) {
            View viewFindViewById = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).findViewById(R.id.but);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewGroup rootLayout = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).getRootLayout();
            SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
            return new VideoTranscodeHelper((BulletContainerView) viewFindViewById, rootLayout, searchSynthesisBulletActivity, searchSynthesisBulletActivity.getBulletContext());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJFF) {
            VideoPreTranscodeHelperOpt.JsExecutionTask jsExecutionTask = (VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0;
            String str = jsExecutionTask.a;
            String str2 = jsExecutionTask.d.LIZJ;
            String str3 = ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJII;
            VideoPreTranscodeHelperOpt.JsExecutionTask jsExecutionTask2 = (VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0;
            long j = jsExecutionTask2.b;
            VideoPreTranscodeHelper.LIZJ.put(str, new C2217821BkP(str2, jsExecutionTask2.d.LIZIZ, j, System.currentTimeMillis(), false, str3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        int i;
        try {
            C2217191BjO c2217191BjO = (C2217191BjO) new GsonBuilder().create().fromJson(((NovelTranscodeResult) aLambdaS878S0100000_47.l0).LIZJ(), C2217191BjO.class);
            if (c2217191BjO != null) {
                NovelTranscodeResult novelTranscodeResult = (NovelTranscodeResult) aLambdaS878S0100000_47.l0;
                novelTranscodeResult.LIZJ();
                if (novelTranscodeResult.LIZIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                c2217191BjO.LJ(i);
                return c2217191BjO;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.NovelTranscodeResult$_novelData$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        JSONObject jSONObjectOptJSONObject;
        NovelTranscodeResult novelTranscodeResult = (NovelTranscodeResult) aLambdaS878S0100000_47.l0;
        if (novelTranscodeResult.LIZIZ) {
            JSONObject jSONObject = (JSONObject) novelTranscodeResult.LIZJ.getValue();
            if (jSONObject != null) {
                return jSONObject.optString("result");
            }
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) novelTranscodeResult.LIZJ.getValue();
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
            return jSONObjectOptJSONObject.optString("result");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        JSONObject jSONObjectOptJSONObject;
        NovelTranscodeResult novelTranscodeResult = (NovelTranscodeResult) aLambdaS878S0100000_47.l0;
        if (novelTranscodeResult.LIZIZ) {
            JSONObject jSONObject = (JSONObject) novelTranscodeResult.LIZJ.getValue();
            if (jSONObject != null) {
                return jSONObject.optString("webviewType");
            }
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) novelTranscodeResult.LIZJ.getValue();
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
            return jSONObjectOptJSONObject.optString("webviewType");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        long jOptLong;
        double deviceOverall = ((com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer) aLambdaS878S0100000_47.l0).getDeviceOverall();
        if (deviceOverall >= 8.0d) {
            jOptLong = 1200;
        } else if (deviceOverall >= 6.5d) {
            jOptLong = 1500;
        } else {
            jOptLong = 2000;
        }
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_launch_task");
        if (settings != null) {
            jOptLong = settings.optLong("delay_millis", jOptLong);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        long jOptLong;
        JSONObject delayTaskTimeoutJo = BdpNetOptAb.INSTANCE.getDelayTaskTimeoutJo();
        if (delayTaskTimeoutJo == null) {
            return 5000L;
        }
        double deviceOverall = ((com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer) aLambdaS878S0100000_47.l0).getDeviceOverall();
        if (deviceOverall >= 8.0d) {
            jOptLong = delayTaskTimeoutJo.optLong("high", 5000L);
        } else if (deviceOverall >= 6.5d) {
            jOptLong = delayTaskTimeoutJo.optLong("mid", 5000L);
        } else {
            jOptLong = delayTaskTimeoutJo.optLong("low", 5000L);
        }
        return Long.valueOf(jOptLong);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        VoiceInputDialog voiceInputDialog = (VoiceInputDialog) aLambdaS878S0100000_47.l0;
        VoiceInputDialog.playAnim$default(voiceInputDialog, (LottieAnimationView) voiceInputDialog.findViewById(R.id.r_h), false, 2, null);
        UiExtKt.LJJIFFI(((VoiceInputDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.bve), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        VoiceInputDialog voiceInputDialog = (VoiceInputDialog) aLambdaS878S0100000_47.l0;
        VoiceInputDialog.playAnim$default(voiceInputDialog, (LottieAnimationView) voiceInputDialog.findViewById(R.id.r_h), false, 2, null);
        UiExtKt.LJJIFFI(((VoiceInputDialog) aLambdaS878S0100000_47.l0).findViewById(R.id.bve), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Paint paint = new Paint();
        KSAdjustBar kSAdjustBar = (KSAdjustBar) aLambdaS878S0100000_47.l0;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5C000000"));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(kSAdjustBar.l.LIZ);
        paint.setMaskFilter(new BlurMaskFilter(DuxUnitExtensionKt.LJ(2), BlurMaskFilter.Blur.OUTER));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpLogger.e("AwemeUserCardController", "getFollowState failed, user not found");
        ((AwemeUserCardController) aLambdaS878S0100000_47.l0).awemeUserCardView.getEventSubscriber().onEvent(new AwemeUserCardEvents.OnErrorEvent(23, "awemeId not exist", "D"));
        ((AwemeUserCardController) aLambdaS878S0100000_47.l0).awemeUserCardView.onFetchDataFailed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ImageView btnClose = ((LivePreviewAwemeUserCardView) aLambdaS878S0100000_47.l0).getBtnClose();
        final LivePreviewAwemeUserCardView livePreviewAwemeUserCardView = (LivePreviewAwemeUserCardView) aLambdaS878S0100000_47.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnClose, new View.OnClickListener() { // from class: com.tt.miniapp.component.awemeuser.LivePreviewAwemeUserCardView$setUpUserData$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1__onClick$___twin___(View view) {
                ViewPropertyAnimator duration = livePreviewAwemeUserCardView.getFollowPanelLayout().animate().alpha(0.0f).setDuration(300L);
                final LivePreviewAwemeUserCardView livePreviewAwemeUserCardView2 = livePreviewAwemeUserCardView;
                duration.withEndAction(new Runnable() { // from class: com.tt.miniapp.component.awemeuser.LivePreviewAwemeUserCardView$setUpUserData$1$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        livePreviewAwemeUserCardView2.getEventSubscriber().onEvent(new AwemeUserCardEvents.OnClose());
                    }
                }).start();
                livePreviewAwemeUserCardView.getReporter().reportCardClick(livePreviewAwemeUserCardView.isFixed(), "close");
                livePreviewAwemeUserCardView.getReporter().reportCardClickResult(livePreviewAwemeUserCardView.isFixed(), "close", "close");
            }

            public static void com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePreviewAwemeUserCardView$setUpUserData$1$1 livePreviewAwemeUserCardView$setUpUserData$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewAwemeUserCardView$setUpUserData$1$1, view);
                } else {
                    OperateMonitor.onClick(view, livePreviewAwemeUserCardView$setUpUserData$1$1.getClass().getName());
                    com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePreviewAwemeUserCardView$setUpUserData$1$1, view);
                }
            }

            public static void com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePreviewAwemeUserCardView$setUpUserData$1$1 livePreviewAwemeUserCardView$setUpUserData$1$1, View view) {
                String simpleName;
                livePreviewAwemeUserCardView$setUpUserData$1$1.com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(livePreviewAwemeUserCardView$setUpUserData$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.awemeuser.LivePreviewAwemeUserCardView$setUpUserData$1$1", "com_tt_miniapp_component_awemeuser_LivePreviewAwemeUserCardView$setUpUserData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((LivePreviewAwemeUserCardView) aLambdaS878S0100000_47.l0).getEventSubscriber().onEvent(new AwemeUserCardEvents.OnUserDataReady());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C1C4Z c1c4z = ((MiniAppCookieStore) aLambdaS878S0100000_47.l0).LIZ;
        c1c4z.getClass();
        BdpLogger.i("MiniAppCookieDao", "delete from cookies");
        c1c4z.transaction(new ALambdaS70S1000000_19("delete from cookies", 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        File prefetchFolderByAppId = PrefetchFileUtil.INSTANCE.getPrefetchFolderByAppId(((PrefetchRuleList) aLambdaS878S0100000_47.l0).getAppId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PrefetchRuleList) aLambdaS878S0100000_47.l0).getMd5());
        sb.append(".prefetch");
        return new File(prefetchFolderByAppId, StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        File prefetchFolderByAppId = PrefetchFileUtil.INSTANCE.getPrefetchFolderByAppId(((PrefetchRuleList) aLambdaS878S0100000_47.l0).getAppId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((PrefetchRuleList) aLambdaS878S0100000_47.l0).getMd5());
        sb.append(".prefetch.tmp");
        return new File(prefetchFolderByAppId, StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS878S0100000_47 aLambdaS878S0100000_47) throws Resources.NotFoundException {
        TextView textView = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView);
        Drawable drawable = textView.getResources().getDrawable(R.drawable.__res_0x7f08471f);
        TextView textView2 = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView2);
        int iDip2Px = (int) UIUtils.dip2Px(textView2.getContext(), 32.0f);
        drawable.setBounds(new Rect(0, 0, iDip2Px, iDip2Px));
        return drawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS878S0100000_47 aLambdaS878S0100000_47) throws Resources.NotFoundException {
        TextView textView = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView);
        Drawable drawable = textView.getResources().getDrawable(R.drawable.__res_0x7f084722);
        TextView textView2 = ((VideoGesturePlugin) aLambdaS878S0100000_47.l0).progressTv;
        Intrinsics.checkNotNull(textView2);
        int iDip2Px = (int) UIUtils.dip2Px(textView2.getContext(), 32.0f);
        drawable.setBounds(new Rect(0, 0, iDip2Px, iDip2Px));
        return drawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((LoadingReaderPage) aLambdaS878S0100000_47.l0).getListener().LJII(((LoadingReaderPage) aLambdaS878S0100000_47.l0).getContentId(), ((LoadingReaderPage) aLambdaS878S0100000_47.l0).getViewType(), ReaderEventListener.ViewState.ErrorPageShow, null, null, null, false, null, null, null);
        ((LoadingReaderPage) aLambdaS878S0100000_47.l0).h.setVisibility(4);
        ((LoadingReaderPage) aLambdaS878S0100000_47.l0).i.setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        MiniProgramAppService.DycloudConfig dycloudConfig = ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getWebsocketHost() != null && ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getWebsocketHost());
            sb.append("/api/ws/extension/");
            return StringBuilderCache.release(sb);
        }
        return "https://cloud-ws.douyin.com/api/ws/extension/";
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2220261BoL c2220261BoL = LiveSchemaInfo.Host.Companion;
        String host = ((LiveSchemaInfo) aLambdaS878S0100000_47.l0).a.getHost();
        c2220261BoL.getClass();
        for (LiveSchemaInfo.Host host2 : LiveSchemaInfo.Host.values()) {
            if (StringsKt__StringsJVMKt.equals(host2.getValue(), host, true)) {
                return host2;
            }
        }
        return LiveSchemaInfo.Host.MICROAPP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Integer.valueOf(SettingsDAO.getInt(((RequestSchemaPaymentApiHandler) aLambdaS878S0100000_47.l0).LIZ.getApplicationContext(), 5, Settings.BDP_PAYMENT_CONFIG, Settings.BdpPaymentConfig.BDP_WX_PAYMENT_TIMEOUT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        return Integer.valueOf(SettingsDAO.getInt(((RequestWXH5PaymentApiHandler) aLambdaS878S0100000_47.l0).LIZ.getApplicationContext(), 5, Settings.BDP_PAYMENT_CONFIG, Settings.BdpPaymentConfig.BDP_WXH5_PAYMENT_TIMEOUT));
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        for (WeakReference<BdpToast> weakReference : ((ToastManager) aLambdaS878S0100000_47.l0).toasts.values()) {
            BdpLogger.d("ToastManager", "videoAd close, toast in foreground");
            BdpToast bdpToast = weakReference.get();
            if (bdpToast != null) {
                bdpToast.onForeground();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        for (WeakReference<BdpToast> weakReference : ((ToastManager) aLambdaS878S0100000_47.l0).toasts.values()) {
            BdpLogger.d("ToastManager", "videoAd show, toast in background");
            BdpToast bdpToast = weakReference.get();
            if (bdpToast != null) {
                bdpToast.onBackground();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2220231BoI c2220231BoI = LiveSchemaInfo.Host.Companion;
        String host = ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).q.getHost();
        c2220231BoI.getClass();
        for (LiveSchemaInfo.Host host2 : LiveSchemaInfo.Host.values()) {
            if (StringsKt__StringsJVMKt.equals(host2.getValue(), host, true)) {
                return host2;
            }
        }
        return LiveSchemaInfo.Host.MICROAPP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        C2220271BoM c2220271BoM = LiveSchemaInfo.LaunchMode.Companion;
        String customField = ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).getCustomField("launch_mode");
        c2220271BoM.getClass();
        for (LiveSchemaInfo.LaunchMode launchMode : LiveSchemaInfo.LaunchMode.values()) {
            if (StringsKt__StringsJVMKt.equals(launchMode.getMode(), customField, true)) {
                return launchMode;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        List<String> listSplit;
        String str = (String) ((com.bytedance.android.interact_game.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).d.getValue();
        if (str != null && (listSplit = new Regex("\\?").split(str, 0)) != null) {
            return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit, 1);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (TextUtils.isEmpty(((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).q.getScheme())) {
            return "sslocal";
        }
        String scheme = ((com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo) aLambdaS878S0100000_47.l0).q.getScheme();
        if (scheme != null) {
            return scheme;
        }
        Intrinsics.throwNpe();
        return scheme;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (!TextUtils.isEmpty(((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).taskName) && DebugUtil.DEBUGLOG) {
            BdpLogger.d("LaunchTaskOptimizer", "invoke task", ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).taskName, "after", Long.valueOf(System.currentTimeMillis() - ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).getStartTime()), "ms");
        }
        ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).action();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        FestivalGuideEventHelper.mpAwemeLoginEvent(Boolean.valueOf(((FestivalGuideHelper) aLambdaS878S0100000_47.l0).getContext().getAppInfo().isGame()), ((FestivalGuideHelper) aLambdaS878S0100000_47.l0).getContext().getAppInfo().getAppId(), "hover_button");
        ((UserInfoManager) ((FestivalGuideHelper) aLambdaS878S0100000_47.l0).getContext().getService(UserInfoManager.class)).requestLoginHostClient(((FestivalGuideHelper) aLambdaS878S0100000_47.l0).getContext().getCurrentActivity(), ((FestivalGuideHelper) aLambdaS878S0100000_47.l0).getMLoginListener(), null, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (((C2235891CWi) aLambdaS878S0100000_47.l0).b) {
            int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061ebd);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3161823");
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862d5);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862d6);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI2, "getDrawable(...)");
            return new C2235931CWm(iLJ, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3, drawableLJIIJJI, drawableLJIIJJI2);
        }
        return new C2235931CWm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (((AnnouncementTimeSelectWidget) aLambdaS878S0100000_47.l0).b) {
            int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061ebd);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3161823");
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862d5);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862d6);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI2, "getDrawable(...)");
            return new C2235941CWn(iLJ, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3, drawableLJIIJJI, drawableLJIIJJI2);
        }
        return new C2235941CWn(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String strRelease;
        MiniProgramAppService.DycloudConfig dycloudConfig = ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getCallContainerHost() != null && ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getCallContainerHost());
            sb.append("/api/gateway/service/v1/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "https://dycloud.volces.com/api/gateway/service/v1/";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callContainer url = ");
        sb2.append(strRelease);
        BdpLogger.i("AwemeCloudHelper", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String strRelease;
        MiniProgramAppService.DycloudConfig dycloudConfig = ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getWebsocketHost() != null && ((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ws://");
            sb.append(((com.minigame.merge.interactgame.cloud.AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getWebsocketHost());
            sb.append("/ws/connect/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "wss://cloud-ws.douyin.com/ws/connect/";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("connectContainer url = ");
        sb2.append(strRelease);
        BdpLogger.i("AwemeCloudHelper", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        double dOptDouble;
        double dOptDouble2;
        double dOptDouble3;
        ((TmgDeviceInfoServiceImpl) aLambdaS878S0100000_47.l0).getMAppContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_DEVICE_SCORES);
        double dOptDouble4 = 0.0d;
        if (jSONObjectLIZLLL != null) {
            if (!"0".equals(jSONObjectLIZLLL.optString("cpu", "0"))) {
                dOptDouble = jSONObjectLIZLLL.optDouble("cpu", 0.0d);
            } else {
                dOptDouble = 0.0d;
            }
            if (!"0".equals(jSONObjectLIZLLL.optString("gpu", "0"))) {
                dOptDouble2 = jSONObjectLIZLLL.optDouble("gpu", 0.0d);
            } else {
                dOptDouble2 = 0.0d;
            }
            if (!"0".equals(jSONObjectLIZLLL.optString("memory", "0"))) {
                dOptDouble3 = jSONObjectLIZLLL.optDouble("memory", 0.0d);
            } else {
                dOptDouble3 = 0.0d;
            }
            if (!"0".equals(jSONObjectLIZLLL.optString("overall", "0"))) {
                dOptDouble4 = jSONObjectLIZLLL.optDouble("overall", 0.0d);
            }
        } else {
            dOptDouble = 0.0d;
            dOptDouble2 = 0.0d;
            dOptDouble3 = 0.0d;
        }
        return new RealtimeDeviceInfo.DeviceScore(dOptDouble, dOptDouble2, dOptDouble3, dOptDouble4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        LynxPangleAdFeedView lynxPangleAdFeedView = (LynxPangleAdFeedView) aLambdaS878S0100000_47.l0;
        if (lynxPangleAdFeedView.mounted) {
            TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(lynxPangleAdFeedView.mContext);
            AdSlot.Builder builder = new AdSlot.Builder();
            String str = lynxPangleAdFeedView.codeId;
            Intrinsics.checkNotNull(str);
            builder.setCodeId(str);
            builder.setSupportDeepLink(true);
            builder.setAdCount(1);
            Integer num = lynxPangleAdFeedView.adWidth;
            Intrinsics.checkNotNull(num);
            float fIntValue = num.intValue();
            Intrinsics.checkNotNull(lynxPangleAdFeedView.adHeight);
            builder.setExpressViewAcceptedSize(fIntValue, r0.intValue());
            builder.setAdLoadType(TTAdLoadType.LOAD);
            tTAdNativeCreateAdNative.loadNativeExpressAd(builder.build(), lynxPangleAdFeedView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        TypedDataDispatcher typedDataDispatcher = (TypedDataDispatcher) aLambdaS878S0100000_47.l0;
        typedDataDispatcher.LIZIZ = false;
        Set<Map.Entry<TypedDataDispatcher.DataType, List<Object>>> setEntrySet = typedDataDispatcher.LIZLLL.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "mTypedPendingDataList.entries");
        TypedDataDispatcher typedDataDispatcher2 = (TypedDataDispatcher) aLambdaS878S0100000_47.l0;
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            List list = (List) entry.getValue();
            if (list != null) {
                for (Object obj : list) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                    typedDataDispatcher2.LIZJ((TypedDataDispatcher.DataType) key, obj);
                }
            }
        }
        ((TypedDataDispatcher) aLambdaS878S0100000_47.l0).LIZLLL.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Boolean boolValueOf;
        VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT4 != null) {
            videoTranscodeHelperT4.LIZJ(true, false, false);
        }
        VideoTranscodeHelper videoTranscodeHelperT42 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT42 != null) {
            videoTranscodeHelperT42.LJIL = true;
        }
        C2218321BlD c2218321BlD = SearchSynthesisBulletActivity.D;
        String str = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSynthesisBulletActivity showVideoTranscodeSuccessToast: tempTranscodeOff=");
        VideoTranscodeHelper videoTranscodeHelperT43 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT43 != null) {
            boolValueOf = Boolean.valueOf(videoTranscodeHelperT43.LJIL);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(str, strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJ = true;
        ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJI = 4;
        if (((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJFF && Intrinsics.areEqual(((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJII, "play")) {
            ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJI = 5;
        }
        ((VideoPreTranscodeHelperOpt.JsExecutionTask) aLambdaS878S0100000_47.l0).d.LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        List<String> list = ((LoadStrategy) aLambdaS878S0100000_47.l0).LIZIZ;
        if (list != null && !list.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LoadStrategy loadStrategy = (LoadStrategy) aLambdaS878S0100000_47.l0;
            String str = C2213251Bd2.LIZ;
            linkedHashSet.addAll(C2213251Bd2.LIZJ(loadStrategy.LIZ));
            Iterator<T> it = loadStrategy.LIZIZ.iterator();
            while (it.hasNext()) {
                linkedHashSet.addAll(C2213251Bd2.LIZJ((String) it.next()));
            }
            return CollectionsKt___CollectionsKt.toList(linkedHashSet);
        }
        String str2 = C2213251Bd2.LIZ;
        return C2213251Bd2.LIZJ(((LoadStrategy) aLambdaS878S0100000_47.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        if (!TextUtils.isEmpty(((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).a) && DebugUtil.DEBUGLOG) {
            BdpLogger.d("LaunchTaskOptimizer", "invoke task", ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).a, "after", Long.valueOf(System.currentTimeMillis() - ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).d), "ms");
        }
        ((LaunchTaskOptimizer.InvokeOnceTask) aLambdaS878S0100000_47.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String str;
        if (BdpDynamicContainerSettingsHelper.INSTANCE.enableFrontStrategosResponse()) {
            BdpLogger.d("DynamicContainerOptimizer", "triggerStrategos");
            MetaInfo metaInfo = ((BdpAppContext) aLambdaS878S0100000_47.l0).getAppInfo().getMetaInfo();
            String version = null;
            if (metaInfo != null) {
                str = metaInfo.appId;
                TrustExtra trustExtra = metaInfo.trustExtra();
                if (trustExtra != null) {
                    version = trustExtra.getVersion();
                }
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                BdpLogger.d("DynamicContainerOptimizer", "appId is empty");
            } else {
                BdpTrustUITextConfigV3Helper bdpTrustUITextConfigV3Helper = BdpTrustUITextConfigV3Helper.INSTANCE;
                boolean zForceRequest = bdpTrustUITextConfigV3Helper.forceRequest((BdpAppContext) aLambdaS878S0100000_47.l0, version);
                if (TextUtils.isEmpty(version)) {
                    if (!zForceRequest) {
                        BdpLogger.d("DynamicContainerOptimizer", "not forceRequest");
                    } else {
                        version = "";
                        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS878S0100000_47.l0;
                        Intrinsics.checkNotNull(str);
                        Intrinsics.checkNotNull(version);
                        bdpTrustUITextConfigV3Helper.getTaskTemplates(bdpAppContext, "DynamicContainerOptimizer", zForceRequest, str, version, new BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener() { // from class: X.18Sb
                            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                            public final void sendStage(String stage) {
                                Intrinsics.checkNotNullParameter(stage, "stage");
                            }

                            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                            public final void success(ArrayList<C1C0C> arrayList, ArrayList<String> arrayList2) {
                                BdpLogger.d("DynamicContainerOptimizer", "getTaskTemplates success");
                            }

                            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                            public final void fail(Integer num, String str2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getTaskTemplates fail errCode=");
                                sb.append(num);
                                sb.append(" msg=");
                                sb.append(str2);
                                BdpLogger.d("DynamicContainerOptimizer", StringBuilderCache.release(sb));
                            }
                        });
                    }
                } else {
                    BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS878S0100000_47.l0;
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(version);
                    bdpTrustUITextConfigV3Helper.getTaskTemplates(bdpAppContext2, "DynamicContainerOptimizer", zForceRequest, str, version, new BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener() { // from class: X.18Sb
                        @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                        public final void sendStage(String stage) {
                            Intrinsics.checkNotNullParameter(stage, "stage");
                        }

                        @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                        public final void success(ArrayList<C1C0C> arrayList, ArrayList<String> arrayList2) {
                            BdpLogger.d("DynamicContainerOptimizer", "getTaskTemplates success");
                        }

                        @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
                        public final void fail(Integer num, String str2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getTaskTemplates fail errCode=");
                            sb.append(num);
                            sb.append(" msg=");
                            sb.append(str2);
                            BdpLogger.d("DynamicContainerOptimizer", StringBuilderCache.release(sb));
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ViewGroup viewGroup;
        if (((CardView) aLambdaS878S0100000_47.l0).getParent() == null) {
            final CardView cardView = (CardView) aLambdaS878S0100000_47.l0;
            if (!cardView.f) {
                IBulletLifeCycle iBulletLifeCycle = cardView.d;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onClose();
                }
                cardView.release();
            } else {
                cardView.f = false;
                TimonTransmit.android_view_View_post(cardView, new Runnable() { // from class: X.1Byr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        cardView.LJJ();
                    }
                });
            }
        } else {
            ViewParent parent = ((CardView) aLambdaS878S0100000_47.l0).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (CardView) aLambdaS878S0100000_47.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BdpLogger.d("AdContentReaderPage", "flowAdMaxForceStayMills");
        AdContentReaderPage adContentReaderPage = (AdContentReaderPage) aLambdaS878S0100000_47.l0;
        if (!adContentReaderPage.p) {
            adContentReaderPage.p = true;
            adContentReaderPage.getListener().LJII(((AdContentReaderPage) aLambdaS878S0100000_47.l0).getContentId(), ((AdContentReaderPage) aLambdaS878S0100000_47.l0).getViewType(), ReaderEventListener.ViewState.Resume, "flowAd", ((AdContentReaderPage) aLambdaS878S0100000_47.l0).getPageElement(), null, false, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ViewGroup viewGroup;
        Sequence<View> children;
        View view;
        Pair pair;
        View view2 = ((AdContentReaderPage) aLambdaS878S0100000_47.l0).getAdResult().getView();
        if (!(view2 instanceof ViewGroup) || (viewGroup = (ViewGroup) view2) == null || (children = ViewGroupKt.getChildren(viewGroup)) == null || (view = (View) SequencesKt___SequencesKt.firstOrNull(children)) == null || (pair = TuplesKt.to(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()))) == null) {
            return TuplesKt.to(Integer.valueOf(((AdContentReaderPage) aLambdaS878S0100000_47.l0).getWidth() / 2), Integer.valueOf(((AdContentReaderPage) aLambdaS878S0100000_47.l0).getHeight() / 2));
        }
        return pair;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String strRelease;
        MiniProgramAppService.DycloudConfig dycloudConfig = ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getCallContainerHost() != null && ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getCallContainerHost());
            sb.append("/api/gateway/service/v1/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "https://dycloud.volces.com/api/gateway/service/v1/";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callContainer url = ");
        sb2.append(strRelease);
        BdpLogger.i("AwemeCloudHelper", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        String strRelease;
        MiniProgramAppService.DycloudConfig dycloudConfig = ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ;
        if (dycloudConfig != null && dycloudConfig.getWebsocketHost() != null && ((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ws://");
            sb.append(((AwemeCloudHelper) aLambdaS878S0100000_47.l0).LIZ.getWebsocketHost());
            sb.append("/ws/connect/");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "wss://cloud-ws.douyin.com/ws/connect/";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("connectContainer url = ");
        sb2.append(strRelease);
        BdpLogger.i("AwemeCloudHelper", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        com.bytedance.bdp.app.minigame.lynx.service.BulletContextService bulletContextService = (com.bytedance.bdp.app.minigame.lynx.service.BulletContextService) aLambdaS878S0100000_47.l0;
        for (Map.Entry<String, C2226471ByM> entry : bulletContextService.containerIdMap.entrySet()) {
            String str = entry.getValue().LIZLLL;
            if (Intrinsics.areEqual(str, ContainerType.LYNX_CARD.getValue())) {
                entry.getValue().getClass();
            } else if (Intrinsics.areEqual(str, ContainerType.LYNX_POPUP.getValue())) {
                String str2 = bulletContextService.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need release containerId=");
                sb.append(entry.getKey());
                sb.append(", but not");
                BdpLogger.i(str2, StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        ViewGroup viewGroup;
        if (((C2226751Byo) aLambdaS878S0100000_47.l0).getParent() == null) {
            final C2226751Byo c2226751Byo = (C2226751Byo) aLambdaS878S0100000_47.l0;
            if (!c2226751Byo.f) {
                IBulletLifeCycle iBulletLifeCycle = c2226751Byo.d;
                if (iBulletLifeCycle != null) {
                    iBulletLifeCycle.onClose();
                }
                c2226751Byo.release();
            } else {
                c2226751Byo.f = false;
                TimonTransmit.android_view_View_post(c2226751Byo, new Runnable() { // from class: X.1ByI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2226751Byo c2226751Byo2 = c2226751Byo;
                        c2226751Byo2.getClass();
                        BdpPool.postMain(new ALambdaS878S0100000_47(c2226751Byo2, 67));
                    }
                });
            }
        } else {
            ViewParent parent = ((C2226751Byo) aLambdaS878S0100000_47.l0).getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (C2226751Byo) aLambdaS878S0100000_47.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        WebView webView;
        IKitViewService kitView;
        BulletContainerView bulletContainerView = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).getBulletContainerView();
        View viewRealView = null;
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        JSONObject jSONObject = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIIZ;
        if (jSONObject != null) {
            TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
            transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
            transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
            transcodeMoreOptionsItemClickEvent.LJJI(C2218641Blj.LIZ(jSONObject));
            transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "re_page");
            transcodeMoreOptionsItemClickEvent.post();
        }
        VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT4 != null) {
            videoTranscodeHelperT4.LJII("refresh");
        }
        VideoTranscodeHelper videoTranscodeHelperT42 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).t4();
        if (videoTranscodeHelperT42 != null) {
            videoTranscodeHelperT42.LJIIZILJ.LIZ();
            videoTranscodeHelperT42.LIZJ.showLoadingView();
            videoTranscodeHelperT42.LJIIL();
        }
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        String str = c2218281Bl9.LJ;
        if (str != null) {
            searchSynthesisBulletActivity.e.getClass();
            C2218291BlA.LJIIIIZZ(c2218281Bl9, str, "refresh_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        WebView webView;
        IKitViewService kitView;
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIL = true;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        c2218281Bl9.LJIILL = false;
        c2218281Bl9.LJIJJLI = true;
        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        C2218311BlC.LJIIIIZZ(curUserId, false);
        String curUserId2 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJI(curUserId2, false);
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).l5();
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
            searchNovelHelperO4.LJIIJ(searchSynthesisBulletActivity2, searchSynthesisBulletActivity2.k);
            searchNovelHelperO4.LJ = "no_init";
        }
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        C2218281Bl9 c2218281Bl92 = searchSynthesisBulletActivity3.d;
        View viewRealView = null;
        c2218281Bl92.LJIJI = null;
        c2218281Bl92.LJIILJJIL = false;
        BulletContainerView bulletContainerView = searchSynthesisBulletActivity3.getBulletContainerView();
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        transcodeDialog.getClass();
        TranscodeDialog.LIZLLL(searchSynthesisBulletActivity4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        WebView webView;
        IKitViewService kitView;
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).d.LJIIL = true;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        c2218281Bl9.LJIILL = false;
        c2218281Bl9.LJIJJLI = true;
        String curUserId = searchSynthesisBulletActivity.r4().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        C2218311BlC.LJIIIIZZ(curUserId, false);
        String curUserId2 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).r4().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
        C2218311BlC.LJI(curUserId2, false);
        ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).l5();
        SearchNovelHelper searchNovelHelperO4 = ((SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0).o4();
        if (searchNovelHelperO4 != null) {
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
            searchNovelHelperO4.LJIIJ(searchSynthesisBulletActivity2, searchSynthesisBulletActivity2.k);
            searchNovelHelperO4.LJ = "no_init";
        }
        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        C2218281Bl9 c2218281Bl92 = searchSynthesisBulletActivity3.d;
        View viewRealView = null;
        c2218281Bl92.LJIJI = null;
        c2218281Bl92.LJIILJJIL = false;
        BulletContainerView bulletContainerView = searchSynthesisBulletActivity3.getBulletContainerView();
        if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
            viewRealView = kitView.realView();
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            webView.reload();
        }
        TranscodeDialog transcodeDialog = TranscodeDialog.LIZ;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = (SearchSynthesisBulletActivity) aLambdaS878S0100000_47.l0;
        transcodeDialog.getClass();
        TranscodeDialog.LIZLLL(searchSynthesisBulletActivity4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        SideBarRevisitAnimGuideHandler sideBarRevisitAnimGuideHandler;
        Bitmap snapshotBitmap;
        String absolutePath;
        if (RevisitGuideUtilV2.INSTANCE.getBdpSidebarAnimGuideImageOpt() == 1) {
            BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
            String icon = ((SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).appContext.getAppInfo().getIcon();
            String appId = ((SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            bdpAwemeService.showAwemeSideBarAnimGuide("", icon, appId, AFLambdaS406S0000000_47.get$arr$(12));
        } else {
            Activity currentActivity = ((SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).appContext.getCurrentActivity();
            if (currentActivity != null && ((snapshotBitmap = (sideBarRevisitAnimGuideHandler = (SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).tmpBitmap) != null || (snapshotBitmap = sideBarRevisitAnimGuideHandler.getSnapshotBitmap()) != null)) {
                File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile(currentActivity, SnapshotManager.compressSnapshotWithQuality(snapshotBitmap, 60));
                BdpAwemeService bdpAwemeService2 = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
                if (fileSaveSnapshotFile == null || (absolutePath = fileSaveSnapshotFile.getAbsolutePath()) == null) {
                    absolutePath = "";
                }
                String appId2 = ((SideBarRevisitAnimGuideHandler) aLambdaS878S0100000_47.l0).appContext.getAppInfo().getAppId();
                if (appId2 == null) {
                    appId2 = "";
                }
                bdpAwemeService2.showAwemeSideBarAnimGuide(absolutePath, "", appId2, AFLambdaS406S0000000_47.get$arr$(13));
            }
            return Unit.INSTANCE;
        }
        BdpLogger.d("SideBarRevisitAnimGuideHandler", "showAwemeSideBarAnimGuide showSideBarRevisitGuide");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ad A[PHI: r1
      0x00ad: PHI (r1v11 com.tt.miniapp.view.webcore.NativeNestWebView) = (r1v10 com.tt.miniapp.view.webcore.NativeNestWebView), (r1v14 com.tt.miniapp.view.webcore.NativeNestWebView) binds: [B:7:0x008b, B:11:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$325(kotlin.jvm.internal.ALambdaS878S0100000_47 r5) {
        /*
            java.lang.Object r1 = r5.l0
            com.tt.miniapphost.ad.flow.ui.FlowAdContainer r1 = (com.tt.miniapphost.ad.flow.ui.FlowAdContainer) r1
            java.lang.Integer r0 = r1.lastCenterY
            if (r0 == 0) goto Lb2
            com.tt.miniapp.base.MiniAppContext r1 = r1.getAppContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService> r0 = com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService r0 = (com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService) r0
            com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo r0 = r0.getRealtimeDeviceInfo()
            com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo$ScreenInfo r3 = r0.getScreenInfo()
            java.lang.Object r0 = r5.l0
            com.tt.miniapphost.ad.flow.ui.FlowAdContainer r0 = (com.tt.miniapphost.ad.flow.ui.FlowAdContainer) r0
            android.content.Context r2 = r0.getContext()
            com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo$ViewSafeArea r0 = r3.getSafeArea()
            int r1 = r0.getTop()
            com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo$ViewSafeArea r0 = r3.getSafeArea()
            int r0 = r0.getHeight()
            int r1 = r1 + r0
            float r1 = (float) r1
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            float r0 = com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(r2, r1)
            int r4 = (int) r0
            java.lang.Object r0 = r5.l0
            com.tt.miniapphost.ad.flow.ui.FlowAdContainer r0 = (com.tt.miniapphost.ad.flow.ui.FlowAdContainer) r0
            java.lang.Integer r0 = r0.lastCenterY
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.intValue()
            int r2 = r2 - r4
            int r1 = java.lang.Math.abs(r2)
            r0 = 8
            if (r1 <= r0) goto Lb2
            r0 = 1
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "webview scroll to midline, midYLine="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", lastCenterY="
            r1.append(r0)
            java.lang.Object r0 = r5.l0
            com.tt.miniapphost.ad.flow.ui.FlowAdContainer r0 = (com.tt.miniapphost.ad.flow.ui.FlowAdContainer) r0
            java.lang.Integer r0 = r0.lastCenterY
            r1.append(r0)
            java.lang.String r0 = ", offsetY="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3[r0] = r1
            java.lang.String r0 = "FlowAdComponent"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r3)
            java.lang.Object r0 = r5.l0
            com.tt.miniapphost.ad.flow.ui.FlowAdContainer r0 = (com.tt.miniapphost.ad.flow.ui.FlowAdContainer) r0
            com.tt.miniapp.view.webcore.NativeNestWebView r1 = r0.pageRender
            if (r1 != 0) goto Lad
            com.tt.miniapp.base.MiniAppContext r1 = r0.getAppContext()
            java.lang.Class<com.tt.miniapp.page.MiniAppViewService> r0 = com.tt.miniapp.page.MiniAppViewService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.page.MiniAppViewService r0 = (com.tt.miniapp.page.MiniAppViewService) r0
            com.tt.miniapp.page.MiniAppView r0 = r0.getMiniAppView()
            com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r0.getViewWindowRoot()
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r1 = r0.getCurrentPageRenderer()
            boolean r0 = r1 instanceof com.tt.miniapp.view.webcore.NativeNestWebView
            if (r0 == 0) goto Lb2
            com.tt.miniapp.view.webcore.NativeNestWebView r1 = (com.tt.miniapp.view.webcore.NativeNestWebView) r1
            if (r1 == 0) goto Lb2
        Lad:
            r0 = 400(0x190, float:5.6E-43)
            r1.animateScrollBy(r2, r0)
        Lb2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS878S0100000_47.invoke$325(kotlin.jvm.internal.ALambdaS878S0100000_47):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        PageFactory pageFactory = new PageFactory(((ReaderPageFactoryService) aLambdaS878S0100000_47.l0).getContext(), (ReaderDataStorageService) ((ReaderPageFactoryService) aLambdaS878S0100000_47.l0).getContext().getService(ReaderDataStorageService.class));
        ReaderPageFactoryService readerPageFactoryService = (ReaderPageFactoryService) aLambdaS878S0100000_47.l0;
        BdpLogger.i("PageFactory", "updateLayoutConfig, reason:init");
        DisplayMetrics displayMetrics = readerPageFactoryService.getContext().getApplicationContext().getResources().getDisplayMetrics();
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
        float fDip2Px = UIUtils.dip2Px(readerPageFactoryService.getContext().getApplicationContext(), 193.0f);
        float fDip2Px2 = UIUtils.dip2Px(readerPageFactoryService.getContext().getApplicationContext(), 368.0f);
        float fDip2Px3 = UIUtils.dip2Px(readerPageFactoryService.getContext().getApplicationContext(), 81.0f);
        float fDip2Px4 = UIUtils.dip2Px(readerPageFactoryService.getContext().getApplicationContext(), 20.0f);
        NativeComponentService.RenderType renderType = NativeComponentService.RenderType.SURFACE;
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "displayMetrics");
        pageFactory.LJIJJLI(new C2223141Bsz(1080.0f, 1920.0f, displayMetrics, 65.0f, 5.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 80.0f, 5.0f, 5.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, "", fDip2Px, "", "内容加载失败", "请刷新试试吧", "重试", fDip2Px2, "解锁后可阅读", "", fDip2Px3, "", 0.0f, 0.0f, "解锁后可阅读", "", 1, true, fDip2Px4, 0.0f, 160.0f, true, renderType, false, 0.0f));
        return pageFactory;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        int[] iArr;
        int[] iArr2;
        if (C2220031Bny.LIZ(((C2222671BsE) aLambdaS878S0100000_47.l0).getConfig().LIZIZ)) {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4dffffff")};
            iArr2 = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ffffff")};
        } else {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#003c3c3c"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80464646")};
            iArr2 = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80b1b1b1")};
        }
        C2220001Bnv c2220001Bnv = new C2220001Bnv(iArr, iArr2);
        C2222671BsE c2222671BsE = (C2222671BsE) aLambdaS878S0100000_47.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimulationParam init, width: ");
        sb.append(c2222671BsE.getWidth());
        sb.append(", height: ");
        sb.append(c2222671BsE.getHeight());
        BdpLogger.d("SimulationHorizontalFlipContainer", StringBuilderCache.release(sb));
        float width = c2222671BsE.getWidth();
        float height = c2222671BsE.getHeight();
        if (c2220001Bnv.LIZJ != height || c2220001Bnv.LIZIZ != width) {
            c2220001Bnv.LIZIZ = width;
            c2220001Bnv.LIZJ = height;
            c2220001Bnv.LJIJJLI = (float) Math.hypot(width, height);
        }
        c2222671BsE.setBackgroundColor(c2222671BsE.getConfig().LIZIZ);
        return c2220001Bnv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        BulletContextService bulletContextService = (BulletContextService) aLambdaS878S0100000_47.l0;
        for (Map.Entry<String, C2226501ByP> entry : bulletContextService.containerIdMap.entrySet()) {
            String str = entry.getValue().LIZLLL;
            if (Intrinsics.areEqual(str, ContainerType.LYNX_CARD.getValue())) {
                if ((entry.getValue().LJIILJJIL && BdpDynamicContainerSettingsHelper.INSTANCE.getAutoReleaseConfigs().getReleaseCardWhenShow() == 1) || (!entry.getValue().LJIILJJIL && BdpDynamicContainerSettingsHelper.INSTANCE.getAutoReleaseConfigs().getReleaseCardWhenNotShow() == 1)) {
                    String str2 = bulletContextService.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release containerId=");
                    sb.append(entry.getKey());
                    BdpLogger.i(str2, StringBuilderCache.release(sb));
                    CardView cardView = entry.getValue().LJIIL;
                    if (cardView != null) {
                        cardView.LJJ();
                    }
                }
            } else if (Intrinsics.areEqual(str, ContainerType.LYNX_POPUP.getValue())) {
                String str3 = bulletContextService.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("need release containerId=");
                sb2.append(entry.getKey());
                sb2.append(", but not");
                BdpLogger.i(str3, StringBuilderCache.release(sb2));
            }
            BdpAppContext appContext = bulletContextService.getAppContext();
            C2226501ByP something = entry.getValue();
            Intrinsics.checkNotNullParameter(something, "something");
            Event.Builder builder = Event.builder("mp_dynamic_container_auto_release", appContext, null, null);
            builder.kv("show_level", something.LJ);
            builder.kv("container_type", something.LIZLLL);
            builder.kv("card_show", Integer.valueOf(something.LJIILJJIL ? 1 : 0));
            builder.kv("origin_schema", something.LJIIJJI);
            builder.kv("delay_lcp", Integer.valueOf(something.LJIIIIZZ ? 1 : 0));
            builder.flush();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS878S0100000_47 aLambdaS878S0100000_47) {
        Object objCreateFailure;
        Object objCreateFailure2;
        FileInputStream fileInputStream;
        Throwable th = null;
        if (((GkFSFileInputStream) aLambdaS878S0100000_47.l0).isClosed.get()) {
            GkFSFileInputStream gkFSFileInputStream = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
            C1561060qcH.LIZLLL(gkFSFileInputStream.logger, gkFSFileInputStream.logTag, "get meta after InputStream closed", 0, true, 12);
        } else {
            String name = ((GkFSFileInputStream) aLambdaS878S0100000_47.l0).source.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "source.name");
            if (StringsKt__StringsJVMKt.endsWith$default(name, ".gkfsf", false, 2, null)) {
                GkFSFileInputStream gkFSFileInputStream2 = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
                C1561060qcH c1561060qcH = gkFSFileInputStream2.logger;
                String str = gkFSFileInputStream2.logTag;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start to read header from ");
                sb.append(((GkFSFileInputStream) aLambdaS878S0100000_47.l0).source);
                C1561060qcH.LIZ(c1561060qcH, str, StringBuilderCache.release(sb), 0, true, 4);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    fileInputStream = new FileInputStream(((GkFSFileInputStream) aLambdaS878S0100000_47.l0).source);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.gkfs.io.GkFSFileInputStream$meta$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                try {
                    objCreateFailure = C2221401BqB.LIZ(fileInputStream, ((GkFSFileInputStream) aLambdaS878S0100000_47.l0).logger);
                    CloseableKt.closeFinally(fileInputStream, null);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ((GkFSFileInputStream) aLambdaS878S0100000_47.l0).statistics = new C2221391BqA(new C2221491BqK(false, new IOException("Exception when read header", thM1869exceptionOrNullimpl), GkFSError.HEADER_READ_ERROR), 0L, 0L, (C637300OsP) null, 0L, 0L, 0L, 254);
                    }
                    ResultKt.throwOnFailure(objCreateFailure);
                    Pair pair = (Pair) objCreateFailure;
                    C2221501BqL c2221501BqL = (C2221501BqL) pair.getFirst();
                    C2221371Bq8 c2221371Bq8 = (C2221371Bq8) pair.getSecond();
                    long j = c2221501BqL.LIZJ;
                    super/*java.io.FileInputStream*/.skip(j);
                    GkFSFileInputStream gkFSFileInputStream3 = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
                    gkFSFileInputStream3.totalReadCount = j;
                    gkFSFileInputStream3.statistics = new C2221391BqA((C2221491BqK) null, System.currentTimeMillis() - jCurrentTimeMillis, 0L, (C637300OsP) null, 0L, 0L, 0L, 253);
                    GkFSFileInputStream gkFSFileInputStream4 = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
                    try {
                        objCreateFailure2 = new GkFSChunkReader(gkFSFileInputStream4.source, c2221371Bq8, gkFSFileInputStream4.logger);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.gkfs.io.GkFSFileInputStream$meta$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th3);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        GkFSFileInputStream gkFSFileInputStream5 = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Exception when init ChunkReader from ");
                        sb2.append(((GkFSFileInputStream) aLambdaS878S0100000_47.l0).source);
                        gkFSFileInputStream5.statistics = new C2221391BqA(new C2221491BqK(false, new IOException(StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl2), GkFSError.HEADER_READ_ERROR), 0L, 0L, (C637300OsP) null, 0L, 0L, 0L, 254);
                    }
                    ResultKt.throwOnFailure(objCreateFailure2);
                    gkFSFileInputStream4.chunkReader = (GkFSChunkReader) objCreateFailure2;
                    GkFSFileInputStream gkFSFileInputStream6 = (GkFSFileInputStream) aLambdaS878S0100000_47.l0;
                    C1561060qcH.LIZ(gkFSFileInputStream6.logger, gkFSFileInputStream6.logTag, "read header finish", 0, true, 4);
                    return new C2221461BqH(((GkFSFileInputStream) aLambdaS878S0100000_47.l0).source, c2221501BqL, CollectionsKt__CollectionsKt.emptyList());
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(PageFactory pageFactory, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(GkFSFileInputStream gkFSFileInputStream, int i) {
        super(0);
        this.$t = i;
        this.l0 = gkFSFileInputStream;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePromotionListRepositoryMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(DiskManagerActivity diskManagerActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = diskManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(CTCollectorDelegateStat cTCollectorDelegateStat, int i) {
        super(0);
        this.$t = i;
        this.l0 = cTCollectorDelegateStat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(ALambdaS272S0300000_50 aLambdaS272S0300000_50, int i) {
        super(0);
        this.$t = i;
        this.l0 = aLambdaS272S0300000_50;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS878S0100000_47(SearchNovelHelper searchNovelHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchNovelHelper;
    }
}
